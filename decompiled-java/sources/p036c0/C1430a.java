package p036c0;

import androidx.camera.camera2.internal.compat.quirk.AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk;
import androidx.camera.camera2.internal.compat.quirk.AeFpsRangeLegacyQuirk;
import androidx.camera.camera2.internal.compat.quirk.AfRegionFlipHorizontallyQuirk;
import androidx.camera.camera2.internal.compat.quirk.AspectRatioLegacyApi21Quirk;
import androidx.camera.camera2.internal.compat.quirk.CamcorderProfileResolutionQuirk;
import androidx.camera.camera2.internal.compat.quirk.CameraNoResponseWhenEnablingFlashQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureNoResponseQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk;
import androidx.camera.camera2.internal.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.internal.compat.quirk.FlashTooSlowQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFlashNotFireQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureWashedOutImageQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureWithFlashUnderexposureQuirk;
import androidx.camera.camera2.internal.compat.quirk.IncorrectCaptureStateQuirk;
import androidx.camera.camera2.internal.compat.quirk.JpegCaptureDownsizingQuirk;
import androidx.camera.camera2.internal.compat.quirk.JpegHalCorruptImageQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraOutputConfigNullPointerQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraSurfaceCleanupQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewDelayWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewStretchWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.internal.compat.quirk.TemporalNoiseQuirk;
import androidx.camera.camera2.internal.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk;
import androidx.camera.camera2.internal.compat.quirk.YuvImageOnePixelShiftQuirk;
import java.util.ArrayList;
import p001a0.C0008c0;
import p144g0.C5555r1;
import p297n0.C8485h3;
import p297n0.C8491i3;
import p297n0.C8503k3;

