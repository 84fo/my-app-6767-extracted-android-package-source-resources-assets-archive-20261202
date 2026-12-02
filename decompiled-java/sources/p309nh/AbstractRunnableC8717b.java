package p309nh;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p340ok.C9721q;

/* JADX INFO: renamed from: nh.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractRunnableC8717b<T> implements Runnable {

    /* JADX INFO: renamed from: a */
    public T f33209a;

    /* JADX INFO: renamed from: b */
    public ScheduledExecutorService f33210b;

    /* JADX INFO: renamed from: c */
    public ScheduledFuture<?> f33211c;

    /* JADX INFO: renamed from: d */
    public String f33212d;

    public AbstractRunnableC8717b(String str) {
        this.f33212d = str;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo15610a(T t8);

    /* JADX INFO: renamed from: b */
    public final ScheduledExecutorService m35720b() {
        if (this.f33210b == null) {
            this.f33210b = Executors.newSingleThreadScheduledExecutor();
        }
        return this.f33210b;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized T m35721c() {
        return this.f33209a;
    }

    /* JADX INFO: renamed from: d */
    public final void m35722d(long j10) {
        this.f33211c = m35720b().schedule(this, j10, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: e */
    public void m35723e(T t8, long j10) {
        ScheduledFuture<?> scheduledFuture = this.f33211c;
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            this.f33211c.cancel(true);
        }
        if (j10 <= 0) {
            mo15610a(t8);
            return;
        }
        C9721q.m38948h(this.f33212d, "queue value: " + t8);
        this.f33209a = t8;
        m35722d(j10);
    }

    @Override // java.lang.Runnable
    public void run() {
        mo15610a(m35721c());
    }
}
