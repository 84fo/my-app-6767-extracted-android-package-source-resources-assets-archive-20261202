package p445sw;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: sw.a */
/* JADX INFO: loaded from: classes2.dex */
public final class ExecutorC11131a implements Executor {

    /* JADX INFO: renamed from: a */
    public final Handler f41208a = new Handler(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f41208a.post(runnable);
    }
}
