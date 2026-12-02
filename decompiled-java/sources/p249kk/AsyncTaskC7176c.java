package p249kk;

import android.os.AsyncTask;
import android.util.Log;
import com.github.luben.zstd.BuildConfig;
import java.io.IOException;
import java.io.PrintWriter;
import p459ti.C11389b;

/* JADX INFO: renamed from: kk.c */
/* JADX INFO: loaded from: classes2.dex */
public class AsyncTaskC7176c extends AsyncTask<Void, Void, C7177d> {

    /* JADX INFO: renamed from: a */
    public String f28006a;

    /* JADX INFO: renamed from: b */
    public int f28007b;

    /* JADX INFO: renamed from: c */
    public String f28008c;

    /* JADX INFO: renamed from: d */
    public InterfaceC7174a f28009d;

    public AsyncTaskC7176c(String str, int i10, String str2, InterfaceC7174a interfaceC7174a) {
        this.f28009d = interfaceC7174a;
        this.f28006a = str;
        this.f28008c = str2;
        this.f28007b = i10;
        if (str2 == null) {
            this.f28008c = BuildConfig.FLAVOR;
        }
    }

    /* JADX INFO: renamed from: c */
    public static C7177d m29952c(C11389b.d dVar, String str) {
        C7177d c7177d = new C7177d(dVar.f41836a, dVar.f41837b);
        c7177d.m29955a(str);
        try {
            PrintWriter printWriter = new PrintWriter(dVar.f41838c.getOutputStream(), true);
            if (printWriter.checkError()) {
                c7177d.m29956b(false);
                return c7177d;
            }
            printWriter.println(str);
            printWriter.flush();
            c7177d.m29955a(BuildConfig.FLAVOR);
            return c7177d;
        } catch (Exception e10) {
            Log.w("RbxTcpRequest", "Error sending influx data over TCP = " + e10.getMessage());
            c7177d.m29956b(false);
            return c7177d;
        }
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C7177d doInBackground(Void... voidArr) {
        C11389b.d dVarM44513g = C11389b.m44512f().m44513g();
        if (dVarM44513g == null || dVarM44513g.f41838c == null) {
            C7177d c7177d = new C7177d(this.f28006a, this.f28007b);
            c7177d.m29955a(this.f28008c);
            c7177d.m29956b(false);
            return c7177d;
        }
        C7177d c7177dM29952c = m29952c(dVarM44513g, this.f28008c);
        if (dVarM44513g.f41839d == 0) {
            try {
                Log.d("RbxTcpRequest", "doInBackground: timeToLive is 0. Close socket immediately...");
                dVarM44513g.f41838c.close();
                return c7177dM29952c;
            } catch (IOException e10) {
                Log.w("RbxTcpRequest", "Error closing the socket: " + e10.getMessage());
            }
        }
        return c7177dM29952c;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(C7177d c7177d) {
        super.onPostExecute(c7177d);
        if (c7177d == null) {
            c7177d = new C7177d(this.f28006a, this.f28007b);
            c7177d.m29956b(false);
        }
        InterfaceC7174a interfaceC7174a = this.f28009d;
        if (interfaceC7174a != null) {
            interfaceC7174a.mo29950a(c7177d);
        }
    }
}
