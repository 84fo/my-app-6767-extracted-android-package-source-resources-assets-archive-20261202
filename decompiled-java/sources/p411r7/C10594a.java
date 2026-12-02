package p411r7;

import android.graphics.PointF;
import java.util.ArrayList;
import p151g7.C5732i;
import p304n7.C8635b;
import p304n7.C8638e;
import p304n7.C8642i;
import p304n7.InterfaceC8648o;
import p440s7.AbstractC10890c;
import p454t7.C11204m;
import p472u7.C11670a;

/* JADX INFO: renamed from: r7.a */
/* JADX INFO: loaded from: classes3.dex */
public class C10594a {

    /* JADX INFO: renamed from: a */
    public static final AbstractC10890c.a f39556a = AbstractC10890c.a.m43028a("k", "x", "y");

    /* JADX INFO: renamed from: a */
    public static C8638e m41919a(AbstractC10890c abstractC10890c, C5732i c5732i) {
        ArrayList arrayList = new ArrayList();
        if (abstractC10890c.mo43021p() == AbstractC10890c.b.BEGIN_ARRAY) {
            abstractC10890c.mo43011b();
            while (abstractC10890c.mo43015f()) {
                arrayList.add(C10633z.m42007a(abstractC10890c, c5732i));
            }
            abstractC10890c.mo43013d();
            C10628u.m41996b(arrayList);
        } else {
            arrayList.add(new C11670a(C10626s.m41984e(abstractC10890c, C11204m.m44119e())));
        }
        return new C8638e(arrayList);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC8648o<PointF, PointF> m41920b(AbstractC10890c abstractC10890c, C5732i c5732i) {
        abstractC10890c.mo43012c();
        C8638e c8638eM41919a = null;
        C8635b c8635bM41939e = null;
        boolean z10 = false;
        C8635b c8635bM41939e2 = null;
        while (abstractC10890c.mo43021p() != AbstractC10890c.b.END_OBJECT) {
            int iMo43023s = abstractC10890c.mo43023s(f39556a);
            if (iMo43023s == 0) {
                c8638eM41919a = m41919a(abstractC10890c, c5732i);
            } else if (iMo43023s != 1) {
                if (iMo43023s != 2) {
                    abstractC10890c.mo43024u();
                    abstractC10890c.mo43025w();
                } else if (abstractC10890c.mo43021p() == AbstractC10890c.b.STRING) {
                    abstractC10890c.mo43025w();
                    z10 = true;
                } else {
                    c8635bM41939e = C10600d.m41939e(abstractC10890c, c5732i);
                }
            } else if (abstractC10890c.mo43021p() == AbstractC10890c.b.STRING) {
                abstractC10890c.mo43025w();
                z10 = true;
            } else {
                c8635bM41939e2 = C10600d.m41939e(abstractC10890c, c5732i);
            }
        }
        abstractC10890c.mo43014e();
        if (z10) {
            c5732i.m25855a("Lottie doesn't support expressions.");
        }
        return c8638eM41919a != null ? c8638eM41919a : new C8642i(c8635bM41939e2, c8635bM41939e);
    }
}
