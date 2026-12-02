package p411r7;

import p151g7.C5732i;
import p304n7.C8635b;
import p304n7.C8647n;
import p327o7.C9113m;
import p440s7.AbstractC10890c;

/* JADX INFO: renamed from: r7.e0 */
/* JADX INFO: loaded from: classes3.dex */
public class C10603e0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC10890c.a f39568a = AbstractC10890c.a.m43028a("nm", "c", "o", "tr", "hd");

    /* JADX INFO: renamed from: a */
    public static C9113m m41949a(AbstractC10890c abstractC10890c, C5732i c5732i) {
        String strMo43020n = null;
        C8635b c8635bM41940f = null;
        C8635b c8635bM41940f2 = null;
        C8647n c8647nM41933g = null;
        boolean zMo43016g = false;
        while (abstractC10890c.mo43015f()) {
            int iMo43023s = abstractC10890c.mo43023s(f39568a);
            if (iMo43023s == 0) {
                strMo43020n = abstractC10890c.mo43020n();
            } else if (iMo43023s == 1) {
                c8635bM41940f = C10600d.m41940f(abstractC10890c, c5732i, false);
            } else if (iMo43023s == 2) {
                c8635bM41940f2 = C10600d.m41940f(abstractC10890c, c5732i, false);
            } else if (iMo43023s == 3) {
                c8647nM41933g = C10598c.m41933g(abstractC10890c, c5732i);
            } else if (iMo43023s != 4) {
                abstractC10890c.mo43025w();
            } else {
                zMo43016g = abstractC10890c.mo43016g();
            }
        }
        return new C9113m(strMo43020n, c8635bM41940f, c8635bM41940f2, c8647nM41933g, zMo43016g);
    }
}
