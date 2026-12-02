package pf;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: pf.a0 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC10021a0 implements Executor {
    INSTANCE;


    /* JADX INFO: renamed from: b */
    @SuppressLint({"ThreadPoolCreation"})
    public static final Handler f37724b = new Handler(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        f37724b.post(runnable);
    }
}
