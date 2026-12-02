package p526w9;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import p101eb.HandlerC4173p;

/* JADX INFO: renamed from: w9.a */
/* JADX INFO: loaded from: classes.dex */
public class ExecutorC12518a implements Executor {

    /* JADX INFO: renamed from: a */
    public final Handler f45858a;

    public ExecutorC12518a(@NonNull Looper looper) {
        this.f45858a = new HandlerC4173p(looper);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(@NonNull Runnable runnable) {
        this.f45858a.post(runnable);
    }
}
