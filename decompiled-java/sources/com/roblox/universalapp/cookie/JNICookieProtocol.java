package com.roblox.universalapp.cookie;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes2.dex */
public class JNICookieProtocol {

    @Keep
    public interface OnSetCookieHandler {
        void onSetCookie(String[] strArr, String str);
    }

    /* JADX INFO: renamed from: com.roblox.universalapp.cookie.JNICookieProtocol$a */
    public static class C3173a {

        /* JADX INFO: renamed from: a */
        public static final JNICookieProtocol f12866a = new JNICookieProtocol();
    }

    /* JADX INFO: renamed from: a */
    public static JNICookieProtocol m16507a() {
        return C3173a.f12866a;
    }

    public native void updateOnSetCookieHandler(OnSetCookieHandler onSetCookieHandler);
}
