package p144g0;

import android.os.Handler;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
import p297n0.C8455c3;
import p297n0.C8485h3;
import p297n0.C8567x2;
import p297n0.InterfaceC8498j4;
import p297n0.InterfaceC8510m0;
import p297n0.InterfaceC8515n0;
import p297n0.InterfaceC8516n1;
import p297n0.InterfaceC8562w2;
import p433s0.InterfaceC10869q;

/* JADX INFO: renamed from: g0.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5510g0 implements InterfaceC10869q<C5506f0> {

    /* JADX INFO: renamed from: Q */
    public static final InterfaceC8516n1.a<InterfaceC8515n0.a> f21608Q = InterfaceC8516n1.a.m35005a("camerax.core.appConfig.cameraFactoryProvider", InterfaceC8515n0.a.class);

    /* JADX INFO: renamed from: R */
    public static final InterfaceC8516n1.a<InterfaceC8510m0.a> f21609R = InterfaceC8516n1.a.m35005a("camerax.core.appConfig.deviceSurfaceManagerProvider", InterfaceC8510m0.a.class);

    /* JADX INFO: renamed from: S */
    public static final InterfaceC8516n1.a<InterfaceC8498j4.c> f21610S = InterfaceC8516n1.a.m35005a("camerax.core.appConfig.useCaseConfigFactoryProvider", InterfaceC8498j4.c.class);

    /* JADX INFO: renamed from: T */
    public static final InterfaceC8516n1.a<Executor> f21611T = InterfaceC8516n1.a.m35005a("camerax.core.appConfig.cameraExecutor", Executor.class);

    /* JADX INFO: renamed from: U */
    public static final InterfaceC8516n1.a<Handler> f21612U = InterfaceC8516n1.a.m35005a("camerax.core.appConfig.schedulerHandler", Handler.class);

    /* JADX INFO: renamed from: V */
    public static final InterfaceC8516n1.a<Integer> f21613V;

    /* JADX INFO: renamed from: W */
    public static final InterfaceC8516n1.a<C5569v> f21614W;

    /* JADX INFO: renamed from: X */
    public static final InterfaceC8516n1.a<Long> f21615X;

    /* JADX INFO: renamed from: Y */
    public static final InterfaceC8516n1.a<InterfaceC5496c2> f21616Y;

    /* JADX INFO: renamed from: Z */
    public static final InterfaceC8516n1.a<C8485h3> f21617Z;

    /* JADX INFO: renamed from: a0 */
    public static final InterfaceC8516n1.a<Integer> f21618a0;

    /* JADX INFO: renamed from: b0 */
    public static final InterfaceC8516n1.a<Boolean> f21619b0;

    /* JADX INFO: renamed from: P */
    public final C8455c3 f21620P;

    /* JADX INFO: renamed from: g0.g0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C8567x2 f21621a;

        public a() {
            this(C8567x2.m35219k0());
        }

        /* JADX INFO: renamed from: a */
        public C5510g0 m25183a() {
            return new C5510g0(C8455c3.m34736j0(this.f21621a));
        }

        /* JADX INFO: renamed from: b */
        public InterfaceC8562w2 m25184b() {
            return this.f21621a;
        }

        /* JADX INFO: renamed from: c */
        public a m25185c(InterfaceC8515n0.a aVar) {
            m25184b().mo35187G(C5510g0.f21608Q, aVar);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m25186d(int i10) {
            m25184b().mo35187G(C5510g0.f21618a0, Integer.valueOf(i10));
            return this;
        }

        /* JADX INFO: renamed from: e */
        public a m25187e(InterfaceC8510m0.a aVar) {
            m25184b().mo35187G(C5510g0.f21609R, aVar);
            return this;
        }

        /* JADX INFO: renamed from: f */
        public a m25188f(boolean z10) {
            m25184b().mo35187G(C5510g0.f21619b0, Boolean.valueOf(z10));
            return this;
        }

        /* JADX INFO: renamed from: g */
        public a m25189g(Class<C5506f0> cls) {
            m25184b().mo35187G(InterfaceC10869q.f40280N, cls);
            if (m25184b().mo34744h(InterfaceC10869q.f40279M, null) == null) {
                m25190h(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        /* JADX INFO: renamed from: h */
        public a m25190h(String str) {
            m25184b().mo35187G(InterfaceC10869q.f40279M, str);
            return this;
        }

        /* JADX INFO: renamed from: i */
        public a m25191i(InterfaceC8498j4.c cVar) {
            m25184b().mo35187G(C5510g0.f21610S, cVar);
            return this;
        }

        public a(C8567x2 c8567x2) {
            this.f21621a = c8567x2;
            Class cls = (Class) c8567x2.mo34744h(InterfaceC10869q.f40280N, null);
            if (cls == null || cls.equals(C5506f0.class)) {
                m25189g(C5506f0.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    /* JADX INFO: renamed from: g0.g0$b */
    public interface b {
        C5510g0 getCameraXConfig();
    }

    static {
        Class cls = Integer.TYPE;
        f21613V = InterfaceC8516n1.a.m35005a("camerax.core.appConfig.minimumLoggingLevel", cls);
        f21614W = InterfaceC8516n1.a.m35005a("camerax.core.appConfig.availableCamerasLimiter", C5569v.class);
        f21615X = InterfaceC8516n1.a.m35005a("camerax.core.appConfig.cameraOpenRetryMaxTimeoutInMillisWhileResuming", Long.TYPE);
        f21616Y = InterfaceC8516n1.a.m35005a("camerax.core.appConfig.cameraProviderInitRetryPolicy", InterfaceC5496c2.class);
        f21617Z = InterfaceC8516n1.a.m35005a("camerax.core.appConfig.quirksSettings", C8485h3.class);
        f21618a0 = InterfaceC8516n1.a.m35005a("camerax.core.appConfig.configImplType", cls);
        f21619b0 = InterfaceC8516n1.a.m35005a("camerax.core.appConfig.repeatingStreamForced", Boolean.TYPE);
    }

    public C5510g0(C8455c3 c8455c3) {
        this.f21620P = c8455c3;
    }

    /* JADX INFO: renamed from: h0 */
    public C5569v m25172h0(C5569v c5569v) {
        return (C5569v) this.f21620P.mo34744h(f21614W, c5569v);
    }

    /* JADX INFO: renamed from: i0 */
    public Executor m25173i0(Executor executor) {
        return (Executor) this.f21620P.mo34744h(f21611T, executor);
    }

    /* JADX INFO: renamed from: j0 */
    public InterfaceC8515n0.a m25174j0(InterfaceC8515n0.a aVar) {
        return (InterfaceC8515n0.a) this.f21620P.mo34744h(f21608Q, aVar);
    }

    /* JADX INFO: renamed from: k0 */
    public long m25175k0() {
        return ((Long) this.f21620P.mo34744h(f21615X, -1L)).longValue();
    }

    /* JADX INFO: renamed from: l0 */
    public InterfaceC5496c2 m25176l0() {
        InterfaceC5496c2 interfaceC5496c2 = (InterfaceC5496c2) this.f21620P.mo34744h(f21616Y, InterfaceC5496c2.f21508b);
        Objects.requireNonNull(interfaceC5496c2);
        return interfaceC5496c2;
    }

    /* JADX INFO: renamed from: m0 */
    public int m25177m0() {
        return ((Integer) this.f21620P.mo34744h(f21618a0, -1)).intValue();
    }

    @Override // p297n0.InterfaceC8508l3
    /* JADX INFO: renamed from: n */
    public InterfaceC8516n1 mo6143n() {
        return this.f21620P;
    }

    /* JADX INFO: renamed from: n0 */
    public InterfaceC8510m0.a m25178n0(InterfaceC8510m0.a aVar) {
        return (InterfaceC8510m0.a) this.f21620P.mo34744h(f21609R, aVar);
    }

    /* JADX INFO: renamed from: o0 */
    public C8485h3 m25179o0() {
        return (C8485h3) this.f21620P.mo34744h(f21617Z, null);
    }

    /* JADX INFO: renamed from: p0 */
    public Handler m25180p0(Handler handler) {
        return (Handler) this.f21620P.mo34744h(f21612U, handler);
    }

    /* JADX INFO: renamed from: q0 */
    public InterfaceC8498j4.c m25181q0(InterfaceC8498j4.c cVar) {
        return (InterfaceC8498j4.c) this.f21620P.mo34744h(f21610S, cVar);
    }

    /* JADX INFO: renamed from: r0 */
    public boolean m25182r0() {
        return ((Boolean) this.f21620P.mo34744h(f21619b0, Boolean.TRUE)).booleanValue();
    }
}
