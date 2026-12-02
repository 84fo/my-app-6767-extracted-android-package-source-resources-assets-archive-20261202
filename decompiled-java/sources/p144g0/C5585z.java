package p144g0;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p159h0.InterfaceC6073a;
import p297n0.C8459d1;
import p297n0.C8463e;
import p297n0.C8500k0;
import p297n0.InterfaceC8498j4;
import p297n0.InterfaceC8525p0;
import p433s0.C10858f;
import p433s0.InterfaceC10865m;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g0.z */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010JC\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJK\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, m29992d2 = {"Lg0/z;", "Lg0/y;", "Ln0/d1;", "cameraRepository", "Lh0/a;", "cameraCoordinator", "Ln0/j4;", "useCaseConfigFactory", "Ls0/m;", "streamSpecsCalculator", "<init>", "(Ln0/d1;Lh0/a;Ln0/j4;Ls0/m;)V", BuildConfig.FLAVOR, "cameraId", "Ls0/f;", "a", "(Ljava/lang/String;)Ls0/f;", "Ln0/p0;", "camera", "secondaryCamera", "Ln0/e;", "adapterCameraInfo", "secondaryAdapterCameraInfo", "Lg0/i0;", "compositionSettings", "secondaryCompositionSettings", "b", "(Ln0/p0;Ln0/p0;Ln0/e;Ln0/e;Lg0/i0;Lg0/i0;)Ls0/f;", "c", "Ln0/d1;", "Lh0/a;", "Ln0/j4;", "d", "Ls0/m;", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C5585z implements InterfaceC5581y {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C8459d1 cameraRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6073a cameraCoordinator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8498j4 useCaseConfigFactory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC10865m streamSpecsCalculator;

    public C5585z(@NotNull C8459d1 cameraRepository, @NotNull InterfaceC6073a cameraCoordinator, @NotNull InterfaceC8498j4 useCaseConfigFactory, @NotNull InterfaceC10865m streamSpecsCalculator) {
        Intrinsics.checkNotNullParameter(cameraRepository, "cameraRepository");
        Intrinsics.checkNotNullParameter(cameraCoordinator, "cameraCoordinator");
        Intrinsics.checkNotNullParameter(useCaseConfigFactory, "useCaseConfigFactory");
        Intrinsics.checkNotNullParameter(streamSpecsCalculator, "streamSpecsCalculator");
        this.cameraRepository = cameraRepository;
        this.cameraCoordinator = cameraCoordinator;
        this.useCaseConfigFactory = useCaseConfigFactory;
        this.streamSpecsCalculator = streamSpecsCalculator;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ C10858f m25486d(C5585z c5585z, InterfaceC8525p0 interfaceC8525p0, InterfaceC8525p0 interfaceC8525p1, C8463e c8463e, C8463e c8463e2, C5518i0 c5518i0, C5518i0 c5518i1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC8525p1 = null;
        }
        if ((i10 & 8) != 0) {
            c8463e2 = null;
        }
        if ((i10 & 16) != 0) {
            c5518i0 = C5518i0.f21646d;
        }
        if ((i10 & 32) != 0) {
            c5518i1 = C5518i0.f21646d;
        }
        return c5585z.m25487c(interfaceC8525p0, interfaceC8525p1, c8463e, c8463e2, c5518i0, c5518i1);
    }

    @Override // p144g0.InterfaceC5581y
    @NotNull
    /* JADX INFO: renamed from: a */
    public C10858f mo25476a(@NotNull String cameraId) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        InterfaceC8525p0 interfaceC8525p0M34753l = this.cameraRepository.m34753l(cameraId);
        Intrinsics.checkNotNullExpressionValue(interfaceC8525p0M34753l, "getCamera(...)");
        return m25486d(this, interfaceC8525p0M34753l, null, new C8463e(interfaceC8525p0M34753l.mo6150k(), C8500k0.m34945a()), null, null, null, 58, null);
    }

    @Override // p144g0.InterfaceC5581y
    @NotNull
    /* JADX INFO: renamed from: b */
    public C10858f mo25477b(@NotNull InterfaceC8525p0 camera, @Nullable InterfaceC8525p0 secondaryCamera, @NotNull C8463e adapterCameraInfo, @Nullable C8463e secondaryAdapterCameraInfo, @NotNull C5518i0 compositionSettings, @NotNull C5518i0 secondaryCompositionSettings) {
        Intrinsics.checkNotNullParameter(camera, "camera");
        Intrinsics.checkNotNullParameter(adapterCameraInfo, "adapterCameraInfo");
        Intrinsics.checkNotNullParameter(compositionSettings, "compositionSettings");
        Intrinsics.checkNotNullParameter(secondaryCompositionSettings, "secondaryCompositionSettings");
        return m25487c(camera, secondaryCamera, adapterCameraInfo, secondaryAdapterCameraInfo, compositionSettings, secondaryCompositionSettings);
    }

    /* JADX INFO: renamed from: c */
    public final C10858f m25487c(InterfaceC8525p0 camera, InterfaceC8525p0 secondaryCamera, C8463e adapterCameraInfo, C8463e secondaryAdapterCameraInfo, C5518i0 compositionSettings, C5518i0 secondaryCompositionSettings) {
        return new C10858f(camera, secondaryCamera, adapterCameraInfo, secondaryAdapterCameraInfo, compositionSettings, secondaryCompositionSettings, this.cameraCoordinator, this.streamSpecsCalculator, this.useCaseConfigFactory);
    }
}
