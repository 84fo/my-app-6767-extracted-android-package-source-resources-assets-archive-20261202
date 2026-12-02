package p038c2;

import p609z1.C13642d;
import p609z1.C13647i;

/* JADX INFO: renamed from: c2.a */
/* JADX INFO: loaded from: classes.dex */
public class C1442a extends C1451j {

    /* JADX INFO: renamed from: N0 */
    public int f5946N0 = 0;

    /* JADX INFO: renamed from: O0 */
    public boolean f5947O0 = true;

    /* JADX INFO: renamed from: P0 */
    public int f5948P0 = 0;

    /* JADX INFO: renamed from: Q0 */
    public boolean f5949Q0 = false;

    /* JADX INFO: renamed from: A1 */
    public void m7721A1(boolean z10) {
        this.f5947O0 = z10;
    }

    /* JADX INFO: renamed from: B1 */
    public void m7722B1(int i10) {
        this.f5946N0 = i10;
    }

    /* JADX INFO: renamed from: C1 */
    public void m7723C1(int i10) {
        this.f5948P0 = i10;
    }

    @Override // p038c2.C1446e
    /* JADX INFO: renamed from: g */
    public void mo7724g(C13642d c13642d, boolean z10) {
        C1445d[] c1445dArr;
        boolean z11;
        int i10;
        int i11;
        int i12;
        C1445d[] c1445dArr2 = this.f6024W;
        c1445dArr2[0] = this.f6016O;
        c1445dArr2[2] = this.f6017P;
        c1445dArr2[1] = this.f6018Q;
        c1445dArr2[3] = this.f6019R;
        int i13 = 0;
        while (true) {
            c1445dArr = this.f6024W;
            if (i13 >= c1445dArr.length) {
                break;
            }
            C1445d c1445d = c1445dArr[i13];
            c1445d.f5980i = c13642d.m51976q(c1445d);
            i13++;
        }
        int i14 = this.f5946N0;
        if (i14 < 0 || i14 >= 4) {
            return;
        }
        C1445d c1445d2 = c1445dArr[i14];
        if (!this.f5949Q0) {
            m7728u1();
        }
        if (this.f5949Q0) {
            this.f5949Q0 = false;
            int i15 = this.f5946N0;
            if (i15 == 0 || i15 == 1) {
                c13642d.m51965f(this.f6016O.f5980i, this.f6039f0);
                c13642d.m51965f(this.f6018Q.f5980i, this.f6039f0);
                return;
            } else {
                if (i15 == 2 || i15 == 3) {
                    c13642d.m51965f(this.f6017P.f5980i, this.f6041g0);
                    c13642d.m51965f(this.f6019R.f5980i, this.f6041g0);
                    return;
                }
                return;
            }
        }
        int i16 = 0;
        while (true) {
            if (i16 >= this.f6169M0) {
                z11 = false;
                break;
            }
            C1446e c1446e = this.f6168L0[i16];
            if ((this.f5947O0 || c1446e.mo7725h()) && ((((i11 = this.f5946N0) == 0 || i11 == 1) && c1446e.m7761A() == C1446e.b.MATCH_CONSTRAINT && c1446e.f6016O.f5977f != null && c1446e.f6018Q.f5977f != null) || (((i12 = this.f5946N0) == 2 || i12 == 3) && c1446e.m7799T() == C1446e.b.MATCH_CONSTRAINT && c1446e.f6017P.f5977f != null && c1446e.f6019R.f5977f != null))) {
                z11 = true;
                break;
            }
            i16++;
        }
        boolean z12 = this.f6016O.m7750l() || this.f6018Q.m7750l();
        boolean z13 = this.f6017P.m7750l() || this.f6019R.m7750l();
        int i17 = !(!z11 && (((i10 = this.f5946N0) == 0 && z12) || ((i10 == 2 && z13) || ((i10 == 1 && z12) || (i10 == 3 && z13))))) ? 4 : 5;
        for (int i18 = 0; i18 < this.f6169M0; i18++) {
            C1446e c1446e2 = this.f6168L0[i18];
            if (this.f5947O0 || c1446e2.mo7725h()) {
                C13647i c13647iM51976q = c13642d.m51976q(c1446e2.f6024W[this.f5946N0]);
                C1445d[] c1445dArr3 = c1446e2.f6024W;
                int i19 = this.f5946N0;
                C1445d c1445d3 = c1445dArr3[i19];
                c1445d3.f5980i = c13647iM51976q;
                C1445d c1445d4 = c1445d3.f5977f;
                int i20 = (c1445d4 == null || c1445d4.f5975d != this) ? 0 : c1445d3.f5978g;
                if (i19 == 0 || i19 == 2) {
                    c13642d.m51968i(c1445d2.f5980i, c13647iM51976q, this.f5948P0 - i20, z11);
                } else {
                    c13642d.m51966g(c1445d2.f5980i, c13647iM51976q, this.f5948P0 + i20, z11);
                }
                c13642d.m51964e(c1445d2.f5980i, c13647iM51976q, this.f5948P0 + i20, i17);
            }
        }
        int i21 = this.f5946N0;
        if (i21 == 0) {
            c13642d.m51964e(this.f6018Q.f5980i, this.f6016O.f5980i, 0, 8);
            c13642d.m51964e(this.f6016O.f5980i, this.f6029a0.f6018Q.f5980i, 0, 4);
            c13642d.m51964e(this.f6016O.f5980i, this.f6029a0.f6016O.f5980i, 0, 0);
            return;
        }
        if (i21 == 1) {
            c13642d.m51964e(this.f6016O.f5980i, this.f6018Q.f5980i, 0, 8);
            c13642d.m51964e(this.f6016O.f5980i, this.f6029a0.f6016O.f5980i, 0, 4);
            c13642d.m51964e(this.f6016O.f5980i, this.f6029a0.f6018Q.f5980i, 0, 0);
        } else if (i21 == 2) {
            c13642d.m51964e(this.f6019R.f5980i, this.f6017P.f5980i, 0, 8);
            c13642d.m51964e(this.f6017P.f5980i, this.f6029a0.f6019R.f5980i, 0, 4);
            c13642d.m51964e(this.f6017P.f5980i, this.f6029a0.f6017P.f5980i, 0, 0);
        } else if (i21 == 3) {
            c13642d.m51964e(this.f6017P.f5980i, this.f6019R.f5980i, 0, 8);
            c13642d.m51964e(this.f6017P.f5980i, this.f6029a0.f6017P.f5980i, 0, 4);
            c13642d.m51964e(this.f6017P.f5980i, this.f6029a0.f6019R.f5980i, 0, 0);
        }
    }

