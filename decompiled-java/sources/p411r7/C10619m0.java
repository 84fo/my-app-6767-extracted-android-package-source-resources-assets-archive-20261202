package p411r7;

import p151g7.C5732i;
import p304n7.C8635b;
import p327o7.C9120t;
import p440s7.AbstractC10890c;

/* JADX INFO: renamed from: r7.m0 */
/* JADX INFO: loaded from: classes3.dex */
public class C10619m0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC10890c.a f39598a = AbstractC10890c.a.m43028a("s", "e", "o", "nm", "m", "hd");

    /* JADX INFO: renamed from: a */
    public static C9120t m41970a(AbstractC10890c abstractC10890c, C5732i c5732i) {
        String strMo43020n = null;
        C9120t.a aVarM37391b = null;
        C8635b c8635bM41940f = null;
        C8635b c8635bM41940f2 = null;
        C8635b c8635bM41940f3 = null;
        boolean zMo43016g = false;
        while (abstractC10890c.mo43015f()) {
            int iMo43023s = abstractC10890c.mo43023s(f39598a);
            if (iMo43023s == 0) {
                c8635bM41940f = C10600d.m41940f(abstractC10890c, c5732i, false);
            } else if (iMo43023s == 1) {
                c8635bM41940f2 = C10600d.m41940f(abstractC10890c, c5732i, false);
            } else if (iMo43023s == 2) {
                c8635bM41940f3 = C10600d.m41940f(abstractC10890c, c5732i, false);
            } else if (iMo43023s == 3) {
                strMo43020n = abstractC10890c.mo43020n();
            } else if (iMo43023s == 4) {
                aVarM37391b = C9120t.a.m37391b(abstractC10890c.mo43018k());
            } else if (iMo43023s != 5) {
                abstractC10890c.mo43025w();
            } else {
                zMo43016g = abstractC10890c.mo43016g();
            }
        }
        return new C9120t(strMo43020n, aVarM37391b, c8635bM41940f, c8635bM41940f2, c8635bM41940f3, zMo43016g);
    }
}
