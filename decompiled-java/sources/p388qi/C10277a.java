package p388qi;

import android.content.Context;
import android.graphics.Bitmap;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import bi.C1336h;
import com.roblox.engine.jni.memstorage.Callback;
import com.roblox.engine.jni.memstorage.Connection;
import com.roblox.engine.jni.memstorage.MemStorage;
import java.util.Iterator;
import java.util.Vector;
import p104eh.C4271u0;
import p340ok.C9721q;

/* JADX INFO: renamed from: qi.a */
/* JADX INFO: loaded from: classes2.dex */
public class C10277a extends C10278b {

    /* JADX INFO: renamed from: e */
    public final String f38853e;

    /* JADX INFO: renamed from: f */
    public Vector<String> f38854f;

    /* JADX INFO: renamed from: g */
    public boolean f38855g;

    /* JADX INFO: renamed from: h */
    public Connection f38856h;

    /* JADX INFO: renamed from: i */
    public b f38857i;

    /* JADX INFO: renamed from: qi.a$a */
    public class a implements Callback {

        /* JADX INFO: renamed from: qi.a$a$a, reason: collision with other inner class name */
        public class RunnableC14209a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ String f38859a;

            public RunnableC14209a(String str) {
                this.f38859a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                C10277a.this.mo676b(this.f38859a);
            }
        }

        public a() {
        }

        @Override // com.roblox.engine.jni.memstorage.Callback
        public void onItemSet(String str) {
            C9721q.m38942b("rbx.browserservice", "BrowserService.ExecuteJavaScript : " + str);
            C10277a.this.m41185o(new RunnableC14209a(str));
        }
    }

    /* JADX INFO: renamed from: qi.a$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo15390a(String str);
    }

    /* JADX INFO: renamed from: qi.a$c */
    public class c extends WebViewClient {

        /* JADX INFO: renamed from: a */
        public WebViewClient f38861a;

        public c(WebViewClient webViewClient) {
            this.f38861a = webViewClient;
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView webView, String str) {
            WebViewClient webViewClient = this.f38861a;
            if (webViewClient != null) {
                webViewClient.onLoadResource(webView, str);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageCommitVisible(WebView webView, String str) {
            WebViewClient webViewClient = this.f38861a;
            if (webViewClient != null) {
                webViewClient.onPageCommitVisible(webView, str);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            C10277a.this.f38855g = true;
            WebViewClient webViewClient = this.f38861a;
            if (webViewClient != null) {
                webViewClient.onPageFinished(webView, str);
            }
            C10277a.this.m41184n();
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            C10277a.this.f38855g = false;
            WebViewClient webViewClient = this.f38861a;
            if (webViewClient != null) {
                webViewClient.onPageStarted(webView, str, bitmap);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            WebViewClient webViewClient = this.f38861a;
            if (webViewClient != null) {
                webViewClient.onReceivedError(webView, webResourceRequest, webResourceError);
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            WebViewClient webViewClient = this.f38861a;
            if (webViewClient != null) {
                return webViewClient.shouldOverrideUrlLoading(webView, webResourceRequest);
            }
            return false;
        }
    }

    public C10277a(Context context, b bVar) {
        super(context);
        this.f38853e = "rbx.browserservice";
        this.f38854f = null;
        this.f38855g = false;
        this.f38857i = bVar;
    }

    @Override // p388qi.C10278b, al.C0204d
    /* JADX INFO: renamed from: a */
    public void mo675a() {
        m41186p();
        Vector<String> vector = this.f38854f;
        if (vector != null) {
            vector.clear();
            this.f38854f = null;
        }
        this.f38856h = null;
        this.f38857i = null;
        super.mo675a();
    }

    @Override // al.C0204d
    /* JADX INFO: renamed from: b */
    public void mo676b(String str) {
        if (this.f38855g) {
            super.mo676b(str);
            return;
        }
        if (this.f38854f == null) {
            this.f38854f = new Vector<>();
        }
        this.f38854f.add(str);
    }

    @Override // al.C0204d
    /* JADX INFO: renamed from: e */
    public void mo679e(String str) {
        b bVar = this.f38857i;
        if (bVar != null) {
            bVar.mo15390a(str);
        } else {
            MemStorage.fire("BrowserService.JavaScriptCallback", str);
        }
    }

    @Override // p388qi.C10278b, al.C0204d
    /* JADX INFO: renamed from: g */
    public void mo681g(Context context) {
    }

    @Override // p388qi.C10278b
    /* JADX INFO: renamed from: h */
    public void mo41181h() {
        C9721q.m38942b("rbx.browserservice", "create -> bindBrowserService");
        m41183m();
    }

    @Override // p388qi.C10278b
    /* JADX INFO: renamed from: i */
    public void mo41182i() {
        if (C1336h.m7066a().mo7209U2()) {
            C4271u0.m20973t();
        }
        if (C1336h.m7066a().mo7175P2()) {
            C9721q.m38942b("rbx.browserservice", "destroy -> destroyWebView");
            mo675a();
        } else {
            C9721q.m38942b("rbx.browserservice", "destroy -> unbindBrowserService");
            m41186p();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m41183m() {
        this.f38856h = MemStorage.bind("BrowserService.ExecuteJavaScript", new a());
    }

    /* JADX INFO: renamed from: n */
    public final void m41184n() {
        Vector<String> vector = this.f38854f;
        if (vector != null) {
            Iterator<String> it = vector.iterator();
            while (it.hasNext()) {
                super.mo676b(it.next());
            }
            this.f38854f.clear();
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m41185o(Runnable runnable) {
        this.f621b.post(runnable);
    }

    /* JADX INFO: renamed from: p */
    public final void m41186p() {
        Connection connection = this.f38856h;
        if (connection != null) {
            connection.disconnect();
        }
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(new c(webViewClient));
    }

    public C10277a(Context context) {
        super(context);
        this.f38853e = "rbx.browserservice";
        this.f38854f = null;
        this.f38855g = false;
    }
}
