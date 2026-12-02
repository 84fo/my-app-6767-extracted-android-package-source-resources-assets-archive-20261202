package kotlin;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.InterfaceC6008e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: ev.a0 */
/* JADX INFO: loaded from: classes2.dex */
@p638kotlin.Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u0004B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0017\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m29992d2 = {"Lev/a0;", "T", "Leu/b;", "Lgu/e;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "uCont", "Lkotlin/coroutines/CoroutineContext;", "context", "<init>", "(Leu/b;Lkotlin/coroutines/CoroutineContext;)V", "Lzt/n;", "result", BuildConfig.FLAVOR, "resumeWith", "(Ljava/lang/Object;)V", "a", "Leu/b;", "b", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "getCallerFrame", "()Lgu/e;", "callerFrame", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C4686a0<T> implements InterfaceC4681b<T>, InterfaceC6008e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4681b<T> uCont;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext context;

    /* JADX WARN: Multi-variable type inference failed */
    public C4686a0(@NotNull InterfaceC4681b<? super T> interfaceC4681b, @NotNull CoroutineContext coroutineContext) {
        this.uCont = interfaceC4681b;
        this.context = coroutineContext;
    }

    @Override // gu.InterfaceC6008e
    @Nullable
    public InterfaceC6008e getCallerFrame() {
        InterfaceC4681b<T> interfaceC4681b = this.uCont;
        if (interfaceC4681b instanceof InterfaceC6008e) {
            return (InterfaceC6008e) interfaceC4681b;
        }
        return null;
    }

    @Override // eu.InterfaceC4681b
    @NotNull
    public CoroutineContext getContext() {
        return this.context;
    }

    @Override // eu.InterfaceC4681b
    public void resumeWith(@NotNull Object result) {
        this.uCont.resumeWith(result);
    }
}
