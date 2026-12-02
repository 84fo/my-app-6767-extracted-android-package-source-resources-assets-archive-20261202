package p411r7;

import android.graphics.PointF;
import p151g7.C5732i;
import p304n7.C8635b;
import p304n7.C8637d;
import p304n7.C8638e;
import p304n7.C8640g;
import p304n7.C8642i;
import p304n7.C8647n;
import p304n7.InterfaceC8648o;
import p440s7.AbstractC10890c;
import p472u7.C11670a;
import p472u7.C11673d;

/* JADX INFO: renamed from: r7.c */
/* JADX INFO: loaded from: classes3.dex */
public class C10598c {

    /* JADX INFO: renamed from: a */
    public static final AbstractC10890c.a f39562a = AbstractC10890c.a.m43028a("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");

    /* JADX INFO: renamed from: b */
    public static final AbstractC10890c.a f39563b = AbstractC10890c.a.m43028a("k");

    /* JADX INFO: renamed from: a */
    public static boolean m41927a(C8638e c8638e) {
        if (c8638e != null) {
            return c8638e.mo35564c() && c8638e.mo35563b().get(0).f42776b.equals(0.0f, 0.0f);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m41928b(InterfaceC8648o<PointF, PointF> interfaceC8648o) {
        if (interfaceC8648o != null) {
            return !(interfaceC8648o instanceof C8642i) && interfaceC8648o.mo35564c() && interfaceC8648o.mo35563b().get(0).f42776b.equals(0.0f, 0.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static boolean m41929c(C8635b c8635b) {
        if (c8635b != null) {
            return c8635b.mo35564c() && ((Float) ((C11670a) c8635b.mo35563b().get(0)).f42776b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static boolean m41930d(C8640g c8640g) {
        if (c8640g != null) {
            return c8640g.mo35564c() && ((C11673d) ((C11670a) c8640g.mo35563b().get(0)).f42776b).m45250a(1.0f, 1.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static boolean m41931e(C8635b c8635b) {
        if (c8635b != null) {
            return c8635b.mo35564c() && ((Float) ((C11670a) c8635b.mo35563b().get(0)).f42776b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static boolean m41932f(C8635b c8635b) {
        if (c8635b != null) {
            return c8635b.mo35564c() && ((Float) ((C11670a) c8635b.mo35563b().get(0)).f42776b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX WARN: Code duplicated, block: B:23:0x0086  */
    /* JADX WARN: Code duplicated, block: B:25:0x0094  */
    /* JADX INFO: renamed from: g */
    public static C8647n m41933g(AbstractC10890c abstractC10890c, C5732i c5732i) {
        C8635b c8635bM41940f;
        C5732i c5732i2 = c5732i;
        Float fValueOf = Float.valueOf(0.0f);
        boolean z10 = abstractC10890c.mo43021p() == AbstractC10890c.b.BEGIN_OBJECT;
        if (z10) {
            abstractC10890c.mo43012c();
        }
        C8635b c8635b = null;
        C8638e c8638eM41919a = null;
        InterfaceC8648o<PointF, PointF> interfaceC8648oM41920b = null;
        C8640g c8640gM41944j = null;
        C8635b c8635bM41940f2 = null;
        C8635b c8635bM41940f3 = null;
        C8637d c8637dM41942h = null;
        C8635b c8635bM41940f4 = null;
        C8635b c8635bM41940f5 = null;
        while (abstractC10890c.mo43015f()) {
            switch (abstractC10890c.mo43023s(f39562a)) {
                case 0:
                    abstractC10890c.mo43012c();
                    while (abstractC10890c.mo43015f()) {
                        if (abstractC10890c.mo43023s(f39563b) != 0) {
                            abstractC10890c.mo43024u();
                            abstractC10890c.mo43025w();
                        } else {
                            c8638eM41919a = C10594a.m41919a(abstractC10890c, c5732i);
                        }
                    }
                    abstractC10890c.mo43014e();
                    c5732i2 = c5732i;
                    break;
                case 1:
                    interfaceC8648oM41920b = C10594a.m41920b(abstractC10890c, c5732i);
                    c5732i2 = c5732i;
                    break;
                case 2:
                    c8640gM41944j = C10600d.m41944j(abstractC10890c, c5732i);
                    c5732i2 = c5732i;
                    break;
                case 3:
                    c5732i2.m25855a("Lottie doesn't support 3D layers.");
                    c8635bM41940f = C10600d.m41940f(abstractC10890c, c5732i2, false);
                    if (c8635bM41940f.mo35563b().isEmpty()) {
                        c8635bM41940f.mo35563b().add(new C11670a(c5732i2, fValueOf, fValueOf, null, 0.0f, Float.valueOf(c5732i2.m25860f())));
                    } else if (((C11670a) c8635bM41940f.mo35563b().get(0)).f42776b == 0) {
                        c8635bM41940f.mo35563b().set(0, new C11670a(c5732i, fValueOf, fValueOf, null, 0.0f, Float.valueOf(c5732i.m25860f())));
                    }
                    c5732i2 = c5732i;
                    c8635b = c8635bM41940f;
                    break;
                case 4:
                    c8635bM41940f = C10600d.m41940f(abstractC10890c, c5732i2, false);
                    if (c8635bM41940f.mo35563b().isEmpty()) {
                        c8635bM41940f.mo35563b().add(new C11670a(c5732i2, fValueOf, fValueOf, null, 0.0f, Float.valueOf(c5732i2.m25860f())));
                    } else if (((C11670a) c8635bM41940f.mo35563b().get(0)).f42776b == 0) {
                        c8635bM41940f.mo35563b().set(0, new C11670a(c5732i, fValueOf, fValueOf, null, 0.0f, Float.valueOf(c5732i.m25860f())));
                    }
                    c5732i2 = c5732i;
                    c8635b = c8635bM41940f;
                    break;
                case 5:
                    c8637dM41942h = C10600d.m41942h(abstractC10890c, c5732i);
                    break;
                case 6:
                    c8635bM41940f4 = C10600d.m41940f(abstractC10890c, c5732i2, false);
                    break;
                case 7:
                    c8635bM41940f5 = C10600d.m41940f(abstractC10890c, c5732i2, false);
                    break;
                case 8:
                    c8635bM41940f2 = C10600d.m41940f(abstractC10890c, c5732i2, false);
                    break;
                case 9:
                    c8635bM41940f3 = C10600d.m41940f(abstractC10890c, c5732i2, false);
                    break;
                default:
                    abstractC10890c.mo43024u();
                    abstractC10890c.mo43025w();
                    break;
            }
        }
        if (z10) {
            abstractC10890c.mo43014e();
        }
        C8638e c8638e = m41927a(c8638eM41919a) ? null : c8638eM41919a;
        if (m41928b(interfaceC8648oM41920b)) {
            interfaceC8648oM41920b = null;
        }
        return new C8647n(c8638e, interfaceC8648oM41920b, m41930d(c8640gM41944j) ? null : c8640gM41944j, m41929c(c8635b) ? null : c8635b, c8637dM41942h, c8635bM41940f4, c8635bM41940f5, m41932f(c8635bM41940f2) ? null : c8635bM41940f2, m41931e(c8635bM41940f3) ? null : c8635bM41940f3);
    }
}
