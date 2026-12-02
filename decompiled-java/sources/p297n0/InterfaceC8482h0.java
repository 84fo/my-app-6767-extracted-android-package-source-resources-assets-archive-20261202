package p297n0;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.List;

/* JADX INFO: renamed from: n0.h0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC8482h0 extends InterfaceC8508l3 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC8516n1.a<InterfaceC8498j4> f32416a = InterfaceC8516n1.a.m35005a("camerax.core.camera.useCaseConfigFactory", InterfaceC8498j4.class);

    /* JADX INFO: renamed from: b */
    public static final InterfaceC8516n1.a<AbstractC8466e2> f32417b = InterfaceC8516n1.a.m35005a("camerax.core.camera.compatibilityId", AbstractC8466e2.class);

    /* JADX INFO: renamed from: c */
    public static final InterfaceC8516n1.a<Integer> f32418c = InterfaceC8516n1.a.m35005a("camerax.core.camera.useCaseCombinationRequiredRule", Integer.class);

    /* JADX INFO: renamed from: d */
    public static final InterfaceC8516n1.a<InterfaceC8533q3> f32419d = InterfaceC8516n1.a.m35005a("camerax.core.camera.SessionProcessor", InterfaceC8533q3.class);

    /* JADX INFO: renamed from: e */
    public static final InterfaceC8516n1.a<Boolean> f32420e = InterfaceC8516n1.a.m35005a("camerax.core.camera.isZslDisabled", Boolean.class);

    /* JADX INFO: renamed from: f */
    public static final InterfaceC8516n1.a<Boolean> f32421f = InterfaceC8516n1.a.m35005a("camerax.core.camera.isPostviewSupported", Boolean.class);

    /* JADX INFO: renamed from: g */
    public static final InterfaceC8516n1.a<a> f32422g = InterfaceC8516n1.a.m35005a("camerax.core.camera.PostviewFormatSelector", a.class);

    /* JADX INFO: renamed from: h */
    public static final InterfaceC8516n1.a<Boolean> f32423h = InterfaceC8516n1.a.m35005a("camerax.core.camera.isCaptureProcessProgressSupported", Boolean.class);

    /* JADX INFO: renamed from: i */
    public static final a f32424i = new a() { // from class: n0.g0
        @Override // p297n0.InterfaceC8482h0.a
        /* JADX INFO: renamed from: a */
        public final int mo34819a(int i10, List list) {
            return InterfaceC8482h0.m34846O(i10, list);
        }
    };

    /* JADX INFO: renamed from: n0.h0$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        int mo34819a(int i10, List<Integer> list);
    }

    /* JADX INFO: renamed from: O */
    static /* synthetic */ int m34846O(int i10, List list) {
        if (list.contains(35)) {
            return 35;
        }
        if (list.contains(Integer.valueOf(Barcode.FORMAT_QR_CODE))) {
            return Barcode.FORMAT_QR_CODE;
        }
        return list.contains(4101) ? 4101 : 0;
    }

    /* JADX INFO: renamed from: I */
    default a m34847I() {
        return (a) mo34744h(f32422g, f32424i);
    }

    /* JADX INFO: renamed from: U */
    default boolean m34848U() {
        return ((Boolean) mo34744h(f32421f, Boolean.FALSE)).booleanValue();
    }

    /* JADX INFO: renamed from: b0 */
    AbstractC8466e2 mo34849b0();

    /* JADX INFO: renamed from: c0 */
    default boolean m34850c0() {
        return ((Boolean) mo34744h(f32423h, Boolean.FALSE)).booleanValue();
    }

    /* JADX INFO: renamed from: k */
    default InterfaceC8498j4 m34851k() {
        return (InterfaceC8498j4) mo34744h(f32416a, InterfaceC8498j4.f32480a);
    }

    /* JADX INFO: renamed from: v */
    default int m34852v() {
        return ((Integer) mo34744h(f32418c, 0)).intValue();
    }

    /* JADX INFO: renamed from: w */
    default InterfaceC8533q3 m34853w(InterfaceC8533q3 interfaceC8533q3) {
        return (InterfaceC8533q3) mo34744h(f32419d, interfaceC8533q3);
    }
}
