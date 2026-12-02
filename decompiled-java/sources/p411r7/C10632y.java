package p411r7;

import p327o7.C9110j;
import p440s7.AbstractC10890c;

/* JADX INFO: renamed from: r7.y */
/* JADX INFO: loaded from: classes3.dex */
public class C10632y {

    /* JADX INFO: renamed from: a */
    public static final AbstractC10890c.a f39622a = AbstractC10890c.a.m43028a("nm", "mm", "hd");

    /* JADX INFO: renamed from: a */
    public static C9110j m42006a(AbstractC10890c abstractC10890c) {
        String strMo43020n = null;
        boolean zMo43016g = false;
        C9110j.a aVarM37327b = null;
        while (abstractC10890c.mo43015f()) {
            int iMo43023s = abstractC10890c.mo43023s(f39622a);
            if (iMo43023s == 0) {
                strMo43020n = abstractC10890c.mo43020n();
            } else if (iMo43023s == 1) {
                aVarM37327b = C9110j.a.m37327b(abstractC10890c.mo43018k());
            } else if (iMo43023s != 2) {
                abstractC10890c.mo43024u();
                abstractC10890c.mo43025w();
            } else {
                zMo43016g = abstractC10890c.mo43016g();
            }
        }
        return new C9110j(strMo43020n, aVarM37327b, zMo43016g);
    }
}
