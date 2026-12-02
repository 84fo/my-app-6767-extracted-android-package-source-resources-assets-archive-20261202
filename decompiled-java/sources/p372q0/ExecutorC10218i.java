package p372q0;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import p549x2.C12778g;

/* JADX INFO: renamed from: q0.i */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC10218i implements Executor {

    /* JADX INFO: renamed from: b */
    public final Executor f38504b;

    /* JADX INFO: renamed from: a */
    public final Deque<Runnable> f38503a = new ArrayDeque();

    /* JADX INFO: renamed from: c */
    public final b f38505c = new b();

    /* JADX INFO: renamed from: d */
    public c f38506d = c.IDLE;

    /* JADX INFO: renamed from: e */
    public long f38507e = 0;

    /* JADX INFO: renamed from: q0.i$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Runnable f38508a;

        public a(Runnable runnable) {
            this.f38508a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f38508a.run();
        }
    }

    /* JADX INFO: renamed from: q0.i$b */
    public final class b implements Runnable {
        public b() {
        }

        /* JADX WARN: Code duplicated, block: B:41:0x0034 A[SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
        
            if (r1 == false) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0044, code lost:
        
            r1 = r1 | java.lang.Thread.interrupted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0045, code lost:
        
            r3.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x004b, code lost:
        
            r2 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x004c, code lost:
        
            p144g0.C5555r1.m25292d("SequentialExecutor", "Exception while executing runnable " + r3, r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:?, code lost:
        
            return;
         */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m40929a() {
            Runnable runnablePoll;
            boolean z10 = false;
            boolean zInterrupted = false;
            while (true) {
                try {
                    synchronized (ExecutorC10218i.this.f38503a) {
                        if (z10) {
                            runnablePoll = ExecutorC10218i.this.f38503a.poll();
                            if (runnablePoll == null) {
                                ExecutorC10218i.this.f38506d = c.IDLE;
                            }
                        } else {
                            ExecutorC10218i executorC10218i = ExecutorC10218i.this;
                            c cVar = executorC10218i.f38506d;
                            c cVar2 = c.RUNNING;
                            if (cVar != cVar2) {
                                executorC10218i.f38507e++;
                                executorC10218i.f38506d = cVar2;
                                z10 = true;
                                runnablePoll = ExecutorC10218i.this.f38503a.poll();
                                if (runnablePoll == null) {
                                    ExecutorC10218i.this.f38506d = c.IDLE;
                                }
                            }
                        }
                    }
                    if (zInterrupted) {
                        break;
                    } else {
                        return;
                    }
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
                m40929a();
            } catch (Error e10) {
                synchronized (ExecutorC10218i.this.f38503a) {
                    ExecutorC10218i.this.f38506d = c.IDLE;
                    throw e10;
                }
            }
        }
    }

    /* JADX INFO: renamed from: q0.i$c */
    public enum c {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    public ExecutorC10218i(Executor executor) {
        this.f38504b = (Executor) C12778g.m48587g(executor);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0061  */
    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        c cVar;
        boolean z10;
        C12778g.m48587g(runnable);
        synchronized (this.f38503a) {
            c cVar2 = this.f38506d;
            if (cVar2 != c.RUNNING && cVar2 != (cVar = c.QUEUED)) {
                long j10 = this.f38507e;
                a aVar = new a(runnable);
                this.f38503a.add(aVar);
                c cVar3 = c.QUEUING;
                this.f38506d = cVar3;
                try {
                    this.f38504b.execute(this.f38505c);
                    if (this.f38506d != cVar3) {
                        return;
                    }
                    synchronized (this.f38503a) {
                        try {
                            if (this.f38507e == j10 && this.f38506d == cVar3) {
                                this.f38506d = cVar;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e10) {
                    synchronized (this.f38503a) {
                        try {
                            c cVar4 = this.f38506d;
                            if (cVar4 != c.IDLE && cVar4 != c.QUEUING) {
                                z10 = false;
                            } else if (this.f38503a.removeLastOccurrence(aVar)) {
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
            this.f38503a.add(runnable);
        }
    }
}
