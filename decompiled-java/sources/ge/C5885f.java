package ge;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import p457tb.C11292k;

/* JADX INFO: renamed from: ge.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C5885f {

    /* JADX INFO: renamed from: o */
    public static final Map f22966o = new HashMap();

    /* JADX INFO: renamed from: a */
    public final Context f22967a;

    /* JADX INFO: renamed from: b */
    public final C5914t0 f22968b;

    /* JADX INFO: renamed from: c */
    public final String f22969c;

    /* JADX INFO: renamed from: g */
    public boolean f22973g;

    /* JADX INFO: renamed from: h */
    public final Intent f22974h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC5876a1 f22975i;

    /* JADX INFO: renamed from: m */
    public ServiceConnection f22979m;

    /* JADX INFO: renamed from: n */
    public IInterface f22980n;

    /* JADX INFO: renamed from: d */
    public final List f22970d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final Set f22971e = new HashSet();

    /* JADX INFO: renamed from: f */
    public final Object f22972f = new Object();

    /* JADX INFO: renamed from: k */
    public final IBinder.DeathRecipient f22977k = new IBinder.DeathRecipient() { // from class: ge.v0
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            C5885f.m26087k(this.f23001a);
        }
    };

    /* JADX INFO: renamed from: l */
    public final AtomicInteger f22978l = new AtomicInteger(0);

    /* JADX INFO: renamed from: j */
    public final WeakReference f22976j = new WeakReference(null);

    public C5885f(Context context, C5914t0 c5914t0, String str, Intent intent, InterfaceC5876a1 interfaceC5876a1, InterfaceC5926z0 interfaceC5926z0) {
        this.f22967a = context;
        this.f22968b = c5914t0;
        this.f22969c = str;
        this.f22974h = intent;
        this.f22975i = interfaceC5876a1;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m26087k(C5885f c5885f) {
        c5885f.f22968b.m26146c("reportBinderDeath", new Object[0]);
        InterfaceC5926z0 interfaceC5926z0 = (InterfaceC5926z0) c5885f.f22976j.get();
        if (interfaceC5926z0 != null) {
            c5885f.f22968b.m26146c("calling onBinderDied", new Object[0]);
            interfaceC5926z0.m26151a();
        } else {
            c5885f.f22968b.m26146c("%s : Binder has died.", c5885f.f22969c);
            Iterator it = c5885f.f22970d.iterator();
            while (it.hasNext()) {
                ((AbstractRunnableC5916u0) it.next()).mo26148a(c5885f.m26101w());
            }
            c5885f.f22970d.clear();
        }
        synchronized (c5885f.f22972f) {
            c5885f.m26102x();
        }
    }

    /* JADX INFO: renamed from: o */
    public static /* bridge */ /* synthetic */ void m26091o(final C5885f c5885f, final C11292k c11292k) {
        c5885f.f22971e.add(c11292k);
        c11292k.m44262a().addOnCompleteListener(new OnCompleteListener() { // from class: ge.w0
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f23002a.m26099u(c11292k, task);
            }
        });
    }

    /* JADX INFO: renamed from: q */
    public static /* bridge */ /* synthetic */ void m26093q(C5885f c5885f, AbstractRunnableC5916u0 abstractRunnableC5916u0) {
        if (c5885f.f22980n != null || c5885f.f22973g) {
            if (!c5885f.f22973g) {
                abstractRunnableC5916u0.run();
                return;
            } else {
                c5885f.f22968b.m26146c("Waiting to bind to the service.", new Object[0]);
                c5885f.f22970d.add(abstractRunnableC5916u0);
                return;
            }
        }
        c5885f.f22968b.m26146c("Initiate binding to the service.", new Object[0]);
        c5885f.f22970d.add(abstractRunnableC5916u0);
        ServiceConnectionC5883e serviceConnectionC5883e = new ServiceConnectionC5883e(c5885f, null);
        c5885f.f22979m = serviceConnectionC5883e;
        c5885f.f22973g = true;
        if (c5885f.f22967a.bindService(c5885f.f22974h, serviceConnectionC5883e, 1)) {
            return;
        }
        c5885f.f22968b.m26146c("Failed to bind to the service.", new Object[0]);
        c5885f.f22973g = false;
        Iterator it = c5885f.f22970d.iterator();
        while (it.hasNext()) {
            ((AbstractRunnableC5916u0) it.next()).mo26148a(new C5887g());
        }
        c5885f.f22970d.clear();
    }

    /* JADX INFO: renamed from: r */
    public static /* bridge */ /* synthetic */ void m26094r(C5885f c5885f) {
        c5885f.f22968b.m26146c("linkToDeath", new Object[0]);
        try {
            c5885f.f22980n.asBinder().linkToDeath(c5885f.f22977k, 0);
        } catch (RemoteException e10) {
            c5885f.f22968b.m26145b(e10, "linkToDeath failed", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: s */
    public static /* bridge */ /* synthetic */ void m26095s(C5885f c5885f) {
        c5885f.f22968b.m26146c("unlinkToDeath", new Object[0]);
        c5885f.f22980n.asBinder().unlinkToDeath(c5885f.f22977k, 0);
    }

    /* JADX INFO: renamed from: c */
    public final Handler m26096c() {
        Handler handler;
        Map map = f22966o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f22969c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f22969c, 10);
                    handlerThread.start();
                    map.put(this.f22969c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f22969c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    /* JADX INFO: renamed from: e */
    public final IInterface m26097e() {
        return this.f22980n;
    }

    /* JADX INFO: renamed from: t */
    public final void m26098t(AbstractRunnableC5916u0 abstractRunnableC5916u0, C11292k c11292k) {
        m26096c().post(new C5922x0(this, abstractRunnableC5916u0.m26149c(), c11292k, abstractRunnableC5916u0));
    }

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ void m26099u(C11292k c11292k, Task task) {
        synchronized (this.f22972f) {
            this.f22971e.remove(c11292k);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m26100v(C11292k c11292k) {
        synchronized (this.f22972f) {
            this.f22971e.remove(c11292k);
        }
        m26096c().post(new C5924y0(this));
    }

    /* JADX INFO: renamed from: w */
    public final RemoteException m26101w() {
        return new RemoteException(String.valueOf(this.f22969c).concat(" : Binder has died."));
    }

    /* JADX INFO: renamed from: x */
    public final void m26102x() {
        Iterator it = this.f22971e.iterator();
        while (it.hasNext()) {
            ((C11292k) it.next()).m44265d(m26101w());
        }
        this.f22971e.clear();
    }
}
