package p079dl;

/* JADX INFO: renamed from: dl.k */
/* JADX INFO: loaded from: classes2.dex */
public class C3874k {

    /* JADX INFO: renamed from: a */
    public static final Object f16280a = new Object();

    /* JADX INFO: renamed from: b */
    public static InterfaceC3864a f16281b;

    /* JADX INFO: renamed from: a */
    public static InterfaceC3864a m19816a() {
        synchronized (f16280a) {
            try {
                InterfaceC3864a interfaceC3864a = f16281b;
                if (interfaceC3864a != null) {
                    return interfaceC3864a;
                }
                C3865b c3865b = new C3865b();
                f16281b = c3865b;
                return c3865b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m19817b(InterfaceC3864a interfaceC3864a) {
        synchronized (f16280a) {
            f16281b = interfaceC3864a;
        }
    }
}
