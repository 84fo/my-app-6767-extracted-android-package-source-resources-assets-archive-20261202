package p294mi;

import java.net.CookiePolicy;
import p079dl.C3873j;
import p079dl.InterfaceC3864a;

/* JADX INFO: renamed from: mi.t */
/* JADX INFO: loaded from: classes2.dex */
public class C8085t implements InterfaceC3864a {

    /* JADX INFO: renamed from: b */
    public static final Object f30275b = new Object();

    /* JADX INFO: renamed from: a */
    public C8084s f30276a;

    @Override // p079dl.InterfaceC3864a
    public C3873j getInstance() {
        C8084s c8084s;
        synchronized (f30275b) {
            try {
                if (this.f30276a == null) {
                    this.f30276a = new C8084s(CookiePolicy.ACCEPT_ALL);
                }
                c8084s = this.f30276a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c8084s;
    }
}
