package p214j9;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import p073db.HandlerC3699f;
import p329o9.C9177s;
import p473u9.C11675a;

/* JADX INFO: renamed from: j9.x */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC6807x implements ServiceConnection {

    /* JADX INFO: renamed from: c */
    public C6808y f26235c;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C6783d0 f26238f;

    /* JADX INFO: renamed from: a */
    public int f26233a = 0;

    /* JADX INFO: renamed from: b */
    public final Messenger f26234b = new Messenger(new HandlerC3699f(Looper.getMainLooper(), new Handler.Callback() { // from class: j9.u
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i10 = message.arg1;
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Received response to request: " + i10);
            }
            ServiceConnectionC6807x serviceConnectionC6807x = this.f26230a;
            synchronized (serviceConnectionC6807x) {
                try {
                    AbstractC6777a0 abstractC6777a0 = (AbstractC6777a0) serviceConnectionC6807x.f26237e.get(i10);
                    if (abstractC6777a0 == null) {
                        Log.w("MessengerIpcClient", "Received response for unknown request: " + i10);
                        return true;
                    }
                    serviceConnectionC6807x.f26237e.remove(i10);
                    serviceConnectionC6807x.m28755f();
                    Bundle data = message.getData();
                    if (data.getBoolean("unsupported", false)) {
                        abstractC6777a0.m28721c(new C6779b0(4, "Not supported by GmsCore", null));
                        return true;
                    }
                    abstractC6777a0.mo28719a(data);
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }));

    /* JADX INFO: renamed from: d */
    public final Queue f26236d = new ArrayDeque();

    /* JADX INFO: renamed from: e */
    public final SparseArray f26237e = new SparseArray();

    public /* synthetic */ ServiceConnectionC6807x(C6783d0 c6783d0, C6806w c6806w) {
        this.f26238f = c6783d0;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m28750a(int i10, String str) {
        m28751b(i10, str, null);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m28751b(int i10, String str, Throwable th2) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Disconnected: ".concat(String.valueOf(str)));
            }
            int i11 = this.f26233a;
            if (i11 == 0) {
                throw new IllegalStateException();
            }
            if (i11 != 1 && i11 != 2) {
                if (i11 != 3) {
                    return;
                }
                this.f26233a = 4;
                return;
            }
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Unbinding service");
            }
            this.f26233a = 4;
            C11675a.m45254b().m45259c(this.f26238f.f26196a, this);
            C6779b0 c6779b0 = new C6779b0(i10, str, th2);
            Iterator it = this.f26236d.iterator();
            while (it.hasNext()) {
                ((AbstractC6777a0) it.next()).m28721c(c6779b0);
            }
            this.f26236d.clear();
            for (int i12 = 0; i12 < this.f26237e.size(); i12++) {
                ((AbstractC6777a0) this.f26237e.valueAt(i12)).m28721c(c6779b0);
            }
            this.f26237e.clear();
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m28752c() {
        this.f26238f.f26197b.execute(new Runnable() { // from class: j9.r
            @Override // java.lang.Runnable
            public final void run() {
                final AbstractC6777a0 abstractC6777a0;
                while (true) {
                    final ServiceConnectionC6807x serviceConnectionC6807x = this.f26227a;
                    synchronized (serviceConnectionC6807x) {
                        try {
                            if (serviceConnectionC6807x.f26233a != 2) {
                                return;
                            }
                            if (serviceConnectionC6807x.f26236d.isEmpty()) {
                                serviceConnectionC6807x.m28755f();
                                return;
                            } else {
                                abstractC6777a0 = (AbstractC6777a0) serviceConnectionC6807x.f26236d.poll();
                                serviceConnectionC6807x.f26237e.put(abstractC6777a0.f26178a, abstractC6777a0);
                                serviceConnectionC6807x.f26238f.f26197b.schedule(new Runnable() { // from class: j9.v
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        serviceConnectionC6807x.m28754e(abstractC6777a0.f26178a);
                                    }
                                }, 30L, TimeUnit.SECONDS);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(abstractC6777a0)));
                    }
                    C6783d0 c6783d0 = serviceConnectionC6807x.f26238f;
                    Messenger messenger = serviceConnectionC6807x.f26234b;
                    int i10 = abstractC6777a0.f26180c;
                    Context context = c6783d0.f26196a;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i10;
                    messageObtain.arg1 = abstractC6777a0.f26178a;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", abstractC6777a0.mo28720b());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", abstractC6777a0.f26181d);
                    messageObtain.setData(bundle);
                    try {
                        serviceConnectionC6807x.f26235c.m28757a(messageObtain);
                    } catch (RemoteException e10) {
                        serviceConnectionC6807x.m28750a(2, e10.getMessage());
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m28753d() {
        if (this.f26233a == 1) {
            m28750a(1, "Timed out while binding");
        }
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m28754e(int i10) {
        AbstractC6777a0 abstractC6777a0 = (AbstractC6777a0) this.f26237e.get(i10);
        if (abstractC6777a0 != null) {
            Log.w("MessengerIpcClient", "Timing out request: " + i10);
            this.f26237e.remove(i10);
            abstractC6777a0.m28721c(new C6779b0(3, "Timed out waiting for response", null));
            m28755f();
        }
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m28755f() {
        try {
            if (this.f26233a == 2 && this.f26236d.isEmpty() && this.f26237e.size() == 0) {
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
                }
                this.f26233a = 3;
                C11675a.m45254b().m45259c(this.f26238f.f26196a, this);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public final synchronized boolean m28756g(AbstractC6777a0 abstractC6777a0) {
        int i10 = this.f26233a;
        if (i10 != 0) {
            if (i10 == 1) {
                this.f26236d.add(abstractC6777a0);
                return true;
            }
            if (i10 != 2) {
                return false;
            }
            this.f26236d.add(abstractC6777a0);
            m28752c();
            return true;
        }
        this.f26236d.add(abstractC6777a0);
        C9177s.m37511p(this.f26233a == 0);
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Starting bind to GmsCore");
        }
        this.f26233a = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            if (C11675a.m45254b().m45258a(this.f26238f.f26196a, intent, this, 1)) {
                this.f26238f.f26197b.schedule(new Runnable() { // from class: j9.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f26228a.m28753d();
                    }
                }, 30L, TimeUnit.SECONDS);
            } else {
                m28750a(0, "Unable to bind to service");
            }
        } catch (SecurityException e10) {
            m28751b(0, "Unable to bind to service", e10);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        this.f26238f.f26197b.execute(new Runnable() { // from class: j9.q
            @Override // java.lang.Runnable
            public final void run() {
                ServiceConnectionC6807x serviceConnectionC6807x = this.f26225a;
                IBinder iBinder2 = iBinder;
                synchronized (serviceConnectionC6807x) {
                    if (iBinder2 == null) {
                        serviceConnectionC6807x.m28750a(0, "Null service connection");
                        return;
                    }
                    try {
                        serviceConnectionC6807x.f26235c = new C6808y(iBinder2);
                        serviceConnectionC6807x.f26233a = 2;
                        serviceConnectionC6807x.m28752c();
                    } catch (RemoteException e10) {
                        serviceConnectionC6807x.m28750a(0, e10.getMessage());
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        this.f26238f.f26197b.execute(new Runnable() { // from class: j9.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f26229a.m28750a(2, "Service disconnected");
            }
        });
    }
}
