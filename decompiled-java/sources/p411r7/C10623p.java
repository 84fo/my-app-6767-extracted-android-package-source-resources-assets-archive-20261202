package p411r7;

import android.graphics.Path;
import java.util.Collections;
import p151g7.C5732i;
import p304n7.C8636c;
import p304n7.C8637d;
import p304n7.C8639f;
import p327o7.C9105e;
import p327o7.EnumC9107g;
import p440s7.AbstractC10890c;
import p472u7.C11670a;

/* JADX INFO: renamed from: r7.p */
/* JADX INFO: loaded from: classes3.dex */
public class C10623p {

    /* JADX INFO: renamed from: a */
    public static final AbstractC10890c.a f39601a = AbstractC10890c.a.m43028a("nm", "g", "o", "t", "s", "e", "r", "hd");

    /* JADX INFO: renamed from: b */
    public static final AbstractC10890c.a f39602b = AbstractC10890c.a.m43028a("p", "k");

    /* JADX INFO: renamed from: a */
    public static C9105e m41977a(AbstractC10890c abstractC10890c, C5732i c5732i) {
        C8637d c8637d = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strMo43020n = null;
        EnumC9107g enumC9107g = null;
        C8636c c8636cM41941g = null;
        C8639f c8639fM41943i = null;
        C8639f c8639fM41943i2 = null;
        boolean zMo43016g = false;
        while (abstractC10890c.mo43015f()) {
            switch (abstractC10890c.mo43023s(f39601a)) {
                case 0:
                    strMo43020n = abstractC10890c.mo43020n();
                    break;
                case 1:
                    abstractC10890c.mo43012c();
                    int iMo43018k = -1;
                    while (abstractC10890c.mo43015f()) {
                        int iMo43023s = abstractC10890c.mo43023s(f39602b);
                        if (iMo43023s == 0) {
                            iMo43018k = abstractC10890c.mo43018k();
                        } else if (iMo43023s != 1) {
                            abstractC10890c.mo43024u();
                            abstractC10890c.mo43025w();
                        } else {
                            c8636cM41941g = C10600d.m41941g(abstractC10890c, c5732i, iMo43018k);
                        }
                    }
                    abstractC10890c.mo43014e();
                    break;
                case 2:
                    c8637d = C10600d.m41942h(abstractC10890c, c5732i);
                    break;
                case 3:
                    enumC9107g = abstractC10890c.mo43018k() == 1 ? EnumC9107g.LINEAR : EnumC9107g.RADIAL;
                    break;
                case 4:
                    c8639fM41943i = C10600d.m41943i(abstractC10890c, c5732i);
                    break;
                case 5:
                    c8639fM41943i2 = C10600d.m41943i(abstractC10890c, c5732i);
                    break;
                case 6:
                    fillType = abstractC10890c.mo43018k() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    zMo43016g = abstractC10890c.mo43016g();
                    break;
                default:
                    abstractC10890c.mo43024u();
                    abstractC10890c.mo43025w();
                    break;
            }
        }
        if (c8637d == null) {
            c8637d = new C8637d(Collections.singletonList(new C11670a(100)));
        }
        return new C9105e(strMo43020n, enumC9107g, fillType, c8636cM41941g, c8637d, c8639fM41943i, c8639fM41943i2, null, null, zMo43016g);
    }
}
