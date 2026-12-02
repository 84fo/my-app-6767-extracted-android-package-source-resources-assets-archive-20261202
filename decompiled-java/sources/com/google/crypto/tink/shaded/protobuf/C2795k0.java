package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2795k0 implements InterfaceC2787h1 {

    /* JADX INFO: renamed from: b */
    public static final InterfaceC2816r0 f11003b = new a();

    /* JADX INFO: renamed from: a */
    public final InterfaceC2816r0 f11004a;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k0$a */
    public class a implements InterfaceC2816r0 {
        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2816r0
        /* JADX INFO: renamed from: a */
        public InterfaceC2813q0 mo14233a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2816r0
        /* JADX INFO: renamed from: b */
        public boolean mo14234b(Class<?> cls) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k0$b */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11005a;

        static {
            int[] iArr = new int[EnumC2769b1.values().length];
            f11005a = iArr;
            try {
                iArr[EnumC2769b1.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k0$c */
    public static class c implements InterfaceC2816r0 {

        /* JADX INFO: renamed from: a */
        public InterfaceC2816r0[] f11006a;

        public c(InterfaceC2816r0... interfaceC2816r0Arr) {
            this.f11006a = interfaceC2816r0Arr;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2816r0
        /* JADX INFO: renamed from: a */
        public InterfaceC2813q0 mo14233a(Class<?> cls) {
            for (InterfaceC2816r0 interfaceC2816r0 : this.f11006a) {
                if (interfaceC2816r0.mo14234b(cls)) {
                    return interfaceC2816r0.mo14233a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2816r0
        /* JADX INFO: renamed from: b */
        public boolean mo14234b(Class<?> cls) {
            for (InterfaceC2816r0 interfaceC2816r0 : this.f11006a) {
                if (interfaceC2816r0.mo14234b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public C2795k0() {
        this(m14229c());
    }

    /* JADX INFO: renamed from: b */
    public static boolean m14228b(InterfaceC2813q0 interfaceC2813q0) {
        return b.f11005a[interfaceC2813q0.mo13834c().ordinal()] != 1;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC2816r0 m14229c() {
        return new c(C2830x.m14662c(), m14230d());
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC2816r0 m14230d() {
        if (C2772c1.f10895d) {
            return f11003b;
        }
        try {
            return (InterfaceC2816r0) Class.forName("com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f11003b;
        }
    }

    /* JADX INFO: renamed from: e */
    public static <T> InterfaceC2784g1<T> m14231e(Class<T> cls, InterfaceC2813q0 interfaceC2813q0) {
        if (m14232f(cls)) {
            return C2827v0.m14582S(cls, interfaceC2813q0, C2835z0.m14729b(), C2789i0.m14005b(), C2790i1.m14018L(), m14228b(interfaceC2813q0) ? C2818s.m14531b() : null, C2810p0.m14395b());
        }
        InterfaceC2831x0 interfaceC2831x0M14728a = C2835z0.m14728a();
        AbstractC2812q<?> abstractC2812qM14530a = null;
        InterfaceC2783g0 interfaceC2783g0M14004a = C2789i0.m14004a();
        AbstractC2805n1<?, ?> abstractC2805n1M14017K = C2790i1.m14017K();
        if (m14228b(interfaceC2813q0)) {
            abstractC2812qM14530a = C2818s.m14530a();
        }
        return C2827v0.m14582S(cls, interfaceC2813q0, interfaceC2831x0M14728a, interfaceC2783g0M14004a, abstractC2805n1M14017K, abstractC2812qM14530a, C2810p0.m14394a());
    }

    /* JADX INFO: renamed from: f */
    public static boolean m14232f(Class<?> cls) {
        return C2772c1.f10895d || AbstractC2832y.class.isAssignableFrom(cls);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2787h1
    /* JADX INFO: renamed from: a */
    public <T> InterfaceC2784g1<T> mo13937a(Class<T> cls) {
        C2790i1.m14014H(cls);
        InterfaceC2813q0 interfaceC2813q0Mo14233a = this.f11004a.mo14233a(cls);
        if (interfaceC2813q0Mo14233a.mo13832a()) {
            return m14232f(cls) ? C2829w0.m14659m(C2790i1.m14018L(), C2818s.m14531b(), interfaceC2813q0Mo14233a.mo13833b()) : C2829w0.m14659m(C2790i1.m14017K(), C2818s.m14530a(), interfaceC2813q0Mo14233a.mo13833b());
        }
        return m14231e(cls, interfaceC2813q0Mo14233a);
    }

    public C2795k0(InterfaceC2816r0 interfaceC2816r0) {
        this.f11004a = (InterfaceC2816r0) C2765a0.m13737b(interfaceC2816r0, "messageInfoFactory");
    }
}
