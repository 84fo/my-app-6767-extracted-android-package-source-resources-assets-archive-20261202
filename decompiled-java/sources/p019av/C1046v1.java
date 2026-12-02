package p019av;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: av.v1 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\b\u001a\u00020\u0004*\u00020\u0005¢\u0006\u0004\b\b\u0010\t*\f\b\u0007\u0010\n\"\u00020\u00012\u00020\u0001¨\u0006\u000b"}, m29992d2 = {"Ljava/util/concurrent/ExecutorService;", "Lav/t1;", "c", "(Ljava/util/concurrent/ExecutorService;)Lav/t1;", "Ljava/util/concurrent/Executor;", "Lav/l0;", "b", "(Ljava/util/concurrent/Executor;)Lav/l0;", "a", "(Lav/l0;)Ljava/util/concurrent/Executor;", "CloseableCoroutineDispatcher", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C1046v1 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final Executor m5950a(@NotNull AbstractC1003l0 abstractC1003l0) {
        Executor executor;
        AbstractC1038t1 abstractC1038t1 = abstractC1003l0 instanceof AbstractC1038t1 ? (AbstractC1038t1) abstractC1003l0 : null;
        return (abstractC1038t1 == null || (executor = abstractC1038t1.getExecutor()) == null) ? new ExecutorC0974f1(abstractC1003l0) : executor;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final AbstractC1003l0 m5951b(@NotNull Executor executor) {
        AbstractC1003l0 abstractC1003l0;
        ExecutorC0974f1 executorC0974f1 = executor instanceof ExecutorC0974f1 ? (ExecutorC0974f1) executor : null;
        return (executorC0974f1 == null || (abstractC1003l0 = executorC0974f1.dispatcher) == null) ? new C1042u1(executor) : abstractC1003l0;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final AbstractC1038t1 m5952c(@NotNull ExecutorService executorService) {
        return new C1042u1(executorService);
    }
}
