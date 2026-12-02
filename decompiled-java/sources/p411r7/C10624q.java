package p411r7;

import java.util.ArrayList;
import java.util.Collections;
import p151g7.C5732i;
import p304n7.C8635b;
import p304n7.C8636c;
import p304n7.C8637d;
import p304n7.C8639f;
import p327o7.C9106f;
import p327o7.C9119s;
import p327o7.EnumC9107g;
import p440s7.AbstractC10890c;
import p472u7.C11670a;

/* JADX INFO: renamed from: r7.q */
/* JADX INFO: loaded from: classes3.dex */
public class C10624q {

    /* JADX INFO: renamed from: a */
    public static final AbstractC10890c.a f39603a = AbstractC10890c.a.m43028a("nm", "g", "o", "t", "s", "e", "w", "lc", "lj", "ml", "hd", "d");

    /* JADX INFO: renamed from: b */
    public static final AbstractC10890c.a f39604b = AbstractC10890c.a.m43028a("p", "k");

    /* JADX INFO: renamed from: c */
    public static final AbstractC10890c.a f39605c = AbstractC10890c.a.m43028a("n", "v");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0027. Please report as an issue. */
    /* JADX INFO: renamed from: a */
    public static C9106f m41978a(AbstractC10890c abstractC10890c, C5732i c5732i) {
        C8637d c8637d;
        ArrayList arrayList = new ArrayList();
        EnumC9107g enumC9107g = null;
        String strMo43020n = null;
        C8636c c8636cM41941g = null;
        C8639f c8639fM41943i = null;
        C8639f c8639fM41943i2 = null;
        C8635b c8635bM41939e = null;
        C9119s.a aVar = null;
        C9119s.b bVar = null;
        C8635b c8635b = null;
        float fMo43017h = 0.0f;
        boolean zMo43016g = false;
        C8637d c8637dM41942h = null;
        while (abstractC10890c.mo43015f()) {
            EnumC9107g enumC9107g2 = enumC9107g;
            switch (abstractC10890c.mo43023s(f39603a)) {
                case 0:
                    strMo43020n = abstractC10890c.mo43020n();
                    enumC9107g = enumC9107g2;
                    break;
                case 1:
                    c8637d = c8637dM41942h;
                    abstractC10890c.mo43012c();
                    int iMo43018k = -1;
                    while (abstractC10890c.mo43015f()) {
                        int iMo43023s = abstractC10890c.mo43023s(f39604b);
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
                    enumC9107g = enumC9107g2;
                    c8637dM41942h = c8637d;
                    break;
                case 2:
                    c8637dM41942h = C10600d.m41942h(abstractC10890c, c5732i);
                    enumC9107g = enumC9107g2;
                    break;
                case 3:
                    c8637d = c8637dM41942h;
                    enumC9107g = abstractC10890c.mo43018k() == 1 ? EnumC9107g.LINEAR : EnumC9107g.RADIAL;
                    c8637dM41942h = c8637d;
                    break;
                case 4:
                    c8639fM41943i = C10600d.m41943i(abstractC10890c, c5732i);
                    enumC9107g = enumC9107g2;
                    break;
                case 5:
                    c8639fM41943i2 = C10600d.m41943i(abstractC10890c, c5732i);
                    enumC9107g = enumC9107g2;
                    break;
                case 6:
                    c8635bM41939e = C10600d.m41939e(abstractC10890c, c5732i);
                    enumC9107g = enumC9107g2;
                    break;
                case 7:
                    c8637d = c8637dM41942h;
                    aVar = C9119s.a.values()[abstractC10890c.mo43018k() - 1];
                    enumC9107g = enumC9107g2;
                    c8637dM41942h = c8637d;
                    break;
                case 8:
                    c8637d = c8637dM41942h;
                    bVar = C9119s.b.values()[abstractC10890c.mo43018k() - 1];
                    enumC9107g = enumC9107g2;
                    c8637dM41942h = c8637d;
                    break;
                case 9:
                    c8637d = c8637dM41942h;
                    fMo43017h = (float) abstractC10890c.mo43017h();
                    enumC9107g = enumC9107g2;
                    c8637dM41942h = c8637d;
                    break;
                case 10:
                    zMo43016g = abstractC10890c.mo43016g();
                    enumC9107g = enumC9107g2;
                    break;
                case 11:
                    abstractC10890c.mo43011b();
                    while (abstractC10890c.mo43015f()) {
                        abstractC10890c.mo43012c();
                        String strMo43020n2 = null;
                        C8635b c8635bM41939e2 = null;
                        while (abstractC10890c.mo43015f()) {
                            int iMo43023s2 = abstractC10890c.mo43023s(f39605c);
                            if (iMo43023s2 != 0) {
                                C8637d c8637d2 = c8637dM41942h;
                                if (iMo43023s2 != 1) {
                                    abstractC10890c.mo43024u();
                                    abstractC10890c.mo43025w();
                                } else {
                                    c8635bM41939e2 = C10600d.m41939e(abstractC10890c, c5732i);
                                }
                                c8637dM41942h = c8637d2;
                            } else {
                                strMo43020n2 = abstractC10890c.mo43020n();
                            }
                        }
                        C8637d c8637d3 = c8637dM41942h;
                        abstractC10890c.mo43014e();
                        if (strMo43020n2.equals("o")) {
                            c8635b = c8635bM41939e2;
                        } else {
                            if (strMo43020n2.equals("d") || strMo43020n2.equals("g")) {
                                c5732i.m25875u(true);
                                arrayList.add(c8635bM41939e2);
                            }
                            c8637dM41942h = c8637d3;
                        }
                        c8637dM41942h = c8637d3;
                    }
                    c8637d = c8637dM41942h;
                    abstractC10890c.mo43013d();
                    if (arrayList.size() == 1) {
                        arrayList.add((C8635b) arrayList.get(0));
                    }
                    enumC9107g = enumC9107g2;
                    c8637dM41942h = c8637d;
                    break;
                default:
                    abstractC10890c.mo43024u();
                    abstractC10890c.mo43025w();
                    enumC9107g = enumC9107g2;
                    break;
            }
        }
        C8637d c8637d4 = c8637dM41942h;
        return new C9106f(strMo43020n, enumC9107g, c8636cM41941g, c8637d4 == null ? new C8637d(Collections.singletonList(new C11670a(100))) : c8637d4, c8639fM41943i, c8639fM41943i2, c8635bM41939e, aVar, bVar, fMo43017h, arrayList, c8635b, zMo43016g);
    }
}
