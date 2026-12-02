package p457tb;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: tb.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC11283f0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Task f41642a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11285g0 f41643b;

    public RunnableC11283f0(C11285g0 c11285g0, Task task) {
        this.f41643b = c11285g0;
        this.f41642a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Task taskThen = this.f41643b.f41645b.then(this.f41642a.getResult());
            if (taskThen == null) {
                this.f41643b.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            C11285g0 c11285g0 = this.f41643b;
            Executor executor = C11294l.f41653b;
            taskThen.mo12262f(executor, c11285g0);
            taskThen.mo12260d(executor, this.f41643b);
            taskThen.mo12257a(executor, this.f41643b);
        } catch (CancellationException unused) {
            this.f41643b.mo44254a();
        } catch (C11288i e10) {
            if (e10.getCause() instanceof Exception) {
                this.f41643b.onFailure((Exception) e10.getCause());
            } else {
                this.f41643b.onFailure(e10);
            }
        } catch (Exception e11) {
            this.f41643b.onFailure(e11);
        }
    }
}
