package p019av;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: av.t2 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m29992d2 = {"Lav/t2;", "T", "Lav/i2;", "Lav/p;", "continuation", "<init>", "(Lav/p;)V", BuildConfig.FLAVOR, "cause", BuildConfig.FLAVOR, "x", "(Ljava/lang/Throwable;)V", "e", "Lav/p;", BuildConfig.FLAVOR, "w", "()Z", "onCancelling", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C1039t2<T> extends AbstractC0990i2 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C1020p<T> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public C1039t2(@NotNull C1020p<? super T> c1020p) {
        this.continuation = c1020p;
    }

    @Override // p019av.AbstractC0990i2
    /* JADX INFO: renamed from: w */
    public boolean mo5592w() {
        return false;
    }

    @Override // p019av.AbstractC0990i2
    /* JADX INFO: renamed from: x */
    public void mo5593x(@Nullable Throwable cause) {
        Object objM5772l0 = m5710v().m5772l0();
        if (objM5772l0 instanceof C0958c0) {
            C1020p<T> c1020p = this.continuation;
            C13946n.Companion companion = C13946n.INSTANCE;
            c1020p.resumeWith(C13946n.m52691b(C13947o.m52700a(((C0958c0) objM5772l0).cause)));
        } else {
            C1020p<T> c1020p2 = this.continuation;
            C13946n.Companion companion2 = C13946n.INSTANCE;
            c1020p2.resumeWith(C13946n.m52691b(C1000k2.m5813h(objM5772l0)));
        }
    }
}
