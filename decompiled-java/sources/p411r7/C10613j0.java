package p411r7;

import java.util.ArrayList;
import p151g7.C5732i;
import p327o7.C9117q;
import p327o7.InterfaceC9103c;
import p440s7.AbstractC10890c;

/* JADX INFO: renamed from: r7.j0 */
/* JADX INFO: loaded from: classes3.dex */
public class C10613j0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC10890c.a f39584a = AbstractC10890c.a.m43028a("nm", "hd", "it");

    /* JADX INFO: renamed from: a */
    public static C9117q m41963a(AbstractC10890c abstractC10890c, C5732i c5732i) {
        ArrayList arrayList = new ArrayList();
        String strMo43020n = null;
        boolean zMo43016g = false;
        while (abstractC10890c.mo43015f()) {
            int iMo43023s = abstractC10890c.mo43023s(f39584a);
            if (iMo43023s == 0) {
                strMo43020n = abstractC10890c.mo43020n();
            } else if (iMo43023s == 1) {
                zMo43016g = abstractC10890c.mo43016g();
            } else if (iMo43023s != 2) {
                abstractC10890c.mo43025w();
            } else {
                abstractC10890c.mo43011b();
                while (abstractC10890c.mo43015f()) {
                    InterfaceC9103c interfaceC9103cM41954a = C10608h.m41954a(abstractC10890c, c5732i);
                    if (interfaceC9103cM41954a != null) {
                        arrayList.add(interfaceC9103cM41954a);
                    }
                }
                abstractC10890c.mo43013d();
            }
        }
        return new C9117q(strMo43020n, arrayList, zMo43016g);
    }
}
