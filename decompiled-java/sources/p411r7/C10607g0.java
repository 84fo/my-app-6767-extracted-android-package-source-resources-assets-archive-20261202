package p411r7;

import p440s7.AbstractC10890c;
import p472u7.C11673d;

/* JADX INFO: renamed from: r7.g0 */
/* JADX INFO: loaded from: classes3.dex */
public class C10607g0 implements InterfaceC10621n0<C11673d> {

    /* JADX INFO: renamed from: a */
    public static final C10607g0 f39572a = new C10607g0();

    @Override // p411r7.InterfaceC10621n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C11673d mo41921a(AbstractC10890c abstractC10890c, float f10) {
        boolean z10 = abstractC10890c.mo43021p() == AbstractC10890c.b.BEGIN_ARRAY;
        if (z10) {
            abstractC10890c.mo43011b();
        }
        float fMo43017h = (float) abstractC10890c.mo43017h();
        float fMo43017h2 = (float) abstractC10890c.mo43017h();
        while (abstractC10890c.mo43015f()) {
            abstractC10890c.mo43025w();
        }
        if (z10) {
            abstractC10890c.mo43013d();
        }
        return new C11673d((fMo43017h / 100.0f) * f10, (fMo43017h2 / 100.0f) * f10);
    }
}
