package be;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: be.d */
/* JADX INFO: loaded from: classes2.dex */
public final class ThreadFactoryC1209d implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, "SplitCompatBackgroundThread");
    }
}
