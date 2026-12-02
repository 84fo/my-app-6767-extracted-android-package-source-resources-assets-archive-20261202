package p036c0;

import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionShouldUseMrirQuirk;
import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExcludedSupportedSizesQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import androidx.camera.camera2.internal.compat.quirk.FlashAvailabilityBufferUnderflowQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCapturePixelHDRPlusQuirk;
import androidx.camera.camera2.internal.compat.quirk.InvalidVideoProfilesQuirk;
import androidx.camera.camera2.internal.compat.quirk.Nexus4AndroidLTargetAspectRatioQuirk;
import androidx.camera.camera2.internal.compat.quirk.Preview3AThreadCrashQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewPixelHDRnetQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewUnderExposureQuirk;
import androidx.camera.camera2.internal.compat.quirk.RepeatingStreamConstraintForVideoRecordingQuirk;
import androidx.camera.camera2.internal.compat.quirk.SmallDisplaySizeQuirk;
import androidx.camera.camera2.internal.compat.quirk.StillCaptureFlashStopRepeatingQuirk;
import androidx.camera.camera2.internal.compat.quirk.TextureViewIsClosedQuirk;
import androidx.camera.camera2.internal.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import androidx.camera.camera2.internal.compat.quirk.ZslDisablerQuirk;
import java.util.ArrayList;
import java.util.List;
import p297n0.C8485h3;
import p297n0.InterfaceC8479g3;

/* JADX INFO: renamed from: c0.f */
/* JADX INFO: loaded from: classes.dex */
public class C1435f {
    /* JADX INFO: renamed from: a */
    public static List<InterfaceC8479g3> m7713a(C8485h3 c8485h3) {
        ArrayList arrayList = new ArrayList();
        if (c8485h3.m34861a(ImageCapturePixelHDRPlusQuirk.class, ImageCapturePixelHDRPlusQuirk.m1352g())) {
            arrayList.add(new ImageCapturePixelHDRPlusQuirk());
        }
        if (c8485h3.m34861a(ExtraCroppingQuirk.class, ExtraCroppingQuirk.m1320i())) {
            arrayList.add(new ExtraCroppingQuirk());
        }
        if (c8485h3.m34861a(Nexus4AndroidLTargetAspectRatioQuirk.class, Nexus4AndroidLTargetAspectRatioQuirk.m1375h())) {
            arrayList.add(new Nexus4AndroidLTargetAspectRatioQuirk());
        }
        if (c8485h3.m34861a(ExcludedSupportedSizesQuirk.class, ExcludedSupportedSizesQuirk.m1309x())) {
            arrayList.add(new ExcludedSupportedSizesQuirk());
        }
        if (c8485h3.m34861a(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class, CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.m1300g())) {
            arrayList.add(new CrashWhenTakingPhotoWithAutoFlashAEModeQuirk());
        }
        if (c8485h3.m34861a(PreviewPixelHDRnetQuirk.class, PreviewPixelHDRnetQuirk.m1380g())) {
            arrayList.add(new PreviewPixelHDRnetQuirk());
        }
        if (c8485h3.m34861a(StillCaptureFlashStopRepeatingQuirk.class, StillCaptureFlashStopRepeatingQuirk.m1393g())) {
            arrayList.add(new StillCaptureFlashStopRepeatingQuirk());
        }
        if (c8485h3.m34861a(ExtraSupportedSurfaceCombinationsQuirk.class, ExtraSupportedSurfaceCombinationsQuirk.m1329l())) {
            arrayList.add(new ExtraSupportedSurfaceCombinationsQuirk());
        }
        if (c8485h3.m34861a(FlashAvailabilityBufferUnderflowQuirk.class, FlashAvailabilityBufferUnderflowQuirk.m1335h())) {
            arrayList.add(new FlashAvailabilityBufferUnderflowQuirk());
        }
        if (c8485h3.m34861a(RepeatingStreamConstraintForVideoRecordingQuirk.class, RepeatingStreamConstraintForVideoRecordingQuirk.m1390h())) {
            arrayList.add(new RepeatingStreamConstraintForVideoRecordingQuirk());
        }
        if (c8485h3.m34861a(TextureViewIsClosedQuirk.class, TextureViewIsClosedQuirk.m1396g())) {
            arrayList.add(new TextureViewIsClosedQuirk());
        }
        if (c8485h3.m34861a(CaptureSessionOnClosedNotCalledQuirk.class, CaptureSessionOnClosedNotCalledQuirk.m1294g())) {
            arrayList.add(new CaptureSessionOnClosedNotCalledQuirk());
        }
        if (c8485h3.m34861a(TorchIsClosedAfterImageCapturingQuirk.class, TorchIsClosedAfterImageCapturingQuirk.m1403g())) {
            arrayList.add(new TorchIsClosedAfterImageCapturingQuirk());
        }
        if (c8485h3.m34861a(ZslDisablerQuirk.class, ZslDisablerQuirk.m1414j())) {
            arrayList.add(new ZslDisablerQuirk());
        }
        if (c8485h3.m34861a(ExtraSupportedOutputSizeQuirk.class, ExtraSupportedOutputSizeQuirk.m1323j())) {
            arrayList.add(new ExtraSupportedOutputSizeQuirk());
        }
        if (c8485h3.m34861a(InvalidVideoProfilesQuirk.class, InvalidVideoProfilesQuirk.m1369t())) {
            arrayList.add(new InvalidVideoProfilesQuirk());
        }
        if (c8485h3.m34861a(Preview3AThreadCrashQuirk.class, Preview3AThreadCrashQuirk.m1377g())) {
            arrayList.add(new Preview3AThreadCrashQuirk());
        }
        if (c8485h3.m34861a(SmallDisplaySizeQuirk.class, SmallDisplaySizeQuirk.m1391h())) {
            arrayList.add(new SmallDisplaySizeQuirk());
        }
        if (c8485h3.m34861a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.m1388g())) {
            arrayList.add(PreviewUnderExposureQuirk.f1451a);
        }
        if (c8485h3.m34861a(CaptureSessionShouldUseMrirQuirk.class, CaptureSessionShouldUseMrirQuirk.m1295g())) {
            arrayList.add(new CaptureSessionShouldUseMrirQuirk());
        }
        return arrayList;
    }
}
