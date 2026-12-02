package p151g7;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import p454t7.C11196e;
import p454t7.ThreadFactoryC11197f;

/* JADX INFO: renamed from: g7.s0 */
/* JADX INFO: loaded from: classes3.dex */
public class C5753s0<T> {

    /* JADX INFO: renamed from: e */
    public static Executor f22758e;

    /* JADX INFO: renamed from: a */
    public final Set<InterfaceC5739l0<T>> f22759a;

    /* JADX INFO: renamed from: b */
    public final Set<InterfaceC5739l0<Throwable>> f22760b;

    /* JADX INFO: renamed from: c */
    public final Handler f22761c;

    /* JADX INFO: renamed from: d */
    public volatile C5747p0<T> f22762d;

    /* JADX INFO: renamed from: g7.s0$a */
    public static class a<T> extends FutureTask<C5747p0<T>> {

        /* JADX INFO: renamed from: a */
        public C5753s0<T> f22763a;

        public a(C5753s0<T> c5753s0, Callable<C5747p0<T>> callable) {
            super(callable);
            this.f22763a = c5753s0;
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            try {
                if (isCancelled()) {
                    return;
                }
                try {
                    this.f22763a.m25941l(get());
                } catch (InterruptedException | ExecutionException e10) {
                    this.f22763a.m25941l(new C5747p0(e10));
                }
            } finally {
                this.f22763a = null;
            }
        }
    }

    static {
        if ("true".equals(System.getProperty("lottie.testing.directExecutor"))) {
            f22758e = new Executor() { // from class: g7.q0
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    runnable.run();
                }
            };
        } else {
            f22758e = Executors.newCachedThreadPool(new ThreadFactoryC11197f());
        }
    }

    public C5753s0(Callable<C5747p0<T>> callable) {
        this(callable, false);
    }

    /* JADX INFO: renamed from: c */
    public synchronized C5753s0<T> m25932c(InterfaceC5739l0<Throwable> interfaceC5739l0) {
        try {
            C5747p0<T> c5747p0 = this.f22762d;
            if (c5747p0 != null && c5747p0.m25892a() != null) {
                interfaceC5739l0.onResult(c5747p0.m25892a());
            }
            this.f22760b.add(interfaceC5739l0);
        } catch (Throwable th2) {
            throw th2;
        }
        return this;
    }

    /* JADX INFO: renamed from: d */
    public synchronized C5753s0<T> m25933d(InterfaceC5739l0<T> interfaceC5739l0) {
        try {
            C5747p0<T> c5747p0 = this.f22762d;
            if (c5747p0 != null && c5747p0.m25893b() != null) {
                interfaceC5739l0.onResult(c5747p0.m25893b());
            }
            this.f22759a.add(interfaceC5739l0);
        } catch (Throwable th2) {
            throw th2;
        }
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C5747p0<T> m25934e() {
        return this.f22762d;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m25935f(Throwable th2) {
        ArrayList arrayList = new ArrayList(this.f22760b);
        if (arrayList.isEmpty()) {
            C11196e.m44057d("Lottie encountered an error but no failure listener was added:", th2);
            return;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((InterfaceC5739l0) obj).onResult(th2);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m25936g() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m25937h();
        } else {
            this.f22761c.post(new Runnable() { // from class: g7.r0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f22755a.m25937h();
                }
            });
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m25937h() {
        C5747p0<T> c5747p0 = this.f22762d;
        if (c5747p0 == null) {
            return;
        }
        if (c5747p0.m25893b() != null) {
            m25938i(c5747p0.m25893b());
        } else {
            m25935f(c5747p0.m25892a());
        }
    }

    /* JADX INFO: renamed from: i */
    public final synchronized void m25938i(T t8) {
        ArrayList arrayList = new ArrayList(this.f22759a);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((InterfaceC5739l0) obj).onResult(t8);
        }
    }

    /* JADX INFO: renamed from: j */
    public synchronized C5753s0<T> m25939j(InterfaceC5739l0<Throwable> interfaceC5739l0) {
        this.f22760b.remove(interfaceC5739l0);
        return this;
    }

    /* JADX INFO: renamed from: k */
    public synchronized C5753s0<T> m25940k(InterfaceC5739l0<T> interfaceC5739l0) {
        this.f22759a.remove(interfaceC5739l0);
        return this;
    }

    /* JADX INFO: renamed from: l */
    public final void m25941l(C5747p0<T> c5747p0) {
        if (this.f22762d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f22762d = c5747p0;
        m25936g();
    }

    public C5753s0(T t8) {
        this.f22759a = new LinkedHashSet(1);
        this.f22760b = new LinkedHashSet(1);
        this.f22761c = new Handler(Looper.getMainLooper());
        this.f22762d = null;
        m25941l(new C5747p0<>(t8));
    }

    public C5753s0(Callable<C5747p0<T>> callable, boolean z10) {
        this.f22759a = new LinkedHashSet(1);
        this.f22760b = new LinkedHashSet(1);
        this.f22761c = new Handler(Looper.getMainLooper());
        this.f22762d = null;
        if (z10) {
            try {
                m25941l(callable.call());
                return;
            } catch (Throwable th2) {
                m25941l(new C5747p0<>(th2));
                return;
            }
        }
        f22758e.execute(new a(this, callable));
    }
}
