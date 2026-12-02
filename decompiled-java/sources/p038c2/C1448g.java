package p038c2;

import java.util.ArrayList;
import p609z1.C13642d;

/* JADX INFO: renamed from: c2.g */
/* JADX INFO: loaded from: classes.dex */
public class C1448g extends C1453l {

    /* JADX INFO: renamed from: x1 */
    public C1446e[] f6139x1;

    /* JADX INFO: renamed from: a1 */
    public int f6116a1 = -1;

    /* JADX INFO: renamed from: b1 */
    public int f6117b1 = -1;

    /* JADX INFO: renamed from: c1 */
    public int f6118c1 = -1;

    /* JADX INFO: renamed from: d1 */
    public int f6119d1 = -1;

    /* JADX INFO: renamed from: e1 */
    public int f6120e1 = -1;

    /* JADX INFO: renamed from: f1 */
    public int f6121f1 = -1;

    /* JADX INFO: renamed from: g1 */
    public float f6122g1 = 0.5f;

    /* JADX INFO: renamed from: h1 */
    public float f6123h1 = 0.5f;

    /* JADX INFO: renamed from: i1 */
    public float f6124i1 = 0.5f;

    /* JADX INFO: renamed from: j1 */
    public float f6125j1 = 0.5f;

    /* JADX INFO: renamed from: k1 */
    public float f6126k1 = 0.5f;

    /* JADX INFO: renamed from: l1 */
    public float f6127l1 = 0.5f;

    /* JADX INFO: renamed from: m1 */
    public int f6128m1 = 0;

    /* JADX INFO: renamed from: n1 */
    public int f6129n1 = 0;

    /* JADX INFO: renamed from: o1 */
    public int f6130o1 = 2;

    /* JADX INFO: renamed from: p1 */
    public int f6131p1 = 2;

    /* JADX INFO: renamed from: q1 */
    public int f6132q1 = 0;

    /* JADX INFO: renamed from: r1 */
    public int f6133r1 = -1;

    /* JADX INFO: renamed from: s1 */
    public int f6134s1 = 0;

    /* JADX INFO: renamed from: t1 */
    public ArrayList<a> f6135t1 = new ArrayList<>();

    /* JADX INFO: renamed from: u1 */
    public C1446e[] f6136u1 = null;

    /* JADX INFO: renamed from: v1 */
    public C1446e[] f6137v1 = null;

    /* JADX INFO: renamed from: w1 */
    public int[] f6138w1 = null;

    /* JADX INFO: renamed from: y1 */
    public int f6140y1 = 0;

    /* JADX INFO: renamed from: c2.g$a */
    public class a {

        /* JADX INFO: renamed from: a */
        public int f6141a;

        /* JADX INFO: renamed from: d */
        public C1445d f6144d;

        /* JADX INFO: renamed from: e */
        public C1445d f6145e;

        /* JADX INFO: renamed from: f */
        public C1445d f6146f;

        /* JADX INFO: renamed from: g */
        public C1445d f6147g;

        /* JADX INFO: renamed from: h */
        public int f6148h;

        /* JADX INFO: renamed from: i */
        public int f6149i;

        /* JADX INFO: renamed from: j */
        public int f6150j;

        /* JADX INFO: renamed from: k */
        public int f6151k;

        /* JADX INFO: renamed from: q */
        public int f6157q;

        /* JADX INFO: renamed from: b */
        public C1446e f6142b = null;

        /* JADX INFO: renamed from: c */
        public int f6143c = 0;

        /* JADX INFO: renamed from: l */
        public int f6152l = 0;

        /* JADX INFO: renamed from: m */
        public int f6153m = 0;

        /* JADX INFO: renamed from: n */
        public int f6154n = 0;

        /* JADX INFO: renamed from: o */
        public int f6155o = 0;

        /* JADX INFO: renamed from: p */
        public int f6156p = 0;

        public a(int i10, C1445d c1445d, C1445d c1445d2, C1445d c1445d3, C1445d c1445d4, int i11) {
            this.f6148h = 0;
            this.f6149i = 0;
            this.f6150j = 0;
            this.f6151k = 0;
            this.f6157q = 0;
            this.f6141a = i10;
            this.f6144d = c1445d;
            this.f6145e = c1445d2;
            this.f6146f = c1445d3;
            this.f6147g = c1445d4;
            this.f6148h = C1448g.this.m7985A1();
            this.f6149i = C1448g.this.m7987C1();
            this.f6150j = C1448g.this.m7986B1();
            this.f6151k = C1448g.this.m8005z1();
            this.f6157q = i11;
        }

        /* JADX INFO: renamed from: b */
        public void m7959b(C1446e c1446e) {
            if (this.f6141a == 0) {
                int iM7944m2 = C1448g.this.m7944m2(c1446e, this.f6157q);
                if (c1446e.m7761A() == C1446e.b.MATCH_CONSTRAINT) {
                    this.f6156p++;
                    iM7944m2 = 0;
                }
                this.f6152l += iM7944m2 + (c1446e.m7803V() != 8 ? C1448g.this.f6128m1 : 0);
                int iM7943l2 = C1448g.this.m7943l2(c1446e, this.f6157q);
                if (this.f6142b == null || this.f6143c < iM7943l2) {
                    this.f6142b = c1446e;
                    this.f6143c = iM7943l2;
                    this.f6153m = iM7943l2;
                }
            } else {
                int iM7944m3 = C1448g.this.m7944m2(c1446e, this.f6157q);
                int iM7943l3 = C1448g.this.m7943l2(c1446e, this.f6157q);
                if (c1446e.m7799T() == C1446e.b.MATCH_CONSTRAINT) {
                    this.f6156p++;
                    iM7943l3 = 0;
                }
                this.f6153m += iM7943l3 + (c1446e.m7803V() != 8 ? C1448g.this.f6129n1 : 0);
                if (this.f6142b == null || this.f6143c < iM7944m3) {
                    this.f6142b = c1446e;
                    this.f6143c = iM7944m3;
                    this.f6152l = iM7944m3;
                }
            }
            this.f6155o++;
        }

