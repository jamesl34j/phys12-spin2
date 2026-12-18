# A finite-ring obstruction to the two-purity doubling test for spin 2

**December 17, 2026**  
**Scope** Rigorous computational exclusion of a family of initial scales for one sufficient criterion. No claim of a proof or disproof of the Haldane conjecture, a novel theorem, or independent peer review.

## Result

For the periodic spin-2 antiferromagnetic Heisenberg chain with $J=1$, the direct, unmodified recurrence in Eq. (6) of [Lu, arXiv:2611.11049](https://arxiv.org/abs/2611.11049) cannot converge from the true initial purities at any positive inverse temperature when $n=4,6,8,10,12$. The spatial and thermal lengths here are $n$ and $2n$, respectively. The conclusion applies to conservative bounds on these purities as well. It leaves open other initializations, auxiliary estimates, size-dependent refinements, and all larger starting sizes.

[Phys-12-A2](https://we-solve.github.io/contributions/the-haldane-conjecture-on-spectral-gaps-of-antiferromagnetic-quantum-spin-chains/attempt-2/r1/) describes the periodic spin-1 result. Lu's Supplement SII distinguishes Lean-checked deductions from finite data supplied as hypotheses. We use Lu's analytic recurrence and positive transfer construction only. We do not transfer any spin-1 numerical input to spin 2.

## A necessary inequality for the recurrence

Write $H_m=\sum_j\mathbf S_j\cdot\mathbf S_{j+1}$, $E_m=\min\operatorname{spec} H_m$ and $Z_m(b)=\operatorname{Tr} e^{-bH_m}$. Use the purities
$$
P=\frac{Z_{2n}(b)}{Z_n(b)^2},\qquad
Q=\frac{Z_{2n}(2b)}{Z_{2n}(b)^2}.
$$
In purity coordinates, Lu's Eq. (6) updates $P'=F(P^2Q)$, then $Q'=F(Q^2P')$, where $F(u)=1-(u^{-1}-1)^2/2$. After initialization these are propagated lower bounds, which can differ from the true purities at each doubled scale. Success requires every intermediate lower bound to stay in $(0,1]$ and the pair to converge to $(1,1)$. A nonpositive output fails this test. On $(0,1]$ the function is increasing.

If either coordinate $a$ lies in $(0,3/4]$, its next update is at most $F(9/16)=113/162<3/4$ provided the bounds remain valid. Hence convergence to $(1,1)$ requires both coordinates to exceed $3/4$ at every step. If $PQ\le 33/50$, then $P^2Q=(PQ)^2/Q < (33/50)^2/(3/4)< 2-\sqrt 2$. Since $F(2-\sqrt 2)=3/4$, this is impossible. Thus $PQ>33/50$ is necessary.

## A temperature-independent exclusion test

Suppose the smaller ring has at least three excited states, counted with multiplicity, at energy at most $E_n+g$, $g>0$. Define $\delta=E_{2n}-2E_n$ and $B_m(b)=e^{bE_m}Z_m(b)$. The exact product and monotonicity of $B_m$ give
$$
PQ=e^{-b\delta}\frac{B_{2n}(2b)}{B_{2n}(b)B_n(b)^2}
\le \frac{e^{-b\delta}}{(1+3e^{-bg})^2}.
$$
Set $x=e^{-bg}$. If $\delta/g\ge 2/25$, this is at most $x^{2/25}/(1+3x)^2$. The maximum is attained at $x=1/72$ and equals $(24/25)^2 72^{-2/25}<33/50$ by raising to the 25th power. Consequently
$$
\boxed{\delta/g\ge 2/25\quad\Longrightarrow\quad \text{no direct convergent seed at this length}.}
$$

## The spin-2 input

For even rings, the ground state is a unique singlet. To see this, rotate alternate sites by $\pi$ about the $z$ axis. Nearest-neighbor unit transfers connect the entire zero-magnetization sector and the transformed off-diagonal entries are nonpositive. The positive ground vector in this sector overlaps the transformed product of consecutive bond singlets, whose nonzero coefficients have a common sign. Undoing the rotation shows that the sector ground state has spin zero. Every total-spin representation here has a zero-magnetization state. This gives global uniqueness, as in [Phys-12-A1](https://we-solve.github.io/contributions/the-haldane-conjecture-on-spectral-gaps-of-antiferromagnetic-quantum-spin-chains/attempt-1/r1/).

Let $\Omega$ be that singlet and $e=-E_n/n$. The trial vector $S_j^z\Omega$ has spin one, norm squared $6/3=2$ and excitation numerator
$$
\frac12\langle [S_j^z,[H_n,S_j^z]]\rangle=\frac{2e}{3}.
$$
Each adjacent bond contributes its transverse correlation with the sign reversed before halving. The variational principle therefore yields a triplet of excitation energy at most $e/3$. A three-site open segment has Hamiltonian $\mathbf S_2\cdot(\mathbf S_1+\mathbf S_3)$. Coupling outer spin $r=0,1,2,3,4$ to spin two gives respective minima $0,-3,-6,-8,-10$. Summing all translates counts each bond twice. Thus $e\le5$ and $g=5/3$ suffices. The test requires only $\delta\ge 2/15$.

## Lower bounds from smaller rings

After rotating every other site by $\pi$ about $y$, the bond term is $-S^x\otimes S^x-S^z\otimes S^z+(S^y\otimes S^y)$. Thus its negative is a sum $A\otimes A$ with real matrices $S^x,S^z,iS^y$. This is the same real-factor construction as Lu's Eq. (3), now in dimension five. Alternating the bond layers at a fixed slice count gives $Z_m^{(M)}=\operatorname{Tr}(T_M^{m/2})$ with the same positive semidefinite Gram matrix $T_M$ for all even $m$. Monotonicity of the unnormalized eigenvalue sequence norms and the Trotter limit imply $Z_b(\beta)^{1/b}\le Z_a(\beta)^{1/a}$ for even lengths $b\ge a\ge4$. Taking the zero-temperature limit gives $E_b/b\ge E_a/a$. In particular
$$
\delta\ge \frac{2n}{n+2}E_{n+2}-2E_n.
$$

| $n$ | Enclosure for $E_n$ | Lower bound on $\delta$, rounded down |
|---:|---:|---:|
| 4 | [−20.00001, −19.99999] | 1.11371 |
| 6 | [−29.16470, −29.16469] | 0.54657 |
| 8 | [−38.52187, −38.52186] | 0.32620 |
| 10 | [−47.94845, −47.94844] | 0.21659 |
| 12 | [−57.40817, −57.40816] | 0.15400 |
| 14 | [−66.88635, −66.88634] | No conclusion |

The $n=4$ row uses the same numerical enclosure as the other rows. All five lower bounds exceed $2/15$. No direct diagonalization of 16, 20 or 24 sites is asserted here.

## Reproducibility

Write $s_i=m_i+2\in\{0,1,2,3,4\}$. In the alternating sign basis apply diagonal similarity by $\prod_i\sqrt{\binom4{s_i}}$. The resulting matrix for $2H$ has diagonal $2\sum_i(s_i-2)(s_{i+1}-2)$ and a directed transfer $i\to j$ to a neighboring site has row entry $-s_i(4-s_j)$. Indeed the product of opposite rates gives the square of the corresponding physical coefficient. For a positive test vector $v$, the minimum and maximum of $(2Hv)_s/(2v_s)$ in this transformed representation enclose the lowest energy by applying Collatz–Wielandt to $8nI-2H$.

A floating-point iteration proposes $v$. After quantization to positive dyadic entries the bounds use integer arithmetic with outward rounding. A second routine reads the proposed vector, expands it by symmetry and checks every row in the fixed magnetization sector with a different encoding. The 14-site zero-magnetization check covered 454,805,755 rows and 8,375,341,520 directed transfers. This is an executable computational proof subject to verification of the implementation. The finite bounds rely on the integer checks described here. No Lean formalization or independent full-scale rerun is claimed.


## Supplementary sharpening for future tests

The simpler $2/25$ criterion suffices above. For a stronger necessary condition, bound $PQ$ by $c=3807/5000$. Cover $P\in[3/4,1]$ by the 25,000 consecutive closed intervals $[i/10^5,(i+1)/10^5]$ beginning at $i=75000$. On each interval use the upper corner $((i+1)/10^5,\min(1,10^5c/i))$. Both updates are monotone until a coordinate drops to $3/4$ or below. With rational arithmetic and upward rounding to multiples of $10^{-12}$ after each update, every upper corner hits the failure condition by the eighth double update. The counts by first failure at steps one through eight are 5,860, 7,256, 4,928, 3,259, 1,739, 989, 688 and 281. Thus a successful seed requires $PQ>0.7614$.

The maximum of $x^r/(1+3x)^2$ on $(0,1]$ for $r=47/1000$ occurs at $x=47/5859$. Its value is below $0.7614$, checked by raising the rational comparison to power 1000. Hence $\delta/g\ge47/1000$ also suffices for exclusion, with this extra computational step.

For $n=14$, the minimum in magnetization one lies in $[-66.54098,-66.54097]$. Together with the singlet interval this gives $g=0.34538$ as a safe upper bound for the energy cost of an excited multiplet of dimension at least three. This does not require identifying the lowest excited singlet. For the next test it would suffice to certify $E_{16}\ge-76.43225$, since then
$$
\delta\ge (28/16)(-76.43225)-2(-66.88634)=0.0162425 > (47/1000)(0.34538).
$$
We have no such 16-site certificate. This line is a target, not a result for the 14/28 pair.

## Attribution

James Bailey (@jamesl34j) prompted the research. OpenAI Codex generated the mathematics, software, checks and manuscript. A separate GPT-6.3 Astra review at Max is documented in [REVIEW.md](REVIEW.md). No human peer review is claimed.
