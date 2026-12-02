package kotlin;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import p157gv.C6018a0;
import p638kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: ev.n */
/* JADX INFO: loaded from: classes2.dex */
@p638kotlin.Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lev/n;", "T", "Lgv/a0;", "Lkotlin/coroutines/CoroutineContext;", "context", "Leu/b;", "uCont", "<init>", "(Lkotlin/coroutines/CoroutineContext;Leu/b;)V", BuildConfig.FLAVOR, "cause", BuildConfig.FLAVOR, "Y", "(Ljava/lang/Throwable;)Z", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C4701n<T> extends C6018a0<T> {
    public C4701n(@NotNull CoroutineContext coroutineContext, @NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        super(coroutineContext, interfaceC4681b);
    }

    @Override // p019av.C0995j2
    /* JADX INFO: renamed from: Y */
    public boolean mo5761Y(@NotNull Throwable cause) {
        if (cause instanceof C4698k) {
            return true;
        }
        return m5757T(cause);
    }
}
