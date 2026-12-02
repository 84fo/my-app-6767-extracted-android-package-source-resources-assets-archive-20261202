package com.google.android.material.carousel;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p245kc.C7098a;
import p416rc.AbstractC10659f;
import p416rc.InterfaceC10655b;
import p435s2.C10875a;

/* JADX INFO: renamed from: com.google.android.material.carousel.c */
/* JADX INFO: loaded from: classes2.dex */
public class C2643c {

    /* JADX INFO: renamed from: a */
    public final C2642b f9970a;

    /* JADX INFO: renamed from: b */
    public final List<C2642b> f9971b;

    /* JADX INFO: renamed from: c */
    public final List<C2642b> f9972c;

    /* JADX INFO: renamed from: d */
    public final float[] f9973d;

    /* JADX INFO: renamed from: e */
    public final float[] f9974e;

    /* JADX INFO: renamed from: f */
    public final float f9975f;

    /* JADX INFO: renamed from: g */
    public final float f9976g;

    public C2643c(@NonNull C2642b c2642b, List<C2642b> list, List<C2642b> list2) {
        this.f9970a = c2642b;
        this.f9971b = Collections.unmodifiableList(list);
        this.f9972c = Collections.unmodifiableList(list2);
        float f10 = list.get(list.size() - 1).m12695c().f9962a - c2642b.m12695c().f9962a;
        this.f9975f = f10;
        float f11 = c2642b.m12702j().f9962a - list2.get(list2.size() - 1).m12702j().f9962a;
        this.f9976g = f11;
        this.f9973d = m12721m(f10, list, true);
        this.f9974e = m12721m(f11, list2, false);
    }

    /* JADX INFO: renamed from: b */
    public static int m12716b(C2642b c2642b, float f10) {
        for (int iM12701i = c2642b.m12701i(); iM12701i < c2642b.m12699g().size(); iM12701i++) {
            if (f10 == c2642b.m12699g().get(iM12701i).f9964c) {
                return iM12701i;
            }
        }
        return c2642b.m12699g().size() - 1;
    }

