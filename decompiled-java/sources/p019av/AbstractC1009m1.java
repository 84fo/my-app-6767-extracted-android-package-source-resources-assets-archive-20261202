package p019av;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p157gv.C6041m;
import p638kotlin.Metadata;
import p638kotlin.collections.C7206i;

/* JADX INFO: renamed from: av.m1 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0019\u0010\u000e\u001a\u00020\r2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\"\u0010&\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u00048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u0006R\u0011\u0010*\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b)\u0010\tR\u0011\u0010,\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b+\u0010\t¨\u0006-"}, m29992d2 = {"Lav/m1;", "Lav/l0;", "<init>", "()V", BuildConfig.FLAVOR, "n0", "()J", BuildConfig.FLAVOR, "s0", "()Z", "w0", "Lav/d1;", "task", BuildConfig.FLAVOR, "d0", "(Lav/d1;)V", "unconfined", "f0", "(Z)V", "Y", BuildConfig.FLAVOR, "parallelism", BuildConfig.FLAVOR, "name", "Q", "(ILjava/lang/String;)Lav/l0;", "shutdown", "c0", "(Z)J", "c", "J", "useCount", "d", "Z", "shared", "Lkotlin/collections/i;", "e", "Lkotlin/collections/i;", "unconfinedQueue", "e0", "nextTime", "i0", "isUnconfinedLoopActive", "k0", "isUnconfinedQueueEmpty", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public abstract class AbstractC1009m1 extends AbstractC1003l0 {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public long useCount;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean shared;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public C7206i<AbstractC0964d1<?>> unconfinedQueue;

    /* JADX INFO: renamed from: b0 */
    public static /* synthetic */ void m5822b0(AbstractC1009m1 abstractC1009m1, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        abstractC1009m1.m5824Y(z10);
    }

    /* JADX INFO: renamed from: h0 */
    public static /* synthetic */ void m5823h0(AbstractC1009m1 abstractC1009m1, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        abstractC1009m1.m5828f0(z10);
    }

    @Override // p019av.AbstractC1003l0
    @NotNull
    /* JADX INFO: renamed from: Q */
    public final AbstractC1003l0 mo5700Q(int parallelism, @Nullable String name) {
        C6041m.m26459a(parallelism);
        return C6041m.m26460b(this, name);
    }

    /* JADX INFO: renamed from: Y */
    public final void m5824Y(boolean unconfined) {
        long jM5825c0 = this.useCount - m5825c0(unconfined);
        this.useCount = jM5825c0;
        if (jM5825c0 <= 0 && this.shared) {
            shutdown();
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final long m5825c0(boolean unconfined) {
        return unconfined ? 4294967296L : 1L;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m5826d0(@NotNull AbstractC0964d1<?> task) {
        C7206i<AbstractC0964d1<?>> c7206i = this.unconfinedQueue;
        if (c7206i == null) {
            c7206i = new C7206i<>();
            this.unconfinedQueue = c7206i;
        }
        c7206i.addLast(task);
    }

    /* JADX INFO: renamed from: e0 */
    public long mo5827e0() {
        C7206i<AbstractC0964d1<?>> c7206i = this.unconfinedQueue;
        return (c7206i == null || c7206i.isEmpty()) ? Long.MAX_VALUE : 0L;
    }

    /* JADX INFO: renamed from: f0 */
    public final void m5828f0(boolean unconfined) {
        this.useCount += m5825c0(unconfined);
        if (unconfined) {
            return;
        }
        this.shared = true;
    }

    /* JADX INFO: renamed from: i0 */
    public final boolean m5829i0() {
        return this.useCount >= m5825c0(true);
    }

    /* JADX INFO: renamed from: k0 */
    public final boolean m5830k0() {
        C7206i<AbstractC0964d1<?>> c7206i = this.unconfinedQueue;
        if (c7206i != null) {
            return c7206i.isEmpty();
        }
        return true;
    }

    /* JADX INFO: renamed from: n0 */
    public long mo5831n0() {
        return !m5832s0() ? Long.MAX_VALUE : 0L;
    }

    /* JADX INFO: renamed from: s0 */
    public final boolean m5832s0() {
        AbstractC0964d1<?> abstractC0964d1M30101m;
        C7206i<AbstractC0964d1<?>> c7206i = this.unconfinedQueue;
        if (c7206i == null || (abstractC0964d1M30101m = c7206i.m30101m()) == null) {
            return false;
        }
        abstractC0964d1M30101m.run();
        return true;
    }

    public void shutdown() {
    }

    /* JADX INFO: renamed from: w0 */
    public boolean m5833w0() {
        return false;
    }
}
