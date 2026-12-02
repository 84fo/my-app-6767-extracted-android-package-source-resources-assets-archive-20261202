package gb;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: gb.t1 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC5853t1 implements Executor {
    INSTANCE;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
