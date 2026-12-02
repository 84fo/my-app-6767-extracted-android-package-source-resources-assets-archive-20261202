package p579y1;

import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: y1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C13018c {

    /* JADX INFO: renamed from: y1.c$a */
    public static final class a<T> {

        /* JADX INFO: renamed from: a */
        public Object f47713a;

        /* JADX INFO: renamed from: b */
        public d<T> f47714b;

        /* JADX INFO: renamed from: c */
        public C13021f<Void> f47715c = C13021f.m49691B();

        /* JADX INFO: renamed from: d */
        public boolean f47716d;

        /* JADX INFO: renamed from: a */
        public void m49678a(@NonNull Runnable runnable, @NonNull Executor executor) {
            C13021f<Void> c13021f = this.f47715c;
            if (c13021f != null) {
                c13021f.mo39979a(runnable, executor);
            }
        }

        /* JADX INFO: renamed from: b */
        public void m49679b() {
            this.f47713a = null;
            this.f47714b = null;
            this.f47715c.mo49666x(null);
        }

        /* JADX INFO: renamed from: c */
        public boolean m49680c(T t8) {
            this.f47716d = true;
            d<T> dVar = this.f47714b;
            boolean z10 = dVar != null && dVar.m49685d(t8);
            if (z10) {
                m49682e();
            }
            return z10;
        }

        /* JADX INFO: renamed from: d */
        public boolean m49681d() {
            this.f47716d = true;
            d<T> dVar = this.f47714b;
            boolean z10 = dVar != null && dVar.m49684c(true);
            if (z10) {
                m49682e();
            }
            return z10;
        }

        /* JADX INFO: renamed from: e */
        public final void m49682e() {
            this.f47713a = null;
            this.f47714b = null;
            this.f47715c = null;
        }

        /* JADX INFO: renamed from: f */
        public boolean m49683f(@NonNull Throwable th2) {
            this.f47716d = true;
            d<T> dVar = this.f47714b;
            boolean z10 = dVar != null && dVar.m49686e(th2);
            if (z10) {
                m49682e();
            }
            return z10;
        }

        public void finalize() {
            C13021f<Void> c13021f;
            d<T> dVar = this.f47714b;
            if (dVar != null && !dVar.isDone()) {
                dVar.m49686e(new b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f47713a));
            }
            if (this.f47716d || (c13021f = this.f47715c) == null) {
                return;
            }
            c13021f.mo49666x(null);
        }
    }

    /* JADX INFO: renamed from: y1.c$b */
    public static final class b extends Throwable {
        public b(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: renamed from: y1.c$c */
    public interface c<T> {
        /* JADX INFO: renamed from: a */
        Object mo18588a(@NonNull a<T> aVar);
    }

    /* JADX INFO: renamed from: y1.c$d */
    public static final class d<T> implements InterfaceFutureC10017x<T> {

        /* JADX INFO: renamed from: a */
        public final WeakReference<a<T>> f47717a;

        /* JADX INFO: renamed from: b */
        public final AbstractC13016a<T> f47718b = new a();

        /* JADX INFO: renamed from: y1.c$d$a */
        public class a extends AbstractC13016a<T> {
            public a() {
            }

            @Override // p579y1.AbstractC13016a
            /* JADX INFO: renamed from: u */
            public String mo49664u() {
                a<T> aVar = d.this.f47717a.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.f47713a + "]";
            }
        }

        public d(a<T> aVar) {
            this.f47717a = new WeakReference<>(aVar);
        }

        @Override // pe.InterfaceFutureC10017x
        /* JADX INFO: renamed from: a */
        public void mo39979a(@NonNull Runnable runnable, @NonNull Executor executor) {
            this.f47718b.mo39979a(runnable, executor);
        }

        /* JADX INFO: renamed from: c */
        public boolean m49684c(boolean z10) {
            return this.f47718b.cancel(z10);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            a<T> aVar = this.f47717a.get();
            boolean zCancel = this.f47718b.cancel(z10);
            if (zCancel && aVar != null) {
                aVar.m49679b();
            }
            return zCancel;
        }

        /* JADX INFO: renamed from: d */
        public boolean m49685d(T t8) {
            return this.f47718b.mo49666x(t8);
        }

        /* JADX INFO: renamed from: e */
        public boolean m49686e(Throwable th2) {
            return this.f47718b.mo49667y(th2);
        }

        @Override // java.util.concurrent.Future
        public T get() {
            return this.f47718b.get();
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f47718b.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f47718b.isDone();
        }

        public String toString() {
            return this.f47718b.toString();
        }

        @Override // java.util.concurrent.Future
        public T get(long j10, @NonNull TimeUnit timeUnit) {
            return this.f47718b.get(j10, timeUnit);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static <T> InterfaceFutureC10017x<T> m49677a(@NonNull c<T> cVar) {
        a<T> aVar = new a<>();
        d<T> dVar = new d<>(aVar);
        aVar.f47714b = dVar;
        aVar.f47713a = cVar.getClass();
        try {
            Object objMo18588a = cVar.mo18588a(aVar);
            if (objMo18588a == null) {
                return dVar;
            }
            aVar.f47713a = objMo18588a;
            return dVar;
        } catch (Exception e10) {
            dVar.m49686e(e10);
            return dVar;
        }
    }
}
