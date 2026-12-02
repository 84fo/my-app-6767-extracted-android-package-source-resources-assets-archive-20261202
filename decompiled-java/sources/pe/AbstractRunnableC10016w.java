package pe;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.AbstractOwnableSynchronizer;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: pe.w */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractRunnableC10016w<T> extends AtomicReference<Runnable> implements Runnable {

    /* JADX INFO: renamed from: a */
    public static final Runnable f37718a;

    /* JADX INFO: renamed from: b */
    public static final Runnable f37719b;

    /* JADX INFO: renamed from: pe.w$b */
    public static final class b extends AbstractOwnableSynchronizer implements Runnable {

        /* JADX INFO: renamed from: a */
        public final AbstractRunnableC10016w<?> f37720a;

        /* JADX INFO: renamed from: b */
        public final void m40081b(Thread thread) {
            super.setExclusiveOwnerThread(thread);
        }

        @Override // java.lang.Runnable
        public void run() {
        }

        public String toString() {
            return this.f37720a.toString();
        }

        public b(AbstractRunnableC10016w<?> abstractRunnableC10016w) {
            this.f37720a = abstractRunnableC10016w;
        }
    }

    /* JADX INFO: renamed from: pe.w$c */
    public static final class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    static {
        f37718a = new c();
        f37719b = new c();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo40035a(Throwable th2);

    /* JADX INFO: renamed from: b */
    public abstract void mo40036b(T t8);

    /* JADX INFO: renamed from: c */
    public final void m40078c() {
        Runnable runnable = get();
        if (runnable instanceof Thread) {
            b bVar = new b();
            bVar.m40081b(Thread.currentThread());
            if (compareAndSet(runnable, bVar)) {
                try {
                    ((Thread) runnable).interrupt();
                } finally {
                    if (getAndSet(f37718a) == f37719b) {
                        LockSupport.unpark((Thread) runnable);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract boolean mo40037d();

    /* JADX INFO: renamed from: e */
    public abstract T mo40038e();

    /* JADX INFO: renamed from: f */
    public abstract String mo40039f();

    /* JADX INFO: renamed from: g */
    public final void m40079g(Thread thread) {
        Runnable runnable = get();
        b bVar = null;
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            boolean z11 = runnable instanceof b;
            if (!z11 && runnable != f37719b) {
                break;
            }
            if (z11) {
                bVar = (b) runnable;
            }
            i10++;
            if (i10 > 1000) {
                Runnable runnable2 = f37719b;
                if (runnable == runnable2 || compareAndSet(runnable, runnable2)) {
                    z10 = Thread.interrupted() || z10;
                    LockSupport.park(bVar);
                }
            } else {
                Thread.yield();
            }
            runnable = get();
        }
        if (z10) {
            thread.interrupt();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentThread = Thread.currentThread();
        Object objMo40038e = null;
        if (compareAndSet(null, threadCurrentThread)) {
            boolean zMo40037d = mo40037d();
            if (!zMo40037d) {
                try {
                    objMo40038e = mo40038e();
                } catch (Throwable th2) {
                    if (!compareAndSet(threadCurrentThread, f37718a)) {
                        m40079g(threadCurrentThread);
                    }
                    if (zMo40037d) {
                        return;
                    }
                    mo40035a(th2);
                    return;
                }
            }
            if (!compareAndSet(threadCurrentThread, f37718a)) {
                m40079g(threadCurrentThread);
            }
            if (zMo40037d) {
                return;
            }
            mo40036b(C9989b0.m39999a(objMo40038e));
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String string;
        Runnable runnable = get();
        if (runnable == f37718a) {
            string = "running=[DONE]";
        } else if (runnable instanceof b) {
            string = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            String name = ((Thread) runnable).getName();
            StringBuilder sb2 = new StringBuilder(String.valueOf(name).length() + 21);
            sb2.append("running=[RUNNING ON ");
            sb2.append(name);
            sb2.append("]");
            string = sb2.toString();
        } else {
            string = "running=[NOT STARTED YET]";
        }
        String strMo40039f = mo40039f();
        StringBuilder sb3 = new StringBuilder(String.valueOf(string).length() + 2 + String.valueOf(strMo40039f).length());
        sb3.append(string);
        sb3.append(", ");
        sb3.append(strMo40039f);
        return sb3.toString();
    }
}
