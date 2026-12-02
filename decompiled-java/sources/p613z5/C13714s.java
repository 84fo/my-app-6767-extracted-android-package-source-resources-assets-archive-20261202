package p613z5;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.C0837a;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.C0848a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import p123f6.InterfaceC4942a;
import p150g6.C5670j0;
import p150g6.WorkGenerationalId;
import p165h6.C6105a0;
import p190i6.InterfaceC6426b;
import p261l2.C7418b;
import p583y5.AbstractC13134w;
import p583y5.C13110k;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: z5.s */
/* JADX INFO: loaded from: classes.dex */
public class C13714s implements InterfaceC4942a {

    /* JADX INFO: renamed from: l */
    public static final String f50080l = AbstractC13134w.m50185i("Processor");

    /* JADX INFO: renamed from: b */
    public Context f50082b;

    /* JADX INFO: renamed from: c */
    public C0837a f50083c;

    /* JADX INFO: renamed from: d */
    public InterfaceC6426b f50084d;

    /* JADX INFO: renamed from: e */
    public WorkDatabase f50085e;

    /* JADX INFO: renamed from: g */
    public Map<String, C13710q1> f50087g = new HashMap();

    /* JADX INFO: renamed from: f */
    public Map<String, C13710q1> f50086f = new HashMap();

    /* JADX INFO: renamed from: i */
    public Set<String> f50089i = new HashSet();

    /* JADX INFO: renamed from: j */
    public final List<InterfaceC13672e> f50090j = new ArrayList();

    /* JADX INFO: renamed from: a */
    public PowerManager.WakeLock f50081a = null;

    /* JADX INFO: renamed from: k */
    public final Object f50091k = new Object();

    /* JADX INFO: renamed from: h */
    public Map<String, Set<C13727y>> f50088h = new HashMap();

