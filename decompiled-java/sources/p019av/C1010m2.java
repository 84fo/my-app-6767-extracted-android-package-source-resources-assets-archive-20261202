package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import p140fu.C5446b;
import p182hv.C6364a;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: av.m2 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m29992d2 = {"Lav/m2;", "Lav/w2;", "Lkotlin/coroutines/CoroutineContext;", "parentContext", "Lkotlin/Function2;", "Lav/p0;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "block", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)V", "E0", "()V", "d", "Leu/b;", "continuation", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C1010m2 extends C1051w2 {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4681b<Unit> continuation;

    public C1010m2(@NotNull CoroutineContext coroutineContext, @NotNull Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super Unit>, ? extends Object> function2) {
        super(coroutineContext, false);
        this.continuation = C5446b.m24839a(function2, this, this);
    }

    @Override // p019av.C0995j2
    /* JADX INFO: renamed from: E0 */
    public void mo5739E0() throws Throwable {
        C6364a.m27381b(this.continuation, this);
    }
}