    @Override // p038c2.C1446e
    /* JADX INFO: renamed from: h */
    public boolean mo7725h() {
        return true;
    }

    @Override // p038c2.C1446e
    /* JADX INFO: renamed from: n0 */
    public boolean mo7726n0() {
        return this.f5949Q0;
    }

    @Override // p038c2.C1446e
    /* JADX INFO: renamed from: o0 */
    public boolean mo7727o0() {
        return this.f5949Q0;
    }

    @Override // p038c2.C1446e
    public String toString() {
        String str = "[Barrier] " + m7862t() + " {";
        for (int i10 = 0; i10 < this.f6169M0; i10++) {
            C1446e c1446e = this.f6168L0[i10];
            if (i10 > 0) {
                str = str + ", ";
            }
            str = str + c1446e.m7862t();
        }
        return str + "}";
    }

    /* JADX INFO: renamed from: u1 */
    public boolean m7728u1() {
        int i10;
        int i11;
        int i12;
        boolean z10 = true;
        int i13 = 0;
        while (true) {
            i10 = this.f6169M0;
            if (i13 >= i10) {
                break;
            }
            C1446e c1446e = this.f6168L0[i13];
            if ((this.f5947O0 || c1446e.mo7725h()) && ((((i11 = this.f5946N0) == 0 || i11 == 1) && !c1446e.mo7726n0()) || (((i12 = this.f5946N0) == 2 || i12 == 3) && !c1446e.mo7727o0()))) {
                z10 = false;
            }
            i13++;
        }
        if (!z10 || i10 <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z11 = false;
        for (int i14 = 0; i14 < this.f6169M0; i14++) {
            C1446e c1446e2 = this.f6168L0[i14];
            if (this.f5947O0 || c1446e2.mo7725h()) {
                if (!z11) {
                    int i15 = this.f5946N0;
                    if (i15 == 0) {
                        iMax = c1446e2.mo7849o(C1445d.a.LEFT).m7743e();
                    } else if (i15 == 1) {
                        iMax = c1446e2.mo7849o(C1445d.a.RIGHT).m7743e();
                    } else if (i15 == 2) {
                        iMax = c1446e2.mo7849o(C1445d.a.TOP).m7743e();
                    } else if (i15 == 3) {
                        iMax = c1446e2.mo7849o(C1445d.a.BOTTOM).m7743e();
                    }
                    z11 = true;
                }
                int i16 = this.f5946N0;
                if (i16 == 0) {
                    iMax = Math.min(iMax, c1446e2.mo7849o(C1445d.a.LEFT).m7743e());
                } else if (i16 == 1) {
                    iMax = Math.max(iMax, c1446e2.mo7849o(C1445d.a.RIGHT).m7743e());
                } else if (i16 == 2) {
                    iMax = Math.min(iMax, c1446e2.mo7849o(C1445d.a.TOP).m7743e());
                } else if (i16 == 3) {
                    iMax = Math.max(iMax, c1446e2.mo7849o(C1445d.a.BOTTOM).m7743e());
                }
            }
        }
        int i17 = iMax + this.f5948P0;
        int i18 = this.f5946N0;
        if (i18 == 0 || i18 == 1) {
            m7774G0(i17, i17);
        } else {
            m7780J0(i17, i17);
        }
        this.f5949Q0 = true;
        return true;
    }

    /* JADX INFO: renamed from: v1 */
    public boolean m7729v1() {
        return this.f5947O0;
    }

    /* JADX INFO: renamed from: w1 */
    public int m7730w1() {
        return this.f5946N0;
    }

    /* JADX INFO: renamed from: x1 */
    public int m7731x1() {
        return this.f5948P0;
    }

    /* JADX INFO: renamed from: y1 */
    public int m7732y1() {
        int i10 = this.f5946N0;
        if (i10 == 0 || i10 == 1) {
            return 0;
        }
        return (i10 == 2 || i10 == 3) ? 1 : -1;
    }

    /* JADX INFO: renamed from: z1 */
    public void m7733z1() {
        for (int i10 = 0; i10 < this.f6169M0; i10++) {
            C1446e c1446e = this.f6168L0[i10];
            if (this.f5947O0 || c1446e.mo7725h()) {
                int i11 = this.f5946N0;
                if (i11 == 0 || i11 == 1) {
                    c1446e.m7800T0(0, true);
                } else if (i11 == 2 || i11 == 3) {
                    c1446e.m7800T0(1, true);
                }
            }
        }
    }
}
