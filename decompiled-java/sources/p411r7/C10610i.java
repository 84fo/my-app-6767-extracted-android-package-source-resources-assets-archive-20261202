package p411r7;

import android.graphics.PointF;
import p289m7.C7891b;
import p440s7.AbstractC10890c;

/* JADX INFO: renamed from: r7.i */
/* JADX INFO: loaded from: classes3.dex */
public class C10610i implements InterfaceC10621n0<C7891b> {

    /* JADX INFO: renamed from: a */
    public static final C10610i f39576a = new C10610i();

    /* JADX INFO: renamed from: b */
    public static final AbstractC10890c.a f39577b = AbstractC10890c.a.m43028a("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    @Override // p411r7.InterfaceC10621n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C7891b mo41921a(AbstractC10890c abstractC10890c, float f10) {
        C7891b.a aVar = C7891b.a.CENTER;
        abstractC10890c.mo43012c();
        C7891b.a aVar2 = aVar;
        String strMo43020n = null;
        String strMo43020n2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        float fMo43017h = 0.0f;
        float fMo43017h2 = 0.0f;
        float fMo43017h3 = 0.0f;
        float fMo43017h4 = 0.0f;
        int iMo43018k = 0;
        int iM41983d = 0;
        int iM41983d2 = 0;
        boolean zMo43016g = true;
        while (abstractC10890c.mo43015f()) {
            switch (abstractC10890c.mo43023s(f39577b)) {
                case 0:
                    strMo43020n = abstractC10890c.mo43020n();
                    break;
                case 1:
                    strMo43020n2 = abstractC10890c.mo43020n();
                    break;
                case 2:
                    fMo43017h = (float) abstractC10890c.mo43017h();
                    break;
                case 3:
                    int iMo43018k2 = abstractC10890c.mo43018k();
                    aVar2 = C7891b.a.CENTER;
                    if (iMo43018k2 <= aVar2.ordinal() && iMo43018k2 >= 0) {
                        aVar2 = C7891b.a.values()[iMo43018k2];
                    }
                    break;
                case 4:
                    iMo43018k = abstractC10890c.mo43018k();
                    break;
                case 5:
                    fMo43017h2 = (float) abstractC10890c.mo43017h();
                    break;
                case 6:
                    fMo43017h3 = (float) abstractC10890c.mo43017h();
                    break;
                case 7:
                    iM41983d = C10626s.m41983d(abstractC10890c);
                    break;
                case 8:
                    iM41983d2 = C10626s.m41983d(abstractC10890c);
                    break;
                case 9:
                    fMo43017h4 = (float) abstractC10890c.mo43017h();
                    break;
                case 10:
                    zMo43016g = abstractC10890c.mo43016g();
                    break;
                case 11:
                    abstractC10890c.mo43011b();
                    PointF pointF3 = new PointF(((float) abstractC10890c.mo43017h()) * f10, ((float) abstractC10890c.mo43017h()) * f10);
                    abstractC10890c.mo43013d();
                    pointF = pointF3;
                    break;
                case 12:
                    abstractC10890c.mo43011b();
                    PointF pointF4 = new PointF(((float) abstractC10890c.mo43017h()) * f10, ((float) abstractC10890c.mo43017h()) * f10);
                    abstractC10890c.mo43013d();
                    pointF2 = pointF4;
                    break;
                default:
                    abstractC10890c.mo43024u();
                    abstractC10890c.mo43025w();
                    break;
            }
        }
        abstractC10890c.mo43014e();
        return new C7891b(strMo43020n, strMo43020n2, fMo43017h, aVar2, iMo43018k, fMo43017h2, fMo43017h3, iM41983d, iM41983d2, fMo43017h4, zMo43016g, pointF, pointF2);
    }
}
