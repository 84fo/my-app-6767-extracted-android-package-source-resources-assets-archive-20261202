package p133fh;

import android.os.Handler;
import bm.C1345a;
import com.github.luben.zstd.BuildConfig;
import com.roblox.engine.jni.memstorage.Callback;
import com.roblox.engine.jni.memstorage.Connection;
import com.roblox.engine.jni.memstorage.MemStorage;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Title;
import org.json.JSONException;
import org.json.JSONObject;
import p104eh.C4271u0;
import p340ok.C9721q;

/* JADX INFO: renamed from: fh.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5218b {

    /* JADX INFO: renamed from: a */
    public final String f20700a = "rbx.browserservice";

    /* JADX INFO: renamed from: b */
    public Handler f20701b;

    /* JADX INFO: renamed from: c */
    public d f20702c;

    /* JADX INFO: renamed from: d */
    public Connection f20703d;

    /* JADX INFO: renamed from: e */
    public Connection f20704e;

    /* JADX INFO: renamed from: f */
    public Connection f20705f;

    /* JADX INFO: renamed from: fh.b$a */
    public class a implements Callback {

        /* JADX INFO: renamed from: fh.b$a$a, reason: collision with other inner class name */
        public class RunnableC14080a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C1345a f20707a;

            public RunnableC14080a(C1345a c1345a) {
                this.f20707a = c1345a;
            }

            @Override // java.lang.Runnable
            public void run() {
                C5218b.this.f20702c.mo15112d(this.f20707a);
            }
        }

        public a() {
        }

        @Override // com.roblox.engine.jni.memstorage.Callback
        public void onItemSet(String str) {
            C9721q.m38942b("rbx.browserservice", "BrowserService.OpenBrowserWindow : " + str);
            C4271u0.m20976w(C4271u0.b.BROWSER_SERVICE_BRIDGE, str);
            C5218b.this.m24233d(new RunnableC14080a(new C1345a(str)));
        }
    }

    /* JADX INFO: renamed from: fh.b$b */
    public class b implements Callback {

        /* JADX INFO: renamed from: fh.b$b$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C5218b.this.f20702c.mo15113e();
            }
        }

        public b() {
        }

        @Override // com.roblox.engine.jni.memstorage.Callback
        public void onItemSet(String str) {
            C9721q.m38942b("rbx.browserservice", "BrowserService.CloseBrowserWindow");
            C5218b.this.m24233d(new a());
        }
    }

    /* JADX INFO: renamed from: fh.b$c */
    public class c implements Callback {

        /* JADX INFO: renamed from: fh.b$c$a */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C1345a f20712a;

            public a(C1345a c1345a) {
                this.f20712a = c1345a;
            }

            @Override // java.lang.Runnable
            public void run() {
                C5218b.this.f20702c.mo15112d(this.f20712a);
            }
        }

        /* JADX INFO: renamed from: fh.b$c$b */
        public class b implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C1345a f20714a;

            public b(C1345a c1345a) {
                this.f20714a = c1345a;
            }

            @Override // java.lang.Runnable
            public void run() {
                C5218b.this.f20702c.mo15116g(this.f20714a);
            }
        }

        public c() {
        }

        @Override // com.roblox.engine.jni.memstorage.Callback
        public void onItemSet(String str) {
            C9721q.m38942b("rbx.browserservice", "BrowserService.SendCommand : " + str);
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("command");
                if (string.equals("open")) {
                    String string2 = jSONObject.getString("url");
                    C4271u0.m20976w(C4271u0.b.BROWSER_SERVICE_BRIDGE, string2);
                    C5218b.this.m24233d(new a(new C1345a(string2, jSONObject.optString(Title.type, BuildConfig.FLAVOR), Boolean.valueOf(jSONObject.optBoolean("visible", true)), Boolean.valueOf(jSONObject.optBoolean("modal", false)), Boolean.valueOf(jSONObject.optBoolean("backNavigationDisabled", false)), Boolean.valueOf(jSONObject.optBoolean("showDomainAsTitle", false)))));
                } else {
                    if (string.equals("config")) {
                        C5218b.this.m24233d(new b(new C1345a(null, jSONObject.has(Title.type) ? jSONObject.optString(Title.type) : null, jSONObject.has("visible") ? Boolean.valueOf(jSONObject.optBoolean("visible")) : null, null, jSONObject.has("backNavigationDisabled") ? Boolean.valueOf(jSONObject.optBoolean("backNavigationDisabled")) : null, Boolean.FALSE)));
                        return;
                    }
                    C9721q.m38945e("rbx.browserservice", "ERROR, Command is not supported, BrowserService.SendCommand : " + str);
                }
            } catch (JSONException unused) {
                C9721q.m38945e("rbx.browserservice", "ERROR, BrowserService.SendCommand : " + str);
            }
        }
    }

    /* JADX INFO: renamed from: fh.b$d */
    public interface d {
        /* JADX INFO: renamed from: d */
        void mo15112d(C1345a c1345a);

        /* JADX INFO: renamed from: e */
        void mo15113e();

        /* JADX INFO: renamed from: g */
        void mo15116g(C1345a c1345a);
    }

    public C5218b(d dVar, Handler handler) {
        this.f20702c = dVar;
        this.f20701b = handler;
    }

    /* JADX INFO: renamed from: c */
    public void m24232c() {
        this.f20703d = MemStorage.bind("BrowserService.OpenBrowserWindow", new a());
        this.f20704e = MemStorage.bind("BrowserService.CloseBrowserWindow", new b());
        this.f20705f = MemStorage.bind("BrowserService.SendCommand", new c());
    }

    /* JADX INFO: renamed from: d */
    public final void m24233d(Runnable runnable) {
        this.f20701b.post(runnable);
    }

    /* JADX INFO: renamed from: e */
    public void m24234e() {
        Connection connection = this.f20703d;
        if (connection != null) {
            connection.disconnect();
        }
        Connection connection2 = this.f20704e;
        if (connection2 != null) {
            connection2.disconnect();
        }
        Connection connection3 = this.f20705f;
        if (connection3 != null) {
            connection3.disconnect();
        }
    }
}
