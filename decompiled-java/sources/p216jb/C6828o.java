package p216jb;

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
import p417rd.C10670i;
import p457tb.C11292k;

/* JADX INFO: renamed from: jb.o */
/* JADX INFO: loaded from: classes.dex */
public final class C6828o {

    /* JADX INFO: renamed from: n */
    public static final Map f26256n = new HashMap();

    /* JADX INFO: renamed from: a */
    public final Context f26257a;

    /* JADX INFO: renamed from: b */
    public final C6817d f26258b;

    /* JADX INFO: renamed from: g */
    public boolean f26263g;

    /* JADX INFO: renamed from: h */
    public final Intent f26264h;

    /* JADX INFO: renamed from: l */
    public ServiceConnection f26268l;

    /* JADX INFO: renamed from: m */
    public IInterface f26269m;

    /* JADX INFO: renamed from: d */
    public final List f26260d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final Set f26261e = new HashSet();

    /* JADX INFO: renamed from: f */
    public final Object f26262f = new Object();

    /* JADX INFO: renamed from: j */
    public final IBinder.DeathRecipient f26266j = new IBinder.DeathRecipient() { // from class: jb.f
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            C6828o.m28780j(this.f26245a);
        }
    };

    /* JADX INFO: renamed from: k */
    public final AtomicInteger f26267k = new AtomicInteger(0);

    /* JADX INFO: renamed from: c */
    public final String f26259c = "AgeSignalsService";

    /* JADX INFO: renamed from: i */
    public final WeakReference f26265i = new WeakReference(null);

    public C6828o(Context context, C6817d c6817d, String str, Intent intent, C10670i c10670i, InterfaceC6823j interfaceC6823j) {
        this.f26257a = context;
        this.f26258b = c6817d;
        this.f26264h = intent;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m28780j(C6828o c6828o) {
        C6817d c6817d = c6828o.f26258b;
        c6817d.m28768c("reportBinderDeath", new Object[0]);
        InterfaceC6823j interfaceC6823j = (InterfaceC6823j) c6828o.f26265i.get();
        if (interfaceC6823j != null) {
            c6817d.m28768c("calling onBinderDied", new Object[0]);
            interfaceC6823j.zza();
        } else {
            c6817d.m28768c("%s : Binder has died.", c6828o.f26259c);
            List list = c6828o.f26260d;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((AbstractRunnableC6818e) it.next()).mo28770a(c6828o.m28794v());
            }
            list.clear();
        }
        synchronized (c6828o.f26262f) {
            c6828o.m28795w();
        }
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m28781k(C6828o c6828o, C11292k c11292k, Task task) {
        synchronized (c6828o.f26262f) {
            c6828o.f26261e.remove(c11292k);
        }
    }

    /* JADX INFO: renamed from: o */
    public static /* bridge */ /* synthetic */ void m28785o(final C6828o c6828o, final C11292k c11292k) {
        c6828o.f26261e.add(c11292k);
        c11292k.m44262a().addOnCompleteListener(new OnCompleteListener() { // from class: jb.g
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                C6828o.m28781k(this.f26246a, c11292k, task);
            }
        });
    }

    /* JADX INFO: renamed from: q */
    public static /* bridge */ /* synthetic */ void m28787q(C6828o c6828o, AbstractRunnableC6818e abstractRunnableC6818e) {
        if (c6828o.f26269m != null || c6828o.f26263g) {
            if (!c6828o.f26263g) {
                abstractRunnableC6818e.run();
                return;
            } else {
                c6828o.f26258b.m28768c("Waiting to bind to the service.", new Object[0]);
                c6828o.f26260d.add(abstractRunnableC6818e);
                return;
            }
        }
        C6817d c6817d = c6828o.f26258b;
        c6817d.m28768c("Initiate binding to the service.", new Object[0]);
        List list = c6828o.f26260d;
        list.add(abstractRunnableC6818e);
        ServiceConnectionC6826m serviceConnectionC6826m = new ServiceConnectionC6826m(c6828o, null);
        c6828o.f26268l = serviceConnectionC6826m;
        c6828o.f26263g = true;
        if (c6828o.f26257a.bindService(c6828o.f26264h, serviceConnectionC6826m, 1)) {
            return;
        }
        c6817d.m28768c("Failed to bind to the service.", new Object[0]);
        c6828o.f26263g = false;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((AbstractRunnableC6818e) it.next()).mo28770a(new C6829p());
        }
        list.clear();
    }

    /* JADX INFO: renamed from: r */
    public static /* bridge */ /* synthetic */ void m28788r(C6828o c6828o) {
        c6828o.f26258b.m28768c("linkToDeath", new Object[0]);
        try {
            c6828o.f26269m.asBinder().linkToDeath(c6828o.f26266j, 0);
        } catch (RemoteException e10) {
            c6828o.f26258b.m28767b(e10, "linkToDeath failed", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: s */
    public static /* bridge */ /* synthetic */ void m28789s(C6828o c6828o) {
        c6828o.f26258b.m28768c("unlinkToDeath", new Object[0]);
        c6828o.f26269m.asBinder().unlinkToDeath(c6828o.f26266j, 0);
    }

    /* JADX INFO: renamed from: c */
    public final Handler m28790c() {
        Handler handler;
        Map map = f26256n;
        synchronized (map) {
            try {
                String str = this.f26259c;
                if (!map.containsKey(str)) {
                    HandlerThread handlerThread = new HandlerThread(str, 10);
                    handlerThread.start();
                    map.put(str, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(str);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    /* JADX INFO: renamed from: e */
    public final IInterface m28791e() {
        return this.f26269m;
    }

    /* JADX INFO: renamed from: t */
    public final void m28792t(AbstractRunnableC6818e abstractRunnableC6818e, C11292k c11292k) {
        m28790c().post(new C6821h(this, abstractRunnableC6818e.m28772c(), c11292k, abstractRunnableC6818e));
    }

    /* JADX INFO: renamed from: u */
    public final void m28793u(C11292k c11292k) {
        synchronized (this.f26262f) {
            this.f26261e.remove(c11292k);
        }
        m28790c().post(new C6822i(this));
    }

    /* JADX INFO: renamed from: v */
    public final RemoteException m28794v() {
        return new RemoteException(String.valueOf(this.f26259c).concat(" : Binder has died."));
    }

    /* JADX INFO: renamed from: w */
    public final void m28795w() {
        Set set = this.f26261e;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((C11292k) it.next()).m44265d(m28794v());
        }
        set.clear();
    }
}
