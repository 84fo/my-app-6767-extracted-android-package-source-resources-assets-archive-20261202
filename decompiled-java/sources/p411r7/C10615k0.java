package p411r7;

import p151g7.C5732i;
import p304n7.C8641h;
import p327o7.C9118r;
import p440s7.AbstractC10890c;

/* JADX INFO: renamed from: r7.k0 */
/* JADX INFO: loaded from: classes3.dex */
public class C10615k0 {

    /* JADX INFO: renamed from: a */
    public static AbstractC10890c.a f39592a = AbstractC10890c.a.m43028a("nm", "ind", "ks", "hd");

    /* JADX INFO: renamed from: a */
    public static C9118r m41966a(AbstractC10890c abstractC10890c, C5732i c5732i) {
        String strMo43020n = null;
        int iMo43018k = 0;
        boolean zMo43016g = false;
        C8641h c8641hM41945k = null;
        while (abstractC10890c.mo43015f()) {
            int iMo43023s = abstractC10890c.mo43023s(f39592a);
            if (iMo43023s == 0) {
                strMo43020n = abstractC10890c.mo43020n();
            } else if (iMo43023s == 1) {
                iMo43018k = abstractC10890c.mo43018k();
            } else if (iMo43023s == 2) {
                c8641hM41945k = C10600d.m41945k(abstractC10890c, c5732i);
            } else if (iMo43023s != 3) {
                abstractC10890c.mo43025w();
            } else {
                zMo43016g = abstractC10890c.mo43016g();
            }
        }
        return new C9118r(strMo43020n, iMo43018k, c8641hM41945k, zMo43016g);
    }
}
