package p038c2;

import java.util.HashSet;
import p064d2.C3529b;

/* JADX INFO: renamed from: c2.l */
/* JADX INFO: loaded from: classes.dex */
public class C1453l extends C1451j {

    /* JADX INFO: renamed from: N0 */
    public int f6171N0 = 0;

    /* JADX INFO: renamed from: O0 */
    public int f6172O0 = 0;

    /* JADX INFO: renamed from: P0 */
    public int f6173P0 = 0;

    /* JADX INFO: renamed from: Q0 */
    public int f6174Q0 = 0;

    /* JADX INFO: renamed from: R0 */
    public int f6175R0 = 0;

    /* JADX INFO: renamed from: S0 */
    public int f6176S0 = 0;

    /* JADX INFO: renamed from: T0 */
    public int f6177T0 = 0;

    /* JADX INFO: renamed from: U0 */
    public int f6178U0 = 0;

    /* JADX INFO: renamed from: V0 */
    public boolean f6179V0 = false;

    /* JADX INFO: renamed from: W0 */
    public int f6180W0 = 0;

    /* JADX INFO: renamed from: X0 */
    public int f6181X0 = 0;

    /* JADX INFO: renamed from: Y0 */
    public C3529b.a f6182Y0 = new C3529b.a();

    /* JADX INFO: renamed from: Z0 */
    public C3529b.b f6183Z0 = null;

    /* JADX INFO: renamed from: A1 */
    public int m7985A1() {
        return this.f6177T0;
    }

    /* JADX INFO: renamed from: B1 */
    public int m7986B1() {
        return this.f6178U0;
    }

    /* JADX INFO: renamed from: C1 */
    public int m7987C1() {
        return this.f6171N0;
    }

    /* JADX INFO: renamed from: D1 */
    public void mo7934D1(int i10, int i11, int i12, int i13) {
    }

    /* JADX INFO: renamed from: E1 */
    public void m7988E1(C1446e c1446e, C1446e.b bVar, int i10, C1446e.b bVar2, int i11) {
        while (this.f6183Z0 == null && m7781K() != null) {
            this.f6183Z0 = ((C1447f) m7781K()).m7888K1();
        }
        C3529b.a aVar = this.f6182Y0;
        aVar.f15217a = bVar;
        aVar.f15218b = bVar2;
        aVar.f15219c = i10;
        aVar.f15220d = i11;
        this.f6183Z0.mo1711b(c1446e, aVar);
        c1446e.m7843l1(this.f6182Y0.f15221e);
        c1446e.m7786M0(this.f6182Y0.f15222f);
        c1446e.m7784L0(this.f6182Y0.f15224h);
        c1446e.m7764B0(this.f6182Y0.f15223g);
    }

    /* JADX INFO: renamed from: F1 */
    public boolean m7989F1() {
        C1446e c1446e = this.f6029a0;
        C3529b.b bVarM7888K1 = c1446e != null ? ((C1447f) c1446e).m7888K1() : null;
        if (bVarM7888K1 == null) {
            return false;
        }
        for (int i10 = 0; i10 < this.f6169M0; i10++) {
            C1446e c1446e2 = this.f6168L0[i10];
            if (c1446e2 != null && !(c1446e2 instanceof C1449h)) {
                C1446e.b bVarM7864u = c1446e2.m7864u(0);
                C1446e.b bVarM7864u2 = c1446e2.m7864u(1);
                C1446e.b bVar = C1446e.b.MATCH_CONSTRAINT;
                if (bVarM7864u != bVar || c1446e2.f6072w == 1 || bVarM7864u2 != bVar || c1446e2.f6074x == 1) {
                    if (bVarM7864u == bVar) {
                        bVarM7864u = C1446e.b.WRAP_CONTENT;
                    }
                    if (bVarM7864u2 == bVar) {
                        bVarM7864u2 = C1446e.b.WRAP_CONTENT;
                    }
                    C3529b.a aVar = this.f6182Y0;
                    aVar.f15217a = bVarM7864u;
                    aVar.f15218b = bVarM7864u2;
                    aVar.f15219c = c1446e2.m7805W();
                    this.f6182Y0.f15220d = c1446e2.m7870x();
                    bVarM7888K1.mo1711b(c1446e2, this.f6182Y0);
                    c1446e2.m7843l1(this.f6182Y0.f15221e);
                    c1446e2.m7786M0(this.f6182Y0.f15222f);
                    c1446e2.m7764B0(this.f6182Y0.f15223g);
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: G1 */
    public boolean m7990G1() {
        return this.f6179V0;
    }

    /* JADX INFO: renamed from: H1 */
    public void m7991H1(boolean z10) {
        this.f6179V0 = z10;
    }

    /* JADX INFO: renamed from: I1 */
    public void m7992I1(int i10, int i11) {
        this.f6180W0 = i10;
        this.f6181X0 = i11;
    }

    /* JADX INFO: renamed from: J1 */
    public void m7993J1(int i10) {
        this.f6173P0 = i10;
        this.f6171N0 = i10;
        this.f6174Q0 = i10;
        this.f6172O0 = i10;
        this.f6175R0 = i10;
        this.f6176S0 = i10;
    }

    /* JADX INFO: renamed from: K1 */
    public void m7994K1(int i10) {
        this.f6172O0 = i10;
    }

    /* JADX INFO: renamed from: L1 */
    public void m7995L1(int i10) {
        this.f6176S0 = i10;
    }

    /* JADX INFO: renamed from: M1 */
    public void m7996M1(int i10) {
        this.f6173P0 = i10;
        this.f6177T0 = i10;
    }

    /* JADX INFO: renamed from: N1 */
    public void m7997N1(int i10) {
        this.f6174Q0 = i10;
        this.f6178U0 = i10;
    }

    /* JADX INFO: renamed from: O1 */
    public void m7998O1(int i10) {
        this.f6175R0 = i10;
        this.f6177T0 = i10;
        this.f6178U0 = i10;
    }

    /* JADX INFO: renamed from: P1 */
    public void m7999P1(int i10) {
        this.f6171N0 = i10;
    }

    @Override // p038c2.C1451j, p038c2.InterfaceC1450i
    /* JADX INFO: renamed from: b */
    public void mo7979b(C1447f c1447f) {
        m8001v1();
    }

    /* JADX INFO: renamed from: u1 */
    public void m8000u1(boolean z10) {
        int i10 = this.f6175R0;
        if (i10 > 0 || this.f6176S0 > 0) {
            if (z10) {
                this.f6177T0 = this.f6176S0;
                this.f6178U0 = i10;
            } else {
                this.f6177T0 = i10;
                this.f6178U0 = this.f6176S0;
            }
        }
    }

    /* JADX INFO: renamed from: v1 */
    public void m8001v1() {
        for (int i10 = 0; i10 < this.f6169M0; i10++) {
            C1446e c1446e = this.f6168L0[i10];
            if (c1446e != null) {
                c1446e.m7804V0(true);
            }
        }
    }

    /* JADX INFO: renamed from: w1 */
    public boolean m8002w1(HashSet<C1446e> hashSet) {
        for (int i10 = 0; i10 < this.f6169M0; i10++) {
            if (hashSet.contains(this.f6168L0[i10])) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: x1 */
    public int m8003x1() {
        return this.f6181X0;
    }

    /* JADX INFO: renamed from: y1 */
    public int m8004y1() {
        return this.f6180W0;
    }

    /* JADX INFO: renamed from: z1 */
    public int m8005z1() {
        return this.f6172O0;
    }
}
