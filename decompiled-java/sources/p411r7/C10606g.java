package p411r7;

import android.graphics.Color;
import p440s7.AbstractC10890c;

/* JADX INFO: renamed from: r7.g */
/* JADX INFO: loaded from: classes3.dex */
public class C10606g implements InterfaceC10621n0<Integer> {

    /* JADX INFO: renamed from: a */
    public static final C10606g f39571a = new C10606g();

    @Override // p411r7.InterfaceC10621n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer mo41921a(AbstractC10890c abstractC10890c, float f10) {
        boolean z10 = abstractC10890c.mo43021p() == AbstractC10890c.b.BEGIN_ARRAY;
        if (z10) {
            abstractC10890c.mo43011b();
        }
        double dMo43017h = abstractC10890c.mo43017h();
        double dMo43017h2 = abstractC10890c.mo43017h();
        double dMo43017h3 = abstractC10890c.mo43017h();
        double dMo43017h4 = abstractC10890c.mo43021p() == AbstractC10890c.b.NUMBER ? abstractC10890c.mo43017h() : 1.0d;
        if (z10) {
            abstractC10890c.mo43013d();
        }
        if (dMo43017h <= 1.0d && dMo43017h2 <= 1.0d && dMo43017h3 <= 1.0d) {
            dMo43017h *= 255.0d;
            dMo43017h2 *= 255.0d;
            dMo43017h3 *= 255.0d;
            if (dMo43017h4 <= 1.0d) {
                dMo43017h4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dMo43017h4, (int) dMo43017h, (int) dMo43017h2, (int) dMo43017h3));
    }
}
