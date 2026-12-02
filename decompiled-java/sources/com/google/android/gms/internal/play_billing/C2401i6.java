package com.google.android.gms.internal.play_billing;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.i6 */
/* JADX INFO: loaded from: classes.dex */
public final class C2401i6 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC2522t6 f9218a;

    static {
        int i10 = C2354e3.f9126a;
        f9218a = new C2544v6();
    }

    /* JADX INFO: renamed from: A */
    public static void m11850A(int i10, List list, InterfaceC2402i7 interfaceC2402i7, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2402i7.mo11687t(i10, list, z10);
    }

    /* JADX INFO: renamed from: B */
    public static void m11851B(int i10, List list, InterfaceC2402i7 interfaceC2402i7, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2402i7.mo11680m(i10, list, z10);
    }

    /* JADX INFO: renamed from: C */
    public static void m11852C(int i10, List list, InterfaceC2402i7 interfaceC2402i7, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2402i7.mo11662G(i10, list, z10);
    }

    /* JADX INFO: renamed from: D */
    public static void m11853D(int i10, List list, InterfaceC2402i7 interfaceC2402i7, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2402i7.mo11670c(i10, list, z10);
    }

    /* JADX INFO: renamed from: E */
    public static void m11854E(int i10, List list, InterfaceC2402i7 interfaceC2402i7, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2402i7.mo11673f(i10, list, z10);
    }

    /* JADX INFO: renamed from: a */
    public static void m11855a(int i10, List list, InterfaceC2402i7 interfaceC2402i7, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2402i7.mo11674g(i10, list, z10);
    }

    /* JADX INFO: renamed from: b */
    public static void m11856b(int i10, List list, InterfaceC2402i7 interfaceC2402i7, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2402i7.mo11691x(i10, list, z10);
    }

    /* JADX INFO: renamed from: c */
    public static void m11857c(int i10, List list, InterfaceC2402i7 interfaceC2402i7, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2402i7.mo11669b(i10, list, z10);
    }

    /* JADX INFO: renamed from: d */
    public static void m11858d(int i10, List list, InterfaceC2402i7 interfaceC2402i7, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2402i7.mo11689v(i10, list, z10);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m11859e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    @Deprecated
    /* JADX INFO: renamed from: f */
    public static int m11860f(int i10, InterfaceC2565x5 interfaceC2565x5, InterfaceC2390h6 interfaceC2390h6) {
        int iM11552v = AbstractC2311a4.m11552v(i10 << 3);
        return iM11552v + iM11552v + ((AbstractC2332c3) interfaceC2565x5).mo11711c(interfaceC2390h6);
    }

    /* JADX INFO: renamed from: g */
    public static int m11861g(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2531u4)) {
            int iM11553w = 0;
            while (i10 < size) {
                iM11553w += AbstractC2311a4.m11553w(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iM11553w;
        }
        C2531u4 c2531u4 = (C2531u4) list;
        int iM11553w2 = 0;
        while (i10 < size) {
            iM11553w2 += AbstractC2311a4.m11553w(c2531u4.m12149c(i10));
            i10++;
        }
        return iM11553w2;
    }

    /* JADX INFO: renamed from: h */
    public static int m11862h(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (AbstractC2311a4.m11552v(i10 << 3) + 4);
    }

    /* JADX INFO: renamed from: i */
    public static int m11863i(List list) {
        return list.size() * 4;
    }

    /* JADX INFO: renamed from: j */
    public static int m11864j(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (AbstractC2311a4.m11552v(i10 << 3) + 8);
    }

    /* JADX INFO: renamed from: k */
    public static int m11865k(List list) {
        return list.size() * 8;
    }

    /* JADX INFO: renamed from: l */
    public static int m11866l(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2531u4)) {
            int iM11553w = 0;
            while (i10 < size) {
                iM11553w += AbstractC2311a4.m11553w(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iM11553w;
        }
        C2531u4 c2531u4 = (C2531u4) list;
        int iM11553w2 = 0;
        while (i10 < size) {
            iM11553w2 += AbstractC2311a4.m11553w(c2531u4.m12149c(i10));
            i10++;
        }
        return iM11553w2;
    }

    /* JADX INFO: renamed from: m */
    public static int m11867m(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2433l5)) {
            int iM11553w = 0;
            while (i10 < size) {
                iM11553w += AbstractC2311a4.m11553w(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iM11553w;
        }
        C2433l5 c2433l5 = (C2433l5) list;
        int iM11553w2 = 0;
        while (i10 < size) {
            iM11553w2 += AbstractC2311a4.m11553w(c2433l5.m11917c(i10));
            i10++;
        }
        return iM11553w2;
    }

    /* JADX INFO: renamed from: n */
    public static int m11868n(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2531u4)) {
            int iM11552v = 0;
            while (i10 < size) {
                int iIntValue = ((Integer) list.get(i10)).intValue();
                iM11552v += AbstractC2311a4.m11552v((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i10++;
            }
            return iM11552v;
        }
        C2531u4 c2531u4 = (C2531u4) list;
        int iM11552v2 = 0;
        while (i10 < size) {
            int iM12149c = c2531u4.m12149c(i10);
            iM11552v2 += AbstractC2311a4.m11552v((iM12149c >> 31) ^ (iM12149c + iM12149c));
            i10++;
        }
        return iM11552v2;
    }

    /* JADX INFO: renamed from: o */
    public static int m11869o(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2433l5)) {
            int iM11553w = 0;
            while (i10 < size) {
                long jLongValue = ((Long) list.get(i10)).longValue();
                iM11553w += AbstractC2311a4.m11553w((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i10++;
            }
            return iM11553w;
        }
        C2433l5 c2433l5 = (C2433l5) list;
        int iM11553w2 = 0;
        while (i10 < size) {
            long jM11917c = c2433l5.m11917c(i10);
            iM11553w2 += AbstractC2311a4.m11553w((jM11917c >> 63) ^ (jM11917c + jM11917c));
            i10++;
        }
        return iM11553w2;
    }

    /* JADX INFO: renamed from: p */
    public static int m11870p(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2531u4)) {
            int iM11552v = 0;
            while (i10 < size) {
                iM11552v += AbstractC2311a4.m11552v(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iM11552v;
        }
        C2531u4 c2531u4 = (C2531u4) list;
        int iM11552v2 = 0;
        while (i10 < size) {
            iM11552v2 += AbstractC2311a4.m11552v(c2531u4.m12149c(i10));
            i10++;
        }
        return iM11552v2;
    }

    /* JADX INFO: renamed from: q */
    public static int m11871q(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2433l5)) {
            int iM11553w = 0;
            while (i10 < size) {
                iM11553w += AbstractC2311a4.m11553w(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iM11553w;
        }
        C2433l5 c2433l5 = (C2433l5) list;
        int iM11553w2 = 0;
        while (i10 < size) {
            iM11553w2 += AbstractC2311a4.m11553w(c2433l5.m11917c(i10));
            i10++;
        }
        return iM11553w2;
    }

    /* JADX INFO: renamed from: r */
    public static AbstractC2522t6 m11872r() {
        return f9218a;
    }

    /* JADX INFO: renamed from: s */
    public static Object m11873s(Object obj, int i10, int i11, Object obj2, AbstractC2522t6 abstractC2522t6) {
        if (obj2 == null) {
            obj2 = abstractC2522t6.mo12139a(obj);
        }
        ((C2533u6) obj2).m12164j(i10 << 3, Long.valueOf(i11));
        return obj2;
    }

    /* JADX INFO: renamed from: t */
    public static void m11874t(AbstractC2377g4 abstractC2377g4, Object obj, Object obj2) {
        if (((AbstractC2487q4) obj2).zzb.f9233a.isEmpty()) {
            return;
        }
        throw null;
    }

    /* JADX INFO: renamed from: u */
    public static void m11875u(AbstractC2522t6 abstractC2522t6, Object obj, Object obj2) {
        AbstractC2520t4 abstractC2520t4 = (AbstractC2520t4) obj;
        C2533u6 c2533u6M12156e = abstractC2520t4.zzc;
        C2533u6 c2533u6 = ((AbstractC2520t4) obj2).zzc;
        if (!C2533u6.m12155c().equals(c2533u6)) {
            if (C2533u6.m12155c().equals(c2533u6M12156e)) {
                c2533u6M12156e = C2533u6.m12156e(c2533u6M12156e, c2533u6);
            } else {
                c2533u6M12156e.m12160d(c2533u6);
            }
        }
        abstractC2520t4.zzc = c2533u6M12156e;
    }

    /* JADX INFO: renamed from: v */
    public static void m11876v(int i10, List list, InterfaceC2402i7 interfaceC2402i7, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2402i7.mo11679l(i10, list, z10);
    }

    /* JADX INFO: renamed from: w */
    public static void m11877w(int i10, List list, InterfaceC2402i7 interfaceC2402i7, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2402i7.mo11665J(i10, list, z10);
    }

    /* JADX INFO: renamed from: x */
    public static void m11878x(int i10, List list, InterfaceC2402i7 interfaceC2402i7, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2402i7.mo11657B(i10, list, z10);
    }

    /* JADX INFO: renamed from: y */
    public static void m11879y(int i10, List list, InterfaceC2402i7 interfaceC2402i7, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2402i7.mo11656A(i10, list, z10);
    }

    /* JADX INFO: renamed from: z */
    public static void m11880z(int i10, List list, InterfaceC2402i7 interfaceC2402i7, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2402i7.mo11683p(i10, list, z10);
    }
}
