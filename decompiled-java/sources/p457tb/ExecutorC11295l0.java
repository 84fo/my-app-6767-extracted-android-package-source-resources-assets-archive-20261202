package p457tb;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import lb.HandlerC7531a;

/* JADX INFO: renamed from: tb.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC11295l0 implements Executor {

    /* JADX INFO: renamed from: a */
    public final Handler f41654a = new HandlerC7531a(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(@NonNull Runnable runnable) {
        this.f41654a.post(runnable);
    }
}
