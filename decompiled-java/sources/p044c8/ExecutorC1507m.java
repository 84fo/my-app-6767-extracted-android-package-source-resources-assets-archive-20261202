package p044c8;

import java.util.concurrent.Executor;
import p152g8.C5768a;

/* JADX INFO: renamed from: c8.m */
/* JADX INFO: loaded from: classes.dex */
public class ExecutorC1507m implements Executor {

    /* JADX INFO: renamed from: a */
    public final Executor f6386a;

    /* JADX INFO: renamed from: c8.m$a */
    public static class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final Runnable f6387a;

        public a(Runnable runnable) {
            this.f6387a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f6387a.run();
            } catch (Exception e10) {
                C5768a.m25951c("Executor", "Background execution failure.", e10);
            }
        }
    }

    public ExecutorC1507m(Executor executor) {
        this.f6386a = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f6386a.execute(new a(runnable));
    }
}
