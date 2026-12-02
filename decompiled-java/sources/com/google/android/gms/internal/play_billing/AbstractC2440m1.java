package com.google.android.gms.internal.play_billing;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.m1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2440m1<V> extends AbstractC2506s1<V> {
    /* JADX INFO: renamed from: m */
    public static Object m11949m(Object obj) throws ExecutionException {
        if (obj instanceof C2385h1) {
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(((C2385h1) obj).f9197b);
            throw cancellationException;
        }
        if (obj instanceof C2407j1) {
            throw new ExecutionException(((C2407j1) obj).f9221a);
        }
        if (obj == AbstractC2506s1.f9390d) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m11951q(Object obj) {
        return !(obj instanceof RunnableC2396i1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    public static Object m11952t(InterfaceFutureC2397i2 interfaceFutureC2397i2) {
        Throwable thMo11956c;
        if (interfaceFutureC2397i2 instanceof InterfaceC2429l1) {
            Object c2385h1 = ((AbstractC2440m1) interfaceFutureC2397i2).f9394a;
            if (c2385h1 instanceof C2385h1) {
                C2385h1 c2385h2 = (C2385h1) c2385h1;
                if (c2385h2.f9196a) {
                    Throwable th2 = c2385h2.f9197b;
                    c2385h1 = th2 != null ? new C2385h1(false, th2) : C2385h1.f9195d;
                }
            }
            Objects.requireNonNull(c2385h1);
            return c2385h1;
        }
        if ((interfaceFutureC2397i2 instanceof AbstractC2463o2) && (thMo11956c = ((AbstractC2463o2) interfaceFutureC2397i2).mo11956c()) != null) {
            return new C2407j1(thMo11956c);
        }
        boolean zIsCancelled = interfaceFutureC2397i2.isCancelled();
        if ((!AbstractC2506s1.f9392f) && zIsCancelled) {
            C2385h1 c2385h3 = C2385h1.f9195d;
            Objects.requireNonNull(c2385h3);
            return c2385h3;
        }
        try {
            Object objM11953u = m11953u(interfaceFutureC2397i2);
            if (!zIsCancelled) {
                return objM11953u == null ? AbstractC2506s1.f9390d : objM11953u;
            }
            return new C2385h1(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + String.valueOf(interfaceFutureC2397i2)));
        } catch (Error | Exception e10) {
            return new C2407j1(e10);
        } catch (CancellationException e11) {
            return !zIsCancelled ? new C2407j1(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(interfaceFutureC2397i2)), e11)) : new C2385h1(false, e11);
        } catch (ExecutionException e12) {
            return zIsCancelled ? new C2385h1(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(interfaceFutureC2397i2)), e12)) : new C2407j1(e12.getCause());
        }
    }

    /* JADX INFO: renamed from: u */
    public static Object m11953u(Future future) {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    /* JADX INFO: renamed from: w */
    public static void m11954w(AbstractC2440m1 abstractC2440m1, boolean z10) {
        C2418k1 c2418k1 = null;
        while (true) {
            abstractC2440m1.m12094i();
            abstractC2440m1.mo11958p();
            C2418k1 c2418k2 = c2418k1;
            C2418k1 c2418k1M12091e = abstractC2440m1.m12091e(C2418k1.f9227d);
            C2418k1 c2418k3 = c2418k2;
            while (c2418k1M12091e != null) {
                C2418k1 c2418k4 = c2418k1M12091e.f9230c;
                c2418k1M12091e.f9230c = c2418k3;
                c2418k3 = c2418k1M12091e;
                c2418k1M12091e = c2418k4;
            }
            while (c2418k3 != null) {
                Runnable runnable = c2418k3.f9228a;
                C2418k1 c2418k5 = c2418k3.f9230c;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof RunnableC2396i1) {
                    RunnableC2396i1 runnableC2396i1 = (RunnableC2396i1) runnable2;
                    abstractC2440m1 = runnableC2396i1.f9215a;
                    if (abstractC2440m1.f9394a == runnableC2396i1 && AbstractC2506s1.m12089k(abstractC2440m1, runnableC2396i1, m11952t(runnableC2396i1.f9216b))) {
                        c2418k1 = c2418k5;
                    }
                } else {
                    Executor executor = c2418k3.f9229b;
                    Objects.requireNonNull(executor);
                    m11955x(runnable2, executor);
                }
                c2418k3 = c2418k5;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m11955x(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            AbstractC2506s1.f9391e.m11822a().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC2397i2
    /* JADX INFO: renamed from: b */
    public final void mo11798b(Runnable runnable, Executor executor) {
        C2418k1 c2418k1;
        C2559x.m12196c(executor, "Executor was null.");
        if (!isDone() && (c2418k1 = this.f9395b) != C2418k1.f9227d) {
            C2418k1 c2418k2 = new C2418k1(runnable, executor);
            do {
                c2418k2.f9230c = c2418k1;
                if (m12095j(c2418k1, c2418k2)) {
                    return;
                } else {
                    c2418k1 = this.f9395b;
                }
            } while (c2418k1 != C2418k1.f9227d);
        }
        m11955x(runnable, executor);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2463o2
    /* JADX INFO: renamed from: c */
    public final Throwable mo11956c() {
        if (!(this instanceof InterfaceC2429l1)) {
            return null;
        }
        Object obj = this.f9394a;
        if (obj instanceof C2407j1) {
            return ((C2407j1) obj).f9221a;
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        C2385h1 c2385h1;
        Object obj = this.f9394a;
        if (!(obj instanceof RunnableC2396i1) && !(obj == null)) {
            return false;
        }
        if (AbstractC2506s1.f9392f) {
            c2385h1 = new C2385h1(z10, new CancellationException("Future.cancel() was called."));
        } else {
            c2385h1 = z10 ? C2385h1.f9194c : C2385h1.f9195d;
            Objects.requireNonNull(c2385h1);
        }
        AbstractC2440m1<V> abstractC2440m1 = this;
        boolean z11 = false;
        while (true) {
            if (AbstractC2506s1.m12089k(abstractC2440m1, obj, c2385h1)) {
                m11954w(abstractC2440m1, z10);
                if (obj instanceof RunnableC2396i1) {
                    InterfaceFutureC2397i2<? extends V> interfaceFutureC2397i2 = ((RunnableC2396i1) obj).f9216b;
                    if (interfaceFutureC2397i2 instanceof InterfaceC2429l1) {
                        abstractC2440m1 = (AbstractC2440m1) interfaceFutureC2397i2;
                        obj = abstractC2440m1.f9394a;
                        if (!(obj == null) && !(obj instanceof RunnableC2396i1)) {
                            return true;
                        }
                        z11 = true;
                    } else {
                        interfaceFutureC2397i2.cancel(z10);
                    }
                }
                return true;
            }
            obj = abstractC2440m1.f9394a;
            if (m11951q(obj)) {
                return z11;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return m12092f();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f9394a instanceof C2385h1;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f9394a;
        return (obj != null) & m11951q(obj);
    }

    /* JADX INFO: renamed from: n */
    public String mo11957n() {
        throw null;
    }

    /* JADX INFO: renamed from: p */
    public void mo11958p() {
    }

    /* JADX INFO: renamed from: r */
    public final boolean m11959r(Throwable th2) {
        if (!AbstractC2506s1.m12089k(this, null, new C2407j1(th2))) {
            return false;
        }
        m11954w(this, false);
        return true;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m11960s(InterfaceFutureC2397i2 interfaceFutureC2397i2) {
        C2407j1 c2407j1;
        Object obj = this.f9394a;
        if (obj == null) {
            if (interfaceFutureC2397i2.isDone()) {
                if (!AbstractC2506s1.m12089k(this, null, m11952t(interfaceFutureC2397i2))) {
                    return false;
                }
                m11954w(this, false);
                return true;
            }
            RunnableC2396i1 runnableC2396i1 = new RunnableC2396i1(this, interfaceFutureC2397i2);
            if (AbstractC2506s1.m12089k(this, null, runnableC2396i1)) {
                try {
                    interfaceFutureC2397i2.mo11798b(runnableC2396i1, EnumC2572y1.INSTANCE);
                } catch (Throwable th2) {
                    try {
                        c2407j1 = new C2407j1(th2);
                    } catch (Error | Exception unused) {
                        c2407j1 = C2407j1.f9220b;
                    }
                    AbstractC2506s1.m12089k(this, runnableC2396i1, c2407j1);
                }
                return true;
            }
            obj = this.f9394a;
        }
        if (obj instanceof C2385h1) {
            interfaceFutureC2397i2.cancel(((C2385h1) obj).f9196a);
        }
        return false;
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb2 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb2.append(getClass().getSimpleName());
        } else {
            sb2.append(getClass().getName());
        }
        sb2.append('@');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[status=");
        if (this.f9394a instanceof C2385h1) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            m11961v(sb2);
        } else {
            int length = sb2.length();
            sb2.append("PENDING");
            Object obj = this.f9394a;
            if (obj instanceof RunnableC2396i1) {
                sb2.append(", setFuture=[");
                InterfaceFutureC2397i2<? extends V> interfaceFutureC2397i2 = ((RunnableC2396i1) obj).f9216b;
                try {
                    if (interfaceFutureC2397i2 == this) {
                        sb2.append("this future");
                    } else {
                        sb2.append(interfaceFutureC2397i2);
                    }
                } catch (Throwable th2) {
                    C2408j2.m11886a(th2);
                    sb2.append("Exception thrown from implementation: ");
                    sb2.append(th2.getClass());
                }
                sb2.append("]");
            } else {
                try {
                    strConcat = C2307a0.m11544a(mo11957n());
                } catch (Throwable th3) {
                    C2408j2.m11886a(th3);
                    strConcat = "Exception thrown from implementation: ".concat(String.valueOf(th3.getClass()));
                }
                if (strConcat != null) {
                    sb2.append(", info=[");
                    sb2.append(strConcat);
                    sb2.append("]");
                }
            }
            if (isDone()) {
                sb2.delete(length, sb2.length());
                m11961v(sb2);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: v */
    public final void m11961v(StringBuilder sb2) {
        try {
            Object objM11953u = m11953u(this);
            sb2.append("SUCCESS, result=[");
            if (objM11953u == null) {
                sb2.append("null");
            } else if (objM11953u == this) {
                sb2.append("this future");
            } else {
                sb2.append(objM11953u.getClass().getName());
                sb2.append("@");
                sb2.append(Integer.toHexString(System.identityHashCode(objM11953u)));
            }
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (ExecutionException e10) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e10.getCause());
            sb2.append("]");
        } catch (Exception e11) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e11.getClass());
            sb2.append(" thrown from get()]");
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) {
        return m12093g(j10, timeUnit);
    }
}
