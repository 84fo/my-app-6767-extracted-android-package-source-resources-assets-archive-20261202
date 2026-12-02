package p457tb;

import com.google.android.gms.tasks.Task;

/* JADX INFO: renamed from: tb.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC11279d0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Task f41637a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11281e0 f41638b;

    public RunnableC11279d0(C11281e0 c11281e0, Task task) {
        this.f41638b = c11281e0;
        this.f41637a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f41638b.f41640b) {
            try {
                C11281e0 c11281e0 = this.f41638b;
                if (c11281e0.f41641c != null) {
                    c11281e0.f41641c.onSuccess(this.f41637a.getResult());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
