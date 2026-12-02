package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0618i1 {

    /* JADX INFO: renamed from: a */
    public static final Class<?> f2586a = m2810B();

    /* JADX INFO: renamed from: b */
    public static final AbstractC0633n1<?, ?> f2587b = m2811C();

    /* JADX INFO: renamed from: c */
    public static final AbstractC0633n1<?, ?> f2588c = new C0639p1();

    /* JADX INFO: renamed from: A */
    public static <UT, UB> UB m2809A(Object obj, int i10, List<Integer> list, C0662z.c cVar, UB ub, AbstractC0633n1<UT, UB> abstractC0633n1) {
        if (cVar == null) {
            return ub;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (!cVar.m3484a(iIntValue)) {
                    ub = (UB) m2818J(obj, i10, iIntValue, ub, abstractC0633n1);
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
            if (cVar.m3484a(iIntValue2)) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                ub = (UB) m2818J(obj, i10, iIntValue2, ub, abstractC0633n1);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return ub;
    }

    /* JADX INFO: renamed from: B */
    public static Class<?> m2810B() {
        if (C0600c1.f2524d) {
            return null;
        }
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: C */
    public static AbstractC0633n1<?, ?> m2811C() {
        try {
            Class<?> clsM2812D = m2812D();
            if (clsM2812D == null) {
                return null;
            }
            return (AbstractC0633n1) clsM2812D.getConstructor(null).newInstance(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: D */
    public static Class<?> m2812D() {
        if (C0600c1.f2524d) {
            return null;
        }
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: E */
    public static <T, FT extends C0649t.b<FT>> void m2813E(AbstractC0637p<FT> abstractC0637p, T t8, T t10) {
        C0649t<T> c0649tMo3175c = abstractC0637p.mo3175c(t10);
        if (c0649tMo3175c.m3321n()) {
            return;
        }
        abstractC0637p.mo3176d(t8).m3326v(c0649tMo3175c);
    }

    /* JADX INFO: renamed from: F */
    public static <T> void m2814F(InterfaceC0629m0 interfaceC0629m0, T t8, T t10, long j10) {
        C0642q1.m3213O(t8, j10, interfaceC0629m0.mo3116a(C0642q1.m3241z(t8, j10), C0642q1.m3241z(t10, j10)));
    }

    /* JADX INFO: renamed from: G */
    public static <T, UT, UB> void m2815G(AbstractC0633n1<UT, UB> abstractC0633n1, T t8, T t10) {
        abstractC0633n1.mo3145p(t8, abstractC0633n1.mo3140k(abstractC0633n1.mo3136g(t8), abstractC0633n1.mo3136g(t10)));
    }

    /* JADX INFO: renamed from: H */
    public static void m2816H(Class<?> cls) {
        Class<?> cls2;
        if (!AbstractC0658x.class.isAssignableFrom(cls) && !C0600c1.f2524d && (cls2 = f2586a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    /* JADX INFO: renamed from: I */
    public static boolean m2817I(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: J */
    public static <UT, UB> UB m2818J(Object obj, int i10, int i11, UB ub, AbstractC0633n1<UT, UB> abstractC0633n1) {
        if (ub == null) {
            ub = abstractC0633n1.mo3135f(obj);
        }
        abstractC0633n1.mo3134e(ub, i10, i11);
        return ub;
    }

    /* JADX INFO: renamed from: K */
    public static AbstractC0633n1<?, ?> m2819K() {
        return f2587b;
    }

    /* JADX INFO: renamed from: L */
    public static AbstractC0633n1<?, ?> m2820L() {
        return f2588c;
    }

    /* JADX INFO: renamed from: M */
    public static void m2821M(int i10, List<Boolean> list, InterfaceC0651t1 interfaceC0651t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0651t1.mo3017A(i10, list, z10);
    }

    /* JADX INFO: renamed from: N */
    public static void m2822N(int i10, List<AbstractC0610g> list, InterfaceC0651t1 interfaceC0651t1) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0651t1.mo3025I(i10, list);
    }

    /* JADX INFO: renamed from: O */
    public static void m2823O(int i10, List<Double> list, InterfaceC0651t1 interfaceC0651t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0651t1.mo3023G(i10, list, z10);
    }

    /* JADX INFO: renamed from: P */
    public static void m2824P(int i10, List<Integer> list, InterfaceC0651t1 interfaceC0651t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0651t1.mo3068n(i10, list, z10);
    }

    /* JADX INFO: renamed from: Q */
    public static void m2825Q(int i10, List<Integer> list, InterfaceC0651t1 interfaceC0651t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0651t1.mo3060j(i10, list, z10);
    }

    /* JADX INFO: renamed from: R */
    public static void m2826R(int i10, List<Long> list, InterfaceC0651t1 interfaceC0651t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0651t1.mo3090y(i10, list, z10);
    }

    /* JADX INFO: renamed from: S */
    public static void m2827S(int i10, List<Float> list, InterfaceC0651t1 interfaceC0651t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0651t1.mo3042a(i10, list, z10);
    }

    /* JADX INFO: renamed from: T */
    public static void m2828T(int i10, List<?> list, InterfaceC0651t1 interfaceC0651t1, InterfaceC0612g1 interfaceC0612g1) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0651t1.mo3026J(i10, list, interfaceC0612g1);
    }

    /* JADX INFO: renamed from: U */
    public static void m2829U(int i10, List<Integer> list, InterfaceC0651t1 interfaceC0651t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0651t1.mo3054g(i10, list, z10);
    }

    /* JADX INFO: renamed from: V */
    public static void m2830V(int i10, List<Long> list, InterfaceC0651t1 interfaceC0651t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0651t1.mo3022F(i10, list, z10);
    }

    /* JADX INFO: renamed from: W */
    public static void m2831W(int i10, List<?> list, InterfaceC0651t1 interfaceC0651t1, InterfaceC0612g1 interfaceC0612g1) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0651t1.mo3031O(i10, list, interfaceC0612g1);
    }

    /* JADX INFO: renamed from: X */
    public static void m2832X(int i10, List<Integer> list, InterfaceC0651t1 interfaceC0651t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0651t1.mo3091z(i10, list, z10);
    }

    /* JADX INFO: renamed from: Y */
    public static void m2833Y(int i10, List<Long> list, InterfaceC0651t1 interfaceC0651t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0651t1.mo3074q(i10, list, z10);
    }

    /* JADX INFO: renamed from: Z */
    public static void m2834Z(int i10, List<Integer> list, InterfaceC0651t1 interfaceC0651t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0651t1.mo3020D(i10, list, z10);
    }

    /* JADX INFO: renamed from: a */
    public static int m2835a(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? AbstractC0619j.m2885U(i10) + AbstractC0619j.m2867C(size) : size * AbstractC0619j.m2893d(i10, true);
    }

    /* JADX INFO: renamed from: a0 */
    public static void m2836a0(int i10, List<Long> list, InterfaceC0651t1 interfaceC0651t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0651t1.mo3064l(i10, list, z10);
    }

    /* JADX INFO: renamed from: b */
    public static int m2837b(List<?> list) {
        return list.size();
    }

    /* JADX INFO: renamed from: b0 */
    public static void m2838b0(int i10, List<String> list, InterfaceC0651t1 interfaceC0651t1) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0651t1.mo3048d(i10, list);
    }

    /* JADX INFO: renamed from: c */
    public static int m2839c(int i10, List<AbstractC0610g> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM2885U = size * AbstractC0619j.m2885U(i10);
        for (int i11 = 0; i11 < list.size(); i11++) {
            iM2885U += AbstractC0619j.m2900h(list.get(i11));
        }
        return iM2885U;
    }

    /* JADX INFO: renamed from: c0 */
    public static void m2840c0(int i10, List<Integer> list, InterfaceC0651t1 interfaceC0651t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0651t1.mo3062k(i10, list, z10);
    }

    /* JADX INFO: renamed from: d */
    public static int m2841d(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM2843e = m2843e(list);
        return z10 ? AbstractC0619j.m2885U(i10) + AbstractC0619j.m2867C(iM2843e) : iM2843e + (size * AbstractC0619j.m2885U(i10));
    }

    /* JADX INFO: renamed from: d0 */
    public static void m2842d0(int i10, List<Long> list, InterfaceC0651t1 interfaceC0651t1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0651t1.mo3076r(i10, list, z10);
    }

    /* JADX INFO: renamed from: e */
    public static int m2843e(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C0660y)) {
            int iM2904l = 0;
            while (i10 < size) {
                iM2904l += AbstractC0619j.m2904l(list.get(i10).intValue());
                i10++;
            }
            return iM2904l;
        }
        C0660y c0660y = (C0660y) list;
        int iM2904l2 = 0;
        while (i10 < size) {
            iM2904l2 += AbstractC0619j.m2904l(c0660y.m3467h(i10));
            i10++;
        }
        return iM2904l2;
    }

    /* JADX INFO: renamed from: f */
    public static int m2844f(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? AbstractC0619j.m2885U(i10) + AbstractC0619j.m2867C(size * 4) : size * AbstractC0619j.m2905m(i10, 0);
    }

    /* JADX INFO: renamed from: g */
    public static int m2845g(List<?> list) {
        return list.size() * 4;
    }

    /* JADX INFO: renamed from: h */
    public static int m2846h(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? AbstractC0619j.m2885U(i10) + AbstractC0619j.m2867C(size * 8) : size * AbstractC0619j.m2907o(i10, 0L);
    }

    /* JADX INFO: renamed from: i */
    public static int m2847i(List<?> list) {
        return list.size() * 8;
    }

    /* JADX INFO: renamed from: j */
    public static int m2848j(int i10, List<InterfaceC0644r0> list, InterfaceC0612g1 interfaceC0612g1) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM2911s = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iM2911s += AbstractC0619j.m2911s(i10, list.get(i11), interfaceC0612g1);
        }
        return iM2911s;
    }

    /* JADX INFO: renamed from: k */
    public static int m2849k(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM2850l = m2850l(list);
        return z10 ? AbstractC0619j.m2885U(i10) + AbstractC0619j.m2867C(iM2850l) : iM2850l + (size * AbstractC0619j.m2885U(i10));
    }

    /* JADX INFO: renamed from: l */
    public static int m2850l(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C0660y)) {
            int iM2915w = 0;
            while (i10 < size) {
                iM2915w += AbstractC0619j.m2915w(list.get(i10).intValue());
                i10++;
            }
            return iM2915w;
        }
        C0660y c0660y = (C0660y) list;
        int iM2915w2 = 0;
        while (i10 < size) {
            iM2915w2 += AbstractC0619j.m2915w(c0660y.m3467h(i10));
            i10++;
        }
        return iM2915w2;
    }

    /* JADX INFO: renamed from: m */
    public static int m2851m(int i10, List<Long> list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        int iM2852n = m2852n(list);
        return z10 ? AbstractC0619j.m2885U(i10) + AbstractC0619j.m2867C(iM2852n) : iM2852n + (list.size() * AbstractC0619j.m2885U(i10));
    }

    /* JADX INFO: renamed from: n */
    public static int m2852n(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C0617i0)) {
            int iM2917y = 0;
            while (i10 < size) {
                iM2917y += AbstractC0619j.m2917y(list.get(i10).longValue());
                i10++;
            }
            return iM2917y;
        }
        C0617i0 c0617i0 = (C0617i0) list;
        int iM2917y2 = 0;
        while (i10 < size) {
            iM2917y2 += AbstractC0619j.m2917y(c0617i0.m2804h(i10));
            i10++;
        }
        return iM2917y2;
    }

    /* JADX INFO: renamed from: o */
    public static int m2853o(int i10, Object obj, InterfaceC0612g1 interfaceC0612g1) {
        return obj instanceof C0602d0 ? AbstractC0619j.m2865A(i10, (C0602d0) obj) : AbstractC0619j.m2870F(i10, (InterfaceC0644r0) obj, interfaceC0612g1);
    }

    /* JADX INFO: renamed from: p */
    public static int m2854p(int i10, List<?> list, InterfaceC0612g1 interfaceC0612g1) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM2885U = AbstractC0619j.m2885U(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            iM2885U += obj instanceof C0602d0 ? AbstractC0619j.m2866B((C0602d0) obj) : AbstractC0619j.m2872H((InterfaceC0644r0) obj, interfaceC0612g1);
        }
        return iM2885U;
    }

    /* JADX INFO: renamed from: q */
    public static int m2855q(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM2856r = m2856r(list);
        return z10 ? AbstractC0619j.m2885U(i10) + AbstractC0619j.m2867C(iM2856r) : iM2856r + (size * AbstractC0619j.m2885U(i10));
    }

    /* JADX INFO: renamed from: r */
    public static int m2856r(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C0660y)) {
            int iM2880P = 0;
            while (i10 < size) {
                iM2880P += AbstractC0619j.m2880P(list.get(i10).intValue());
                i10++;
            }
            return iM2880P;
        }
        C0660y c0660y = (C0660y) list;
        int iM2880P2 = 0;
        while (i10 < size) {
            iM2880P2 += AbstractC0619j.m2880P(c0660y.m3467h(i10));
            i10++;
        }
        return iM2880P2;
    }

    /* JADX INFO: renamed from: s */
    public static int m2857s(int i10, List<Long> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM2858t = m2858t(list);
        return z10 ? AbstractC0619j.m2885U(i10) + AbstractC0619j.m2867C(iM2858t) : iM2858t + (size * AbstractC0619j.m2885U(i10));
    }

    /* JADX INFO: renamed from: t */
    public static int m2858t(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C0617i0)) {
            int iM2882R = 0;
            while (i10 < size) {
                iM2882R += AbstractC0619j.m2882R(list.get(i10).longValue());
                i10++;
            }
            return iM2882R;
        }
        C0617i0 c0617i0 = (C0617i0) list;
        int iM2882R2 = 0;
        while (i10 < size) {
            iM2882R2 += AbstractC0619j.m2882R(c0617i0.m2804h(i10));
            i10++;
        }
        return iM2882R2;
    }

    /* JADX INFO: renamed from: u */
    public static int m2859u(int i10, List<?> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int iM2885U = AbstractC0619j.m2885U(i10) * size;
        if (!(list instanceof InterfaceC0605e0)) {
            while (i11 < size) {
                Object obj = list.get(i11);
                iM2885U += obj instanceof AbstractC0610g ? AbstractC0619j.m2900h((AbstractC0610g) obj) : AbstractC0619j.m2884T((String) obj);
                i11++;
            }
            return iM2885U;
        }
        InterfaceC0605e0 interfaceC0605e0 = (InterfaceC0605e0) list;
        while (i11 < size) {
            Object objM2624r = interfaceC0605e0.m2624r(i11);
            iM2885U += objM2624r instanceof AbstractC0610g ? AbstractC0619j.m2900h((AbstractC0610g) objM2624r) : AbstractC0619j.m2884T((String) objM2624r);
            i11++;
        }
        return iM2885U;
    }

    /* JADX INFO: renamed from: v */
    public static int m2860v(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM2861w = m2861w(list);
        return z10 ? AbstractC0619j.m2885U(i10) + AbstractC0619j.m2867C(iM2861w) : iM2861w + (size * AbstractC0619j.m2885U(i10));
    }

    /* JADX INFO: renamed from: w */
    public static int m2861w(List<Integer> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C0660y)) {
            int iM2887W = 0;
            while (i10 < size) {
                iM2887W += AbstractC0619j.m2887W(list.get(i10).intValue());
                i10++;
            }
            return iM2887W;
        }
        C0660y c0660y = (C0660y) list;
        int iM2887W2 = 0;
        while (i10 < size) {
            iM2887W2 += AbstractC0619j.m2887W(c0660y.m3467h(i10));
            i10++;
        }
        return iM2887W2;
    }

    /* JADX INFO: renamed from: x */
    public static int m2862x(int i10, List<Long> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM2863y = m2863y(list);
        return z10 ? AbstractC0619j.m2885U(i10) + AbstractC0619j.m2867C(iM2863y) : iM2863y + (size * AbstractC0619j.m2885U(i10));
    }

    /* JADX INFO: renamed from: y */
    public static int m2863y(List<Long> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C0617i0)) {
            int iM2889Y = 0;
            while (i10 < size) {
                iM2889Y += AbstractC0619j.m2889Y(list.get(i10).longValue());
                i10++;
            }
            return iM2889Y;
        }
        C0617i0 c0617i0 = (C0617i0) list;
        int iM2889Y2 = 0;
        while (i10 < size) {
            iM2889Y2 += AbstractC0619j.m2889Y(c0617i0.m2804h(i10));
            i10++;
        }
        return iM2889Y2;
    }

    /* JADX INFO: renamed from: z */
    public static <UT, UB> UB m2864z(Object obj, int i10, List<Integer> list, C0662z.b<?> bVar, UB ub, AbstractC0633n1<UT, UB> abstractC0633n1) {
        if (bVar == null) {
            return ub;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (bVar.m3483a(iIntValue) == null) {
                    ub = (UB) m2818J(obj, i10, iIntValue, ub, abstractC0633n1);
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
            if (bVar.m3483a(iIntValue2) != null) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                ub = (UB) m2818J(obj, i10, iIntValue2, ub, abstractC0633n1);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return ub;
    }
}