/* JADX INFO: renamed from: c0.a */
/* JADX INFO: loaded from: classes.dex */
public class C1430a {
    /* JADX INFO: renamed from: a */
    public static C8503k3 m7704a(String str, C0008c0 c0008c0) {
        C8485h3 c8485h3M34910a = C8491i3.m34909b().m34910a();
        ArrayList arrayList = new ArrayList();
        if (c8485h3M34910a.m34861a(AeFpsRangeLegacyQuirk.class, AeFpsRangeLegacyQuirk.m1282h(c0008c0))) {
            arrayList.add(new AeFpsRangeLegacyQuirk(c0008c0));
        }
        if (c8485h3M34910a.m34861a(AspectRatioLegacyApi21Quirk.class, AspectRatioLegacyApi21Quirk.m1287h(c0008c0))) {
            arrayList.add(new AspectRatioLegacyApi21Quirk());
        }
        if (c8485h3M34910a.m34861a(JpegHalCorruptImageQuirk.class, JpegHalCorruptImageQuirk.m1371g(c0008c0))) {
            arrayList.add(new JpegHalCorruptImageQuirk());
        }
        if (c8485h3M34910a.m34861a(JpegCaptureDownsizingQuirk.class, JpegCaptureDownsizingQuirk.m1370g(c0008c0))) {
            arrayList.add(new JpegCaptureDownsizingQuirk());
        }
        if (c8485h3M34910a.m34861a(CamcorderProfileResolutionQuirk.class, CamcorderProfileResolutionQuirk.m1289h(c0008c0))) {
            arrayList.add(new CamcorderProfileResolutionQuirk(c0008c0));
        }
        if (c8485h3M34910a.m34861a(CaptureNoResponseQuirk.class, CaptureNoResponseQuirk.m1293g(c0008c0))) {
            arrayList.add(new CaptureNoResponseQuirk());
        }
        if (c8485h3M34910a.m34861a(LegacyCameraOutputConfigNullPointerQuirk.class, LegacyCameraOutputConfigNullPointerQuirk.m1372g(c0008c0))) {
            arrayList.add(new LegacyCameraOutputConfigNullPointerQuirk());
        }
        if (c8485h3M34910a.m34861a(LegacyCameraSurfaceCleanupQuirk.class, LegacyCameraSurfaceCleanupQuirk.m1374h(c0008c0))) {
            arrayList.add(new LegacyCameraSurfaceCleanupQuirk());
        }
        if (c8485h3M34910a.m34861a(ImageCaptureWashedOutImageQuirk.class, ImageCaptureWashedOutImageQuirk.m1353g(c0008c0))) {
            arrayList.add(new ImageCaptureWashedOutImageQuirk());
        }
        if (c8485h3M34910a.m34861a(CameraNoResponseWhenEnablingFlashQuirk.class, CameraNoResponseWhenEnablingFlashQuirk.m1291g(c0008c0))) {
            arrayList.add(new CameraNoResponseWhenEnablingFlashQuirk());
        }
        if (c8485h3M34910a.m34861a(YuvImageOnePixelShiftQuirk.class, YuvImageOnePixelShiftQuirk.m1410m(c0008c0))) {
            arrayList.add(new YuvImageOnePixelShiftQuirk());
        }
        if (c8485h3M34910a.m34861a(FlashTooSlowQuirk.class, FlashTooSlowQuirk.m1337h(c0008c0))) {
            arrayList.add(new FlashTooSlowQuirk());
        }
        if (c8485h3M34910a.m34861a(AfRegionFlipHorizontallyQuirk.class, AfRegionFlipHorizontallyQuirk.m1286g(c0008c0))) {
            arrayList.add(new AfRegionFlipHorizontallyQuirk());
        }
        if (c8485h3M34910a.m34861a(ConfigureSurfaceToSecondarySessionFailQuirk.class, ConfigureSurfaceToSecondarySessionFailQuirk.m1299g(c0008c0))) {
            arrayList.add(new ConfigureSurfaceToSecondarySessionFailQuirk());
        }
        if (c8485h3M34910a.m34861a(PreviewOrientationIncorrectQuirk.class, PreviewOrientationIncorrectQuirk.m1379g(c0008c0))) {
            arrayList.add(new PreviewOrientationIncorrectQuirk());
        }
        if (c8485h3M34910a.m34861a(CaptureSessionStuckQuirk.class, CaptureSessionStuckQuirk.m1296g(c0008c0))) {
            arrayList.add(new CaptureSessionStuckQuirk());
        }
        if (c8485h3M34910a.m34861a(ImageCaptureFlashNotFireQuirk.class, ImageCaptureFlashNotFireQuirk.m1351g(c0008c0))) {
            arrayList.add(new ImageCaptureFlashNotFireQuirk());
        }
        if (c8485h3M34910a.m34861a(ImageCaptureWithFlashUnderexposureQuirk.class, ImageCaptureWithFlashUnderexposureQuirk.m1354g(c0008c0))) {
            arrayList.add(new ImageCaptureWithFlashUnderexposureQuirk());
        }
        if (c8485h3M34910a.m34861a(ImageCaptureFailWithAutoFlashQuirk.class, ImageCaptureFailWithAutoFlashQuirk.m1338g(c0008c0))) {
            arrayList.add(new ImageCaptureFailWithAutoFlashQuirk());
        }
        if (c8485h3M34910a.m34861a(IncorrectCaptureStateQuirk.class, IncorrectCaptureStateQuirk.m1355g(c0008c0))) {
            arrayList.add(new IncorrectCaptureStateQuirk());
        }
        if (c8485h3M34910a.m34861a(TorchFlashRequiredFor3aUpdateQuirk.class, TorchFlashRequiredFor3aUpdateQuirk.m1401l(c0008c0))) {
            arrayList.add(new TorchFlashRequiredFor3aUpdateQuirk(c0008c0));
        }
        if (c8485h3M34910a.m34861a(PreviewStretchWhenVideoCaptureIsBoundQuirk.class, PreviewStretchWhenVideoCaptureIsBoundQuirk.m1387m())) {
            arrayList.add(new PreviewStretchWhenVideoCaptureIsBoundQuirk());
        }
        if (c8485h3M34910a.m34861a(PreviewDelayWhenVideoCaptureIsBoundQuirk.class, PreviewDelayWhenVideoCaptureIsBoundQuirk.m1378g())) {
            arrayList.add(new PreviewDelayWhenVideoCaptureIsBoundQuirk());
        }
        if (c8485h3M34910a.m34861a(ImageCaptureFailedWhenVideoCaptureIsBoundQuirk.class, ImageCaptureFailedWhenVideoCaptureIsBoundQuirk.m1349n())) {
            arrayList.add(new ImageCaptureFailedWhenVideoCaptureIsBoundQuirk());
        }
        if (c8485h3M34910a.m34861a(TemporalNoiseQuirk.class, TemporalNoiseQuirk.m1395h(c0008c0))) {
            arrayList.add(new TemporalNoiseQuirk());
        }
        if (c8485h3M34910a.m34861a(ImageCaptureFailedForVideoSnapshotQuirk.class, ImageCaptureFailedForVideoSnapshotQuirk.m1341i())) {
            arrayList.add(new ImageCaptureFailedForVideoSnapshotQuirk());
        }
        if (c8485h3M34910a.m34861a(CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk.class, CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk.m1297g(c0008c0))) {
            arrayList.add(new CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk());
        }
        if (c8485h3M34910a.m34861a(AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk.class, AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk.m1280h())) {
            arrayList.add(new AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk());
        }
        C8503k3 c8503k3 = new C8503k3(arrayList);
        C5555r1.m25289a("CameraQuirks", "camera2 CameraQuirks = " + C8503k3.m34946d(c8503k3));
        return c8503k3;
    }
}
