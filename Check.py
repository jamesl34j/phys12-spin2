# SPDX-License-Identifier: Apache-2.0
from fractions import Fraction as F
if not __debug__:
    raise RuntimeError("Run without optimization")
from math import comb
def bound(a,b,r):
    assert 0<a<2*b
    t=F(a,3*(2*b-a))
    assert t**a < (r*(1+3*t)**2)**b
bound(2,25,F(33,50))
bound(47,1000,F(3807,5000))
def size(n,k):
    return sum((-1)**j*comb(n,j)*comb(n-1+k-5*j,n-1) for j in range(k//5+1))
def rows(n,m):
    k=2*n+m
    return size(n,k),2*n*sum(size(n-2,k-s-t) for s in range(1,5) for t in range(4))
def read(path,m):
    import re
    values={}
    with open(path,encoding="utf-8-sig") as file:
        for line in file:
            z=re.search(r"VERIFIED n=(\d+) rows=(\d+) arcs=(\d+) \[(-?\d+),(-?\d+)\]/100000",line)
            if z:
                n,r,c,l,h=map(int,z.groups())
                assert (r,c)==rows(n,m)
                assert n not in values and l<=h
                values[n]=F(l,100000),F(h,100000)
    assert set(values)==set(range(4,15,2))
    return values
E=read("verified.txt",0)
for n in range(4,14,2):
    d=F(2*n,n+2)*E[n+2][0]-2*E[n][1]
    assert d>F(2,15)
    print(n,d,float(d))
M=read("excited.txt",1)
for n in E:
    low,high=M[n][0]-E[n][1],M[n][1]-E[n][0]
    assert low>0
    print("magnetization-one excitation interval",n,float(low),float(high))
high=M[14][1]-E[14][0]
assert high<=F(34538,100000)
target=F(-7643225,100000)
assert F(28,16)*target-2*E[14][1] > F(47,1000)*high
print("Conditional E16 target verified",target)
