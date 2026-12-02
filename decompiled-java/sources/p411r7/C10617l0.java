package p411r7;

import java.util.ArrayList;
import java.util.Collections;
import p151g7.C5732i;
import p304n7.C8634a;
import p304n7.C8635b;
import p304n7.C8637d;
import p327o7.C9119s;
import p440s7.AbstractC10890c;
import p472u7.C11670a;

/* JADX INFO: renamed from: r7.l0 */
/* JADX INFO: loaded from: classes3.dex */
public class C10617l0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC10890c.a f39594a = AbstractC10890c.a.m43028a("nm", "c", "w", "o", "lc", "lj", "ml", "hd", "d");

    /* JADX INFO: renamed from: b */
    public static final AbstractC10890c.a f39595b = AbstractC10890c.a.m43028a("n", "v");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static C9119s m41968a(AbstractC10890c abstractC10890c, C5732i c5732i) {
        ArrayList arrayList = new ArrayList();
        String strMo43020n = null;
        C9119s.a aVar = null;
        C9119s.b bVar = null;
        Object obj = null;
        C8634a c8634aM41937c = null;
        C8635b c8635bM41939e = null;
        String str = null;
        float fMo43017h = 0.0f;
        boolean zMo43016g = false;
        C8637d c8637d = null;
        while (abstractC10890c.mo43015f()) {
            switch (abstractC10890c.mo43023s(f39594a)) {
                case 0:
                    strMo43020n = abstractC10890c.mo43020n();
                    break;
                case 1:
                    c8634aM41937c = C10600d.m41937c(abstractC10890c, c5732i);
                    break;
                case 2:
                    c8635bM41939e = C10600d.m41939e(abstractC10890c, c5732i);
                    break;
                case 3:
                    c8637d = C10600d.m41942h(abstractC10890c, c5732i);
                    break;
                case 4:
                    aVar = C9119s.a.values()[abstractC10890c.mo43018k() - 1];
                    break;
                case 5:
                    bVar = C9119s.b.values()[abstractC10890c.mo43018k() - 1];
                    break;
                case 6:
                    fMo43017h = (float) abstractC10890c.mo43017h();
                    break;
                case 7:
                    zMo43016g = abstractC10890c.mo43016g();
                    break;
                case 8:
                    abstractC10890c.mo43011b();
                    while (abstractC10890c.mo43015f()) {
                        abstractC10890c.mo43012c();
                        String strMo43020n2 = str;
                        Object objM41939e = strMo43020n2;
                        while (abstractC10890c.mo43015f()) {
                            int iMo43023s = abstractC10890c.mo43023s(f39595b);
                            if (iMo43023s == 0) {
                                strMo43020n2 = abstractC10890c.mo43020n();
                            } else if (iMo43023s != 1) {
                                abstractC10890c.mo43024u();
                                abstractC10890c.mo43025w();
                            } else {
                                objM41939e = C10600d.m41939e(abstractC10890c, c5732i);
                            }
                        }
                        abstractC10890c.mo43014e();
                        strMo43020n2.getClass();
                        switch (strMo43020n2) {
                            case "d":
                            case "g":
                                c5732i.m25875u(true);
                                arrayList.add(objM41939e);
                                break;
                            case "o":
                                obj = objM41939e;
                                break;
                        }
                        str = null;
                    }
                    abstractC10890c.mo43013d();
                    if (arrayList.size() == 1) {
                        arrayList.add((C8635b) arrayList.get(0));
                    }
                    break;
                default:
                    abstractC10890c.mo43025w();
                    continue;
            }
            str = null;
        }
        if (c8637d == null) {
            c8637d = new C8637d(Collections.singletonList(new C11670a(100)));
        }
        if (aVar == null) {
            aVar = C9119s.a.BUTT;
        }
        if (bVar == null) {
            bVar = C9119s.b.MITER;
        }
        return new C9119s(strMo43020n, obj, arrayList, c8634aM41937c, c8637d, c8635bM41939e, aVar, bVar, fMo43017h, zMo43016g);
    }
}
