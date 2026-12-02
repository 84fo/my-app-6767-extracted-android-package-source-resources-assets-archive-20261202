package p019av;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: av.v */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m29992d2 = {"Lav/v;", "Lav/i2;", "Lav/u;", "Lav/w;", "childJob", "<init>", "(Lav/w;)V", BuildConfig.FLAVOR, "cause", BuildConfig.FLAVOR, "x", "(Ljava/lang/Throwable;)V", BuildConfig.FLAVOR, "c", "(Ljava/lang/Throwable;)Z", "e", "Lav/w;", "Lav/d2;", "getParent", "()Lav/d2;", "parent", "w", "()Z", "onCancelling", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C1044v extends AbstractC0990i2 implements InterfaceC1040u {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1048w childJob;

    public C1044v(@NotNull InterfaceC1048w interfaceC1048w) {
        this.childJob = interfaceC1048w;
    }

    @Override // p019av.InterfaceC1040u
    /* JADX INFO: renamed from: c */
    public boolean mo5924c(@NotNull Throwable cause) {
        return m5710v().mo5761Y(cause);
    }

    @Override // p019av.InterfaceC1040u
    @NotNull
    public InterfaceC0965d2 getParent() {
        return m5710v();
    }

    @Override // p019av.AbstractC0990i2
    /* JADX INFO: renamed from: w */
    public boolean mo5592w() {
        return true;
    }

    @Override // p019av.AbstractC0990i2
    /* JADX INFO: renamed from: x */
    public void mo5593x(@Nullable Throwable cause) {
        this.childJob.mo5777u(m5710v());
    }
}
