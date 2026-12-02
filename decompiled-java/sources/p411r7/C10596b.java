package p411r7;

import java.util.Collections;
import p151g7.C5732i;
import p304n7.C8634a;
import p304n7.C8635b;
import p304n7.C8637d;
import p304n7.C8644k;
import p304n7.C8645l;
import p304n7.C8646m;
import p327o7.EnumC9121u;
import p440s7.AbstractC10890c;
import p472u7.C11670a;

/* JADX INFO: renamed from: r7.b */
/* JADX INFO: loaded from: classes3.dex */
public class C10596b {

    /* JADX INFO: renamed from: a */
    public static final AbstractC10890c.a f39558a = AbstractC10890c.a.m43028a("s", "a");

    /* JADX INFO: renamed from: b */
    public static final AbstractC10890c.a f39559b = AbstractC10890c.a.m43028a("s", "e", "o", "r");

    /* JADX INFO: renamed from: c */
    public static final AbstractC10890c.a f39560c = AbstractC10890c.a.m43028a("fc", "sc", "sw", "t", "o");

    /* JADX INFO: renamed from: a */
    public static C8644k m41923a(AbstractC10890c abstractC10890c, C5732i c5732i) {
        abstractC10890c.mo43012c();
        C8646m c8646mM41925c = null;
        C8645l c8645lM41924b = null;
        while (abstractC10890c.mo43015f()) {
            int iMo43023s = abstractC10890c.mo43023s(f39558a);
            if (iMo43023s == 0) {
                c8645lM41924b = m41924b(abstractC10890c, c5732i);
            } else if (iMo43023s != 1) {
                abstractC10890c.mo43024u();
                abstractC10890c.mo43025w();
            } else {
                c8646mM41925c = m41925c(abstractC10890c, c5732i);
            }
        }
        abstractC10890c.mo43014e();
        return new C8644k(c8646mM41925c, c8645lM41924b);
    }

    /* JADX INFO: renamed from: b */
    public static C8645l m41924b(AbstractC10890c abstractC10890c, C5732i c5732i) {
        abstractC10890c.mo43012c();
        C8637d c8637d = null;
        C8637d c8637dM41942h = null;
        C8637d c8637dM41942h2 = null;
        EnumC9121u enumC9121u = null;
        while (abstractC10890c.mo43015f()) {
            int iMo43023s = abstractC10890c.mo43023s(f39559b);
            if (iMo43023s == 0) {
                c8637d = C10600d.m41942h(abstractC10890c, c5732i);
            } else if (iMo43023s == 1) {
                c8637dM41942h = C10600d.m41942h(abstractC10890c, c5732i);
            } else if (iMo43023s == 2) {
                c8637dM41942h2 = C10600d.m41942h(abstractC10890c, c5732i);
            } else if (iMo43023s != 3) {
                abstractC10890c.mo43024u();
                abstractC10890c.mo43025w();
            } else {
                int iMo43018k = abstractC10890c.mo43018k();
                if (iMo43018k == 1 || iMo43018k == 2) {
                    enumC9121u = iMo43018k == 1 ? EnumC9121u.PERCENT : EnumC9121u.INDEX;
                } else {
                    c5732i.m25855a("Unsupported text range units: " + iMo43018k);
                    enumC9121u = EnumC9121u.INDEX;
                }
            }
        }
        abstractC10890c.mo43014e();
        if (c8637d == null && c8637dM41942h != null) {
            c8637d = new C8637d(Collections.singletonList(new C11670a(0)));
        }
        return new C8645l(c8637d, c8637dM41942h, c8637dM41942h2, enumC9121u);
    }

    /* JADX INFO: renamed from: c */
    public static C8646m m41925c(AbstractC10890c abstractC10890c, C5732i c5732i) {
        abstractC10890c.mo43012c();
        C8634a c8634aM41937c = null;
        C8634a c8634aM41937c2 = null;
        C8635b c8635bM41939e = null;
        C8635b c8635bM41939e2 = null;
        C8637d c8637dM41942h = null;
        while (abstractC10890c.mo43015f()) {
            int iMo43023s = abstractC10890c.mo43023s(f39560c);
            if (iMo43023s == 0) {
                c8634aM41937c = C10600d.m41937c(abstractC10890c, c5732i);
            } else if (iMo43023s == 1) {
                c8634aM41937c2 = C10600d.m41937c(abstractC10890c, c5732i);
            } else if (iMo43023s == 2) {
                c8635bM41939e = C10600d.m41939e(abstractC10890c, c5732i);
            } else if (iMo43023s == 3) {
                c8635bM41939e2 = C10600d.m41939e(abstractC10890c, c5732i);
            } else if (iMo43023s != 4) {
                abstractC10890c.mo43024u();
                abstractC10890c.mo43025w();
            } else {
                c8637dM41942h = C10600d.m41942h(abstractC10890c, c5732i);
            }
        }
        abstractC10890c.mo43014e();
        return new C8646m(c8634aM41937c, c8634aM41937c2, c8635bM41939e, c8635bM41939e2, c8637dM41942h);
    }
}
