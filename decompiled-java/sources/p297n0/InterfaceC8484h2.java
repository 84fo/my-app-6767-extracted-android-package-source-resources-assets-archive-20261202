package p297n0;

import p144g0.C5526k0;
import p549x2.C12778g;

/* JADX INFO: renamed from: n0.h2 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC8484h2 extends InterfaceC8508l3 {

    /* JADX INFO: renamed from: j */
    public static final InterfaceC8516n1.a<Integer> f32425j;

    /* JADX INFO: renamed from: k */
    public static final InterfaceC8516n1.a<Integer> f32426k;

    /* JADX INFO: renamed from: l */
    public static final InterfaceC8516n1.a<C5526k0> f32427l;

    static {
        Class cls = Integer.TYPE;
        f32425j = InterfaceC8516n1.a.m35005a("camerax.core.imageInput.inputFormat", cls);
        f32426k = InterfaceC8516n1.a.m35005a("camerax.core.imageInput.secondaryInputFormat", cls);
        f32427l = InterfaceC8516n1.a.m35005a("camerax.core.imageInput.inputDynamicRange", C5526k0.class);
    }

    /* JADX INFO: renamed from: M */
    default C5526k0 m34857M() {
        return (C5526k0) C12778g.m48587g((C5526k0) mo34744h(f32427l, C5526k0.f21668c));
    }

    /* JADX INFO: renamed from: Q */
    default boolean m34858Q() {
        return mo34737a(f32427l);
    }

    /* JADX INFO: renamed from: Z */
    default int m34859Z() {
        return ((Integer) mo34744h(f32426k, 0)).intValue();
    }

    /* JADX INFO: renamed from: p */
    default int mo25495p() {
        return ((Integer) mo34741e(f32425j)).intValue();
    }
}
