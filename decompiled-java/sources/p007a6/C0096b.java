package p007a6;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.C0837a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import p019av.InterfaceC0965d2;
import p042c6.AbstractC1479b;
import p042c6.C1489l;
import p042c6.C1490m;
import p042c6.InterfaceC1486i;
import p096e6.C4090n;
import p150g6.C5670j0;
import p150g6.C5686o1;
import p150g6.WorkGenerationalId;
import p165h6.C6135x;
import p190i6.InterfaceC6426b;
import p583y5.AbstractC13134w;
import p583y5.C13096d;
import p583y5.C13119o0;
import p583y5.InterfaceC13109j0;
import p613z5.C13714s;
import p613z5.C13727y;
import p613z5.InterfaceC13665b1;
import p613z5.InterfaceC13672e;
import p613z5.InterfaceC13719u;
import p613z5.InterfaceC13729z;

/* JADX INFO: renamed from: a6.b */
/* JADX INFO: loaded from: classes.dex */
public class C0096b implements InterfaceC13719u, InterfaceC1486i, InterfaceC13672e {

    /* JADX INFO: renamed from: o */
    public static final String f323o = AbstractC13134w.m50185i("GreedyScheduler");

    /* JADX INFO: renamed from: a */
    public final Context f324a;

    /* JADX INFO: renamed from: c */
    public C0095a f326c;

    /* JADX INFO: renamed from: d */
    public boolean f327d;

    /* JADX INFO: renamed from: g */
    public final C13714s f330g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC13665b1 f331h;

    /* JADX INFO: renamed from: i */
    public final C0837a f332i;

    /* JADX INFO: renamed from: k */
    public Boolean f334k;

    /* JADX INFO: renamed from: l */
    public final C1489l f335l;

    /* JADX INFO: renamed from: m */
    public final InterfaceC6426b f336m;

    /* JADX INFO: renamed from: n */
    public final C0098d f337n;

    /* JADX INFO: renamed from: b */
    public final Map<WorkGenerationalId, InterfaceC0965d2> f325b = new HashMap();

    /* JADX INFO: renamed from: e */
    public final Object f328e = new Object();

    /* JADX INFO: renamed from: f */
    public final InterfaceC13729z f329f = InterfaceC13729z.m52244a();

    /* JADX INFO: renamed from: j */
    public final Map<WorkGenerationalId, b> f333j = new HashMap();

    /* JADX INFO: renamed from: a6.b$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final int f338a;

        /* JADX INFO: renamed from: b */
        public final long f339b;

