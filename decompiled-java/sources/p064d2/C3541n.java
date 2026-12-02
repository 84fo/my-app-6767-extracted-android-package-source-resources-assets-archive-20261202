package p064d2;

import p038c2.C1445d;
import p038c2.C1446e;
import p038c2.InterfaceC1450i;

/* JADX INFO: renamed from: d2.n */
/* JADX INFO: loaded from: classes.dex */
public class C3541n extends AbstractC3543p {

    /* JADX INFO: renamed from: k */
    public C3533f f15273k;

    /* JADX INFO: renamed from: l */
    public C3534g f15274l;

    /* JADX INFO: renamed from: d2.n$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f15275a;

        static {
            int[] iArr = new int[AbstractC3543p.b.values().length];
            f15275a = iArr;
            try {
                iArr[AbstractC3543p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15275a[AbstractC3543p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15275a[AbstractC3543p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C3541n(C1446e c1446e) {
        super(c1446e);
        C3533f c3533f = new C3533f(this);
        this.f15273k = c3533f;
        this.f15274l = null;
        this.f15297h.f15242e = C3533f.a.TOP;
        this.f15298i.f15242e = C3533f.a.BOTTOM;
        c3533f.f15242e = C3533f.a.BASELINE;
        this.f15295f = 1;
    }

    @Override // p064d2.AbstractC3543p, p064d2.InterfaceC3531d
    /* JADX INFO: renamed from: a */
    public void mo18690a(InterfaceC3531d interfaceC3531d) {
        float f10;
        float fM7866v;
        float fM7866v2;
        int i10;
        int i11 = a.f15275a[this.f15299j.ordinal()];
        if (i11 == 1) {
            m18758p(interfaceC3531d);
        } else if (i11 == 2) {
            m18757o(interfaceC3531d);
        } else if (i11 == 3) {
            C1446e c1446e = this.f15291b;
            m18756n(interfaceC3531d, c1446e.f6017P, c1446e.f6019R, 1);
            return;
        }
        C3534g c3534g = this.f15294e;
        if (c3534g.f15240c && !c3534g.f15247j && this.f15293d == C1446e.b.MATCH_CONSTRAINT) {
            C1446e c1446e2 = this.f15291b;
            int i12 = c1446e2.f6074x;
            if (i12 == 2) {
                C1446e c1446eM7781K = c1446e2.m7781K();
                if (c1446eM7781K != null) {
                    C3534g c3534g2 = c1446eM7781K.f6038f.f15294e;
                    if (c3534g2.f15247j) {
                        this.f15294e.mo18715d((int) ((c3534g2.f15244g * this.f15291b.f6000E) + 0.5f));
                    }
                }
            } else if (i12 == 3 && c1446e2.f6036e.f15294e.f15247j) {
                int iM7868w = c1446e2.m7868w();
                if (iM7868w != -1) {
                    if (iM7868w == 0) {
                        C1446e c1446e3 = this.f15291b;
                        fM7866v2 = c1446e3.f6036e.f15294e.f15244g * c1446e3.m7866v();
                        i10 = (int) (fM7866v2 + 0.5f);
                    } else if (iM7868w != 1) {
                        i10 = 0;
                    } else {
                        C1446e c1446e4 = this.f15291b;
                        f10 = c1446e4.f6036e.f15294e.f15244g;
                        fM7866v = c1446e4.m7866v();
                    }
                    this.f15294e.mo18715d(i10);
                } else {
                    C1446e c1446e5 = this.f15291b;
                    f10 = c1446e5.f6036e.f15294e.f15244g;
                    fM7866v = c1446e5.m7866v();
                }
                fM7866v2 = f10 / fM7866v;
                i10 = (int) (fM7866v2 + 0.5f);
                this.f15294e.mo18715d(i10);
            }
        }
        C3533f c3533f = this.f15297h;
        if (c3533f.f15240c) {
            C3533f c3533f2 = this.f15298i;
            if (c3533f2.f15240c) {
                if (c3533f.f15247j && c3533f2.f15247j && this.f15294e.f15247j) {
                    return;
                }
                if (!this.f15294e.f15247j && this.f15293d == C1446e.b.MATCH_CONSTRAINT) {
                    C1446e c1446e6 = this.f15291b;
                    if (c1446e6.f6072w == 0 && !c1446e6.m7839k0()) {
                        C3533f c3533f3 = this.f15297h.f15249l.get(0);
                        C3533f c3533f4 = this.f15298i.f15249l.get(0);
                        int i13 = c3533f3.f15244g;
                        C3533f c3533f5 = this.f15297h;
                        int i14 = i13 + c3533f5.f15243f;
                        int i15 = c3533f4.f15244g + this.f15298i.f15243f;
                        c3533f5.mo18715d(i14);
                        this.f15298i.mo18715d(i15);
                        this.f15294e.mo18715d(i15 - i14);
                        return;
                    }
                }
                if (!this.f15294e.f15247j && this.f15293d == C1446e.b.MATCH_CONSTRAINT && this.f15290a == 1 && this.f15297h.f15249l.size() > 0 && this.f15298i.f15249l.size() > 0) {
                    C3533f c3533f6 = this.f15297h.f15249l.get(0);
                    int i16 = (this.f15298i.f15249l.get(0).f15244g + this.f15298i.f15243f) - (c3533f6.f15244g + this.f15297h.f15243f);
                    C3534g c3534g3 = this.f15294e;
                    int i17 = c3534g3.f15259m;
                    if (i16 < i17) {
                        c3534g3.mo18715d(i16);
                    } else {
                        c3534g3.mo18715d(i17);
                    }
                }
                if (this.f15294e.f15247j && this.f15297h.f15249l.size() > 0 && this.f15298i.f15249l.size() > 0) {
                    C3533f c3533f7 = this.f15297h.f15249l.get(0);
                    C3533f c3533f8 = this.f15298i.f15249l.get(0);
                    int i18 = c3533f7.f15244g + this.f15297h.f15243f;
                    int i19 = c3533f8.f15244g + this.f15298i.f15243f;
                    float fM7795R = this.f15291b.m7795R();
                    if (c3533f7 == c3533f8) {
                        i18 = c3533f7.f15244g;
                        i19 = c3533f8.f15244g;
                        fM7795R = 0.5f;
                    }
                    this.f15297h.mo18715d((int) (i18 + 0.5f + (((i19 - i18) - this.f15294e.f15244g) * fM7795R)));
                    this.f15298i.mo18715d(this.f15297h.f15244g + this.f15294e.f15244g);
                }
            }
        }
    }

