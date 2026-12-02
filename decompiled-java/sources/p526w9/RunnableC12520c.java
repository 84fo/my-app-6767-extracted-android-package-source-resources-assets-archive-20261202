package p526w9;

import android.os.Process;

/* JADX INFO: renamed from: w9.c */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC12520c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final Runnable f45861a;

    public RunnableC12520c(Runnable runnable, int i10) {
        this.f45861a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(0);
        this.f45861a.run();
    }
}
