package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2790i1 {

    /* JADX INFO: renamed from: a */
    public static final Class<?> f10962a = m14008B();

    /* JADX INFO: renamed from: b */
    public static final AbstractC2805n1<?, ?> f10963b = m14009C();

    /* JADX INFO: renamed from: c */
    public static final AbstractC2805n1<?, ?> f10964c = new C2811p1();

    /* JADX INFO: renamed from: A */
    public static <UT, UB> UB m14007A(Object obj, int i10, List<Integer> list, C2765a0.e eVar, UB ub, AbstractC2805n1<UT, UB> abstractC2805n1) {
        if (eVar == null) {
            return ub;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (!eVar.m13744a(iIntValue)) {
                    ub = (UB) m14016J(obj, i10, iIntValue, ub, abstractC2805n1);
                    it.remove();
                }
            }
            return ub;
        }
        int size = list.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Integer num = list.get(i12);
            int iIntValue2 = num.intValue();
            if (eVar.m13744a(iIntValue2)) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                ub = (UB) m14016J(obj, i10, iIntValue2, ub, abstractC2805n1);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return ub;
    }

    /* JADX INFO: renamed from: B */
    public static Class<?> m14008B() {
        if (C2772c1.f10895d) {
            return null;
        }
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: C */
    public static AbstractC2805n1<?, ?> m14009C() {
        try {
            Class<?> clsM14010D = m14010D();
            if (clsM14010D == null) {
                return null;
            }
            return (AbstractC2805n1) clsM14010D.getConstructor(null).newInstance(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: D */
    public static Class<?> m14010D() {
        if (C2772c1.f10895d) {
            return null;
        }
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: E */
    public static <T, FT extends C2824u.b<FT>> void m14011E(AbstractC2812q<FT> abstractC2812q, T t8, T t10) {
        C2824u<T> c2824uMo14415c = abstractC2812q.mo14415c(t10);
        if (c2824uMo14415c.m14556m()) {
            return;
        }
        abstractC2812q.mo14416d(t8).m14561u(c2824uMo14415c);
    }

    /* JADX INFO: renamed from: F */
    public static <T> void m14012F(InterfaceC2804n0 interfaceC2804n0, T t8, T t10, long j10) {
        C2814q1.m14440R(t8, j10, interfaceC2804n0.mo14341a(C2814q1.m14425C(t8, j10), C2814q1.m14425C(t10, j10)));
    }

    /* JADX INFO: renamed from: G */
    public static <T, UT, UB> void m14013G(AbstractC2805n1<UT, UB> abstractC2805n1, T t8, T t10) {
        abstractC2805n1.mo14364p(t8, abstractC2805n1.mo14359k(abstractC2805n1.mo14355g(t8), abstractC2805n1.mo14355g(t10)));
    }

    /* JADX INFO: renamed from: H */
    public static void m14014H(Class<?> cls) {
        Class<?> cls2;
        if (!AbstractC2832y.class.isAssignableFrom(cls) && !C2772c1.f10895d && (cls2 = f10962a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    /* JADX INFO: renamed from: I */
    public static boolean m14015I(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: J */
    public static <UT, UB> UB m14016J(Object obj, int i10, int i11, UB ub, AbstractC2805n1<UT, UB> abstractC2805n1) {
        if (ub == null) {
            ub = abstractC2805n1.mo14354f(obj);
        }
        abstractC2805n1.mo14353e(ub, i10, i11);
        return ub;
    }

    /* JADX INFO: renamed from: K */
    public static AbstractC2805n1<?, ?> m14017K() {
        return f10963b;
    }

    /* JADX INFO: renamed from: L */
    public static AbstractC2805n1<?, ?> m14018L() {
        return f10964c;
    }

    /* JADX INFO: renamed from: M */
    public static void m14019M(int i10, List<Boolean> list, InterfaceC2823t1 interfaceC2823t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2823t1.mo14238A(i10, list, z10);
    }

    /* JADX INFO: renamed from: N */
    public static void m14020N(int i10, List<AbstractC2785h> list, InterfaceC2823t1 interfaceC2823t1) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2823t1.mo14246I(i10, list);
    }

    /* JADX INFO: renamed from: O */
    public static void m14021O(int i10, List<Double> list, InterfaceC2823t1 interfaceC2823t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2823t1.mo14244G(i10, list, z10);
    }

    /* JADX INFO: renamed from: P */
    public static void m14022P(int i10, List<Integer> list, InterfaceC2823t1 interfaceC2823t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2823t1.mo14289n(i10, list, z10);
    }

    /* JADX INFO: renamed from: Q */
    public static void m14023Q(int i10, List<Integer> list, InterfaceC2823t1 interfaceC2823t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2823t1.mo14281j(i10, list, z10);
    }

    /* JADX INFO: renamed from: R */
    public static void m14024R(int i10, List<Long> list, InterfaceC2823t1 interfaceC2823t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2823t1.mo14307y(i10, list, z10);
    }

    /* JADX INFO: renamed from: S */
    public static void m14025S(int i10, List<Float> list, InterfaceC2823t1 interfaceC2823t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2823t1.mo14263a(i10, list, z10);
    }

    /* JADX INFO: renamed from: T */
    public static void m14026T(int i10, List<?> list, InterfaceC2823t1 interfaceC2823t1, InterfaceC2784g1 interfaceC2784g1) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2823t1.mo14252O(i10, list, interfaceC2784g1);
    }

    /* JADX INFO: renamed from: U */
    public static void m14027U(int i10, List<Integer> list, InterfaceC2823t1 interfaceC2823t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2823t1.mo14275g(i10, list, z10);
    }

    /* JADX INFO: renamed from: V */
    public static void m14028V(int i10, List<Long> list, InterfaceC2823t1 interfaceC2823t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2823t1.mo14243F(i10, list, z10);
    }

    /* JADX INFO: renamed from: W */
    public static void m14029W(int i10, List<?> list, InterfaceC2823t1 interfaceC2823t1, InterfaceC2784g1 interfaceC2784g1) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2823t1.mo14249L(i10, list, interfaceC2784g1);
    }

    /* JADX INFO: renamed from: X */
    public static void m14030X(int i10, List<Integer> list, InterfaceC2823t1 interfaceC2823t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2823t1.mo14308z(i10, list, z10);
    }

    /* JADX INFO: renamed from: Y */
    public static void m14031Y(int i10, List<Long> list, InterfaceC2823t1 interfaceC2823t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2823t1.mo14295q(i10, list, z10);
    }

    /* JADX INFO: renamed from: Z */
    public static void m14032Z(int i10, List<Integer> list, InterfaceC2823t1 interfaceC2823t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2823t1.mo14241D(i10, list, z10);
    }

    /* JADX INFO: renamed from: a */
    public static int m14033a(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? AbstractC2794k.m14132U(i10) + AbstractC2794k.m14114C(size) : size * AbstractC2794k.m14140d(i10, true);
    }

    /* JADX INFO: renamed from: a0 */
    public static void m14034a0(int i10, List<Long> list, InterfaceC2823t1 interfaceC2823t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2823t1.mo14285l(i10, list, z10);
    }

    /* JADX INFO: renamed from: b */
    public static int m14035b(List<?> list) {
        return list.size();
    }

    /* JADX INFO: renamed from: b0 */
    public static void m14036b0(int i10, List<String> list, InterfaceC2823t1 interfaceC2823t1) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2823t1.mo14269d(i10, list);
    }

    /* JADX INFO: renamed from: c */
    public static int m14037c(int i10, List<AbstractC2785h> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM14132U = size * AbstractC2794k.m14132U(i10);
        for (int i11 = 0; i11 < list.size(); i11++) {
            iM14132U += AbstractC2794k.m14147h(list.get(i11));
        }
        return iM14132U;
    }

    /* JADX INFO: renamed from: c0 */
    public static void m14038c0(int i10, List<Integer> list, InterfaceC2823t1 interfaceC2823t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2823t1.mo14283k(i10, list, z10);
    }

    /* JADX INFO: renamed from: d */
    public static int m14039d(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM14041e = m14041e(list);
        return z10 ? AbstractC2794k.m14132U(i10) + AbstractC2794k.m14114C(iM14041e) : iM14041e + (size * AbstractC2794k.m14132U(i10));
    }

    /* JADX INFO: renamed from: d0 */
    public static void m14040d0(int i10, List<Long> list, InterfaceC2823t1 interfaceC2823t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2823t1.mo14297r(i10, list, z10);
    }

    /* JADX INFO: renamed from: e */
    public static int m14041e(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2834z)) {
            int iM14151l = 0;
            while (i10 < size) {
                iM14151l += AbstractC2794k.m14151l(list.get(i10).intValue());
                i10++;
            }
            return iM14151l;
        }
        C2834z c2834z = (C2834z) list;
        int iM14151l2 = 0;
        while (i10 < size) {
            iM14151l2 += AbstractC2794k.m14151l(c2834z.m14723h(i10));
            i10++;
        }
        return iM14151l2;
    }

    /* JADX INFO: renamed from: f */
    public static int m14042f(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? AbstractC2794k.m14132U(i10) + AbstractC2794k.m14114C(size * 4) : size * AbstractC2794k.m14152m(i10, 0);
    }

    /* JADX INFO: renamed from: g */
    public static int m14043g(List<?> list) {
        return list.size() * 4;
    }

    /* JADX INFO: renamed from: h */
    public static int m14044h(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? AbstractC2794k.m14132U(i10) + AbstractC2794k.m14114C(size * 8) : size * AbstractC2794k.m14154o(i10, 0L);
    }

    /* JADX INFO: renamed from: i */
    public static int m14045i(List<?> list) {
        return list.size() * 8;
    }

    /* JADX INFO: renamed from: j */
    public static int m14046j(int i10, List<InterfaceC2819s0> list, InterfaceC2784g1 interfaceC2784g1) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM14158s = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iM14158s += AbstractC2794k.m14158s(i10, list.get(i11), interfaceC2784g1);
        }
        return iM14158s;
    }

    /* JADX INFO: renamed from: k */
    public static int m14047k(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM14048l = m14048l(list);
        return z10 ? AbstractC2794k.m14132U(i10) + AbstractC2794k.m14114C(iM14048l) : iM14048l + (size * AbstractC2794k.m14132U(i10));
    }

    /* JADX INFO: renamed from: l */
    public static int m14048l(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2834z)) {
            int iM14162w = 0;
            while (i10 < size) {
                iM14162w += AbstractC2794k.m14162w(list.get(i10).intValue());
                i10++;
            }
            return iM14162w;
        }
        C2834z c2834z = (C2834z) list;
        int iM14162w2 = 0;
        while (i10 < size) {
            iM14162w2 += AbstractC2794k.m14162w(c2834z.m14723h(i10));
            i10++;
        }
        return iM14162w2;
    }

    /* JADX INFO: renamed from: m */
    public static int m14049m(int i10, List<Long> list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        int iM14050n = m14050n(list);
        return z10 ? AbstractC2794k.m14132U(i10) + AbstractC2794k.m14114C(iM14050n) : iM14050n + (list.size() * AbstractC2794k.m14132U(i10));
    }

    /* JADX INFO: renamed from: n */
    public static int m14050n(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2792j0)) {
            int iM14164y = 0;
            while (i10 < size) {
                iM14164y += AbstractC2794k.m14164y(list.get(i10).longValue());
                i10++;
            }
            return iM14164y;
        }
        C2792j0 c2792j0 = (C2792j0) list;
        int iM14164y2 = 0;
        while (i10 < size) {
            iM14164y2 += AbstractC2794k.m14164y(c2792j0.m14080h(i10));
            i10++;
        }
        return iM14164y2;
    }

    /* JADX INFO: renamed from: o */
    public static int m14051o(int i10, Object obj, InterfaceC2784g1 interfaceC2784g1) {
        return obj instanceof C2777e0 ? AbstractC2794k.m14112A(i10, (C2777e0) obj) : AbstractC2794k.m14117F(i10, (InterfaceC2819s0) obj, interfaceC2784g1);
    }

    /* JADX INFO: renamed from: p */
    public static int m14052p(int i10, List<?> list, InterfaceC2784g1 interfaceC2784g1) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM14132U = AbstractC2794k.m14132U(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            iM14132U += obj instanceof C2777e0 ? AbstractC2794k.m14113B((C2777e0) obj) : AbstractC2794k.m14119H((InterfaceC2819s0) obj, interfaceC2784g1);
        }
        return iM14132U;
    }

    /* JADX INFO: renamed from: q */
    public static int m14053q(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM14054r = m14054r(list);
        return z10 ? AbstractC2794k.m14132U(i10) + AbstractC2794k.m14114C(iM14054r) : iM14054r + (size * AbstractC2794k.m14132U(i10));
    }

    /* JADX INFO: renamed from: r */
    public static int m14054r(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2834z)) {
            int iM14127P = 0;
            while (i10 < size) {
                iM14127P += AbstractC2794k.m14127P(list.get(i10).intValue());
                i10++;
            }
            return iM14127P;
        }
        C2834z c2834z = (C2834z) list;
        int iM14127P2 = 0;
        while (i10 < size) {
            iM14127P2 += AbstractC2794k.m14127P(c2834z.m14723h(i10));
            i10++;
        }
        return iM14127P2;
    }

    /* JADX INFO: renamed from: s */
    public static int m14055s(int i10, List<Long> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM14056t = m14056t(list);
        return z10 ? AbstractC2794k.m14132U(i10) + AbstractC2794k.m14114C(iM14056t) : iM14056t + (size * AbstractC2794k.m14132U(i10));
    }

    /* JADX INFO: renamed from: t */
    public static int m14056t(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2792j0)) {
            int iM14129R = 0;
            while (i10 < size) {
                iM14129R += AbstractC2794k.m14129R(list.get(i10).longValue());
                i10++;
            }
            return iM14129R;
        }
        C2792j0 c2792j0 = (C2792j0) list;
        int iM14129R2 = 0;
        while (i10 < size) {
            iM14129R2 += AbstractC2794k.m14129R(c2792j0.m14080h(i10));
            i10++;
        }
        return iM14129R2;
    }

    /* JADX INFO: renamed from: u */
    public static int m14057u(int i10, List<?> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int iM14132U = AbstractC2794k.m14132U(i10) * size;
        if (!(list instanceof InterfaceC2780f0)) {
            while (i11 < size) {
                Object obj = list.get(i11);
                iM14132U += obj instanceof AbstractC2785h ? AbstractC2794k.m14147h((AbstractC2785h) obj) : AbstractC2794k.m14131T((String) obj);
                i11++;
            }
            return iM14132U;
        }
        InterfaceC2780f0 interfaceC2780f0 = (InterfaceC2780f0) list;
        while (i11 < size) {
            Object objM13850r = interfaceC2780f0.m13850r(i11);
            iM14132U += objM13850r instanceof AbstractC2785h ? AbstractC2794k.m14147h((AbstractC2785h) objM13850r) : AbstractC2794k.m14131T((String) objM13850r);
            i11++;
        }
        return iM14132U;
    }

    /* JADX INFO: renamed from: v */
    public static int m14058v(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM14059w = m14059w(list);
        return z10 ? AbstractC2794k.m14132U(i10) + AbstractC2794k.m14114C(iM14059w) : iM14059w + (size * AbstractC2794k.m14132U(i10));
    }

    /* JADX INFO: renamed from: w */
    public static int m14059w(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2834z)) {
            int iM14134W = 0;
            while (i10 < size) {
                iM14134W += AbstractC2794k.m14134W(list.get(i10).intValue());
                i10++;
            }
            return iM14134W;
        }
        C2834z c2834z = (C2834z) list;
        int iM14134W2 = 0;
        while (i10 < size) {
            iM14134W2 += AbstractC2794k.m14134W(c2834z.m14723h(i10));
            i10++;
        }
        return iM14134W2;
    }

    /* JADX INFO: renamed from: x */
    public static int m14060x(int i10, List<Long> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM14061y = m14061y(list);
        return z10 ? AbstractC2794k.m14132U(i10) + AbstractC2794k.m14114C(iM14061y) : iM14061y + (size * AbstractC2794k.m14132U(i10));
    }

    /* JADX INFO: renamed from: y */
    public static int m14061y(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2792j0)) {
            int iM14136Y = 0;
            while (i10 < size) {
                iM14136Y += AbstractC2794k.m14136Y(list.get(i10).longValue());
                i10++;
            }
            return iM14136Y;
        }
        C2792j0 c2792j0 = (C2792j0) list;
        int iM14136Y2 = 0;
        while (i10 < size) {
            iM14136Y2 += AbstractC2794k.m14136Y(c2792j0.m14080h(i10));
            i10++;
        }
        return iM14136Y2;
    }

    /* JADX INFO: renamed from: z */
    public static <UT, UB> UB m14062z(Object obj, int i10, List<Integer> list, C2765a0.d<?> dVar, UB ub, AbstractC2805n1<UT, UB> abstractC2805n1) {
        if (dVar == null) {
            return ub;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (dVar.mo8399a(iIntValue) == null) {
                    ub = (UB) m14016J(obj, i10, iIntValue, ub, abstractC2805n1);
                    it.remove();
                }
            }
            return ub;
        }
        int size = list.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Integer num = list.get(i12);
            int iIntValue2 = num.intValue();
            if (dVar.mo8399a(iIntValue2) != null) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                ub = (UB) m14016J(obj, i10, iIntValue2, ub, abstractC2805n1);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return ub;
    }
}
