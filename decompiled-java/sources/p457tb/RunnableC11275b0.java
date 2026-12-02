package p457tb;

import com.google.android.gms.tasks.Task;
import p329o9.C9177s;

/* JADX INFO: renamed from: tb.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC11275b0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Task f41632a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11277c0 f41633b;

    public RunnableC11275b0(C11277c0 c11277c0, Task task) {
        this.f41633b = c11277c0;
        this.f41632a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f41633b.f41635b) {
            try {
                C11277c0 c11277c0 = this.f41633b;
                if (c11277c0.f41636c != null) {
                    c11277c0.f41636c.onFailure((Exception) C9177s.m37507l(this.f41632a.getException()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
