package p457tb;

import com.google.android.gms.tasks.Task;

/* JADX INFO: renamed from: tb.t */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC11306t implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Task f41675a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11307u f41676b;

    public RunnableC11306t(C11307u c11307u, Task task) {
        this.f41676b = c11307u;
        this.f41675a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f41675a.mo12268l()) {
            this.f41676b.f41679c.m44281r();
            return;
        }
        try {
            this.f41676b.f41679c.m44280q(this.f41676b.f41678b.then(this.f41675a));
        } catch (C11288i e10) {
            if (e10.getCause() instanceof Exception) {
                this.f41676b.f41679c.m44279p((Exception) e10.getCause());
            } else {
                this.f41676b.f41679c.m44279p(e10);
            }
        } catch (Exception e11) {
            this.f41676b.f41679c.m44279p(e11);
        }
    }
}
