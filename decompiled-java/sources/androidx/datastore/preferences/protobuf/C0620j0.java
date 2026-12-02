package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0620j0 implements InterfaceC0615h1 {

    /* JADX INFO: renamed from: b */
    public static final InterfaceC0641q0 f2602b = new a();

    /* JADX INFO: renamed from: a */
    public final InterfaceC0641q0 f2603a;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j0$a */
    public class a implements InterfaceC0641q0 {
        @Override // androidx.datastore.preferences.protobuf.InterfaceC0641q0
        /* JADX INFO: renamed from: a */
        public InterfaceC0638p0 mo2987a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC0641q0
        /* JADX INFO: renamed from: b */
        public boolean mo2988b(Class<?> cls) {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j0$b */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2604a;

        static {
            int[] iArr = new int[EnumC0597b1.values().length];
            f2604a = iArr;
            try {
                iArr[EnumC0597b1.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j0$c */
    public static class c implements InterfaceC0641q0 {

        /* JADX INFO: renamed from: a */
        public InterfaceC0641q0[] f2605a;

        public c(InterfaceC0641q0... interfaceC0641q0Arr) {
            this.f2605a = interfaceC0641q0Arr;
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC0641q0
        /* JADX INFO: renamed from: a */
        public InterfaceC0638p0 mo2987a(Class<?> cls) {
            for (InterfaceC0641q0 interfaceC0641q0 : this.f2605a) {
                if (interfaceC0641q0.mo2988b(cls)) {
                    return interfaceC0641q0.mo2987a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC0641q0
        /* JADX INFO: renamed from: b */
        public boolean mo2988b(Class<?> cls) {
            for (InterfaceC0641q0 interfaceC0641q0 : this.f2605a) {
                if (interfaceC0641q0.mo2988b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public C0620j0() {
        this(m2983c());
    }

    /* JADX INFO: renamed from: b */
    public static boolean m2982b(InterfaceC0638p0 interfaceC0638p0) {
        return b.f2604a[interfaceC0638p0.mo2628c().ordinal()] != 1;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC0641q0 m2983c() {
        return new c(C0656w.m3409c(), m2984d());
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC0641q0 m2984d() {
        if (C0600c1.f2524d) {
            return f2602b;
        }
        try {
            return (InterfaceC0641q0) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f2602b;
        }
    }

    /* JADX INFO: renamed from: e */
    public static <T> InterfaceC0612g1<T> m2985e(Class<T> cls, InterfaceC0638p0 interfaceC0638p0) {
        if (m2986f(cls)) {
            return C0653u0.m3345O(cls, interfaceC0638p0, C0661y0.m3473b(), C0614h0.m2783b(), C0618i1.m2820L(), m2982b(interfaceC0638p0) ? C0643r.m3262b() : null, C0635o0.m3153b());
        }
        InterfaceC0657w0 interfaceC0657w0M3472a = C0661y0.m3472a();
        AbstractC0637p<?> abstractC0637pM3261a = null;
        InterfaceC0608f0 interfaceC0608f0M2782a = C0614h0.m2782a();
        AbstractC0633n1<?, ?> abstractC0633n1M2819K = C0618i1.m2819K();
        if (m2982b(interfaceC0638p0)) {
            abstractC0637pM3261a = C0643r.m3261a();
        }
        return C0653u0.m3345O(cls, interfaceC0638p0, interfaceC0657w0M3472a, interfaceC0608f0M2782a, abstractC0633n1M2819K, abstractC0637pM3261a, C0635o0.m3152a());
    }

    /* JADX INFO: renamed from: f */
    public static boolean m2986f(Class<?> cls) {
        return C0600c1.f2524d || AbstractC0658x.class.isAssignableFrom(cls);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0615h1
    /* JADX INFO: renamed from: a */
    public <T> InterfaceC0612g1<T> mo2785a(Class<T> cls) {
        C0618i1.m2816H(cls);
        InterfaceC0638p0 interfaceC0638p0Mo2987a = this.f2603a.mo2987a(cls);
        if (interfaceC0638p0Mo2987a.mo2626a()) {
            return m2986f(cls) ? C0655v0.m3406l(C0618i1.m2820L(), C0643r.m3262b(), interfaceC0638p0Mo2987a.mo2627b()) : C0655v0.m3406l(C0618i1.m2819K(), C0643r.m3261a(), interfaceC0638p0Mo2987a.mo2627b());
        }
        return m2985e(cls, interfaceC0638p0Mo2987a);
    }

    public C0620j0(InterfaceC0641q0 interfaceC0641q0) {
        this.f2603a = (InterfaceC0641q0) C0662z.m3476b(interfaceC0641q0, "messageInfoFactory");
    }
}
