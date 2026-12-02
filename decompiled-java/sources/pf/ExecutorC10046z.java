package pf;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;
import p329o9.C9177s;

/* JADX INFO: renamed from: pf.z */
/* JADX INFO: loaded from: classes2.dex */
public final class ExecutorC10046z implements Executor {

    /* JADX INFO: renamed from: f */
    public static final Logger f37773f = Logger.getLogger(ExecutorC10046z.class.getName());

    /* JADX INFO: renamed from: a */
    public final Executor f37774a;

    /* JADX INFO: renamed from: b */
    public final Deque<Runnable> f37775b = new ArrayDeque();

    /* JADX INFO: renamed from: c */
    public c f37776c = c.IDLE;

    /* JADX INFO: renamed from: d */
    public long f37777d = 0;

    /* JADX INFO: renamed from: e */
    public final b f37778e = new b(this, null);

    /* JADX INFO: renamed from: pf.z$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Runnable f37779a;

        public a(Runnable runnable) {
            this.f37779a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f37779a.run();
        }

        public String toString() {
            return this.f37779a.toString();
        }
    }

    /* JADX INFO: renamed from: pf.z$b */
    public final class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public Runnable f37781a;

        public b() {
        }

        /* JADX WARN: Code duplicated, block: B:46:0x003d A[SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
        
            if (r1 == false) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
        
            r1 = r1 | java.lang.Thread.interrupted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
        
            r8.f37781a.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
        
            r3 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x005d, code lost:
        
            pf.ExecutorC10046z.f37773f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + r8.f37781a, (java.lang.Throwable) r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x007a, code lost:
        
            r8.f37781a = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x007c, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:?, code lost:
        
            return;
         */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m40108a() {
            Runnable runnable;
            boolean z10 = false;
            boolean zInterrupted = false;
            while (true) {
                try {
                    synchronized (ExecutorC10046z.this.f37775b) {
                        if (z10) {
                            runnable = (Runnable) ExecutorC10046z.this.f37775b.poll();
                            this.f37781a = runnable;
                            if (runnable == null) {
                                ExecutorC10046z.this.f37776c = c.IDLE;
                            }
                        } else {
                            c cVar = ExecutorC10046z.this.f37776c;
                            c cVar2 = c.RUNNING;
                            if (cVar != cVar2) {
                                ExecutorC10046z.m40106e(ExecutorC10046z.this);
                                ExecutorC10046z.this.f37776c = cVar2;
                                z10 = true;
                                runnable = (Runnable) ExecutorC10046z.this.f37775b.poll();
                                this.f37781a = runnable;
                                if (runnable == null) {
                                    ExecutorC10046z.this.f37776c = c.IDLE;
                                }
                            }
                        }
                    }
                    if (zInterrupted) {
                        break;
                    } else {
                        return;
                    }
                    this.f37781a = null;
                } catch (Throwable th2) {
                    if (zInterrupted) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            }
            Thread.currentThread().interrupt();
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                m40108a();
            } catch (Error e10) {
                synchronized (ExecutorC10046z.this.f37775b) {
                    ExecutorC10046z.this.f37776c = c.IDLE;
                    throw e10;
                }
            }
        }

        public String toString() {
            Runnable runnable = this.f37781a;
            if (runnable != null) {
                return "SequentialExecutorWorker{running=" + runnable + "}";
            }
            return "SequentialExecutorWorker{state=" + ExecutorC10046z.this.f37776c + "}";
        }

        public /* synthetic */ b(ExecutorC10046z executorC10046z, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: pf.z$c */
    public enum c {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    public ExecutorC10046z(Executor executor) {
        this.f37774a = (Executor) C9177s.m37507l(executor);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ long m40106e(ExecutorC10046z executorC10046z) {
        long j10 = executorC10046z.f37777d;
        executorC10046z.f37777d = 1 + j10;
        return j10;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0061  */
    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        c cVar;
        boolean z10;
        C9177s.m37507l(runnable);
        synchronized (this.f37775b) {
            c cVar2 = this.f37776c;
            if (cVar2 != c.RUNNING && cVar2 != (cVar = c.QUEUED)) {
                long j10 = this.f37777d;
                a aVar = new a(runnable);
                this.f37775b.add(aVar);
                c cVar3 = c.QUEUING;
                this.f37776c = cVar3;
                try {
                    this.f37774a.execute(this.f37778e);
                    if (this.f37776c != cVar3) {
                        return;
                    }
                    synchronized (this.f37775b) {
                        try {
                            if (this.f37777d == j10 && this.f37776c == cVar3) {
                                this.f37776c = cVar;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e10) {
                    synchronized (this.f37775b) {
                        try {
                            c cVar4 = this.f37776c;
                            if (cVar4 != c.IDLE && cVar4 != c.QUEUING) {
                                z10 = false;
                            } else if (this.f37775b.removeLastOccurrence(aVar)) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (!(e10 instanceof RejectedExecutionException) || z10) {
                                throw e10;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    return;
                }
            }
            this.f37775b.add(runnable);
        }
    }

    public String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f37774a + "}";
    }
}
