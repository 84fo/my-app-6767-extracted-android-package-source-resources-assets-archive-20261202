package androidx.camera.core.internal.compat.quirk;

import android.annotation.SuppressLint;
import android.os.Build;
import com.github.luben.zstd.BuildConfig;
import java.util.Collection;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import p144g0.AbstractC5576w2;
import p144g0.C5488a2;
import p297n0.InterfaceC8479g3;
import p297n0.InterfaceC8492i4;
import p297n0.InterfaceC8498j4;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0006¨\u0006\u0011"}, m29992d2 = {"Landroidx/camera/core/internal/compat/quirk/PreviewGreenTintQuirk;", "Ln0/g3;", "<init>", "()V", BuildConfig.FLAVOR, "h", "()Z", BuildConfig.FLAVOR, "cameraId", BuildConfig.FLAVOR, "Lg0/w2;", "appUseCases", "i", "(Ljava/lang/String;Ljava/util/Collection;)Z", "j", "g", "isMotoE20", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
@SuppressLint({"CameraXQuirksClassDetector"})
public final class PreviewGreenTintQuirk implements InterfaceC8479g3 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final PreviewGreenTintQuirk f1516a = new PreviewGreenTintQuirk();

    private PreviewGreenTintQuirk() {
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m1501h() {
        return f1516a.m1503g();
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m1502i(@NotNull String cameraId, @NotNull Collection<? extends AbstractC5576w2> appUseCases) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        Intrinsics.checkNotNullParameter(appUseCases, "appUseCases");
        PreviewGreenTintQuirk previewGreenTintQuirk = f1516a;
        if (previewGreenTintQuirk.m1503g()) {
            return previewGreenTintQuirk.m1504j(cameraId, appUseCases);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m1503g() {
        return C7318x.m30622E("motorola", Build.BRAND, true) && C7318x.m30622E("moto e20", Build.MODEL, true);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m1504j(String cameraId, Collection<? extends AbstractC5576w2> appUseCases) {
        boolean z10;
        boolean z11;
        if (Intrinsics.m30301c(cameraId, "0") && appUseCases.size() == 2) {
            Collection<? extends AbstractC5576w2> collection = appUseCases;
            boolean z12 = collection instanceof Collection;
            if (!z12 || !collection.isEmpty()) {
                Iterator<T> it = collection.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z10 = false;
                        break;
                    }
                    if (((AbstractC5576w2) it.next()) instanceof C5488a2) {
                        z10 = true;
                        break;
                    }
                }
            } else {
                z10 = false;
                break;
            }
            if (!z12 || !collection.isEmpty()) {
                Iterator<T> it2 = collection.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z11 = false;
                        break;
                    }
                    AbstractC5576w2 abstractC5576w2 = (AbstractC5576w2) it2.next();
                    if (abstractC5576w2.m25435l().mo34737a(InterfaceC8492i4.f32464G) && abstractC5576w2.m25435l().mo34921X() == InterfaceC8498j4.b.VIDEO_CAPTURE) {
                        z11 = true;
                        break;
                    }
                }
            } else {
                z11 = false;
                break;
            }
            if (z10 && z11) {
                return true;
            }
        }
        return false;
    }
}
