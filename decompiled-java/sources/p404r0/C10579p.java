package p404r0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p372q0.C10212c;
import p549x2.C12778g;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: r0.p */
/* JADX INFO: loaded from: classes.dex */
public class C10579p<V> implements InterfaceFutureC10017x<List<V>> {

    /* JADX INFO: renamed from: a */
    public List<? extends InterfaceFutureC10017x<? extends V>> f39523a;

    /* JADX INFO: renamed from: b */
    public List<V> f39524b;

    /* JADX INFO: renamed from: c */
    public final boolean f39525c;

    /* JADX INFO: renamed from: d */
    public final AtomicInteger f39526d;

    /* JADX INFO: renamed from: e */
    public final InterfaceFutureC10017x<List<V>> f39527e = C13018c.m49677a(new a());

    /* JADX INFO: renamed from: f */
    public C13018c.a<List<V>> f39528f;

    /* JADX INFO: renamed from: r0.p$a */
    public class a implements C13018c.c<List<V>> {
        public a() {
        }

        @Override // p579y1.C13018c.c
        /* JADX INFO: renamed from: a */
        public Object mo18588a(C13018c.a<List<V>> aVar) {
            C12778g.m48590j(C10579p.this.f39528f == null, "The result can only set once!");
            C10579p.this.f39528f = aVar;
            return "ListFuture[" + this + "]";
        }
    }

    /* JADX INFO: renamed from: r0.p$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C10579p c10579p = C10579p.this;
            c10579p.f39524b = null;
            c10579p.f39523a = null;
        }
    }

    /* JADX INFO: renamed from: r0.p$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f39531a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceFutureC10017x f39532b;

        public c(int i10, InterfaceFutureC10017x interfaceFutureC10017x) {
            this.f39531a = i10;
            this.f39532b = interfaceFutureC10017x;
        }

        @Override // java.lang.Runnable
        public void run() {
            C10579p.this.m41862g(this.f39531a, this.f39532b);
        }
    }

    public C10579p(List<? extends InterfaceFutureC10017x<? extends V>> list, boolean z10, Executor executor) {
        this.f39523a = (List) C12778g.m48587g(list);
        this.f39524b = new ArrayList(list.size());
        this.f39525c = z10;
        this.f39526d = new AtomicInteger(list.size());
        m41861f(executor);
    }

    @Override // pe.InterfaceFutureC10017x
    /* JADX INFO: renamed from: a */
    public void mo39979a(Runnable runnable, Executor executor) {
        this.f39527e.mo39979a(runnable, executor);
    }

