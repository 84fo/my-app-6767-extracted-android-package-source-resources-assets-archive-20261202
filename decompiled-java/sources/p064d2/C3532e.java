package p064d2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p038c2.C1445d;
import p038c2.C1446e;
import p038c2.C1447f;
import p038c2.C1449h;
import p038c2.C1451j;

/* JADX INFO: renamed from: d2.e */
/* JADX INFO: loaded from: classes.dex */
public class C3532e {

    /* JADX INFO: renamed from: a */
    public C1447f f15229a;

    /* JADX INFO: renamed from: d */
    public C1447f f15232d;

    /* JADX INFO: renamed from: b */
    public boolean f15230b = true;

    /* JADX INFO: renamed from: c */
    public boolean f15231c = true;

    /* JADX INFO: renamed from: e */
    public ArrayList<AbstractC3543p> f15233e = new ArrayList<>();

    /* JADX INFO: renamed from: f */
    public ArrayList<C3540m> f15234f = new ArrayList<>();

    /* JADX INFO: renamed from: g */
    public C3529b.b f15235g = null;

    /* JADX INFO: renamed from: h */
    public C3529b.a f15236h = new C3529b.a();

    /* JADX INFO: renamed from: i */
    public ArrayList<C3540m> f15237i = new ArrayList<>();

    public C3532e(C1447f c1447f) {
        this.f15229a = c1447f;
        this.f15232d = c1447f;
    }

