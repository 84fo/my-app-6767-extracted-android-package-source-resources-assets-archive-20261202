package cv;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p019av.C1013n0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: cv.u */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m29992d2 = {"Lcv/u;", "E", "Lcv/h;", "Lcv/v;", "Lkotlin/coroutines/CoroutineContext;", "parentContext", "Lcv/g;", "channel", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lcv/g;)V", BuildConfig.FLAVOR, "value", "Z0", "(Lkotlin/Unit;)V", BuildConfig.FLAVOR, "cause", BuildConfig.FLAVOR, "handled", "U0", "(Ljava/lang/Throwable;Z)V", "b", "()Z", "isActive", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C3481u<E> extends C3468h<E> implements InterfaceC3482v<E> {
    public C3481u(@NotNull CoroutineContext coroutineContext, @NotNull InterfaceC3467g<E> interfaceC3467g) {
        super(coroutineContext, interfaceC3467g, true, true);
    }

    @Override // p019av.AbstractC0947a
    /* JADX INFO: renamed from: U0 */
    public void mo5570U0(@NotNull Throwable cause, boolean handled) {
        if (m18498Y0().mo18375G(cause) || handled) {
            return;
        }
        C1013n0.m5846a(getContext(), cause);
    }

    @Override // p019av.AbstractC0947a
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public void mo5571V0(@NotNull Unit value) {
        InterfaceC3485y.a.m18545a(m18498Y0(), null, 1, null);
    }

    @Override // cv.InterfaceC3482v
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ InterfaceC3485y mo18544a() {
        return m18497X0();
    }

    @Override // p019av.AbstractC0947a, p019av.C0995j2, p019av.InterfaceC0965d2
    /* JADX INFO: renamed from: b */
    public boolean mo5574b() {
        return super.mo5574b();
    }
}
