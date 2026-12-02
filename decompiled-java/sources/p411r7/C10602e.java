package p411r7;

import p151g7.C5732i;
import p327o7.C9101a;
import p440s7.AbstractC10890c;

/* JADX INFO: renamed from: r7.e */
/* JADX INFO: loaded from: classes3.dex */
public class C10602e {

    /* JADX INFO: renamed from: a */
    public static final AbstractC10890c.a f39566a = AbstractC10890c.a.m43028a("ef");

    /* JADX INFO: renamed from: b */
    public static final AbstractC10890c.a f39567b = AbstractC10890c.a.m43028a("ty", "v");

    /* JADX INFO: renamed from: a */
    public static C9101a m41947a(AbstractC10890c abstractC10890c, C5732i c5732i) {
        abstractC10890c.mo43012c();
        C9101a c9101a = null;
        while (true) {
            boolean z10 = false;
            while (true) {
                if (!abstractC10890c.mo43015f()) {
                    abstractC10890c.mo43014e();
                    return c9101a;
                }
                int iMo43023s = abstractC10890c.mo43023s(f39567b);
                if (iMo43023s != 0) {
                    if (iMo43023s != 1) {
                        abstractC10890c.mo43024u();
                        abstractC10890c.mo43025w();
                    } else if (z10) {
                        c9101a = new C9101a(C10600d.m41939e(abstractC10890c, c5732i));
                    } else {
                        abstractC10890c.mo43025w();
                    }
                } else if (abstractC10890c.mo43018k() == 0) {
                    z10 = true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static C9101a m41948b(AbstractC10890c abstractC10890c, C5732i c5732i) {
        C9101a c9101a = null;
        while (abstractC10890c.mo43015f()) {
            if (abstractC10890c.mo43023s(f39566a) != 0) {
                abstractC10890c.mo43024u();
                abstractC10890c.mo43025w();
            } else {
                abstractC10890c.mo43011b();
                while (abstractC10890c.mo43015f()) {
                    C9101a c9101aM41947a = m41947a(abstractC10890c, c5732i);
                    if (c9101aM41947a != null) {
                        c9101a = c9101aM41947a;
                    }
                }
                abstractC10890c.mo43013d();
            }
        }
        return c9101a;
    }
}
