package p234k1;

import androidx.camera.video.internal.compat.quirk.AudioEncoderIgnoresInputTimestampQuirk;
import androidx.camera.video.internal.compat.quirk.AudioTimestampFramePositionIncorrectQuirk;
import androidx.camera.video.internal.compat.quirk.CameraUseInconsistentTimebaseQuirk;
import androidx.camera.video.internal.compat.quirk.CodecStuckOnFlushQuirk;
import androidx.camera.video.internal.compat.quirk.DeactivateEncoderSurfaceBeforeStopEncoderQuirk;
import androidx.camera.video.internal.compat.quirk.EncoderNotUsePersistentInputSurfaceQuirk;
import androidx.camera.video.internal.compat.quirk.ExcludeStretchedVideoQualityQuirk;
import androidx.camera.video.internal.compat.quirk.ExtraSupportedQualityQuirk;
import androidx.camera.video.internal.compat.quirk.ExtraSupportedResolutionQuirk;
import androidx.camera.video.internal.compat.quirk.HdrRepeatingRequestFailureQuirk;
import androidx.camera.video.internal.compat.quirk.MediaCodecDefaultDataSpaceQuirk;
import androidx.camera.video.internal.compat.quirk.MediaCodecInfoReportIncorrectInfoQuirk;
import androidx.camera.video.internal.compat.quirk.MediaFormatMustNotUseFrameRateToFindEncoderQuirk;
import androidx.camera.video.internal.compat.quirk.MediaStoreVideoCannotWrite;
import androidx.camera.video.internal.compat.quirk.NegativeLatLongSavesIncorrectlyQuirk;
import androidx.camera.video.internal.compat.quirk.PrematureEndOfStreamVideoQuirk;
import androidx.camera.video.internal.compat.quirk.PreviewBlackScreenQuirk;
import androidx.camera.video.internal.compat.quirk.PreviewFreezeAfterHighSpeedRecordingQuirk;
import androidx.camera.video.internal.compat.quirk.ReportedVideoQualityNotSupportedQuirk;
import androidx.camera.video.internal.compat.quirk.SignalEosOutputBufferNotComeQuirk;
import androidx.camera.video.internal.compat.quirk.SizeCannotEncodeVideoQuirk;
import androidx.camera.video.internal.compat.quirk.StopCodecAfterSurfaceRemovalCrashMediaServerQuirk;
import androidx.camera.video.internal.compat.quirk.StretchedVideoResolutionQuirk;
import androidx.camera.video.internal.compat.quirk.VideoEncoderCrashQuirk;
import androidx.camera.video.internal.compat.quirk.VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk;
import java.util.ArrayList;
import java.util.List;
import p297n0.C8485h3;
import p297n0.InterfaceC8479g3;

