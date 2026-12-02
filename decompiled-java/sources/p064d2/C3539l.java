package p064d2;

import p038c2.C1445d;
import p038c2.C1446e;
import p038c2.InterfaceC1450i;

/* JADX INFO: renamed from: d2.l */
/* JADX INFO: loaded from: classes.dex */
public class C3539l extends AbstractC3543p {

    /* JADX INFO: renamed from: k */
    public static int[] f15263k = new int[2];

    /* JADX INFO: renamed from: d2.l$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f15264a;

        static {
            int[] iArr = new int[AbstractC3543p.b.values().length];
            f15264a = iArr;
            try {
                iArr[AbstractC3543p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15264a[AbstractC3543p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15264a[AbstractC3543p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C3539l(C1446e c1446e) {
        super(c1446e);
        this.f15297h.f15242e = C3533f.a.LEFT;
        this.f15298i.f15242e = C3533f.a.RIGHT;
        this.f15295f = 0;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:124:0x02d9  */
    @Override // p064d2.AbstractC3543p, p064d2.InterfaceC3531d
    /* JADX INFO: renamed from: a */
    public void mo18690a(InterfaceC3531d interfaceC3531d) {
        int iM18751g;
        int i10;
        int iM18751g2;
        float f10;
        float fM7866v;
        float fM7866v2;
        int i11;
        int i12 = a.f15264a[this.f15299j.ordinal()];
        if (i12 == 1) {
            m18758p(interfaceC3531d);
        } else if (i12 == 2) {
            m18757o(interfaceC3531d);
        } else if (i12 == 3) {
            C1446e c1446e = this.f15291b;
            m18756n(interfaceC3531d, c1446e.f6016O, c1446e.f6018Q, 0);
            return;
        }
        if (!this.f15294e.f15247j && this.f15293d == C1446e.b.MATCH_CONSTRAINT) {
            C1446e c1446e2 = this.f15291b;
            int i13 = c1446e2.f6072w;
            if (i13 == 2) {
                C1446e c1446eM7781K = c1446e2.m7781K();
                if (c1446eM7781K != null) {
                    C3534g c3534g = c1446eM7781K.f6036e.f15294e;
                    if (c3534g.f15247j) {
                        this.f15294e.mo18715d((int) ((c3534g.f15244g * this.f15291b.f5994B) + 0.5f));
                    }
                }
            } else if (i13 == 3) {
                int i14 = c1446e2.f6074x;
                if (i14 == 0 || i14 == 3) {
                    C3541n c3541n = c1446e2.f6038f;
                    C3533f c3533f = c3541n.f15297h;
                    C3533f c3533f2 = c3541n.f15298i;
                    boolean z10 = c1446e2.f6016O.f5977f != null;
                    boolean z11 = c1446e2.f6017P.f5977f != null;
                    boolean z12 = c1446e2.f6018Q.f5977f != null;
                    boolean z13 = c1446e2.f6019R.f5977f != null;
                    int iM7868w = c1446e2.m7868w();
                    if (z10 && z11 && z12 && z13) {
                        float fM7866v3 = this.f15291b.m7866v();
                        if (c3533f.f15247j && c3533f2.f15247j) {
                            C3533f c3533f3 = this.f15297h;
                            if (c3533f3.f15240c && this.f15298i.f15240c) {
                                m18732q(f15263k, this.f15297h.f15243f + c3533f3.f15249l.get(0).f15244g, this.f15298i.f15249l.get(0).f15244g - this.f15298i.f15243f, c3533f.f15243f + c3533f.f15244g, c3533f2.f15244g - c3533f2.f15243f, fM7866v3, iM7868w);
                                this.f15294e.mo18715d(f15263k[0]);
                                this.f15291b.f6038f.f15294e.mo18715d(f15263k[1]);
                                return;
                            }
                            return;
                        }
                        C3533f c3533f4 = this.f15297h;
                        if (c3533f4.f15247j) {
                            C3533f c3533f5 = this.f15298i;
                            if (c3533f5.f15247j) {
                                if (!c3533f.f15240c || !c3533f2.f15240c) {
                                    return;
                                }
                                m18732q(f15263k, c3533f4.f15244g + c3533f4.f15243f, c3533f5.f15244g - c3533f5.f15243f, c3533f.f15243f + c3533f.f15249l.get(0).f15244g, c3533f2.f15249l.get(0).f15244g - c3533f2.f15243f, fM7866v3, iM7868w);
                                this.f15294e.mo18715d(f15263k[0]);
                                this.f15291b.f6038f.f15294e.mo18715d(f15263k[1]);
                            }
                        }
                        C3533f c3533f6 = this.f15297h;
                        if (!c3533f6.f15240c || !this.f15298i.f15240c || !c3533f.f15240c || !c3533f2.f15240c) {
                            return;
                        }
                        m18732q(f15263k, this.f15297h.f15243f + c3533f6.f15249l.get(0).f15244g, this.f15298i.f15249l.get(0).f15244g - this.f15298i.f15243f, c3533f.f15243f + c3533f.f15249l.get(0).f15244g, c3533f2.f15249l.get(0).f15244g - c3533f2.f15243f, fM7866v3, iM7868w);
                        this.f15294e.mo18715d(f15263k[0]);
                        this.f15291b.f6038f.f15294e.mo18715d(f15263k[1]);
                    } else if (z10 && z12) {
                        if (!this.f15297h.f15240c || !this.f15298i.f15240c) {
                            return;
                        }
                        float fM7866v4 = this.f15291b.m7866v();
                        int i15 = this.f15297h.f15249l.get(0).f15244g + this.f15297h.f15243f;
                        int i16 = this.f15298i.f15249l.get(0).f15244g - this.f15298i.f15243f;
                        if (iM7868w == -1 || iM7868w == 0) {
                            int iM18751g3 = m18751g(i16 - i15, 0);
                            int i17 = (int) ((iM18751g3 * fM7866v4) + 0.5f);
                            int iM18751g4 = m18751g(i17, 1);
                            if (i17 != iM18751g4) {
                                iM18751g3 = (int) ((iM18751g4 / fM7866v4) + 0.5f);
                            }
                            this.f15294e.mo18715d(iM18751g3);
                            this.f15291b.f6038f.f15294e.mo18715d(iM18751g4);
                        } else if (iM7868w == 1) {
                            int iM18751g5 = m18751g(i16 - i15, 0);
                            int i18 = (int) ((iM18751g5 / fM7866v4) + 0.5f);
                            int iM18751g6 = m18751g(i18, 1);
                            if (i18 != iM18751g6) {
                                iM18751g5 = (int) ((iM18751g6 * fM7866v4) + 0.5f);
                            }
                            this.f15294e.mo18715d(iM18751g5);
                            this.f15291b.f6038f.f15294e.mo18715d(iM18751g6);
                        }
                    } else if (z11 && z13) {
                        if (!c3533f.f15240c || !c3533f2.f15240c) {
                            return;
                        }
                        float fM7866v5 = this.f15291b.m7866v();
                        int i19 = c3533f.f15249l.get(0).f15244g + c3533f.f15243f;
                        int i20 = c3533f2.f15249l.get(0).f15244g - c3533f2.f15243f;
                        if (iM7868w == -1) {
                            iM18751g = m18751g(i20 - i19, 1);
                            i10 = (int) ((iM18751g / fM7866v5) + 0.5f);
                            iM18751g2 = m18751g(i10, 0);
                            if (i10 != iM18751g2) {
                                iM18751g = (int) ((iM18751g2 * fM7866v5) + 0.5f);
                            }
                            this.f15294e.mo18715d(iM18751g2);
                            this.f15291b.f6038f.f15294e.mo18715d(iM18751g);
                        } else if (iM7868w == 0) {
                            int iM18751g7 = m18751g(i20 - i19, 1);
                            int i21 = (int) ((iM18751g7 * fM7866v5) + 0.5f);
                            int iM18751g8 = m18751g(i21, 0);
                            if (i21 != iM18751g8) {
                                iM18751g7 = (int) ((iM18751g8 / fM7866v5) + 0.5f);
                            }
                            this.f15294e.mo18715d(iM18751g8);
                            this.f15291b.f6038f.f15294e.mo18715d(iM18751g7);
                        } else if (iM7868w == 1) {
                            iM18751g = m18751g(i20 - i19, 1);
                            i10 = (int) ((iM18751g / fM7866v5) + 0.5f);
                            iM18751g2 = m18751g(i10, 0);
                            if (i10 != iM18751g2) {
                                iM18751g = (int) ((iM18751g2 * fM7866v5) + 0.5f);
                            }
                            this.f15294e.mo18715d(iM18751g2);
                            this.f15291b.f6038f.f15294e.mo18715d(iM18751g);
                        }
                    }
                } else {
                    int iM7868w2 = c1446e2.m7868w();
                    if (iM7868w2 != -1) {
                        if (iM7868w2 == 0) {
                            C1446e c1446e3 = this.f15291b;
                            fM7866v2 = c1446e3.f6038f.f15294e.f15244g / c1446e3.m7866v();
                            i11 = (int) (fM7866v2 + 0.5f);
                        } else if (iM7868w2 != 1) {
                            i11 = 0;
                        } else {
                            C1446e c1446e4 = this.f15291b;
                            f10 = c1446e4.f6038f.f15294e.f15244g;
                            fM7866v = c1446e4.m7866v();
                        }
                        this.f15294e.mo18715d(i11);
                    } else {
                        C1446e c1446e5 = this.f15291b;
                        f10 = c1446e5.f6038f.f15294e.f15244g;
                        fM7866v = c1446e5.m7866v();
                    }
                    fM7866v2 = f10 * fM7866v;
                    i11 = (int) (fM7866v2 + 0.5f);
                    this.f15294e.mo18715d(i11);
                }
            }
        }
        C3533f c3533f7 = this.f15297h;
        if (c3533f7.f15240c) {
            C3533f c3533f8 = this.f15298i;
            if (c3533f8.f15240c) {
                if (c3533f7.f15247j && c3533f8.f15247j && this.f15294e.f15247j) {
                    return;
                }
                if (!this.f15294e.f15247j && this.f15293d == C1446e.b.MATCH_CONSTRAINT) {
                    C1446e c1446e6 = this.f15291b;
                    if (c1446e6.f6072w == 0 && !c1446e6.m7833i0()) {
                        C3533f c3533f9 = this.f15297h.f15249l.get(0);
                        C3533f c3533f10 = this.f15298i.f15249l.get(0);
                        int i22 = c3533f9.f15244g;
                        C3533f c3533f11 = this.f15297h;
                        int i23 = i22 + c3533f11.f15243f;
                        int i24 = c3533f10.f15244g + this.f15298i.f15243f;
                        c3533f11.mo18715d(i23);
                        this.f15298i.mo18715d(i24);
                        this.f15294e.mo18715d(i24 - i23);
                        return;
                    }
                }
                if (!this.f15294e.f15247j && this.f15293d == C1446e.b.MATCH_CONSTRAINT && this.f15290a == 1 && this.f15297h.f15249l.size() > 0 && this.f15298i.f15249l.size() > 0) {
                    int iMin = Math.min((this.f15298i.f15249l.get(0).f15244g + this.f15298i.f15243f) - (this.f15297h.f15249l.get(0).f15244g + this.f15297h.f15243f), this.f15294e.f15259m);
                    C1446e c1446e7 = this.f15291b;
                    int i25 = c1446e7.f5992A;
                    int iMax = Math.max(c1446e7.f6078z, iMin);
                    if (i25 > 0) {
                        iMax = Math.min(i25, iMax);
                    }
                    this.f15294e.mo18715d(iMax);
                }
                if (this.f15294e.f15247j) {
                    C3533f c3533f12 = this.f15297h.f15249l.get(0);
                    C3533f c3533f13 = this.f15298i.f15249l.get(0);
                    int i26 = c3533f12.f15244g + this.f15297h.f15243f;
                    int i27 = c3533f13.f15244g + this.f15298i.f15243f;
                    float fM7872y = this.f15291b.m7872y();
                    if (c3533f12 == c3533f13) {
                        i26 = c3533f12.f15244g;
                        i27 = c3533f13.f15244g;
                        fM7872y = 0.5f;
                    }
                    this.f15297h.mo18715d((int) (i26 + 0.5f + (((i27 - i26) - this.f15294e.f15244g) * fM7872y)));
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
            this.f15294e.mo18715d(c1446e.m7805W());
        }
        if (this.f15294e.f15247j) {
            C1446e.b bVar = this.f15293d;
            C1446e.b bVar2 = C1446e.b.MATCH_PARENT;
            if (bVar == bVar2 && (c1446eM7781K = this.f15291b.m7781K()) != null && (c1446eM7781K.m7761A() == C1446e.b.FIXED || c1446eM7781K.m7761A() == bVar2)) {
                m18749b(this.f15297h, c1446eM7781K.f6036e.f15297h, this.f15291b.f6016O.m7744f());
                m18749b(this.f15298i, c1446eM7781K.f6036e.f15298i, -this.f15291b.f6018Q.m7744f());
                return;
            }
        } else {
            C1446e.b bVarM7761A = this.f15291b.m7761A();
            this.f15293d = bVarM7761A;
            if (bVarM7761A != C1446e.b.MATCH_CONSTRAINT) {
                C1446e.b bVar3 = C1446e.b.MATCH_PARENT;
                if (bVarM7761A == bVar3 && (c1446eM7781K2 = this.f15291b.m7781K()) != null && (c1446eM7781K2.m7761A() == C1446e.b.FIXED || c1446eM7781K2.m7761A() == bVar3)) {
                    int iM7805W = (c1446eM7781K2.m7805W() - this.f15291b.f6016O.m7744f()) - this.f15291b.f6018Q.m7744f();
                    m18749b(this.f15297h, c1446eM7781K2.f6036e.f15297h, this.f15291b.f6016O.m7744f());
                    m18749b(this.f15298i, c1446eM7781K2.f6036e.f15298i, -this.f15291b.f6018Q.m7744f());
                    this.f15294e.mo18715d(iM7805W);
                    return;
                }
                if (this.f15293d == C1446e.b.FIXED) {
                    this.f15294e.mo18715d(this.f15291b.m7805W());
                }
            }
        }
        C3534g c3534g = this.f15294e;
        if (c3534g.f15247j) {
            C1446e c1446e2 = this.f15291b;
            if (c1446e2.f6028a) {
                C1445d[] c1445dArr = c1446e2.f6024W;
                C1445d c1445d = c1445dArr[0];
                C1445d c1445d2 = c1445d.f5977f;
                if (c1445d2 != null && c1445dArr[1].f5977f != null) {
                    if (c1446e2.m7833i0()) {
                        this.f15297h.f15243f = this.f15291b.f6024W[0].m7744f();
                        this.f15298i.f15243f = -this.f15291b.f6024W[1].m7744f();
                        return;
                    }
                    C3533f c3533fM18752h = m18752h(this.f15291b.f6024W[0]);
                    if (c3533fM18752h != null) {
                        m18749b(this.f15297h, c3533fM18752h, this.f15291b.f6024W[0].m7744f());
                    }
                    C3533f c3533fM18752h2 = m18752h(this.f15291b.f6024W[1]);
                    if (c3533fM18752h2 != null) {
                        m18749b(this.f15298i, c3533fM18752h2, -this.f15291b.f6024W[1].m7744f());
                    }
                    this.f15297h.f15239b = true;
                    this.f15298i.f15239b = true;
                    return;
                }
                if (c1445d2 != null) {
                    C3533f c3533fM18752h3 = m18752h(c1445d);
                    if (c3533fM18752h3 != null) {
                        m18749b(this.f15297h, c3533fM18752h3, this.f15291b.f6024W[0].m7744f());
                        m18749b(this.f15298i, this.f15297h, this.f15294e.f15244g);
                        return;
                    }
                    return;
                }
                C1445d c1445d3 = c1445dArr[1];
                if (c1445d3.f5977f != null) {
                    C3533f c3533fM18752h4 = m18752h(c1445d3);
                    if (c3533fM18752h4 != null) {
                        m18749b(this.f15298i, c3533fM18752h4, -this.f15291b.f6024W[1].m7744f());
                        m18749b(this.f15297h, this.f15298i, -this.f15294e.f15244g);
                        return;
                    }
                    return;
                }
                if ((c1446e2 instanceof InterfaceC1450i) || c1446e2.m7781K() == null || this.f15291b.mo7849o(C1445d.a.CENTER).f5977f != null) {
                    return;
                }
                m18749b(this.f15297h, this.f15291b.m7781K().f6036e.f15297h, this.f15291b.m7807X());
                m18749b(this.f15298i, this.f15297h, this.f15294e.f15244g);
                return;
            }
        }
        if (this.f15293d == C1446e.b.MATCH_CONSTRAINT) {
            C1446e c1446e3 = this.f15291b;
            int i10 = c1446e3.f6072w;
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
            } else if (i10 == 3) {
                if (c1446e3.f6074x == 3) {
                    this.f15297h.f15238a = this;
                    this.f15298i.f15238a = this;
                    C3541n c3541n = c1446e3.f6038f;
                    c3541n.f15297h.f15238a = this;
                    c3541n.f15298i.f15238a = this;
                    c3534g.f15238a = this;
                    if (c1446e3.m7839k0()) {
                        this.f15294e.f15249l.add(this.f15291b.f6038f.f15294e);
                        this.f15291b.f6038f.f15294e.f15248k.add(this.f15294e);
                        C3541n c3541n2 = this.f15291b.f6038f;
                        c3541n2.f15294e.f15238a = this;
                        this.f15294e.f15249l.add(c3541n2.f15297h);
                        this.f15294e.f15249l.add(this.f15291b.f6038f.f15298i);
                        this.f15291b.f6038f.f15297h.f15248k.add(this.f15294e);
                        this.f15291b.f6038f.f15298i.f15248k.add(this.f15294e);
                    } else if (this.f15291b.m7833i0()) {
                        this.f15291b.f6038f.f15294e.f15249l.add(this.f15294e);
                        this.f15294e.f15248k.add(this.f15291b.f6038f.f15294e);
                    } else {
                        this.f15291b.f6038f.f15294e.f15249l.add(this.f15294e);
                    }
                } else {
                    C3534g c3534g4 = c1446e3.f6038f.f15294e;
                    c3534g.f15249l.add(c3534g4);
                    c3534g4.f15248k.add(this.f15294e);
                    this.f15291b.f6038f.f15297h.f15248k.add(this.f15294e);
                    this.f15291b.f6038f.f15298i.f15248k.add(this.f15294e);
                    C3534g c3534g5 = this.f15294e;
                    c3534g5.f15239b = true;
                    c3534g5.f15248k.add(this.f15297h);
                    this.f15294e.f15248k.add(this.f15298i);
                    this.f15297h.f15249l.add(this.f15294e);
                    this.f15298i.f15249l.add(this.f15294e);
                }
            }
        }
        C1446e c1446e4 = this.f15291b;
        C1445d[] c1445dArr2 = c1446e4.f6024W;
        C1445d c1445d4 = c1445dArr2[0];
        C1445d c1445d5 = c1445d4.f5977f;
        if (c1445d5 != null && c1445dArr2[1].f5977f != null) {
            if (c1446e4.m7833i0()) {
                this.f15297h.f15243f = this.f15291b.f6024W[0].m7744f();
                this.f15298i.f15243f = -this.f15291b.f6024W[1].m7744f();
                return;
            }
            C3533f c3533fM18752h5 = m18752h(this.f15291b.f6024W[0]);
            C3533f c3533fM18752h6 = m18752h(this.f15291b.f6024W[1]);
            if (c3533fM18752h5 != null) {
                c3533fM18752h5.m18713b(this);
            }
            if (c3533fM18752h6 != null) {
                c3533fM18752h6.m18713b(this);
            }
            this.f15299j = AbstractC3543p.b.CENTER;
            return;
        }
        if (c1445d5 != null) {
            C3533f c3533fM18752h7 = m18752h(c1445d4);
            if (c3533fM18752h7 != null) {
                m18749b(this.f15297h, c3533fM18752h7, this.f15291b.f6024W[0].m7744f());
                m18750c(this.f15298i, this.f15297h, 1, this.f15294e);
                return;
            }
            return;
        }
        C1445d c1445d6 = c1445dArr2[1];
        if (c1445d6.f5977f != null) {
            C3533f c3533fM18752h8 = m18752h(c1445d6);
            if (c3533fM18752h8 != null) {
                m18749b(this.f15298i, c3533fM18752h8, -this.f15291b.f6024W[1].m7744f());
                m18750c(this.f15297h, this.f15298i, -1, this.f15294e);
                return;
            }
            return;
        }
        if ((c1446e4 instanceof InterfaceC1450i) || c1446e4.m7781K() == null) {
            return;
        }
        m18749b(this.f15297h, this.f15291b.m7781K().f6036e.f15297h, this.f15291b.m7807X());
        m18750c(this.f15298i, this.f15297h, 1, this.f15294e);
    }

    @Override // p064d2.AbstractC3543p
    /* JADX INFO: renamed from: e */
    public void mo18692e() {
        C3533f c3533f = this.f15297h;
        if (c3533f.f15247j) {
            this.f15291b.m7848n1(c3533f.f15244g);
        }
    }

    @Override // p064d2.AbstractC3543p
    /* JADX INFO: renamed from: f */
    public void mo18693f() {
        this.f15292c = null;
        this.f15297h.m18714c();
        this.f15298i.m18714c();
        this.f15294e.m18714c();
        this.f15296g = false;
    }

    @Override // p064d2.AbstractC3543p
    /* JADX INFO: renamed from: m */
    public boolean mo18695m() {
        return this.f15293d != C1446e.b.MATCH_CONSTRAINT || this.f15291b.f6072w == 0;
    }

    /* JADX INFO: renamed from: q */
    public final void m18732q(int[] iArr, int i10, int i11, int i12, int i13, float f10, int i14) {
        int i15 = i11 - i10;
        int i16 = i13 - i12;
        if (i14 != -1) {
            if (i14 == 0) {
                iArr[0] = (int) ((i16 * f10) + 0.5f);
                iArr[1] = i16;
                return;
            } else {
                if (i14 != 1) {
                    return;
                }
                iArr[0] = i15;
                iArr[1] = (int) ((i15 * f10) + 0.5f);
                return;
            }
        }
        int i17 = (int) ((i16 * f10) + 0.5f);
        int i18 = (int) ((i15 / f10) + 0.5f);
        if (i17 <= i15) {
            iArr[0] = i17;
            iArr[1] = i16;
        } else if (i18 <= i16) {
            iArr[0] = i15;
            iArr[1] = i18;
        }
    }

    /* JADX INFO: renamed from: r */
    public void m18733r() {
        this.f15296g = false;
        this.f15297h.m18714c();
        this.f15297h.f15247j = false;
        this.f15298i.m18714c();
        this.f15298i.f15247j = false;
        this.f15294e.f15247j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f15291b.m7862t();
    }
}
