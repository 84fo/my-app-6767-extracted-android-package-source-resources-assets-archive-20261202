package p064d2;

import java.util.ArrayList;
import java.util.Iterator;
import p038c2.C1442a;
import p038c2.C1445d;
import p038c2.C1446e;
import p038c2.C1447f;
import p038c2.C1448g;
import p038c2.C1449h;
import p038c2.C1451j;

/* JADX INFO: renamed from: d2.i */
/* JADX INFO: loaded from: classes.dex */
public class C3536i {
    /* JADX INFO: renamed from: a */
    public static C3542o m18726a(C1446e c1446e, int i10, ArrayList<C3542o> arrayList, C3542o c3542o) {
        int iM7982t1;
        int i11 = i10 == 0 ? c1446e.f6009I0 : c1446e.f6011J0;
        if (i11 != -1 && (c3542o == null || i11 != c3542o.m18741c())) {
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                C3542o c3542o2 = arrayList.get(i12);
                if (c3542o2.m18741c() == i11) {
                    if (c3542o != null) {
                        c3542o.m18745g(i10, c3542o2);
                        arrayList.remove(c3542o);
                    }
                    c3542o = c3542o2;
                    break;
                }
            }
        } else if (i11 != -1) {
            return c3542o;
        }
        if (c3542o == null) {
            if ((c1446e instanceof C1451j) && (iM7982t1 = ((C1451j) c1446e).m7982t1(i10)) != -1) {
                for (int i13 = 0; i13 < arrayList.size(); i13++) {
                    C3542o c3542o3 = arrayList.get(i13);
                    if (c3542o3.m18741c() == iM7982t1) {
                        c3542o = c3542o3;
                        break;
                    }
                }
            }
            if (c3542o == null) {
                c3542o = new C3542o(i10);
            }
            arrayList.add(c3542o);
        }
        if (c3542o.m18739a(c1446e)) {
            if (c1446e instanceof C1449h) {
                C1449h c1449h = (C1449h) c1446e;
                c1449h.m7970s1().m7741c(c1449h.m7971t1() == 0 ? 1 : 0, arrayList, c3542o);
            }
            if (i10 == 0) {
                c1446e.f6009I0 = c3542o.m18741c();
                c1446e.f6016O.m7741c(i10, arrayList, c3542o);
                c1446e.f6018Q.m7741c(i10, arrayList, c3542o);
            } else {
                c1446e.f6011J0 = c3542o.m18741c();
                c1446e.f6017P.m7741c(i10, arrayList, c3542o);
                c1446e.f6020S.m7741c(i10, arrayList, c3542o);
                c1446e.f6019R.m7741c(i10, arrayList, c3542o);
            }
            c1446e.f6023V.m7741c(i10, arrayList, c3542o);
        }
        return c3542o;
    }

    /* JADX INFO: renamed from: b */
    public static C3542o m18727b(ArrayList<C3542o> arrayList, int i10) {
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            C3542o c3542o = arrayList.get(i11);
            if (i10 == c3542o.m18741c()) {
                return c3542o;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:165:0x0341  */
    /* JADX INFO: renamed from: c */
    public static boolean m18728c(C1447f c1447f, C3529b.b bVar) {
        C3542o c3542o;
        boolean z10;
        C3542o c3542o2;
        ArrayList<C1446e> arrayListM8007s1 = c1447f.m8007s1();
        int size = arrayListM8007s1.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            C1446e c1446e = arrayListM8007s1.get(i11);
            if (!m18729d(c1447f.m7761A(), c1447f.m7799T(), c1446e.m7761A(), c1446e.m7799T()) || (c1446e instanceof C1448g)) {
                return false;
            }
        }
        int i12 = 0;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        ArrayList arrayList4 = null;
        ArrayList arrayList5 = null;
        ArrayList arrayList6 = null;
        while (i12 < size) {
            C1446e c1446e2 = arrayListM8007s1.get(i12);
            if (!m18729d(c1447f.m7761A(), c1447f.m7799T(), c1446e2.m7761A(), c1446e2.m7799T())) {
                C1447f.m7877U1(i10, c1446e2, bVar, c1447f.f6115p1, C3529b.a.f15214k);
            }
            boolean z11 = c1446e2 instanceof C1449h;
            if (z11) {
                C1449h c1449h = (C1449h) c1446e2;
                if (c1449h.m7971t1() == 0) {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(c1449h);
                }
                if (c1449h.m7971t1() == 1) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(c1449h);
                }
            }
            if (c1446e2 instanceof C1451j) {
                if (c1446e2 instanceof C1442a) {
                    C1442a c1442a = (C1442a) c1446e2;
                    if (c1442a.m7732y1() == 0) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(c1442a);
                    }
                    if (c1442a.m7732y1() == 1) {
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(c1442a);
                    }
                } else {
                    C1451j c1451j = (C1451j) c1446e2;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(c1451j);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList4.add(c1451j);
                }
            }
            if (c1446e2.f6016O.f5977f == null && c1446e2.f6018Q.f5977f == null && !z11 && !(c1446e2 instanceof C1442a)) {
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                }
                arrayList5.add(c1446e2);
            }
            if (c1446e2.f6017P.f5977f == null && c1446e2.f6019R.f5977f == null && c1446e2.f6020S.f5977f == null && !z11 && !(c1446e2 instanceof C1442a)) {
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList();
                }
                arrayList6.add(c1446e2);
            }
            i12++;
            i10 = 0;
        }
        ArrayList<C3542o> arrayList7 = new ArrayList<>();
        if (arrayList != null) {
            int size2 = arrayList.size();
            int i13 = 0;
            while (i13 < size2) {
                Object obj = arrayList.get(i13);
                i13++;
                m18726a((C1449h) obj, 0, arrayList7, null);
            }
        }
        if (arrayList2 != null) {
            int size3 = arrayList2.size();
            int i14 = 0;
            while (i14 < size3) {
                Object obj2 = arrayList2.get(i14);
                i14++;
                C1451j c1451j2 = (C1451j) obj2;
                C3542o c3542oM18726a = m18726a(c1451j2, 0, arrayList7, null);
                c1451j2.m7981s1(arrayList7, 0, c3542oM18726a);
                c3542oM18726a.m18740b(arrayList7);
            }
        }
        C1445d c1445dMo7849o = c1447f.mo7849o(C1445d.a.LEFT);
        if (c1445dMo7849o.m7742d() != null) {
            Iterator<C1445d> it = c1445dMo7849o.m7742d().iterator();
            while (it.hasNext()) {
                m18726a(it.next().f5975d, 0, arrayList7, null);
            }
        }
        C1445d c1445dMo7849o2 = c1447f.mo7849o(C1445d.a.RIGHT);
        if (c1445dMo7849o2.m7742d() != null) {
            Iterator<C1445d> it2 = c1445dMo7849o2.m7742d().iterator();
            while (it2.hasNext()) {
                m18726a(it2.next().f5975d, 0, arrayList7, null);
            }
        }
        C1445d c1445dMo7849o3 = c1447f.mo7849o(C1445d.a.CENTER);
        if (c1445dMo7849o3.m7742d() != null) {
            Iterator<C1445d> it3 = c1445dMo7849o3.m7742d().iterator();
            while (it3.hasNext()) {
                m18726a(it3.next().f5975d, 0, arrayList7, null);
            }
        }
        if (arrayList5 != null) {
            int size4 = arrayList5.size();
            int i15 = 0;
            while (i15 < size4) {
                Object obj3 = arrayList5.get(i15);
                i15++;
                m18726a((C1446e) obj3, 0, arrayList7, null);
            }
        }
        if (arrayList3 != null) {
            int size5 = arrayList3.size();
            int i16 = 0;
            while (i16 < size5) {
                Object obj4 = arrayList3.get(i16);
                i16++;
                m18726a((C1449h) obj4, 1, arrayList7, null);
            }
        }
        if (arrayList4 != null) {
            int size6 = arrayList4.size();
            int i17 = 0;
            while (i17 < size6) {
                Object obj5 = arrayList4.get(i17);
                i17++;
                C1451j c1451j3 = (C1451j) obj5;
                C3542o c3542oM18726a2 = m18726a(c1451j3, 1, arrayList7, null);
                c1451j3.m7981s1(arrayList7, 1, c3542oM18726a2);
                c3542oM18726a2.m18740b(arrayList7);
            }
        }
        C1445d c1445dMo7849o4 = c1447f.mo7849o(C1445d.a.TOP);
        if (c1445dMo7849o4.m7742d() != null) {
            Iterator<C1445d> it4 = c1445dMo7849o4.m7742d().iterator();
            while (it4.hasNext()) {
                m18726a(it4.next().f5975d, 1, arrayList7, null);
            }
        }
        C1445d c1445dMo7849o5 = c1447f.mo7849o(C1445d.a.BASELINE);
        if (c1445dMo7849o5.m7742d() != null) {
            Iterator<C1445d> it5 = c1445dMo7849o5.m7742d().iterator();
            while (it5.hasNext()) {
                m18726a(it5.next().f5975d, 1, arrayList7, null);
            }
        }
        C1445d c1445dMo7849o6 = c1447f.mo7849o(C1445d.a.BOTTOM);
        if (c1445dMo7849o6.m7742d() != null) {
            Iterator<C1445d> it6 = c1445dMo7849o6.m7742d().iterator();
            while (it6.hasNext()) {
                m18726a(it6.next().f5975d, 1, arrayList7, null);
            }
        }
        C1445d c1445dMo7849o7 = c1447f.mo7849o(C1445d.a.CENTER);
        if (c1445dMo7849o7.m7742d() != null) {
            Iterator<C1445d> it7 = c1445dMo7849o7.m7742d().iterator();
            while (it7.hasNext()) {
                m18726a(it7.next().f5975d, 1, arrayList7, null);
            }
        }
        if (arrayList6 != null) {
            int size7 = arrayList6.size();
            int i18 = 0;
            while (i18 < size7) {
                Object obj6 = arrayList6.get(i18);
                i18++;
                m18726a((C1446e) obj6, 1, arrayList7, null);
            }
        }
        for (int i19 = 0; i19 < size; i19++) {
            C1446e c1446e3 = arrayListM8007s1.get(i19);
            if (c1446e3.m7861s0()) {
                C3542o c3542oM18727b = m18727b(arrayList7, c1446e3.f6009I0);
                C3542o c3542oM18727b2 = m18727b(arrayList7, c1446e3.f6011J0);
                if (c3542oM18727b != null && c3542oM18727b2 != null) {
                    c3542oM18727b.m18745g(0, c3542oM18727b2);
                    c3542oM18727b2.m18747i(2);
                    arrayList7.remove(c3542oM18727b);
                }
            }
        }
        if (arrayList7.size() <= 1) {
            return false;
        }
        if (c1447f.m7761A() == C1446e.b.WRAP_CONTENT) {
            int size8 = arrayList7.size();
            c3542o = null;
            int i20 = 0;
            int i21 = 0;
            while (i21 < size8) {
                C3542o c3542o3 = arrayList7.get(i21);
                i21++;
                C3542o c3542o4 = c3542o3;
                if (c3542o4.m18742d() != 1) {
                    c3542o4.m18746h(false);
                    int iM18744f = c3542o4.m18744f(c1447f.m7890M1(), 0);
                    if (iM18744f > i20) {
                        c3542o = c3542o4;
                        i20 = iM18744f;
                    }
                }
            }
            if (c3542o != null) {
                c1447f.m7794Q0(C1446e.b.FIXED);
                c1447f.m7843l1(i20);
                c3542o.m18746h(true);
            } else {
                c3542o = null;
            }
        } else {
            c3542o = null;
        }
        if (c1447f.m7799T() == C1446e.b.WRAP_CONTENT) {
            int size9 = arrayList7.size();
            c3542o2 = null;
            int i22 = 0;
            int i23 = 0;
            while (i22 < size9) {
                C3542o c3542o5 = arrayList7.get(i22);
                i22++;
                C3542o c3542o6 = c3542o5;
                if (c3542o6.m18742d() != 0) {
                    c3542o6.m18746h(false);
                    int iM18744f2 = c3542o6.m18744f(c1447f.m7890M1(), 1);
                    if (iM18744f2 > i23) {
                        c3542o2 = c3542o6;
                        i23 = iM18744f2;
                    }
                }
            }
            z10 = true;
            if (c3542o2 != null) {
                c1447f.m7831h1(C1446e.b.FIXED);
                c1447f.m7786M0(i23);
                c3542o2.m18746h(true);
            }
            if (c3542o == null || c3542o2 != null) {
                return z10;
            }
            return false;
        }
        z10 = true;
        c3542o2 = null;
        if (c3542o == null) {
        }
        return z10;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m18729d(C1446e.b bVar, C1446e.b bVar2, C1446e.b bVar3, C1446e.b bVar4) {
        C1446e.b bVar5;
        C1446e.b bVar6;
        C1446e.b bVar7 = C1446e.b.FIXED;
        return (bVar3 == bVar7 || bVar3 == (bVar6 = C1446e.b.WRAP_CONTENT) || (bVar3 == C1446e.b.MATCH_PARENT && bVar != bVar6)) || (bVar4 == bVar7 || bVar4 == (bVar5 = C1446e.b.WRAP_CONTENT) || (bVar4 == C1446e.b.MATCH_PARENT && bVar2 != bVar5));
    }
}
