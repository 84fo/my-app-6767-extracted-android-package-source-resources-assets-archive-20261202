package p157gv;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.InterfaceC6008e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC0947a;
import p019av.C0954b1;
import p019av.C0968e0;
import p140fu.C5446b;
import p638kotlin.Metadata;
import p638kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: gv.a0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0010\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u0004B\u001d\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u0012\u0010\u000fR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0017\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m29992d2 = {"Lgv/a0;", "T", "Lav/a;", "Lgu/e;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "Lkotlin/coroutines/CoroutineContext;", "context", "Leu/b;", "uCont", "<init>", "(Lkotlin/coroutines/CoroutineContext;Leu/b;)V", BuildConfig.FLAVOR, "state", BuildConfig.FLAVOR, "P", "(Ljava/lang/Object;)V", "X0", "()V", "T0", "d", "Leu/b;", "getCallerFrame", "()Lgu/e;", "callerFrame", BuildConfig.FLAVOR, "s0", "()Z", "isScopedCoroutine", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public class C6018a0<T> extends AbstractC0947a<T> implements InterfaceC6008e {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4681b<T> uCont;

    /* JADX WARN: Multi-variable type inference failed */
    public C6018a0(@NotNull CoroutineContext coroutineContext, @NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        super(coroutineContext, true, true);
        this.uCont = interfaceC4681b;
    }

    @Override // p019av.C0995j2
    /* JADX INFO: renamed from: P */
    public void mo5602P(@Nullable Object state) throws C0954b1 {
        C6035j.m26436b(C5446b.m24841c(this.uCont), C0968e0.m5641a(state, this.uCont));
    }

    @Override // p019av.AbstractC0947a
    /* JADX INFO: renamed from: T0 */
    public void mo5569T0(@Nullable Object state) {
        InterfaceC4681b<T> interfaceC4681b = this.uCont;
        interfaceC4681b.resumeWith(C0968e0.m5641a(state, interfaceC4681b));
    }

    /* JADX INFO: renamed from: X0 */
    public void mo5712X0() {
    }

    @Override // gu.InterfaceC6008e
    @Nullable
    public final InterfaceC6008e getCallerFrame() {
        InterfaceC4681b<T> interfaceC4681b = this.uCont;
        if (interfaceC4681b instanceof InterfaceC6008e) {
            return (InterfaceC6008e) interfaceC4681b;
        }
        return null;
    }

    @Override // p019av.C0995j2
    /* JADX INFO: renamed from: s0 */
    public final boolean mo5660s0() {
        return true;
    }
}
