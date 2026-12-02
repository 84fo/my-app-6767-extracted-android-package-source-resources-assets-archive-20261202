package p459ti;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import bi.C1336h;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import sh.AbstractC10993b;
import sh.InterfaceC10992a;
import sh.InterfaceC10994c;

/* JADX INFO: renamed from: ti.b */
/* JADX INFO: loaded from: classes2.dex */
public class C11389b extends AbstractC10993b {

    /* JADX INFO: renamed from: f */
    public d f41830f;

    /* JADX INFO: renamed from: ti.b$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C11389b.m44512f().m43307b(new b());
        }
    }

    /* JADX INFO: renamed from: ti.b$b */
    public class b implements InterfaceC10994c {

        /* JADX INFO: renamed from: ti.b$b$a */
        public class a extends AsyncTask<Void, Void, Void> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC10992a f41833a;

            public a(InterfaceC10992a interfaceC10992a) {
                this.f41833a = interfaceC10992a;
            }

            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(Void... voidArr) {
                Socket socket = C11389b.this.f41830f.f41838c;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException e10) {
                        Log.w("InfluxV2Queue", "[Close-connection-item] Error closing socket: " + e10.getMessage());
                    }
                    C11389b.this.f41830f.f41838c = null;
                }
                C11389b.this.f41830f = null;
                return null;
            }

            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(Void r10) {
                InterfaceC10992a interfaceC10992a = this.f41833a;
                if (interfaceC10992a != null) {
                    interfaceC10992a.mo43305a();
                }
            }
        }

        @Override // sh.InterfaceC10994c
        /* JADX INFO: renamed from: a */
        public void mo43310a(InterfaceC10992a interfaceC10992a) {
            if (C11389b.this.f41830f == null) {
                return;
            }
            Log.d("InfluxV2Queue", "fireAction: Close the existing socket...");
            new a(interfaceC10992a).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }

        @Override // sh.InterfaceC10994c
        /* JADX INFO: renamed from: b */
        public boolean mo43311b() {
            return true;
        }

        public b() {
        }
    }

    /* JADX INFO: renamed from: ti.b$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public static final C11389b f41835a = new C11389b();
    }

    /* JADX INFO: renamed from: ti.b$d */
    public class d {

        /* JADX INFO: renamed from: a */
        public String f41836a;

        /* JADX INFO: renamed from: b */
        public int f41837b;

        /* JADX INFO: renamed from: c */
        public Socket f41838c;

        /* JADX INFO: renamed from: d */
        public int f41839d;

        public d() {
        }
    }

    /* JADX INFO: renamed from: f */
    public static C11389b m44512f() {
        return c.f41835a;
    }

    /* JADX INFO: renamed from: g */
    public d m44513g() {
        d dVar = this.f41830f;
        if (dVar != null && dVar.f41838c != null) {
            return dVar;
        }
        String strMo7389t3 = C1336h.m7066a().mo7389t3();
        int iMo7196S3 = C1336h.m7066a().mo7196S3();
        int iMo7169O3 = C1336h.m7066a().mo7169O3();
        d dVar2 = new d();
        this.f41830f = dVar2;
        dVar2.f41836a = strMo7389t3;
        dVar2.f41837b = iMo7196S3;
        dVar2.f41839d = iMo7169O3;
        try {
            Log.d("InfluxV2Queue", "getSocketInfo: Create a socket to " + strMo7389t3 + ":" + iMo7196S3 + "...");
            Socket socket = new Socket(InetAddress.getByName(strMo7389t3), iMo7196S3);
            d dVar3 = this.f41830f;
            dVar3.f41838c = socket;
            if (dVar3.f41839d > 0) {
                Handler handler = new Handler(Looper.getMainLooper());
                Log.d("InfluxV2Queue", "Schedule a special close-connection item with delay=" + this.f41830f.f41839d + "s...");
                handler.postDelayed(new a(), ((long) this.f41830f.f41839d) * 1000);
            }
            return this.f41830f;
        } catch (IOException e10) {
            Log.w("InfluxV2Queue", "Error creating the socket: " + e10.getMessage());
            return this.f41830f;
        }
    }
}
