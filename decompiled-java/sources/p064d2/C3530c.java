package p064d2;

import java.util.ArrayList;
import p038c2.C1445d;
import p038c2.C1446e;
import p038c2.C1447f;

/* JADX INFO: renamed from: d2.c */
/* JADX INFO: loaded from: classes.dex */
public class C3530c extends AbstractC3543p {

    /* JADX INFO: renamed from: k */
    public ArrayList<AbstractC3543p> f15227k;

    /* JADX INFO: renamed from: l */
    public int f15228l;

    public C3530c(C1446e c1446e, int i10) {
        super(c1446e);
        this.f15227k = new ArrayList<>();
        this.f15295f = i10;
        m18696q();
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0160  */
    @Override // p064d2.AbstractC3543p, p064d2.InterfaceC3531d
    /* JADX INFO: renamed from: a */
    public void mo18690a(InterfaceC3531d interfaceC3531d) {
        int i10;
        int i11;
        boolean z10;
        float f10;
        float f11;
        int i12;
        int i13;
        int i14;
        int i15;
        float f12;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z11;
        if (this.f15297h.f15247j && this.f15298i.f15247j) {
            C1446e c1446eM7781K = this.f15291b.m7781K();
            boolean zM7895R1 = c1446eM7781K instanceof C1447f ? ((C1447f) c1446eM7781K).m7895R1() : false;
            int i20 = this.f15298i.f15244g - this.f15297h.f15244g;
            int size = this.f15227k.size();
            int i21 = 0;
            while (true) {
                i10 = -1;
                i11 = 8;
                if (i21 >= size) {
                    i21 = -1;
                    break;
                } else if (this.f15227k.get(i21).f15291b.m7803V() != 8) {
                    break;
                } else {
                    i21++;
                }
            }
            int i22 = size - 1;
            for (int i23 = i22; i23 >= 0; i23--) {
                if (this.f15227k.get(i23).f15291b.m7803V() != 8) {
                    i10 = i23;
                    break;
                }
            }
            int i24 = 0;
            while (true) {
                if (i24 >= 2) {
                    z10 = zM7895R1;
                    f10 = 0.0f;
                    f11 = 0.0f;
                    i12 = 0;
                    i13 = 0;
                    i14 = 0;
                    break;
                }
                int i25 = 0;
                i13 = 0;
                i14 = 0;
                int i26 = 0;
                f11 = 0.0f;
                while (i25 < size) {
                    AbstractC3543p abstractC3543p = this.f15227k.get(i25);
                    if (abstractC3543p.f15291b.m7803V() == i11) {
                        z11 = zM7895R1;
                    } else {
                        i26++;
                        if (i25 > 0 && i25 >= i21) {
                            i13 += abstractC3543p.f15297h.f15243f;
                        }
                        C3534g c3534g = abstractC3543p.f15294e;
                        int i27 = c3534g.f15244g;
                        boolean z12 = abstractC3543p.f15293d != C1446e.b.MATCH_CONSTRAINT;
                        if (z12) {
                            int i28 = this.f15295f;
                            if (i28 == 0 && !abstractC3543p.f15291b.f6036e.f15294e.f15247j) {
                                return;
                            }
                            if (i28 == 1 && !abstractC3543p.f15291b.f6038f.f15294e.f15247j) {
                                return;
                            } else {
                                z11 = zM7895R1;
                            }
                        } else {
                            z11 = zM7895R1;
                            if (abstractC3543p.f15290a == 1 && i24 == 0) {
                                i27 = c3534g.f15259m;
                                i14++;
                            } else if (c3534g.f15247j) {
                            }
                            z12 = true;
                        }
                        if (z12) {
                            i13 += i27;
                        } else {
                            i14++;
                            float f13 = abstractC3543p.f15291b.f5999D0[this.f15295f];
                            if (f13 >= 0.0f) {
                                f11 += f13;
                            }
                        }
                        if (i25 < i22 && i25 < i10) {
                            i13 += -abstractC3543p.f15298i.f15243f;
                        }
                    }
                    i25++;
                    zM7895R1 = z11;
                    i11 = 8;
                }
                z10 = zM7895R1;
                f10 = 0.0f;
                if (i13 < i20 || i14 == 0) {
                    i12 = i26;
                    break;
                } else {
                    i24++;
                    zM7895R1 = z10;
                    i11 = 8;
                }
            }
            int i29 = this.f15297h.f15244g;
            if (z10) {
                i29 = this.f15298i.f15244g;
            }
            float f14 = 0.5f;
            if (i13 > i20) {
                i29 = z10 ? i29 + ((int) (((i13 - i20) / 2.0f) + 0.5f)) : i29 - ((int) (((i13 - i20) / 2.0f) + 0.5f));
            }
            if (i14 > 0) {
                float f15 = i20 - i13;
                int i30 = (int) ((f15 / i14) + 0.5f);
                int i31 = 0;
                int i32 = 0;
                while (i31 < size) {
                    AbstractC3543p abstractC3543p2 = this.f15227k.get(i31);
                    float f16 = f14;
                    int i33 = i29;
                    if (abstractC3543p2.f15291b.m7803V() != 8 && abstractC3543p2.f15293d == C1446e.b.MATCH_CONSTRAINT) {
                        C3534g c3534g2 = abstractC3543p2.f15294e;
                        if (c3534g2.f15247j) {
                            i30 = i30;
                            i32 = i32;
                        } else {
                            int i34 = f11 > f10 ? (int) (((abstractC3543p2.f15291b.f5999D0[this.f15295f] * f15) / f11) + f16) : i30;
                            if (this.f15295f == 0) {
                                C1446e c1446e = abstractC3543p2.f15291b;
                                i18 = c1446e.f5992A;
                                i19 = c1446e.f6078z;
                            } else {
                                C1446e c1446e2 = abstractC3543p2.f15291b;
                                i18 = c1446e2.f5998D;
                                i19 = c1446e2.f5996C;
                            }
                            int i35 = i32;
                            int iMax = Math.max(i19, abstractC3543p2.f15290a == 1 ? Math.min(i34, c3534g2.f15259m) : i34);
                            if (i18 > 0) {
                                iMax = Math.min(i18, iMax);
                            }
                            if (iMax != i34) {
                                i32 = i35 + 1;
                                i34 = iMax;
                            } else {
                                i32 = i35;
                            }
                            abstractC3543p2.f15294e.mo18715d(i34);
                        }
                    } else {
                        i30 = i30;
                        i32 = i32;
                    }
                    i31++;
                    f14 = f16;
                    i29 = i33;
                    f15 = f15;
                    i30 = i30;
                }
                i15 = i29;
                f12 = f14;
                int i36 = i32;
                if (i36 > 0) {
                    i14 -= i36;
                    i13 = 0;
                    for (int i37 = 0; i37 < size; i37++) {
                        AbstractC3543p abstractC3543p3 = this.f15227k.get(i37);
                        if (abstractC3543p3.f15291b.m7803V() != 8) {
                            if (i37 > 0 && i37 >= i21) {
                                i13 += abstractC3543p3.f15297h.f15243f;
                            }
                            i13 += abstractC3543p3.f15294e.f15244g;
                            if (i37 < i22 && i37 < i10) {
                                i13 += -abstractC3543p3.f15298i.f15243f;
                            }
                        }
                    }
                }
                i17 = 2;
                if (this.f15228l == 2 && i36 == 0) {
                    i16 = 0;
                    this.f15228l = 0;
                } else {
                    i16 = 0;
                }
            } else {
                i15 = i29;
                f12 = 0.5f;
                i16 = 0;
                i17 = 2;
            }
            if (i13 > i20) {
                this.f15228l = i17;
            }
            if (i12 > 0 && i14 == 0 && i21 == i10) {
                this.f15228l = i17;
            }
            int i38 = this.f15228l;
            if (i38 == 1) {
                int i39 = i12 > 1 ? (i20 - i13) / (i12 - 1) : i12 == 1 ? (i20 - i13) / 2 : i16;
                if (i14 > 0) {
                    i39 = i16;
                }
                int i40 = i15;
                while (i16 < size) {
                    AbstractC3543p abstractC3543p4 = this.f15227k.get(z10 ? size - (i16 + 1) : i16);
                    if (abstractC3543p4.f15291b.m7803V() == 8) {
                        abstractC3543p4.f15297h.mo18715d(i40);
                        abstractC3543p4.f15298i.mo18715d(i40);
                    } else {
                        if (i16 > 0) {
                            i40 = z10 ? i40 - i39 : i40 + i39;
                        }
                        if (i16 > 0 && i16 >= i21) {
                            i40 = z10 ? i40 - abstractC3543p4.f15297h.f15243f : i40 + abstractC3543p4.f15297h.f15243f;
                        }
                        if (z10) {
                            abstractC3543p4.f15298i.mo18715d(i40);
                        } else {
                            abstractC3543p4.f15297h.mo18715d(i40);
                        }
                        C3534g c3534g3 = abstractC3543p4.f15294e;
                        int i41 = c3534g3.f15244g;
                        if (abstractC3543p4.f15293d == C1446e.b.MATCH_CONSTRAINT && abstractC3543p4.f15290a == 1) {
                            i41 = c3534g3.f15259m;
                        }
                        i40 = z10 ? i40 - i41 : i40 + i41;
                        if (z10) {
                            abstractC3543p4.f15297h.mo18715d(i40);
                        } else {
                            abstractC3543p4.f15298i.mo18715d(i40);
                        }
                        abstractC3543p4.f15296g = true;
                        if (i16 < i22 && i16 < i10) {
                            i40 = z10 ? i40 - (-abstractC3543p4.f15298i.f15243f) : i40 + (-abstractC3543p4.f15298i.f15243f);
                        }
                    }
                    i16++;
                }
                return;
            }
            if (i38 == 0) {
                int i42 = (i20 - i13) / (i12 + 1);
                if (i14 > 0) {
                    i42 = i16;
                }
                int i43 = i15;
                while (i16 < size) {
                    AbstractC3543p abstractC3543p5 = this.f15227k.get(z10 ? size - (i16 + 1) : i16);
                    if (abstractC3543p5.f15291b.m7803V() == 8) {
                        abstractC3543p5.f15297h.mo18715d(i43);
                        abstractC3543p5.f15298i.mo18715d(i43);
                    } else {
                        int i44 = z10 ? i43 - i42 : i43 + i42;
                        if (i16 > 0 && i16 >= i21) {
                            i44 = z10 ? i44 - abstractC3543p5.f15297h.f15243f : i44 + abstractC3543p5.f15297h.f15243f;
                        }
                        if (z10) {
                            abstractC3543p5.f15298i.mo18715d(i44);
                        } else {
                            abstractC3543p5.f15297h.mo18715d(i44);
                        }
                        C3534g c3534g4 = abstractC3543p5.f15294e;
                        int iMin = c3534g4.f15244g;
                        if (abstractC3543p5.f15293d == C1446e.b.MATCH_CONSTRAINT && abstractC3543p5.f15290a == 1) {
                            iMin = Math.min(iMin, c3534g4.f15259m);
                        }
                        i43 = z10 ? i44 - iMin : i44 + iMin;
                        if (z10) {
                            abstractC3543p5.f15297h.mo18715d(i43);
                        } else {
                            abstractC3543p5.f15298i.mo18715d(i43);
                        }
                        if (i16 < i22 && i16 < i10) {
                            i43 = z10 ? i43 - (-abstractC3543p5.f15298i.f15243f) : i43 + (-abstractC3543p5.f15298i.f15243f);
                        }
                    }
                    i16++;
                }
                return;
            }
            if (i38 == 2) {
                float fM7872y = this.f15295f == 0 ? this.f15291b.m7872y() : this.f15291b.m7795R();
                if (z10) {
                    fM7872y = 1.0f - fM7872y;
                }
                int i45 = (int) (((i20 - i13) * fM7872y) + f12);
                if (i45 < 0 || i14 > 0) {
                    i45 = i16;
                }
                int i46 = z10 ? i15 - i45 : i15 + i45;
                while (i16 < size) {
                    AbstractC3543p abstractC3543p6 = this.f15227k.get(z10 ? size - (i16 + 1) : i16);
                    if (abstractC3543p6.f15291b.m7803V() == 8) {
                        abstractC3543p6.f15297h.mo18715d(i46);
                        abstractC3543p6.f15298i.mo18715d(i46);
                    } else {
                        if (i16 > 0 && i16 >= i21) {
                            i46 = z10 ? i46 - abstractC3543p6.f15297h.f15243f : i46 + abstractC3543p6.f15297h.f15243f;
                        }
                        if (z10) {
                            abstractC3543p6.f15298i.mo18715d(i46);
                        } else {
                            abstractC3543p6.f15297h.mo18715d(i46);
                        }
                        C3534g c3534g5 = abstractC3543p6.f15294e;
                        int i47 = c3534g5.f15244g;
                        if (abstractC3543p6.f15293d == C1446e.b.MATCH_CONSTRAINT && abstractC3543p6.f15290a == 1) {
                            i47 = c3534g5.f15259m;
                        }
                        i46 = z10 ? i46 - i47 : i46 + i47;
                        if (z10) {
                            abstractC3543p6.f15297h.mo18715d(i46);
                        } else {
                            abstractC3543p6.f15298i.mo18715d(i46);
                        }
                        if (i16 < i22 && i16 < i10) {
                            i46 = z10 ? i46 - (-abstractC3543p6.f15298i.f15243f) : i46 + (-abstractC3543p6.f15298i.f15243f);
                        }
                    }
                    i16++;
                }
            }
        }
    }

    @Override // p064d2.AbstractC3543p
    /* JADX INFO: renamed from: d */
    public void mo18691d() {
        ArrayList<AbstractC3543p> arrayList = this.f15227k;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            AbstractC3543p abstractC3543p = arrayList.get(i10);
            i10++;
            abstractC3543p.mo18691d();
        }
        int size2 = this.f15227k.size();
        if (size2 < 1) {
            return;
        }
        C1446e c1446e = this.f15227k.get(0).f15291b;
        C1446e c1446e2 = this.f15227k.get(size2 - 1).f15291b;
        if (this.f15295f == 0) {
            C1445d c1445d = c1446e.f6016O;
            C1445d c1445d2 = c1446e2.f6018Q;
            C3533f c3533fM18753i = m18753i(c1445d, 0);
            int iM7744f = c1445d.m7744f();
            C1446e c1446eM18697r = m18697r();
            if (c1446eM18697r != null) {
                iM7744f = c1446eM18697r.f6016O.m7744f();
            }
            if (c3533fM18753i != null) {
                m18749b(this.f15297h, c3533fM18753i, iM7744f);
            }
            C3533f c3533fM18753i2 = m18753i(c1445d2, 0);
            int iM7744f2 = c1445d2.m7744f();
            C1446e c1446eM18698s = m18698s();
            if (c1446eM18698s != null) {
                iM7744f2 = c1446eM18698s.f6018Q.m7744f();
            }
            if (c3533fM18753i2 != null) {
                m18749b(this.f15298i, c3533fM18753i2, -iM7744f2);
            }
        } else {
            C1445d c1445d3 = c1446e.f6017P;
            C1445d c1445d4 = c1446e2.f6019R;
            C3533f c3533fM18753i3 = m18753i(c1445d3, 1);
            int iM7744f3 = c1445d3.m7744f();
            C1446e c1446eM18697r2 = m18697r();
            if (c1446eM18697r2 != null) {
                iM7744f3 = c1446eM18697r2.f6017P.m7744f();
            }
            if (c3533fM18753i3 != null) {
                m18749b(this.f15297h, c3533fM18753i3, iM7744f3);
            }
            C3533f c3533fM18753i4 = m18753i(c1445d4, 1);
            int iM7744f4 = c1445d4.m7744f();
            C1446e c1446eM18698s2 = m18698s();
            if (c1446eM18698s2 != null) {
                iM7744f4 = c1446eM18698s2.f6019R.m7744f();
            }
            if (c3533fM18753i4 != null) {
                m18749b(this.f15298i, c3533fM18753i4, -iM7744f4);
            }
        }
        this.f15297h.f15238a = this;
        this.f15298i.f15238a = this;
    }