        /* JADX INFO: renamed from: c */
        public void m7960c() {
            this.f6143c = 0;
            this.f6142b = null;
            this.f6152l = 0;
            this.f6153m = 0;
            this.f6154n = 0;
            this.f6155o = 0;
            this.f6156p = 0;
        }

        /* JADX INFO: renamed from: d */
        public void m7961d(boolean z10, int i10, boolean z11) {
            C1446e c1446e;
            int i11;
            char c10;
            float f10;
            float f11;
            int i12 = this.f6155o;
            for (int i13 = 0; i13 < i12 && this.f6154n + i13 < C1448g.this.f6140y1; i13++) {
                C1446e c1446e2 = C1448g.this.f6139x1[this.f6154n + i13];
                if (c1446e2 != null) {
                    c1446e2.m7865u0();
                }
            }
            if (i12 == 0 || this.f6142b == null) {
                return;
            }
            boolean z12 = z11 && i10 == 0;
            int i14 = -1;
            int i15 = -1;
            for (int i16 = 0; i16 < i12; i16++) {
                int i17 = z10 ? (i12 - 1) - i16 : i16;
                if (this.f6154n + i17 >= C1448g.this.f6140y1) {
                    break;
                }
                C1446e c1446e3 = C1448g.this.f6139x1[this.f6154n + i17];
                if (c1446e3 != null && c1446e3.m7803V() == 0) {
                    if (i14 == -1) {
                        i14 = i16;
                    }
                    i15 = i16;
                }
            }
            C1446e c1446e4 = null;
            if (this.f6141a != 0) {
                C1446e c1446e5 = this.f6142b;
                c1446e5.m7790O0(C1448g.this.f6116a1);
                int i18 = this.f6148h;
                if (i10 > 0) {
                    i18 += C1448g.this.f6128m1;
                }
                if (z10) {
                    c1446e5.f6018Q.m7739a(this.f6146f, i18);
                    if (z11) {
                        c1446e5.f6016O.m7739a(this.f6144d, this.f6150j);
                    }
                    if (i10 > 0) {
                        this.f6146f.f5975d.f6016O.m7739a(c1446e5.f6018Q, 0);
                    }
                } else {
                    c1446e5.f6016O.m7739a(this.f6144d, i18);
                    if (z11) {
                        c1446e5.f6018Q.m7739a(this.f6146f, this.f6150j);
                    }
                    if (i10 > 0) {
                        this.f6144d.f5975d.f6018Q.m7739a(c1446e5.f6016O, 0);
                    }
                }
                for (int i19 = 0; i19 < i12 && this.f6154n + i19 < C1448g.this.f6140y1; i19++) {
                    C1446e c1446e6 = C1448g.this.f6139x1[this.f6154n + i19];
                    if (c1446e6 != null) {
                        if (i19 == 0) {
                            c1446e6.m7838k(c1446e6.f6017P, this.f6145e, this.f6149i);
                            int i20 = C1448g.this.f6117b1;
                            float f12 = C1448g.this.f6123h1;
                            if (this.f6154n == 0 && C1448g.this.f6119d1 != -1) {
                                i20 = C1448g.this.f6119d1;
                                f12 = C1448g.this.f6125j1;
                            } else if (z11 && C1448g.this.f6121f1 != -1) {
                                i20 = C1448g.this.f6121f1;
                                f12 = C1448g.this.f6127l1;
                            }
                            c1446e6.m7827f1(i20);
                            c1446e6.m7824e1(f12);
                        }
                        if (i19 == i12 - 1) {
                            c1446e6.m7838k(c1446e6.f6019R, this.f6147g, this.f6151k);
                        }
                        if (c1446e4 != null) {
                            c1446e6.f6017P.m7739a(c1446e4.f6019R, C1448g.this.f6129n1);
                            if (i19 == i14) {
                                c1446e6.f6017P.m7759u(this.f6149i);
                            }
                            c1446e4.f6019R.m7739a(c1446e6.f6017P, 0);
                            if (i19 == i15 + 1) {
                                c1446e4.f6019R.m7759u(this.f6151k);
                            }
                        }
                        if (c1446e6 != c1446e5) {
                            if (z10) {
                                int i21 = C1448g.this.f6130o1;
                                if (i21 == 0) {
                                    c1446e6.f6018Q.m7739a(c1446e5.f6018Q, 0);
                                } else if (i21 == 1) {
                                    c1446e6.f6016O.m7739a(c1446e5.f6016O, 0);
                                } else if (i21 == 2) {
                                    c1446e6.f6016O.m7739a(c1446e5.f6016O, 0);
                                    c1446e6.f6018Q.m7739a(c1446e5.f6018Q, 0);
                                }
                            } else {
                                int i22 = C1448g.this.f6130o1;
                                if (i22 == 0) {
                                    c1446e6.f6016O.m7739a(c1446e5.f6016O, 0);
                                } else if (i22 == 1) {
                                    c1446e6.f6018Q.m7739a(c1446e5.f6018Q, 0);
                                } else if (i22 == 2) {
                                    if (z12) {
                                        c1446e6.f6016O.m7739a(this.f6144d, this.f6148h);
                                        c1446e6.f6018Q.m7739a(this.f6146f, this.f6150j);
                                    } else {
                                        c1446e6.f6016O.m7739a(c1446e5.f6016O, 0);
                                        c1446e6.f6018Q.m7739a(c1446e5.f6018Q, 0);
                                    }
                                }
                            }
                        }
                        c1446e4 = c1446e6;
                    }
                }
                return;
            }
            C1446e c1446e7 = this.f6142b;
            c1446e7.m7827f1(C1448g.this.f6117b1);
            int i23 = this.f6149i;
            if (i10 > 0) {
                i23 += C1448g.this.f6129n1;
            }
            c1446e7.f6017P.m7739a(this.f6145e, i23);
            if (z11) {
                c1446e7.f6019R.m7739a(this.f6147g, this.f6151k);
            }
            if (i10 > 0) {
                this.f6145e.f5975d.f6019R.m7739a(c1446e7.f6017P, 0);
            }
            char c11 = 3;
            if (C1448g.this.f6131p1 != 3 || c1446e7.m7811Z()) {
                c1446e = c1446e7;
                break;
            }
            int i24 = 0;
            while (true) {
                if (i24 < i12) {
                    int i25 = z10 ? (i12 - 1) - i24 : i24;
                    if (this.f6154n + i25 < C1448g.this.f6140y1) {
                        c1446e = C1448g.this.f6139x1[this.f6154n + i25];
                        if (c1446e.m7811Z()) {
                            break;
                        } else {
                            i24++;
                        }
                    }
                }
                c1446e = c1446e7;
                break;
            }
            int i26 = 0;
            while (i26 < i12) {
                int i27 = z10 ? (i12 - 1) - i26 : i26;
                if (this.f6154n + i27 >= C1448g.this.f6140y1) {
                    return;
                }
                C1446e c1446e8 = C1448g.this.f6139x1[this.f6154n + i27];
                if (c1446e8 == null) {
                    c1446e8 = c1446e4;
                    c10 = c11;
                } else {
                    if (i26 == 0) {
                        i11 = 1;
                        c1446e8.m7838k(c1446e8.f6016O, this.f6144d, this.f6148h);
                    } else {
                        i11 = 1;
                    }
                    if (i27 == 0) {
                        int i28 = C1448g.this.f6116a1;
                        float f13 = C1448g.this.f6122g1;
                        if (z10) {
                            f13 = 1.0f - f13;
                        }
                        if (this.f6154n == 0 && C1448g.this.f6118c1 != -1) {
                            i28 = C1448g.this.f6118c1;
                            if (z10) {
                                f11 = C1448g.this.f6124i1;
                                f10 = 1.0f - f11;
                            } else {
                                f10 = C1448g.this.f6124i1;
                            }
                            f13 = f10;
                        } else if (z11 && C1448g.this.f6120e1 != -1) {
                            i28 = C1448g.this.f6120e1;
                            if (z10) {
                                f11 = C1448g.this.f6126k1;
                                f10 = 1.0f - f11;
                            } else {
                                f10 = C1448g.this.f6126k1;
                            }
                            f13 = f10;
                        }
                        c1446e8.m7790O0(i28);
                        c1446e8.m7788N0(f13);
                    }
                    if (i26 == i12 - 1) {
                        c1446e8.m7838k(c1446e8.f6018Q, this.f6146f, this.f6150j);
                    }
                    if (c1446e4 != null) {
                        c1446e8.f6016O.m7739a(c1446e4.f6018Q, C1448g.this.f6128m1);
                        if (i26 == i14) {
                            c1446e8.f6016O.m7759u(this.f6148h);
                        }
                        c1446e4.f6018Q.m7739a(c1446e8.f6016O, 0);
                        if (i26 == i15 + 1) {
                            c1446e4.f6018Q.m7759u(this.f6150j);
                        }
                    }
                    if (c1446e8 != c1446e7) {
                        c10 = 3;
                        if (C1448g.this.f6131p1 == 3 && c1446e.m7811Z() && c1446e8 != c1446e && c1446e8.m7811Z()) {
                            c1446e8.f6020S.m7739a(c1446e.f6020S, 0);
                        } else {
                            int i29 = C1448g.this.f6131p1;
                            if (i29 == 0) {
                                c1446e8.f6017P.m7739a(c1446e7.f6017P, 0);
                            } else if (i29 == i11) {
                                c1446e8.f6019R.m7739a(c1446e7.f6019R, 0);
                            } else if (z12) {
                                c1446e8.f6017P.m7739a(this.f6145e, this.f6149i);
                                c1446e8.f6019R.m7739a(this.f6147g, this.f6151k);
                            } else {
                                c1446e8.f6017P.m7739a(c1446e7.f6017P, 0);
                                c1446e8.f6019R.m7739a(c1446e7.f6019R, 0);
                            }
                        }
                    } else {
                        c10 = 3;
                    }
                }
                i26++;
                c11 = c10;
                c1446e4 = c1446e8;
            }
        }

