package p019av;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: av.w2 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0012\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"Lav/w2;", "Lav/a;", BuildConfig.FLAVOR, "Lkotlin/coroutines/CoroutineContext;", "parentContext", BuildConfig.FLAVOR, "active", "<init>", "(Lkotlin/coroutines/CoroutineContext;Z)V", BuildConfig.FLAVOR, "exception", "o0", "(Ljava/lang/Throwable;)Z", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public class C1051w2 extends AbstractC0947a<Unit> {
    public C1051w2(@NotNull CoroutineContext coroutineContext, boolean z10) {
        super(coroutineContext, true, z10);
    }

    @Override // p019av.C0995j2
    /* JADX INFO: renamed from: o0 */
    public boolean mo5773o0(@NotNull Throwable exception) {
        C1013n0.m5846a(getContext(), exception);
        return true;
    }
}
