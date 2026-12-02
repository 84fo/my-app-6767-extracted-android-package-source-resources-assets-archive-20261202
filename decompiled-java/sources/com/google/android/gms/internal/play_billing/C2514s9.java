package com.google.android.gms.internal.play_billing;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.s9 */
/* JADX INFO: loaded from: classes.dex */
public class C2514s9 implements InterfaceFutureC2397i2 {

    /* JADX INFO: renamed from: d */
    public static final boolean f9547d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e */
    public static final Logger f9548e = Logger.getLogger(C2514s9.class.getName());

    /* JADX INFO: renamed from: f */
    public static final AbstractC2561x1 f9549f;

    /* JADX INFO: renamed from: g */
    public static final Object f9550g;

    /* JADX INFO: renamed from: a */
    public volatile Object f9551a;

    /* JADX INFO: renamed from: b */
    public volatile C2422k5 f9552b;

    /* JADX INFO: renamed from: c */
    public volatile C2492q9 f9553c;

    static {
        AbstractC2561x1 c2382g9;
        try {
            c2382g9 = new C2369f7(AtomicReferenceFieldUpdater.newUpdater(C2492q9.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C2492q9.class, C2492q9.class, "b"), AtomicReferenceFieldUpdater.newUpdater(C2514s9.class, C2492q9.class, "c"), AtomicReferenceFieldUpdater.newUpdater(C2514s9.class, C2422k5.class, "b"), AtomicReferenceFieldUpdater.newUpdater(C2514s9.class, Object.class, "a"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            c2382g9 = new C2382g9();
        }
        Throwable th3 = th;
        f9549f = c2382g9;
        if (th3 != null) {
            f9548e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th3);
        }
        f9550g = new Object();
    }

    /* JADX INFO: renamed from: d */
    public static void m12105d(C2514s9 c2514s9) {
        C2492q9 c2492q9;
        AbstractC2561x1 abstractC2561x1;
        C2422k5 c2422k5;
        do {
            c2492q9 = c2514s9.f9553c;
            abstractC2561x1 = f9549f;
        } while (!abstractC2561x1.mo11791e(c2514s9, c2492q9, C2492q9.f9376c));
        while (c2492q9 != null) {
            Thread thread = c2492q9.f9377a;
            if (thread != null) {
                c2492q9.f9377a = null;
                LockSupport.unpark(thread);
            }
            c2492q9 = c2492q9.f9378b;
        }
        do {
            c2422k5 = c2514s9.f9552b;
        } while (!abstractC2561x1.mo11789c(c2514s9, c2422k5, C2422k5.f9236d));
        C2422k5 c2422k6 = null;
        while (c2422k5 != null) {
            C2422k5 c2422k7 = c2422k5.f9239c;
            c2422k5.f9239c = c2422k6;
            c2422k6 = c2422k5;
            c2422k5 = c2422k7;
        }
        while (c2422k6 != null) {
            Runnable runnable = c2422k6.f9237a;
            C2422k5 c2422k8 = c2422k6.f9239c;
            if (runnable instanceof RunnableC2370f8) {
                throw null;
            }
            m12106g(runnable, c2422k6.f9238b);
            c2422k6 = c2422k8;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m12106g(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f9548e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e10);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final Object m12107i(Object obj) throws ExecutionException {
        if (obj instanceof C2485q2) {
            Throwable th2 = ((C2485q2) obj).f9374a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th2);
            throw cancellationException;
        }
        if (obj instanceof C2443m4) {
            throw new ExecutionException(((C2443m4) obj).f9326a);
        }
        if (obj == f9550g) {
            return null;
        }
        return obj;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC2397i2
    /* JADX INFO: renamed from: b */
    public final void mo11798b(Runnable runnable, Executor executor) {
        executor.getClass();
        C2422k5 c2422k5 = this.f9552b;
        C2422k5 c2422k6 = C2422k5.f9236d;
        if (c2422k5 != c2422k6) {
            C2422k5 c2422k7 = new C2422k5(runnable, executor);
            do {
                c2422k7.f9239c = c2422k5;
                if (f9549f.mo11789c(this, c2422k5, c2422k7)) {
                    return;
                } else {
                    c2422k5 = this.f9552b;
                }
            } while (c2422k5 != c2422k6);
        }
        m12106g(runnable, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public String mo12108c() {
        if (this.f9551a instanceof RunnableC2370f8) {
            return "setFuture=[null]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        C2485q2 c2485q2;
        Object obj = this.f9551a;
        if ((obj instanceof RunnableC2370f8) | (obj == null)) {
            if (f9547d) {
                c2485q2 = new C2485q2(z10, new CancellationException("Future.cancel() was called."));
            } else {
                c2485q2 = z10 ? C2485q2.f9372b : C2485q2.f9373c;
            }
            while (!f9549f.mo11790d(this, obj, c2485q2)) {
                obj = this.f9551a;
                if (!(obj instanceof RunnableC2370f8)) {
                }
            }
            m12105d(this);
            if (obj instanceof RunnableC2370f8) {
                throw null;
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public boolean mo12109e(Object obj) {
        if (obj == null) {
            obj = f9550g;
        }
        if (!f9549f.mo11790d(this, null, obj)) {
            return false;
        }
        m12105d(this);
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m12110f(StringBuilder sb2) {
        V v8;
        boolean z10 = false;
        while (true) {
            try {
                try {
                    v8 = get();
                    break;
                } catch (InterruptedException unused) {
                    z10 = true;
                } catch (Throwable th2) {
                    if (z10) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            } catch (CancellationException unused2) {
                sb2.append("CANCELLED");
                return;
            } catch (RuntimeException e10) {
                sb2.append("UNKNOWN, cause=[");
                sb2.append(e10.getClass());
                sb2.append(" thrown from get()]");
                return;
            } catch (ExecutionException e11) {
                sb2.append("FAILURE, cause=[");
                sb2.append(e11.getCause());
                sb2.append("]");
                return;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        sb2.append("SUCCESS, result=[");
        sb2.append(v8 == this ? "this future" : String.valueOf(v8));
        sb2.append("]");
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f9551a;
        if ((obj2 != null) && (!(obj2 instanceof RunnableC2370f8))) {
            return m12107i(obj2);
        }
        C2492q9 c2492q9 = this.f9553c;
        C2492q9 c2492q10 = C2492q9.f9376c;
        if (c2492q9 != c2492q10) {
            C2492q9 c2492q11 = new C2492q9();
            do {
                AbstractC2561x1 abstractC2561x1 = f9549f;
                abstractC2561x1.mo11787a(c2492q11, c2492q9);
                if (abstractC2561x1.mo11791e(this, c2492q9, c2492q11)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            m12111h(c2492q11);
                            throw new InterruptedException();
                        }
                        obj = this.f9551a;
                    } while (!((obj != null) & (!(obj instanceof RunnableC2370f8))));
                    return m12107i(obj);
                }
                c2492q9 = this.f9553c;
            } while (c2492q9 != c2492q10);
        }
        return m12107i(this.f9551a);
    }

    /* JADX INFO: renamed from: h */
    public final void m12111h(C2492q9 c2492q9) {
        c2492q9.f9377a = null;
        while (true) {
            C2492q9 c2492q10 = this.f9553c;
            if (c2492q10 != C2492q9.f9376c) {
                C2492q9 c2492q11 = null;
                while (c2492q10 != null) {
                    C2492q9 c2492q12 = c2492q10.f9378b;
                    if (c2492q10.f9377a != null) {
                        c2492q11 = c2492q10;
                    } else if (c2492q11 != null) {
                        c2492q11.f9378b = c2492q12;
                        if (c2492q11.f9377a == null) {
                        }
                    } else if (!f9549f.mo11791e(this, c2492q10, c2492q12)) {
                    }
                    c2492q10 = c2492q12;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f9551a instanceof C2485q2;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f9551a;
        return (obj != null) & (!(obj instanceof RunnableC2370f8));
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (this.f9551a instanceof C2485q2) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            m12110f(sb2);
        } else {
            try {
                strConcat = mo12108c();
            } catch (RuntimeException e10) {
                strConcat = "Exception thrown from implementation: ".concat(String.valueOf(e10.getClass()));
            }
            if (strConcat != null && !strConcat.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(strConcat);
                sb2.append("]");
            } else if (isDone()) {
                m12110f(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        boolean z10;
        long nanos = timeUnit.toNanos(j10);
        if (!Thread.interrupted()) {
            Object obj = this.f9551a;
            if ((obj != null) & (!(obj instanceof RunnableC2370f8))) {
                return m12107i(obj);
            }
            long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                C2492q9 c2492q9 = this.f9553c;
                C2492q9 c2492q10 = C2492q9.f9376c;
                if (c2492q9 != c2492q10) {
                    C2492q9 c2492q11 = new C2492q9();
                    z10 = true;
                    while (true) {
                        AbstractC2561x1 abstractC2561x1 = f9549f;
                        abstractC2561x1.mo11787a(c2492q11, c2492q9);
                        if (abstractC2561x1.mo11791e(this, c2492q9, c2492q11)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f9551a;
                                    if ((obj2 != null) & (!(obj2 instanceof RunnableC2370f8))) {
                                        return m12107i(obj2);
                                    }
                                    nanos = jNanoTime - System.nanoTime();
                                } else {
                                    m12111h(c2492q11);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            m12111h(c2492q11);
                            break;
                        }
                        c2492q9 = this.f9553c;
                        if (c2492q9 == c2492q10) {
                        }
                    }
                }
                return m12107i(this.f9551a);
            }
            z10 = true;
            while (nanos > 0) {
                Object obj3 = this.f9551a;
                if ((obj3 != null ? z10 : false) & (!(obj3 instanceof RunnableC2370f8))) {
                    return m12107i(obj3);
                }
                if (!Thread.interrupted()) {
                    nanos = jNanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String string = toString();
            String string2 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = string2.toLowerCase(locale);
            String strConcat = "Waited " + j10 + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String strConcat2 = strConcat.concat(" (plus ");
                long j11 = -nanos;
                long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
                long nanos2 = j11 - timeUnit.toNanos(jConvert);
                if (jConvert != 0 && nanos2 <= 1000) {
                    z10 = false;
                }
                if (jConvert > 0) {
                    String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                    if (z10) {
                        strConcat3 = strConcat3.concat(",");
                    }
                    strConcat2 = strConcat3.concat(" ");
                }
                if (z10) {
                    strConcat2 = strConcat2 + nanos2 + " nanoseconds ";
                }
                strConcat = strConcat2.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(strConcat.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(strConcat + " for " + string);
        }
        throw new InterruptedException();
    }
}
