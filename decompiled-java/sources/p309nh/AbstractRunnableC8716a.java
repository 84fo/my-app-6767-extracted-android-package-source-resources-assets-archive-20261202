package p309nh;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p340ok.C9721q;

/* JADX INFO: renamed from: nh.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractRunnableC8716a<T> implements Runnable {

    /* JADX INFO: renamed from: a */
    public AtomicBoolean f33203a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    public AtomicInteger f33204b = new AtomicInteger(0);

    /* JADX INFO: renamed from: c */
    public T f33205c;

    /* JADX INFO: renamed from: d */
    public ScheduledExecutorService f33206d;

    /* JADX INFO: renamed from: e */
    public ScheduledFuture<?> f33207e;

    /* JADX INFO: renamed from: f */
    public String f33208f;

    public AbstractRunnableC8716a(String str) {
        this.f33208f = str;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo21240a(T t8);

    /* JADX INFO: renamed from: b */
    public final ScheduledExecutorService m35716b() {
        if (this.f33206d == null) {
            this.f33206d = Executors.newSingleThreadScheduledExecutor();
        }
        return this.f33206d;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized T m35717c() {
        return this.f33205c;
    }

    /* JADX INFO: renamed from: d */
    public final void m35718d(long j10) {
        this.f33207e = m35716b().schedule(this, j10, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m35719e(T t8) {
        try {
            if (!this.f33203a.get() && (mo21242g() <= 0 || this.f33204b.incrementAndGet() < mo21242g())) {
                long jMo21241f = mo21241f();
                if (jMo21241f <= 0) {
                    mo21240a(t8);
                    return;
                }
                C9721q.m38948h(this.f33208f, "queue value: " + t8);
                this.f33205c = t8;
                if (this.f33207e == null) {
                    m35718d(jMo21241f);
                }
                return;
            }
            ScheduledFuture<?> scheduledFuture = this.f33207e;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            this.f33205c = t8;
            C9721q.m38948h(this.f33208f, "set immediately: " + t8);
            mo21240a(t8);
            this.f33203a.set(true);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f */
    public abstract long mo21241f();

    /* JADX INFO: renamed from: g */
    public abstract int mo21242g();

    @Override // java.lang.Runnable
    public synchronized void run() {
        mo21240a(m35717c());
        this.f33203a.set(true);
    }
}
