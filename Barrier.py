# SPDX-License-Identifier: Apache-2.0
from math import log
from fractions import Fraction as F
if not __debug__:
    raise RuntimeError("Run without optimization")
def step(p,q):
    return 1-(1/(p*p*q)-1)**2/2
def verify(bound,parts,steps):
    reached=[0]*(steps+1)
    for i in range(parts*3//4,parts):
        p=F(i+1,parts)
        q=min(F(1),bound*parts/i)
        count=0
        while p>F(3,4) and q>F(3,4) and count<steps:
            p=step(p,q)
            p=F(-((-p*10**12)//1),10**12)
            if p>F(3,4):
                q=step(q,p)
                q=F(-((-q*10**12)//1),10**12)
            count+=1
        if min(p,q)>F(3,4):
            raise ValueError(i,p,q)
        reached[count]+=1
    print(bound,parts,reached)
verify(F(3,4),2000,2)
verify(F(761,1000),10000,8)
verify(F(7614,10000),100000,12)
