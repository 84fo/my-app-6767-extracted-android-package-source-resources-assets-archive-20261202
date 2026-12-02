package p079dl;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: dl.d */
/* JADX INFO: loaded from: classes2.dex */
public class ExecutorC3867d implements Executor {

    /* JADX INFO: renamed from: a */
    public final Deque<Runnable> f16232a = new ArrayDeque();

    /* JADX INFO: renamed from: b */
    public final ScheduledExecutorService f16233b;

    /* JADX INFO: renamed from: c */
    public Runnable f16234c;

    /* JADX INFO: renamed from: d */
    public final int f16235d;

    /* JADX INFO: renamed from: dl.d$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Runnable f16236a;

        public a(Runnable runnable) {
            this.f16236a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f16236a.run();
            } finally {
                ExecutorC3867d.this.m19755c();
            }
        }
    }

    public ExecutorC3867d(Executor executor, int i10) {
        this.f16233b = (ScheduledExecutorService) executor;
        this.f16235d = i10;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m19755c() {
        Runnable runnablePoll = this.f16232a.poll();
        this.f16234c = runnablePoll;
        if (runnablePoll != null) {
            this.f16233b.schedule(runnablePoll, this.f16235d, TimeUnit.MILLISECONDS);
            this.f16232a.clear();
        }
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        this.f16232a.addFirst(new a(runnable));
        if (this.f16234c == null) {
            m19755c();
        }
    }
}
