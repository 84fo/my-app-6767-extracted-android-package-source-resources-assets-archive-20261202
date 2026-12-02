package p411r7;

import p289m7.C7892c;
import p440s7.AbstractC10890c;

/* JADX INFO: renamed from: r7.n */
/* JADX INFO: loaded from: classes3.dex */
public class C10620n {

    /* JADX INFO: renamed from: a */
    public static final AbstractC10890c.a f39599a = AbstractC10890c.a.m43028a("fFamily", "fName", "fStyle", "ascent");

    /* JADX INFO: renamed from: a */
    public static C7892c m41971a(AbstractC10890c abstractC10890c) {
        abstractC10890c.mo43012c();
        String strMo43020n = null;
        String strMo43020n2 = null;
        float fMo43017h = 0.0f;
        String strMo43020n3 = null;
        while (abstractC10890c.mo43015f()) {
            int iMo43023s = abstractC10890c.mo43023s(f39599a);
            if (iMo43023s == 0) {
                strMo43020n = abstractC10890c.mo43020n();
            } else if (iMo43023s == 1) {
                strMo43020n3 = abstractC10890c.mo43020n();
            } else if (iMo43023s == 2) {
                strMo43020n2 = abstractC10890c.mo43020n();
            } else if (iMo43023s != 3) {
                abstractC10890c.mo43024u();
                abstractC10890c.mo43025w();
            } else {
                fMo43017h = (float) abstractC10890c.mo43017h();
            }
        }
        abstractC10890c.mo43014e();
        return new C7892c(strMo43020n, strMo43020n3, strMo43020n2, fMo43017h);
    }
}