    /* JADX INFO: renamed from: a */
    public final void m18699a(C3533f c3533f, int i10, int i11, C3533f c3533f2, ArrayList<C3540m> arrayList, C3540m c3540m) {
        int i12;
        C3533f c3533f3;
        ArrayList<C3540m> arrayList2;
        AbstractC3543p abstractC3543p = c3533f.f15241d;
        if (abstractC3543p.f15292c == null) {
            C1447f c1447f = this.f15229a;
            if (abstractC3543p == c1447f.f6036e || abstractC3543p == c1447f.f6038f) {
                return;
            }
            if (c3540m == null) {
                c3540m = new C3540m(abstractC3543p, i11);
                arrayList.add(c3540m);
            }
            C3540m c3540m2 = c3540m;
            abstractC3543p.f15292c = c3540m2;
            c3540m2.m18734a(abstractC3543p);
            for (InterfaceC3531d interfaceC3531d : abstractC3543p.f15297h.f15248k) {
                if (interfaceC3531d instanceof C3533f) {
                    i12 = i10;
                    c3533f3 = c3533f2;
                    arrayList2 = arrayList;
                    m18699a((C3533f) interfaceC3531d, i12, 0, c3533f3, arrayList2, c3540m2);
                } else {
                    i12 = i10;
                    c3533f3 = c3533f2;
                    arrayList2 = arrayList;
                }
                i10 = i12;
                c3533f2 = c3533f3;
                arrayList = arrayList2;
            }
            int i13 = i10;
            C3533f c3533f4 = c3533f2;
            ArrayList<C3540m> arrayList3 = arrayList;
            for (InterfaceC3531d interfaceC3531d2 : abstractC3543p.f15298i.f15248k) {
                if (interfaceC3531d2 instanceof C3533f) {
                    m18699a((C3533f) interfaceC3531d2, i13, 1, c3533f4, arrayList3, c3540m2);
                }
            }
            if (i13 == 1 && (abstractC3543p instanceof C3541n)) {
                for (InterfaceC3531d interfaceC3531d3 : ((C3541n) abstractC3543p).f15273k.f15248k) {
                    if (interfaceC3531d3 instanceof C3533f) {
                        m18699a((C3533f) interfaceC3531d3, i13, 2, c3533f4, arrayList3, c3540m2);
                    }
                }
            }
            for (C3533f c3533f5 : abstractC3543p.f15297h.f15249l) {
                if (c3533f5 == c3533f4) {
                    c3540m2.f15267b = true;
                }
                m18699a(c3533f5, i13, 0, c3533f4, arrayList3, c3540m2);
            }
            for (C3533f c3533f6 : abstractC3543p.f15298i.f15249l) {
                if (c3533f6 == c3533f4) {
                    c3540m2.f15267b = true;
                }
                m18699a(c3533f6, i13, 1, c3533f4, arrayList3, c3540m2);
            }
            if (i13 == 1 && (abstractC3543p instanceof C3541n)) {
                Iterator<C3533f> it = ((C3541n) abstractC3543p).f15273k.f15249l.iterator();
                while (it.hasNext()) {
                    m18699a(it.next(), i13, 2, c3533f4, arrayList3, c3540m2);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0224 A[PHI: r9
      0x0224: PHI (r9v10 c2.e$b) = (r9v8 c2.e$b), (r9v11 c2.e$b) binds: [B:122:0x0263, B:115:0x0221] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final boolean m18700b(C1447f c1447f) {
        C1446e.b bVar;
        int i10;
        C1446e.b bVar2;
        float f10;
        float f11;
        C1446e.b bVar3;
        C1446e.b bVar4;
        C1446e.b bVar5;
        ArrayList<C1446e> arrayList = c1447f.f6184L0;
        int size = arrayList.size();
        char c10 = 0;
        int i11 = 0;
        while (i11 < size) {
            C1446e c1446e = arrayList.get(i11);
            i11++;
            C1446e c1446e2 = c1446e;
            C1446e.b[] bVarArr = c1446e2.f6027Z;
            C1446e.b bVar6 = bVarArr[c10];
            C1446e.b bVar7 = bVarArr[1];
            if (c1446e2.m7803V() == 8) {
                c1446e2.f6028a = true;
            } else {
                if (c1446e2.f5994B < 1.0f && bVar6 == C1446e.b.MATCH_CONSTRAINT) {
                    c1446e2.f6072w = 2;
                }
                if (c1446e2.f6000E < 1.0f && bVar7 == C1446e.b.MATCH_CONSTRAINT) {
                    c1446e2.f6074x = 2;
                }
                if (c1446e2.m7866v() > 0.0f) {
                    C1446e.b bVar8 = C1446e.b.MATCH_CONSTRAINT;
                    if (bVar6 == bVar8 && (bVar7 == C1446e.b.WRAP_CONTENT || bVar7 == C1446e.b.FIXED)) {
                        c1446e2.f6072w = 3;
                    } else if (bVar7 == bVar8 && (bVar6 == C1446e.b.WRAP_CONTENT || bVar6 == C1446e.b.FIXED)) {
                        c1446e2.f6074x = 3;
                    } else if (bVar6 == bVar8 && bVar7 == bVar8) {
                        if (c1446e2.f6072w == 0) {
                            c1446e2.f6072w = 3;
                        }
                        if (c1446e2.f6074x == 0) {
                            c1446e2.f6074x = 3;
                        }
                    }
                }
                C1446e.b bVar9 = C1446e.b.MATCH_CONSTRAINT;
                if (bVar6 == bVar9 && c1446e2.f6072w == 1 && (c1446e2.f6016O.f5977f == null || c1446e2.f6018Q.f5977f == null)) {
                    bVar6 = C1446e.b.WRAP_CONTENT;
                }
                if (bVar7 == bVar9 && c1446e2.f6074x == 1 && (c1446e2.f6017P.f5977f == null || c1446e2.f6019R.f5977f == null)) {
                    bVar7 = C1446e.b.WRAP_CONTENT;
                }
                C3539l c3539l = c1446e2.f6036e;
                c3539l.f15293d = bVar6;
                int i12 = c1446e2.f6072w;
                c3539l.f15290a = i12;
                C3541n c3541n = c1446e2.f6038f;
                c3541n.f15293d = bVar7;
                int i13 = c1446e2.f6074x;
                c3541n.f15290a = i13;
                C1446e.b bVar10 = C1446e.b.MATCH_PARENT;
                char c11 = c10;
                if ((bVar6 == bVar10 || bVar6 == C1446e.b.FIXED || bVar6 == C1446e.b.WRAP_CONTENT) && (bVar7 == bVar10 || bVar7 == C1446e.b.FIXED || bVar7 == C1446e.b.WRAP_CONTENT)) {
                    C1446e.b bVar11 = bVar7;
                    C1446e.b bVar12 = bVar6;
                    int iM7805W = c1446e2.m7805W();
                    if (bVar12 == bVar10) {
                        iM7805W = (c1447f.m7805W() - c1446e2.f6016O.f5978g) - c1446e2.f6018Q.f5978g;
                        bVar12 = C1446e.b.FIXED;
                    }
                    int i14 = iM7805W;
                    int iM7870x = c1446e2.m7870x();
                    if (bVar11 == bVar10) {
                        iM7870x = (c1447f.m7870x() - c1446e2.f6017P.f5978g) - c1446e2.f6019R.f5978g;
                        bVar11 = C1446e.b.FIXED;
                    }
                    m18710l(c1446e2, bVar12, i14, bVar11, iM7870x);
                    c1446e2.f6036e.f15294e.mo18715d(c1446e2.m7805W());
                    c1446e2.f6038f.f15294e.mo18715d(c1446e2.m7870x());
                    c1446e2.f6028a = true;
                } else {
                    if (bVar6 == bVar9) {
                        bVar2 = bVar9;
                        f11 = 0.5f;
                        C1446e.b bVar13 = C1446e.b.WRAP_CONTENT;
                        f10 = 1.0f;
                        if (bVar7 != bVar13 && bVar7 != C1446e.b.FIXED) {
                            bVar = bVar7;
                            i10 = 3;
                        } else if (i12 == 3) {
                            if (bVar7 == bVar13) {
                                m18710l(c1446e2, bVar13, 0, bVar13, 0);
                            }
                            int iM7870x2 = c1446e2.m7870x();
                            int i15 = (int) ((iM7870x2 * c1446e2.f6035d0) + 0.5f);
                            C1446e.b bVar14 = C1446e.b.FIXED;
                            m18710l(c1446e2, bVar14, i15, bVar14, iM7870x2);
                            c1446e2.f6036e.f15294e.mo18715d(c1446e2.m7805W());
                            c1446e2.f6038f.f15294e.mo18715d(c1446e2.m7870x());
                            c1446e2.f6028a = true;
                        } else if (i12 == 1) {
                            m18710l(c1446e2, bVar13, 0, bVar7, 0);
                            c1446e2.f6036e.f15294e.f15259m = c1446e2.m7805W();
                        } else {
                            bVar = bVar7;
                            i10 = 3;
                            if (i12 == 2) {
                                C1446e.b bVar15 = c1447f.f6027Z[c11];
                                C1446e.b bVar16 = C1446e.b.FIXED;
                                if (bVar15 == bVar16 || bVar15 == bVar10) {
                                    m18710l(c1446e2, bVar16, (int) ((c1446e2.f5994B * c1447f.m7805W()) + 0.5f), bVar, c1446e2.m7870x());
                                    c1446e2.f6036e.f15294e.mo18715d(c1446e2.m7805W());
                                    c1446e2.f6038f.f15294e.mo18715d(c1446e2.m7870x());
                                    c1446e2.f6028a = true;
                                }
                            } else {
                                C1445d[] c1445dArr = c1446e2.f6024W;
                                if (c1445dArr[c11].f5977f == null || c1445dArr[1].f5977f == null) {
                                    m18710l(c1446e2, bVar13, 0, bVar, 0);
                                    c1446e2.f6036e.f15294e.mo18715d(c1446e2.m7805W());
                                    c1446e2.f6038f.f15294e.mo18715d(c1446e2.m7870x());
                                    c1446e2.f6028a = true;
                                }
                            }
                        }
                    } else {
                        bVar = bVar7;
                        i10 = 3;
                        bVar2 = bVar9;
                        f10 = 1.0f;
                        f11 = 0.5f;
                    }
                    if (bVar != bVar2 || (bVar6 != (bVar4 = C1446e.b.WRAP_CONTENT) && bVar6 != C1446e.b.FIXED)) {
                        bVar3 = bVar6;
                    } else if (i13 == i10) {
                        if (bVar6 == bVar4) {
                            m18710l(c1446e2, bVar4, 0, bVar4, 0);
                        }
                        int iM7805W2 = c1446e2.m7805W();
                        float f12 = c1446e2.f6035d0;
                        if (c1446e2.m7868w() == -1) {
                            f12 = f10 / f12;
                        }
                        C1446e.b bVar17 = C1446e.b.FIXED;
                        m18710l(c1446e2, bVar17, iM7805W2, bVar17, (int) ((iM7805W2 * f12) + f11));
                        c1446e2.f6036e.f15294e.mo18715d(c1446e2.m7805W());
                        c1446e2.f6038f.f15294e.mo18715d(c1446e2.m7870x());
                        c1446e2.f6028a = true;
                    } else if (i13 == 1) {
                        m18710l(c1446e2, bVar6, 0, bVar4, 0);
                        c1446e2.f6038f.f15294e.f15259m = c1446e2.m7870x();
                    } else {
                        bVar3 = bVar6;
                        if (i13 == 2) {
                            C1446e.b bVar18 = c1447f.f6027Z[1];
                            bVar5 = bVar;
                            C1446e.b bVar19 = C1446e.b.FIXED;
                            if (bVar18 == bVar19 || bVar18 == bVar10) {
                                m18710l(c1446e2, bVar3, c1446e2.m7805W(), bVar19, (int) ((c1446e2.f6000E * c1447f.m7870x()) + f11));
                                c1446e2.f6036e.f15294e.mo18715d(c1446e2.m7805W());
                                c1446e2.f6038f.f15294e.mo18715d(c1446e2.m7870x());
                                c1446e2.f6028a = true;
                            } else {
                                bVar = bVar5;
                            }
                        } else {
                            bVar5 = bVar;
                            C1445d[] c1445dArr2 = c1446e2.f6024W;
                            if (c1445dArr2[2].f5977f == null || c1445dArr2[i10].f5977f == null) {
                                m18710l(c1446e2, bVar4, 0, bVar5, 0);
                                c1446e2.f6036e.f15294e.mo18715d(c1446e2.m7805W());
                                c1446e2.f6038f.f15294e.mo18715d(c1446e2.m7870x());
                                c1446e2.f6028a = true;
                            } else {
                                bVar = bVar5;
                            }
                        }
                    }
                    if (bVar3 == bVar2 && bVar == bVar2) {
                        if (i12 == 1 || i13 == 1) {
                            C1446e.b bVar20 = C1446e.b.WRAP_CONTENT;
                            m18710l(c1446e2, bVar20, 0, bVar20, 0);
                            c1446e2.f6036e.f15294e.f15259m = c1446e2.m7805W();
                            c1446e2.f6038f.f15294e.f15259m = c1446e2.m7870x();
                        } else if (i13 == 2 && i12 == 2) {
                            C1446e.b[] bVarArr2 = c1447f.f6027Z;
                            C1446e.b bVar21 = bVarArr2[c11];
                            C1446e.b bVar22 = C1446e.b.FIXED;
                            if (bVar21 == bVar22 && bVarArr2[1] == bVar22) {
                                m18710l(c1446e2, bVar22, (int) ((c1446e2.f5994B * c1447f.m7805W()) + f11), bVar22, (int) ((c1446e2.f6000E * c1447f.m7870x()) + f11));
                                c1446e2.f6036e.f15294e.mo18715d(c1446e2.m7805W());
                                c1446e2.f6038f.f15294e.mo18715d(c1446e2.m7870x());
                                c1446e2.f6028a = true;
                            }
                        }
                    }
                }
                c10 = c11;
            }
        }
        return c10;
    }

    /* JADX INFO: renamed from: c */
    public void m18701c() {
        m18702d(this.f15233e);
        this.f15237i.clear();
        C3540m.f15265h = 0;
        m18707i(this.f15229a.f6036e, 0, this.f15237i);
        m18707i(this.f15229a.f6038f, 1, this.f15237i);
        this.f15230b = false;
    }

    /* JADX INFO: renamed from: d */
    public void m18702d(ArrayList<AbstractC3543p> arrayList) {
        arrayList.clear();
        this.f15232d.f6036e.mo18693f();
        this.f15232d.f6038f.mo18693f();
        arrayList.add(this.f15232d.f6036e);
        arrayList.add(this.f15232d.f6038f);
        ArrayList<C1446e> arrayList2 = this.f15232d.f6184L0;
        int size = arrayList2.size();
        HashSet hashSet = null;
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            C1446e c1446e = arrayList2.get(i11);
            i11++;
            C1446e c1446e2 = c1446e;
            if (c1446e2 instanceof C1449h) {
                arrayList.add(new C3537j(c1446e2));
            } else {
                if (c1446e2.m7833i0()) {
                    if (c1446e2.f6032c == null) {
                        c1446e2.f6032c = new C3530c(c1446e2, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(c1446e2.f6032c);
                } else {
                    arrayList.add(c1446e2.f6036e);
                }
                if (c1446e2.m7839k0()) {
                    if (c1446e2.f6034d == null) {
                        c1446e2.f6034d = new C3530c(c1446e2, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(c1446e2.f6034d);
                } else {
                    arrayList.add(c1446e2.f6038f);
                }
                if (c1446e2 instanceof C1451j) {
                    arrayList.add(new C3538k(c1446e2));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        int size2 = arrayList.size();
        int i12 = 0;
        while (i12 < size2) {
            AbstractC3543p abstractC3543p = arrayList.get(i12);
            i12++;
            abstractC3543p.mo18693f();
        }
        int size3 = arrayList.size();
        while (i10 < size3) {
            AbstractC3543p abstractC3543p2 = arrayList.get(i10);
            i10++;
            AbstractC3543p abstractC3543p3 = abstractC3543p2;
            if (abstractC3543p3.f15291b != this.f15232d) {
                abstractC3543p3.mo18691d();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m18703e(C1447f c1447f, int i10) {
        int size = this.f15237i.size();
        long jMax = 0;
        for (int i11 = 0; i11 < size; i11++) {
            jMax = Math.max(jMax, this.f15237i.get(i11).m18735b(c1447f, i10));
        }
        return (int) jMax;
    }

    /* JADX INFO: renamed from: f */
    public boolean m18704f(boolean z10) {
        boolean z11;
        boolean z12 = false;
        if (this.f15230b || this.f15231c) {
            ArrayList<C1446e> arrayList = this.f15229a.f6184L0;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                C1446e c1446e = arrayList.get(i10);
                i10++;
                C1446e c1446e2 = c1446e;
                c1446e2.m7847n();
                c1446e2.f6028a = false;
                c1446e2.f6036e.m18733r();
                c1446e2.f6038f.m18738q();
            }
            this.f15229a.m7847n();
            C1447f c1447f = this.f15229a;
            c1447f.f6028a = false;
            c1447f.f6036e.m18733r();
            this.f15229a.f6038f.m18738q();
            this.f15231c = false;
        }
        if (m18700b(this.f15232d)) {
            return false;
        }
        this.f15229a.m7848n1(0);
        this.f15229a.m7850o1(0);
        C1446e.b bVarM7864u = this.f15229a.m7864u(0);
        C1446e.b bVarM7864u2 = this.f15229a.m7864u(1);
        if (this.f15230b) {
            m18701c();
        }
        int iM7807X = this.f15229a.m7807X();
        int iM7809Y = this.f15229a.m7809Y();
        this.f15229a.f6036e.f15297h.mo18715d(iM7807X);
        this.f15229a.f6038f.f15297h.mo18715d(iM7809Y);
        m18711m();
        C1446e.b bVar = C1446e.b.WRAP_CONTENT;
        if (bVarM7864u == bVar || bVarM7864u2 == bVar) {
            if (z10) {
                ArrayList<AbstractC3543p> arrayList2 = this.f15233e;
                int size2 = arrayList2.size();
                int i11 = 0;
                while (i11 < size2) {
                    AbstractC3543p abstractC3543p = arrayList2.get(i11);
                    i11++;
                    if (!abstractC3543p.mo18695m()) {
                        z10 = false;
                        break;
                    }
                }
            }
            if (z10 && bVarM7864u == C1446e.b.WRAP_CONTENT) {
                this.f15229a.m7794Q0(C1446e.b.FIXED);
                C1447f c1447f2 = this.f15229a;
                c1447f2.m7843l1(m18703e(c1447f2, 0));
                C1447f c1447f3 = this.f15229a;
                c1447f3.f6036e.f15294e.mo18715d(c1447f3.m7805W());
            }
            if (z10 && bVarM7864u2 == C1446e.b.WRAP_CONTENT) {
                this.f15229a.m7831h1(C1446e.b.FIXED);
                C1447f c1447f4 = this.f15229a;
                c1447f4.m7786M0(m18703e(c1447f4, 1));
                C1447f c1447f5 = this.f15229a;
                c1447f5.f6038f.f15294e.mo18715d(c1447f5.m7870x());
            }
        }
        C1447f c1447f6 = this.f15229a;
        C1446e.b bVar2 = c1447f6.f6027Z[0];
        C1446e.b bVar3 = C1446e.b.FIXED;
        if (bVar2 == bVar3 || bVar2 == C1446e.b.MATCH_PARENT) {
            int iM7805W = c1447f6.m7805W() + iM7807X;
            this.f15229a.f6036e.f15298i.mo18715d(iM7805W);
            this.f15229a.f6036e.f15294e.mo18715d(iM7805W - iM7807X);
            m18711m();
            C1447f c1447f7 = this.f15229a;
            C1446e.b bVar4 = c1447f7.f6027Z[1];
            if (bVar4 == bVar3 || bVar4 == C1446e.b.MATCH_PARENT) {
                int iM7870x = c1447f7.m7870x() + iM7809Y;
                this.f15229a.f6038f.f15298i.mo18715d(iM7870x);
                this.f15229a.f6038f.f15294e.mo18715d(iM7870x - iM7809Y);
            }
            m18711m();
            z11 = true;
        } else {
            z11 = false;
        }
        ArrayList<AbstractC3543p> arrayList3 = this.f15233e;
        int size3 = arrayList3.size();
        int i12 = 0;
        while (i12 < size3) {
            AbstractC3543p abstractC3543p2 = arrayList3.get(i12);
            i12++;
            AbstractC3543p abstractC3543p3 = abstractC3543p2;
            if (abstractC3543p3.f15291b != this.f15229a || abstractC3543p3.f15296g) {
                abstractC3543p3.mo18692e();
            }
        }
        ArrayList<AbstractC3543p> arrayList4 = this.f15233e;
        int size4 = arrayList4.size();
        int i13 = 0;
        while (i13 < size4) {
            AbstractC3543p abstractC3543p4 = arrayList4.get(i13);
            i13++;
            AbstractC3543p abstractC3543p5 = abstractC3543p4;
            if (z11 || abstractC3543p5.f15291b != this.f15229a) {
                if (!abstractC3543p5.f15297h.f15247j || ((!abstractC3543p5.f15298i.f15247j && !(abstractC3543p5 instanceof C3537j)) || (!abstractC3543p5.f15294e.f15247j && !(abstractC3543p5 instanceof C3530c) && !(abstractC3543p5 instanceof C3537j)))) {
                    this.f15229a.m7794Q0(bVarM7864u);
                    this.f15229a.m7831h1(bVarM7864u2);
                    return z12;
                }
            }
        }
        z12 = true;
        this.f15229a.m7794Q0(bVarM7864u);
        this.f15229a.m7831h1(bVarM7864u2);
        return z12;
    }

    /* JADX INFO: renamed from: g */
    public boolean m18705g(boolean z10) {
        if (this.f15230b) {
            ArrayList<C1446e> arrayList = this.f15229a.f6184L0;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                C1446e c1446e = arrayList.get(i10);
                i10++;
                C1446e c1446e2 = c1446e;
                c1446e2.m7847n();
                c1446e2.f6028a = false;
                C3539l c3539l = c1446e2.f6036e;
                c3539l.f15294e.f15247j = false;
                c3539l.f15296g = false;
                c3539l.m18733r();
                C3541n c3541n = c1446e2.f6038f;
                c3541n.f15294e.f15247j = false;
                c3541n.f15296g = false;
                c3541n.m18738q();
            }
            this.f15229a.m7847n();
            C1447f c1447f = this.f15229a;
            c1447f.f6028a = false;
            C3539l c3539l2 = c1447f.f6036e;
            c3539l2.f15294e.f15247j = false;
            c3539l2.f15296g = false;
            c3539l2.m18733r();
            C3541n c3541n2 = this.f15229a.f6038f;
            c3541n2.f15294e.f15247j = false;
            c3541n2.f15296g = false;
            c3541n2.m18738q();
            m18701c();
        }
        if (m18700b(this.f15232d)) {
            return false;
        }
        this.f15229a.m7848n1(0);
        this.f15229a.m7850o1(0);
        this.f15229a.f6036e.f15297h.mo18715d(0);
        this.f15229a.f6038f.f15297h.mo18715d(0);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c0  */
    /* JADX INFO: renamed from: h */
    public boolean m18706h(boolean z10, int i10) {
        boolean z11;
        C1446e.b bVar;
        boolean z12 = false;
        C1446e.b bVarM7864u = this.f15229a.m7864u(0);
        C1446e.b bVarM7864u2 = this.f15229a.m7864u(1);
        int iM7807X = this.f15229a.m7807X();
        int iM7809Y = this.f15229a.m7809Y();
        if (z10 && (bVarM7864u == (bVar = C1446e.b.WRAP_CONTENT) || bVarM7864u2 == bVar)) {
            ArrayList<AbstractC3543p> arrayList = this.f15233e;
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                AbstractC3543p abstractC3543p = arrayList.get(i11);
                i11++;
                AbstractC3543p abstractC3543p2 = abstractC3543p;
                if (abstractC3543p2.f15295f == i10 && !abstractC3543p2.mo18695m()) {
                    z10 = false;
                    break;
                }
            }
            if (i10 == 0) {
                if (z10 && bVarM7864u == C1446e.b.WRAP_CONTENT) {
                    this.f15229a.m7794Q0(C1446e.b.FIXED);
                    C1447f c1447f = this.f15229a;
                    c1447f.m7843l1(m18703e(c1447f, 0));
                    C1447f c1447f2 = this.f15229a;
                    c1447f2.f6036e.f15294e.mo18715d(c1447f2.m7805W());
                }
            } else if (z10 && bVarM7864u2 == C1446e.b.WRAP_CONTENT) {
                this.f15229a.m7831h1(C1446e.b.FIXED);
                C1447f c1447f3 = this.f15229a;
                c1447f3.m7786M0(m18703e(c1447f3, 1));
                C1447f c1447f4 = this.f15229a;
                c1447f4.f6038f.f15294e.mo18715d(c1447f4.m7870x());
            }
        }
        if (i10 == 0) {
            C1447f c1447f5 = this.f15229a;
            C1446e.b bVar2 = c1447f5.f6027Z[0];
            if (bVar2 == C1446e.b.FIXED || bVar2 == C1446e.b.MATCH_PARENT) {
                int iM7805W = c1447f5.m7805W() + iM7807X;
                this.f15229a.f6036e.f15298i.mo18715d(iM7805W);
                this.f15229a.f6036e.f15294e.mo18715d(iM7805W - iM7807X);
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            C1447f c1447f6 = this.f15229a;
            C1446e.b bVar3 = c1447f6.f6027Z[1];
            if (bVar3 == C1446e.b.FIXED || bVar3 == C1446e.b.MATCH_PARENT) {
                int iM7870x = c1447f6.m7870x() + iM7809Y;
                this.f15229a.f6038f.f15298i.mo18715d(iM7870x);
                this.f15229a.f6038f.f15294e.mo18715d(iM7870x - iM7809Y);
                z11 = true;
            } else {
                z11 = false;
            }
        }
        m18711m();
        ArrayList<AbstractC3543p> arrayList2 = this.f15233e;
        int size2 = arrayList2.size();
        int i12 = 0;
        while (i12 < size2) {
            AbstractC3543p abstractC3543p3 = arrayList2.get(i12);
            i12++;
            AbstractC3543p abstractC3543p4 = abstractC3543p3;
            if (abstractC3543p4.f15295f == i10 && (abstractC3543p4.f15291b != this.f15229a || abstractC3543p4.f15296g)) {
                abstractC3543p4.mo18692e();
            }
        }
        ArrayList<AbstractC3543p> arrayList3 = this.f15233e;
        int size3 = arrayList3.size();
        int i13 = 0;
        while (i13 < size3) {
            AbstractC3543p abstractC3543p5 = arrayList3.get(i13);
            i13++;
            AbstractC3543p abstractC3543p6 = abstractC3543p5;
            if (abstractC3543p6.f15295f == i10 && (z11 || abstractC3543p6.f15291b != this.f15229a)) {
                if (!abstractC3543p6.f15297h.f15247j || !abstractC3543p6.f15298i.f15247j || (!(abstractC3543p6 instanceof C3530c) && !abstractC3543p6.f15294e.f15247j)) {
                    this.f15229a.m7794Q0(bVarM7864u);
                    this.f15229a.m7831h1(bVarM7864u2);
                    return z12;
                }
            }
        }
        z12 = true;
        this.f15229a.m7794Q0(bVarM7864u);
        this.f15229a.m7831h1(bVarM7864u2);
        return z12;
    }

    /* JADX INFO: renamed from: i */
    public final void m18707i(AbstractC3543p abstractC3543p, int i10, ArrayList<C3540m> arrayList) {
        for (InterfaceC3531d interfaceC3531d : abstractC3543p.f15297h.f15248k) {
            if (interfaceC3531d instanceof C3533f) {
                m18699a((C3533f) interfaceC3531d, i10, 0, abstractC3543p.f15298i, arrayList, null);
            } else if (interfaceC3531d instanceof AbstractC3543p) {
                m18699a(((AbstractC3543p) interfaceC3531d).f15297h, i10, 0, abstractC3543p.f15298i, arrayList, null);
            }
        }
        for (InterfaceC3531d interfaceC3531d2 : abstractC3543p.f15298i.f15248k) {
            if (interfaceC3531d2 instanceof C3533f) {
                m18699a((C3533f) interfaceC3531d2, i10, 1, abstractC3543p.f15297h, arrayList, null);
            } else if (interfaceC3531d2 instanceof AbstractC3543p) {
                m18699a(((AbstractC3543p) interfaceC3531d2).f15298i, i10, 1, abstractC3543p.f15297h, arrayList, null);
            }
        }
        int i11 = i10;
        if (i11 == 1) {
            for (InterfaceC3531d interfaceC3531d3 : ((C3541n) abstractC3543p).f15273k.f15248k) {
                if (interfaceC3531d3 instanceof C3533f) {
                    m18699a((C3533f) interfaceC3531d3, i11, 2, null, arrayList, null);
                }
                i11 = i10;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void m18708j() {
        this.f15230b = true;
    }

    /* JADX INFO: renamed from: k */
    public void m18709k() {
        this.f15231c = true;
    }

    /* JADX INFO: renamed from: l */
    public final void m18710l(C1446e c1446e, C1446e.b bVar, int i10, C1446e.b bVar2, int i11) {
        C3529b.a aVar = this.f15236h;
        aVar.f15217a = bVar;
        aVar.f15218b = bVar2;
        aVar.f15219c = i10;
        aVar.f15220d = i11;
        this.f15235g.mo1711b(c1446e, aVar);
        c1446e.m7843l1(this.f15236h.f15221e);
        c1446e.m7786M0(this.f15236h.f15222f);
        c1446e.m7784L0(this.f15236h.f15224h);
        c1446e.m7764B0(this.f15236h.f15223g);
    }

    /* JADX INFO: renamed from: m */
    public void m18711m() {
        C3534g c3534g;
        ArrayList<C1446e> arrayList = this.f15229a.f6184L0;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            C1446e c1446e = arrayList.get(i10);
            i10++;
            C1446e c1446e2 = c1446e;
            if (!c1446e2.f6028a) {
                C1446e.b[] bVarArr = c1446e2.f6027Z;
                C1446e.b bVar = bVarArr[0];
                C1446e.b bVar2 = bVarArr[1];
                int i11 = c1446e2.f6072w;
                int i12 = c1446e2.f6074x;
                C1446e.b bVar3 = C1446e.b.WRAP_CONTENT;
                boolean z10 = bVar == bVar3 || (bVar == C1446e.b.MATCH_CONSTRAINT && i11 == 1);
                boolean z11 = bVar2 == bVar3 || (bVar2 == C1446e.b.MATCH_CONSTRAINT && i12 == 1);
                C3534g c3534g2 = c1446e2.f6036e.f15294e;
                boolean z12 = c3534g2.f15247j;
                C3534g c3534g3 = c1446e2.f6038f.f15294e;
                boolean z13 = c3534g3.f15247j;
                if (z12 && z13) {
                    C1446e.b bVar4 = C1446e.b.FIXED;
                    m18710l(c1446e2, bVar4, c3534g2.f15244g, bVar4, c3534g3.f15244g);
                    c1446e2.f6028a = true;
                } else if (z12 && z11) {
                    m18710l(c1446e2, C1446e.b.FIXED, c3534g2.f15244g, bVar3, c3534g3.f15244g);
                    if (bVar2 == C1446e.b.MATCH_CONSTRAINT) {
                        c1446e2.f6038f.f15294e.f15259m = c1446e2.m7870x();
                    } else {
                        c1446e2.f6038f.f15294e.mo18715d(c1446e2.m7870x());
                        c1446e2.f6028a = true;
                    }
                } else if (z13 && z10) {
                    m18710l(c1446e2, bVar3, c3534g2.f15244g, C1446e.b.FIXED, c3534g3.f15244g);
                    if (bVar == C1446e.b.MATCH_CONSTRAINT) {
                        c1446e2.f6036e.f15294e.f15259m = c1446e2.m7805W();
                    } else {
                        c1446e2.f6036e.f15294e.mo18715d(c1446e2.m7805W());
                        c1446e2.f6028a = true;
                    }
                }
                if (c1446e2.f6028a && (c3534g = c1446e2.f6038f.f15274l) != null) {
                    c3534g.mo18715d(c1446e2.m7851p());
                }
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public void m18712n(C3529b.b bVar) {
        this.f15235g = bVar;
    }
}
