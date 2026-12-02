package p297n0;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p144g0.AbstractC5576w2;
import p144g0.C5512g2;
import p144g0.InterfaceC5581y;
import p205j0.ResolvedFeatureGroup;
import p433s0.C10858f;
import p433s0.CalculatedUseCaseInfo;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n0.c4 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000eR(\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0015\u0010\u0003\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0010\u0010\u0014¨\u0006\u0017"}, m29992d2 = {"Ln0/c4;", BuildConfig.FLAVOR, "<init>", "()V", "Ln0/o0;", "cameraInfoInternal", "Lg0/g2;", "sessionConfig", BuildConfig.FLAVOR, "findMaxSupportedFrameRate", "Lj0/b;", "resolvedFeatureGroup", "Ls0/b;", "c", "(Ln0/o0;Lg0/g2;ZLj0/b;)Ls0/b;", "Lg0/y;", "b", "Lg0/y;", "a", "()Lg0/y;", "(Lg0/y;)V", "getCameraUseCaseAdapterProvider$annotations", "cameraUseCaseAdapterProvider", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C8456c4 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C8456c4 f32349a = new C8456c4();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static InterfaceC5581y cameraUseCaseAdapterProvider;

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final InterfaceC5581y m34745a() {
        InterfaceC5581y interfaceC5581y = cameraUseCaseAdapterProvider;
        if (interfaceC5581y != null) {
            return interfaceC5581y;
        }
        Intrinsics.m30319u("cameraUseCaseAdapterProvider");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final void m34746b(@NotNull InterfaceC5581y interfaceC5581y) {
        Intrinsics.checkNotNullParameter(interfaceC5581y, "<set-?>");
        cameraUseCaseAdapterProvider = interfaceC5581y;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final CalculatedUseCaseInfo m34747c(@NotNull InterfaceC8520o0 cameraInfoInternal, @NotNull C5512g2 sessionConfig, boolean findMaxSupportedFrameRate, @Nullable ResolvedFeatureGroup resolvedFeatureGroup) {
        Intrinsics.checkNotNullParameter(cameraInfoInternal, "cameraInfoInternal");
        Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
        if (cameraUseCaseAdapterProvider == null) {
            throw new IllegalStateException("mCameraUseCaseAdapterProvider must be initialized first!");
        }
        InterfaceC5581y interfaceC5581yM34745a = m34745a();
        String strMo6202e = cameraInfoInternal.mo6202e();
        Intrinsics.checkNotNullExpressionValue(strMo6202e, "getCameraId(...)");
        C10858f c10858fMo25476a = interfaceC5581yM34745a.mo25476a(strMo6202e);
        c10858fMo25476a.m42824m0(sessionConfig.getViewPort());
        c10858fMo25476a.m42821i0(sessionConfig.m25194c());
        c10858fMo25476a.m42823l0(sessionConfig.getSessionType());
        c10858fMo25476a.m42822k0(sessionConfig.m25197f());
        List<AbstractC5576w2> listM25202k = sessionConfig.m25202k();
        if (resolvedFeatureGroup == null) {
            resolvedFeatureGroup = ResolvedFeatureGroup.Companion.m28531c(ResolvedFeatureGroup.INSTANCE, sessionConfig, cameraInfoInternal, null, 2, null);
        }
        CalculatedUseCaseInfo c10854bM42827o0 = c10858fMo25476a.m42827o0(listM25202k, resolvedFeatureGroup, findMaxSupportedFrameRate);
        Intrinsics.checkNotNullExpressionValue(c10854bM42827o0, "simulateAddUseCases(...)");
        return c10854bM42827o0;
    }
}
