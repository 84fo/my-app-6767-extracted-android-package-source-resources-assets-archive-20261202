package pf;

import android.annotation.SuppressLint;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p579y1.AbstractC13016a;

/* JADX INFO: renamed from: pf.p */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"RestrictedApi"})
public class ScheduledFutureC10036p<V> extends AbstractC13016a<V> implements ScheduledFuture<V> {

    /* JADX INFO: renamed from: h */
    public final ScheduledFuture<?> f37771h;

    /* JADX INFO: renamed from: pf.p$a */
    public class a implements b<V> {
        public a() {
        }

        @Override // pf.ScheduledFutureC10036p.b
        /* JADX INFO: renamed from: a */
        public void mo40101a(Throwable th2) {
            ScheduledFutureC10036p.this.mo49667y(th2);
        }

        @Override // pf.ScheduledFutureC10036p.b
        public void set(V v8) {
            ScheduledFutureC10036p.this.mo49666x(v8);
        }
    }

    /* JADX INFO: renamed from: pf.p$b */
    public interface b<T> {
        /* JADX INFO: renamed from: a */
        void mo40101a(Throwable th2);

        void set(T t8);
    }

    /* JADX INFO: renamed from: pf.p$c */
    public interface c<T> {
        /* JADX INFO: renamed from: a */
        ScheduledFuture<?> mo40084a(b<T> bVar);
    }

    public ScheduledFutureC10036p(c<V> cVar) {
        this.f37771h = cVar.mo40084a(new a());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public int compareTo(Delayed delayed) {
        return this.f37771h.compareTo(delayed);
    }

    @Override // p579y1.AbstractC13016a
    /* JADX INFO: renamed from: d */
    public void mo40100d() {
        this.f37771h.cancel(m49661A());
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit timeUnit) {
        return this.f37771h.getDelay(timeUnit);
    }
}
