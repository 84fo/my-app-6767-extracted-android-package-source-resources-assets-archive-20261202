package p297n0;

import android.util.Range;
import java.util.Objects;
import p144g0.AbstractC5576w2;
import p144g0.InterfaceC5530l0;
import p282m0.C7745f1;
import p282m0.InterfaceC7733b1;
import p282m0.InterfaceC7735c0;
import p433s0.InterfaceC10869q;

/* JADX INFO: renamed from: n0.i4 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC8492i4<T extends AbstractC5576w2> extends InterfaceC10869q<T>, InterfaceC8484h2 {

    /* JADX INFO: renamed from: A */
    public static final InterfaceC8516n1.a<Integer> f32458A;

    /* JADX INFO: renamed from: B */
    public static final InterfaceC8516n1.a<Integer> f32459B;

    /* JADX INFO: renamed from: C */
    public static final InterfaceC8516n1.a<Range<Integer>> f32460C;

    /* JADX INFO: renamed from: D */
    public static final InterfaceC8516n1.a<Boolean> f32461D;

    /* JADX INFO: renamed from: E */
    public static final InterfaceC8516n1.a<Boolean> f32462E;

    /* JADX INFO: renamed from: F */
    public static final InterfaceC8516n1.a<Boolean> f32463F;

    /* JADX INFO: renamed from: G */
    public static final InterfaceC8516n1.a<InterfaceC8498j4.b> f32464G;

    /* JADX INFO: renamed from: H */
    public static final InterfaceC8516n1.a<Integer> f32465H;

    /* JADX INFO: renamed from: I */
    public static final InterfaceC8516n1.a<Integer> f32466I;

    /* JADX INFO: renamed from: J */
    public static final InterfaceC8516n1.a<InterfaceC7733b1.b> f32467J;

    /* JADX INFO: renamed from: K */
    public static final InterfaceC8516n1.a<EnumC8553u3> f32468K;

    /* JADX INFO: renamed from: w */
    public static final InterfaceC8516n1.a<C8523o3> f32469w = InterfaceC8516n1.a.m35005a("camerax.core.useCase.defaultSessionConfig", C8523o3.class);

    /* JADX INFO: renamed from: x */
    public static final InterfaceC8516n1.a<C8506l1> f32470x = InterfaceC8516n1.a.m35005a("camerax.core.useCase.defaultCaptureConfig", C8506l1.class);

    /* JADX INFO: renamed from: y */
    public static final InterfaceC8516n1.a<C8523o3.e> f32471y = InterfaceC8516n1.a.m35005a("camerax.core.useCase.sessionConfigUnpacker", C8523o3.e.class);

    /* JADX INFO: renamed from: z */
    public static final InterfaceC8516n1.a<C8506l1.b> f32472z = InterfaceC8516n1.a.m35005a("camerax.core.useCase.captureConfigUnpacker", C8506l1.b.class);

    /* JADX INFO: renamed from: n0.i4$a */
    public class a implements InterfaceC7733b1.b {
        public a() {
        }

        @Override // p282m0.InterfaceC7733b1.b
        /* JADX INFO: renamed from: a */
        public InterfaceC7733b1 mo31929a(InterfaceC7735c0 interfaceC7735c0) {
            return new C7745f1(interfaceC7735c0);
        }
    }

    /* JADX INFO: renamed from: n0.i4$b */
    public interface b<T extends AbstractC5576w2, C extends InterfaceC8492i4<T>, B> extends InterfaceC5530l0<T> {
        /* JADX INFO: renamed from: e */
        C mo6140e();
    }

    static {
        Class cls = Integer.TYPE;
        f32458A = InterfaceC8516n1.a.m35005a("camerax.core.useCase.surfaceOccupancyPriority", cls);
        f32459B = InterfaceC8516n1.a.m35005a("camerax.core.useCase.sessionType", cls);
        f32460C = InterfaceC8516n1.a.m35005a("camerax.core.useCase.targetFrameRate", Range.class);
        f32461D = InterfaceC8516n1.a.m35005a("camerax.core.useCase.isStrictFrameRateRequired", Boolean.class);
        Class cls2 = Boolean.TYPE;
        f32462E = InterfaceC8516n1.a.m35005a("camerax.core.useCase.zslDisabled", cls2);
        f32463F = InterfaceC8516n1.a.m35005a("camerax.core.useCase.highResolutionDisabled", cls2);
        f32464G = InterfaceC8516n1.a.m35005a("camerax.core.useCase.captureType", InterfaceC8498j4.b.class);
        f32465H = InterfaceC8516n1.a.m35005a("camerax.core.useCase.previewStabilizationMode", cls);
        f32466I = InterfaceC8516n1.a.m35005a("camerax.core.useCase.videoStabilizationMode", cls);
        f32467J = InterfaceC8516n1.a.m35005a("camerax.core.useCase.takePictureManagerProvider", InterfaceC7733b1.b.class);
        f32468K = InterfaceC8516n1.a.m35005a("camerax.core.useCase.streamUseCase", EnumC8553u3.class);
    }

    /* JADX INFO: renamed from: B */
    default int m34913B(int i10) {
        return ((Integer) mo34744h(f32458A, Integer.valueOf(i10))).intValue();
    }

    /* JADX INFO: renamed from: E */
    default int m34914E() {
        return ((Integer) mo34744h(f32465H, 0)).intValue();
    }

    /* JADX INFO: renamed from: F */
    default C8523o3.e m34915F(C8523o3.e eVar) {
        return (C8523o3.e) mo34744h(f32471y, eVar);
    }

    /* JADX INFO: renamed from: H */
    default boolean m34916H() {
        Boolean bool = (Boolean) mo34744h(f32461D, Boolean.FALSE);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: K */
    default C8506l1.b m34917K(C8506l1.b bVar) {
        return (C8506l1.b) mo34744h(f32472z, bVar);
    }

    /* JADX INFO: renamed from: S */
    default C8523o3 m34918S() {
        return (C8523o3) mo34741e(f32469w);
    }

    /* JADX INFO: renamed from: T */
    default boolean m34919T(boolean z10) {
        return ((Boolean) mo34744h(f32462E, Boolean.valueOf(z10))).booleanValue();
    }

    /* JADX INFO: renamed from: W */
    default EnumC8553u3 m34920W() {
        EnumC8553u3 enumC8553u3 = (EnumC8553u3) mo34744h(f32468K, EnumC8553u3.DEFAULT);
        Objects.requireNonNull(enumC8553u3);
        return enumC8553u3;
    }

    /* JADX INFO: renamed from: X */
    default InterfaceC8498j4.b mo34921X() {
        return (InterfaceC8498j4.b) mo34741e(f32464G);
    }

    /* JADX INFO: renamed from: d0 */
    default boolean m34922d0(boolean z10) {
        return ((Boolean) mo34744h(f32463F, Boolean.valueOf(z10))).booleanValue();
    }

    /* JADX INFO: renamed from: f0 */
    default boolean m34923f0() {
        return mo34737a(f32460C);
    }

    /* JADX INFO: renamed from: j */
    default C8523o3 m34924j(C8523o3 c8523o3) {
        return (C8523o3) mo34744h(f32469w, c8523o3);
    }

    /* JADX INFO: renamed from: o */
    default int m34925o(int i10) {
        return ((Integer) mo34744h(f32459B, Integer.valueOf(i10))).intValue();
    }

    /* JADX INFO: renamed from: r */
    default InterfaceC7733b1.b m34926r() {
        InterfaceC7733b1.b bVar = (InterfaceC7733b1.b) mo34744h(f32467J, new a());
        Objects.requireNonNull(bVar);
        return bVar;
    }

    /* JADX INFO: renamed from: s */
    default C8506l1 m34927s(C8506l1 c8506l1) {
        return (C8506l1) mo34744h(f32470x, c8506l1);
    }

    /* JADX INFO: renamed from: x */
    default int m34928x() {
        return ((Integer) mo34744h(f32466I, 0)).intValue();
    }

    /* JADX INFO: renamed from: z */
    default Range<Integer> m34929z(Range<Integer> range) {
        return (Range) mo34744h(f32460C, range);
    }
}
