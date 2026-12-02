package p411r7;

import android.graphics.PointF;
import p151g7.C5732i;
import p304n7.C8635b;
import p304n7.C8639f;
import p304n7.InterfaceC8648o;
import p327o7.C9112l;
import p440s7.AbstractC10890c;

/* JADX INFO: renamed from: r7.d0 */
/* JADX INFO: loaded from: classes3.dex */
public class C10601d0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC10890c.a f39565a = AbstractC10890c.a.m43028a("nm", "p", "s", "r", "hd");

    /* JADX INFO: renamed from: a */
    public static C9112l m41946a(AbstractC10890c abstractC10890c, C5732i c5732i) {
        String strMo43020n = null;
        InterfaceC8648o<PointF, PointF> interfaceC8648oM41920b = null;
        C8639f c8639fM41943i = null;
        C8635b c8635bM41939e = null;
        boolean zMo43016g = false;
        while (abstractC10890c.mo43015f()) {
            int iMo43023s = abstractC10890c.mo43023s(f39565a);
            if (iMo43023s == 0) {
                strMo43020n = abstractC10890c.mo43020n();
            } else if (iMo43023s == 1) {
                interfaceC8648oM41920b = C10594a.m41920b(abstractC10890c, c5732i);
            } else if (iMo43023s == 2) {
                c8639fM41943i = C10600d.m41943i(abstractC10890c, c5732i);
            } else if (iMo43023s == 3) {
                c8635bM41939e = C10600d.m41939e(abstractC10890c, c5732i);
            } else if (iMo43023s != 4) {
                abstractC10890c.mo43025w();
            } else {
                zMo43016g = abstractC10890c.mo43016g();
            }
        }
        return new C9112l(strMo43020n, interfaceC8648oM41920b, c8639fM41943i, c8635bM41939e, zMo43016g);
    }
}
