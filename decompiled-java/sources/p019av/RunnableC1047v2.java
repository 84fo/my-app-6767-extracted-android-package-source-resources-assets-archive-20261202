package p019av;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.Unit;

/* JADX INFO: renamed from: av.v2 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"Lav/v2;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "Lav/l0;", "dispatcher", "Lav/n;", BuildConfig.FLAVOR, "continuation", "<init>", "(Lav/l0;Lav/n;)V", "run", "()V", "a", "Lav/l0;", "b", "Lav/n;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class RunnableC1047v2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC1003l0 dispatcher;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1012n<Unit> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public RunnableC1047v2(@NotNull AbstractC1003l0 abstractC1003l0, @NotNull InterfaceC1012n<? super Unit> interfaceC1012n) {
        this.dispatcher = abstractC1003l0;
        this.continuation = interfaceC1012n;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.continuation.mo5836D(this.dispatcher, Unit.f28062a);
    }
}
