package p019av;

import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.locks.LockSupport;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: av.g */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m29992d2 = {"Lav/g;", "T", "Lav/a;", "Lkotlin/coroutines/CoroutineContext;", "parentContext", "Ljava/lang/Thread;", "blockedThread", "Lav/m1;", "eventLoop", "<init>", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Thread;Lav/m1;)V", BuildConfig.FLAVOR, "state", BuildConfig.FLAVOR, "P", "(Ljava/lang/Object;)V", "X0", "()Ljava/lang/Object;", "d", "Ljava/lang/Thread;", "e", "Lav/m1;", BuildConfig.FLAVOR, "s0", "()Z", "isScopedCoroutine", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C0977g<T> extends AbstractC0947a<T> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Thread blockedThread;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public final AbstractC1009m1 eventLoop;

    public C0977g(@NotNull CoroutineContext coroutineContext, @NotNull Thread thread, @Nullable AbstractC1009m1 abstractC1009m1) {
        super(coroutineContext, true, true);
        this.blockedThread = thread;
        this.eventLoop = abstractC1009m1;
    }

    @Override // p019av.C0995j2
    /* JADX INFO: renamed from: P */
    public void mo5602P(@Nullable Object state) {
        if (Intrinsics.m30301c(Thread.currentThread(), this.blockedThread)) {
            return;
        }
        Thread thread = this.blockedThread;
        C0957c.m5595a();
        LockSupport.unpark(thread);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: X0 */
    public final T m5659X0() throws Throwable {
        C0957c.m5595a();
        try {
            AbstractC1009m1 abstractC1009m1 = this.eventLoop;
            if (abstractC1009m1 != null) {
                AbstractC1009m1.m5823h0(abstractC1009m1, false, 1, null);
            }
            while (true) {
                try {
                    AbstractC1009m1 abstractC1009m2 = this.eventLoop;
                    long jMo5831n0 = abstractC1009m2 != null ? abstractC1009m2.mo5831n0() : Long.MAX_VALUE;
                    if (mo5616d()) {
                        break;
                    }
                    C0957c.m5595a();
                    LockSupport.parkNanos(this, jMo5831n0);
                    if (Thread.interrupted()) {
                        m5755S(new InterruptedException());
                    }
                } catch (Throwable th2) {
                    AbstractC1009m1 abstractC1009m3 = this.eventLoop;
                    if (abstractC1009m3 != null) {
                        AbstractC1009m1.m5822b0(abstractC1009m3, false, 1, null);
                    }
                    throw th2;
                }
            }
            AbstractC1009m1 abstractC1009m4 = this.eventLoop;
            if (abstractC1009m4 != null) {
                AbstractC1009m1.m5822b0(abstractC1009m4, false, 1, null);
            }
            C0957c.m5595a();
            T t8 = (T) C1000k2.m5813h(m5772l0());
            C0958c0 c0958c0 = t8 instanceof C0958c0 ? (C0958c0) t8 : null;
            if (c0958c0 == null) {
                return t8;
            }
            throw c0958c0.cause;
        } catch (Throwable th3) {
            C0957c.m5595a();
            throw th3;
        }
    }

    @Override // p019av.C0995j2
    /* JADX INFO: renamed from: s0 */
    public boolean mo5660s0() {
        return true;
    }
}