    @Override // p064d2.AbstractC3543p
    /* JADX INFO: renamed from: d */
    public void mo18691d() {
        C1446e c1446eM7781K;
        C1446e c1446eM7781K2;
        C1446e c1446e = this.f15291b;
        if (c1446e.f6028a) {
            this.f15294e.mo18715d(c1446e.m7870x());
        }
        if (!this.f15294e.f15247j) {
            this.f15293d = this.f15291b.m7799T();
            if (this.f15291b.m7811Z()) {
                this.f15274l = new C3528a(this);
            }
            C1446e.b bVar = this.f15293d;
            if (bVar != C1446e.b.MATCH_CONSTRAINT) {
                if (bVar == C1446e.b.MATCH_PARENT && (c1446eM7781K2 = this.f15291b.m7781K()) != null && c1446eM7781K2.m7799T() == C1446e.b.FIXED) {
                    int iM7870x = (c1446eM7781K2.m7870x() - this.f15291b.f6017P.m7744f()) - this.f15291b.f6019R.m7744f();
                    m18749b(this.f15297h, c1446eM7781K2.f6038f.f15297h, this.f15291b.f6017P.m7744f());
                    m18749b(this.f15298i, c1446eM7781K2.f6038f.f15298i, -this.f15291b.f6019R.m7744f());
                    this.f15294e.mo18715d(iM7870x);
                    return;
                }
                if (this.f15293d == C1446e.b.FIXED) {
                    this.f15294e.mo18715d(this.f15291b.m7870x());
                }
            }
        } else if (this.f15293d == C1446e.b.MATCH_PARENT && (c1446eM7781K = this.f15291b.m7781K()) != null && c1446eM7781K.m7799T() == C1446e.b.FIXED) {
            m18749b(this.f15297h, c1446eM7781K.f6038f.f15297h, this.f15291b.f6017P.m7744f());
            m18749b(this.f15298i, c1446eM7781K.f6038f.f15298i, -this.f15291b.f6019R.m7744f());
            return;
        }
        C3534g c3534g = this.f15294e;
        boolean z10 = c3534g.f15247j;
        if (z10) {
            C1446e c1446e2 = this.f15291b;
            if (c1446e2.f6028a) {
                C1445d[] c1445dArr = c1446e2.f6024W;
                C1445d c1445d = c1445dArr[2];
                C1445d c1445d2 = c1445d.f5977f;
                if (c1445d2 != null && c1445dArr[3].f5977f != null) {
                    if (c1446e2.m7839k0()) {
                        this.f15297h.f15243f = this.f15291b.f6024W[2].m7744f();
                        this.f15298i.f15243f = -this.f15291b.f6024W[3].m7744f();
                    } else {
                        C3533f c3533fM18752h = m18752h(this.f15291b.f6024W[2]);
                        if (c3533fM18752h != null) {
                            m18749b(this.f15297h, c3533fM18752h, this.f15291b.f6024W[2].m7744f());
                        }
                        C3533f c3533fM18752h2 = m18752h(this.f15291b.f6024W[3]);
                        if (c3533fM18752h2 != null) {
                            m18749b(this.f15298i, c3533fM18752h2, -this.f15291b.f6024W[3].m7744f());
                        }
                        this.f15297h.f15239b = true;
                        this.f15298i.f15239b = true;
                    }
                    if (this.f15291b.m7811Z()) {
                        m18749b(this.f15273k, this.f15297h, this.f15291b.m7851p());
                        return;
                    }
                    return;
                }
                if (c1445d2 != null) {
                    C3533f c3533fM18752h3 = m18752h(c1445d);
                    if (c3533fM18752h3 != null) {
                        m18749b(this.f15297h, c3533fM18752h3, this.f15291b.f6024W[2].m7744f());
                        m18749b(this.f15298i, this.f15297h, this.f15294e.f15244g);
                        if (this.f15291b.m7811Z()) {
                            m18749b(this.f15273k, this.f15297h, this.f15291b.m7851p());
                            return;
                        }
                        return;
                    }
                    return;
                }
                C1445d c1445d3 = c1445dArr[3];
                if (c1445d3.f5977f != null) {
                    C3533f c3533fM18752h4 = m18752h(c1445d3);
                    if (c3533fM18752h4 != null) {
                        m18749b(this.f15298i, c3533fM18752h4, -this.f15291b.f6024W[3].m7744f());
                        m18749b(this.f15297h, this.f15298i, -this.f15294e.f15244g);
                    }
                    if (this.f15291b.m7811Z()) {
                        m18749b(this.f15273k, this.f15297h, this.f15291b.m7851p());
                        return;
                    }
                    return;
                }
                C1445d c1445d4 = c1445dArr[4];
                if (c1445d4.f5977f != null) {
                    C3533f c3533fM18752h5 = m18752h(c1445d4);
                    if (c3533fM18752h5 != null) {
                        m18749b(this.f15273k, c3533fM18752h5, 0);
                        m18749b(this.f15297h, this.f15273k, -this.f15291b.m7851p());
                        m18749b(this.f15298i, this.f15297h, this.f15294e.f15244g);
                        return;
                    }
                    return;
                }
                if ((c1446e2 instanceof InterfaceC1450i) || c1446e2.m7781K() == null || this.f15291b.mo7849o(C1445d.a.CENTER).f5977f != null) {
                    return;
                }
                m18749b(this.f15297h, this.f15291b.m7781K().f6038f.f15297h, this.f15291b.m7809Y());
                m18749b(this.f15298i, this.f15297h, this.f15294e.f15244g);
                if (this.f15291b.m7811Z()) {
                    m18749b(this.f15273k, this.f15297h, this.f15291b.m7851p());
                    return;
                }
                return;
            }
        }
        if (z10 || this.f15293d != C1446e.b.MATCH_CONSTRAINT) {
            c3534g.m18713b(this);
        } else {
            C1446e c1446e3 = this.f15291b;
            int i10 = c1446e3.f6074x;
            if (i10 == 2) {
                C1446e c1446eM7781K3 = c1446e3.m7781K();
                if (c1446eM7781K3 != null) {
                    C3534g c3534g2 = c1446eM7781K3.f6038f.f15294e;
                    this.f15294e.f15249l.add(c3534g2);
                    c3534g2.f15248k.add(this.f15294e);
                    C3534g c3534g3 = this.f15294e;
                    c3534g3.f15239b = true;
                    c3534g3.f15248k.add(this.f15297h);
                    this.f15294e.f15248k.add(this.f15298i);
                }
            } else if (i10 == 3 && !c1446e3.m7839k0()) {
                C1446e c1446e4 = this.f15291b;
                if (c1446e4.f6072w != 3) {
                    C3534g c3534g4 = c1446e4.f6036e.f15294e;
                    this.f15294e.f15249l.add(c3534g4);
                    c3534g4.f15248k.add(this.f15294e);
                    C3534g c3534g5 = this.f15294e;
                    c3534g5.f15239b = true;
                    c3534g5.f15248k.add(this.f15297h);
                    this.f15294e.f15248k.add(this.f15298i);
                }
            }
        }
        C1446e c1446e5 = this.f15291b;
        C1445d[] c1445dArr2 = c1446e5.f6024W;
        C1445d c1445d5 = c1445dArr2[2];
        C1445d c1445d6 = c1445d5.f5977f;
        if (c1445d6 != null && c1445dArr2[3].f5977f != null) {
            if (c1446e5.m7839k0()) {
                this.f15297h.f15243f = this.f15291b.f6024W[2].m7744f();
                this.f15298i.f15243f = -this.f15291b.f6024W[3].m7744f();
            } else {
                C3533f c3533fM18752h6 = m18752h(this.f15291b.f6024W[2]);
                C3533f c3533fM18752h7 = m18752h(this.f15291b.f6024W[3]);
                if (c3533fM18752h6 != null) {
                    c3533fM18752h6.m18713b(this);
                }
                if (c3533fM18752h7 != null) {
                    c3533fM18752h7.m18713b(this);
                }
                this.f15299j = AbstractC3543p.b.CENTER;
            }
            if (this.f15291b.m7811Z()) {
                m18750c(this.f15273k, this.f15297h, 1, this.f15274l);
            }
        } else if (c1445d6 != null) {
            C3533f c3533fM18752h8 = m18752h(c1445d5);
            if (c3533fM18752h8 != null) {
                m18749b(this.f15297h, c3533fM18752h8, this.f15291b.f6024W[2].m7744f());
                m18750c(this.f15298i, this.f15297h, 1, this.f15294e);
                if (this.f15291b.m7811Z()) {
                    m18750c(this.f15273k, this.f15297h, 1, this.f15274l);
                }
                C1446e.b bVar2 = this.f15293d;
                C1446e.b bVar3 = C1446e.b.MATCH_CONSTRAINT;
                if (bVar2 == bVar3 && this.f15291b.m7866v() > 0.0f) {
                    C3539l c3539l = this.f15291b.f6036e;
                    if (c3539l.f15293d == bVar3) {
                        c3539l.f15294e.f15248k.add(this.f15294e);
                        this.f15294e.f15249l.add(this.f15291b.f6036e.f15294e);
                        this.f15294e.f15238a = this;
                    }
                }
            }
        } else {
            C1445d c1445d7 = c1445dArr2[3];
            if (c1445d7.f5977f != null) {
                C3533f c3533fM18752h9 = m18752h(c1445d7);
                if (c3533fM18752h9 != null) {
                    m18749b(this.f15298i, c3533fM18752h9, -this.f15291b.f6024W[3].m7744f());
                    m18750c(this.f15297h, this.f15298i, -1, this.f15294e);
                    if (this.f15291b.m7811Z()) {
                        m18750c(this.f15273k, this.f15297h, 1, this.f15274l);
                    }
                }
            } else {
                C1445d c1445d8 = c1445dArr2[4];
                if (c1445d8.f5977f != null) {
                    C3533f c3533fM18752h10 = m18752h(c1445d8);
                    if (c3533fM18752h10 != null) {
                        m18749b(this.f15273k, c3533fM18752h10, 0);
                        m18750c(this.f15297h, this.f15273k, -1, this.f15274l);
                        m18750c(this.f15298i, this.f15297h, 1, this.f15294e);
                    }
                } else if (!(c1446e5 instanceof InterfaceC1450i) && c1446e5.m7781K() != null) {
                    m18749b(this.f15297h, this.f15291b.m7781K().f6038f.f15297h, this.f15291b.m7809Y());
                    m18750c(this.f15298i, this.f15297h, 1, this.f15294e);
                    if (this.f15291b.m7811Z()) {
                        m18750c(this.f15273k, this.f15297h, 1, this.f15274l);
                    }
                    C1446e.b bVar4 = this.f15293d;
                    C1446e.b bVar5 = C1446e.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar5 && this.f15291b.m7866v() > 0.0f) {
                        C3539l c3539l2 = this.f15291b.f6036e;
                        if (c3539l2.f15293d == bVar5) {
                            c3539l2.f15294e.f15248k.add(this.f15294e);
                            this.f15294e.f15249l.add(this.f15291b.f6036e.f15294e);
                            this.f15294e.f15238a = this;
                        }
                    }
                }
            }
        }
        if (this.f15294e.f15249l.size() == 0) {
            this.f15294e.f15240c = true;
        }
    }

    @Override // p064d2.AbstractC3543p
    /* JADX INFO: renamed from: e */
    public void mo18692e() {
        C3533f c3533f = this.f15297h;
        if (c3533f.f15247j) {
            this.f15291b.m7850o1(c3533f.f15244g);
        }
    }

    @Override // p064d2.AbstractC3543p
    /* JADX INFO: renamed from: f */
    public void mo18693f() {
        this.f15292c = null;
        this.f15297h.m18714c();
        this.f15298i.m18714c();
        this.f15273k.m18714c();
        this.f15294e.m18714c();
        this.f15296g = false;
    }

    @Override // p064d2.AbstractC3543p
    /* JADX INFO: renamed from: m */
    public boolean mo18695m() {
        return this.f15293d != C1446e.b.MATCH_CONSTRAINT || this.f15291b.f6074x == 0;
    }

    /* JADX INFO: renamed from: q */
    public void m18738q() {
        this.f15296g = false;
        this.f15297h.m18714c();
        this.f15297h.f15247j = false;
        this.f15298i.m18714c();
        this.f15298i.f15247j = false;
        this.f15273k.m18714c();
        this.f15273k.f15247j = false;
        this.f15294e.f15247j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f15291b.m7862t();
    }
}
