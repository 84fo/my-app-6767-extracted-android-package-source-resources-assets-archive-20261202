package de;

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
import p047ce.C1569r;
import p457tb.C11292k;

/* JADX INFO: renamed from: de.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C3726g {

    /* JADX INFO: renamed from: o */
    public static final Map f15829o = new HashMap();

    /* JADX INFO: renamed from: a */
    public final Context f15830a;

    /* JADX INFO: renamed from: b */
    public final C3758q1 f15831b;

    /* JADX INFO: renamed from: g */
    public boolean f15836g;

    /* JADX INFO: renamed from: h */
    public final Intent f15837h;

    /* JADX INFO: renamed from: l */
    public ServiceConnection f15841l;

    /* JADX INFO: renamed from: m */
    public IInterface f15842m;

    /* JADX INFO: renamed from: n */
    public final C1569r f15843n;

    /* JADX INFO: renamed from: d */
    public final List f15833d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final Set f15834e = new HashSet();

    /* JADX INFO: renamed from: f */
    public final Object f15835f = new Object();

    /* JADX INFO: renamed from: j */
    public final IBinder.DeathRecipient f15839j = new IBinder.DeathRecipient() { // from class: de.t1
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            C3726g.m19300j(this.f15879a);
        }
    };

    /* JADX INFO: renamed from: k */
    public final AtomicInteger f15840k = new AtomicInteger(0);

    /* JADX INFO: renamed from: c */
    public final String f15832c = "SplitInstallService";

    /* JADX INFO: renamed from: i */
    public final WeakReference f15838i = new WeakReference(null);

    public C3726g(Context context, C3758q1 c3758q1, String str, Intent intent, C1569r c1569r, InterfaceC3711b interfaceC3711b) {
        this.f15830a = context;
        this.f15831b = c3758q1;
        this.f15837h = intent;
        this.f15843n = c1569r;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m19300j(C3726g c3726g) {
        c3726g.f15831b.m19369d("reportBinderDeath", new Object[0]);
        InterfaceC3711b interfaceC3711b = (InterfaceC3711b) c3726g.f15838i.get();
        if (interfaceC3711b != null) {
            c3726g.f15831b.m19369d("calling onBinderDied", new Object[0]);
            interfaceC3711b.zza();
        } else {
            c3726g.f15831b.m19369d("%s : Binder has died.", c3726g.f15832c);
            Iterator it = c3726g.f15833d.iterator();
            while (it.hasNext()) {
                ((AbstractRunnableC3761r1) it.next()).m19374b(c3726g.m19314v());
            }
            c3726g.f15833d.clear();
        }
        synchronized (c3726g.f15835f) {
            c3726g.m19315w();
        }
    }

    /* JADX INFO: renamed from: n */
    public static /* bridge */ /* synthetic */ void m19304n(final C3726g c3726g, final C11292k c11292k) {
        c3726g.f15834e.add(c11292k);
        c11292k.m44262a().addOnCompleteListener(new OnCompleteListener() { // from class: de.s1
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f15877a.m19312t(c11292k, task);
            }
        });
    }

    /* JADX INFO: renamed from: p */
    public static /* bridge */ /* synthetic */ void m19306p(C3726g c3726g, AbstractRunnableC3761r1 abstractRunnableC3761r1) {
        if (c3726g.f15842m != null || c3726g.f15836g) {
            if (!c3726g.f15836g) {
                abstractRunnableC3761r1.run();
                return;
            } else {
                c3726g.f15831b.m19369d("Waiting to bind to the service.", new Object[0]);
                c3726g.f15833d.add(abstractRunnableC3761r1);
                return;
            }
        }
        c3726g.f15831b.m19369d("Initiate binding to the service.", new Object[0]);
        c3726g.f15833d.add(abstractRunnableC3761r1);
        ServiceConnectionC3723f serviceConnectionC3723f = new ServiceConnectionC3723f(c3726g, null);
        c3726g.f15841l = serviceConnectionC3723f;
        c3726g.f15836g = true;
        if (c3726g.f15830a.bindService(c3726g.f15837h, serviceConnectionC3723f, 1)) {
            return;
        }
        c3726g.f15831b.m19369d("Failed to bind to the service.", new Object[0]);
        c3726g.f15836g = false;
        Iterator it = c3726g.f15833d.iterator();
        while (it.hasNext()) {
            ((AbstractRunnableC3761r1) it.next()).m19374b(new C3729h());
        }
        c3726g.f15833d.clear();
    }

    /* JADX INFO: renamed from: q */
    public static /* bridge */ /* synthetic */ void m19307q(C3726g c3726g) {
        c3726g.f15831b.m19369d("linkToDeath", new Object[0]);
        try {
            c3726g.f15842m.asBinder().linkToDeath(c3726g.f15839j, 0);
        } catch (RemoteException e10) {
            c3726g.f15831b.m19368c(e10, "linkToDeath failed", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: r */
    public static /* bridge */ /* synthetic */ void m19308r(C3726g c3726g) {
        c3726g.f15831b.m19369d("unlinkToDeath", new Object[0]);
        c3726g.f15842m.asBinder().unlinkToDeath(c3726g.f15839j, 0);
    }

    /* JADX INFO: renamed from: c */
    public final Handler m19309c() {
        Handler handler;
        Map map = f15829o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f15832c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f15832c, 10);
                    handlerThread.start();
                    map.put(this.f15832c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f15832c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    /* JADX INFO: renamed from: e */
    public final IInterface m19310e() {
        return this.f15842m;
    }

    /* JADX INFO: renamed from: s */
    public final void m19311s(AbstractRunnableC3761r1 abstractRunnableC3761r1, C11292k c11292k) {
        m19309c().post(new C3770u1(this, abstractRunnableC3761r1.m19373a(), c11292k, abstractRunnableC3761r1));
    }

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ void m19312t(C11292k c11292k, Task task) {
        synchronized (this.f15835f) {
            this.f15834e.remove(c11292k);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m19313u(C11292k c11292k) {
        synchronized (this.f15835f) {
            this.f15834e.remove(c11292k);
        }
        m19309c().post(new C3773v1(this));
    }

    /* JADX INFO: renamed from: v */
    public final RemoteException m19314v() {
        return new RemoteException(String.valueOf(this.f15832c).concat(" : Binder has died."));
    }

    /* JADX INFO: renamed from: w */
    public final void m19315w() {
        Iterator it = this.f15834e.iterator();
        while (it.hasNext()) {
            ((C11292k) it.next()).m44265d(m19314v());
        }
        this.f15834e.clear();
    }
}