    /* JADX INFO: renamed from: c */
    public static int m12717c(C2642b c2642b) {
        for (int i10 = 0; i10 < c2642b.m12699g().size(); i10++) {
            if (!c2642b.m12699g().get(i10).f9966e) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public static int m12718d(C2642b c2642b, float f10) {
        for (int iM12694b = c2642b.m12694b() - 1; iM12694b >= 0; iM12694b--) {
            if (f10 == c2642b.m12699g().get(iM12694b).f9964c) {
                return iM12694b;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public static int m12719e(C2642b c2642b) {
        for (int size = c2642b.m12699g().size() - 1; size >= 0; size--) {
            if (!c2642b.m12699g().get(size).f9966e) {
                return size;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: f */
    public static C2643c m12720f(InterfaceC10655b interfaceC10655b, C2642b c2642b, float f10, float f11, float f12) {
        return new C2643c(c2642b, m12724p(interfaceC10655b, c2642b, f10, f11), m12722n(interfaceC10655b, c2642b, f10, f12));
    }

    /* JADX INFO: renamed from: m */
    public static float[] m12721m(float f10, List<C2642b> list, boolean z10) {
        int size = list.size();
        float[] fArr = new float[size];
        int i10 = 1;
        while (i10 < size) {
            int i11 = i10 - 1;
            C2642b c2642b = list.get(i11);
            C2642b c2642b2 = list.get(i10);
            fArr[i10] = i10 == size + (-1) ? 1.0f : fArr[i11] + ((z10 ? c2642b2.m12695c().f9962a - c2642b.m12695c().f9962a : c2642b.m12702j().f9962a - c2642b2.m12702j().f9962a) / f10);
            i10++;
        }
        return fArr;
    }

    /* JADX INFO: renamed from: n */
    public static List<C2642b> m12722n(InterfaceC10655b interfaceC10655b, C2642b c2642b, float f10, float f11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c2642b);
        int iM12719e = m12719e(c2642b);
        float fMo12652a = interfaceC10655b.mo12660f() ? interfaceC10655b.mo12652a() : interfaceC10655b.mo12654b();
        if (!m12726r(interfaceC10655b, c2642b) && iM12719e != -1) {
            int iM12701i = iM12719e - c2642b.m12701i();
            float f12 = c2642b.m12695c().f9963b - (c2642b.m12695c().f9965d / 2.0f);
            if (iM12701i <= 0 && c2642b.m12700h().f9967f > 0.0f) {
                arrayList.add(m12730v(c2642b, f12 - c2642b.m12700h().f9967f, fMo12652a));
                return arrayList;
            }
            int i10 = 0;
            float f13 = 0.0f;
            while (i10 < iM12701i) {
                C2642b c2642b2 = (C2642b) arrayList.get(arrayList.size() - 1);
                int i11 = iM12719e - i10;
                float f14 = f13 + c2642b.m12699g().get(i11).f9967f;
                int i12 = i11 + 1;
                C2642b c2642bM12728t = m12728t(c2642b2, iM12719e, i12 < c2642b.m12699g().size() ? m12718d(c2642b2, c2642b.m12699g().get(i12).f9964c) + 1 : 0, f12 - f14, c2642b.m12694b() + i10 + 1, c2642b.m12701i() + i10 + 1, fMo12652a);
                if (i10 == iM12701i - 1 && f11 > 0.0f) {
                    c2642bM12728t = m12729u(c2642bM12728t, f11, fMo12652a, false, f10);
                }
                arrayList.add(c2642bM12728t);
                i10++;
                f13 = f14;
            }
        } else if (f11 > 0.0f) {
            arrayList.add(m12729u(c2642b, f11, fMo12652a, false, f10));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: o */
    public static float[] m12723o(List<C2642b> list, float f10, float[] fArr) {
        int size = list.size();
        float f11 = fArr[0];
        int i10 = 1;
        while (i10 < size) {
            float f12 = fArr[i10];
            if (f10 <= f12) {
                return new float[]{C7098a.m29606b(0.0f, 1.0f, f11, f12, f10), i10 - 1, i10};
            }
            i10++;
            f11 = f12;
        }
        return new float[]{0.0f, 0.0f, 0.0f};
    }

    /* JADX INFO: renamed from: p */
    public static List<C2642b> m12724p(InterfaceC10655b interfaceC10655b, C2642b c2642b, float f10, float f11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c2642b);
        int iM12717c = m12717c(c2642b);
        float fMo12652a = interfaceC10655b.mo12660f() ? interfaceC10655b.mo12652a() : interfaceC10655b.mo12654b();
        if (!m12725q(c2642b) && iM12717c != -1) {
            int iM12694b = c2642b.m12694b() - iM12717c;
            float f12 = c2642b.m12695c().f9963b - (c2642b.m12695c().f9965d / 2.0f);
            if (iM12694b <= 0 && c2642b.m12693a().f9967f > 0.0f) {
                arrayList.add(m12730v(c2642b, f12 + c2642b.m12693a().f9967f, fMo12652a));
                return arrayList;
            }
            int i10 = 0;
            float f13 = 0.0f;
            while (i10 < iM12694b) {
                C2642b c2642b2 = (C2642b) arrayList.get(arrayList.size() - 1);
                int i11 = iM12717c + i10;
                int size = c2642b.m12699g().size() - 1;
                float f14 = f13 + c2642b.m12699g().get(i11).f9967f;
                int i12 = i11 - 1;
                if (i12 >= 0) {
                    size = m12716b(c2642b2, c2642b.m12699g().get(i12).f9964c) - 1;
                }
                C2642b c2642bM12728t = m12728t(c2642b2, iM12717c, size, f12 + f14, (c2642b.m12694b() - i10) - 1, (c2642b.m12701i() - i10) - 1, fMo12652a);
                if (i10 == iM12694b - 1 && f11 > 0.0f) {
                    c2642bM12728t = m12729u(c2642bM12728t, f11, fMo12652a, true, f10);
                }
                arrayList.add(c2642bM12728t);
                i10++;
                f13 = f14;
            }
        } else if (f11 > 0.0f) {
            arrayList.add(m12729u(c2642b, f11, fMo12652a, true, f10));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m12725q(C2642b c2642b) {
        return c2642b.m12693a().f9963b - (c2642b.m12693a().f9965d / 2.0f) >= 0.0f && c2642b.m12693a() == c2642b.m12696d();
    }

    /* JADX INFO: renamed from: r */
    public static boolean m12726r(InterfaceC10655b interfaceC10655b, C2642b c2642b) {
        int iMo12654b = interfaceC10655b.mo12654b();
        if (interfaceC10655b.mo12660f()) {
            iMo12654b = interfaceC10655b.mo12652a();
        }
        return c2642b.m12700h().f9963b + (c2642b.m12700h().f9965d / 2.0f) <= ((float) iMo12654b) && c2642b.m12700h() == c2642b.m12703k();
    }

    /* JADX INFO: renamed from: s */
    public static C2642b m12727s(List<C2642b> list, float f10, float[] fArr) {
        float[] fArrM12723o = m12723o(list, f10, fArr);
        return C2642b.m12691m(list.get((int) fArrM12723o[1]), list.get((int) fArrM12723o[2]), fArrM12723o[0]);
    }

    /* JADX INFO: renamed from: t */
    public static C2642b m12728t(C2642b c2642b, int i10, int i11, float f10, int i12, int i13, float f11) {
        ArrayList arrayList = new ArrayList(c2642b.m12699g());
        arrayList.add(i11, (C2642b.c) arrayList.remove(i10));
        C2642b.b bVar = new C2642b.b(c2642b.m12698f(), f11);
        int i14 = 0;
        while (i14 < arrayList.size()) {
            C2642b.c cVar = (C2642b.c) arrayList.get(i14);
            float f12 = cVar.f9965d;
            bVar.m12710e(f10 + (f12 / 2.0f), cVar.f9964c, f12, i14 >= i12 && i14 <= i13, cVar.f9966e, cVar.f9967f);
            f10 += cVar.f9965d;
            i14++;
        }
        return bVar.m12714i();
    }

    /* JADX INFO: renamed from: u */
    public static C2642b m12729u(C2642b c2642b, float f10, float f11, boolean z10, float f12) {
        ArrayList arrayList = new ArrayList(c2642b.m12699g());
        C2642b.b bVar = new C2642b.b(c2642b.m12698f(), f11);
        float fM12704l = f10 / c2642b.m12704l();
        float f13 = z10 ? f10 : 0.0f;
        int i10 = 0;
        while (i10 < arrayList.size()) {
            C2642b.c cVar = (C2642b.c) arrayList.get(i10);
            if (cVar.f9966e) {
                bVar.m12710e(cVar.f9963b, cVar.f9964c, cVar.f9965d, false, true, cVar.f9967f);
            } else {
                boolean z11 = i10 >= c2642b.m12694b() && i10 <= c2642b.m12701i();
                float f14 = cVar.f9965d - fM12704l;
                float fM42054b = AbstractC10659f.m42054b(f14, c2642b.m12698f(), f12);
                float f15 = (f14 / 2.0f) + f13;
                float f16 = f15 - cVar.f9963b;
                bVar.m12711f(f15, fM42054b, f14, z11, false, cVar.f9967f, z10 ? f16 : 0.0f, z10 ? 0.0f : f16);
                f13 += f14;
            }
            i10++;
        }
        return bVar.m12714i();
    }

    /* JADX INFO: renamed from: v */
    public static C2642b m12730v(C2642b c2642b, float f10, float f11) {
        return m12728t(c2642b, 0, 0, f10, c2642b.m12694b(), c2642b.m12701i(), f11);
    }

    /* JADX INFO: renamed from: a */
    public final C2642b m12731a(List<C2642b> list, float f10, float[] fArr) {
        float[] fArrM12723o = m12723o(list, f10, fArr);
        return fArrM12723o[0] >= 0.5f ? list.get((int) fArrM12723o[2]) : list.get((int) fArrM12723o[1]);
    }

    /* JADX INFO: renamed from: g */
    public C2642b m12732g() {
        return this.f9970a;
    }

    /* JADX INFO: renamed from: h */
    public C2642b m12733h() {
        List<C2642b> list = this.f9972c;
        return list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: i */
    public Map<Integer, C2642b> m12734i(int i10, int i11, int i12, boolean z10) {
        float fM12698f = this.f9970a.m12698f();
        HashMap map = new HashMap();
        int i13 = 0;
        int i14 = 0;
        while (true) {
            if (i13 >= i10) {
                break;
            }
            int i15 = z10 ? (i10 - i13) - 1 : i13;
            if (i15 * fM12698f * (z10 ? -1 : 1) > i12 - this.f9976g || i13 >= i10 - this.f9972c.size()) {
                Integer numValueOf = Integer.valueOf(i15);
                List<C2642b> list = this.f9972c;
                map.put(numValueOf, list.get(C10875a.m42897c(i14, 0, list.size() - 1)));
                i14++;
            }
            i13++;
        }
        int i16 = 0;
        for (int i17 = i10 - 1; i17 >= 0; i17--) {
            int i18 = z10 ? (i10 - i17) - 1 : i17;
            if (i18 * fM12698f * (z10 ? -1 : 1) < i11 + this.f9975f || i17 < this.f9971b.size()) {
                Integer numValueOf2 = Integer.valueOf(i18);
                List<C2642b> list2 = this.f9971b;
                map.put(numValueOf2, list2.get(C10875a.m42897c(i16, 0, list2.size() - 1)));
                i16++;
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: j */
    public C2642b m12735j(float f10, float f11, float f12) {
        return m12736k(f10, f11, f12, false);
    }

    /* JADX INFO: renamed from: k */
    public C2642b m12736k(float f10, float f11, float f12, boolean z10) {
        float fM29606b;
        List<C2642b> list;
        float[] fArr;
        float f13 = this.f9975f + f11;
        float f14 = f12 - this.f9976g;
        float f15 = m12737l().m12693a().f9968g;
        float f16 = m12733h().m12700h().f9969h;
        if (this.f9975f == f15) {
            f13 += f15;
        }
        if (this.f9976g == f16) {
            f14 -= f16;
        }
        if (f10 < f13) {
            fM29606b = C7098a.m29606b(1.0f, 0.0f, f11, f13, f10);
            list = this.f9971b;
            fArr = this.f9973d;
        } else {
            if (f10 <= f14) {
                return this.f9970a;
            }
            fM29606b = C7098a.m29606b(0.0f, 1.0f, f14, f12, f10);
            list = this.f9972c;
            fArr = this.f9974e;
        }
        return z10 ? m12731a(list, fM29606b, fArr) : m12727s(list, fM29606b, fArr);
    }

    /* JADX INFO: renamed from: l */
    public C2642b m12737l() {
        List<C2642b> list = this.f9971b;
        return list.get(list.size() - 1);
    }
}
