package p019av;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: av.k1 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m29992d2 = {"Lav/k1;", "Lav/i2;", "Lav/i1;", "handle", "<init>", "(Lav/i1;)V", BuildConfig.FLAVOR, "cause", BuildConfig.FLAVOR, "x", "(Ljava/lang/Throwable;)V", "e", "Lav/i1;", BuildConfig.FLAVOR, "w", "()Z", "onCancelling", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C0999k1 extends AbstractC0990i2 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0989i1 handle;

    public C0999k1(@NotNull InterfaceC0989i1 interfaceC0989i1) {
        this.handle = interfaceC0989i1;
    }

    @Override // p019av.AbstractC0990i2
    /* JADX INFO: renamed from: w */
    public boolean mo5592w() {
        return false;
    }

    @Override // p019av.AbstractC0990i2
    /* JADX INFO: renamed from: x */
    public void mo5593x(@Nullable Throwable cause) {
        this.handle.mo5685a();
    }
}
