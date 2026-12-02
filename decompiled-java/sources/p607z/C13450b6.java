package p607z;

import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.jetbrains.annotations.NotNull;
import p144g0.C5555r1;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: z.b6 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\bJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m29992d2 = {"Lz/b6;", BuildConfig.FLAVOR, "Ljava/util/concurrent/Executor;", "executor", "<init>", "(Ljava/util/concurrent/Executor;)V", BuildConfig.FLAVOR, "f", "()V", "c", "h", BuildConfig.FLAVOR, "e", "()I", "a", "Ljava/util/concurrent/Executor;", "Ljava/util/concurrent/atomic/AtomicInteger;", "b", "Ljava/util/concurrent/atomic/AtomicInteger;", "mVideoUsage", "camera-camera2_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C13450b6 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Executor executor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AtomicInteger mVideoUsage;

    public C13450b6(@NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.executor = executor;
        this.mVideoUsage = new AtomicInteger(0);
    }

    /* JADX INFO: renamed from: d */
    public static final void m51180d(C13450b6 c13450b6) {
        int iDecrementAndGet = c13450b6.mVideoUsage.decrementAndGet();
        if (iDecrementAndGet >= 0) {
            C5555r1.m25289a("VideoUsageControl", "decrementUsage: mVideoUsage = " + iDecrementAndGet);
            return;
        }
        C5555r1.m25300l("VideoUsageControl", "decrementUsage: mVideoUsage = " + iDecrementAndGet + ", which is less than 0!");
    }

    /* JADX INFO: renamed from: g */
    public static final void m51181g(C13450b6 c13450b6) {
        C5555r1.m25289a("VideoUsageControl", "incrementUsage: mVideoUsage = " + c13450b6.mVideoUsage.incrementAndGet());
    }

    /* JADX INFO: renamed from: c */
    public final void m51182c() {
        this.executor.execute(new Runnable() { // from class: z.z5
            @Override // java.lang.Runnable
            public final void run() {
                C13450b6.m51180d(this.f49738a);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public final int m51183e() {
        return this.mVideoUsage.get();
    }

    /* JADX INFO: renamed from: f */
    public final void m51184f() {
        this.executor.execute(new Runnable() { // from class: z.a6
            @Override // java.lang.Runnable
            public final void run() {
                C13450b6.m51181g(this.f49022a);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public final void m51185h() {
        this.mVideoUsage.set(0);
        C5555r1.m25289a("VideoUsageControl", "resetDirectly: mVideoUsage reset!");
    }
}
