package p583y5;

import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import p019av.AbstractC1003l0;
import p019av.C1046v1;
import p325o5.C9090a;
import p638kotlin.Metadata;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.coroutines.InterfaceC7241d;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y5.c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\t\u001a\u0004\u0018\u00010\u0002*\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {BuildConfig.FLAVOR, "isTaskExecutor", "Ljava/util/concurrent/Executor;", "e", "(Z)Ljava/util/concurrent/Executor;", "Ly5/l0;", "f", "()Ly5/l0;", "Lkotlin/coroutines/CoroutineContext;", "d", "(Lkotlin/coroutines/CoroutineContext;)Ljava/util/concurrent/Executor;", "work-runtime_release"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C13094c {

    /* JADX INFO: renamed from: y5.c$a */
    @Metadata(m29991d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, m29992d2 = {"y5/c$a", "Ljava/util/concurrent/ThreadFactory;", "Ljava/lang/Runnable;", "runnable", "Ljava/lang/Thread;", "newThread", "(Ljava/lang/Runnable;)Ljava/lang/Thread;", "Ljava/util/concurrent/atomic/AtomicInteger;", "a", "Ljava/util/concurrent/atomic/AtomicInteger;", "threadCount", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final AtomicInteger threadCount = new AtomicInteger(0);

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f48042b;

        public a(boolean z10) {
            this.f48042b = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            return new Thread(runnable, (this.f48042b ? "WM.task-" : "androidx.work-") + this.threadCount.incrementAndGet());
        }
    }

    /* JADX INFO: renamed from: y5.c$b */
    @Metadata(m29991d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, m29992d2 = {"y5/c$b", "Ly5/l0;", BuildConfig.FLAVOR, "isEnabled", "()Z", BuildConfig.FLAVOR, "label", BuildConfig.FLAVOR, "a", "(Ljava/lang/String;)V", "d", "()V", "methodName", BuildConfig.FLAVOR, "cookie", "c", "(Ljava/lang/String;I)V", "b", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class b implements InterfaceC13113l0 {
        @Override // p583y5.InterfaceC13113l0
        /* JADX INFO: renamed from: a */
        public void mo50072a(String label) {
            Intrinsics.checkNotNullParameter(label, "label");
            C9090a.m37189c(label);
        }

        @Override // p583y5.InterfaceC13113l0
        /* JADX INFO: renamed from: b */
        public void mo50073b(String methodName, int cookie) {
            Intrinsics.checkNotNullParameter(methodName, "methodName");
            C9090a.m37190d(methodName, cookie);
        }

        @Override // p583y5.InterfaceC13113l0
        /* JADX INFO: renamed from: c */
        public void mo50074c(String methodName, int cookie) {
            Intrinsics.checkNotNullParameter(methodName, "methodName");
            C9090a.m37187a(methodName, cookie);
        }

        @Override // p583y5.InterfaceC13113l0
        /* JADX INFO: renamed from: d */
        public void mo50075d() {
            C9090a.m37192f();
        }

        @Override // p583y5.InterfaceC13113l0
        public boolean isEnabled() {
            return C9090a.m37194h();
        }
    }

    /* JADX INFO: renamed from: d */
    public static final Executor m50069d(CoroutineContext coroutineContext) {
        InterfaceC7241d interfaceC7241d = coroutineContext != null ? (InterfaceC7241d) coroutineContext.get(InterfaceC7241d.INSTANCE) : null;
        AbstractC1003l0 abstractC1003l0 = interfaceC7241d instanceof AbstractC1003l0 ? (AbstractC1003l0) interfaceC7241d : null;
        if (abstractC1003l0 != null) {
            return C1046v1.m5950a(abstractC1003l0);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final Executor m50070e(boolean z10) {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new a(z10));
        Intrinsics.checkNotNullExpressionValue(executorServiceNewFixedThreadPool, "newFixedThreadPool(...)");
        return executorServiceNewFixedThreadPool;
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC13113l0 m50071f() {
        return new b();
    }
}
