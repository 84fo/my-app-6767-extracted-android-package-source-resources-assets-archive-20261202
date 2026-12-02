package p079dl;

import android.webkit.CookieManager;
import bi.C1336h;
import cl.C1670e;
import cl.InterfaceC1668c;
import com.google.mlkit.common.MlKitException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Executors;
import p340ok.C9721q;

/* JADX INFO: renamed from: dl.h */
/* JADX INFO: loaded from: classes2.dex */
public class C3871h {

    /* JADX INFO: renamed from: a */
    public InterfaceC1668c f16267a;

    /* JADX INFO: renamed from: b */
    public volatile String f16268b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f16269c;

    /* JADX INFO: renamed from: d */
    public Set<d> f16270d = new LinkedHashSet();

    /* JADX INFO: renamed from: e */
    public final Runnable f16271e = new a();

    /* JADX INFO: renamed from: dl.h$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = C3871h.this.f16270d.iterator();
            while (it.hasNext()) {
                ((d) it.next()).mo19804a();
            }
        }
    }

    /* JADX INFO: renamed from: dl.h$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f16273a;

        public b(String str) {
            this.f16273a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strM19798i;
            C9721q.m38948h("rbx.platform", "Verifying cookies.");
            if (C1336h.m7066a().mo7215V1()) {
                strM19798i = C3871h.this.m19798i(CookieManager.getInstance().getCookie(this.f16273a));
                if (!C3871h.this.f16269c) {
                    C3871h.this.f16268b = strM19798i;
                    C3871h.this.f16269c = true;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("verifyCookies: recorded initial jar baseline (present=");
                    sb2.append(strM19798i != null);
                    sb2.append("), not notifying.");
                    C9721q.m38948h("rbx.platform", sb2.toString());
                    return;
                }
            } else {
                strM19798i = C3871h.this.m19798i(C3873j.m19806e().mo19809d(this.f16273a));
            }
            if (strM19798i == null || strM19798i.equals(C3871h.this.f16268b)) {
                return;
            }
            C9721q.m38948h("rbx.platform", "WebViewCookieHandler.verifyCookies(): Cookie changed, notifying observers.");
            C3871h.this.f16268b = strM19798i;
            C3871h.this.f16267a.mo9072a().execute(C3871h.this.f16271e);
        }
    }

    /* JADX INFO: renamed from: dl.h$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public static final C3871h f16275a = new C3871h(new C1670e(new ExecutorC3867d(Executors.newSingleThreadScheduledExecutor(), MlKitException.CODE_SCANNER_UNAVAILABLE), new C1670e.a()));
    }

    /* JADX INFO: renamed from: dl.h$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo19804a();
    }

    public C3871h(InterfaceC1668c interfaceC1668c) {
        this.f16267a = interfaceC1668c;
    }

    /* JADX INFO: renamed from: j */
    public static C3871h m19797j() {
        return c.f16275a;
    }

    /* JADX INFO: renamed from: i */
    public final String m19798i(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(".ROBLOSECURITY")) == -1) {
            return null;
        }
        String strSubstring = str.substring(iIndexOf);
        int iIndexOf2 = strSubstring.indexOf(59);
        if (iIndexOf2 == -1) {
            iIndexOf2 = strSubstring.length();
        }
        return strSubstring.substring(0, iIndexOf2);
    }

    /* JADX INFO: renamed from: k */
    public void m19799k(d dVar) {
        C9721q.m38942b("rbx.platform", "WebViewCookieHandler.registerCookieObserver().");
        this.f16270d.add(dVar);
    }

    /* JADX INFO: renamed from: l */
    public void m19800l(String str) {
        this.f16268b = m19798i(str);
        this.f16269c = true;
    }

    /* JADX INFO: renamed from: m */
    public void m19801m(d dVar) {
        C9721q.m38942b("rbx.platform", "WebViewCookieHandler.unregisterCookieObserver().");
        this.f16270d.remove(dVar);
    }

    /* JADX INFO: renamed from: n */
    public void m19802n(String str) {
        if (this.f16270d.size() == 0) {
            return;
        }
        this.f16267a.mo9073b().execute(new b(str));
    }
}
