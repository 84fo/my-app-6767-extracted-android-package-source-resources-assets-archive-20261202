package p411r7;

import java.util.ArrayList;
import p151g7.C5732i;
import p289m7.C7893d;
import p327o7.C9117q;
import p440s7.AbstractC10890c;

/* JADX INFO: renamed from: r7.m */
/* JADX INFO: loaded from: classes3.dex */
public class C10618m {

    /* JADX INFO: renamed from: a */
    public static final AbstractC10890c.a f39596a = AbstractC10890c.a.m43028a("ch", "size", "w", "style", "fFamily", "data");

    /* JADX INFO: renamed from: b */
    public static final AbstractC10890c.a f39597b = AbstractC10890c.a.m43028a("shapes");

    /* JADX INFO: renamed from: a */
    public static C7893d m41969a(AbstractC10890c abstractC10890c, C5732i c5732i) {
        ArrayList arrayList = new ArrayList();
        abstractC10890c.mo43012c();
        double dMo43017h = 0.0d;
        String strMo43020n = null;
        String strMo43020n2 = null;
        char cCharAt = 0;
        double dMo43017h2 = 0.0d;
        while (abstractC10890c.mo43015f()) {
            int iMo43023s = abstractC10890c.mo43023s(f39596a);
            if (iMo43023s == 0) {
                cCharAt = abstractC10890c.mo43020n().charAt(0);
            } else if (iMo43023s == 1) {
                dMo43017h2 = abstractC10890c.mo43017h();
            } else if (iMo43023s == 2) {
                dMo43017h = abstractC10890c.mo43017h();
            } else if (iMo43023s == 3) {
                strMo43020n = abstractC10890c.mo43020n();
            } else if (iMo43023s == 4) {
                strMo43020n2 = abstractC10890c.mo43020n();
            } else if (iMo43023s != 5) {
                abstractC10890c.mo43024u();
                abstractC10890c.mo43025w();
            } else {
                abstractC10890c.mo43012c();
                while (abstractC10890c.mo43015f()) {
                    if (abstractC10890c.mo43023s(f39597b) != 0) {
                        abstractC10890c.mo43024u();
                        abstractC10890c.mo43025w();
                    } else {
                        abstractC10890c.mo43011b();
                        while (abstractC10890c.mo43015f()) {
                            arrayList.add((C9117q) C10608h.m41954a(abstractC10890c, c5732i));
                        }
                        abstractC10890c.mo43013d();
                    }
                }
                abstractC10890c.mo43014e();
            }
        }
        abstractC10890c.mo43014e();
        return new C7893d(arrayList, cCharAt, dMo43017h2, dMo43017h, strMo43020n, strMo43020n2);
    }
}
