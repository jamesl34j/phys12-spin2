// SPDX-License-Identifier: Apache-2.0
import java.io.*;
import java.time.Instant;
import java.util.Arrays;
public final class FullCheck {
 final int n,half,mask;
 final long four;
 final long[] reverse;
 final long[] ids, values;
 final int tableMask;
 long checked=0,arcs=0;
 long lower=Long.MAX_VALUE,upper=Long.MIN_VALUE;
 FullCheck(int sites) throws Exception {
  n=sites;
  half=3*n/2;mask=(1<<half)-1;
  long f=0;for(int i=0;i<n;i++) f=f*8+4;
  four=f;
  reverse=new long[mask+1];
  for(int i=0;i<=mask;i++){
   int q=i;long rev=0;for(int k=0;k<n/2;k++){rev=(rev<<3)+(q&7);q>>=3;}
   reverse[i]=rev;
  }
  try(DataInputStream in=new DataInputStream(new BufferedInputStream(new FileInputStream("ring"+n+".bin")))){
   if(n!=in.readInt())throw new IOException();
   int count=in.readInt();
   int size=Integer.highestOneBit(3*count-1)<<1;
   tableMask=size-1;
   ids=new long[size];values=new long[size];
   for(int i=0;i<count;i++){
    long a=in.readLong(),m=in.readLong();int exp=in.readInt();
    long bits=0;int total=0;
    for(int j=0;j<n;j++){int d=(int)(a%5);total+=d;bits=(bits<<3)+d;a/=5;}
    if(a!=0||total!=2*n||m<(1L<<36)||m>=(1L<<37)||Math.abs(exp)>1024)throw new IOException("bad data");
    long k=rep(bits);
    int h=slot(k);
    if(ids[h]!=0)throw new IOException("duplicate");
    ids[h]=k;values[h]=((long)exp<<40)|m;
   }
   if(in.read()!=-1)throw new IOException();
  }
 }
 long rep(long x){
  long y=(reverse[(int)x&mask]<<half)|reverse[(int)(x>>>half)];
  long low=x,high=x;
  for(int i=0;i<n;i++){
   low=Math.min(low,Math.min(x,y)); high=Math.max(high,Math.max(x,y));
   x=(x>>>3)|((x&7)<<(3*n-3)); y=(y>>>3)|((y&7)<<(3*n-3));
  }
  return Math.min(low,four-high);
 }
 int slot(long k){
  int h=(int)((k*0xd6e8feb86659fd93L)>>>32)&tableMask;
  while(ids[h]!=0 && ids[h]!=k)h=(h+1)&tableMask;
  return h;
 }
 long val(long b){
  long k=rep(b);
  int j=slot(k);
  if(ids[j]==0)throw new IllegalArgumentException("missing "+b);
  return values[j];
 }
 static final long MM=(1L<<40)-1;
 void test(long b){
  long v=val(b),m=v&MM;int exp=(int)(v>>40);
  long floor=0,ceil=0;
  int diag=0;
  for(int i=0;i<3*n;i+=3){
   int s=(int)(b>>>i)&7;
   int right=i+3==3*n?0:i+3;
   diag+=2*(s-2)*(((int)(b>>>right)&7)-2);
   if(s==0)continue;
   for(int side=0;side<2;side++){
    int j=side==0?right:(i==0?3*n-3:i-3);
    int t=(int)(b>>>j)&7;
    if(t==4)continue;
    long w=val(b-(1L<<i)+(1L<<j));
    int e=(int)(w>>40)-exp;
    if(e>16||e< -16)throw new ArithmeticException("exponent");
    long q=(w&MM)*(s*(4-t));
    if(e>=0){floor+=q<<e;ceil+=q<<e;}
    else {floor+=q>>(-e);ceil+=(q+(1L<<(-e))-1)>>(-e);}
    arcs++;
   }
  }
  long a=Math.multiplyExact(diag*m-ceil,100000L);
  long c=Math.multiplyExact(diag*m-floor,100000L);
  lower=Math.min(lower,Math.floorDiv(a,2*m));
  upper=Math.max(upper,-Math.floorDiv(-c,2*m));
  if(++checked%25000000==0)System.out.println(Instant.now()+" n="+n+" rows="+checked+" ["+lower+","+upper+"]");
 }
 void enumerate(long b,int left,int sum){
  if(left==0){test(b);return;}
  for(int a=Math.max(0,sum-4*(left-1));a<=Math.min(4,sum);a++)
   enumerate((b<<3)+a,left-1,sum-a);
 }
 public static void main(String[] args)throws Exception{
  for(String a:args){
   int n=Integer.parseInt(a);
   FullCheck c=new FullCheck(n);c.enumerate(0,n,2*n);
   System.out.println(Instant.now()+" VERIFIED n="+n+" rows="+c.checked+" arcs="+c.arcs+" ["+c.lower+","+c.upper+"]/100000");
  }
 }
}
