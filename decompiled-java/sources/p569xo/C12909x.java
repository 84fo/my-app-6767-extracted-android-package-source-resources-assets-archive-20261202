package p569xo;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p201ip.EnumC6648x;
import p509vo.AbstractC12189j0;
import p509vo.InterfaceC12267y3;
import p628zn.EnumC13875a;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: xo.x */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0015\u0010\u0006\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003¨\u0006\u0007"}, m29992d2 = {"Lvo/y3$b;", BuildConfig.FLAVOR, "a", "(Lvo/y3$b;)Z", "waitingOnWebRtcSetup", "b", "webRtcCaptureInProgress", "government-id_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12909x {
    /* JADX INFO: renamed from: a */
    public static final boolean m49432a(@NotNull InterfaceC12267y3.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        return (bVar.getState() instanceof AbstractC12189j0.WaitForAutocapture) && bVar.getVideoCaptureMethod() == EnumC13875a.Stream && ((AbstractC12189j0.WaitForAutocapture) bVar.getState()).getWebRtcState() != EnumC6648x.Connected;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m49433b(@NotNull InterfaceC12267y3.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        return (bVar.getState() instanceof AbstractC12189j0.WaitForAutocapture) && bVar.getVideoCaptureMethod() == EnumC13875a.Stream && ((AbstractC12189j0.WaitForAutocapture) bVar.getState()).getWebRtcState() == EnumC6648x.Connected;
    }
}
