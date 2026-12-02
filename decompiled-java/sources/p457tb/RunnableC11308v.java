package p457tb;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: tb.v */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC11308v implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Task f41680a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11309w f41681b;

    public RunnableC11308v(C11309w c11309w, Task task) {
        this.f41681b = c11309w;
        this.f41680a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Task task = (Task) this.f41681b.f41683b.then(this.f41680a);
            if (task == null) {
                this.f41681b.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            C11309w c11309w = this.f41681b;
            Executor executor = C11294l.f41653b;
            task.mo12262f(executor, c11309w);
            task.mo12260d(executor, this.f41681b);
            task.mo12257a(executor, this.f41681b);
        } catch (C11288i e10) {
            if (e10.getCause() instanceof Exception) {
                this.f41681b.f41684c.m44279p((Exception) e10.getCause());
            } else {
                this.f41681b.f41684c.m44279p(e10);
            }
        } catch (Exception e11) {
            this.f41681b.f41684c.m44279p(e11);
        }
    }
}
