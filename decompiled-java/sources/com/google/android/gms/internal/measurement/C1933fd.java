package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.fd */
/* JADX INFO: loaded from: classes.dex */
public final class C1933fd {

    /* JADX INFO: renamed from: a */
    public static final AbstractC2119pd f8449a;

    static {
        C1838ad c1838ad = C1838ad.f8266c;
        f8449a = new C2155rd();
    }

    /* JADX INFO: renamed from: A */
    public static int m10545A(List list) {
        return list.size() * 4;
    }

    /* JADX INFO: renamed from: B */
    public static int m10546B(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (AbstractC2134qa.m11098G(i10 << 3) + 4);
    }

    /* JADX INFO: renamed from: C */
    public static int m10547C(List list) {
        return list.size() * 8;
    }

    /* JADX INFO: renamed from: D */
    public static int m10548D(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (AbstractC2134qa.m11098G(i10 << 3) + 8);
    }

    /* JADX INFO: renamed from: E */
    public static int m10549E(int i10, Object obj, InterfaceC1895dd interfaceC1895dd) {
        int i11 = i10 << 3;
        if (!(obj instanceof C1856bc)) {
            return AbstractC2134qa.m11098G(i11) + AbstractC2134qa.m11102d((InterfaceC2172sc) obj, interfaceC1895dd);
        }
        int iM11098G = AbstractC2134qa.m11098G(i11);
        int iM10073b = ((C1856bc) obj).m10073b();
        return iM11098G + AbstractC2134qa.m11098G(iM10073b) + iM10073b;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC2119pd m10550a() {
        return f8449a;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m10551b(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static void m10552c(AbstractC2242wa abstractC2242wa, Object obj, Object obj2) {
        if (((AbstractC1969hb) obj2).zzb.f8263a.isEmpty()) {
            return;
        }
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public static void m10553d(AbstractC2119pd abstractC2119pd, Object obj, Object obj2) {
        AbstractC2025kb abstractC2025kb = (AbstractC2025kb) obj;
        C2137qd c2137qdM11109c = abstractC2025kb.zzc;
        C2137qd c2137qd = ((AbstractC2025kb) obj2).zzc;
        if (!C2137qd.m11107a().equals(c2137qd)) {
            if (C2137qd.m11107a().equals(c2137qdM11109c)) {
                c2137qdM11109c = C2137qd.m11109c(c2137qdM11109c, c2137qd);
            } else {
                c2137qdM11109c.m11118l(c2137qd);
            }
        }
        abstractC2025kb.zzc = c2137qdM11109c;
    }

    /* JADX INFO: renamed from: e */
    public static Object m10554e(Object obj, int i10, int i11, Object obj2, AbstractC2119pd abstractC2119pd) {
        if (obj2 == null) {
            obj2 = abstractC2119pd.mo11078a(obj);
        }
        ((C2137qd) obj2).m11117k(i10 << 3, Long.valueOf(i11));
        return obj2;
    }

    /* JADX INFO: renamed from: f */
    public static void m10555f(int i10, List list, InterfaceC1877ce interfaceC1877ce, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC1877ce.mo10131C(i10, list, z10);
    }

    /* JADX INFO: renamed from: g */
    public static void m10556g(int i10, List list, InterfaceC1877ce interfaceC1877ce, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC1877ce.mo10146f(i10, list, z10);
    }

    /* JADX INFO: renamed from: h */
    public static void m10557h(int i10, List list, InterfaceC1877ce interfaceC1877ce, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC1877ce.mo10164x(i10, list, z10);
    }

    /* JADX INFO: renamed from: i */
    public static void m10558i(int i10, List list, InterfaceC1877ce interfaceC1877ce, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC1877ce.mo10143c(i10, list, z10);
    }

    /* JADX INFO: renamed from: j */
    public static void m10559j(int i10, List list, InterfaceC1877ce interfaceC1877ce, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC1877ce.mo10157q(i10, list, z10);
    }

    /* JADX INFO: renamed from: k */
    public static void m10560k(int i10, List list, InterfaceC1877ce interfaceC1877ce, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC1877ce.mo10153m(i10, list, z10);
    }

    /* JADX INFO: renamed from: l */
    public static void m10561l(int i10, List list, InterfaceC1877ce interfaceC1877ce, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC1877ce.mo10166z(i10, list, z10);
    }

    /* JADX INFO: renamed from: m */
    public static void m10562m(int i10, List list, InterfaceC1877ce interfaceC1877ce, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC1877ce.mo10140L(i10, list, z10);
    }

    /* JADX INFO: renamed from: n */
    public static void m10563n(int i10, List list, InterfaceC1877ce interfaceC1877ce, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC1877ce.mo10130B(i10, list, z10);
    }

    /* JADX INFO: renamed from: o */
    public static void m10564o(int i10, List list, InterfaceC1877ce interfaceC1877ce, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC1877ce.mo10142b(i10, list, z10);
    }

    /* JADX INFO: renamed from: p */
    public static void m10565p(int i10, List list, InterfaceC1877ce interfaceC1877ce, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC1877ce.mo10137I(i10, list, z10);
    }

    /* JADX INFO: renamed from: q */
    public static void m10566q(int i10, List list, InterfaceC1877ce interfaceC1877ce, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC1877ce.mo10165y(i10, list, z10);
    }

    /* JADX INFO: renamed from: r */
    public static void m10567r(int i10, List list, InterfaceC1877ce interfaceC1877ce, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC1877ce.mo10147g(i10, list, z10);
    }

    /* JADX INFO: renamed from: s */
    public static void m10568s(int i10, List list, InterfaceC1877ce interfaceC1877ce, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC1877ce.mo10136H(i10, list, z10);
    }

    /* JADX INFO: renamed from: t */
    public static int m10569t(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1951gc)) {
            int iM11099a = 0;
            while (i10 < size) {
                iM11099a += AbstractC2134qa.m11099a(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iM11099a;
        }
        C1951gc c1951gc = (C1951gc) list;
        int iM11099a2 = 0;
        while (i10 < size) {
            iM11099a2 += AbstractC2134qa.m11099a(c1951gc.mo10629w0(i10));
            i10++;
        }
        return iM11099a2;
    }

    /* JADX INFO: renamed from: u */
    public static int m10570u(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1951gc)) {
            int iM11099a = 0;
            while (i10 < size) {
                iM11099a += AbstractC2134qa.m11099a(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iM11099a;
        }
        C1951gc c1951gc = (C1951gc) list;
        int iM11099a2 = 0;
        while (i10 < size) {
            iM11099a2 += AbstractC2134qa.m11099a(c1951gc.mo10629w0(i10));
            i10++;
        }
        return iM11099a2;
    }

    /* JADX INFO: renamed from: v */
    public static int m10571v(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1951gc)) {
            int iM11099a = 0;
            while (i10 < size) {
                long jLongValue = ((Long) list.get(i10)).longValue();
                iM11099a += AbstractC2134qa.m11099a((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i10++;
            }
            return iM11099a;
        }
        C1951gc c1951gc = (C1951gc) list;
        int iM11099a2 = 0;
        while (i10 < size) {
            long jMo10629w0 = c1951gc.mo10629w0(i10);
            iM11099a2 += AbstractC2134qa.m11099a((jMo10629w0 >> 63) ^ (jMo10629w0 + jMo10629w0));
            i10++;
        }
        return iM11099a2;
    }

    /* JADX INFO: renamed from: w */
    public static int m10572w(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2044lb)) {
            int iM11099a = 0;
            while (i10 < size) {
                iM11099a += AbstractC2134qa.m11099a(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iM11099a;
        }
        C2044lb c2044lb = (C2044lb) list;
        int iM11099a2 = 0;
        while (i10 < size) {
            iM11099a2 += AbstractC2134qa.m11099a(c2044lb.m10902c(i10));
            i10++;
        }
        return iM11099a2;
    }

    /* JADX INFO: renamed from: x */
    public static int m10573x(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2044lb)) {
            int iM11099a = 0;
            while (i10 < size) {
                iM11099a += AbstractC2134qa.m11099a(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iM11099a;
        }
        C2044lb c2044lb = (C2044lb) list;
        int iM11099a2 = 0;
        while (i10 < size) {
            iM11099a2 += AbstractC2134qa.m11099a(c2044lb.m10902c(i10));
            i10++;
        }
        return iM11099a2;
    }

    /* JADX INFO: renamed from: y */
    public static int m10574y(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2044lb)) {
            int iM11098G = 0;
            while (i10 < size) {
                iM11098G += AbstractC2134qa.m11098G(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iM11098G;
        }
        C2044lb c2044lb = (C2044lb) list;
        int iM11098G2 = 0;
        while (i10 < size) {
            iM11098G2 += AbstractC2134qa.m11098G(c2044lb.m10902c(i10));
            i10++;
        }
        return iM11098G2;
    }

    /* JADX INFO: renamed from: z */
    public static int m10575z(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2044lb)) {
            int iM11098G = 0;
            while (i10 < size) {
                int iIntValue = ((Integer) list.get(i10)).intValue();
                iM11098G += AbstractC2134qa.m11098G((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i10++;
            }
            return iM11098G;
        }
        C2044lb c2044lb = (C2044lb) list;
        int iM11098G2 = 0;
        while (i10 < size) {
            int iM10902c = c2044lb.m10902c(i10);
            iM11098G2 += AbstractC2134qa.m11098G((iM10902c >> 31) ^ (iM10902c + iM10902c));
            i10++;
        }
        return iM11098G2;
    }
}