        public b(int i10, long j10) {
            this.f338a = i10;
            this.f339b = j10;
        }
    }

    public C0096b(Context context, C0837a c0837a, C4090n c4090n, C13714s c13714s, InterfaceC13665b1 interfaceC13665b1, InterfaceC6426b interfaceC6426b) {
        this.f324a = context;
        InterfaceC13109j0 runnableScheduler = c0837a.getRunnableScheduler();
        this.f326c = new C0095a(this, runnableScheduler, c0837a.getClock());
        this.f337n = new C0098d(runnableScheduler, interfaceC13665b1);
        this.f336m = interfaceC6426b;
        this.f335l = new C1489l(c4090n);
        this.f332i = c0837a;
        this.f330g = c13714s;
        this.f331h = interfaceC13665b1;
    }

    @Override // p613z5.InterfaceC13672e
    /* JADX INFO: renamed from: a */
    public void mo273a(WorkGenerationalId workGenerationalId, boolean z10) {
        C13727y c13727yMo52102f = this.f329f.mo52102f(workGenerationalId);
        if (c13727yMo52102f != null) {
            this.f337n.m284b(c13727yMo52102f);
        }
        m280h(workGenerationalId);
        if (z10) {
            return;
        }
        synchronized (this.f328e) {
            this.f333j.remove(workGenerationalId);
        }
    }

    @Override // p613z5.InterfaceC13719u
    /* JADX INFO: renamed from: b */
    public void mo274b(String str) {
        if (this.f334k == null) {
            m278f();
        }
        if (!this.f334k.booleanValue()) {
            AbstractC13134w.m50183e().mo50190f(f323o, "Ignoring schedule request in non-main process");
            return;
        }
        m279g();
        AbstractC13134w.m50183e().mo50186a(f323o, "Cancelling work ID " + str);
        C0095a c0095a = this.f326c;
        if (c0095a != null) {
            c0095a.m272b(str);
        }
        for (C13727y c13727y : this.f329f.remove(str)) {
            this.f337n.m284b(c13727y);
            this.f331h.m52106d(c13727y);
        }
    }

    @Override // p042c6.InterfaceC1486i
    /* JADX INFO: renamed from: c */
    public void mo275c(C5670j0 c5670j0, AbstractC1479b abstractC1479b) {
        WorkGenerationalId workGenerationalIdM25692a = C5686o1.m25692a(c5670j0);
        if (abstractC1479b instanceof AbstractC1479b.a) {
            if (this.f329f.mo52100b(workGenerationalIdM25692a)) {
                return;
            }
            AbstractC13134w.m50183e().mo50186a(f323o, "Constraints met: Scheduling work ID " + workGenerationalIdM25692a);
            C13727y c13727yMo52101c = this.f329f.mo52101c(workGenerationalIdM25692a);
            this.f337n.m285c(c13727yMo52101c);
            this.f331h.m52107e(c13727yMo52101c);
            return;
        }
        AbstractC13134w.m50183e().mo50186a(f323o, "Constraints not met: Cancelling work ID " + workGenerationalIdM25692a);
        C13727y c13727yMo52102f = this.f329f.mo52102f(workGenerationalIdM25692a);
        if (c13727yMo52102f != null) {
            this.f337n.m284b(c13727yMo52102f);
            this.f331h.m52105c(c13727yMo52102f, ((AbstractC1479b.ConstraintsNotMet) abstractC1479b).getReason());
        }
    }

    @Override // p613z5.InterfaceC13719u
    /* JADX INFO: renamed from: d */
    public boolean mo276d() {
        return false;
    }

    @Override // p613z5.InterfaceC13719u
    /* JADX INFO: renamed from: e */
    public void mo277e(C5670j0... c5670j0Arr) {
        if (this.f334k == null) {
            m278f();
        }
        if (!this.f334k.booleanValue()) {
            AbstractC13134w.m50183e().mo50190f(f323o, "Ignoring schedule request in a secondary process");
            return;
        }
        m279g();
        HashSet<C5670j0> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (C5670j0 c5670j0 : c5670j0Arr) {
            if (!this.f329f.mo52100b(C5686o1.m25692a(c5670j0))) {
                long jMax = Math.max(c5670j0.m25571c(), m281i(c5670j0));
                long jMo50065a = this.f332i.getClock().mo50065a();
                if (c5670j0.state == C13119o0.c.ENQUEUED) {
                    if (jMo50065a < jMax) {
                        C0095a c0095a = this.f326c;
                        if (c0095a != null) {
                            c0095a.m271a(c5670j0, jMax);
                        }
                    } else if (c5670j0.m25580m()) {
                        C13096d c13096d = c5670j0.constraints;
                        if (c13096d.getRequiresDeviceIdle()) {
                            AbstractC13134w.m50183e().mo50186a(f323o, "Ignoring " + c5670j0 + ". Requires device idle.");
                        } else if (c13096d.m50082g()) {
                            AbstractC13134w.m50183e().mo50186a(f323o, "Ignoring " + c5670j0 + ". Requires ContentUri triggers.");
                        } else {
                            hashSet.add(c5670j0);
                            hashSet2.add(c5670j0.id);
                        }
                    } else if (!this.f329f.mo52100b(C5686o1.m25692a(c5670j0))) {
                        AbstractC13134w.m50183e().mo50186a(f323o, "Starting work for " + c5670j0.id);
                        C13727y c13727yM52246e = this.f329f.m52246e(c5670j0);
                        this.f337n.m285c(c13727yM52246e);
                        this.f331h.m52107e(c13727yM52246e);
                    }
                }
            }
        }
        synchronized (this.f328e) {
            try {
                if (!hashSet.isEmpty()) {
                    AbstractC13134w.m50183e().mo50186a(f323o, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    for (C5670j0 c5670j1 : hashSet) {
                        WorkGenerationalId workGenerationalIdM25692a = C5686o1.m25692a(c5670j1);
                        if (!this.f325b.containsKey(workGenerationalIdM25692a)) {
                            this.f325b.put(workGenerationalIdM25692a, C1490m.m8147e(this.f335l, c5670j1, this.f336m.mo27542b(), this));
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m278f() {
        this.f334k = Boolean.valueOf(C6135x.m26707b(this.f324a, this.f332i));
    }

    /* JADX INFO: renamed from: g */
    public final void m279g() {
        if (this.f327d) {
            return;
        }
        this.f330g.m52216e(this);
        this.f327d = true;
    }

    /* JADX INFO: renamed from: h */
    public final void m280h(WorkGenerationalId workGenerationalId) {
        InterfaceC0965d2 interfaceC0965d2Remove;
        synchronized (this.f328e) {
            interfaceC0965d2Remove = this.f325b.remove(workGenerationalId);
        }
        if (interfaceC0965d2Remove != null) {
            AbstractC13134w.m50183e().mo50186a(f323o, "Stopping tracking for " + workGenerationalId);
            interfaceC0965d2Remove.mo5615c(null);
        }
    }

    /* JADX INFO: renamed from: i */
    public final long m281i(C5670j0 c5670j0) {
        long jMax;
        synchronized (this.f328e) {
            try {
                WorkGenerationalId workGenerationalIdM25692a = C5686o1.m25692a(c5670j0);
                b bVar = this.f333j.get(workGenerationalIdM25692a);
                if (bVar == null) {
                    bVar = new b(c5670j0.runAttemptCount, this.f332i.getClock().mo50065a());
                    this.f333j.put(workGenerationalIdM25692a, bVar);
                }
                jMax = bVar.f339b + (((long) Math.max((c5670j0.runAttemptCount - bVar.f338a) - 5, 0)) * 30000);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return jMax;
    }
}
