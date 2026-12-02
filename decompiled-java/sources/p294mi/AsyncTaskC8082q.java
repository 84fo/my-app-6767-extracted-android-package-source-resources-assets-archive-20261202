package p294mi;

import android.os.AsyncTask;
import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: mi.q */
/* JADX INFO: loaded from: classes2.dex */
public class AsyncTaskC8082q extends AsyncTask<Void, Void, C8075j> {

    /* JADX INFO: renamed from: a */
    public C8075j f30260a;

    /* JADX INFO: renamed from: b */
    public String f30261b;

    /* JADX INFO: renamed from: c */
    public String f30262c;

    /* JADX INFO: renamed from: d */
    public C8068c.a[] f30263d;

    /* JADX INFO: renamed from: e */
    public String f30264e;

    /* JADX INFO: renamed from: f */
    public InterfaceC8078m f30265f;

    /* JADX INFO: renamed from: g */
    public int f30266g;

    /* JADX INFO: renamed from: h */
    public int f30267h;

    public AsyncTaskC8082q(String str, String str2, C8068c.a[] aVarArr, InterfaceC8078m interfaceC8078m) {
        this(str, str2, aVarArr, interfaceC8078m, null);
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C8075j doInBackground(Void... voidArr) {
        C8075j c8075jM32880l = C8068c.m32880l(this.f30261b, this.f30262c, this.f30263d, this.f30264e, this.f30266g, this.f30267h);
        this.f30260a = c8075jM32880l;
        return c8075jM32880l;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(C8075j c8075j) {
        super.onPostExecute(c8075j);
        InterfaceC8078m interfaceC8078m = this.f30265f;
        if (interfaceC8078m != null) {
            interfaceC8078m.mo7044a(this.f30260a);
        }
    }

    public AsyncTaskC8082q(String str, String str2, C8068c.a[] aVarArr, InterfaceC8078m interfaceC8078m, String str3) {
        this(str, str2, aVarArr, interfaceC8078m, str3, -1, -1);
    }

    public AsyncTaskC8082q(String str, String str2, C8068c.a[] aVarArr, InterfaceC8078m interfaceC8078m, String str3, int i10, int i11) {
        this.f30266g = -1;
        this.f30267h = -1;
        this.f30265f = interfaceC8078m;
        this.f30261b = str;
        this.f30262c = str2;
        this.f30263d = aVarArr;
        this.f30264e = str3;
        if (str2 == null) {
            this.f30262c = BuildConfig.FLAVOR;
        }
        this.f30266g = i10;
        this.f30267h = i11;
    }
}
