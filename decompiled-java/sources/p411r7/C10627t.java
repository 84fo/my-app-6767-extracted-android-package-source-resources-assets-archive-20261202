package p411r7;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.lang.ref.WeakReference;
import p151g7.C5724e;
import p151g7.C5732i;
import p440s7.AbstractC10890c;
import p454t7.C11201j;
import p454t7.C11204m;
import p472u7.C11670a;
import p519w1.C12406k;
import p610z2.C13649a;

/* JADX INFO: renamed from: r7.t */
/* JADX INFO: loaded from: classes3.dex */
public class C10627t {

    /* JADX INFO: renamed from: b */
    public static C12406k<WeakReference<Interpolator>> f39610b;

    /* JADX INFO: renamed from: a */
    public static final Interpolator f39609a = new LinearInterpolator();

    /* JADX INFO: renamed from: c */
    public static AbstractC10890c.a f39611c = AbstractC10890c.a.m43028a("t", "s", "e", "o", "i", "h", "to", "ti");

    /* JADX INFO: renamed from: d */
    public static AbstractC10890c.a f39612d = AbstractC10890c.a.m43028a("x", "y");

    /* JADX INFO: renamed from: a */
    public static WeakReference<Interpolator> m41987a(int i10) {
        WeakReference<Interpolator> weakReferenceM47912e;
        synchronized (C10627t.class) {
            weakReferenceM47912e = m41993g().m47912e(i10);
        }
        return weakReferenceM47912e;
    }

