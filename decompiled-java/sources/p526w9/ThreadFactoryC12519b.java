package p526w9;

import androidx.annotation.NonNull;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import p329o9.C9177s;

/* JADX INFO: renamed from: w9.b */
/* JADX INFO: loaded from: classes.dex */
public class ThreadFactoryC12519b implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final String f45859a;

    /* JADX INFO: renamed from: b */
    public final ThreadFactory f45860b = Executors.defaultThreadFactory();

    public ThreadFactoryC12519b(@NonNull String str) {
        C9177s.m37508m(str, "Name must not be null");
        this.f45859a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    @NonNull
    public final Thread newThread(@NonNull Runnable runnable) {
        Thread threadNewThread = this.f45860b.newThread(new RunnableC12520c(runnable, 0));
        threadNewThread.setName(this.f45859a);
        return threadNewThread;
    }
}
