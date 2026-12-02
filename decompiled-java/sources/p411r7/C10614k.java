package p411r7;

import com.github.luben.zstd.BuildConfig;
import p151g7.C5732i;
import p304n7.C8634a;
import p304n7.C8635b;
import p440s7.AbstractC10890c;

/* JADX INFO: renamed from: r7.k */
/* JADX INFO: loaded from: classes3.dex */
public class C10614k {

    /* JADX INFO: renamed from: f */
    public static final AbstractC10890c.a f39585f = AbstractC10890c.a.m43028a("ef");

    /* JADX INFO: renamed from: g */
    public static final AbstractC10890c.a f39586g = AbstractC10890c.a.m43028a("nm", "v");

    /* JADX INFO: renamed from: a */
    public C8634a f39587a;

    /* JADX INFO: renamed from: b */
    public C8635b f39588b;

    /* JADX INFO: renamed from: c */
    public C8635b f39589c;

    /* JADX INFO: renamed from: d */
    public C8635b f39590d;

    /* JADX INFO: renamed from: e */
    public C8635b f39591e;

    /* JADX INFO: renamed from: a */
    public final void m41964a(AbstractC10890c abstractC10890c, C5732i c5732i) {
        abstractC10890c.mo43012c();
        String strMo43020n = BuildConfig.FLAVOR;
        while (abstractC10890c.mo43015f()) {
            int iMo43023s = abstractC10890c.mo43023s(f39586g);
            if (iMo43023s != 0) {
                if (iMo43023s == 1) {
                    strMo43020n.getClass();
                    switch (strMo43020n) {
                        case "Distance":
                            this.f39590d = C10600d.m41939e(abstractC10890c, c5732i);
                            break;
                        case "Opacity":
                            this.f39588b = C10600d.m41940f(abstractC10890c, c5732i, false);
                            break;
                        case "Direction":
                            this.f39589c = C10600d.m41940f(abstractC10890c, c5732i, false);
                            break;
                        case "Shadow Color":
                            this.f39587a = C10600d.m41937c(abstractC10890c, c5732i);
                            break;
                        case "Softness":
                            this.f39591e = C10600d.m41939e(abstractC10890c, c5732i);
                            break;
                        default:
                            abstractC10890c.mo43025w();
                            break;
                    }
                } else {
                    abstractC10890c.mo43024u();
                    abstractC10890c.mo43025w();
                }
            } else {
                strMo43020n = abstractC10890c.mo43020n();
            }
        }
        abstractC10890c.mo43014e();
    }

    /* JADX INFO: renamed from: b */
    public C10612j m41965b(AbstractC10890c abstractC10890c, C5732i c5732i) {
        C8635b c8635b;
        C8635b c8635b2;
        C8635b c8635b3;
        C8635b c8635b4;
        while (abstractC10890c.mo43015f()) {
            if (abstractC10890c.mo43023s(f39585f) != 0) {
                abstractC10890c.mo43024u();
                abstractC10890c.mo43025w();
            } else {
                abstractC10890c.mo43011b();
                while (abstractC10890c.mo43015f()) {
                    m41964a(abstractC10890c, c5732i);
                }
                abstractC10890c.mo43013d();
            }
        }
        C8634a c8634a = this.f39587a;
        if (c8634a == null || (c8635b = this.f39588b) == null || (c8635b2 = this.f39589c) == null || (c8635b3 = this.f39590d) == null || (c8635b4 = this.f39591e) == null) {
            return null;
        }
        return new C10612j(c8634a, c8635b, c8635b2, c8635b3, c8635b4);
    }
}
