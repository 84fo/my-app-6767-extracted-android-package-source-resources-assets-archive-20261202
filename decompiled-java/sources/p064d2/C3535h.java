package p064d2;

import java.util.ArrayList;
import java.util.Iterator;
import p038c2.C1442a;
import p038c2.C1445d;
import p038c2.C1446e;
import p038c2.C1447f;
import p038c2.C1449h;

/* JADX INFO: renamed from: d2.h */
/* JADX INFO: loaded from: classes.dex */
public class C3535h {

    /* JADX INFO: renamed from: a */
    public static C3529b.a f15260a = new C3529b.a();

    /* JADX INFO: renamed from: b */
    public static int f15261b = 0;

    /* JADX INFO: renamed from: c */
    public static int f15262c = 0;

    /* JADX INFO: renamed from: a */
    public static boolean m18717a(int i10, C1446e c1446e) {
        C1446e.b bVar;
        C1446e.b bVar2;
        C1446e.b bVarM7761A = c1446e.m7761A();
        C1446e.b bVarM7799T = c1446e.m7799T();
        C1447f c1447f = c1446e.m7781K() != null ? (C1447f) c1446e.m7781K() : null;
        if (c1447f != null) {
            c1447f.m7761A();
            C1446e.b bVar3 = C1446e.b.FIXED;
        }
        if (c1447f != null) {
            c1447f.m7799T();
            C1446e.b bVar4 = C1446e.b.FIXED;
        }
        C1446e.b bVar5 = C1446e.b.FIXED;
        boolean z10 = bVarM7761A == bVar5 || c1446e.mo7726n0() || bVarM7761A == C1446e.b.WRAP_CONTENT || (bVarM7761A == (bVar2 = C1446e.b.MATCH_CONSTRAINT) && c1446e.f6072w == 0 && c1446e.f6035d0 == 0.0f && c1446e.m7813a0(0)) || (bVarM7761A == bVar2 && c1446e.f6072w == 1 && c1446e.m7820d0(0, c1446e.m7805W()));
        boolean z11 = bVarM7799T == bVar5 || c1446e.mo7727o0() || bVarM7799T == C1446e.b.WRAP_CONTENT || (bVarM7799T == (bVar = C1446e.b.MATCH_CONSTRAINT) && c1446e.f6074x == 0 && c1446e.f6035d0 == 0.0f && c1446e.m7813a0(1)) || (bVarM7799T == bVar && c1446e.f6074x == 1 && c1446e.m7820d0(1, c1446e.m7870x()));
        if (c1446e.f6035d0 <= 0.0f || !(z10 || z11)) {
            return z10 && z11;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static void m18718b(int i10, C1446e c1446e, C3529b.b bVar, boolean z10) {
        C1445d c1445d;
        C1445d c1445d2;
        C1445d c1445d3;
        C1445d c1445d4;
        if (c1446e.m7828g0()) {
            return;
        }
        boolean z11 = true;
        f15261b++;
        if (!(c1446e instanceof C1447f) && c1446e.m7845m0()) {
            int i11 = i10 + 1;
            if (m18717a(i11, c1446e)) {
                C1447f.m7877U1(i11, c1446e, bVar, new C3529b.a(), C3529b.a.f15214k);
            }
        }
        C1445d c1445dMo7849o = c1446e.mo7849o(C1445d.a.LEFT);
        C1445d c1445dMo7849o2 = c1446e.mo7849o(C1445d.a.RIGHT);
        int iM7743e = c1445dMo7849o.m7743e();
        int iM7743e2 = c1445dMo7849o2.m7743e();
        if (c1445dMo7849o.m7742d() != null && c1445dMo7849o.m7752n()) {
            Iterator<C1445d> it = c1445dMo7849o.m7742d().iterator();
            while (it.hasNext()) {
                C1445d next = it.next();
                C1446e c1446e2 = next.f5975d;
                int i12 = i10 + 1;
                boolean zM18717a = m18717a(i12, c1446e2);
                if (c1446e2.m7845m0() && zM18717a) {
                    C1447f.m7877U1(i12, c1446e2, bVar, new C3529b.a(), C3529b.a.f15214k);
                }
                boolean z12 = ((next == c1446e2.f6016O && (c1445d4 = c1446e2.f6018Q.f5977f) != null && c1445d4.m7752n()) || (next == c1446e2.f6018Q && (c1445d3 = c1446e2.f6016O.f5977f) != null && c1445d3.m7752n())) ? z11 : false;
                C1446e.b bVarM7761A = c1446e2.m7761A();
                C1446e.b bVar2 = C1446e.b.MATCH_CONSTRAINT;
                if (bVarM7761A != bVar2 || zM18717a) {
                    if (!c1446e2.m7845m0()) {
                        C1445d c1445d5 = c1446e2.f6016O;
                        if (next == c1445d5 && c1446e2.f6018Q.f5977f == null) {
                            int iM7744f = c1445d5.m7744f() + iM7743e;
                            c1446e2.m7774G0(iM7744f, c1446e2.m7805W() + iM7744f);
                            m18718b(i12, c1446e2, bVar, z10);
                        } else {
                            C1445d c1445d6 = c1446e2.f6018Q;
                            if (next == c1445d6 && c1445d5.f5977f == null) {
                                int iM7744f2 = iM7743e - c1445d6.m7744f();
                                c1446e2.m7774G0(iM7744f2 - c1446e2.m7805W(), iM7744f2);
                                m18718b(i12, c1446e2, bVar, z10);
                            } else if (z12 && !c1446e2.m7833i0()) {
                                m18720d(i12, bVar, c1446e2, z10);
                            }
                        }
                    }
                } else if (c1446e2.m7761A() == bVar2 && c1446e2.f5992A >= 0 && c1446e2.f6078z >= 0 && ((c1446e2.m7803V() == 8 || (c1446e2.f6072w == 0 && c1446e2.m7866v() == 0.0f)) && !c1446e2.m7833i0() && !c1446e2.m7842l0() && z12 && !c1446e2.m7833i0())) {
                    m18721e(i12, c1446e, bVar, c1446e2, z10);
                }
                z11 = z11;
            }
        }
        boolean z13 = z11;
        if (c1446e instanceof C1449h) {
            return;
        }
        if (c1445dMo7849o2.m7742d() != null && c1445dMo7849o2.m7752n()) {
            Iterator<C1445d> it2 = c1445dMo7849o2.m7742d().iterator();
            while (it2.hasNext()) {
                C1445d next2 = it2.next();
                C1446e c1446e3 = next2.f5975d;
                int i13 = i10 + 1;
                boolean zM18717a2 = m18717a(i13, c1446e3);
                if (c1446e3.m7845m0() && zM18717a2) {
                    C1447f.m7877U1(i13, c1446e3, bVar, new C3529b.a(), C3529b.a.f15214k);
                }
                boolean z14 = ((next2 == c1446e3.f6016O && (c1445d2 = c1446e3.f6018Q.f5977f) != null && c1445d2.m7752n()) || (next2 == c1446e3.f6018Q && (c1445d = c1446e3.f6016O.f5977f) != null && c1445d.m7752n())) ? z13 : false;
                C1446e.b bVarM7761A2 = c1446e3.m7761A();
                C1446e.b bVar3 = C1446e.b.MATCH_CONSTRAINT;
                if (bVarM7761A2 != bVar3 || zM18717a2) {
                    if (!c1446e3.m7845m0()) {
                        C1445d c1445d7 = c1446e3.f6016O;
                        if (next2 == c1445d7 && c1446e3.f6018Q.f5977f == null) {
                            int iM7744f3 = c1445d7.m7744f() + iM7743e2;
                            c1446e3.m7774G0(iM7744f3, c1446e3.m7805W() + iM7744f3);
                            m18718b(i13, c1446e3, bVar, z10);
                        } else {
                            C1445d c1445d8 = c1446e3.f6018Q;
                            if (next2 == c1445d8 && c1445d7.f5977f == null) {
                                int iM7744f4 = iM7743e2 - c1445d8.m7744f();
                                c1446e3.m7774G0(iM7744f4 - c1446e3.m7805W(), iM7744f4);
                                m18718b(i13, c1446e3, bVar, z10);
                            } else if (z14 && !c1446e3.m7833i0()) {
                                m18720d(i13, bVar, c1446e3, z10);
                            }
                        }
                    }
                } else if (c1446e3.m7761A() == bVar3 && c1446e3.f5992A >= 0 && c1446e3.f6078z >= 0 && (c1446e3.m7803V() == 8 || (c1446e3.f6072w == 0 && c1446e3.m7866v() == 0.0f))) {
                    if (!c1446e3.m7833i0() && !c1446e3.m7842l0() && z14 && !c1446e3.m7833i0()) {
                        m18721e(i13, c1446e, bVar, c1446e3, z10);
                    }
                }
            }
        }
        c1446e.m7855q0();
    }

    /* JADX INFO: renamed from: c */
    public static void m18719c(int i10, C1442a c1442a, C3529b.b bVar, int i11, boolean z10) {
        if (c1442a.m7728u1()) {
            if (i11 == 0) {
                m18718b(i10 + 1, c1442a, bVar, z10);
            } else {
                m18725i(i10 + 1, c1442a, bVar);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m18720d(int i10, C3529b.b bVar, C1446e c1446e, boolean z10) {
        float fM7872y = c1446e.m7872y();
        int iM7743e = c1446e.f6016O.f5977f.m7743e();
        int iM7743e2 = c1446e.f6018Q.f5977f.m7743e();
        int iM7744f = c1446e.f6016O.m7744f() + iM7743e;
        int iM7744f2 = iM7743e2 - c1446e.f6018Q.m7744f();
        if (iM7743e == iM7743e2) {
            fM7872y = 0.5f;
        } else {
            iM7743e = iM7744f;
            iM7743e2 = iM7744f2;
        }
        int iM7805W = c1446e.m7805W();
        int i11 = (iM7743e2 - iM7743e) - iM7805W;
        if (iM7743e > iM7743e2) {
            i11 = (iM7743e - iM7743e2) - iM7805W;
        }
        int i12 = ((int) (i11 > 0 ? (fM7872y * i11) + 0.5f : fM7872y * i11)) + iM7743e;
        int i13 = i12 + iM7805W;
        if (iM7743e > iM7743e2) {
            i13 = i12 - iM7805W;
        }
        c1446e.m7774G0(i12, i13);
        m18718b(i10 + 1, c1446e, bVar, z10);
    }

    /* JADX INFO: renamed from: e */
    public static void m18721e(int i10, C1446e c1446e, C3529b.b bVar, C1446e c1446e2, boolean z10) {
        float fM7872y = c1446e2.m7872y();
        int iM7743e = c1446e2.f6016O.f5977f.m7743e() + c1446e2.f6016O.m7744f();
        int iM7743e2 = c1446e2.f6018Q.f5977f.m7743e() - c1446e2.f6018Q.m7744f();
        if (iM7743e2 >= iM7743e) {
            int iM7805W = c1446e2.m7805W();
            if (c1446e2.m7803V() != 8) {
                int i11 = c1446e2.f6072w;
                if (i11 == 2) {
                    iM7805W = (int) (c1446e2.m7872y() * 0.5f * (c1446e instanceof C1447f ? c1446e.m7805W() : c1446e.m7781K().m7805W()));
                } else if (i11 == 0) {
                    iM7805W = iM7743e2 - iM7743e;
                }
                iM7805W = Math.max(c1446e2.f6078z, iM7805W);
                int i12 = c1446e2.f5992A;
                if (i12 > 0) {
                    iM7805W = Math.min(i12, iM7805W);
                }
            }
            int i13 = iM7743e + ((int) ((fM7872y * ((iM7743e2 - iM7743e) - iM7805W)) + 0.5f));
            c1446e2.m7774G0(i13, iM7805W + i13);
            m18718b(i10 + 1, c1446e2, bVar, z10);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m18722f(int i10, C3529b.b bVar, C1446e c1446e) {
        float fM7795R = c1446e.m7795R();
        int iM7743e = c1446e.f6017P.f5977f.m7743e();
        int iM7743e2 = c1446e.f6019R.f5977f.m7743e();
        int iM7744f = c1446e.f6017P.m7744f() + iM7743e;
        int iM7744f2 = iM7743e2 - c1446e.f6019R.m7744f();
        if (iM7743e == iM7743e2) {
            fM7795R = 0.5f;
        } else {
            iM7743e = iM7744f;
            iM7743e2 = iM7744f2;
        }
        int iM7870x = c1446e.m7870x();
        int i11 = (iM7743e2 - iM7743e) - iM7870x;
        if (iM7743e > iM7743e2) {
            i11 = (iM7743e - iM7743e2) - iM7870x;
        }
        int i12 = (int) (i11 > 0 ? (fM7795R * i11) + 0.5f : fM7795R * i11);
        int i13 = iM7743e + i12;
        int i14 = i13 + iM7870x;
        if (iM7743e > iM7743e2) {
            i13 = iM7743e - i12;
            i14 = i13 - iM7870x;
        }
        c1446e.m7780J0(i13, i14);
        m18725i(i10 + 1, c1446e, bVar);
    }

    /* JADX INFO: renamed from: g */
    public static void m18723g(int i10, C1446e c1446e, C3529b.b bVar, C1446e c1446e2) {
        float fM7795R = c1446e2.m7795R();
        int iM7743e = c1446e2.f6017P.f5977f.m7743e() + c1446e2.f6017P.m7744f();
        int iM7743e2 = c1446e2.f6019R.f5977f.m7743e() - c1446e2.f6019R.m7744f();
        if (iM7743e2 >= iM7743e) {
            int iM7870x = c1446e2.m7870x();
            if (c1446e2.m7803V() != 8) {
                int i11 = c1446e2.f6074x;
                if (i11 == 2) {
                    iM7870x = (int) (fM7795R * 0.5f * (c1446e instanceof C1447f ? c1446e.m7870x() : c1446e.m7781K().m7870x()));
                } else if (i11 == 0) {
                    iM7870x = iM7743e2 - iM7743e;
                }
                iM7870x = Math.max(c1446e2.f5996C, iM7870x);
                int i12 = c1446e2.f5998D;
                if (i12 > 0) {
                    iM7870x = Math.min(i12, iM7870x);
                }
            }
            int i13 = iM7743e + ((int) ((fM7795R * ((iM7743e2 - iM7743e) - iM7870x)) + 0.5f));
            c1446e2.m7780J0(i13, iM7870x + i13);
            m18725i(i10 + 1, c1446e2, bVar);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m18724h(C1447f c1447f, C3529b.b bVar) {
        C1446e.b bVarM7761A = c1447f.m7761A();
        C1446e.b bVarM7799T = c1447f.m7799T();
        f15261b = 0;
        f15262c = 0;
        c1447f.m7867v0();
        ArrayList<C1446e> arrayListM8007s1 = c1447f.m8007s1();
        int size = arrayListM8007s1.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayListM8007s1.get(i10).m7867v0();
        }
        boolean zM7895R1 = c1447f.m7895R1();
        if (bVarM7761A == C1446e.b.FIXED) {
            c1447f.m7774G0(0, c1447f.m7805W());
        } else {
            c1447f.m7776H0(0);
        }
        boolean z10 = false;
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            C1446e c1446e = arrayListM8007s1.get(i11);
            if (c1446e instanceof C1449h) {
                C1449h c1449h = (C1449h) c1446e;
                if (c1449h.m7971t1() == 1) {
                    if (c1449h.m7972u1() != -1) {
                        c1449h.m7975x1(c1449h.m7972u1());
                    } else if (c1449h.m7973v1() != -1 && c1447f.mo7726n0()) {
                        c1449h.m7975x1(c1447f.m7805W() - c1449h.m7973v1());
                    } else if (c1447f.mo7726n0()) {
                        c1449h.m7975x1((int) ((c1449h.m7974w1() * c1447f.m7805W()) + 0.5f));
                    }
                    z10 = true;
                }
            } else if ((c1446e instanceof C1442a) && ((C1442a) c1446e).m7732y1() == 0) {
                z11 = true;
            }
        }
        if (z10) {
            for (int i12 = 0; i12 < size; i12++) {
                C1446e c1446e2 = arrayListM8007s1.get(i12);
                if (c1446e2 instanceof C1449h) {
                    C1449h c1449h2 = (C1449h) c1446e2;
                    if (c1449h2.m7971t1() == 1) {
                        m18718b(0, c1449h2, bVar, zM7895R1);
                    }
                }
            }
        }
        m18718b(0, c1447f, bVar, zM7895R1);
        if (z11) {
            for (int i13 = 0; i13 < size; i13++) {
                C1446e c1446e3 = arrayListM8007s1.get(i13);
                if (c1446e3 instanceof C1442a) {
                    C1442a c1442a = (C1442a) c1446e3;
                    if (c1442a.m7732y1() == 0) {
                        m18719c(0, c1442a, bVar, 0, zM7895R1);
                    }
                }
            }
        }
        if (bVarM7799T == C1446e.b.FIXED) {
            c1447f.m7780J0(0, c1447f.m7870x());
        } else {
            c1447f.m7778I0(0);
        }
        boolean z12 = false;
        boolean z13 = false;
        for (int i14 = 0; i14 < size; i14++) {
            C1446e c1446e4 = arrayListM8007s1.get(i14);
            if (c1446e4 instanceof C1449h) {
                C1449h c1449h3 = (C1449h) c1446e4;
                if (c1449h3.m7971t1() == 0) {
                    if (c1449h3.m7972u1() != -1) {
                        c1449h3.m7975x1(c1449h3.m7972u1());
                    } else if (c1449h3.m7973v1() != -1 && c1447f.mo7727o0()) {
                        c1449h3.m7975x1(c1447f.m7870x() - c1449h3.m7973v1());
                    } else if (c1447f.mo7727o0()) {
                        c1449h3.m7975x1((int) ((c1449h3.m7974w1() * c1447f.m7870x()) + 0.5f));
                    }
                    z12 = true;
                }
            } else if ((c1446e4 instanceof C1442a) && ((C1442a) c1446e4).m7732y1() == 1) {
                z13 = true;
            }
        }
        if (z12) {
            for (int i15 = 0; i15 < size; i15++) {
                C1446e c1446e5 = arrayListM8007s1.get(i15);
                if (c1446e5 instanceof C1449h) {
                    C1449h c1449h4 = (C1449h) c1446e5;
                    if (c1449h4.m7971t1() == 0) {
                        m18725i(1, c1449h4, bVar);
                    }
                }
            }
        }
        m18725i(0, c1447f, bVar);
        if (z13) {
            for (int i16 = 0; i16 < size; i16++) {
                C1446e c1446e6 = arrayListM8007s1.get(i16);
                if (c1446e6 instanceof C1442a) {
                    C1442a c1442a2 = (C1442a) c1446e6;
                    if (c1442a2.m7732y1() == 1) {
                        m18719c(0, c1442a2, bVar, 1, zM7895R1);
                    }
                }
            }
        }
        for (int i17 = 0; i17 < size; i17++) {
            C1446e c1446e7 = arrayListM8007s1.get(i17);
            if (c1446e7.m7845m0() && m18717a(0, c1446e7)) {
                C1447f.m7877U1(0, c1446e7, bVar, f15260a, C3529b.a.f15214k);
                if (!(c1446e7 instanceof C1449h)) {
                    m18718b(0, c1446e7, bVar, zM7895R1);
                    m18725i(0, c1446e7, bVar);
                } else if (((C1449h) c1446e7).m7971t1() == 0) {
                    m18725i(0, c1446e7, bVar);
                } else {
                    m18718b(0, c1446e7, bVar, zM7895R1);
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m18725i(int i10, C1446e c1446e, C3529b.b bVar) {
        C1445d c1445d;
        C1445d c1445d2;
        C1445d c1445d3;
        C1445d c1445d4;
        if (c1446e.m7852p0()) {
            return;
        }
        boolean z10 = true;
        f15262c++;
        if (!(c1446e instanceof C1447f) && c1446e.m7845m0()) {
            int i11 = i10 + 1;
            if (m18717a(i11, c1446e)) {
                C1447f.m7877U1(i11, c1446e, bVar, new C3529b.a(), C3529b.a.f15214k);
            }
        }
        C1445d c1445dMo7849o = c1446e.mo7849o(C1445d.a.TOP);
        C1445d c1445dMo7849o2 = c1446e.mo7849o(C1445d.a.BOTTOM);
        int iM7743e = c1445dMo7849o.m7743e();
        int iM7743e2 = c1445dMo7849o2.m7743e();
        if (c1445dMo7849o.m7742d() != null && c1445dMo7849o.m7752n()) {
            Iterator<C1445d> it = c1445dMo7849o.m7742d().iterator();
            while (it.hasNext()) {
                C1445d next = it.next();
                C1446e c1446e2 = next.f5975d;
                int i12 = i10 + 1;
                boolean zM18717a = m18717a(i12, c1446e2);
                if (c1446e2.m7845m0() && zM18717a) {
                    C1447f.m7877U1(i12, c1446e2, bVar, new C3529b.a(), C3529b.a.f15214k);
                }
                boolean z11 = ((next == c1446e2.f6017P && (c1445d4 = c1446e2.f6019R.f5977f) != null && c1445d4.m7752n()) || (next == c1446e2.f6019R && (c1445d3 = c1446e2.f6017P.f5977f) != null && c1445d3.m7752n())) ? z10 : false;
                C1446e.b bVarM7799T = c1446e2.m7799T();
                boolean z12 = z10;
                C1446e.b bVar2 = C1446e.b.MATCH_CONSTRAINT;
                if (bVarM7799T != bVar2 || zM18717a) {
                    if (!c1446e2.m7845m0()) {
                        C1445d c1445d5 = c1446e2.f6017P;
                        if (next == c1445d5 && c1446e2.f6019R.f5977f == null) {
                            int iM7744f = c1445d5.m7744f() + iM7743e;
                            c1446e2.m7780J0(iM7744f, c1446e2.m7870x() + iM7744f);
                            m18725i(i12, c1446e2, bVar);
                        } else {
                            C1445d c1445d6 = c1446e2.f6019R;
                            if (next == c1445d6 && c1445d5.f5977f == null) {
                                int iM7744f2 = iM7743e - c1445d6.m7744f();
                                c1446e2.m7780J0(iM7744f2 - c1446e2.m7870x(), iM7744f2);
                                m18725i(i12, c1446e2, bVar);
                            } else if (z11 && !c1446e2.m7839k0()) {
                                m18722f(i12, bVar, c1446e2);
                            }
                        }
                    }
                } else if (c1446e2.m7799T() == bVar2 && c1446e2.f5998D >= 0 && c1446e2.f5996C >= 0 && ((c1446e2.m7803V() == 8 || (c1446e2.f6074x == 0 && c1446e2.m7866v() == 0.0f)) && !c1446e2.m7839k0() && !c1446e2.m7842l0() && z11 && !c1446e2.m7839k0())) {
                    m18723g(i12, c1446e, bVar, c1446e2);
                }
                z10 = z12;
            }
        }
        boolean z13 = z10;
        if (c1446e instanceof C1449h) {
            return;
        }
        if (c1445dMo7849o2.m7742d() != null && c1445dMo7849o2.m7752n()) {
            Iterator<C1445d> it2 = c1445dMo7849o2.m7742d().iterator();
            while (it2.hasNext()) {
                C1445d next2 = it2.next();
                C1446e c1446e3 = next2.f5975d;
                int i13 = i10 + 1;
                boolean zM18717a2 = m18717a(i13, c1446e3);
                if (c1446e3.m7845m0() && zM18717a2) {
                    C1447f.m7877U1(i13, c1446e3, bVar, new C3529b.a(), C3529b.a.f15214k);
                }
                boolean z14 = ((next2 == c1446e3.f6017P && (c1445d2 = c1446e3.f6019R.f5977f) != null && c1445d2.m7752n()) || (next2 == c1446e3.f6019R && (c1445d = c1446e3.f6017P.f5977f) != null && c1445d.m7752n())) ? z13 : false;
                C1446e.b bVarM7799T2 = c1446e3.m7799T();
                C1446e.b bVar3 = C1446e.b.MATCH_CONSTRAINT;
                if (bVarM7799T2 != bVar3 || zM18717a2) {
                    if (!c1446e3.m7845m0()) {
                        C1445d c1445d7 = c1446e3.f6017P;
                        if (next2 == c1445d7 && c1446e3.f6019R.f5977f == null) {
                            int iM7744f3 = c1445d7.m7744f() + iM7743e2;
                            c1446e3.m7780J0(iM7744f3, c1446e3.m7870x() + iM7744f3);
                            m18725i(i13, c1446e3, bVar);
                        } else {
                            C1445d c1445d8 = c1446e3.f6019R;
                            if (next2 == c1445d8 && c1445d7.f5977f == null) {
                                int iM7744f4 = iM7743e2 - c1445d8.m7744f();
                                c1446e3.m7780J0(iM7744f4 - c1446e3.m7870x(), iM7744f4);
                                m18725i(i13, c1446e3, bVar);
                            } else if (z14 && !c1446e3.m7839k0()) {
                                m18722f(i13, bVar, c1446e3);
                            }
                        }
                    }
                } else if (c1446e3.m7799T() == bVar3 && c1446e3.f5998D >= 0 && c1446e3.f5996C >= 0 && (c1446e3.m7803V() == 8 || (c1446e3.f6074x == 0 && c1446e3.m7866v() == 0.0f))) {
                    if (!c1446e3.m7839k0() && !c1446e3.m7842l0() && z14 && !c1446e3.m7839k0()) {
                        m18723g(i13, c1446e, bVar, c1446e3);
                    }
                }
            }
        }
        C1445d c1445dMo7849o3 = c1446e.mo7849o(C1445d.a.BASELINE);
        if (c1445dMo7849o3.m7742d() != null && c1445dMo7849o3.m7752n()) {
            int iM7743e3 = c1445dMo7849o3.m7743e();
            for (C1445d c1445d9 : c1445dMo7849o3.m7742d()) {
                C1446e c1446e4 = c1445d9.f5975d;
                int i14 = i10 + 1;
                boolean zM18717a3 = m18717a(i14, c1446e4);
                if (c1446e4.m7845m0() && zM18717a3) {
                    C1447f.m7877U1(i14, c1446e4, bVar, new C3529b.a(), C3529b.a.f15214k);
                }
                if (c1446e4.m7799T() != C1446e.b.MATCH_CONSTRAINT || zM18717a3) {
                    if (!c1446e4.m7845m0() && c1445d9 == c1446e4.f6020S) {
                        c1446e4.m7772F0(c1445d9.m7744f() + iM7743e3);
                        m18725i(i14, c1446e4, bVar);
                    }
                }
            }
        }
        c1446e.m7858r0();
    }
}
