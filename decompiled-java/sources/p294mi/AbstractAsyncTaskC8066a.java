package p294mi;

import android.os.AsyncTask;
import androidx.annotation.NonNull;
import p340ok.C9721q;
import p364pi.C10054c;
import p364pi.InterfaceC10055d;

/* JADX INFO: renamed from: mi.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractAsyncTaskC8066a extends AsyncTask<Void, Void, C8075j> {

    /* JADX INFO: renamed from: a */
    public C8075j f30221a;

    /* JADX INFO: renamed from: b */
    public String f30222b;

    /* JADX INFO: renamed from: c */
    public C8068c.a[] f30223c;

    /* JADX INFO: renamed from: d */
    public InterfaceC8077l f30224d;

    /* JADX INFO: renamed from: e */
    public String f30225e = null;

    /* JADX INFO: renamed from: f */
    public String f30226f = null;

    /* JADX INFO: renamed from: g */
    public InterfaceC10055d<C8075j> f30227g;

    public AbstractAsyncTaskC8066a(String str, InterfaceC8077l interfaceC8077l, C8068c.a[] aVarArr) {
        this.f30224d = interfaceC8077l;
        this.f30222b = str;
        this.f30223c = aVarArr;
        m32864g(new C10054c());
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C8075j doInBackground(Void... voidArr) {
        this.f30221a = C8068c.m32878j(this.f30222b, this.f30225e, this.f30223c, this.f30226f);
        do {
            InterfaceC10055d<C8075j> interfaceC10055d = this.f30227g;
            if (interfaceC10055d == null || !interfaceC10055d.mo36076e(this.f30221a) || !this.f30227g.mo40139c()) {
                return this.f30221a;
            }
            if (this.f30227g.mo40140d() > 0) {
                try {
                    Thread.sleep(this.f30227g.mo40140d());
                } catch (InterruptedException e10) {
                    C9721q.m38948h("rbx.httprequest", "Thread sleep error: " + e10.getMessage());
                }
            }
            this.f30221a = C8068c.m32878j(this.f30222b, this.f30225e, this.f30223c, this.f30226f);
            this.f30227g.mo40138b();
            m32863f();
        } while (!m32860c());
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void m32859b() {
        executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    /* JADX INFO: renamed from: c */
    public boolean m32860c() {
        return isCancelled();
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(C8075j c8075j) {
        super.onPostExecute(c8075j);
        InterfaceC8077l interfaceC8077l = this.f30224d;
        if (interfaceC8077l != null) {
            interfaceC8077l.mo15443b(this.f30221a);
        }
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onProgressUpdate(Void... voidArr) {
        super.onProgressUpdate(voidArr);
        InterfaceC8077l interfaceC8077l = this.f30224d;
        if (interfaceC8077l != null) {
            interfaceC8077l.mo15442a(this.f30221a);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m32863f() {
        publishProgress(new Void[0]);
    }

    /* JADX INFO: renamed from: g */
    public void m32864g(@NonNull InterfaceC10055d<C8075j> interfaceC10055d) {
        this.f30227g = interfaceC10055d;
    }
}
