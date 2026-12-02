package p411r7;

import android.graphics.PointF;
import p440s7.AbstractC10890c;

/* JADX INFO: renamed from: r7.b0 */
/* JADX INFO: loaded from: classes3.dex */
public class C10597b0 implements InterfaceC10621n0<PointF> {

    /* JADX INFO: renamed from: a */
    public static final C10597b0 f39561a = new C10597b0();

    @Override // p411r7.InterfaceC10621n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF mo41921a(AbstractC10890c abstractC10890c, float f10) {
        AbstractC10890c.b bVarMo43021p = abstractC10890c.mo43021p();
        if (bVarMo43021p != AbstractC10890c.b.BEGIN_ARRAY && bVarMo43021p != AbstractC10890c.b.BEGIN_OBJECT) {
            if (bVarMo43021p == AbstractC10890c.b.NUMBER) {
                PointF pointF = new PointF(((float) abstractC10890c.mo43017h()) * f10, ((float) abstractC10890c.mo43017h()) * f10);
                while (abstractC10890c.mo43015f()) {
                    abstractC10890c.mo43025w();
                }
                return pointF;
            }
            throw new IllegalArgumentException("Cannot convert json to point. Next token is " + bVarMo43021p);
        }
        return C10626s.m41984e(abstractC10890c, f10);
    }
}
