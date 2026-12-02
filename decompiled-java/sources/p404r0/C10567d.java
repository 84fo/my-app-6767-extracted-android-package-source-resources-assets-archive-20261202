package p404r0;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import p446t.InterfaceC11160a;
import p549x2.C12778g;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: r0.d */
/* JADX INFO: loaded from: classes.dex */
public class C10567d<V> implements InterfaceFutureC10017x<V> {

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC10017x<V> f39490a;

    /* JADX INFO: renamed from: b */
    public C13018c.a<V> f39491b;

    /* JADX INFO: renamed from: r0.d$a */
    public class a implements C13018c.c<V> {
        public a() {
        }

        @Override // p579y1.C13018c.c
        /* JADX INFO: renamed from: a */
        public Object mo18588a(C13018c.a<V> aVar) {
            C12778g.m48590j(C10567d.this.f39491b == null, "The result can only set once!");
            C10567d.this.f39491b = aVar;
            return "FutureChain[" + C10567d.this + "]";
        }
    }

    public C10567d(InterfaceFutureC10017x<V> interfaceFutureC10017x) {
        this.f39490a = (InterfaceFutureC10017x) C12778g.m48587g(interfaceFutureC10017x);
    }

    /* JADX INFO: renamed from: c */
    public static <V> C10567d<V> m41825c(InterfaceFutureC10017x<V> interfaceFutureC10017x) {
        return interfaceFutureC10017x instanceof C10567d ? (C10567d) interfaceFutureC10017x : new C10567d<>(interfaceFutureC10017x);
    }

    @Override // pe.InterfaceFutureC10017x
    /* JADX INFO: renamed from: a */
    public void mo39979a(Runnable runnable, Executor executor) {
        this.f39490a.mo39979a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return this.f39490a.cancel(z10);
    }

    /* JADX INFO: renamed from: d */
    public boolean m41826d(V v8) {
        C13018c.a<V> aVar = this.f39491b;
        if (aVar != null) {
            return aVar.m49680c(v8);
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public boolean m41827e(Throwable th2) {
        C13018c.a<V> aVar = this.f39491b;
        if (aVar != null) {
            return aVar.m49683f(th2);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final <T> C10567d<T> m41828f(InterfaceC11160a<? super V, T> interfaceC11160a, Executor executor) {
        return (C10567d) C10577n.m41853x(this, interfaceC11160a, executor);
    }

    /* JADX INFO: renamed from: g */
    public final <T> C10567d<T> m41829g(InterfaceC10564a<? super V, T> interfaceC10564a, Executor executor) {
        return (C10567d) C10577n.m41854y(this, interfaceC10564a, executor);
    }

    @Override // java.util.concurrent.Future
    public V get() {
        return this.f39490a.get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f39490a.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f39490a.isDone();
    }

    @Override // java.util.concurrent.Future
    public V get(long j10, TimeUnit timeUnit) {
        return this.f39490a.get(j10, timeUnit);
    }

    public C10567d() {
        this.f39490a = C13018c.m49677a(new a());
    }
}