    /* JADX INFO: renamed from: b */
    public static Interpolator m41988b(PointF pointF, PointF pointF2) {
        Interpolator interpolatorM52012a;
        pointF.x = C11201j.m44087b(pointF.x, -1.0f, 1.0f);
        pointF.y = C11201j.m44087b(pointF.y, -100.0f, 100.0f);
        pointF2.x = C11201j.m44087b(pointF2.x, -1.0f, 1.0f);
        float fM44087b = C11201j.m44087b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fM44087b;
        int iM44123i = C11204m.m44123i(pointF.x, pointF.y, pointF2.x, fM44087b);
        WeakReference<Interpolator> weakReferenceM41987a = C5724e.m25746e() ? null : m41987a(iM44123i);
        Interpolator interpolator = weakReferenceM41987a != null ? weakReferenceM41987a.get() : null;
        if (weakReferenceM41987a != null && interpolator != null) {
            return interpolator;
        }
        try {
            interpolatorM52012a = C13649a.m52012a(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e10) {
            interpolatorM52012a = "The Path cannot loop back on itself.".equals(e10.getMessage()) ? C13649a.m52012a(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
        if (!C5724e.m25746e()) {
            try {
                m41994h(iM44123i, new WeakReference(interpolatorM52012a));
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return interpolatorM52012a;
    }

    /* JADX INFO: renamed from: c */
    public static <T> C11670a<T> m41989c(AbstractC10890c abstractC10890c, C5732i c5732i, float f10, InterfaceC10621n0<T> interfaceC10621n0, boolean z10, boolean z11) {
        if (z10 && z11) {
            return m41991e(c5732i, abstractC10890c, f10, interfaceC10621n0);
        }
        return z10 ? m41990d(c5732i, abstractC10890c, f10, interfaceC10621n0) : m41992f(abstractC10890c, f10, interfaceC10621n0);
    }

    /* JADX INFO: renamed from: d */
    public static <T> C11670a<T> m41990d(C5732i c5732i, AbstractC10890c abstractC10890c, float f10, InterfaceC10621n0<T> interfaceC10621n0) {
        Interpolator interpolatorM41988b;
        T t8;
        abstractC10890c.mo43012c();
        PointF pointFM41984e = null;
        T tMo41921a = null;
        T tMo41921a2 = null;
        PointF pointFM41984e2 = null;
        PointF pointFM41984e3 = null;
        float fMo43017h = 0.0f;
        boolean z10 = false;
        PointF pointFM41984e4 = null;
        while (abstractC10890c.mo43015f()) {
            switch (abstractC10890c.mo43023s(f39611c)) {
                case 0:
                    fMo43017h = (float) abstractC10890c.mo43017h();
                    break;
                case 1:
                    tMo41921a2 = interfaceC10621n0.mo41921a(abstractC10890c, f10);
                    break;
                case 2:
                    tMo41921a = interfaceC10621n0.mo41921a(abstractC10890c, f10);
                    break;
                case 3:
                    pointFM41984e = C10626s.m41984e(abstractC10890c, 1.0f);
                    break;
                case 4:
                    pointFM41984e4 = C10626s.m41984e(abstractC10890c, 1.0f);
                    break;
                case 5:
                    z10 = abstractC10890c.mo43018k() == 1;
                    break;
                case 6:
                    pointFM41984e2 = C10626s.m41984e(abstractC10890c, f10);
                    break;
                case 7:
                    pointFM41984e3 = C10626s.m41984e(abstractC10890c, f10);
                    break;
                default:
                    abstractC10890c.mo43025w();
                    break;
            }
        }
        abstractC10890c.mo43014e();
        if (z10) {
            interpolatorM41988b = f39609a;
            t8 = tMo41921a2;
        } else {
            interpolatorM41988b = (pointFM41984e == null || pointFM41984e4 == null) ? f39609a : m41988b(pointFM41984e, pointFM41984e4);
            t8 = tMo41921a;
        }
        C11670a<T> c11670a = new C11670a<>(c5732i, tMo41921a2, t8, interpolatorM41988b, fMo43017h, null);
        c11670a.f42789o = pointFM41984e2;
        c11670a.f42790p = pointFM41984e3;
        return c11670a;
    }

    /* JADX WARN: Code duplicated, block: B:93:0x01e2  */
    /* JADX INFO: renamed from: e */
    public static <T> C11670a<T> m41991e(C5732i c5732i, AbstractC10890c abstractC10890c, float f10, InterfaceC10621n0<T> interfaceC10621n0) {
        Interpolator interpolatorM41988b;
        Interpolator interpolatorM41988b2;
        Interpolator interpolatorM41988b3;
        T t8;
        Interpolator interpolator;
        PointF pointF;
        C11670a<T> c11670a;
        PointF pointF2;
        boolean z10;
        float f11;
        abstractC10890c.mo43012c();
        boolean z11 = false;
        PointF pointFM41984e = null;
        PointF pointFM41984e2 = null;
        PointF pointF3 = null;
        T tMo41921a = null;
        PointF pointF4 = null;
        PointF pointF5 = null;
        PointF pointF6 = null;
        PointF pointFM41984e3 = null;
        PointF pointFM41984e4 = null;
        float fMo43017h = 0.0f;
        T tMo41921a2 = null;
        while (abstractC10890c.mo43015f()) {
            switch (abstractC10890c.mo43023s(f39611c)) {
                case 0:
                    fMo43017h = (float) abstractC10890c.mo43017h();
                    break;
                case 1:
                    tMo41921a = interfaceC10621n0.mo41921a(abstractC10890c, f10);
                    break;
                case 2:
                    tMo41921a2 = interfaceC10621n0.mo41921a(abstractC10890c, f10);
                    break;
                case 3:
                    boolean z12 = z11;
                    if (abstractC10890c.mo43021p() == AbstractC10890c.b.BEGIN_OBJECT) {
                        abstractC10890c.mo43012c();
                        float fMo43017h2 = 0.0f;
                        float fMo43017h3 = 0.0f;
                        float fMo43017h4 = 0.0f;
                        float fMo43017h5 = 0.0f;
                        while (abstractC10890c.mo43015f()) {
                            int iMo43023s = abstractC10890c.mo43023s(f39612d);
                            if (iMo43023s == 0) {
                                pointF2 = pointF5;
                                AbstractC10890c.b bVarMo43021p = abstractC10890c.mo43021p();
                                AbstractC10890c.b bVar = AbstractC10890c.b.NUMBER;
                                if (bVarMo43021p == bVar) {
                                    fMo43017h4 = (float) abstractC10890c.mo43017h();
                                    fMo43017h2 = fMo43017h4;
                                } else {
                                    abstractC10890c.mo43011b();
                                    fMo43017h2 = (float) abstractC10890c.mo43017h();
                                    fMo43017h4 = abstractC10890c.mo43021p() == bVar ? (float) abstractC10890c.mo43017h() : fMo43017h2;
                                    abstractC10890c.mo43013d();
                                }
                            } else if (iMo43023s != 1) {
                                abstractC10890c.mo43025w();
                            } else {
                                AbstractC10890c.b bVarMo43021p2 = abstractC10890c.mo43021p();
                                AbstractC10890c.b bVar2 = AbstractC10890c.b.NUMBER;
                                if (bVarMo43021p2 == bVar2) {
                                    pointF2 = pointF5;
                                    fMo43017h5 = (float) abstractC10890c.mo43017h();
                                    fMo43017h3 = fMo43017h5;
                                } else {
                                    pointF2 = pointF5;
                                    abstractC10890c.mo43011b();
                                    fMo43017h3 = (float) abstractC10890c.mo43017h();
                                    fMo43017h5 = abstractC10890c.mo43021p() == bVar2 ? (float) abstractC10890c.mo43017h() : fMo43017h3;
                                    abstractC10890c.mo43013d();
                                }
                            }
                            pointF5 = pointF2;
                        }
                        pointF3 = new PointF(fMo43017h2, fMo43017h3);
                        pointF4 = new PointF(fMo43017h4, fMo43017h5);
                        abstractC10890c.mo43014e();
                    } else {
                        pointFM41984e = C10626s.m41984e(abstractC10890c, f10);
                    }
                    z11 = z12;
                    break;
                case 4:
                    if (abstractC10890c.mo43021p() != AbstractC10890c.b.BEGIN_OBJECT) {
                        pointFM41984e2 = C10626s.m41984e(abstractC10890c, f10);
                    } else {
                        abstractC10890c.mo43012c();
                        float f12 = 0.0f;
                        float f13 = 0.0f;
                        float fMo43017h6 = 0.0f;
                        float fMo43017h7 = 0.0f;
                        while (abstractC10890c.mo43015f()) {
                            int iMo43023s2 = abstractC10890c.mo43023s(f39612d);
                            if (iMo43023s2 != 0) {
                                z10 = z11;
                                if (iMo43023s2 != 1) {
                                    abstractC10890c.mo43025w();
                                } else {
                                    AbstractC10890c.b bVarMo43021p3 = abstractC10890c.mo43021p();
                                    AbstractC10890c.b bVar3 = AbstractC10890c.b.NUMBER;
                                    if (bVarMo43021p3 == bVar3) {
                                        fMo43017h7 = (float) abstractC10890c.mo43017h();
                                        f13 = fMo43017h7;
                                    } else {
                                        abstractC10890c.mo43011b();
                                        PointF pointF7 = pointFM41984e3;
                                        float fMo43017h8 = (float) abstractC10890c.mo43017h();
                                        fMo43017h7 = abstractC10890c.mo43021p() == bVar3 ? (float) abstractC10890c.mo43017h() : fMo43017h8;
                                        abstractC10890c.mo43013d();
                                        pointFM41984e3 = pointF7;
                                        f13 = fMo43017h8;
                                    }
                                }
                            } else {
                                z10 = z11;
                                PointF pointF8 = pointFM41984e3;
                                AbstractC10890c.b bVarMo43021p4 = abstractC10890c.mo43021p();
                                AbstractC10890c.b bVar4 = AbstractC10890c.b.NUMBER;
                                if (bVarMo43021p4 == bVar4) {
                                    pointFM41984e3 = pointF8;
                                    fMo43017h6 = (float) abstractC10890c.mo43017h();
                                    f12 = fMo43017h6;
                                } else {
                                    pointFM41984e3 = pointF8;
                                    abstractC10890c.mo43011b();
                                    float fMo43017h9 = (float) abstractC10890c.mo43017h();
                                    if (abstractC10890c.mo43021p() == bVar4) {
                                        f11 = fMo43017h9;
                                        fMo43017h6 = (float) abstractC10890c.mo43017h();
                                    } else {
                                        f11 = fMo43017h9;
                                        fMo43017h6 = f11;
                                    }
                                    abstractC10890c.mo43013d();
                                    f12 = f11;
                                }
                            }
                            z11 = z10;
                        }
                        PointF pointF9 = new PointF(f12, f13);
                        PointF pointF10 = new PointF(fMo43017h6, fMo43017h7);
                        abstractC10890c.mo43014e();
                        pointF6 = pointF10;
                        pointF5 = pointF9;
                    }
                    break;
                case 5:
                    z11 = abstractC10890c.mo43018k() == 1;
                    break;
                case 6:
                    pointFM41984e3 = C10626s.m41984e(abstractC10890c, f10);
                    break;
                case 7:
                    pointFM41984e4 = C10626s.m41984e(abstractC10890c, f10);
                    break;
                default:
                    abstractC10890c.mo43025w();
                    break;
            }
        }
        boolean z13 = z11;
        PointF pointF11 = pointF5;
        abstractC10890c.mo43014e();
        if (z13) {
            interpolator = f39609a;
            t8 = tMo41921a;
        } else {
            if (pointFM41984e == null || pointFM41984e2 == null) {
                if (pointF3 == null || pointF4 == null || pointF11 == null || pointF6 == null) {
                    interpolatorM41988b = f39609a;
                } else {
                    interpolatorM41988b2 = m41988b(pointF3, pointF11);
                    interpolatorM41988b3 = m41988b(pointF4, pointF6);
                    t8 = tMo41921a2;
                    interpolator = null;
                }
                if (interpolatorM41988b2 != null || interpolatorM41988b3 == null) {
                    pointF = pointFM41984e4;
                    c11670a = new C11670a<>(c5732i, tMo41921a, t8, interpolator, fMo43017h, null);
                } else {
                    pointF = pointFM41984e4;
                    c11670a = new C11670a<>(c5732i, tMo41921a, t8, interpolatorM41988b2, interpolatorM41988b3, fMo43017h, null);
                }
                c11670a.f42789o = pointFM41984e3;
                c11670a.f42790p = pointF;
                return c11670a;
            }
            interpolatorM41988b = m41988b(pointFM41984e, pointFM41984e2);
            interpolator = interpolatorM41988b;
            t8 = tMo41921a2;
        }
        interpolatorM41988b2 = null;
        interpolatorM41988b3 = null;
        if (interpolatorM41988b2 != null) {
            pointF = pointFM41984e4;
            c11670a = new C11670a<>(c5732i, tMo41921a, t8, interpolator, fMo43017h, null);
        } else {
            pointF = pointFM41984e4;
            c11670a = new C11670a<>(c5732i, tMo41921a, t8, interpolator, fMo43017h, null);
        }
        c11670a.f42789o = pointFM41984e3;
        c11670a.f42790p = pointF;
        return c11670a;
    }

    /* JADX INFO: renamed from: f */
    public static <T> C11670a<T> m41992f(AbstractC10890c abstractC10890c, float f10, InterfaceC10621n0<T> interfaceC10621n0) {
        return new C11670a<>(interfaceC10621n0.mo41921a(abstractC10890c, f10));
    }

    /* JADX INFO: renamed from: g */
    public static C12406k<WeakReference<Interpolator>> m41993g() {
        if (f39610b == null) {
            f39610b = new C12406k<>();
        }
        return f39610b;
    }

    /* JADX INFO: renamed from: h */
    public static void m41994h(int i10, WeakReference<Interpolator> weakReference) {
        synchronized (C10627t.class) {
            f39610b.m47915k(i10, weakReference);
        }
    }
}
