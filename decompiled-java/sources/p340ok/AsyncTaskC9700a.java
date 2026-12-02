package p340ok;

import android.content.Context;
import android.os.AsyncTask;
import com.github.luben.zstd.BuildConfig;
import java.io.IOException;
import p242k9.C7048g;
import p242k9.C7050h;
import p412r8.C10634a;

/* JADX INFO: renamed from: ok.a */
/* JADX INFO: loaded from: classes2.dex */
public class AsyncTaskC9700a extends AsyncTask<Void, Void, String> {

    /* JADX INFO: renamed from: a */
    public Context f36509a;

    /* JADX INFO: renamed from: b */
    public a f36510b;

    /* JADX INFO: renamed from: ok.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo27892a(String str);
    }

    public AsyncTaskC9700a(Context context, a aVar) {
        this.f36509a = context;
        this.f36510b = aVar;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Void... voidArr) {
        C10634a.a aVarM42008a;
        String strM42015a;
        try {
            aVarM42008a = C10634a.m42008a(this.f36509a);
        } catch (IOException | C7048g | C7050h unused) {
            aVarM42008a = null;
        }
        if (aVarM42008a != null) {
            strM42015a = aVarM42008a.m42016b() ? "00000000-0000-0000-0000-000000000000" : aVarM42008a.m42015a();
        } else {
            strM42015a = BuildConfig.FLAVOR;
        }
        C9721q.m38948h("AdvertisingIdAsyncTask", "advertisingId:" + strM42015a);
        return strM42015a;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        this.f36510b.mo27892a(str);
    }
}
