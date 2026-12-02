package p411r7;

import android.graphics.PointF;
import p151g7.C5732i;
import p304n7.C8639f;
import p304n7.InterfaceC8648o;
import p327o7.C9102b;
import p440s7.AbstractC10890c;

/* JADX INFO: renamed from: r7.f */
/* JADX INFO: loaded from: classes3.dex */
public class C10604f {

    /* JADX INFO: renamed from: a */
    public static final AbstractC10890c.a f39569a = AbstractC10890c.a.m43028a("nm", "p", "s", "hd", "d");

    /* JADX INFO: renamed from: a */
    public static C9102b m41950a(AbstractC10890c abstractC10890c, C5732i c5732i, int i10) {
        boolean z10 = i10 == 3;
        boolean zMo43016g = false;
        String strMo43020n = null;
        InterfaceC8648o<PointF, PointF> interfaceC8648oM41920b = null;
        C8639f c8639fM41943i = null;
        while (abstractC10890c.mo43015f()) {
            int iMo43023s = abstractC10890c.mo43023s(f39569a);
            if (iMo43023s == 0) {
                strMo43020n = abstractC10890c.mo43020n();
            } else if (iMo43023s == 1) {
                interfaceC8648oM41920b = C10594a.m41920b(abstractC10890c, c5732i);
            } else if (iMo43023s == 2) {
                c8639fM41943i = C10600d.m41943i(abstractC10890c, c5732i);
            } else if (iMo43023s == 3) {
                zMo43016g = abstractC10890c.mo43016g();
            } else if (iMo43023s != 4) {
                abstractC10890c.mo43024u();
                abstractC10890c.mo43025w();
            } else {
                z10 = abstractC10890c.mo43018k() == 3;
            }
        }
        return new C9102b(strMo43020n, interfaceC8648oM41920b, c8639fM41943i, z10, zMo43016g);
    }
}
