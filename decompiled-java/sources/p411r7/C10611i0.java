package p411r7;

import android.graphics.Path;
import java.util.Collections;
import p151g7.C5732i;
import p304n7.C8634a;
import p304n7.C8637d;
import p327o7.C9116p;
import p440s7.AbstractC10890c;
import p472u7.C11670a;

/* JADX INFO: renamed from: r7.i0 */
/* JADX INFO: loaded from: classes3.dex */
public class C10611i0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC10890c.a f39578a = AbstractC10890c.a.m43028a("nm", "c", "o", "fillEnabled", "r", "hd");

    /* JADX INFO: renamed from: a */
    public static C9116p m41957a(AbstractC10890c abstractC10890c, C5732i c5732i) {
        C8637d c8637d = null;
        String strMo43020n = null;
        C8634a c8634aM41937c = null;
        boolean zMo43016g = false;
        boolean zMo43016g2 = false;
        int iMo43018k = 1;
        while (abstractC10890c.mo43015f()) {
            int iMo43023s = abstractC10890c.mo43023s(f39578a);
            if (iMo43023s == 0) {
                strMo43020n = abstractC10890c.mo43020n();
            } else if (iMo43023s == 1) {
                c8634aM41937c = C10600d.m41937c(abstractC10890c, c5732i);
            } else if (iMo43023s == 2) {
                c8637d = C10600d.m41942h(abstractC10890c, c5732i);
            } else if (iMo43023s == 3) {
                zMo43016g = abstractC10890c.mo43016g();
            } else if (iMo43023s == 4) {
                iMo43018k = abstractC10890c.mo43018k();
            } else if (iMo43023s != 5) {
                abstractC10890c.mo43024u();
                abstractC10890c.mo43025w();
            } else {
                zMo43016g2 = abstractC10890c.mo43016g();
            }
        }
        if (c8637d == null) {
            c8637d = new C8637d(Collections.singletonList(new C11670a(100)));
        }
        return new C9116p(strMo43020n, zMo43016g, iMo43018k == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, c8634aM41937c, c8637d, zMo43016g2);
    }
}
