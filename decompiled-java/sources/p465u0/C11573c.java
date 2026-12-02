package p465u0;

import androidx.camera.core.internal.compat.quirk.CaptureFailedRetryQuirk;
import androidx.camera.core.internal.compat.quirk.ImageCaptureFailedForSpecificCombinationQuirk;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LargeJpegImageQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import androidx.camera.core.internal.compat.quirk.PreviewGreenTintQuirk;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import java.util.ArrayList;
import java.util.List;
import p297n0.C8485h3;
import p297n0.InterfaceC8479g3;

/* JADX INFO: renamed from: u0.c */
/* JADX INFO: loaded from: classes.dex */
public class C11573c {
    /* JADX INFO: renamed from: a */
    public static List<InterfaceC8479g3> m44969a(C8485h3 c8485h3) {
        ArrayList arrayList = new ArrayList();
        if (c8485h3.m34861a(ImageCaptureRotationOptionQuirk.class, ImageCaptureRotationOptionQuirk.m1488l())) {
            arrayList.add(new ImageCaptureRotationOptionQuirk());
        }
        if (c8485h3.m34861a(SurfaceOrderQuirk.class, SurfaceOrderQuirk.m1505g())) {
            arrayList.add(new SurfaceOrderQuirk());
        }
        if (c8485h3.m34861a(CaptureFailedRetryQuirk.class, CaptureFailedRetryQuirk.m1475h())) {
            arrayList.add(new CaptureFailedRetryQuirk());
        }
        if (c8485h3.m34861a(LowMemoryQuirk.class, LowMemoryQuirk.m1500g())) {
            arrayList.add(new LowMemoryQuirk());
        }
        if (c8485h3.m34861a(LargeJpegImageQuirk.class, LargeJpegImageQuirk.m1498j())) {
            arrayList.add(new LargeJpegImageQuirk());
        }
        if (c8485h3.m34861a(IncorrectJpegMetadataQuirk.class, IncorrectJpegMetadataQuirk.m1491k())) {
            arrayList.add(new IncorrectJpegMetadataQuirk());
        }
        if (c8485h3.m34861a(ImageCaptureFailedForSpecificCombinationQuirk.class, ImageCaptureFailedForSpecificCombinationQuirk.m1479j())) {
            arrayList.add(new ImageCaptureFailedForSpecificCombinationQuirk());
        }
        if (c8485h3.m34861a(PreviewGreenTintQuirk.class, PreviewGreenTintQuirk.m1501h())) {
            arrayList.add(PreviewGreenTintQuirk.f1516a);
        }
        return arrayList;
    }
}