    @Override // p064d2.AbstractC3543p
    /* JADX INFO: renamed from: e */
    public void mo18692e() {
        for (int i10 = 0; i10 < this.f15227k.size(); i10++) {
            this.f15227k.get(i10).mo18692e();
        }
    }

    @Override // p064d2.AbstractC3543p
    /* JADX INFO: renamed from: f */
    public void mo18693f() {
        this.f15292c = null;
        ArrayList<AbstractC3543p> arrayList = this.f15227k;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            AbstractC3543p abstractC3543p = arrayList.get(i10);
            i10++;
            abstractC3543p.mo18693f();
        }
    }

    @Override // p064d2.AbstractC3543p
    /* JADX INFO: renamed from: j */
    public long mo18694j() {
        int size = this.f15227k.size();
        long jMo18694j = 0;
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC3543p abstractC3543p = this.f15227k.get(i10);
            jMo18694j = jMo18694j + ((long) abstractC3543p.f15297h.f15243f) + abstractC3543p.mo18694j() + ((long) abstractC3543p.f15298i.f15243f);
        }
        return jMo18694j;
    }

    @Override // p064d2.AbstractC3543p
    /* JADX INFO: renamed from: m */
    public boolean mo18695m() {
        int size = this.f15227k.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!this.f15227k.get(i10).mo18695m()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public final void m18696q() {
        C1446e c1446e;
        C1446e c1446e2 = this.f15291b;
        C1446e c1446eM7783L = c1446e2.m7783L(this.f15295f);
        while (true) {
            C1446e c1446e3 = c1446eM7783L;
            c1446e = c1446e2;
            c1446e2 = c1446e3;
            if (c1446e2 == null) {
                break;
            } else {
                c1446eM7783L = c1446e2.m7783L(this.f15295f);
            }
        }
        this.f15291b = c1446e;
        this.f15227k.add(c1446e.m7787N(this.f15295f));
        C1446e c1446eM7779J = c1446e.m7779J(this.f15295f);
        while (c1446eM7779J != null) {
            this.f15227k.add(c1446eM7779J.m7787N(this.f15295f));
            c1446eM7779J = c1446eM7779J.m7779J(this.f15295f);
        }
        ArrayList<AbstractC3543p> arrayList = this.f15227k;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            AbstractC3543p abstractC3543p = arrayList.get(i10);
            i10++;
            AbstractC3543p abstractC3543p2 = abstractC3543p;
            int i11 = this.f15295f;
            if (i11 == 0) {
                abstractC3543p2.f15291b.f6032c = this;
            } else if (i11 == 1) {
                abstractC3543p2.f15291b.f6034d = this;
            }
        }
        if (this.f15295f == 0 && ((C1447f) this.f15291b.m7781K()).m7895R1() && this.f15227k.size() > 1) {
            ArrayList<AbstractC3543p> arrayList2 = this.f15227k;
            this.f15291b = arrayList2.get(arrayList2.size() - 1).f15291b;
        }
        this.f15228l = this.f15295f == 0 ? this.f15291b.m7874z() : this.f15291b.m7797S();
    }

    /* JADX INFO: renamed from: r */
    public final C1446e m18697r() {
        for (int i10 = 0; i10 < this.f15227k.size(); i10++) {
            AbstractC3543p abstractC3543p = this.f15227k.get(i10);
            if (abstractC3543p.f15291b.m7803V() != 8) {
                return abstractC3543p.f15291b;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public final C1446e m18698s() {
        for (int size = this.f15227k.size() - 1; size >= 0; size--) {
            AbstractC3543p abstractC3543p = this.f15227k.get(size);
            if (abstractC3543p.f15291b.m7803V() != 8) {
                return abstractC3543p.f15291b;
            }
        }
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ChainRun ");
        sb2.append(this.f15295f == 0 ? "horizontal : " : "vertical : ");
        ArrayList<AbstractC3543p> arrayList = this.f15227k;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            AbstractC3543p abstractC3543p = arrayList.get(i10);
            i10++;
            sb2.append("<");
            sb2.append(abstractC3543p);
            sb2.append("> ");
        }
        return sb2.toString();
    }
}
