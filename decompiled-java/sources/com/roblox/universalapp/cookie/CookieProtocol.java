package com.roblox.universalapp.cookie;

import android.os.Handler;
import android.os.Looper;
import android.webkit.ValueCallback;
import androidx.annotation.Keep;
import com.roblox.universalapp.cookie.CookieProtocol;
import p016an.C0214b;
import p079dl.C3868e;
import p079dl.C3873j;
import p340ok.C9721q;

/* JADX INFO: loaded from: classes2.dex */
public class CookieProtocol {

    public static class OnSetCookieHandlerImpl implements JNICookieProtocol.OnSetCookieHandler {
        private static final String TAG = "OnSetCookieHandlerImpl";

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m16505b(String str, Boolean bool) {
            if (bool.booleanValue()) {
                C9721q.m38948h(TAG, "Updated WebViewCookieHandler with Cookies from URL " + str);
                return;
            }
            C9721q.m38945e(TAG, "Failed to update WebViewCookieHandler with Cookies from URL " + str);
        }

        @Override // com.roblox.universalapp.cookie.JNICookieProtocol.OnSetCookieHandler
        public void onSetCookie(String[] strArr, final String str) {
            for (final String str2 : strArr) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: om.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str3 = str;
                        C3873j.m19806e().m19814j(str3, str2, new ValueCallback() { // from class: om.a
                            @Override // android.webkit.ValueCallback
                            public final void onReceiveValue(Object obj) {
                                CookieProtocol.OnSetCookieHandlerImpl.m16505b(str3, (Boolean) obj);
                            }
                        }, C3868e.c.ENGINE_PUSH);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: com.roblox.universalapp.cookie.CookieProtocol$a */
    public static class C3172a {

        /* JADX INFO: renamed from: a */
        public static final CookieProtocol f12865a = new CookieProtocol();
    }

    /* JADX INFO: renamed from: a */
    public static CookieProtocol m16503a() {
        return C3172a.f12865a;
    }

    @Keep
    public static void setCookie(String str, String str2) {
        C9721q.m38942b("CookieProtocol", "setCookie() url = " + str + " cookie = " + str2);
        C3873j.m19806e().m19815k(str, str2, C3868e.c.ENGINE_PUSH);
    }

    public CookieProtocol() {
        C0214b.m738a(new OnSetCookieHandlerImpl());
    }
}
