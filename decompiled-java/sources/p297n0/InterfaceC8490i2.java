package p297n0;

import android.util.Pair;
import android.util.Size;
import java.util.ArrayList;
import java.util.List;
import p002a1.C0054c;
import p144g0.C5497d;

/* JADX INFO: renamed from: n0.i2 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC8490i2 extends InterfaceC8508l3 {

    /* JADX INFO: renamed from: m */
    public static final InterfaceC8516n1.a<Integer> f32444m = InterfaceC8516n1.a.m35005a("camerax.core.imageOutput.targetAspectRatio", C5497d.class);

    /* JADX INFO: renamed from: n */
    public static final InterfaceC8516n1.a<Integer> f32445n;

    /* JADX INFO: renamed from: o */
    public static final InterfaceC8516n1.a<Integer> f32446o;

    /* JADX INFO: renamed from: p */
    public static final InterfaceC8516n1.a<Integer> f32447p;

    /* JADX INFO: renamed from: q */
    public static final InterfaceC8516n1.a<Size> f32448q;

    /* JADX INFO: renamed from: r */
    public static final InterfaceC8516n1.a<Size> f32449r;

    /* JADX INFO: renamed from: s */
    public static final InterfaceC8516n1.a<Size> f32450s;

    /* JADX INFO: renamed from: t */
    public static final InterfaceC8516n1.a<List<Pair<Integer, Size[]>>> f32451t;

    /* JADX INFO: renamed from: u */
    public static final InterfaceC8516n1.a<C0054c> f32452u;

    /* JADX INFO: renamed from: v */
    public static final InterfaceC8516n1.a<List<Size>> f32453v;

    /* JADX INFO: renamed from: n0.i2$a */
    public interface a<B> {
        /* JADX INFO: renamed from: b */
        B mo22810b(C0054c c0054c);

        /* JADX INFO: renamed from: c */
        B mo22811c(int i10);

        /* JADX INFO: renamed from: d */
        B mo22812d(Size size);
    }

    static {
        Class cls = Integer.TYPE;
        f32445n = InterfaceC8516n1.a.m35005a("camerax.core.imageOutput.targetRotation", cls);
        f32446o = InterfaceC8516n1.a.m35005a("camerax.core.imageOutput.appTargetRotation", cls);
        f32447p = InterfaceC8516n1.a.m35005a("camerax.core.imageOutput.mirrorMode", cls);
        f32448q = InterfaceC8516n1.a.m35005a("camerax.core.imageOutput.targetResolution", Size.class);
        f32449r = InterfaceC8516n1.a.m35005a("camerax.core.imageOutput.defaultResolution", Size.class);
        f32450s = InterfaceC8516n1.a.m35005a("camerax.core.imageOutput.maxResolution", Size.class);
        f32451t = InterfaceC8516n1.a.m35005a("camerax.core.imageOutput.supportedResolutions", List.class);
        f32452u = InterfaceC8516n1.a.m35005a("camerax.core.imageOutput.resolutionSelector", C0054c.class);
        f32453v = InterfaceC8516n1.a.m35005a("camerax.core.imageOutput.customOrderedResolutions", List.class);
    }

    /* JADX INFO: renamed from: Y */
    static void m34896Y(InterfaceC8490i2 interfaceC8490i2) {
        boolean zM34897A = interfaceC8490i2.m34897A();
        boolean z10 = interfaceC8490i2.m34902V(null) != null;
        if (zM34897A && z10) {
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }
        if (interfaceC8490i2.m34907q(null) != null) {
            if (zM34897A || z10) {
                throw new IllegalArgumentException("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }

    /* JADX INFO: renamed from: A */
    default boolean m34897A() {
        return mo34737a(f32444m);
    }

    /* JADX INFO: renamed from: C */
    default int m34898C() {
        return ((Integer) mo34741e(f32444m)).intValue();
    }

    /* JADX INFO: renamed from: J */
    default int m34899J(int i10) {
        return ((Integer) mo34744h(f32445n, Integer.valueOf(i10))).intValue();
    }

    /* JADX INFO: renamed from: N */
    default List<Size> m34900N(List<Size> list) {
        List list2 = (List) mo34744h(f32453v, list);
        if (list2 != null) {
            return new ArrayList(list2);
        }
        return null;
    }

    /* JADX INFO: renamed from: R */
    default Size m34901R(Size size) {
        return (Size) mo34744h(f32449r, size);
    }

    /* JADX INFO: renamed from: V */
    default Size m34902V(Size size) {
        return (Size) mo34744h(f32448q, size);
    }

    /* JADX INFO: renamed from: g0 */
    default int m34903g0(int i10) {
        return ((Integer) mo34744h(f32447p, Integer.valueOf(i10))).intValue();
    }

    /* JADX INFO: renamed from: i */
    default Size m34904i(Size size) {
        return (Size) mo34744h(f32450s, size);
    }

    /* JADX INFO: renamed from: l */
    default List<Pair<Integer, Size[]>> m34905l(List<Pair<Integer, Size[]>> list) {
        return (List) mo34744h(f32451t, list);
    }

    /* JADX INFO: renamed from: m */
    default C0054c m34906m() {
        return (C0054c) mo34741e(f32452u);
    }

    /* JADX INFO: renamed from: q */
    default C0054c m34907q(C0054c c0054c) {
        return (C0054c) mo34744h(f32452u, c0054c);
    }

    /* JADX INFO: renamed from: t */
    default int m34908t(int i10) {
        return ((Integer) mo34744h(f32446o, Integer.valueOf(i10))).intValue();
    }
}
