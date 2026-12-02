package p619zd;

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
import p590yd.C13193i;

/* JADX INFO: renamed from: zd.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C13820t {

    /* JADX INFO: renamed from: n */
    public static final Map f50232n = new HashMap();

    /* JADX INFO: renamed from: a */
    public final Context f50233a;

    /* JADX INFO: renamed from: b */
    public final C13809i f50234b;

    /* JADX INFO: renamed from: g */
    public boolean f50239g;

    /* JADX INFO: renamed from: h */
    public final Intent f50240h;

    /* JADX INFO: renamed from: l */
    public ServiceConnection f50244l;

    /* JADX INFO: renamed from: m */
    public IInterface f50245m;

    /* JADX INFO: renamed from: d */
    public final List f50236d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final Set f50237e = new HashSet();

    /* JADX INFO: renamed from: f */
    public final Object f50238f = new Object();

    /* JADX INFO: renamed from: j */
    public final IBinder.DeathRecipient f50242j = new IBinder.DeathRecipient() { // from class: zd.k
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            C13820t.m52340j(this.f50221a);
        }
    };

    /* JADX INFO: renamed from: k */
    public final AtomicInteger f50243k = new AtomicInteger(0);

    /* JADX INFO: renamed from: c */
    public final String f50235c = "com.google.android.finsky.inappreviewservice.InAppReviewService";

    /* JADX INFO: renamed from: i */
    public final WeakReference f50241i = new WeakReference(null);

    public C13820t(Context context, C13809i c13809i, String str, Intent intent, C13193i c13193i, InterfaceC13815o interfaceC13815o) {
        this.f50233a = context;
        this.f50234b = c13809i;
        this.f50240h = intent;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m52340j(C13820t c13820t) {
        c13820t.f50234b.m52329c("reportBinderDeath", new Object[0]);
        InterfaceC13815o interfaceC13815o = (InterfaceC13815o) c13820t.f50241i.get();
        if (interfaceC13815o != null) {
            c13820t.f50234b.m52329c("calling onBinderDied", new Object[0]);
            interfaceC13815o.zza();
        } else {
            c13820t.f50234b.m52329c("%s : Binder has died.", c13820t.f50235c);
            Iterator it = c13820t.f50236d.iterator();
            while (it.hasNext()) {
                ((AbstractRunnableC13810j) it.next()).m52332c(c13820t.m52354v());
            }
            c13820t.f50236d.clear();
        }
        synchronized (c13820t.f50238f) {
            c13820t.m52355w();
        }
    }

    /* JADX INFO: renamed from: n */
    public static /* bridge */ /* synthetic */ void m52344n(final C13820t c13820t, final C11292k c11292k) {
        c13820t.f50237e.add(c11292k);
        c11292k.m44262a().addOnCompleteListener(new OnCompleteListener() { // from class: zd.l
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f50222a.m52352t(c11292k, task);
            }
        });
    }

    /* JADX INFO: renamed from: p */
    public static /* bridge */ /* synthetic */ void m52346p(C13820t c13820t, AbstractRunnableC13810j abstractRunnableC13810j) {
        if (c13820t.f50245m != null || c13820t.f50239g) {
            if (!c13820t.f50239g) {
                abstractRunnableC13810j.run();
                return;
            } else {
                c13820t.f50234b.m52329c("Waiting to bind to the service.", new Object[0]);
                c13820t.f50236d.add(abstractRunnableC13810j);
                return;
            }
        }
        c13820t.f50234b.m52329c("Initiate binding to the service.", new Object[0]);
        c13820t.f50236d.add(abstractRunnableC13810j);
        ServiceConnectionC13818r serviceConnectionC13818r = new ServiceConnectionC13818r(c13820t, null);
        c13820t.f50244l = serviceConnectionC13818r;
        c13820t.f50239g = true;
        if (c13820t.f50233a.bindService(c13820t.f50240h, serviceConnectionC13818r, 1)) {
            return;
        }
        c13820t.f50234b.m52329c("Failed to bind to the service.", new Object[0]);
        c13820t.f50239g = false;
        Iterator it = c13820t.f50236d.iterator();
        while (it.hasNext()) {
            ((AbstractRunnableC13810j) it.next()).m52332c(new C13821u());
        }
        c13820t.f50236d.clear();
    }

    /* JADX INFO: renamed from: q */
    public static /* bridge */ /* synthetic */ void m52347q(C13820t c13820t) {
        c13820t.f50234b.m52329c("linkToDeath", new Object[0]);
        try {
            c13820t.f50245m.asBinder().linkToDeath(c13820t.f50242j, 0);
        } catch (RemoteException e10) {
            c13820t.f50234b.m52328b(e10, "linkToDeath failed", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: r */
    public static /* bridge */ /* synthetic */ void m52348r(C13820t c13820t) {
        c13820t.f50234b.m52329c("unlinkToDeath", new Object[0]);
        c13820t.f50245m.asBinder().unlinkToDeath(c13820t.f50242j, 0);
    }

    /* JADX INFO: renamed from: c */
    public final Handler m52349c() {
        Handler handler;
        Map map = f50232n;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f50235c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f50235c, 10);
                    handlerThread.start();
                    map.put(this.f50235c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f50235c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    /* JADX INFO: renamed from: e */
    public final IInterface m52350e() {
        return this.f50245m;
    }

    /* JADX INFO: renamed from: s */
    public final void m52351s(AbstractRunnableC13810j abstractRunnableC13810j, C11292k c11292k) {
        m52349c().post(new C13813m(this, abstractRunnableC13810j.m52331b(), c11292k, abstractRunnableC13810j));
    }

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ void m52352t(C11292k c11292k, Task task) {
        synchronized (this.f50238f) {
            this.f50237e.remove(c11292k);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m52353u(C11292k c11292k) {
        synchronized (this.f50238f) {
            this.f50237e.remove(c11292k);
        }
        m52349c().post(new C13814n(this));
    }

    /* JADX INFO: renamed from: v */
    public final RemoteException m52354v() {
        return new RemoteException(String.valueOf(this.f50235c).concat(" : Binder has died."));
    }

    /* JADX INFO: renamed from: w */
    public final void m52355w() {
        Iterator it = this.f50237e.iterator();
        while (it.hasNext()) {
            ((C11292k) it.next()).m44265d(m52354v());
        }
        this.f50237e.clear();
    }
}
