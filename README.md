# Phys-12 replication package
December 17, 2026 • spin 2, J = 1

Read Phys12.md for the argument. The two-sector calculations concern finite periodic chains. The second sector and the fine grid strengthen the proposed next test. Neither is needed for the basic exclusions.

## Quick verification

With Python 3.10 or newer, run the following commands from a fresh directory containing the extracted package.

    python Check.py
    python Barrier.py

Run Python without optimization so assertions remain enabled. The first program checks the recorded energy comparisons, state and transfer counts, rational constants and conditional 16-site threshold. It trusts the recorded row intervals. The second independently runs the rational rectangle calculation. These commands do not repeat the energy computation.

## Recompute all energy enclosures

Use a fresh working copy with a JDK 17 and Python on the search path. No third-party packages are required. Allow at least 4 GiB available RAM and 1 GiB free disk. Use the supplied verifier logs as references. Running these commands creates fresh binary trial vectors and replaces the two verification logs in the working copy. From PowerShell 7 or newer, run each command in order, stopping if any program fails.

    javac Rings.java FullCheck.java MagOne.java CheckOne.java
    java -XX:ActiveProcessorCount=2 -Xmx1850m Rings 4 6 8 10 12 14
    java -XX:ActiveProcessorCount=2 -Xmx950m FullCheck 4 6 8 10 12 14 | Tee-Object -FilePath verified.txt
    java -XX:ActiveProcessorCount=2 -Xmx3050m MagOne 4 6 8 10 12 14
    java -XX:ActiveProcessorCount=2 -Xmx1200m CheckOne 4 6 8 10 12 14 | Tee-Object -FilePath excited.txt
    python Check.py
    python Barrier.py

Limit each Java command to lengths 4, 6, 8, 10, 12 and 14. The allocated arrays are sized for these inputs. The generators use finite-power and polynomial filtering to find a trial vector. Intermediate floating-point ratios can diverge when the trial vector has mixed signs. Only final positive dyadic vectors checked by the integer routines count. The reference logs were obtained with OpenJDK 17 on Windows and UTF-8 logs. Trial vectors are regenerated locally instead of being included in the archive. The original digest list records the vectors used, for comparison on compatible systems. Minor differences in trial-vector generation are acceptable if all enclosures are independently rechecked.

Rings uses translation, reversal and spin inversion on the magnetization-zero basis. MagOne omits inversion. The two full checkers enumerate every fixed-weight base-five word directly, recode it in three-bit digits and look up the trial value for each configuration and every allowed neighboring transfer. The checkers retain the vector's exact dyadic scale, bounding each addition by directed integer rounding. They perform the same mathematical row test through separate implementations. They do not constitute third-party replication. Individual values have fewer than 38 mantissa bits, directed rates are at most 16, shift differences are capped at 16 bits, and each row has at most 28 transfers. The multiplication by 100000 uses checked long arithmetic.

## Attribution and licensing

James Bailey (@jamesl34j) requested the research. OpenAI Codex generated the manuscript, calculations, and software. See [REVIEW.md](REVIEW.md) for the scope of the separate GPT-6.3 Astra check. The text and original supporting records use [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). The Java and Python software uses [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0.txt). References retain their own terms.
