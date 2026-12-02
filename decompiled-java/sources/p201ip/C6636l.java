package p201ip;

import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.governmentid.video_capture.VideoCaptureConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p254ks.C7377c;
import p254ks.InterfaceC7375a;
import p509vo.C12161d2;
import p628zn.EnumC13875a;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ip.l */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0005R\u0011\u0010\u0018\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m29992d2 = {"Lip/l;", BuildConfig.FLAVOR, "Lks/a;", "webRtcManager", "<init>", "(Lks/a;)V", "Lvo/d2$a;", "renderProps", BuildConfig.FLAVOR, "f", "(Lvo/d2$a;)Z", "c", "Lzn/a;", "e", "(Lvo/d2$a;)Lzn/a;", BuildConfig.FLAVOR, "a", "()V", "Lks/a;", "b", "()Lks/a;", "setWebRtcManager", "d", "()Z", "isWebRtcConnected", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C6636l {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public InterfaceC7375a webRtcManager;

    public C6636l(@Nullable InterfaceC7375a interfaceC7375a) {
        this.webRtcManager = interfaceC7375a;
    }

    /* JADX INFO: renamed from: a */
    public final void m28059a() {
        InterfaceC7375a interfaceC7375a = this.webRtcManager;
        if (interfaceC7375a != null) {
            interfaceC7375a.m30843e();
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final InterfaceC7375a getWebRtcManager() {
        return this.webRtcManager;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m28061c(@NotNull C12161d2.a renderProps) {
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        EnumC13875a enumC13875aM28063e = m28063e(renderProps);
        return enumC13875aM28063e == EnumC13875a.Stream || enumC13875aM28063e == EnumC13875a.Upload;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m28062d() {
        InterfaceC7375a interfaceC7375a = this.webRtcManager;
        return interfaceC7375a != null && interfaceC7375a.isConnected();
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final EnumC13875a m28063e(@NotNull C12161d2.a renderProps) {
        EnumC13875a enumC13875a;
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        VideoCaptureConfig videoCaptureConfigM47026H = renderProps.m47026H();
        List<EnumC13875a> listM16803g = videoCaptureConfigM47026H.m16803g();
        if (!videoCaptureConfigM47026H.m16805j()) {
            return EnumC13875a.None;
        }
        InterfaceC7375a interfaceC7375a = this.webRtcManager;
        boolean zM30842d = interfaceC7375a != null ? interfaceC7375a.m30842d() : false;
        InterfaceC7375a interfaceC7375a2 = this.webRtcManager;
        boolean zM30846h = interfaceC7375a2 != null ? interfaceC7375a2.m30846h() : true;
        if (CollectionsKt.firstOrNull(videoCaptureConfigM47026H.m16803g()) == EnumC13875a.Stream && !C7377c.m30851d()) {
            List<EnumC13875a> listM16803g2 = videoCaptureConfigM47026H.m16803g();
            EnumC13875a enumC13875a2 = EnumC13875a.Upload;
            return listM16803g2.contains(enumC13875a2) ? enumC13875a2 : EnumC13875a.None;
        }
        if (zM30846h) {
            EnumC13875a enumC13875a3 = EnumC13875a.Upload;
            if (listM16803g.contains(enumC13875a3)) {
                return enumC13875a3;
            }
        }
        return (zM30842d || (enumC13875a = (EnumC13875a) CollectionsKt.firstOrNull(listM16803g)) == null) ? EnumC13875a.None : enumC13875a;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m28064f(@NotNull C12161d2.a renderProps) {
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        return (renderProps.m47026H().m16805j() && CollectionsKt.firstOrNull(renderProps.m47026H().m16803g()) == EnumC13875a.Stream && !C7377c.m30851d()) ? false : true;
    }

    public /* synthetic */ C6636l(InterfaceC7375a interfaceC7375a, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? C7377c.m30849b() : interfaceC7375a);
    }
}
