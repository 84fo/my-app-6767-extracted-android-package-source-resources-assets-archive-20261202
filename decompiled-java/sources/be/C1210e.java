package be;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: be.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C1210e {

    /* JADX INFO: renamed from: a */
    public static ThreadPoolExecutor f5035a;

    /* JADX INFO: renamed from: a */
    public static Executor m6630a() {
        if (f5035a == null) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC1209d());
            f5035a = threadPoolExecutor;
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        }
        return f5035a;
    }
}
