package p087dv;

import com.github.luben.zstd.BuildConfig;
import cv.EnumC3461a;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: dv.l0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m29992d2 = {"Ldv/l0;", "T", BuildConfig.FLAVOR, "Ldv/h;", "upstream", BuildConfig.FLAVOR, "extraBufferCapacity", "Lcv/a;", "onBufferOverflow", "Lkotlin/coroutines/CoroutineContext;", "context", "<init>", "(Ldv/h;ILcv/a;Lkotlin/coroutines/CoroutineContext;)V", "a", "Ldv/h;", "b", "I", "c", "Lcv/a;", "d", "Lkotlin/coroutines/CoroutineContext;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C3929l0<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3920h<T> upstream;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int extraBufferCapacity;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EnumC3461a onBufferOverflow;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext context;

    /* JADX WARN: Multi-variable type inference failed */
    public C3929l0(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, int i10, @NotNull EnumC3461a enumC3461a, @NotNull CoroutineContext coroutineContext) {
        this.upstream = interfaceC3920h;
        this.extraBufferCapacity = i10;
        this.onBufferOverflow = enumC3461a;
        this.context = coroutineContext;
    }
}