        /* JADX INFO: renamed from: e */
        public int m7962e() {
            return this.f6141a == 1 ? this.f6153m - C1448g.this.f6129n1 : this.f6153m;
        }

        /* JADX INFO: renamed from: f */
        public int m7963f() {
            return this.f6141a == 0 ? this.f6152l - C1448g.this.f6128m1 : this.f6152l;
        }

        /* JADX INFO: renamed from: g */
        public void m7964g(int i10) {
            int i11 = this.f6156p;
            if (i11 == 0) {
                return;
            }
            int i12 = this.f6155o;
            int i13 = i10 / i11;
            for (int i14 = 0; i14 < i12 && this.f6154n + i14 < C1448g.this.f6140y1; i14++) {
                C1446e c1446e = C1448g.this.f6139x1[this.f6154n + i14];
                if (this.f6141a == 0) {
                    if (c1446e != null && c1446e.m7761A() == C1446e.b.MATCH_CONSTRAINT && c1446e.f6072w == 0) {
                        C1448g.this.m7988E1(c1446e, C1446e.b.FIXED, i13, c1446e.m7799T(), c1446e.m7870x());
                    }
                } else if (c1446e != null && c1446e.m7799T() == C1446e.b.MATCH_CONSTRAINT && c1446e.f6074x == 0) {
                    int i15 = i13;
                    C1448g.this.m7988E1(c1446e, c1446e.m7761A(), c1446e.m7805W(), C1446e.b.FIXED, i15);
                    i13 = i15;
                }
            }
            m7965h();
        }