    /* JADX INFO: renamed from: c */
    public final void m41858c() throws InterruptedException {
        List<? extends InterfaceFutureC10017x<? extends V>> list = this.f39523a;
        if (list == null || isDone()) {
            return;
        }
        for (InterfaceFutureC10017x<? extends V> interfaceFutureC10017x : list) {
            while (!interfaceFutureC10017x.isDone()) {
                try {
                    interfaceFutureC10017x.get();
                } catch (Error e10) {
                    throw e10;
                } catch (InterruptedException e11) {
                    throw e11;
                } catch (Throwable unused) {
                    if (this.f39525c) {
                        return;
                    }
                }
            }
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        List<? extends InterfaceFutureC10017x<? extends V>> list = this.f39523a;
        if (list != null) {
            Iterator<? extends InterfaceFutureC10017x<? extends V>> it = list.iterator();
            while (it.hasNext()) {
                it.next().cancel(z10);
            }
        }
        return this.f39527e.cancel(z10);
    }

    @Override // java.util.concurrent.Future
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public List<V> get() throws InterruptedException {
        m41858c();
        return this.f39527e.get();
    }

    @Override // java.util.concurrent.Future
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public List<V> get(long j10, TimeUnit timeUnit) {
        return this.f39527e.get(j10, timeUnit);
    }

    /* JADX INFO: renamed from: f */
    public final void m41861f(Executor executor) {
        mo39979a(new b(), C10212c.m40915b());
        if (this.f39523a.isEmpty()) {
            this.f39528f.m49680c(new ArrayList(this.f39524b));
            return;
        }
        for (int i10 = 0; i10 < this.f39523a.size(); i10++) {
            this.f39524b.add(null);
        }
        List<? extends InterfaceFutureC10017x<? extends V>> list = this.f39523a;
        for (int i11 = 0; i11 < list.size(); i11++) {
            InterfaceFutureC10017x<? extends V> interfaceFutureC10017x = list.get(i11);
            interfaceFutureC10017x.mo39979a(new c(i11, interfaceFutureC10017x), executor);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m41862g(int i10, Future<? extends V> future) {
        C13018c.a<List<V>> aVar;
        ArrayList arrayList;
        List<V> list = this.f39524b;
        if (isDone() || list == null) {
            C12778g.m48590j(this.f39525c, "Future was done before all dependencies completed");
            return;
        }
        try {
            try {
                try {
                    try {
                        try {
                            C12778g.m48590j(future.isDone(), "Tried to set value from future which is not done");
                            list.set(i10, (V) C10577n.m41842m(future));
                            int iDecrementAndGet = this.f39526d.decrementAndGet();
                            C12778g.m48590j(iDecrementAndGet >= 0, "Less than 0 remaining futures");
                            if (iDecrementAndGet == 0) {
                                List<V> list2 = this.f39524b;
                                if (list2 != null) {
                                    this.f39528f.m49680c(new ArrayList(list2));
                                } else {
                                    C12778g.m48589i(isDone());
                                }
                            }
                        } catch (ExecutionException e10) {
                            if (this.f39525c) {
                                this.f39528f.m49683f(e10.getCause());
                            }
                            int iDecrementAndGet2 = this.f39526d.decrementAndGet();
                            C12778g.m48590j(iDecrementAndGet2 >= 0, "Less than 0 remaining futures");
                            if (iDecrementAndGet2 == 0) {
                                List<V> list3 = this.f39524b;
                                if (list3 != null) {
                                    aVar = this.f39528f;
                                    arrayList = new ArrayList(list3);
                                    aVar.m49680c(arrayList);
                                    return;
                                }
                                C12778g.m48589i(isDone());
                            }
                        }
                    } catch (CancellationException unused) {
                        if (this.f39525c) {
                            cancel(false);
                        }
                        int iDecrementAndGet3 = this.f39526d.decrementAndGet();
                        C12778g.m48590j(iDecrementAndGet3 >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet3 == 0) {
                            List<V> list4 = this.f39524b;
                            if (list4 != null) {
                                aVar = this.f39528f;
                                arrayList = new ArrayList(list4);
                                aVar.m49680c(arrayList);
                                return;
                            }
                            C12778g.m48589i(isDone());
                        }
                    }
                } catch (Error e11) {
                    this.f39528f.m49683f(e11);
                    int iDecrementAndGet4 = this.f39526d.decrementAndGet();
                    C12778g.m48590j(iDecrementAndGet4 >= 0, "Less than 0 remaining futures");
                    if (iDecrementAndGet4 == 0) {
                        List<V> list5 = this.f39524b;
                        if (list5 != null) {
                            aVar = this.f39528f;
                            arrayList = new ArrayList(list5);
                            aVar.m49680c(arrayList);
                            return;
                        }
                        C12778g.m48589i(isDone());
                    }
                }
            } catch (RuntimeException e12) {
                if (this.f39525c) {
                    this.f39528f.m49683f(e12);
                }
                int iDecrementAndGet5 = this.f39526d.decrementAndGet();
                C12778g.m48590j(iDecrementAndGet5 >= 0, "Less than 0 remaining futures");
                if (iDecrementAndGet5 == 0) {
                    List<V> list6 = this.f39524b;
                    if (list6 != null) {
                        aVar = this.f39528f;
                        arrayList = new ArrayList(list6);
                        aVar.m49680c(arrayList);
                        return;
                    }
                    C12778g.m48589i(isDone());
                }
            }
        } catch (Throwable th2) {
            int iDecrementAndGet6 = this.f39526d.decrementAndGet();
            C12778g.m48590j(iDecrementAndGet6 >= 0, "Less than 0 remaining futures");
            if (iDecrementAndGet6 == 0) {
                List<V> list7 = this.f39524b;
                if (list7 != null) {
                    this.f39528f.m49680c(new ArrayList(list7));
                } else {
                    C12778g.m48589i(isDone());
                }
            }
            throw th2;
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f39527e.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f39527e.isDone();
    }
}
