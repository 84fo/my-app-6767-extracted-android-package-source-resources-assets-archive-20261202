package p297n0;

import p144g0.C5566u0;
import p144g0.InterfaceC5535m1;
import p433s0.InterfaceC10870r;

/* JADX INFO: renamed from: n0.f2 */
/* JADX INFO: loaded from: classes.dex */
public final class C8472f2 implements InterfaceC8492i4<C5566u0>, InterfaceC8490i2, InterfaceC10870r {

    /* JADX INFO: renamed from: Q */
    public static final InterfaceC8516n1.a<Integer> f32375Q = InterfaceC8516n1.a.m35005a("camerax.core.imageAnalysis.backpressureStrategy", C5566u0.b.class);

    /* JADX INFO: renamed from: R */
    public static final InterfaceC8516n1.a<Integer> f32376R = InterfaceC8516n1.a.m35005a("camerax.core.imageAnalysis.imageQueueDepth", Integer.TYPE);

    /* JADX INFO: renamed from: S */
    public static final InterfaceC8516n1.a<InterfaceC5535m1> f32377S = InterfaceC8516n1.a.m35005a("camerax.core.imageAnalysis.imageReaderProxyProvider", InterfaceC5535m1.class);

    /* JADX INFO: renamed from: T */
    public static final InterfaceC8516n1.a<Integer> f32378T = InterfaceC8516n1.a.m35005a("camerax.core.imageAnalysis.outputImageFormat", C5566u0.e.class);

    /* JADX INFO: renamed from: U */
    public static final InterfaceC8516n1.a<Boolean> f32379U = InterfaceC8516n1.a.m35005a("camerax.core.imageAnalysis.onePixelShiftEnabled", Boolean.class);

    /* JADX INFO: renamed from: V */
    public static final InterfaceC8516n1.a<Boolean> f32380V = InterfaceC8516n1.a.m35005a("camerax.core.imageAnalysis.outputImageRotationEnabled", Boolean.class);

    /* JADX INFO: renamed from: P */
    public final C8455c3 f32381P;

    public C8472f2(C8455c3 c8455c3) {
        this.f32381P = c8455c3;
    }

    /* JADX INFO: renamed from: h0 */
    public int m34802h0(int i10) {
        return ((Integer) mo34744h(f32375Q, Integer.valueOf(i10))).intValue();
    }

    /* JADX INFO: renamed from: i0 */
    public int m34803i0(int i10) {
        return ((Integer) mo34744h(f32376R, Integer.valueOf(i10))).intValue();
    }

    /* JADX INFO: renamed from: j0 */
    public InterfaceC5535m1 m34804j0() {
        return (InterfaceC5535m1) mo34744h(f32377S, null);
    }

    /* JADX INFO: renamed from: k0 */
    public Boolean m34805k0(Boolean bool) {
        return (Boolean) mo34744h(f32379U, bool);
    }

    /* JADX INFO: renamed from: l0 */
    public int m34806l0(int i10) {
        return ((Integer) mo34744h(f32378T, Integer.valueOf(i10))).intValue();
    }

    /* JADX INFO: renamed from: m0 */
    public Boolean m34807m0(Boolean bool) {
        return (Boolean) mo34744h(f32380V, bool);
    }

    @Override // p297n0.InterfaceC8508l3
    /* JADX INFO: renamed from: n */
    public InterfaceC8516n1 mo6143n() {
        return this.f32381P;
    }

    @Override // p297n0.InterfaceC8484h2
    /* JADX INFO: renamed from: p */
    public int mo25495p() {
        return 35;
    }
}