        /* JADX INFO: renamed from: h */
        public final void m7965h() {
            this.f6152l = 0;
            this.f6153m = 0;
            this.f6142b = null;
            this.f6143c = 0;
            int i10 = this.f6155o;
            for (int i11 = 0; i11 < i10 && this.f6154n + i11 < C1448g.this.f6140y1; i11++) {
                C1446e c1446e = C1448g.this.f6139x1[this.f6154n + i11];
                if (this.f6141a == 0) {
                    int iM7805W = c1446e.m7805W();
                    int i12 = C1448g.this.f6128m1;
                    if (c1446e.m7803V() == 8) {
                        i12 = 0;
                    }
                    this.f6152l += iM7805W + i12;
                    int iM7943l2 = C1448g.this.m7943l2(c1446e, this.f6157q);
                    if (this.f6142b == null || this.f6143c < iM7943l2) {
                        this.f6142b = c1446e;
                        this.f6143c = iM7943l2;
                        this.f6153m = iM7943l2;
                    }
                } else {
                    int iM7944m2 = C1448g.this.m7944m2(c1446e, this.f6157q);
                    int iM7943l3 = C1448g.this.m7943l2(c1446e, this.f6157q);
                    int i13 = C1448g.this.f6129n1;
                    if (c1446e.m7803V() == 8) {
                        i13 = 0;
                    }
                    this.f6153m += iM7943l3 + i13;
                    if (this.f6142b == null || this.f6143c < iM7944m2) {
                        this.f6142b = c1446e;
                        this.f6143c = iM7944m2;
                        this.f6152l = iM7944m2;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: i */
        public void m7966i(int i10) {
            this.f6154n = i10;
        }

        /* JADX INFO: renamed from: j */
        public void m7967j(int i10, C1445d c1445d, C1445d c1445d2, C1445d c1445d3, C1445d c1445d4, int i11, int i12, int i13, int i14, int i15) {
            this.f6141a = i10;
            this.f6144d = c1445d;
            this.f6145e = c1445d2;
            this.f6146f = c1445d3;
            this.f6147g = c1445d4;
            this.f6148h = i11;
            this.f6149i = i12;
            this.f6150j = i13;
            this.f6151k = i14;
            this.f6157q = i15;
        }
    }

    /* JADX INFO: renamed from: A2 */
    public void m7931A2(int i10) {
        this.f6120e1 = i10;
    }

    /* JADX INFO: renamed from: B2 */
    public void m7932B2(float f10) {
        this.f6127l1 = f10;
    }

    /* JADX INFO: renamed from: C2 */
    public void m7933C2(int i10) {
        this.f6121f1 = i10;
    }

    @Override // p038c2.C1453l
    /* JADX INFO: renamed from: D1 */
    public void mo7934D1(int i10, int i11, int i12, int i13) {
        int i14;
        C1446e[] c1446eArr;
        if (this.f6169M0 > 0 && !m7989F1()) {
            m7992I1(0, 0);
            m7991H1(false);
            return;
        }
        int iM7985A1 = m7985A1();
        int iM7986B1 = m7986B1();
        int iM7987C1 = m7987C1();
        int iM8005z1 = m8005z1();
        int[] iArr = new int[2];
        int i15 = (i11 - iM7985A1) - iM7986B1;
        int i16 = this.f6134s1;
        if (i16 == 1) {
            i15 = (i13 - iM7987C1) - iM8005z1;
        }
        int i17 = i15;
        if (i16 == 0) {
            if (this.f6116a1 == -1) {
                this.f6116a1 = 0;
            }
            if (this.f6117b1 == -1) {
                this.f6117b1 = 0;
            }
        } else {
            if (this.f6116a1 == -1) {
                this.f6116a1 = 0;
            }
            if (this.f6117b1 == -1) {
                this.f6117b1 = 0;
            }
        }
        C1446e[] c1446eArr2 = this.f6168L0;
        int i18 = 0;
        int i19 = 0;
        while (true) {
            i14 = this.f6169M0;
            if (i18 >= i14) {
                break;
            }
            if (this.f6168L0[i18].m7803V() == 8) {
                i19++;
            }
            i18++;
        }
        if (i19 > 0) {
            C1446e[] c1446eArr3 = new C1446e[i14 - i19];
            int i20 = 0;
            i14 = 0;
            while (i20 < this.f6169M0) {
                C1446e c1446e = this.f6168L0[i20];
                C1446e[] c1446eArr4 = c1446eArr3;
                if (c1446e.m7803V() != 8) {
                    c1446eArr4[i14] = c1446e;
                    i14++;
                }
                i20++;
                c1446eArr3 = c1446eArr4;
            }
            c1446eArr = c1446eArr3;
        } else {
            c1446eArr = c1446eArr2;
        }
        int i21 = i14;
        this.f6139x1 = c1446eArr;
        this.f6140y1 = i21;
        int i22 = this.f6132q1;
        if (i22 == 0) {
            m7948q2(c1446eArr, i21, this.f6134s1, i17, iArr);
        } else if (i22 == 1) {
            m7946o2(c1446eArr, i21, this.f6134s1, i17, iArr);
        } else if (i22 == 2) {
            m7945n2(c1446eArr, i21, this.f6134s1, i17, iArr);
        } else if (i22 == 3) {
            m7947p2(c1446eArr, i21, this.f6134s1, i17, iArr);
        }
        int iMin = iArr[0] + iM7985A1 + iM7986B1;
        int iMin2 = iArr[1] + iM7987C1 + iM8005z1;
        if (i10 == 1073741824) {
            iMin = i11;
        } else if (i10 == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, i11);
        } else if (i10 != 0) {
            iMin = 0;
        }
        if (i12 == 1073741824) {
            iMin2 = i13;
        } else if (i12 == Integer.MIN_VALUE) {
            iMin2 = Math.min(iMin2, i13);
        } else if (i12 != 0) {
            iMin2 = 0;
        }
        m7992I1(iMin, iMin2);
        m7843l1(iMin);
        m7786M0(iMin2);
        m7991H1(this.f6169M0 > 0);
    }

    /* JADX INFO: renamed from: D2 */
    public void m7935D2(int i10) {
        this.f6133r1 = i10;
    }

    /* JADX INFO: renamed from: E2 */
    public void m7936E2(int i10) {
        this.f6134s1 = i10;
    }

    /* JADX INFO: renamed from: F2 */
    public void m7937F2(int i10) {
        this.f6131p1 = i10;
    }

    /* JADX INFO: renamed from: G2 */
    public void m7938G2(float f10) {
        this.f6123h1 = f10;
    }

    /* JADX INFO: renamed from: H2 */
    public void m7939H2(int i10) {
        this.f6129n1 = i10;
    }

    /* JADX INFO: renamed from: I2 */
    public void m7940I2(int i10) {
        this.f6117b1 = i10;
    }

    /* JADX INFO: renamed from: J2 */
    public void m7941J2(int i10) {
        this.f6132q1 = i10;
    }

    @Override // p038c2.C1446e
    /* JADX INFO: renamed from: g */
    public void mo7724g(C13642d c13642d, boolean z10) {
        super.mo7724g(c13642d, z10);
        boolean z11 = m7781K() != null && ((C1447f) m7781K()).m7895R1();
        int i10 = this.f6132q1;
        if (i10 != 0) {
            if (i10 == 1) {
                int size = this.f6135t1.size();
                int i11 = 0;
                while (i11 < size) {
                    this.f6135t1.get(i11).m7961d(z11, i11, i11 == size + (-1));
                    i11++;
                }
            } else if (i10 == 2) {
                m7942k2(z11);
            } else if (i10 == 3) {
                int size2 = this.f6135t1.size();
                int i12 = 0;
                while (i12 < size2) {
                    this.f6135t1.get(i12).m7961d(z11, i12, i12 == size2 + (-1));
                    i12++;
                }
            }
        } else if (this.f6135t1.size() > 0) {
            this.f6135t1.get(0).m7961d(z11, 0, true);
        }
        m7991H1(false);
    }

    /* JADX INFO: renamed from: k2 */
    public final void m7942k2(boolean z10) {
        C1446e c1446e;
        float f10;
        int i10;
        if (this.f6138w1 == null || this.f6137v1 == null || this.f6136u1 == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f6140y1; i11++) {
            this.f6139x1[i11].m7865u0();
        }
        int[] iArr = this.f6138w1;
        int i12 = iArr[0];
        int i13 = iArr[1];
        float f11 = this.f6122g1;
        C1446e c1446e2 = null;
        int i14 = 0;
        while (i14 < i12) {
            if (z10) {
                i10 = (i12 - i14) - 1;
                f10 = 1.0f - this.f6122g1;
            } else {
                f10 = f11;
                i10 = i14;
            }
            C1446e c1446e3 = this.f6137v1[i10];
            if (c1446e3 != null && c1446e3.m7803V() != 8) {
                if (i14 == 0) {
                    c1446e3.m7838k(c1446e3.f6016O, this.f6016O, m7985A1());
                    c1446e3.m7790O0(this.f6116a1);
                    c1446e3.m7788N0(f10);
                }
                if (i14 == i12 - 1) {
                    c1446e3.m7838k(c1446e3.f6018Q, this.f6018Q, m7986B1());
                }
                if (i14 > 0 && c1446e2 != null) {
                    c1446e3.m7838k(c1446e3.f6016O, c1446e2.f6018Q, this.f6128m1);
                    c1446e2.m7838k(c1446e2.f6018Q, c1446e3.f6016O, 0);
                }
                c1446e2 = c1446e3;
            }
            i14++;
            f11 = f10;
        }
        for (int i15 = 0; i15 < i13; i15++) {
            C1446e c1446e4 = this.f6136u1[i15];
            if (c1446e4 != null && c1446e4.m7803V() != 8) {
                if (i15 == 0) {
                    c1446e4.m7838k(c1446e4.f6017P, this.f6017P, m7987C1());
                    c1446e4.m7827f1(this.f6117b1);
                    c1446e4.m7824e1(this.f6123h1);
                }
                if (i15 == i13 - 1) {
                    c1446e4.m7838k(c1446e4.f6019R, this.f6019R, m8005z1());
                }
                if (i15 > 0 && c1446e2 != null) {
                    c1446e4.m7838k(c1446e4.f6017P, c1446e2.f6019R, this.f6129n1);
                    c1446e2.m7838k(c1446e2.f6019R, c1446e4.f6017P, 0);
                }
                c1446e2 = c1446e4;
            }
        }
        for (int i16 = 0; i16 < i12; i16++) {
            for (int i17 = 0; i17 < i13; i17++) {
                int i18 = (i17 * i12) + i16;
                if (this.f6134s1 == 1) {
                    i18 = (i16 * i13) + i17;
                }
                C1446e[] c1446eArr = this.f6139x1;
                if (i18 < c1446eArr.length && (c1446e = c1446eArr[i18]) != null && c1446e.m7803V() != 8) {
                    C1446e c1446e5 = this.f6137v1[i16];
                    C1446e c1446e6 = this.f6136u1[i17];
                    if (c1446e != c1446e5) {
                        c1446e.m7838k(c1446e.f6016O, c1446e5.f6016O, 0);
                        c1446e.m7838k(c1446e.f6018Q, c1446e5.f6018Q, 0);
                    }
                    if (c1446e != c1446e6) {
                        c1446e.m7838k(c1446e.f6017P, c1446e6.f6017P, 0);
                        c1446e.m7838k(c1446e.f6019R, c1446e6.f6019R, 0);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: l2 */
    public final int m7943l2(C1446e c1446e, int i10) {
        C1446e c1446e2;
        if (c1446e == null) {
            return 0;
        }
        if (c1446e.m7799T() == C1446e.b.MATCH_CONSTRAINT) {
            int i11 = c1446e.f6074x;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (c1446e.f6000E * i10);
                if (i12 != c1446e.m7870x()) {
                    c1446e.m7812Z0(true);
                    m7988E1(c1446e, c1446e.m7761A(), c1446e.m7805W(), C1446e.b.FIXED, i12);
                }
                return i12;
            }
            c1446e2 = c1446e;
            if (i11 == 1) {
                return c1446e2.m7870x();
            }
            if (i11 == 3) {
                return (int) ((c1446e2.m7805W() * c1446e2.f6035d0) + 0.5f);
            }
        } else {
            c1446e2 = c1446e;
        }
        return c1446e2.m7870x();
    }

    /* JADX INFO: renamed from: m2 */
    public final int m7944m2(C1446e c1446e, int i10) {
        C1446e c1446e2;
        if (c1446e == null) {
            return 0;
        }
        if (c1446e.m7761A() == C1446e.b.MATCH_CONSTRAINT) {
            int i11 = c1446e.f6072w;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (c1446e.f5994B * i10);
                if (i12 != c1446e.m7805W()) {
                    c1446e.m7812Z0(true);
                    m7988E1(c1446e, C1446e.b.FIXED, i12, c1446e.m7799T(), c1446e.m7870x());
                }
                return i12;
            }
            c1446e2 = c1446e;
            if (i11 == 1) {
                return c1446e2.m7805W();
            }
            if (i11 == 3) {
                return (int) ((c1446e2.m7870x() * c1446e2.f6035d0) + 0.5f);
            }
        } else {
            c1446e2 = c1446e;
        }
        return c1446e2.m7805W();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:106:0x010f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x0117 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0115 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0059 A[ADDED_TO_REGION, EDGE_INSN: B:119:0x0059->B:42:0x0059 BREAK  A[LOOP:1: B:44:0x005c->B:124:0x005c], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0059 A[ADDED_TO_REGION, EDGE_INSN: B:122:0x0059->B:42:0x0059 BREAK  A[LOOP:1: B:44:0x005c->B:124:0x005c], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x00d3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0060  */
    /* JADX WARN: Code duplicated, block: B:47:0x006a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0078  */
    /* JADX WARN: Code duplicated, block: B:54:0x0080  */
    /* JADX WARN: Code duplicated, block: B:57:0x0088  */
    /* JADX WARN: Code duplicated, block: B:61:0x0090  */
    /* JADX WARN: Code duplicated, block: B:64:0x0097  */
    /* JADX WARN: Code duplicated, block: B:66:0x009a  */
    /* JADX WARN: Code duplicated, block: B:68:0x009f  */
    /* JADX WARN: Code duplicated, block: B:72:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:82:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:89:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:91:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:97:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:99:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x010d -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x010f -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x0115 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x0117 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:45:0x005e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: n2 */
    public final void m7945n2(p038c2.C1446e[] r11, int r12, int r13, int r14, int[] r15) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p038c2.C1448g.m7945n2(c2.e[], int, int, int, int[]):void");
    }

    /* JADX INFO: renamed from: o2 */
    public final void m7946o2(C1446e[] c1446eArr, int i10, int i11, int i12, int[] iArr) {
        int i13;
        C1448g c1448g;
        int i14;
        C1445d c1445d;
        int i15;
        C1448g c1448g2 = this;
        if (i10 == 0) {
            return;
        }
        c1448g2.f6135t1.clear();
        int i16 = i12;
        a aVar = c1448g2.new a(i11, c1448g2.f6016O, c1448g2.f6017P, c1448g2.f6018Q, c1448g2.f6019R, i16);
        c1448g2.f6135t1.add(aVar);
        if (i11 == 0) {
            i13 = 0;
            int i17 = 0;
            int i18 = 0;
            while (i18 < i10) {
                C1446e c1446e = c1446eArr[i18];
                int iM7944m2 = c1448g2.m7944m2(c1446e, i16);
                if (c1446e.m7761A() == C1446e.b.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i19 = i13;
                boolean z10 = (i17 == i16 || (c1448g2.f6128m1 + i17) + iM7944m2 > i16) && aVar.f6142b != null;
                if (!z10 && i18 > 0 && (i15 = c1448g2.f6133r1) > 0 && i18 % i15 == 0) {
                    z10 = true;
                }
                if (z10) {
                    aVar = c1448g2.new a(i11, c1448g2.f6016O, c1448g2.f6017P, c1448g2.f6018Q, c1448g2.f6019R, i16);
                    aVar.m7966i(i18);
                    c1448g2.f6135t1.add(aVar);
                } else {
                    if (i18 > 0) {
                        i17 += c1448g2.f6128m1 + iM7944m2;
                    }
                    aVar.m7959b(c1446e);
                    i18++;
                    i13 = i19;
                }
                i17 = iM7944m2;
                aVar.m7959b(c1446e);
                i18++;
                i13 = i19;
            }
        } else {
            i13 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i21 < i10) {
                C1446e c1446e2 = c1446eArr[i21];
                int iM7943l2 = c1448g2.m7943l2(c1446e2, i16);
                if (c1446e2.m7799T() == C1446e.b.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i22 = i13;
                boolean z11 = (i20 == i16 || (c1448g2.f6129n1 + i20) + iM7943l2 > i16) && aVar.f6142b != null;
                if (!z11 && i21 > 0 && (i14 = c1448g2.f6133r1) > 0 && i21 % i14 == 0) {
                    z11 = true;
                }
                if (z11) {
                    aVar = c1448g2.new a(i11, c1448g2.f6016O, c1448g2.f6017P, c1448g2.f6018Q, c1448g2.f6019R, i16);
                    c1448g = c1448g2;
                    aVar.m7966i(i21);
                    c1448g.f6135t1.add(aVar);
                } else {
                    c1448g = c1448g2;
                    if (i21 > 0) {
                        i20 += c1448g.f6129n1 + iM7943l2;
                    }
                    aVar.m7959b(c1446e2);
                    i21++;
                    i16 = i12;
                    i13 = i22;
                    c1448g2 = c1448g;
                }
                i20 = iM7943l2;
                aVar.m7959b(c1446e2);
                i21++;
                i16 = i12;
                i13 = i22;
                c1448g2 = c1448g;
            }
        }
        C1448g c1448g3 = c1448g2;
        int size = c1448g3.f6135t1.size();
        C1445d c1445d2 = c1448g3.f6016O;
        C1445d c1445d3 = c1448g3.f6017P;
        C1445d c1445d4 = c1448g3.f6018Q;
        C1445d c1445d5 = c1448g3.f6019R;
        int iM7985A1 = c1448g3.m7985A1();
        int iM7987C1 = c1448g3.m7987C1();
        int iM7986B1 = c1448g3.m7986B1();
        int iM8005z1 = c1448g3.m8005z1();
        C1446e.b bVarM7761A = c1448g3.m7761A();
        C1446e.b bVar = C1446e.b.WRAP_CONTENT;
        boolean z12 = bVarM7761A == bVar || c1448g3.m7799T() == bVar;
        if (i13 > 0 && z12) {
            for (int i23 = 0; i23 < size; i23++) {
                a aVar2 = c1448g3.f6135t1.get(i23);
                if (i11 == 0) {
                    aVar2.m7964g(i12 - aVar2.m7963f());
                } else {
                    aVar2.m7964g(i12 - aVar2.m7962e());
                }
            }
        }
        C1445d c1445d6 = c1445d2;
        int iM8005z2 = iM8005z1;
        int i24 = 0;
        int iM7986B2 = iM7986B1;
        int i25 = iM7987C1;
        int i26 = iM7985A1;
        C1445d c1445d7 = c1445d5;
        C1445d c1445d8 = c1445d4;
        C1445d c1445d9 = c1445d3;
        int i27 = 0;
        for (int i28 = 0; i28 < size; i28++) {
            a aVar3 = c1448g3.f6135t1.get(i28);
            if (i11 == 0) {
                if (i28 < size - 1) {
                    c1445d7 = c1448g3.f6135t1.get(i28 + 1).f6142b.f6017P;
                    iM8005z2 = 0;
                } else {
                    c1445d7 = c1448g3.f6019R;
                    iM8005z2 = c1448g3.m8005z1();
                }
                C1445d c1445d10 = aVar3.f6142b.f6019R;
                int i29 = i27;
                aVar3.m7967j(i11, c1445d6, c1445d9, c1445d8, c1445d7, i26, i25, iM7986B2, iM8005z2, i12);
                int iMax = Math.max(i24, aVar3.m7963f());
                int iM7962e = aVar3.m7962e() + i29;
                if (i28 > 0) {
                    iM7962e += c1448g3.f6129n1;
                }
                i27 = iM7962e;
                i24 = iMax;
                c1445d9 = c1445d10;
                i25 = 0;
            } else {
                int i30 = i24;
                int i31 = i27;
                if (i28 < size - 1) {
                    c1445d = c1448g3.f6135t1.get(i28 + 1).f6142b.f6016O;
                    iM7986B2 = 0;
                } else {
                    c1445d = c1448g3.f6018Q;
                    iM7986B2 = c1448g3.m7986B1();
                }
                c1445d8 = c1445d;
                C1445d c1445d11 = aVar3.f6142b.f6018Q;
                aVar3.m7967j(i11, c1445d6, c1445d9, c1445d8, c1445d7, i26, i25, iM7986B2, iM8005z2, i12);
                int iM7963f = aVar3.m7963f() + i30;
                int iMax2 = Math.max(i31, aVar3.m7962e());
                if (i28 > 0) {
                    iM7963f += c1448g3.f6128m1;
                }
                int i32 = iM7963f;
                i27 = iMax2;
                i24 = i32;
                i26 = 0;
                c1445d6 = c1445d11;
            }
        }
        iArr[0] = i24;
        iArr[1] = i27;
    }

    /* JADX INFO: renamed from: p2 */
    public final void m7947p2(C1446e[] c1446eArr, int i10, int i11, int i12, int[] iArr) {
        int i13;
        C1448g c1448g;
        int i14;
        C1445d c1445d;
        int i15;
        C1448g c1448g2 = this;
        if (i10 == 0) {
            return;
        }
        c1448g2.f6135t1.clear();
        int i16 = i12;
        a aVar = c1448g2.new a(i11, c1448g2.f6016O, c1448g2.f6017P, c1448g2.f6018Q, c1448g2.f6019R, i16);
        c1448g2.f6135t1.add(aVar);
        boolean z10 = true;
        if (i11 == 0) {
            int i17 = 0;
            i13 = 0;
            int i18 = 0;
            int i19 = 0;
            while (i19 < i10) {
                i17++;
                C1446e c1446e = c1446eArr[i19];
                int iM7944m2 = c1448g2.m7944m2(c1446e, i16);
                if (c1446e.m7761A() == C1446e.b.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i20 = i13;
                boolean z11 = (i18 == i16 || (c1448g2.f6128m1 + i18) + iM7944m2 > i16) && aVar.f6142b != null;
                if (!z11 && i19 > 0 && (i15 = c1448g2.f6133r1) > 0 && i17 > i15) {
                    z11 = true;
                }
                if (z11) {
                    aVar = c1448g2.new a(i11, c1448g2.f6016O, c1448g2.f6017P, c1448g2.f6018Q, c1448g2.f6019R, i16);
                    aVar.m7966i(i19);
                    c1448g2.f6135t1.add(aVar);
                    i17 = 1;
                } else {
                    if (i19 > 0) {
                        i18 += c1448g2.f6128m1 + iM7944m2;
                    }
                    aVar.m7959b(c1446e);
                    i19++;
                    i13 = i20;
                }
                i18 = iM7944m2;
                aVar.m7959b(c1446e);
                i19++;
                i13 = i20;
            }
        } else {
            int i21 = 0;
            i13 = 0;
            int i22 = 0;
            int i23 = 0;
            while (i23 < i10) {
                i21++;
                C1446e c1446e2 = c1446eArr[i23];
                int iM7943l2 = c1448g2.m7943l2(c1446e2, i16);
                if (c1446e2.m7799T() == C1446e.b.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i24 = i13;
                boolean z12 = (i22 == i16 || (c1448g2.f6129n1 + i22) + iM7943l2 > i16) && aVar.f6142b != null;
                if (!z12 && i23 > 0 && (i14 = c1448g2.f6133r1) > 0 && i21 > i14) {
                    z12 = true;
                }
                if (z12) {
                    aVar = c1448g2.new a(i11, c1448g2.f6016O, c1448g2.f6017P, c1448g2.f6018Q, c1448g2.f6019R, i16);
                    c1448g = c1448g2;
                    aVar.m7966i(i23);
                    c1448g.f6135t1.add(aVar);
                    i21 = 1;
                } else {
                    c1448g = c1448g2;
                    if (i23 > 0) {
                        i22 += c1448g.f6129n1 + iM7943l2;
                    }
                    aVar.m7959b(c1446e2);
                    i23++;
                    i16 = i12;
                    i13 = i24;
                    c1448g2 = c1448g;
                }
                i22 = iM7943l2;
                aVar.m7959b(c1446e2);
                i23++;
                i16 = i12;
                i13 = i24;
                c1448g2 = c1448g;
            }
        }
        C1448g c1448g3 = c1448g2;
        int size = c1448g3.f6135t1.size();
        C1445d c1445d2 = c1448g3.f6016O;
        C1445d c1445d3 = c1448g3.f6017P;
        C1445d c1445d4 = c1448g3.f6018Q;
        C1445d c1445d5 = c1448g3.f6019R;
        int iM7985A1 = c1448g3.m7985A1();
        int iM7987C1 = c1448g3.m7987C1();
        int iM7986B1 = c1448g3.m7986B1();
        int iM8005z1 = c1448g3.m8005z1();
        C1446e.b bVarM7761A = c1448g3.m7761A();
        C1446e.b bVar = C1446e.b.WRAP_CONTENT;
        boolean z13 = bVarM7761A == bVar || c1448g3.m7799T() == bVar;
        if (i13 > 0 && z13) {
            for (int i25 = 0; i25 < size; i25++) {
                a aVar2 = c1448g3.f6135t1.get(i25);
                if (i11 == 0) {
                    aVar2.m7964g(i12 - aVar2.m7963f());
                } else {
                    aVar2.m7964g(i12 - aVar2.m7962e());
                }
            }
        }
        C1445d c1445d6 = c1445d3;
        int iM8005z2 = iM8005z1;
        int i26 = 0;
        int i27 = 0;
        int iM7986B2 = iM7986B1;
        int i28 = iM7987C1;
        int i29 = iM7985A1;
        C1445d c1445d7 = c1445d5;
        C1445d c1445d8 = c1445d4;
        C1445d c1445d9 = c1445d2;
        int i30 = 0;
        while (i27 < size) {
            a aVar3 = c1448g3.f6135t1.get(i27);
            if (i11 == 0) {
                if (i27 < size - 1) {
                    c1445d7 = c1448g3.f6135t1.get(i27 + 1).f6142b.f6017P;
                    iM8005z2 = 0;
                } else {
                    c1445d7 = c1448g3.f6019R;
                    iM8005z2 = c1448g3.m8005z1();
                }
                C1445d c1445d10 = aVar3.f6142b.f6019R;
                int i31 = i26;
                aVar3.m7967j(i11, c1445d9, c1445d6, c1445d8, c1445d7, i29, i28, iM7986B2, iM8005z2, i12);
                int iMax = Math.max(i30, aVar3.m7963f());
                int iM7962e = aVar3.m7962e() + i31;
                if (i27 > 0) {
                    iM7962e += c1448g3.f6129n1;
                }
                i26 = iM7962e;
                i30 = iMax;
                c1445d6 = c1445d10;
                i28 = 0;
            } else {
                int i32 = i26;
                int i33 = i30;
                if (i27 < size - 1) {
                    c1445d = c1448g3.f6135t1.get(i27 + 1).f6142b.f6016O;
                    iM7986B2 = 0;
                } else {
                    c1445d = c1448g3.f6018Q;
                    iM7986B2 = c1448g3.m7986B1();
                }
                c1445d8 = c1445d;
                C1445d c1445d11 = aVar3.f6142b.f6018Q;
                aVar3.m7967j(i11, c1445d9, c1445d6, c1445d8, c1445d7, i29, i28, iM7986B2, iM8005z2, i12);
                int iM7963f = aVar3.m7963f() + i33;
                int iMax2 = Math.max(i32, aVar3.m7962e());
                if (i27 > 0) {
                    iM7963f += c1448g3.f6128m1;
                }
                int i34 = iM7963f;
                i26 = iMax2;
                i30 = i34;
                i29 = 0;
                c1445d9 = c1445d11;
            }
            i27++;
            z10 = z10;
        }
        iArr[0] = i30;
        iArr[z10 ? 1 : 0] = i26;
    }

    /* JADX INFO: renamed from: q2 */
    public final void m7948q2(C1446e[] c1446eArr, int i10, int i11, int i12, int[] iArr) {
        a aVar;
        if (i10 == 0) {
            return;
        }
        if (this.f6135t1.size() == 0) {
            aVar = new a(i11, this.f6016O, this.f6017P, this.f6018Q, this.f6019R, i12);
            this.f6135t1.add(aVar);
        } else {
            a aVar2 = this.f6135t1.get(0);
            aVar2.m7960c();
            aVar2.m7967j(i11, this.f6016O, this.f6017P, this.f6018Q, this.f6019R, m7985A1(), m7987C1(), m7986B1(), m8005z1(), i12);
            aVar = aVar2;
        }
        for (int i13 = 0; i13 < i10; i13++) {
            aVar.m7959b(c1446eArr[i13]);
        }
        iArr[0] = aVar.m7963f();
        iArr[1] = aVar.m7962e();
    }

    /* JADX INFO: renamed from: r2 */
    public void m7949r2(float f10) {
        this.f6124i1 = f10;
    }

    /* JADX INFO: renamed from: s2 */
    public void m7950s2(int i10) {
        this.f6118c1 = i10;
    }

    /* JADX INFO: renamed from: t2 */
    public void m7951t2(float f10) {
        this.f6125j1 = f10;
    }

    /* JADX INFO: renamed from: u2 */
    public void m7952u2(int i10) {
        this.f6119d1 = i10;
    }

    /* JADX INFO: renamed from: v2 */
    public void m7953v2(int i10) {
        this.f6130o1 = i10;
    }

    /* JADX INFO: renamed from: w2 */
    public void m7954w2(float f10) {
        this.f6122g1 = f10;
    }

    /* JADX INFO: renamed from: x2 */
    public void m7955x2(int i10) {
        this.f6128m1 = i10;
    }

    /* JADX INFO: renamed from: y2 */
    public void m7956y2(int i10) {
        this.f6116a1 = i10;
    }

    /* JADX INFO: renamed from: z2 */
    public void m7957z2(float f10) {
        this.f6126k1 = f10;
    }
}
