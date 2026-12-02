package p044c8;

import android.annotation.SuppressLint;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: c8.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1504j {
    @SuppressLint({"ThreadPoolCreation"})
    /* JADX INFO: renamed from: a */
    public static Executor m8210a() {
        return new ExecutorC1507m(Executors.newSingleThreadExecutor());
    }
}
