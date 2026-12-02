package p340ok;

import android.content.Context;
import android.os.AsyncTask;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import p311nk.C8770c;
import pe.C9995e0;

/* JADX INFO: renamed from: ok.c */
/* JADX INFO: loaded from: classes2.dex */
public class C9704c implements AsyncTaskC9700a.a {

    /* JADX INFO: renamed from: b */
    public static String f36513b;

    /* JADX INFO: renamed from: c */
    public static C9995e0<String> f36514c = C9995e0.m40010H();

    /* JADX INFO: renamed from: a */
    public boolean f36515a = false;

    /* JADX INFO: renamed from: ok.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C9704c f36516a = new C9704c();
    }

    /* JADX INFO: renamed from: d */
    public static String m38900d() {
        String str;
        if (!C1336h.m7066a().mo7080B5()) {
            return f36513b;
        }
        if (!C8770c.m36077c().m36090n() && (str = f36513b) != null) {
            return str;
        }
        f36513b = null;
        return BuildConfig.FLAVOR;
    }

    /* JADX INFO: renamed from: g */
    public static C9704c m38901g() {
        return a.f36516a;
    }

    @Override // p340ok.AsyncTaskC9700a.a
    /* JADX INFO: renamed from: a */
    public void mo27892a(String str) {
        f36513b = str;
    }

    /* JADX INFO: renamed from: c */
    public void m38902c() {
        f36513b = null;
        this.f36515a = false;
    }

    /* JADX INFO: renamed from: e */
    public void m38903e(Context context) {
        m38904f(context, null);
    }

    /* JADX INFO: renamed from: f */
    public void m38904f(Context context, final AsyncTaskC9700a.a aVar) {
        if (C1336h.m7066a().mo7080B5() && C8770c.m36077c().m36090n()) {
            return;
        }
        if (!this.f36515a) {
            this.f36515a = true;
            new AsyncTaskC9700a(context, new AsyncTaskC9700a.a() { // from class: ok.b
                @Override // p340ok.AsyncTaskC9700a.a
                /* JADX INFO: renamed from: a */
                public final void mo27892a(String str) {
                    this.f36511a.m38905h(aVar, str);
                }
            }).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        } else if (aVar != null) {
            aVar.mo27892a(f36513b);
        }
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ void m38905h(AsyncTaskC9700a.a aVar, String str) {
        mo27892a(str);
        if (aVar != null) {
            aVar.mo27892a(str);
        }
    }
}
