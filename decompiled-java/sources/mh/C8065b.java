package mh;

import p519w1.C12402g;

/* JADX INFO: renamed from: mh.b */
/* JADX INFO: loaded from: classes2.dex */
public class C8065b {

    /* JADX INFO: renamed from: d */
    public static C8065b f30217d;

    /* JADX INFO: renamed from: b */
    public int f30219b;

    /* JADX INFO: renamed from: c */
    public Object f30220c = new Object();

    /* JADX INFO: renamed from: a */
    public C12402g<C8064a> f30218a = new C12402g<>();

    /* JADX INFO: renamed from: b */
    public static C8065b m32853b() {
        if (f30217d == null) {
            synchronized (C8065b.class) {
                try {
                    if (f30217d == null) {
                        f30217d = new C8065b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f30217d;
    }

    /* JADX INFO: renamed from: a */
    public void m32854a() {
        this.f30218a.m47878a();
        this.f30219b = 0;
    }

    /* JADX INFO: renamed from: c */
    public int m32855c() {
        return this.f30219b;
    }

    /* JADX INFO: renamed from: d */
    public C8064a m32856d(long j10) {
        return this.f30218a.m47881e(j10);
    }

    /* JADX INFO: renamed from: e */
    public void m32857e(C8064a c8064a) {
        synchronized (this.f30220c) {
            try {
                C8064a c8064aM47881e = this.f30218a.m47881e(c8064a.m32845b());
                if (c8064aM47881e != null) {
                    c8064aM47881e.m32852i(c8064a);
                } else {
                    this.f30218a.m47884k(c8064a.m32845b(), c8064a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