    public C13714s(Context context, C0837a c0837a, InterfaceC6426b interfaceC6426b, WorkDatabase workDatabase) {
        this.f50082b = context;
        this.f50083c = c0837a;
        this.f50084d = interfaceC6426b;
        this.f50085e = workDatabase;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C5670j0 m52212b(C13714s c13714s, ArrayList arrayList, String str) {
        arrayList.addAll(c13714s.f50085e.mo5069d0().mo25700a(str));
        return c13714s.f50085e.mo5068c0().mo25604h(str);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m52213c(C13714s c13714s, WorkGenerationalId workGenerationalId, boolean z10) {
        synchronized (c13714s.f50091k) {
            try {
                Iterator<InterfaceC13672e> it = c13714s.f50090j.iterator();
                while (it.hasNext()) {
                    it.next().mo273a(workGenerationalId, z10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m52214d(C13714s c13714s, InterfaceFutureC10017x interfaceFutureC10017x, C13710q1 c13710q1) {
        boolean zBooleanValue;
        c13714s.getClass();
        try {
            zBooleanValue = ((Boolean) interfaceFutureC10017x.get()).booleanValue();
        } catch (InterruptedException | ExecutionException unused) {
            zBooleanValue = true;
        }
        c13714s.m52222l(c13710q1, zBooleanValue);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m52215i(String str, C13710q1 c13710q1, int i10) {
        if (c13710q1 == null) {
            AbstractC13134w.m50183e().mo50186a(f50080l, "WorkerWrapper could not be found for " + str);
            return false;
        }
        c13710q1.m52187p(i10);
        AbstractC13134w.m50183e().mo50186a(f50080l, "WorkerWrapper interrupted for " + str);
        return true;
    }

    @Override // p123f6.InterfaceC4942a
    /* JADX INFO: renamed from: a */
    public void mo23705a(String str, C13110k c13110k) {
        synchronized (this.f50091k) {
            try {
                AbstractC13134w.m50183e().mo50190f(f50080l, "Moving WorkSpec (" + str + ") to the foreground");
                C13710q1 c13710q1Remove = this.f50087g.remove(str);
                if (c13710q1Remove != null) {
                    if (this.f50081a == null) {
                        PowerManager.WakeLock wakeLockM26637a = C6105a0.m26637a(this.f50082b, "ProcessorForegroundLck");
                        this.f50081a = wakeLockM26637a;
                        wakeLockM26637a.acquire();
                    }
                    this.f50086f.put(str, c13710q1Remove);
                    C7418b.m30997q(this.f50082b, C0848a.m5129f(this.f50082b, c13710q1Remove.m52184m(), c13110k));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m52216e(InterfaceC13672e interfaceC13672e) {
        synchronized (this.f50091k) {
            this.f50090j.add(interfaceC13672e);
        }
    }

    /* JADX INFO: renamed from: f */
    public final C13710q1 m52217f(String str) {
        C13710q1 c13710q1Remove = this.f50086f.remove(str);
        boolean z10 = c13710q1Remove != null;
        if (!z10) {
            c13710q1Remove = this.f50087g.remove(str);
        }
        this.f50088h.remove(str);
        if (z10) {
            m52227q();
        }
        return c13710q1Remove;
    }

    /* JADX INFO: renamed from: g */
    public C5670j0 m52218g(String str) {
        synchronized (this.f50091k) {
            try {
                C13710q1 c13710q1M52219h = m52219h(str);
                if (c13710q1M52219h == null) {
                    return null;
                }
                return c13710q1M52219h.getWorkSpec();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final C13710q1 m52219h(String str) {
        C13710q1 c13710q1 = this.f50086f.get(str);
        return c13710q1 == null ? this.f50087g.get(str) : c13710q1;
    }

    /* JADX INFO: renamed from: j */
    public boolean m52220j(String str) {
        boolean zContains;
        synchronized (this.f50091k) {
            zContains = this.f50089i.contains(str);
        }
        return zContains;
    }

    /* JADX INFO: renamed from: k */
    public boolean m52221k(String str) {
        boolean z10;
        synchronized (this.f50091k) {
            z10 = m52219h(str) != null;
        }
        return z10;
    }

    /* JADX INFO: renamed from: l */
    public final void m52222l(C13710q1 c13710q1, boolean z10) {
        synchronized (this.f50091k) {
            try {
                WorkGenerationalId workGenerationalIdM52184m = c13710q1.m52184m();
                String workSpecId = workGenerationalIdM52184m.getWorkSpecId();
                if (m52219h(workSpecId) == c13710q1) {
                    m52217f(workSpecId);
                }
                AbstractC13134w.m50183e().mo50186a(f50080l, getClass().getSimpleName() + " " + workSpecId + " executed; reschedule = " + z10);
                Iterator<InterfaceC13672e> it = this.f50090j.iterator();
                while (it.hasNext()) {
                    it.next().mo273a(workGenerationalIdM52184m, z10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public void m52223m(InterfaceC13672e interfaceC13672e) {
        synchronized (this.f50091k) {
            this.f50090j.remove(interfaceC13672e);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m52224n(final WorkGenerationalId workGenerationalId, final boolean z10) {
        this.f50084d.mo27541a().execute(new Runnable() { // from class: z5.r
            @Override // java.lang.Runnable
            public final void run() {
                C13714s.m52213c(this.f50075a, workGenerationalId, z10);
            }
        });
    }

    /* JADX INFO: renamed from: o */
    public boolean m52225o(C13727y c13727y, WorkerParameters.C0836a c0836a) throws Throwable {
        Throwable th2;
        WorkGenerationalId id2 = c13727y.getId();
        final String workSpecId = id2.getWorkSpecId();
        final ArrayList arrayList = new ArrayList();
        C5670j0 c5670j0 = (C5670j0) this.f50085e.m50006P(new Callable() { // from class: z5.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C13714s.m52212b(this.f50028a, arrayList, workSpecId);
            }
        });
        if (c5670j0 == null) {
            AbstractC13134w.m50183e().mo50193k(f50080l, "Didn't find WorkSpec for id " + id2);
            m52224n(id2, false);
            return false;
        }
        synchronized (this.f50091k) {
            try {
                try {
                    try {
                        if (m52221k(workSpecId)) {
                            Set<C13727y> set = this.f50088h.get(workSpecId);
                            if (set.iterator().next().getId().getGeneration() == id2.getGeneration()) {
                                set.add(c13727y);
                                AbstractC13134w.m50183e().mo50186a(f50080l, "Work " + id2 + " is already enqueued for processing");
                            } else {
                                m52224n(id2, false);
                            }
                            return false;
                        }
                        if (c5670j0.getGeneration() != id2.getGeneration()) {
                            m52224n(id2, false);
                            return false;
                        }
                        final C13710q1 c13710q1M52196a = new C13710q1.a(this.f50082b, this.f50083c, this.f50084d, this, this.f50085e, c5670j0, arrayList).m52206k(c0836a).m52196a();
                        final InterfaceFutureC10017x<Boolean> interfaceFutureC10017xM52189r = c13710q1M52196a.m52189r();
                        interfaceFutureC10017xM52189r.mo39979a(new Runnable() { // from class: z5.q
                            @Override // java.lang.Runnable
                            public final void run() {
                                C13714s.m52214d(this.f50033a, interfaceFutureC10017xM52189r, c13710q1M52196a);
                            }
                        }, this.f50084d.mo27541a());
                        this.f50087g.put(workSpecId, c13710q1M52196a);
                        HashSet hashSet = new HashSet();
                        hashSet.add(c13727y);
                        this.f50088h.put(workSpecId, hashSet);
                        AbstractC13134w.m50183e().mo50186a(f50080l, getClass().getSimpleName() + ": processing " + id2);
                        return true;
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: p */
    public boolean m52226p(String str, int i10) {
        C13710q1 c13710q1M52217f;
        synchronized (this.f50091k) {
            AbstractC13134w.m50183e().mo50186a(f50080l, "Processor cancelling " + str);
            this.f50089i.add(str);
            c13710q1M52217f = m52217f(str);
        }
        return m52215i(str, c13710q1M52217f, i10);
    }

    /* JADX INFO: renamed from: q */
    public final void m52227q() {
        synchronized (this.f50091k) {
            try {
                if (this.f50086f.isEmpty()) {
                    try {
                        this.f50082b.startService(C0848a.m5130g(this.f50082b));
                    } catch (Throwable th2) {
                        AbstractC13134w.m50183e().mo50189d(f50080l, "Unable to stop foreground service", th2);
                    }
                    PowerManager.WakeLock wakeLock = this.f50081a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f50081a = null;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public boolean m52228r(C13727y c13727y, int i10) {
        C13710q1 c13710q1M52217f;
        String workSpecId = c13727y.getId().getWorkSpecId();
        synchronized (this.f50091k) {
            c13710q1M52217f = m52217f(workSpecId);
        }
        return m52215i(workSpecId, c13710q1M52217f, i10);
    }

    /* JADX INFO: renamed from: s */
    public boolean m52229s(C13727y c13727y, int i10) {
        String workSpecId = c13727y.getId().getWorkSpecId();
        synchronized (this.f50091k) {
            try {
                if (this.f50086f.get(workSpecId) == null) {
                    Set<C13727y> set = this.f50088h.get(workSpecId);
                    if (set != null && set.contains(c13727y)) {
                        return m52215i(workSpecId, m52217f(workSpecId), i10);
                    }
                    return false;
                }
                AbstractC13134w.m50183e().mo50186a(f50080l, "Ignored stopWork. WorkerWrapper " + workSpecId + " is in foreground");
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
