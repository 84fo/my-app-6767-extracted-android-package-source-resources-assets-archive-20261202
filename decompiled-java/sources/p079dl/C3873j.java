package p079dl;

import android.text.TextUtils;
import android.webkit.ValueCallback;
import bi.C1336h;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mv.C8411n;
import mv.C8423z;
import mv.InterfaceC8412o;
import p340ok.C9721q;

/* JADX INFO: renamed from: dl.j */
/* JADX INFO: loaded from: classes2.dex */
public class C3873j extends CookieManager implements InterfaceC8412o {

    /* JADX INFO: renamed from: c */
    public android.webkit.CookieManager f16279c;

    public C3873j(CookiePolicy cookiePolicy) {
        super(null, cookiePolicy);
        if (C1336h.m7066a().mo7215V1()) {
            C3868e.m19765m();
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m19805c(android.webkit.CookieManager cookieManager, String str, ValueCallback valueCallback, Boolean bool) {
        if (bool.booleanValue()) {
            cookieManager.flush();
            C9721q.m38948h("rbx.platform", "Flushed WebViewCookieHandler with Cookies from URL " + str);
        } else {
            C9721q.m38945e("rbx.platform", "Failed to Flush WebViewCookieHandler with Cookies from URL " + str);
        }
        valueCallback.onReceiveValue(bool);
    }

    /* JADX INFO: renamed from: e */
    public static C3873j m19806e() {
        return C3874k.m19816a().getInstance();
    }

    @Override // mv.InterfaceC8412o
    /* JADX INFO: renamed from: a */
    public void mo19807a(C8423z c8423z, List<C8411n> list) {
        C9721q.m38942b("rbx.platform", "WebViewCookieHandler.saveFromResponse() " + list.toString());
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        Iterator<C8411n> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toString());
        }
        map.put("Set-Cookie", arrayList);
        put(c8423z.m34610u(), map);
    }

    @Override // mv.InterfaceC8412o
    /* JADX INFO: renamed from: b */
    public List<C8411n> mo19808b(C8423z c8423z) {
        ArrayList arrayList = new ArrayList();
        Iterator<List<String>> it = get(c8423z.m34610u(), new HashMap()).values().iterator();
        while (it.hasNext()) {
            Iterator<String> it2 = it.next().iterator();
            while (it2.hasNext()) {
                for (String str : it2.next().split(";")) {
                    C8411n c8411nM34529f = C8411n.m34529f(c8423z, str);
                    if (c8411nM34529f != null) {
                        arrayList.add(c8411nM34529f);
                    }
                }
            }
        }
        C9721q.m38942b("rbx.platform", "WebViewCookieHandler.loadForRequest() " + arrayList.toString());
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public String mo19809d(String str) {
        return C1336h.m7066a().mo7215V1() ? C3868e.m19758d() : m19810f().getCookie(str);
    }

    /* JADX INFO: renamed from: f */
    public final android.webkit.CookieManager m19810f() {
        if (this.f16279c == null) {
            this.f16279c = android.webkit.CookieManager.getInstance();
        }
        return this.f16279c;
    }

    /* JADX INFO: renamed from: g */
    public void m19811g(String str, String str2) {
        C9721q.m38942b("rbx.platform", "WebViewCookieHandler.removeSecurityCookie() url:" + str2 + " domain:" + str);
        if (C1336h.m7066a().mo7215V1()) {
            C3868e.m19768t();
            return;
        }
        mo19812h(str2, ".ROBLOSECURITY=;expires=Wed, 10 May 2000 23:59:59 GMT;path=/;domain=" + str);
    }

    @Override // java.net.CookieManager, java.net.CookieHandler
    public Map<String, List<String>> get(URI uri, Map<String, List<String>> map) {
        if (uri == null || map == null) {
            return null;
        }
        C9721q.m38942b("rbx.platform", "WebViewCookieHandler.get() " + map.toString());
        String string = uri.toString();
        HashMap map2 = new HashMap();
        String strMo19809d = mo19809d(string);
        if (!TextUtils.isEmpty(strMo19809d)) {
            map2.put("Cookie", Collections.singletonList(strMo19809d));
        }
        return map2;
    }

    /* JADX INFO: renamed from: h */
    public void mo19812h(String str, String str2) {
        m19815k(str, str2, C3868e.c.UNKNOWN);
    }

    /* JADX INFO: renamed from: i */
    public void mo19813i(String str, String str2, ValueCallback<Boolean> valueCallback) {
        m19814j(str, str2, valueCallback, C3868e.c.UNKNOWN);
    }

    /* JADX INFO: renamed from: j */
    public void m19814j(final String str, String str2, final ValueCallback<Boolean> valueCallback, C3868e.c cVar) {
        if (C1336h.m7066a().mo7215V1()) {
            C3868e.m19772y(str2, cVar);
            valueCallback.onReceiveValue(Boolean.TRUE);
        } else {
            final android.webkit.CookieManager cookieManagerM19810f = m19810f();
            cookieManagerM19810f.setCookie(str, str2, new ValueCallback() { // from class: dl.i
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    C3873j.m19805c(cookieManagerM19810f, str, valueCallback, (Boolean) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: k */
    public void m19815k(String str, String str2, C3868e.c cVar) {
        if (C1336h.m7066a().mo7215V1()) {
            C3868e.m19772y(str2, cVar);
        } else {
            m19810f().setCookie(str, str2);
        }
    }

    @Override // java.net.CookieManager, java.net.CookieHandler
    public void put(URI uri, Map<String, List<String>> map) {
        if (uri == null || map == null) {
            return;
        }
        C9721q.m38942b("rbx.platform", "WebViewCookieHandler.put() " + map.toString());
        String host = uri.getHost();
        for (String str : map.keySet()) {
            if (str != null && (str.equalsIgnoreCase("Set-Cookie2") || str.equalsIgnoreCase("Set-Cookie"))) {
                Iterator<String> it = map.get(str).iterator();
                while (it.hasNext()) {
                    m19815k(host, it.next(), C3868e.c.OKHTTP_RESPONSE);
                }
            }
        }
    }
}
