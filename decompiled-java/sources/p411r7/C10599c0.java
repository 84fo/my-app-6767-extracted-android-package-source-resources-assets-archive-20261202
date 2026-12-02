package p411r7;

import android.graphics.PointF;
import p151g7.C5732i;
import p304n7.C8635b;
import p304n7.InterfaceC8648o;
import p327o7.C9111k;
import p440s7.AbstractC10890c;

/* JADX INFO: renamed from: r7.c0 */
/* JADX INFO: loaded from: classes3.dex */
public class C10599c0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC10890c.a f39564a = AbstractC10890c.a.m43028a("nm", "sy", "pt", "p", "r", "or", "os", "ir", "is", "hd", "d");

    /* JADX INFO: renamed from: a */
    public static C9111k m41934a(AbstractC10890c abstractC10890c, C5732i c5732i, int i10) {
        boolean zMo43016g = false;
        boolean z10 = i10 == 3;
        String strMo43020n = null;
        C9111k.a aVarM37340b = null;
        C8635b c8635bM41940f = null;
        InterfaceC8648o<PointF, PointF> interfaceC8648oM41920b = null;
        C8635b c8635bM41940f2 = null;
        C8635b c8635bM41939e = null;
        C8635b c8635bM41939e2 = null;
        C8635b c8635bM41940f3 = null;
        C8635b c8635bM41940f4 = null;
        while (abstractC10890c.mo43015f()) {
            switch (abstractC10890c.mo43023s(f39564a)) {
                case 0:
                    strMo43020n = abstractC10890c.mo43020n();
                    break;
                case 1:
                    aVarM37340b = C9111k.a.m37340b(abstractC10890c.mo43018k());
                    break;
                case 2:
                    c8635bM41940f = C10600d.m41940f(abstractC10890c, c5732i, false);
                    break;
                case 3:
                    interfaceC8648oM41920b = C10594a.m41920b(abstractC10890c, c5732i);
                    break;
                case 4:
                    c8635bM41940f2 = C10600d.m41940f(abstractC10890c, c5732i, false);
                    break;
                case 5:
                    c8635bM41939e2 = C10600d.m41939e(abstractC10890c, c5732i);
                    break;
                case 6:
                    c8635bM41940f4 = C10600d.m41940f(abstractC10890c, c5732i, false);
                    break;
                case 7:
                    c8635bM41939e = C10600d.m41939e(abstractC10890c, c5732i);
                    break;
                case 8:
                    c8635bM41940f3 = C10600d.m41940f(abstractC10890c, c5732i, false);
                    break;
                case 9:
                    zMo43016g = abstractC10890c.mo43016g();
                    break;
                case 10:
                    z10 = abstractC10890c.mo43018k() == 3;
                    break;
                default:
                    abstractC10890c.mo43024u();
                    abstractC10890c.mo43025w();
                    break;
            }
        }
        return new C9111k(strMo43020n, aVarM37340b, c8635bM41940f, interfaceC8648oM41920b, c8635bM41940f2, c8635bM41939e, c8635bM41939e2, c8635bM41940f3, c8635bM41940f4, zMo43016g, z10);
    }
}
