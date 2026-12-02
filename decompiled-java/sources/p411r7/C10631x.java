package p411r7;

import p151g7.C5732i;
import p304n7.C8637d;
import p304n7.C8641h;
import p327o7.C9109i;
import p440s7.AbstractC10890c;
import p454t7.C11196e;

/* JADX INFO: renamed from: r7.x */
/* JADX INFO: loaded from: classes3.dex */
public class C10631x {
    /* JADX INFO: renamed from: a */
    public static C9109i m42005a(AbstractC10890c abstractC10890c, C5732i c5732i) {
        abstractC10890c.mo43012c();
        C9109i.a aVar = null;
        C8641h c8641hM41945k = null;
        C8637d c8637dM41942h = null;
        boolean zMo43016g = false;
        while (abstractC10890c.mo43015f()) {
            String strMo43019m = abstractC10890c.mo43019m();
            strMo43019m.getClass();
            switch (strMo43019m) {
                case "o":
                    c8637dM41942h = C10600d.m41942h(abstractC10890c, c5732i);
                    break;
                case "pt":
                    c8641hM41945k = C10600d.m41945k(abstractC10890c, c5732i);
                    break;
                case "inv":
                    zMo43016g = abstractC10890c.mo43016g();
                    break;
                case "mode":
                    String strMo43020n = abstractC10890c.mo43020n();
                    strMo43020n.getClass();
                    switch (strMo43020n) {
                        case "a":
                            aVar = C9109i.a.MASK_MODE_ADD;
                            break;
                        case "i":
                            c5732i.m25855a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            aVar = C9109i.a.MASK_MODE_INTERSECT;
                            break;
                        case "n":
                            aVar = C9109i.a.MASK_MODE_NONE;
                            break;
                        case "s":
                            aVar = C9109i.a.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            C11196e.m44056c("Unknown mask mode " + strMo43019m + ". Defaulting to Add.");
                            aVar = C9109i.a.MASK_MODE_ADD;
                            break;
                    }
                    break;
                default:
                    abstractC10890c.mo43025w();
                    break;
            }
        }
        abstractC10890c.mo43014e();
        return new C9109i(aVar, c8641hM41945k, c8637dM41942h, zMo43016g);
    }
}
