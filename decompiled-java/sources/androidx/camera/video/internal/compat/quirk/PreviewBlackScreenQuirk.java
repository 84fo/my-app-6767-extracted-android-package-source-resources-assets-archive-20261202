package androidx.camera.video.internal.compat.quirk;

import android.annotation.SuppressLint;
import android.os.Build;
import androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.text.C7318x;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m29992d2 = {"Landroidx/camera/video/internal/compat/quirk/PreviewBlackScreenQuirk;", "Landroidx/camera/core/internal/compat/quirk/SurfaceProcessingQuirk;", "<init>", "()V", "a", "camera-video_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
@SuppressLint({"CameraXQuirksClassDetector"})
public final class PreviewBlackScreenQuirk implements SurfaceProcessingQuirk {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b */
    public static final boolean f1526b;

    /* JADX INFO: renamed from: c */
    public static final boolean f1527c;

    /* JADX INFO: renamed from: androidx.camera.video.internal.compat.quirk.PreviewBlackScreenQuirk$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\b¨\u0006\n"}, m29992d2 = {"Landroidx/camera/video/internal/compat/quirk/PreviewBlackScreenQuirk$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "a", "()Z", "isMotorolaEdge20Fusion", "Z", "isSamsungSmT580", "camera-video_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m1566a() {
            return PreviewBlackScreenQuirk.f1526b || PreviewBlackScreenQuirk.f1527c;
        }

        public Companion() {
        }
    }

    static {
        String str = Build.BRAND;
        f1526b = C7318x.m30622E(str, "motorola", true) && C7318x.m30622E(Build.MODEL, "motorola edge 20 fusion", true);
        f1527c = C7318x.m30622E(str, Payload.SOURCE_SAMSUNG, true) && C7318x.m30622E(Build.MODEL, "sm-t580", true);
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m1565i() {
        return INSTANCE.m1566a();
    }
}
