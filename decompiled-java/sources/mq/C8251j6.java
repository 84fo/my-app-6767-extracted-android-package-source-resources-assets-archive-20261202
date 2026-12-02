package mq;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.RemoteImage;
import com.withpersona.sdk2.inquiry.tracking.model.SelfieCaptureMethod;
import com.withpersona.sdk2.inquiry.tracking.model.SelfiePoseType;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p137fq.C5415y1;
import p137fq.EnumC5381n0;
import p254ks.InterfaceC7375a;
import p277ln.AbstractC7629k;
import p277ln.AbstractC7636r;
import p277ln.C7619b0;
import p461tq.C11507l2;
import p568xn.EnumC12881a;
import p571xq.C12928g;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import sn.AbstractC11037k;
import sn.C11009a1;
import sn.C11023f0;
import sn.C11036j1;
import sn.C11049p0;
import sn.C11057t0;
import sn.C11060v;
import sn.C11061v0;
import sn.C11069z0;

/* JADX INFO: renamed from: mq.j6 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a1\u0010\b\u001a\u0004\u0018\u00010\u0006*\u00140\u0004R\u0010\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0006\u0012\u0002\b\u00030\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\b\u0010\t\u001aY\u0010\u0015\u001a\u00020\u0006*\u00160\u0004R\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0006\u0012\u0002\b\u00030\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a=\u0010\u001f\u001a\u00020\u001e*\"0\u0017R\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019j\u0002`\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0000¢\u0006\u0004\b\u001f\u0010 \u001aM\u0010%\u001a\u0012\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001e0\"j\u0002`$*\"0\u0017R\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019j\u0002`\u00182\b\b\u0002\u0010!\u001a\u00020\u0001H\u0000¢\u0006\u0004\b%\u0010&\u001aO\u0010,\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020'2&\u0010)\u001a\"0\u0017R\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019j\u0002`\u00182\u0006\u0010*\u001a\u00020\n2\u0006\u0010+\u001a\u00020\u0001H\u0000¢\u0006\u0004\b,\u0010-\u001a\u0013\u0010/\u001a\u00020.*\u00020\nH\u0000¢\u0006\u0004\b/\u00100\u001a\u0013\u00103\u001a\u000202*\u000201H\u0000¢\u0006\u0004\b3\u00104\u001a\u0013\u00107\u001a\u000206*\u000205H\u0000¢\u0006\u0004\b7\u00108\u001a\u0013\u0010;\u001a\u00020:*\u000209H\u0000¢\u0006\u0004\b;\u0010<\u001a\u0013\u0010=\u001a\u00020\u0001*\u00020\u0006H\u0000¢\u0006\u0004\b=\u0010>\"\u001a\u0010B\u001a\u0004\u0018\u00010\u000e*\u00020?8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b@\u0010A¨\u0006C"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", BuildConfig.FLAVOR, "B", "(Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;)Z", "Lln/r$c;", "Lln/r;", "Lmq/y0;", "addCurrentState", "k", "(Lln/r$c;Z)Lmq/y0;", "Lmq/q5$b;", BuildConfig.FLAVOR, "Lmq/b0;", "selfies", BuildConfig.FLAVOR, "webRtcObjectId", "Lsn/v;", "cameraProperties", BuildConfig.FLAVOR, "startSelfieTimestamp", "backState", "D", "(Lln/r$c;Ljava/util/List;Ljava/lang/String;Lsn/v;JLmq/y0;)Lmq/y0;", "Lln/k$a;", "Lcom/withpersona/sdk2/inquiry/selfie/RenderContext;", "Lln/k;", "Lmq/q5$c;", BuildConfig.FLAVOR, "Lks/a;", "webRtcManagerBridge", BuildConfig.FLAVOR, "x", "(Lln/k$a;Lks/a;)V", "inRecoverableState", "Lkotlin/Function1;", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/selfie/CameraErrorHandler;", "m", "(Lln/k$a;Z)Lkotlin/jvm/functions/Function1;", "Landroid/content/Context;", "context", "renderContext", "renderProps", "useVideoCapture", "z", "(Landroid/content/Context;Lln/k$a;Lmq/q5$b;Z)V", "Lmq/q5$d$c$a;", "C", "(Lmq/q5$b;)Lmq/q5$d$c$a;", "Lmq/q5$d$c$c;", "Lmq/q5$d$a$b;", "E", "(Lmq/q5$d$c$c;)Lmq/q5$d$a$b;", "Lxn/a;", "Lcom/withpersona/sdk2/inquiry/tracking/model/SelfiePoseType;", "G", "(Lxn/a;)Lcom/withpersona/sdk2/inquiry/tracking/model/SelfiePoseType;", "Lmq/b0$a;", "Lcom/withpersona/sdk2/inquiry/tracking/model/SelfieCaptureMethod;", "F", "(Lmq/b0$a;)Lcom/withpersona/sdk2/inquiry/tracking/model/SelfieCaptureMethod;", "H", "(Lmq/y0;)Z", "Lmq/y0$o;", "w", "(Lmq/y0$o;)Ljava/lang/String;", "centerSelfieFilePath", "selfie_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8251j6 {

    /* JADX INFO: renamed from: mq.j6$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f30721a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f30722b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f30723c;

        static {
            int[] iArr = new int[C8301q5.d.c.EnumC14160c.values().length];
            try {
                iArr[C8301q5.d.c.EnumC14160c.CLEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.CENTER_COMPLETE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.LOOK_LEFT_HINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.LOOK_LEFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.LOOK_LEFT_COMPLETE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.LOOK_RIGHT_HINT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.LOOK_RIGHT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.LOOK_RIGHT_COMPLETE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.LOOK_UP_HINT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.LOOK_UP.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.LOOK_UP_COMPLETE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.LOOK_DOWN_HINT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.LOOK_DOWN.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.LOOK_DOWN_COMPLETE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.FINALIZING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.COMPLETE_WITH_CAPTURE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.COMPLETE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            f30721a = iArr;
            int[] iArr2 = new int[EnumC12881a.values().length];
            try {
                iArr2[EnumC12881a.Center.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[EnumC12881a.Left.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[EnumC12881a.Right.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[EnumC12881a.Up.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[EnumC12881a.Down.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            f30722b = iArr2;
            int[] iArr3 = new int[AbstractC8181b0.a.values().length];
            try {
                iArr3[AbstractC8181b0.a.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr3[AbstractC8181b0.a.MANUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused25) {
            }
            f30723c = iArr3;
        }
    }

    /* JADX INFO: renamed from: A */
    public static final Unit m33267A(List list, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        AbstractC8352y0 abstractC8352y0 = (AbstractC8352y0) action.m31587c();
        if (abstractC8352y0 instanceof AbstractC8352y0.WaitForCameraFeed) {
            action.m31589e(AbstractC8352y0.WaitForCameraFeed.m34025z((AbstractC8352y0.WaitForCameraFeed) abstractC8352y0, !list.contains(EnumC5381n0.Camera), !list.contains(EnumC5381n0.RecordAudio), null, null, null, false, null, false, 252, null));
        } else {
            C11507l2.m44905c((AbstractC8352y0) action.m31587c());
            action.m31589e(new AbstractC8352y0.RestartCamera(false, false, m33285k(action, false), ((AbstractC8352y0) action.m31587c()).getCameraFacingMode(), 3, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: B */
    public static final boolean m33268B(@NotNull InternalErrorInfo internalErrorInfo) {
        Intrinsics.checkNotNullParameter(internalErrorInfo, "<this>");
        return (internalErrorInfo instanceof InternalErrorInfo.NetworkErrorInfo) && ((InternalErrorInfo.NetworkErrorInfo) internalErrorInfo).isRecoverable();
    }

    @NotNull
    /* JADX INFO: renamed from: C */
    public static final C8301q5.d.c.AssetOverrides m33269C(@NotNull C8301q5.Input bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        NextStep.Selfie.AssetConfig.RecordPage recordPage = bVar.getAssetConfig().getRecordPage();
        RemoteImage selfieLeftPictograph = recordPage != null ? recordPage.getSelfieLeftPictograph() : null;
        NextStep.Selfie.AssetConfig.RecordPage recordPage2 = bVar.getAssetConfig().getRecordPage();
        return new C8301q5.d.c.AssetOverrides(selfieLeftPictograph, recordPage2 != null ? recordPage2.getSelfieRightPictograph() : null);
    }

    @NotNull
    /* JADX INFO: renamed from: D */
    public static final AbstractC8352y0 m33270D(@NotNull AbstractC7636r<? super C8301q5.Input, AbstractC8352y0, ?>.c cVar, @NotNull List<? extends AbstractC8181b0> selfies, @Nullable String str, @NotNull C11060v cameraProperties, long j10, @Nullable AbstractC8352y0 abstractC8352y0) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(selfies, "selfies");
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        ArrayList arrayList = new ArrayList();
        for (Object obj : selfies) {
            AbstractC8181b0 abstractC8181b0 = (AbstractC8181b0) obj;
            if (abstractC8181b0 instanceof AbstractC8181b0.SelfieImage ? cVar.m31586b().getPoseConfigs().m33901a(((AbstractC8181b0.SelfieImage) abstractC8181b0).getPose()).getAllowReview() : false) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return new AbstractC8352y0.Submit(selfies, str, cameraProperties, j10, abstractC8352y0, cVar.m31587c().getCameraFacingMode(), 0, null, 192, null);
        }
        return new AbstractC8352y0.j(selfies, arrayList, str, cameraProperties, j10, abstractC8352y0, cVar.m31587c().getCameraFacingMode());
    }

    @NotNull
    /* JADX INFO: renamed from: E */
    public static final C8301q5.d.a.b m33271E(@NotNull C8301q5.d.c.EnumC14160c enumC14160c) {
        Intrinsics.checkNotNullParameter(enumC14160c, "<this>");
        switch (a.f30721a[enumC14160c.ordinal()]) {
            case 1:
                return C8301q5.d.a.b.CLEAR;
            case 2:
            case 3:
                return C8301q5.d.a.b.CENTER;
            case 4:
            case 5:
            case 6:
                return C8301q5.d.a.b.LOOK_LEFT;
            case 7:
            case 8:
            case 9:
                return C8301q5.d.a.b.LOOK_RIGHT;
            case 10:
            case 11:
            case 12:
                return C8301q5.d.a.b.LOOK_UP;
            case 13:
            case 14:
            case 15:
                return C8301q5.d.a.b.LOOK_DOWN;
            case 16:
                return C8301q5.d.a.b.FINALIZING;
            case 17:
                return C8301q5.d.a.b.CLEAR;
            case MlKitException.UNSUPPORTED /* 18 */:
                return C8301q5.d.a.b.CLEAR;
            default:
                throw new C13944l();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: F */
    public static final SelfieCaptureMethod m33272F(@NotNull AbstractC8181b0.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        int i10 = a.f30723c[aVar.ordinal()];
        if (i10 == 1) {
            return SelfieCaptureMethod.AUTO;
        }
        if (i10 == 2) {
            return SelfieCaptureMethod.MANUAL;
        }
        throw new C13944l();
    }

    @NotNull
    /* JADX INFO: renamed from: G */
    public static final SelfiePoseType m33273G(@NotNull EnumC12881a enumC12881a) {
        Intrinsics.checkNotNullParameter(enumC12881a, "<this>");
        int i10 = a.f30722b[enumC12881a.ordinal()];
        if (i10 == 1) {
            return SelfiePoseType.CENTER;
        }
        if (i10 == 2) {
            return SelfiePoseType.LEFT;
        }
        if (i10 == 3) {
            return SelfiePoseType.RIGHT;
        }
        if (i10 == 4) {
            return SelfiePoseType.UP;
        }
        if (i10 == 5) {
            return SelfiePoseType.DOWN;
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: H */
    public static final boolean m33274H(@NotNull AbstractC8352y0 abstractC8352y0) {
        Intrinsics.checkNotNullParameter(abstractC8352y0, "<this>");
        if ((abstractC8352y0 instanceof AbstractC8352y0.Capture) || (abstractC8352y0 instanceof AbstractC8352y0.c) || (abstractC8352y0 instanceof AbstractC8352y0.CountdownToCapture) || (abstractC8352y0 instanceof AbstractC8352y0.CountdownToManualCapture) || (abstractC8352y0 instanceof AbstractC8352y0.ShowPoseHint) || (abstractC8352y0 instanceof AbstractC8352y0.StartCapture) || (abstractC8352y0 instanceof AbstractC8352y0.StartCaptureFaceDetected) || (abstractC8352y0 instanceof AbstractC8352y0.WaitForCameraFeed) || (abstractC8352y0 instanceof AbstractC8352y0.WaitForWebRtcSetup) || (abstractC8352y0 instanceof AbstractC8352y0.g) || (abstractC8352y0 instanceof AbstractC8352y0.r) || (abstractC8352y0 instanceof AbstractC8352y0.FinalizeLocalVideoCapture) || (abstractC8352y0 instanceof AbstractC8352y0.AcquireNextPose)) {
            return true;
        }
        if ((abstractC8352y0 instanceof AbstractC8352y0.ShowInstructions) || (abstractC8352y0 instanceof AbstractC8352y0.RestartCamera) || (abstractC8352y0 instanceof AbstractC8352y0.j) || (abstractC8352y0 instanceof AbstractC8352y0.Submit)) {
            return false;
        }
        throw new C13944l();
    }

    @Nullable
    /* JADX INFO: renamed from: k */
    public static final AbstractC8352y0 m33285k(@NotNull AbstractC7636r<?, AbstractC8352y0, ?>.c cVar, boolean z10) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return z10 ? cVar.m31587c() : cVar.m31587c().getBackState();
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ AbstractC8352y0 m33286l(AbstractC7636r.c cVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return m33285k(cVar, z10);
    }

    @NotNull
    /* JADX INFO: renamed from: m */
    public static final Function1<Throwable, Unit> m33287m(@NotNull final AbstractC7629k<? super C8301q5.Input, AbstractC8352y0, ? extends C8301q5.c, ? extends Object>.a aVar, final boolean z10) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return new Function1() { // from class: mq.a6
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8251j6.m33289o(aVar, z10, (Throwable) obj);
            }
        };
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ Function1 m33288n(AbstractC7629k.a aVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return m33287m(aVar, z10);
    }

    /* JADX INFO: renamed from: o */
    public static final Unit m33289o(AbstractC7629k.a aVar, final boolean z10, final Throwable cameraError) {
        Intrinsics.checkNotNullParameter(cameraError, "cameraError");
        if (!(cameraError instanceof AbstractC11037k)) {
            aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: mq.c6
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8251j6.m33290p(cameraError, (AbstractC7636r.c) obj);
                }
            }, 1, null));
            return Unit.f28062a;
        }
        AbstractC11037k abstractC11037k = (AbstractC11037k) cameraError;
        if (!(abstractC11037k instanceof C11057t0)) {
            if (abstractC11037k instanceof C11061v0) {
                aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: mq.d6
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C8251j6.m33291q((AbstractC7636r.c) obj);
                    }
                }, 1, null));
            } else if (abstractC11037k instanceof C11049p0) {
                aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: mq.e6
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C8251j6.m33292r((AbstractC7636r.c) obj);
                    }
                }, 1, null));
            } else if (abstractC11037k instanceof C11009a1) {
                aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: mq.f6
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C8251j6.m33293s(z10, (AbstractC7636r.c) obj);
                    }
                }, 1, null));
            } else if (abstractC11037k instanceof C11023f0) {
                aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: mq.g6
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C8251j6.m33294t((AbstractC7636r.c) obj);
                    }
                }, 1, null));
            } else if (abstractC11037k instanceof C11036j1) {
                aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: mq.h6
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C8251j6.m33295u((AbstractC7636r.c) obj);
                    }
                }, 1, null));
            } else {
                if (!(abstractC11037k instanceof C11069z0)) {
                    throw new C13944l();
                }
                aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: mq.i6
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C8251j6.m33296v(z10, (AbstractC7636r.c) obj);
                    }
                }, 1, null));
            }
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: p */
    public static final Unit m33290p(Throwable th2, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(new C8301q5.c.Error(new InternalErrorInfo.CameraErrorInfo("Unexpected camera error with type " + th2.getClass().getCanonicalName())));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: q */
    public static final Unit m33291q(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(new C8301q5.c.Error(new InternalErrorInfo.CameraErrorInfo("Unable to find a camera that satisfies the requirements for the selfie flow.")));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: r */
    public static final Unit m33292r(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(new C8301q5.c.Error(new InternalErrorInfo.CameraErrorInfo("Audio recording permission is required but was not granted.")));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: s */
    public static final Unit m33293s(boolean z10, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        if (z10) {
            C11507l2.m44905c((AbstractC8352y0) action.m31587c());
            if (m33274H((AbstractC8352y0) action.m31587c())) {
                action.m31589e(new AbstractC8352y0.RestartCamera(false, false, m33285k(action, false), ((AbstractC8352y0) action.m31587c()).getCameraFacingMode(), 3, null));
            }
        } else {
            action.m31588d(new C8301q5.c.Error(new InternalErrorInfo.CameraErrorInfo("Recording too long.")));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: t */
    public static final Unit m33294t(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(new C8301q5.c.Error(new InternalErrorInfo.CameraErrorInfo("Unable to save video capture to device.")));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: u */
    public static final Unit m33295u(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(new C8301q5.c.Error(new InternalErrorInfo.CameraErrorInfo("Unsupported device.")));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: v */
    public static final Unit m33296v(boolean z10, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        if (z10) {
            C11507l2.m44905c((AbstractC8352y0) action.m31587c());
            if (m33274H((AbstractC8352y0) action.m31587c())) {
                action.m31589e(new AbstractC8352y0.RestartCamera(false, false, m33285k(action, false), ((AbstractC8352y0) action.m31587c()).getCameraFacingMode(), 3, null));
            }
        } else {
            action.m31588d(new C8301q5.c.Error(new InternalErrorInfo.CameraErrorInfo("Recording interrupted.")));
        }
        return Unit.f28062a;
    }

    @Nullable
    /* JADX INFO: renamed from: w */
    public static final String m33297w(@NotNull AbstractC8352y0.Submit submit) {
        Object obj;
        Intrinsics.checkNotNullParameter(submit, "<this>");
        List<AbstractC8181b0> listMo33931w = submit.mo33931w();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listMo33931w) {
            if (obj2 instanceof AbstractC8181b0.SelfieImage) {
                arrayList.add(obj2);
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        do {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i10);
            i10++;
        } while (((AbstractC8181b0.SelfieImage) obj).getPose() != EnumC12881a.Center);
        AbstractC8181b0.SelfieImage selfieImage = (AbstractC8181b0.SelfieImage) obj;
        if (selfieImage != null) {
            return selfieImage.getAbsoluteFilePath();
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    public static final void m33298x(@NotNull AbstractC7629k<? super C8301q5.Input, AbstractC8352y0, ? extends C8301q5.c, ? extends Object>.a aVar, @Nullable final InterfaceC7375a interfaceC7375a) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: mq.z5
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8251j6.m33299y(interfaceC7375a, (AbstractC7636r.c) obj);
            }
        }, 1, null));
    }

    /* JADX INFO: renamed from: y */
    public static final Unit m33299y(InterfaceC7375a interfaceC7375a, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        AbstractC8352y0 backState = ((AbstractC8352y0) action.m31587c()).getBackState();
        if (interfaceC7375a != null) {
            interfaceC7375a.m30843e();
        }
        if (backState != null) {
            backState.m33932x(true);
            action.m31589e(backState);
        } else if (((C8301q5.Input) action.m31586b()).getBackStepEnabled()) {
            action.m31588d(C8301q5.c.a.f30999a);
        } else {
            action.m31588d(C8301q5.c.b.f31000a);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: z */
    public static final void m33300z(@NotNull Context context, @NotNull AbstractC7629k<? super C8301q5.Input, AbstractC8352y0, ? extends C8301q5.c, ? extends Object>.a renderContext, @NotNull C8301q5.Input renderProps, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(renderContext, "renderContext");
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        List listM30220p = C7220p.m30220p(EnumC5381n0.Camera);
        if (z10 && C12928g.m49501f(context) && renderProps.getVideoCaptureConfig().getRecordAudio()) {
            listM30220p.add(EnumC5381n0.RecordAudio);
        }
        final List<EnumC5381n0> listM24787a = C5415y1.m24787a(context, listM30220p);
        if (listM24787a.isEmpty()) {
            return;
        }
        renderContext.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: mq.b6
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8251j6.m33267A(listM24787a, (AbstractC7636r.c) obj);
            }
        }, 1, null));
    }
}