/* JADX INFO: renamed from: k1.d */
/* JADX INFO: loaded from: classes.dex */
public class C6945d {
    /* JADX INFO: renamed from: a */
    public static List<InterfaceC8479g3> m29109a(C8485h3 c8485h3) {
        ArrayList arrayList = new ArrayList();
        if (c8485h3.m34861a(MediaFormatMustNotUseFrameRateToFindEncoderQuirk.class, MediaFormatMustNotUseFrameRateToFindEncoderQuirk.m1557g())) {
            arrayList.add(new MediaFormatMustNotUseFrameRateToFindEncoderQuirk());
        }
        if (c8485h3.m34861a(MediaCodecInfoReportIncorrectInfoQuirk.class, MediaCodecInfoReportIncorrectInfoQuirk.m1556p())) {
            arrayList.add(new MediaCodecInfoReportIncorrectInfoQuirk());
        }
        if (c8485h3.m34861a(DeactivateEncoderSurfaceBeforeStopEncoderQuirk.class, DeactivateEncoderSurfaceBeforeStopEncoderQuirk.m1524g())) {
            arrayList.add(new DeactivateEncoderSurfaceBeforeStopEncoderQuirk());
        }
        if (c8485h3.m34861a(CameraUseInconsistentTimebaseQuirk.class, CameraUseInconsistentTimebaseQuirk.m1519i())) {
            arrayList.add(new CameraUseInconsistentTimebaseQuirk());
        }
        if (c8485h3.m34861a(ReportedVideoQualityNotSupportedQuirk.class, ReportedVideoQualityNotSupportedQuirk.m1573l())) {
            arrayList.add(new ReportedVideoQualityNotSupportedQuirk());
        }
        if (c8485h3.m34861a(EncoderNotUsePersistentInputSurfaceQuirk.class, EncoderNotUsePersistentInputSurfaceQuirk.m1525g())) {
            arrayList.add(new EncoderNotUsePersistentInputSurfaceQuirk());
        }
        if (c8485h3.m34861a(VideoEncoderCrashQuirk.class, VideoEncoderCrashQuirk.m1587h())) {
            arrayList.add(new VideoEncoderCrashQuirk());
        }
        if (c8485h3.m34861a(ExcludeStretchedVideoQualityQuirk.class, ExcludeStretchedVideoQualityQuirk.m1533n())) {
            arrayList.add(new ExcludeStretchedVideoQualityQuirk());
        }
        if (c8485h3.m34861a(MediaStoreVideoCannotWrite.class, MediaStoreVideoCannotWrite.m1560i())) {
            arrayList.add(new MediaStoreVideoCannotWrite());
        }
        if (c8485h3.m34861a(AudioEncoderIgnoresInputTimestampQuirk.class, AudioEncoderIgnoresInputTimestampQuirk.m1508h())) {
            arrayList.add(new AudioEncoderIgnoresInputTimestampQuirk());
        }
        if (c8485h3.m34861a(VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk.class, VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk.m1588g())) {
            arrayList.add(new VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk());
        }
        if (c8485h3.m34861a(NegativeLatLongSavesIncorrectlyQuirk.class, NegativeLatLongSavesIncorrectlyQuirk.m1561g())) {
            arrayList.add(new NegativeLatLongSavesIncorrectlyQuirk());
        }
        if (c8485h3.m34861a(AudioTimestampFramePositionIncorrectQuirk.class, AudioTimestampFramePositionIncorrectQuirk.m1516n())) {
            arrayList.add(new AudioTimestampFramePositionIncorrectQuirk());
        }
        if (c8485h3.m34861a(ExtraSupportedResolutionQuirk.class, ExtraSupportedResolutionQuirk.m1541h())) {
            arrayList.add(new ExtraSupportedResolutionQuirk());
        }
        if (c8485h3.m34861a(StretchedVideoResolutionQuirk.class, StretchedVideoResolutionQuirk.m1584i())) {
            arrayList.add(new StretchedVideoResolutionQuirk());
        }
        if (c8485h3.m34861a(CodecStuckOnFlushQuirk.class, CodecStuckOnFlushQuirk.m1522i())) {
            arrayList.add(new CodecStuckOnFlushQuirk());
        }
        if (c8485h3.m34861a(StopCodecAfterSurfaceRemovalCrashMediaServerQuirk.class, StopCodecAfterSurfaceRemovalCrashMediaServerQuirk.m1582h())) {
            arrayList.add(new StopCodecAfterSurfaceRemovalCrashMediaServerQuirk());
        }
        if (c8485h3.m34861a(ExtraSupportedQualityQuirk.class, ExtraSupportedQualityQuirk.m1537k())) {
            arrayList.add(new ExtraSupportedQualityQuirk());
        }
        if (c8485h3.m34861a(SignalEosOutputBufferNotComeQuirk.class, SignalEosOutputBufferNotComeQuirk.m1575h())) {
            arrayList.add(new SignalEosOutputBufferNotComeQuirk());
        }
        if (c8485h3.m34861a(SizeCannotEncodeVideoQuirk.class, SizeCannotEncodeVideoQuirk.m1578k())) {
            arrayList.add(new SizeCannotEncodeVideoQuirk());
        }
        if (c8485h3.m34861a(PreviewBlackScreenQuirk.class, PreviewBlackScreenQuirk.m1565i())) {
            arrayList.add(new PreviewBlackScreenQuirk());
        }
        if (c8485h3.m34861a(PrematureEndOfStreamVideoQuirk.class, PrematureEndOfStreamVideoQuirk.m1562g())) {
            arrayList.add(PrematureEndOfStreamVideoQuirk.f1523a);
        }
        if (c8485h3.m34861a(MediaCodecDefaultDataSpaceQuirk.class, MediaCodecDefaultDataSpaceQuirk.m1545h())) {
            arrayList.add(new MediaCodecDefaultDataSpaceQuirk());
        }
        if (c8485h3.m34861a(HdrRepeatingRequestFailureQuirk.class, HdrRepeatingRequestFailureQuirk.m1543h())) {
            arrayList.add(new HdrRepeatingRequestFailureQuirk());
        }
        if (c8485h3.m34861a(PreviewFreezeAfterHighSpeedRecordingQuirk.class, PreviewFreezeAfterHighSpeedRecordingQuirk.m1567g())) {
            arrayList.add(PreviewFreezeAfterHighSpeedRecordingQuirk.f1528a);
        }
        return arrayList;
    }
}
