package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p157gv.C6018a0;
import p157gv.C6040l0;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.coroutines.InterfaceC7241d;

/* JADX INFO: renamed from: av.i3 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0012R(\u0010\u001b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m29992d2 = {"Lav/i3;", "T", "Lgv/a0;", "Lkotlin/coroutines/CoroutineContext;", "context", "Leu/b;", "uCont", "<init>", "(Lkotlin/coroutines/CoroutineContext;Leu/b;)V", BuildConfig.FLAVOR, "oldValue", BuildConfig.FLAVOR, "a1", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V", BuildConfig.FLAVOR, "Y0", "()Z", "X0", "()V", "state", "T0", "(Ljava/lang/Object;)V", "Z0", "Ljava/lang/ThreadLocal;", "Lkotlin/Pair;", "e", "Ljava/lang/ThreadLocal;", "threadStateToRecover", "threadLocalIsSet", "Z", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C0991i3<T> extends C6018a0<T> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ThreadLocal<Pair<CoroutineContext, Object>> threadStateToRecover;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0991i3(@NotNull CoroutineContext coroutineContext, @NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        C0996j3 c0996j3 = C0996j3.f4381a;
        super(coroutineContext.get(c0996j3) == null ? coroutineContext.plus(c0996j3) : coroutineContext, interfaceC4681b);
        this.threadStateToRecover = new ThreadLocal<>();
        if (interfaceC4681b.getContext().get(InterfaceC7241d.INSTANCE) instanceof AbstractC1003l0) {
            return;
        }
        Object objM26458i = C6040l0.m26458i(coroutineContext, null);
        C6040l0.m26455f(coroutineContext, objM26458i);
        m5715a1(coroutineContext, objM26458i);
    }

    @Override // p157gv.C6018a0, p019av.AbstractC0947a
    /* JADX INFO: renamed from: T0 */
    public void mo5569T0(@Nullable Object state) {
        m5714Z0();
        Object objM5641a = C0968e0.m5641a(state, this.uCont);
        InterfaceC4681b<T> interfaceC4681b = this.uCont;
        CoroutineContext context = interfaceC4681b.getContext();
        Object objM26458i = C6040l0.m26458i(context, null);
        C0991i3<?> c0991i3M5730m = objM26458i != C6040l0.f23304a ? C0993j0.m5730m(interfaceC4681b, context, objM26458i) : null;
        try {
            this.uCont.resumeWith(objM5641a);
            Unit unit = Unit.f28062a;
        } finally {
            if (c0991i3M5730m == null || c0991i3M5730m.m5713Y0()) {
                C6040l0.m26455f(context, objM26458i);
            }
        }
    }

    @Override // p157gv.C6018a0
    /* JADX INFO: renamed from: X0 */
    public void mo5712X0() {
        m5714Z0();
    }

    /* JADX INFO: renamed from: Y0 */
    public final boolean m5713Y0() {
        boolean z10 = this.threadLocalIsSet && this.threadStateToRecover.get() == null;
        this.threadStateToRecover.remove();
        return !z10;
    }

    /* JADX INFO: renamed from: Z0 */
    public final void m5714Z0() {
        if (this.threadLocalIsSet) {
            Pair<CoroutineContext, Object> pair = this.threadStateToRecover.get();
            if (pair != null) {
                C6040l0.m26455f(pair.m29998a(), pair.m29999b());
            }
            this.threadStateToRecover.remove();
        }
    }

    /* JADX INFO: renamed from: a1 */
    public final void m5715a1(@NotNull CoroutineContext context, @Nullable Object oldValue) {
        this.threadLocalIsSet = true;
        this.threadStateToRecover.set(C13951s.m52708a(context, oldValue));
    }
}
