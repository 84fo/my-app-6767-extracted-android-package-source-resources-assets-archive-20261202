package p538wn;

import android.graphics.Rect;
import android.view.View;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import sn.InterfaceC11031i;

/* JADX INFO: renamed from: wn.b */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lwn/a;", "Lsn/i;", "cameraController", "Landroid/view/View;", "pointOfInterestView", BuildConfig.FLAVOR, "a", "(Lwn/a;Lsn/i;Landroid/view/View;)V", "camera_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12634b {
    /* JADX INFO: renamed from: a */
    public static final void m48298a(@NotNull InterfaceC12633a interfaceC12633a, @NotNull InterfaceC11031i cameraController, @NotNull View pointOfInterestView) {
        Intrinsics.checkNotNullParameter(interfaceC12633a, "<this>");
        Intrinsics.checkNotNullParameter(cameraController, "cameraController");
        Intrinsics.checkNotNullParameter(pointOfInterestView, "pointOfInterestView");
        int[] iArr = new int[2];
        pointOfInterestView.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        Rect rect = new Rect(i10, iArr[1], pointOfInterestView.getWidth() + i10, iArr[1] + pointOfInterestView.getHeight());
        View viewMo43371c = cameraController.mo43371c();
        viewMo43371c.getLocationOnScreen(iArr);
        int i11 = iArr[0];
        interfaceC12633a.mo43389b(rect, new Rect(i11, iArr[1], viewMo43371c.getWidth() + i11, iArr[1] + viewMo43371c.getHeight()));
    }
}
