package p297n0;

import java.util.concurrent.Executor;
import p002a1.C0054c;
import p144g0.C5507f1;
import p144g0.InterfaceC5535m1;
import p433s0.InterfaceC10861i;

/* JADX INFO: renamed from: n0.g2 */
/* JADX INFO: loaded from: classes.dex */
public final class C8478g2 implements InterfaceC8492i4<C5507f1>, InterfaceC8490i2, InterfaceC10861i {

    /* JADX INFO: renamed from: Q */
    public static final InterfaceC8516n1.a<Integer> f32393Q;

    /* JADX INFO: renamed from: R */
    public static final InterfaceC8516n1.a<Integer> f32394R;

    /* JADX INFO: renamed from: S */
    public static final InterfaceC8516n1.a<InterfaceC8501k1> f32395S;

    /* JADX INFO: renamed from: T */
    public static final InterfaceC8516n1.a<Integer> f32396T;

    /* JADX INFO: renamed from: U */
    public static final InterfaceC8516n1.a<Integer> f32397U;

    /* JADX INFO: renamed from: V */
    public static final InterfaceC8516n1.a<Integer> f32398V;

    /* JADX INFO: renamed from: W */
    public static final InterfaceC8516n1.a<InterfaceC5535m1> f32399W;

    /* JADX INFO: renamed from: X */
    public static final InterfaceC8516n1.a<Boolean> f32400X;

    /* JADX INFO: renamed from: Y */
    public static final InterfaceC8516n1.a<Integer> f32401Y;

    /* JADX INFO: renamed from: Z */
    public static final InterfaceC8516n1.a<Integer> f32402Z;

    /* JADX INFO: renamed from: a0 */
    public static final InterfaceC8516n1.a<C5507f1.j> f32403a0;

    /* JADX INFO: renamed from: b0 */
    public static final InterfaceC8516n1.a<C0054c> f32404b0;

    /* JADX INFO: renamed from: c0 */
    public static final InterfaceC8516n1.a<Boolean> f32405c0;

    /* JADX INFO: renamed from: P */
    public final C8455c3 f32406P;

    static {
        Class cls = Integer.TYPE;
        f32393Q = InterfaceC8516n1.a.m35005a("camerax.core.imageCapture.captureMode", cls);
        f32394R = InterfaceC8516n1.a.m35005a("camerax.core.imageCapture.flashMode", cls);
        f32395S = InterfaceC8516n1.a.m35005a("camerax.core.imageCapture.captureBundle", InterfaceC8501k1.class);
        f32396T = InterfaceC8516n1.a.m35005a("camerax.core.imageCapture.bufferFormat", Integer.class);
        f32397U = InterfaceC8516n1.a.m35005a("camerax.core.imageCapture.outputFormat", Integer.class);
        f32398V = InterfaceC8516n1.a.m35005a("camerax.core.imageCapture.maxCaptureStages", Integer.class);
        f32399W = InterfaceC8516n1.a.m35005a("camerax.core.imageCapture.imageReaderProxyProvider", InterfaceC5535m1.class);
        f32400X = InterfaceC8516n1.a.m35005a("camerax.core.imageCapture.useSoftwareJpegEncoder", Boolean.TYPE);
        f32401Y = InterfaceC8516n1.a.m35005a("camerax.core.imageCapture.flashType", cls);
        f32402Z = InterfaceC8516n1.a.m35005a("camerax.core.imageCapture.jpegCompressionQuality", cls);
        f32403a0 = InterfaceC8516n1.a.m35005a("camerax.core.imageCapture.screenFlash", C5507f1.j.class);
        f32404b0 = InterfaceC8516n1.a.m35005a("camerax.core.useCase.postviewResolutionSelector", C0054c.class);
        f32405c0 = InterfaceC8516n1.a.m35005a("camerax.core.useCase.isPostviewEnabled", Boolean.class);
    }

    public C8478g2(C8455c3 c8455c3) {
        this.f32406P = c8455c3;
    }

    /* JADX INFO: renamed from: h0 */
    public InterfaceC8501k1 m34837h0(InterfaceC8501k1 interfaceC8501k1) {
        return (InterfaceC8501k1) mo34744h(f32395S, interfaceC8501k1);
    }

    /* JADX INFO: renamed from: i0 */
    public int m34838i0() {
        return ((Integer) mo34741e(f32393Q)).intValue();
    }

    /* JADX INFO: renamed from: j0 */
    public int m34839j0(int i10) {
        return ((Integer) mo34744h(f32394R, Integer.valueOf(i10))).intValue();
    }

    /* JADX INFO: renamed from: k0 */
    public int m34840k0(int i10) {
        return ((Integer) mo34744h(f32401Y, Integer.valueOf(i10))).intValue();
    }

    /* JADX INFO: renamed from: l0 */
    public InterfaceC5535m1 m34841l0() {
        return (InterfaceC5535m1) mo34744h(f32399W, null);
    }

    /* JADX INFO: renamed from: m0 */
    public Executor m34842m0(Executor executor) {
        return (Executor) mo34744h(InterfaceC10861i.f40256L, executor);
    }

    @Override // p297n0.InterfaceC8508l3
    /* JADX INFO: renamed from: n */
    public InterfaceC8516n1 mo6143n() {
        return this.f32406P;
    }

    /* JADX INFO: renamed from: n0 */
    public int m34843n0() {
        return ((Integer) mo34741e(f32402Z)).intValue();
    }

    /* JADX INFO: renamed from: o0 */
    public C5507f1.j m34844o0() {
        return (C5507f1.j) mo34744h(f32403a0, null);
    }

    @Override // p297n0.InterfaceC8484h2
    /* JADX INFO: renamed from: p */
    public int mo25495p() {
        return ((Integer) mo34741e(InterfaceC8484h2.f32425j)).intValue();
    }

    /* JADX INFO: renamed from: p0 */
    public boolean m34845p0() {
        return mo34737a(f32393Q);
    }
}
