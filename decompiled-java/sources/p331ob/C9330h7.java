package p331ob;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.h7 */
/* JADX INFO: loaded from: classes.dex */
public final class C9330h7 extends AbstractC9466p8 {

    /* JADX INFO: renamed from: k */
    public static final AtomicLong f35429k = new AtomicLong(Long.MIN_VALUE);

    /* JADX INFO: renamed from: c */
    public C9313g7 f35430c;

    /* JADX INFO: renamed from: d */
    public C9313g7 f35431d;

    /* JADX INFO: renamed from: e */
    public final PriorityBlockingQueue f35432e;

    /* JADX INFO: renamed from: f */
    public final BlockingQueue f35433f;

    /* JADX INFO: renamed from: g */
    public final Thread.UncaughtExceptionHandler f35434g;

    /* JADX INFO: renamed from: h */
    public final Thread.UncaughtExceptionHandler f35435h;

    /* JADX INFO: renamed from: i */
    public final Object f35436i;

    /* JADX INFO: renamed from: j */
    public final Semaphore f35437j;

    public C9330h7(C9397l7 c9397l7) {
        super(c9397l7);
        this.f35436i = new Object();
        this.f35437j = new Semaphore(2);
        this.f35432e = new PriorityBlockingQueue();
        this.f35433f = new LinkedBlockingQueue();
        this.f35434g = new C9279e7(this, "Thread death: Uncaught exception on worker thread");
        this.f35435h = new C9279e7(this, "Thread death: Uncaught exception on network thread");
    }

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ void m37940A(C9313g7 c9313g7) {
        this.f35431d = null;
    }

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ Object m37941B() {
        return this.f35436i;
    }

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ Semaphore m37942C() {
        return this.f35437j;
    }

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ boolean m37943D() {
        return false;
    }

    /* JADX INFO: renamed from: F */
    public final void m37944F(C9296f7 c9296f7) {
        synchronized (this.f35436i) {
            try {
                PriorityBlockingQueue priorityBlockingQueue = this.f35432e;
                priorityBlockingQueue.add(c9296f7);
                C9313g7 c9313g7 = this.f35430c;
                if (c9313g7 == null) {
                    C9313g7 c9313g8 = new C9313g7(this, "Measurement Worker", priorityBlockingQueue);
                    this.f35430c = c9313g8;
                    c9313g8.setUncaughtExceptionHandler(this.f35434g);
                    this.f35430c.start();
                } else {
                    c9313g7.m37826a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p331ob.C9449o8
    /* JADX INFO: renamed from: g */
    public final void mo37945g() {
        if (Thread.currentThread() != this.f35431d) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    @Override // p331ob.C9449o8
    /* JADX INFO: renamed from: h */
    public final void mo37719h() {
        if (Thread.currentThread() != this.f35430c) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // p331ob.AbstractC9466p8
    /* JADX INFO: renamed from: i */
    public final boolean mo37564i() {
        return false;
    }

    /* JADX INFO: renamed from: o */
    public final void m37946o() {
        if (Thread.currentThread() == this.f35430c) {
            throw new IllegalStateException("Call not expected from worker thread");
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m37947p() {
        return Thread.currentThread() == this.f35430c;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m37948q() {
        return Thread.currentThread() == this.f35431d;
    }

    /* JADX INFO: renamed from: r */
    public final Future m37949r(Callable callable) {
        m38143l();
        C9177s.m37507l(callable);
        C9296f7 c9296f7 = new C9296f7(this, callable, false, "Task exception on worker thread");
        if (Thread.currentThread() != this.f35430c) {
            m37944F(c9296f7);
            return c9296f7;
        }
        if (!this.f35432e.isEmpty()) {
            this.f35744a.mo38001a().m37624r().m38561a("Callable skipped the worker queue.");
        }
        c9296f7.run();
        return c9296f7;
    }

    /* JADX INFO: renamed from: s */
    public final Future m37950s(Callable callable) {
        m38143l();
        C9177s.m37507l(callable);
        C9296f7 c9296f7 = new C9296f7(this, callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.f35430c) {
            c9296f7.run();
            return c9296f7;
        }
        m37944F(c9296f7);
        return c9296f7;
    }

    /* JADX INFO: renamed from: t */
    public final void m37951t(Runnable runnable) {
        m38143l();
        C9177s.m37507l(runnable);
        m37944F(new C9296f7(this, runnable, false, "Task exception on worker thread"));
    }

    /* JADX INFO: renamed from: u */
    public final Object m37952u(AtomicReference atomicReference, long j10, String str, Runnable runnable) {
        synchronized (atomicReference) {
            this.f35744a.mo38002b().m37951t(runnable);
            try {
                atomicReference.wait(j10);
            } catch (InterruptedException unused) {
                C9625z5 c9625z5M37624r = this.f35744a.mo38001a().m37624r();
                StringBuilder sb2 = new StringBuilder(str.length() + 24);
                sb2.append("Interrupted waiting for ");
                sb2.append(str);
                c9625z5M37624r.m38561a(sb2.toString());
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            this.f35744a.mo38001a().m37624r().m38561a("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    /* JADX INFO: renamed from: v */
    public final void m37953v(Runnable runnable) {
        m38143l();
        C9177s.m37507l(runnable);
        m37944F(new C9296f7(this, runnable, true, "Task exception on worker thread"));
    }

    /* JADX INFO: renamed from: w */
    public final void m37954w(Runnable runnable) {
        m38143l();
        C9177s.m37507l(runnable);
        C9296f7 c9296f7 = new C9296f7(this, runnable, false, "Task exception on network thread");
        synchronized (this.f35436i) {
            try {
                BlockingQueue blockingQueue = this.f35433f;
                blockingQueue.add(c9296f7);
                C9313g7 c9313g7 = this.f35431d;
                if (c9313g7 == null) {
                    C9313g7 c9313g8 = new C9313g7(this, "Measurement Network", blockingQueue);
                    this.f35431d = c9313g8;
                    c9313g8.setUncaughtExceptionHandler(this.f35435h);
                    this.f35431d.start();
                } else {
                    c9313g7.m37826a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ C9313g7 m37955x() {
        return this.f35430c;
    }

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ void m37956y(C9313g7 c9313g7) {
        this.f35430c = null;
    }

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ C9313g7 m37957z() {
        return this.f35431d;
    }
}
