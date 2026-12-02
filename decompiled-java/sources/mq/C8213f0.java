package mq;

import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import com.withpersona.sdk2.inquiry.tracking.model.SelfieCaptureState;
import com.withpersona.sdk2.inquiry.tracking.model.SelfieCaptureStateEventData;
import com.withpersona.sdk2.inquiry.tracking.model.SelfiePoseDetectEventData;
import com.withpersona.sdk2.inquiry.tracking.model.SelfiePoseEventData;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p083dr.AbstractC3894i;
import p083dr.C3888c;
import p083dr.InterfaceC3895j;
import p428rq.PoseInfo;
import p568xn.C12884d;
import p568xn.EnumC12881a;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mq.f0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u0017J\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010$\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020!2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b&\u0010\u0017J\u001d\u0010(\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020'2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b(\u0010)J\u001d\u0010.\u001a\u00020\f2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\f¢\u0006\u0004\b0\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u00102R\u0018\u00104\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u00103R\u0018\u00106\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00105R\"\u00109\u001a\u0002078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<¨\u0006="}, m29992d2 = {"Lmq/f0;", BuildConfig.FLAVOR, "Ldr/c;", "externalEventLogger", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "trackingEventsLogger", "<init>", "(Ldr/c;Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;)V", BuildConfig.FLAVOR, "stepName", "Ldr/j;", "currentPage", BuildConfig.FLAVOR, "e", "(Ljava/lang/String;Ldr/j;)V", "c", "()V", "k", "Lmq/y0;", "currentState", "b", "(Lmq/y0;)V", "l", "(Ljava/lang/String;)V", "j", "i", "Lmq/y0$m;", "state", "d", "(Lmq/y0$m;)V", "Lmq/y0$n;", "a", "(Lmq/y0$n;)V", "Lmq/y0$b;", "Lmq/b0;", "selfie", "g", "(Lmq/y0$b;Lmq/b0;)V", "m", "Lmq/a;", "f", "(Lmq/a;Lmq/b0;)V", "Lxn/a;", "intendedPose", "Lxn/d;", "selfieFrameInfo", "h", "(Lxn/a;Lxn/d;)V", "n", "Ldr/c;", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "Ldr/j;", "lastPage", "Lxn/a;", "previousDetectedPose", BuildConfig.FLAVOR, "Z", "isRandomPosesOn", "()Z", "o", "(Z)V", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8213f0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C3888c externalEventLogger;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TrackingEventsLogger trackingEventsLogger;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public InterfaceC3895j lastPage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public EnumC12881a previousDetectedPose;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean isRandomPosesOn;

    public C8213f0(@NotNull C3888c externalEventLogger, @NotNull TrackingEventsLogger trackingEventsLogger) {
        Intrinsics.checkNotNullParameter(externalEventLogger, "externalEventLogger");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        this.externalEventLogger = externalEventLogger;
        this.trackingEventsLogger = trackingEventsLogger;
    }

    /* JADX INFO: renamed from: a */
    public final void m33229a(@NotNull AbstractC8352y0.StartCaptureFaceDetected state) {
        Intrinsics.checkNotNullParameter(state, "state");
        TrackingEventsLogger.logSelfieCaptureStateEvent$default(this.trackingEventsLogger, new SelfieCaptureStateEventData(SelfieCaptureState.COUNTDOWN_STARTED, "auto", C8251j6.m33273G(state.mo33182k()), null, 8, null), false, 2, null);
    }

    /* JADX INFO: renamed from: b */
    public final void m33230b(@Nullable AbstractC8352y0 currentState) {
        EnumC12881a pose;
        if (currentState instanceof AbstractC8352y0.WaitForCameraFeed) {
            TrackingEventsLogger trackingEventsLogger = this.trackingEventsLogger;
            SelfieCaptureState selfieCaptureState = SelfieCaptureState.IDLE;
            PoseInfo poseInfo = (PoseInfo) CollectionsKt.firstOrNull(((AbstractC8352y0.WaitForCameraFeed) currentState).m34028i());
            TrackingEventsLogger.logSelfieCaptureStateEvent$default(trackingEventsLogger, new SelfieCaptureStateEventData(selfieCaptureState, null, (poseInfo == null || (pose = poseInfo.getPose()) == null) ? null : C8251j6.m33273G(pose), null, 8, null), false, 2, null);
            return;
        }
        if (currentState instanceof AbstractC8352y0.WaitForWebRtcSetup) {
            TrackingEventsLogger trackingEventsLogger2 = this.trackingEventsLogger;
            SelfieCaptureState selfieCaptureState2 = SelfieCaptureState.IDLE;
            EnumC12881a enumC12881aMo33184n = ((AbstractC8352y0.WaitForWebRtcSetup) currentState).mo33184n();
            TrackingEventsLogger.logSelfieCaptureStateEvent$default(trackingEventsLogger2, new SelfieCaptureStateEventData(selfieCaptureState2, "webrtc", enumC12881aMo33184n != null ? C8251j6.m33273G(enumC12881aMo33184n) : null, null, 8, null), false, 2, null);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m33231c() {
        TrackingEventsLogger.logSelfieCaptureStateEvent$default(this.trackingEventsLogger, new SelfieCaptureStateEventData(SelfieCaptureState.LOADING, null, null, null, 8, null), false, 2, null);
    }

    /* JADX INFO: renamed from: d */
    public final void m33232d(@NotNull AbstractC8352y0.StartCapture state) {
        Intrinsics.checkNotNullParameter(state, "state");
        TrackingEventsLogger.logSelfieCaptureStateEvent$default(this.trackingEventsLogger, new SelfieCaptureStateEventData(SelfieCaptureState.TAKING_PHOTO, "manual", C8251j6.m33273G(state.mo33182k()), null, 8, null), false, 2, null);
    }

    /* JADX INFO: renamed from: e */
    public final void m33233e(@NotNull String stepName, @NotNull InterfaceC3895j currentPage) {
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        Intrinsics.checkNotNullParameter(currentPage, "currentPage");
        if (Intrinsics.m30301c(currentPage, this.lastPage)) {
            return;
        }
        this.lastPage = currentPage;
        this.externalEventLogger.m19866c(new AbstractC3894i.e(stepName, currentPage));
        TrackingEventsLogger.logInquiryPageViewEvent$default(this.trackingEventsLogger, stepName, currentPage.toString(), false, 4, null);
    }

    /* JADX INFO: renamed from: f */
    public final void m33234f(@NotNull InterfaceC8172a state, @NotNull AbstractC8181b0 selfie) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(selfie, "selfie");
        TrackingEventsLogger.logSelfiePoseCaptureEvent$default(this.trackingEventsLogger, new SelfiePoseEventData(C8251j6.m33273G(state.mo33182k()), C8251j6.m33272F(selfie.getCaptureMethod()), null, 4, null), false, 2, null);
        TrackingEventsLogger trackingEventsLogger = this.trackingEventsLogger;
        SelfieCaptureState selfieCaptureState = SelfieCaptureState.CAPTURED_PHOTO;
        String lowerCase = selfie.getCaptureMethod().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        TrackingEventsLogger.logSelfieCaptureStateEvent$default(trackingEventsLogger, new SelfieCaptureStateEventData(selfieCaptureState, lowerCase, C8251j6.m33273G(state.mo33182k()), null, 8, null), false, 2, null);
    }

    /* JADX INFO: renamed from: g */
    public final void m33235g(@NotNull AbstractC8352y0.Capture state, @NotNull AbstractC8181b0 selfie) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(selfie, "selfie");
        TrackingEventsLogger.logSelfieCaptureStateEvent$default(this.trackingEventsLogger, new SelfieCaptureStateEventData(SelfieCaptureState.TAKING_PHOTO, selfie.getCaptureMethod().name(), C8251j6.m33273G(state.mo33182k()), null, 8, null), false, 2, null);
    }

    /* JADX INFO: renamed from: h */
    public final void m33236h(@NotNull EnumC12881a intendedPose, @NotNull C12884d selfieFrameInfo) {
        EnumC12881a detectedPose;
        Intrinsics.checkNotNullParameter(intendedPose, "intendedPose");
        Intrinsics.checkNotNullParameter(selfieFrameInfo, "selfieFrameInfo");
        if (!this.isRandomPosesOn || this.previousDetectedPose == (detectedPose = selfieFrameInfo.getDetectedPose()) || detectedPose == null) {
            return;
        }
        this.previousDetectedPose = detectedPose;
        TrackingEventsLogger.logSelfiePoseDetect$default(this.trackingEventsLogger, new SelfiePoseDetectEventData(C8251j6.m33273G(intendedPose), C8251j6.m33273G(detectedPose), selfieFrameInfo.getFaceAngleX(), selfieFrameInfo.getFaceAngleY(), selfieFrameInfo.getFaceAngleZ(), null, 32, null), false, 2, null);
    }

    /* JADX INFO: renamed from: i */
    public final void m33237i(@NotNull String stepName) {
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        TrackingEventsLogger.logVideoStopRequestEvent$default(this.trackingEventsLogger, stepName, false, 2, null);
    }

    /* JADX INFO: renamed from: j */
    public final void m33238j(@NotNull String stepName) {
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        TrackingEventsLogger.logWebRtcIceCompleteEvent$default(this.trackingEventsLogger, stepName, null, false, 6, null);
    }

    /* JADX INFO: renamed from: k */
    public final void m33239k() {
        TrackingEventsLogger.logSelfieCaptureStateEvent$default(this.trackingEventsLogger, new SelfieCaptureStateEventData(SelfieCaptureState.LOADING, "webrtc", null, null, 8, null), false, 2, null);
    }

    /* JADX INFO: renamed from: l */
    public final void m33240l(@NotNull String stepName) {
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        TrackingEventsLogger.logVideoStartEvent$default(this.trackingEventsLogger, stepName, "Stream", null, false, 12, null);
    }

    /* JADX INFO: renamed from: m */
    public final void m33241m(@NotNull String stepName) {
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        TrackingEventsLogger.logVideoStopEvent$default(this.trackingEventsLogger, stepName, "Stream", null, null, null, null, false, 124, null);
    }

    /* JADX INFO: renamed from: n */
    public final void m33242n() {
        this.previousDetectedPose = null;
    }

    /* JADX INFO: renamed from: o */
    public final void m33243o(boolean z10) {
        this.isRandomPosesOn = z10;
    }
}
