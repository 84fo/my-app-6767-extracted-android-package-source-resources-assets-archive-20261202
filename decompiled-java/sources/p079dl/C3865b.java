package p079dl;

import java.net.CookiePolicy;

/* JADX INFO: renamed from: dl.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3865b implements InterfaceC3864a {

    /* JADX INFO: renamed from: b */
    public static final Object f16225b = new Object();

    /* JADX INFO: renamed from: a */
    public C3873j f16226a;

    @Override // p079dl.InterfaceC3864a
    public C3873j getInstance() {
        C3873j c3873j;
        synchronized (f16225b) {
            try {
                if (this.f16226a == null) {
                    this.f16226a = new C3873j(CookiePolicy.ACCEPT_ALL);
                }
                c3873j = this.f16226a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c3873j;
    }
}
