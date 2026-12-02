package com.roblox.protocols.webview;

import android.util.Log;
import androidx.annotation.NonNull;
import bm.InterfaceC1346b;
import com.roblox.universalapp.messagebus.Callback;
import com.roblox.universalapp.messagebus.Connection;
import com.roblox.universalapp.messagebus.MessageBus;
import com.roblox.universalapp.messagebus.RequestHandler;
import com.roblox.universalapp.messagebus.Response;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class WebViewProtocol {

    /* JADX INFO: renamed from: a */
    public String f12804a = "WebViewProtocol";

    /* JADX INFO: renamed from: b */
    @NonNull
    public final InterfaceC1346b f12805b;

    /* JADX INFO: renamed from: c */
    public Connection f12806c;

    /* JADX INFO: renamed from: d */
    public Connection f12807d;

    /* JADX INFO: renamed from: e */
    public Connection f12808e;

    /* JADX INFO: renamed from: com.roblox.protocols.webview.WebViewProtocol$a */
    public class C3156a implements RequestHandler {
        public C3156a() {
        }

        @Override // com.roblox.universalapp.messagebus.RequestHandler
        public Response run(JSONObject jSONObject) {
            Response response = new Response();
            JSONObject jSONObject2 = new JSONObject();
            response.params = jSONObject2;
            try {
                jSONObject2.put(WebViewProtocol.getAvailableKey(), true);
                return response;
            } catch (JSONException unused) {
                Log.e(WebViewProtocol.this.f12804a, "Failed to write Availability to JSON");
                return response;
            }
        }
    }

    /* JADX INFO: renamed from: com.roblox.protocols.webview.WebViewProtocol$b */
    public class C3157b implements Callback {
        public C3157b() {
        }

        @Override // com.roblox.universalapp.messagebus.Callback
        public void run(JSONObject jSONObject) {
            String strM16438r = WebViewProtocol.this.m16438r(jSONObject, WebViewProtocol.getUrlKey());
            if (strM16438r == null) {
                Log.e(WebViewProtocol.this.f12804a, "Attempted to open WebView window with no URL");
                return;
            }
            String strM16438r2 = WebViewProtocol.this.m16438r(jSONObject, WebViewProtocol.getTitleKey());
            JSONObject jSONObjectM16437q = WebViewProtocol.this.m16437q(jSONObject, WebViewProtocol.getSearchParamsKey());
            WebViewProtocol.this.f12805b.mo7475a(strM16438r, strM16438r2, jSONObjectM16437q != null ? WebViewProtocol.this.m16438r(jSONObjectM16437q, WebViewProtocol.getSearchTypeKey()) : null, WebViewProtocol.this.m16436p(jSONObject, WebViewProtocol.getIsVisibleKey()), WebViewProtocol.this.m16438r(jSONObject, WebViewProtocol.getWindowTypeKey()), WebViewProtocol.this.m16436p(jSONObject, WebViewProtocol.getShowDomainAsTitleKey()), WebViewProtocol.this.m16436p(jSONObject, WebViewProtocol.getBackButtonVisibleKey()), WebViewProtocol.this.m16436p(jSONObject, WebViewProtocol.getHideHeaderKey()));
        }
    }

    /* JADX INFO: renamed from: com.roblox.protocols.webview.WebViewProtocol$c */
    public class C3158c implements Callback {
        public C3158c() {
        }

        @Override // com.roblox.universalapp.messagebus.Callback
        public void run(JSONObject jSONObject) {
            String strM16438r = WebViewProtocol.this.m16438r(jSONObject, WebViewProtocol.getUrlKey());
            String strM16438r2 = WebViewProtocol.this.m16438r(jSONObject, WebViewProtocol.getTitleKey());
            JSONObject jSONObjectM16437q = WebViewProtocol.this.m16437q(jSONObject, WebViewProtocol.getSearchParamsKey());
            WebViewProtocol.this.f12805b.mo7476b(strM16438r, strM16438r2, jSONObjectM16437q != null ? WebViewProtocol.this.m16438r(jSONObjectM16437q, WebViewProtocol.getSearchTypeKey()) : null, WebViewProtocol.this.m16436p(jSONObject, WebViewProtocol.getIsVisibleKey()), WebViewProtocol.this.m16438r(jSONObject, WebViewProtocol.getWindowTypeKey()), WebViewProtocol.this.m16436p(jSONObject, WebViewProtocol.getShowDomainAsTitleKey()));
        }
    }

    /* JADX INFO: renamed from: com.roblox.protocols.webview.WebViewProtocol$d */
    public class C3159d implements Callback {
        public C3159d() {
        }

        @Override // com.roblox.universalapp.messagebus.Callback
        public void run(JSONObject jSONObject) {
            WebViewProtocol.this.f12805b.mo7477c();
        }
    }

    public WebViewProtocol(@NonNull C3160a.d dVar) {
        this.f12805b = new C3160a(dVar);
        MessageBus.getInstance().setRequestHandler(getProtocolName(), getIsAvailableId(), new C3156a());
        this.f12806c = MessageBus.getInstance().subscribe(MessageBus.getMessageId(getProtocolName(), getOpenWindowId()), new C3157b());
        this.f12807d = MessageBus.getInstance().subscribe(MessageBus.getMessageId(getProtocolName(), getMutateWindowId()), new C3158c());
        this.f12808e = MessageBus.getInstance().subscribe(MessageBus.getMessageId(getProtocolName(), getCloseWindowId()), new C3159d());
        initializeAndroidWebViewProtocol();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native String getAvailableKey();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String getBackButtonVisibleKey();

    private static native String getCloseWindowId();

    private static native String getHandleWindowCloseId();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String getHideHeaderKey();

    private static native String getIsAvailableId();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String getIsVisibleKey();

    private static native String getMutateWindowId();

    private static native String getOpenWindowId();

    private static native String getProtocolName();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String getSearchParamsKey();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String getSearchTypeKey();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String getShowDomainAsTitleKey();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String getTitleKey();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String getUrlKey();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String getWindowTypeKey();

    private static native void initializeAndroidWebViewProtocol();

    public static native void signalJavascriptCallback(String str);

    /* JADX INFO: renamed from: p */
    public final Boolean m16436p(JSONObject jSONObject, String str) {
        try {
            if (jSONObject.has(str)) {
                return Boolean.valueOf(jSONObject.getBoolean(str));
            }
            return null;
        } catch (JSONException unused) {
            Log.e(this.f12804a, String.format("Received \"%s\" that is not a Boolean type", str));
            return null;
        }
    }

    /* JADX INFO: renamed from: q */
    public final JSONObject m16437q(JSONObject jSONObject, String str) {
        try {
            if (jSONObject.has(str)) {
                return jSONObject.getJSONObject(str);
            }
            return null;
        } catch (JSONException unused) {
            Log.e(this.f12804a, String.format("Received \"%s\" that is not a JSON Object type", str));
            return null;
        }
    }

    /* JADX INFO: renamed from: r */
    public final String m16438r(JSONObject jSONObject, String str) {
        try {
            if (jSONObject.has(str)) {
                return jSONObject.getString(str);
            }
            return null;
        } catch (JSONException unused) {
            Log.e(this.f12804a, String.format("Received \"%s\" that is not a String type", str));
            return null;
        }
    }

    /* JADX INFO: renamed from: s */
    public void m16439s(String str) {
        signalJavascriptCallback(str);
    }

    /* JADX INFO: renamed from: t */
    public void m16440t() {
        MessageBus.getInstance().publish(MessageBus.getMessageId(getProtocolName(), getHandleWindowCloseId()), new JSONObject());
    }
}
