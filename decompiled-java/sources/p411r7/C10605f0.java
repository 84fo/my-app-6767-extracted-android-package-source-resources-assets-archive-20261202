package p411r7;

import p151g7.C5732i;
import p304n7.C8635b;
import p327o7.C9114n;
import p440s7.AbstractC10890c;

/* JADX INFO: renamed from: r7.f0 */
/* JADX INFO: loaded from: classes3.dex */
public class C10605f0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC10890c.a f39570a = AbstractC10890c.a.m43028a("nm", "r", "hd");

    /* JADX INFO: renamed from: a */
    public static C9114n m41951a(AbstractC10890c abstractC10890c, C5732i c5732i) {
        boolean zMo43016g = false;
        String strMo43020n = null;
        C8635b c8635bM41940f = null;
        while (abstractC10890c.mo43015f()) {
            int iMo43023s = abstractC10890c.mo43023s(f39570a);
            if (iMo43023s == 0) {
                strMo43020n = abstractC10890c.mo43020n();
            } else if (iMo43023s == 1) {
                c8635bM41940f = C10600d.m41940f(abstractC10890c, c5732i, true);
            } else if (iMo43023s != 2) {
                abstractC10890c.mo43025w();
            } else {
                zMo43016g = abstractC10890c.mo43016g();
            }
        }
        if (zMo43016g) {
            return null;
        }
        return new C9114n(strMo43020n, c8635bM41940f);
    }
}
