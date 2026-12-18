// SPDX-License-Identifier: Apache-2.0
import java.util.*;
import java.io.*;
public class Rings {
 final int n;
 final long base;
 final long[] p;
 long[] keys;
 int[] map;
 int count;
 final int[] digits;
 int[] edges,offset;
 short[] diag;
 double[] x,y;
 Rings(int n) {
  this.n=n; p=new long[n+1]; p[0]=1;
  for(int i=1;i<=n;i++)p[i]=p[i-1]*5;
  base=p[n]-1;
  digits=new int[n+1];
  keys=new long[n==14?8300000:n==12?430000:30000];
  map=new int[Integer.highestOneBit(keys.length*2-1)<<1];
 }
 long canon(long s) {
  long rev=0,t=s;
  for(int k=0;k<n;k++){rev=5*rev+t%5;t/=5;}
  long lo=s;
  for(int i=0;i<n;i++){
   lo=Math.min(lo,Math.min(Math.min(s,base-s),Math.min(rev,base-rev)));
   s=s/5+s%5*p[n-1];rev=rev/5+rev%5*p[n-1];
  }
  return lo;
 }
 int hash(long z) {
  z=(z^(z>>>30))*0xbf58476d1ce4e5b9L;
  z=(z^(z>>>27))*0x94d049bb133111ebL;
  return (int)(z^(z>>>31))&(map.length-1);
 }
 void generate(int k,int period,int remaining,long z) {
  if(remaining<0 || remaining>4*(n-k+1))return;
  if(k>n){
   if(n%period==0 && canon(z)==z){
    int r=hash(z);
    while(map[r]!=0)r=(r+1)&(map.length-1);
    keys[count]=z;map[r]=++count;
   }
   return;
  }
  int d=digits[k-period];
  for(int a=d;a<=4;a++){
   digits[k]=a;
   generate(k+1,a==d?period:k,remaining-a,z*5+a);
  }
 }
 int index(long s) {
  long z=canon(s);int h=hash(z);
  while(map[h]!=0){
   if(keys[map[h]-1]==z)return map[h]-1;
   h=(h+1)&(map.length-1);
  }
  throw new IllegalStateException("missing state "+s);
 }
 void build(){
  generate(1,1,n*2,0);
  System.out.println("n="+n+" orbits="+count+" "+new Date());
  diag=new short[count];offset=new int[count+1];edges=new int[count*2*n];
  int u=0;
  for(int h=0;h<count;h++){
   long z=keys[h];int b=8*n;
   for(int i=0;i<n;i++){
    int j=(i+1)%n;
    int a=(int)(z/p[i]%5),c=(int)(z/p[j]%5);
    b-=2*(a-2)*(c-2);
    if(a<4 && c>0)edges[u++]=(index(z+p[i]-p[j])<<5)|((4-a)*c);
    if(c<4 && a>0)edges[u++]=(index(z+p[j]-p[i])<<5)|((4-c)*a);
   }
   diag[h]=(short)b; offset[h+1]=u;
  }
  System.out.println("edges="+u+" "+new Date());map=null;
 }
 void solve(int iterations) throws Exception {
  x=new double[count]; y=new double[count];Arrays.fill(x,1);
  double peak=(8+2*4.76125)*n+5.0/n;
  double cap=peak-0.5;
  double z=2*peak/cap-1, r=z+Math.sqrt(z*z-1);
  for(int k=1;k<=iterations;k++){
   double lo=Double.POSITIVE_INFINITY,hi=Double.NEGATIVE_INFINITY;
   double scale=0;
   boolean regular=k<=20 || k>iterations-(n==14?70:20);
   for(int i=0;i<count;i++){
    double b=x[i]*diag[i];
    for(int e=offset[i];e<offset[i+1];e++){
     int a=edges[e];b+=(a&31)*x[a>>>5];
    }
    double f=regular?b/peak:(4*b/cap-2*x[i]-y[i]/r)/r;
    y[i]=f;
    if(k%20==0 || k==iterations){
     double ratio=(8*n-b/x[i])/2;
     lo=Math.min(lo,ratio);hi=Math.max(hi,ratio);scale=Math.max(scale,Math.abs(f));
    }
   }
   double[] t=x;x=y;y=t;
   if(k%20==0 || k==iterations){
    System.out.printf(Locale.US,"k=%d %.10f %.10f max %.3g %s%n",k,lo,hi,scale,new Date());
    if(k>20 && lo<0 && hi-lo<1e-8 && Arrays.stream(x).min().getAsDouble()>0)break;
   }
  }
  certify();
 }
 void certify() throws Exception {
  long[] m=new long[count];int[] ex=new int[count];
  for(int i=0;i<count;i++){
   if(!(x[i]>0 && Double.isFinite(x[i])))throw new IllegalStateException("invalid vector");
   ex[i]=Math.getExponent(x[i])-36;
   m[i]=(long)Math.scalb(x[i],-ex[i]);
   if(m[i]<(1L<<36)||m[i]>=(1L<<37))throw new IllegalStateException();
  }
  long lb=Long.MAX_VALUE,ub=Long.MIN_VALUE;
  for(int i=0;i<count;i++){
   long low=diag[i]*m[i],high=low;
   for(int e=offset[i];e<offset[i+1];e++){
    int a=edges[e],j=a>>>5,shift=ex[j]-ex[i];
    long t=m[j]*(a&31);
    if(Math.abs(shift)>16)throw new IllegalStateException("large ratio");
    if(shift>=0){low=Math.addExact(low,t<<shift);high=Math.addExact(high,t<<shift);}
    else{ low+=t>>(-shift);high+=-((-t)>>(-shift)); }
   }
   long u=Math.multiplyExact(8L*n*m[i]-high,100000L);
   long v=Math.multiplyExact(8L*n*m[i]-low,100000L);
   lb=Math.min(lb,Math.floorDiv(u,2*m[i]));
   ub=Math.max(ub,-Math.floorDiv(-v,2*m[i]));
  }
  System.out.printf("CERTIFICATE n=%d E in [%d,%d]/100000 %s%n",n,lb,ub,new Date());
  try(DataOutputStream out=new DataOutputStream(new BufferedOutputStream(new FileOutputStream("ring"+n+".bin")))){
   out.writeInt(n);out.writeInt(count);
   for(int i=0;i<count;i++){out.writeLong(keys[i]);out.writeLong(m[i]);out.writeInt(ex[i]);}
  }
 }
 public static void main(String[] args)throws Exception{
  for(String s:args){Rings a=new Rings(Integer.parseInt(s));a.build();a.solve(a.n==14?440:600);}
 }
}
