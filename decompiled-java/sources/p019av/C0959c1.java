package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5446b;
import p140fu.C5447c;
import p157gv.C6018a0;
import p157gv.C6035j;
import p638kotlin.Metadata;
import p638kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: av.c1 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0012\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u000b\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¨\u0006\u0017"}, m29992d2 = {"Lav/c1;", "T", "Lgv/a0;", "Lkotlin/coroutines/CoroutineContext;", "context", "Leu/b;", "uCont", "<init>", "(Lkotlin/coroutines/CoroutineContext;Leu/b;)V", BuildConfig.FLAVOR, "b1", "()Z", "a1", BuildConfig.FLAVOR, "state", BuildConfig.FLAVOR, "P", "(Ljava/lang/Object;)V", "T0", "Y0", "()Ljava/lang/Object;", "Lkotlinx/atomicfu/AtomicInt;", "_decision", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C0959c1<T> extends C6018a0<T> {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4320e = AtomicIntegerFieldUpdater.newUpdater(C0959c1.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    public C0959c1(@NotNull CoroutineContext coroutineContext, @NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        super(coroutineContext, interfaceC4681b);
    }

    /* JADX INFO: renamed from: a1 */
    private final boolean m5600a1() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f4320e;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f4320e.compareAndSet(this, 0, 2));
        return true;
    }

    /* JADX INFO: renamed from: b1 */
    private final boolean m5601b1() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f4320e;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f4320e.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // p157gv.C6018a0, p019av.C0995j2
    /* JADX INFO: renamed from: P */
    public void mo5602P(@Nullable Object state) throws C0954b1 {
        mo5569T0(state);
    }

    @Override // p157gv.C6018a0, p019av.AbstractC0947a
    /* JADX INFO: renamed from: T0 */
    public void mo5569T0(@Nullable Object state) throws C0954b1 {
        if (m5600a1()) {
            return;
        }
        C6035j.m26436b(C5446b.m24841c(this.uCont), C0968e0.m5641a(state, this.uCont));
    }

    @Nullable
    /* JADX INFO: renamed from: Y0 */
    public final Object m5603Y0() {
        if (m5601b1()) {
            return C5447c.m24843e();
        }
        Object objM5813h = C1000k2.m5813h(m5772l0());
        if (objM5813h instanceof C0958c0) {
            throw ((C0958c0) objM5813h).cause;
        }
        return objM5813h;
    }
}
