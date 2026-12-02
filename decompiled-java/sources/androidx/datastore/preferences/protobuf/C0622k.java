package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0622k implements InterfaceC0651t1 {

    /* JADX INFO: renamed from: a */
    public final AbstractC0619j f2624a;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2625a;

        static {
            int[] iArr = new int[C0648s1.b.values().length];
            f2625a = iArr;
            try {
                iArr[C0648s1.b.f2696j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2625a[C0648s1.b.f2695i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2625a[C0648s1.b.f2693g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2625a[C0648s1.b.f2703q.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2625a[C0648s1.b.f2705s.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2625a[C0648s1.b.f2701o.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2625a[C0648s1.b.f2694h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f2625a[C0648s1.b.f2691e.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f2625a[C0648s1.b.f2704r.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f2625a[C0648s1.b.f2706t.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f2625a[C0648s1.b.f2692f.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f2625a[C0648s1.b.f2697k.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public C0622k(AbstractC0619j abstractC0619j) {
        AbstractC0619j abstractC0619j2 = (AbstractC0619j) C0662z.m3476b(abstractC0619j, "output");
        this.f2624a = abstractC0619j2;
        abstractC0619j2.f2591a = this;
    }

    /* JADX INFO: renamed from: P */
    public static C0622k m3016P(AbstractC0619j abstractC0619j) {
        C0622k c0622k = abstractC0619j.f2591a;
        return c0622k != null ? c0622k : new C0622k(abstractC0619j);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: A */
    public void mo3017A(int i10, List<Boolean> list, boolean z10) {
        if (list instanceof C0604e) {
            m3032Q(i10, (C0604e) list, z10);
        } else {
            m3033R(i10, list, z10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: B */
    public void mo3018B(int i10, float f10) {
        this.f2624a.m2965x0(i10, f10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    @Deprecated
    /* JADX INFO: renamed from: C */
    public void mo3019C(int i10) {
        this.f2624a.mo2940V0(i10, 4);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: D */
    public void mo3020D(int i10, List<Integer> list, boolean z10) {
        if (list instanceof C0660y) {
            m3075q0(i10, (C0660y) list, z10);
        } else {
            m3077r0(i10, list, z10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: E */
    public void mo3021E(int i10, int i11) {
        this.f2624a.m2959r0(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: F */
    public void mo3022F(int i10, List<Long> list, boolean z10) {
        if (list instanceof C0617i0) {
            m3061j0(i10, (C0617i0) list, z10);
        } else {
            m3063k0(i10, list, z10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: G */
    public void mo3023G(int i10, List<Double> list, boolean z10) {
        if (list instanceof C0625l) {
            m3039X(i10, (C0625l) list, z10);
        } else {
            m3040Y(i10, list, z10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: H */
    public void mo3024H(int i10, int i11) {
        this.f2624a.m2934P0(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: I */
    public void mo3025I(int i10, List<AbstractC0610g> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f2624a.mo2955n0(i10, list.get(i11));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: J */
    public void mo3026J(int i10, List<?> list, InterfaceC0612g1 interfaceC0612g1) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            mo3030N(i10, list.get(i11), interfaceC0612g1);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: K */
    public void mo3027K(int i10, AbstractC0610g abstractC0610g) {
        this.f2624a.mo2955n0(i10, abstractC0610g);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: L */
    public void mo3028L(int i10, Object obj, InterfaceC0612g1 interfaceC0612g1) {
        this.f2624a.mo2926H0(i10, (InterfaceC0644r0) obj, interfaceC0612g1);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: M */
    public <K, V> void mo3029M(int i10, C0623k0.a<K, V> aVar, Map<K, V> map) {
        if (this.f2624a.m2948d0()) {
            m3037V(i10, aVar, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f2624a.mo2940V0(i10, 2);
            this.f2624a.mo2942X0(C0623k0.m3092b(aVar, entry.getKey(), entry.getValue()));
            C0623k0.m3094e(this.f2624a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: N */
    public void mo3030N(int i10, Object obj, InterfaceC0612g1 interfaceC0612g1) {
        this.f2624a.m2919A0(i10, (InterfaceC0644r0) obj, interfaceC0612g1);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: O */
    public void mo3031O(int i10, List<?> list, InterfaceC0612g1 interfaceC0612g1) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            mo3028L(i10, list.get(i11), interfaceC0612g1);
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m3032Q(int i10, C0604e c0604e, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c0604e.size()) {
                this.f2624a.mo2951j0(i10, c0604e.m2622c(i11));
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2894e = 0;
        for (int i12 = 0; i12 < c0604e.size(); i12++) {
            iM2894e += AbstractC0619j.m2894e(c0604e.m2622c(i12));
        }
        this.f2624a.mo2942X0(iM2894e);
        while (i11 < c0604e.size()) {
            this.f2624a.m2952k0(c0604e.m2622c(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m3033R(int i10, List<Boolean> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f2624a.mo2951j0(i10, list.get(i11).booleanValue());
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2894e = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM2894e += AbstractC0619j.m2894e(list.get(i12).booleanValue());
        }
        this.f2624a.mo2942X0(iM2894e);
        while (i11 < list.size()) {
            this.f2624a.m2952k0(list.get(i11).booleanValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: S */
    public final <V> void m3034S(int i10, boolean z10, V v8, C0623k0.a<Boolean, V> aVar) {
        this.f2624a.mo2940V0(i10, 2);
        this.f2624a.mo2942X0(C0623k0.m3092b(aVar, Boolean.valueOf(z10), v8));
        C0623k0.m3094e(this.f2624a, aVar, Boolean.valueOf(z10), v8);
    }

    /* JADX INFO: renamed from: T */
    public final <V> void m3035T(int i10, C0623k0.a<Integer, V> aVar, Map<Integer, V> map) {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator<Integer> it = map.keySet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            iArr[i11] = it.next().intValue();
            i11++;
        }
        Arrays.sort(iArr);
        for (int i12 = 0; i12 < size; i12++) {
            int i13 = iArr[i12];
            V v8 = map.get(Integer.valueOf(i13));
            this.f2624a.mo2940V0(i10, 2);
            this.f2624a.mo2942X0(C0623k0.m3092b(aVar, Integer.valueOf(i13), v8));
            C0623k0.m3094e(this.f2624a, aVar, Integer.valueOf(i13), v8);
        }
    }

    /* JADX INFO: renamed from: U */
    public final <V> void m3036U(int i10, C0623k0.a<Long, V> aVar, Map<Long, V> map) {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator<Long> it = map.keySet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            jArr[i11] = it.next().longValue();
            i11++;
        }
        Arrays.sort(jArr);
        for (int i12 = 0; i12 < size; i12++) {
            long j10 = jArr[i12];
            V v8 = map.get(Long.valueOf(j10));
            this.f2624a.mo2940V0(i10, 2);
            this.f2624a.mo2942X0(C0623k0.m3092b(aVar, Long.valueOf(j10), v8));
            C0623k0.m3094e(this.f2624a, aVar, Long.valueOf(j10), v8);
        }
    }

    /* JADX INFO: renamed from: V */
    public final <K, V> void m3037V(int i10, C0623k0.a<K, V> aVar, Map<K, V> map) {
        switch (a.f2625a[aVar.f2629a.ordinal()]) {
            case 1:
                V v8 = map.get(Boolean.FALSE);
                if (v8 != null) {
                    m3034S(i10, false, v8, aVar);
                }
                V v10 = map.get(Boolean.TRUE);
                if (v10 != null) {
                    m3034S(i10, true, v10, aVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                m3035T(i10, aVar, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                m3036U(i10, aVar, map);
                return;
            case 12:
                m3038W(i10, aVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + aVar.f2629a);
        }
    }

    /* JADX INFO: renamed from: W */
    public final <V> void m3038W(int i10, C0623k0.a<String, V> aVar, Map<String, V> map) {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator<String> it = map.keySet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            strArr[i11] = it.next();
            i11++;
        }
        Arrays.sort(strArr);
        for (int i12 = 0; i12 < size; i12++) {
            String str = strArr[i12];
            V v8 = map.get(str);
            this.f2624a.mo2940V0(i10, 2);
            this.f2624a.mo2942X0(C0623k0.m3092b(aVar, str, v8));
            C0623k0.m3094e(this.f2624a, aVar, str, v8);
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m3039X(int i10, C0625l c0625l, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c0625l.size()) {
                this.f2624a.m2957p0(i10, c0625l.m3100c(i11));
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2902j = 0;
        for (int i12 = 0; i12 < c0625l.size(); i12++) {
            iM2902j += AbstractC0619j.m2902j(c0625l.m3100c(i12));
        }
        this.f2624a.mo2942X0(iM2902j);
        while (i11 < c0625l.size()) {
            this.f2624a.m2958q0(c0625l.m3100c(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m3040Y(int i10, List<Double> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f2624a.m2957p0(i10, list.get(i11).doubleValue());
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2902j = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM2902j += AbstractC0619j.m2902j(list.get(i12).doubleValue());
        }
        this.f2624a.mo2942X0(iM2902j);
        while (i11 < list.size()) {
            this.f2624a.m2958q0(list.get(i11).doubleValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m3041Z(int i10, C0660y c0660y, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c0660y.size()) {
                this.f2624a.m2959r0(i10, c0660y.m3467h(i11));
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2904l = 0;
        for (int i12 = 0; i12 < c0660y.size(); i12++) {
            iM2904l += AbstractC0619j.m2904l(c0660y.m3467h(i12));
        }
        this.f2624a.mo2942X0(iM2904l);
        while (i11 < c0660y.size()) {
            this.f2624a.m2960s0(c0660y.m3467h(i11));
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: a */
    public void mo3042a(int i10, List<Float> list, boolean z10) {
        if (list instanceof C0654v) {
            m3053f0(i10, (C0654v) list, z10);
        } else {
            m3055g0(i10, list, z10);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m3043a0(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f2624a.m2959r0(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2904l = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM2904l += AbstractC0619j.m2904l(list.get(i12).intValue());
        }
        this.f2624a.mo2942X0(iM2904l);
        while (i11 < list.size()) {
            this.f2624a.m2960s0(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: b */
    public final void mo3044b(int i10, Object obj) {
        if (obj instanceof AbstractC0610g) {
            this.f2624a.mo2929K0(i10, (AbstractC0610g) obj);
        } else {
            this.f2624a.mo2928J0(i10, (InterfaceC0644r0) obj);
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final void m3045b0(int i10, C0660y c0660y, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c0660y.size()) {
                this.f2624a.mo2961t0(i10, c0660y.m3467h(i11));
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2906n = 0;
        for (int i12 = 0; i12 < c0660y.size(); i12++) {
            iM2906n += AbstractC0619j.m2906n(c0660y.m3467h(i12));
        }
        this.f2624a.mo2942X0(iM2906n);
        while (i11 < c0660y.size()) {
            this.f2624a.mo2962u0(c0660y.m3467h(i11));
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: c */
    public void mo3046c(int i10, int i11) {
        this.f2624a.mo2961t0(i10, i11);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m3047c0(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f2624a.mo2961t0(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2906n = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM2906n += AbstractC0619j.m2906n(list.get(i12).intValue());
        }
        this.f2624a.mo2942X0(iM2906n);
        while (i11 < list.size()) {
            this.f2624a.mo2962u0(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: d */
    public void mo3048d(int i10, List<String> list) {
        int i11 = 0;
        if (!(list instanceof InterfaceC0605e0)) {
            while (i11 < list.size()) {
                this.f2624a.mo2938T0(i10, list.get(i11));
                i11++;
            }
        } else {
            InterfaceC0605e0 interfaceC0605e0 = (InterfaceC0605e0) list;
            while (i11 < list.size()) {
                m3065l0(i10, interfaceC0605e0.m2624r(i11));
                i11++;
            }
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final void m3049d0(int i10, C0617i0 c0617i0, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c0617i0.size()) {
                this.f2624a.mo2963v0(i10, c0617i0.m2804h(i11));
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2908p = 0;
        for (int i12 = 0; i12 < c0617i0.size(); i12++) {
            iM2908p += AbstractC0619j.m2908p(c0617i0.m2804h(i12));
        }
        this.f2624a.mo2942X0(iM2908p);
        while (i11 < c0617i0.size()) {
            this.f2624a.mo2964w0(c0617i0.m2804h(i11));
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: e */
    public void mo3050e(int i10, String str) {
        this.f2624a.mo2938T0(i10, str);
    }

    /* JADX INFO: renamed from: e0 */
    public final void m3051e0(int i10, List<Long> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f2624a.mo2963v0(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2908p = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM2908p += AbstractC0619j.m2908p(list.get(i12).longValue());
        }
        this.f2624a.mo2942X0(iM2908p);
        while (i11 < list.size()) {
            this.f2624a.mo2964w0(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: f */
    public void mo3052f(int i10, long j10) {
        this.f2624a.mo2943Y0(i10, j10);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m3053f0(int i10, C0654v c0654v, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c0654v.size()) {
                this.f2624a.m2965x0(i10, c0654v.m3403c(i11));
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2910r = 0;
        for (int i12 = 0; i12 < c0654v.size(); i12++) {
            iM2910r += AbstractC0619j.m2910r(c0654v.m3403c(i12));
        }
        this.f2624a.mo2942X0(iM2910r);
        while (i11 < c0654v.size()) {
            this.f2624a.m2966y0(c0654v.m3403c(i11));
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: g */
    public void mo3054g(int i10, List<Integer> list, boolean z10) {
        if (list instanceof C0660y) {
            m3057h0(i10, (C0660y) list, z10);
        } else {
            m3059i0(i10, list, z10);
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final void m3055g0(int i10, List<Float> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f2624a.m2965x0(i10, list.get(i11).floatValue());
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2910r = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM2910r += AbstractC0619j.m2910r(list.get(i12).floatValue());
        }
        this.f2624a.mo2942X0(iM2910r);
        while (i11 < list.size()) {
            this.f2624a.m2966y0(list.get(i11).floatValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: h */
    public void mo3056h(int i10, int i11) {
        this.f2624a.mo2922D0(i10, i11);
    }

    /* JADX INFO: renamed from: h0 */
    public final void m3057h0(int i10, C0660y c0660y, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c0660y.size()) {
                this.f2624a.mo2922D0(i10, c0660y.m3467h(i11));
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2915w = 0;
        for (int i12 = 0; i12 < c0660y.size(); i12++) {
            iM2915w += AbstractC0619j.m2915w(c0660y.m3467h(i12));
        }
        this.f2624a.mo2942X0(iM2915w);
        while (i11 < c0660y.size()) {
            this.f2624a.mo2923E0(c0660y.m3467h(i11));
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: i */
    public void mo3058i(int i10, long j10) {
        this.f2624a.m2932N0(i10, j10);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m3059i0(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f2624a.mo2922D0(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2915w = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM2915w += AbstractC0619j.m2915w(list.get(i12).intValue());
        }
        this.f2624a.mo2942X0(iM2915w);
        while (i11 < list.size()) {
            this.f2624a.mo2923E0(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: j */
    public void mo3060j(int i10, List<Integer> list, boolean z10) {
        if (list instanceof C0660y) {
            m3045b0(i10, (C0660y) list, z10);
        } else {
            m3047c0(i10, list, z10);
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final void m3061j0(int i10, C0617i0 c0617i0, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c0617i0.size()) {
                this.f2624a.m2924F0(i10, c0617i0.m2804h(i11));
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2917y = 0;
        for (int i12 = 0; i12 < c0617i0.size(); i12++) {
            iM2917y += AbstractC0619j.m2917y(c0617i0.m2804h(i12));
        }
        this.f2624a.mo2942X0(iM2917y);
        while (i11 < c0617i0.size()) {
            this.f2624a.m2925G0(c0617i0.m2804h(i11));
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: k */
    public void mo3062k(int i10, List<Integer> list, boolean z10) {
        if (list instanceof C0660y) {
            m3083u0(i10, (C0660y) list, z10);
        } else {
            m3085v0(i10, list, z10);
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final void m3063k0(int i10, List<Long> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f2624a.m2924F0(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2917y = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM2917y += AbstractC0619j.m2917y(list.get(i12).longValue());
        }
        this.f2624a.mo2942X0(iM2917y);
        while (i11 < list.size()) {
            this.f2624a.m2925G0(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: l */
    public void mo3064l(int i10, List<Long> list, boolean z10) {
        if (list instanceof C0617i0) {
            m3079s0(i10, (C0617i0) list, z10);
        } else {
            m3081t0(i10, list, z10);
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final void m3065l0(int i10, Object obj) {
        if (obj instanceof String) {
            this.f2624a.mo2938T0(i10, (String) obj);
        } else {
            this.f2624a.mo2955n0(i10, (AbstractC0610g) obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: m */
    public void mo3066m(int i10, long j10) {
        this.f2624a.m2936R0(i10, j10);
    }

    /* JADX INFO: renamed from: m0 */
    public final void m3067m0(int i10, C0660y c0660y, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c0660y.size()) {
                this.f2624a.m2930L0(i10, c0660y.m3467h(i11));
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2876L = 0;
        for (int i12 = 0; i12 < c0660y.size(); i12++) {
            iM2876L += AbstractC0619j.m2876L(c0660y.m3467h(i12));
        }
        this.f2624a.mo2942X0(iM2876L);
        while (i11 < c0660y.size()) {
            this.f2624a.m2931M0(c0660y.m3467h(i11));
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: n */
    public void mo3068n(int i10, List<Integer> list, boolean z10) {
        if (list instanceof C0660y) {
            m3041Z(i10, (C0660y) list, z10);
        } else {
            m3043a0(i10, list, z10);
        }
    }

    /* JADX INFO: renamed from: n0 */
    public final void m3069n0(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f2624a.m2930L0(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2876L = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM2876L += AbstractC0619j.m2876L(list.get(i12).intValue());
        }
        this.f2624a.mo2942X0(iM2876L);
        while (i11 < list.size()) {
            this.f2624a.m2931M0(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: o */
    public void mo3070o(int i10, int i11) {
        this.f2624a.mo2941W0(i10, i11);
    }

    /* JADX INFO: renamed from: o0 */
    public final void m3071o0(int i10, C0617i0 c0617i0, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c0617i0.size()) {
                this.f2624a.m2932N0(i10, c0617i0.m2804h(i11));
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2878N = 0;
        for (int i12 = 0; i12 < c0617i0.size(); i12++) {
            iM2878N += AbstractC0619j.m2878N(c0617i0.m2804h(i12));
        }
        this.f2624a.mo2942X0(iM2878N);
        while (i11 < c0617i0.size()) {
            this.f2624a.m2933O0(c0617i0.m2804h(i11));
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: p */
    public void mo3072p(int i10, double d10) {
        this.f2624a.m2957p0(i10, d10);
    }

    /* JADX INFO: renamed from: p0 */
    public final void m3073p0(int i10, List<Long> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f2624a.m2932N0(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2878N = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM2878N += AbstractC0619j.m2878N(list.get(i12).longValue());
        }
        this.f2624a.mo2942X0(iM2878N);
        while (i11 < list.size()) {
            this.f2624a.m2933O0(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: q */
    public void mo3074q(int i10, List<Long> list, boolean z10) {
        if (list instanceof C0617i0) {
            m3071o0(i10, (C0617i0) list, z10);
        } else {
            m3073p0(i10, list, z10);
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final void m3075q0(int i10, C0660y c0660y, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c0660y.size()) {
                this.f2624a.m2934P0(i10, c0660y.m3467h(i11));
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2880P = 0;
        for (int i12 = 0; i12 < c0660y.size(); i12++) {
            iM2880P += AbstractC0619j.m2880P(c0660y.m3467h(i12));
        }
        this.f2624a.mo2942X0(iM2880P);
        while (i11 < c0660y.size()) {
            this.f2624a.m2935Q0(c0660y.m3467h(i11));
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: r */
    public void mo3076r(int i10, List<Long> list, boolean z10) {
        if (list instanceof C0617i0) {
            m3087w0(i10, (C0617i0) list, z10);
        } else {
            m3089x0(i10, list, z10);
        }
    }

    /* JADX INFO: renamed from: r0 */
    public void m3077r0(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f2624a.m2934P0(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2880P = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM2880P += AbstractC0619j.m2880P(list.get(i12).intValue());
        }
        this.f2624a.mo2942X0(iM2880P);
        while (i11 < list.size()) {
            this.f2624a.m2935Q0(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: s */
    public void mo3078s(int i10, long j10) {
        this.f2624a.mo2963v0(i10, j10);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m3079s0(int i10, C0617i0 c0617i0, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c0617i0.size()) {
                this.f2624a.m2936R0(i10, c0617i0.m2804h(i11));
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2882R = 0;
        for (int i12 = 0; i12 < c0617i0.size(); i12++) {
            iM2882R += AbstractC0619j.m2882R(c0617i0.m2804h(i12));
        }
        this.f2624a.mo2942X0(iM2882R);
        while (i11 < c0617i0.size()) {
            this.f2624a.m2937S0(c0617i0.m2804h(i11));
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: t */
    public InterfaceC0651t1.a mo3080t() {
        return InterfaceC0651t1.a.ASCENDING;
    }

    /* JADX INFO: renamed from: t0 */
    public final void m3081t0(int i10, List<Long> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f2624a.m2936R0(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2882R = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM2882R += AbstractC0619j.m2882R(list.get(i12).longValue());
        }
        this.f2624a.mo2942X0(iM2882R);
        while (i11 < list.size()) {
            this.f2624a.m2937S0(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: u */
    public void mo3082u(int i10, long j10) {
        this.f2624a.m2924F0(i10, j10);
    }

    /* JADX INFO: renamed from: u0 */
    public final void m3083u0(int i10, C0660y c0660y, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c0660y.size()) {
                this.f2624a.mo2941W0(i10, c0660y.m3467h(i11));
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2887W = 0;
        for (int i12 = 0; i12 < c0660y.size(); i12++) {
            iM2887W += AbstractC0619j.m2887W(c0660y.m3467h(i12));
        }
        this.f2624a.mo2942X0(iM2887W);
        while (i11 < c0660y.size()) {
            this.f2624a.mo2942X0(c0660y.m3467h(i11));
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: v */
    public void mo3084v(int i10, boolean z10) {
        this.f2624a.mo2951j0(i10, z10);
    }

    /* JADX INFO: renamed from: v0 */
    public void m3085v0(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f2624a.mo2941W0(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2887W = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM2887W += AbstractC0619j.m2887W(list.get(i12).intValue());
        }
        this.f2624a.mo2942X0(iM2887W);
        while (i11 < list.size()) {
            this.f2624a.mo2942X0(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: w */
    public void mo3086w(int i10, int i11) {
        this.f2624a.m2930L0(i10, i11);
    }

    /* JADX INFO: renamed from: w0 */
    public final void m3087w0(int i10, C0617i0 c0617i0, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < c0617i0.size()) {
                this.f2624a.mo2943Y0(i10, c0617i0.m2804h(i11));
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2889Y = 0;
        for (int i12 = 0; i12 < c0617i0.size(); i12++) {
            iM2889Y += AbstractC0619j.m2889Y(c0617i0.m2804h(i12));
        }
        this.f2624a.mo2942X0(iM2889Y);
        while (i11 < c0617i0.size()) {
            this.f2624a.mo2944Z0(c0617i0.m2804h(i11));
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    @Deprecated
    /* JADX INFO: renamed from: x */
    public void mo3088x(int i10) {
        this.f2624a.mo2940V0(i10, 3);
    }

    /* JADX INFO: renamed from: x0 */
    public final void m3089x0(int i10, List<Long> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f2624a.mo2943Y0(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f2624a.mo2940V0(i10, 2);
        int iM2889Y = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM2889Y += AbstractC0619j.m2889Y(list.get(i12).longValue());
        }
        this.f2624a.mo2942X0(iM2889Y);
        while (i11 < list.size()) {
            this.f2624a.mo2944Z0(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: y */
    public void mo3090y(int i10, List<Long> list, boolean z10) {
        if (list instanceof C0617i0) {
            m3049d0(i10, (C0617i0) list, z10);
        } else {
            m3051e0(i10, list, z10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0651t1
    /* JADX INFO: renamed from: z */
    public void mo3091z(int i10, List<Integer> list, boolean z10) {
        if (list instanceof C0660y) {
            m3067m0(i10, (C0660y) list, z10);
        } else {
            m3069n0(i10, list, z10);
        }
    }
}
