package p457tb;

import com.google.android.gms.tasks.Task;

/* JADX INFO: renamed from: tb.z */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC11312z implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Task f41689a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11273a0 f41690b;

    public RunnableC11312z(C11273a0 c11273a0, Task task) {
        this.f41690b = c11273a0;
        this.f41689a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f41690b.f41629b) {
            try {
                C11273a0 c11273a0 = this.f41690b;
                if (c11273a0.f41630c != null) {
                    c11273a0.f41630c.onComplete(this.f41689a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
