package al;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: al.d */
/* JADX INFO: loaded from: classes2.dex */
public class C0204d extends WebView {

    /* JADX INFO: renamed from: a */
    public b f620a;

    /* JADX INFO: renamed from: b */
    public Handler f621b;

    /* JADX INFO: renamed from: c */
    public HashMap<String, C0202b> f622c;

    /* JADX INFO: renamed from: al.d$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f623a;

        public a(String str) {
            this.f623a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0204d.this.evaluateJavascript(this.f623a, null);
        }
    }

    /* JADX INFO: renamed from: al.d$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo682a(String str, String str2);
    }

    /* JADX INFO: renamed from: al.d$c */
    public class c {

        /* JADX INFO: renamed from: al.d$c$a */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ String f626a;

            public a(String str) {
                this.f626a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0204d.this.mo679e(this.f626a);
            }
        }

        @JavascriptInterface
        public void executeRoblox(String str) {
            C0204d.this.f621b.post(new a(str));
        }

        public c() {
        }
    }

    /* JADX INFO: renamed from: al.d$d */
    public static class d extends AbstractC0201a {

        /* JADX INFO: renamed from: e */
        public WeakReference<C0204d> f628e;

        public d(WeakReference<C0204d> weakReference) {
            this.f628e = weakReference;
        }

        @Override // al.AbstractC0201a
        /* JADX INFO: renamed from: a */
        public void mo660a(boolean z10, JSONObject jSONObject) {
            this.f628e.get().m677c(m661b(), z10, jSONObject);
        }

        @Override // al.AbstractC0201a
        /* JADX INFO: renamed from: c */
        public Context mo662c() {
            return this.f628e.get().getContext();
        }
    }

    public C0204d(Context context) {
        super(context);
        this.f622c = new HashMap<>();
        mo678d(context);
    }

    /* JADX INFO: renamed from: a */
    public void mo675a() {
        stopLoading();
        removeJavascriptInterface("__globalRobloxAndroidBridge__");
        this.f621b.removeCallbacksAndMessages(null);
        setWebViewClient(null);
        setWebChromeClient(null);
        this.f622c.clear();
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this);
        }
        destroy();
    }

    /* JADX INFO: renamed from: b */
    public void mo676b(String str) {
        if (this.f621b.getLooper().getThread() == Thread.currentThread()) {
            evaluateJavascript(str, null);
        } else {
            this.f621b.post(new a(str));
        }
    }

    /* JADX INFO: renamed from: c */
    public void m677c(String str, boolean z10, JSONObject jSONObject) {
        mo676b(String.format("if (window.Roblox.Hybrid && window.Roblox.Hybrid.Bridge.nativeCallback && typeof window.Roblox.Hybrid.Bridge.nativeCallback === \"function\") { window.Roblox.Hybrid.Bridge.nativeCallback('%s', %s, %s); }", str, z10 ? "true" : "false", jSONObject != null ? jSONObject.toString() : "{}"));
    }

    /* JADX INFO: renamed from: d */
    public void mo678d(Context context) {
        this.f621b = new Handler(getContext().getMainLooper());
        mo681g(context);
        addJavascriptInterface(new c(), "__globalRobloxAndroidBridge__");
    }

    /* JADX INFO: renamed from: e */
    public void mo679e(String str) {
        try {
            d dVar = new d(new WeakReference(this));
            JSONObject jSONObject = new JSONObject(str);
            dVar.m668i(jSONObject.getString("moduleID"));
            dVar.m667h(jSONObject.getString("functionName"));
            dVar.m669j(jSONObject.getJSONObject("params"));
            dVar.m666g(jSONObject.optString("callbackID"));
            b bVar = this.f620a;
            if (bVar != null) {
                bVar.mo682a(dVar.m664e(), dVar.m663d());
            }
            C0202b c0202b = this.f622c.get(dVar.m664e());
            if (c0202b != null) {
                c0202b.mo670a(dVar);
                return;
            }
            Log.e("rbx.hybrid", "Couldn't find module with ID: " + dVar.m664e());
        } catch (JSONException e10) {
            Log.e("rbx.hybrid", "There was an error parsing the JSON command: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: f */
    public void m680f(C0202b c0202b) {
        this.f622c.put(c0202b.m671b(), c0202b);
    }

    /* JADX INFO: renamed from: g */
    public void mo681g(Context context) {
    }

    public void setCommandListener(b bVar) {
        this.f620a = bVar;
    }
}
