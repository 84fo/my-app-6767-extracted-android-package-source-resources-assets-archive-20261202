package p011aa;

import android.os.Process;

/* JADX INFO: renamed from: aa.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0141c extends Thread {
    public C0141c(ThreadGroup threadGroup, String str) {
        super(threadGroup, "GmsDynamite");
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(19);
        synchronized (this) {
            while (true) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    return;
                }
            }
        }
    }
}
