package p136fp;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.os.Parcelable;
import android.util.Size;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import com.withpersona.sdk2.inquiry.tracking.model.GovIdCaptureMethod;
import com.withpersona.sdk2.inquiry.tracking.model.GovIdCaptureState;
import com.withpersona.sdk2.inquiry.tracking.model.GovernmentIdStateEventData;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import ir.C6663a;
import ir.C6664b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kr.EnumC7360l;
import ls.C7686g;
import ls.InterfaceC7687h;
import ls.TimerWorker;
import org.jetbrains.annotations.NotNull;
import p019av.C1061z0;
import p057cp.GovernmentIdHintWorker;
import p057cp.InterfaceC3433d;
import p081dp.EnumC3881e;
import p112ep.C4397e;
import p137fq.EnumC5397s1;
import p140fu.C5447c;
import p180hq.C6286i;
import p201ip.C6636l;
import p201ip.EnumC6648x;
import p228js.C6917b;
import p254ks.InterfaceC7375a;
import p277ln.InterfaceC7626h;
import p483un.C11801c;
import p483un.C11808f0;
import p483un.C11812h0;
import p483un.CameraChoices;
import p483un.EnumC11822m0;
import p509vo.AbstractC12187i3;
import p509vo.AbstractC12189j0;
import p509vo.C12152b3;
import p509vo.C12161d2;
import p509vo.C12173g;
import p509vo.C12184i0;
import p509vo.C12258x;
import p509vo.Frame;
import p509vo.GovernmentIdAnalyzeWorker;
import p509vo.IdConfig;
import p509vo.InterfaceC12148b;
import p509vo.InterfaceC12163e;
import p509vo.InterfaceC12168f;
import p509vo.InterfaceC12208n;
import p509vo.InterfaceC12267y3;
import p628zn.EnumC13875a;
import p629zo.InterfaceC13884i;
import p634zt.C13944l;
import p634zt.C13946n;
import p634zt.C13947o;
import p635zu.EnumC13960b;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;
import p638kotlin.text.StringsKt;
import p638kotlin.time.C7321a;
import p638kotlin.time.C7322b;
import sn.AbstractC11019e;
import sn.C11008a0;
import sn.C11060v;

/* JADX INFO: renamed from: fp.m0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015Jg\u0010)\u001a\u00020(2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020$0#2\b\b\u0002\u0010'\u001a\u00020&¢\u0006\u0004\b)\u0010*J_\u0010,\u001a\u00020(2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020+2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020$0#2\b\b\u0002\u0010'\u001a\u00020&¢\u0006\u0004\b,\u0010-JG\u0010/\u001a\u00020(2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020.2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020$0#¢\u0006\u0004\b/\u00100J7\u00103\u001a\u00020$2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\b\u00102\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\b3\u00104JM\u0010;\u001a\u00020$2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u00106\u001a\u0002052\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u00108\u001a\u0002072\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006O"}, m29992d2 = {"Lfp/m0;", BuildConfig.FLAVOR, "Landroid/content/Context;", "applicationContext", "Lvo/o$a;", "governmentIdAnalyzeWorkerFactory", "Lcp/a$b;", "governmentIdHintWorkerFactory", "Ljs/b$a;", "webRtcWorkerFactory", "Lsn/a0$a;", "cameraXControllerFactory", "Lun/c$a;", "camera2ControllerFactory", "Lir/b;", "navigationStateManager", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "trackingEventsLogger", "Lhq/i$a;", "permissionRequestWorker", "<init>", "(Landroid/content/Context;Lvo/o$a;Lcp/a$b;Ljs/b$a;Lsn/a0$a;Lun/c$a;Lir/b;Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;Lhq/i$a;)V", "context", "Lvo/d2$a;", "renderProps", "Lvo/j0$n;", "renderState", "Lls/g;", "Lvo/j0;", "workflowContext", "Lip/l;", "videoCaptureHelper", "Lln/h;", "Lvo/d2$b;", "sink", "Lkotlin/Function1;", BuildConfig.FLAVOR, "onOutput", "Lkr/l;", "transition", "Lvo/y3;", "Q", "(Landroid/content/Context;Lvo/d2$a;Lvo/j0$n;Lls/g;Lip/l;Lln/h;Lkotlin/jvm/functions/Function1;Lkr/l;)Lvo/y3;", "Lvo/j0$d;", "E", "(Lvo/d2$a;Lvo/j0$d;Lls/g;Lip/l;Lln/h;Lkotlin/jvm/functions/Function1;Lkr/l;)Lvo/y3;", "Lvo/j0$g;", "M", "(Lvo/d2$a;Lvo/j0$g;Lls/g;Lip/l;Lkotlin/jvm/functions/Function1;)Lvo/y3;", "Lks/a;", "webRtcManager", "c0", "(Lvo/d2$a;Lvo/j0$n;Lls/g;Lks/a;)V", "Lvo/f;", "captureConfig", "Lsn/v;", "cameraProperties", "Lvo/n$b;", "capturedId", "C", "(Lvo/d2$a;Lvo/j0;Lls/g;Lvo/f;Lip/l;Lsn/v;Lvo/n$b;)V", "a", "Landroid/content/Context;", "b", "Lvo/o$a;", "c", "Lcp/a$b;", "d", "Ljs/b$a;", "e", "Lsn/a0$a;", "f", "Lun/c$a;", "g", "Lir/b;", "h", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "i", "Lhq/i$a;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5313m0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context applicationContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final GovernmentIdAnalyzeWorker.a governmentIdAnalyzeWorkerFactory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final GovernmentIdHintWorker.b governmentIdHintWorkerFactory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C6917b.a webRtcWorkerFactory;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C11008a0.a cameraXControllerFactory;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C11801c.a camera2ControllerFactory;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C6664b navigationStateManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final TrackingEventsLogger trackingEventsLogger;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C6286i.a permissionRequestWorker;

    /* JADX INFO: renamed from: fp.m0$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20942a;

        static {
            int[] iArr = new int[EnumC5397s1.values().length];
            try {
                iArr[EnumC5397s1.PermissionGranted.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC5397s1.SettingsLaunched.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC5397s1.PermissionRejected.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f20942a = iArr;
        }
    }

    /* JADX INFO: renamed from: fp.m0$b */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.persona_workflow.renderers.GovIdCaptureRenderer$renderHolographicTorchDelay$1", m26366f = "GovIdCaptureRenderer.kt", m26367l = {505}, m26368m = "invokeSuspend")
    public static final class b extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f20943t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ AbstractC12189j0.HolographicTorchDelay f20944u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C7686g<AbstractC12189j0> f20945v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC12189j0.HolographicTorchDelay holographicTorchDelay, C7686g<AbstractC12189j0> c7686g, InterfaceC4681b<? super b> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f20944u = holographicTorchDelay;
            this.f20945v = c7686g;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return new b(this.f20944u, this.f20945v, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f20943t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C7321a.Companion companion = C7321a.INSTANCE;
                long jM30699p = C7322b.m30699p(this.f20944u.getTorchDurationMs(), EnumC13960b.MILLISECONDS);
                this.f20943t = 1;
                if (C1061z0.m5965c(jM30699p, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            InterfaceC7687h interfaceC7687hM31756i = this.f20945v.m31756i();
            AbstractC12189j0.HolographicTorchDelay holographicTorchDelay = interfaceC7687hM31756i instanceof AbstractC12189j0.HolographicTorchDelay ? (AbstractC12189j0.HolographicTorchDelay) interfaceC7687hM31756i : null;
            if (holographicTorchDelay == null) {
                return Unit.f28062a;
            }
            this.f20945v.m31762p(AbstractC12189j0.HolographicTorchDelay.m47259H(holographicTorchDelay, null, null, null, 0, null, null, null, null, 0, null, false, 1023, null));
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: fp.m0$c */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.persona_workflow.renderers.GovIdCaptureRenderer$renderHolographicTorchDelay$2", m26366f = "GovIdCaptureRenderer.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f20946t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C12161d2.a f20948v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ AbstractC12189j0.HolographicTorchDelay f20949w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ C7686g<AbstractC12189j0> f20950x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ C6636l f20951y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C12161d2.a aVar, AbstractC12189j0.HolographicTorchDelay holographicTorchDelay, C7686g<AbstractC12189j0> c7686g, C6636l c6636l, InterfaceC4681b<? super c> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f20948v = aVar;
            this.f20949w = holographicTorchDelay;
            this.f20950x = c7686g;
            this.f20951y = c6636l;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C5313m0.this.new c(this.f20948v, this.f20949w, this.f20950x, this.f20951y, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f20946t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C5313m0 c5313m0 = C5313m0.this;
            C12161d2.a aVar = this.f20948v;
            AbstractC12189j0.HolographicTorchDelay holographicTorchDelay = this.f20949w;
            c5313m0.m24530C(aVar, holographicTorchDelay, this.f20950x, holographicTorchDelay.getCaptureConfig(), this.f20951y, this.f20949w.getCameraProperties(), this.f20949w.getCapturedImage());
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public C5313m0(@NotNull Context applicationContext, @NotNull GovernmentIdAnalyzeWorker.a governmentIdAnalyzeWorkerFactory, @NotNull GovernmentIdHintWorker.b governmentIdHintWorkerFactory, @NotNull C6917b.a webRtcWorkerFactory, @NotNull C11008a0.a cameraXControllerFactory, @NotNull C11801c.a camera2ControllerFactory, @NotNull C6664b navigationStateManager, @NotNull TrackingEventsLogger trackingEventsLogger, @NotNull C6286i.a permissionRequestWorker) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(governmentIdAnalyzeWorkerFactory, "governmentIdAnalyzeWorkerFactory");
        Intrinsics.checkNotNullParameter(governmentIdHintWorkerFactory, "governmentIdHintWorkerFactory");
        Intrinsics.checkNotNullParameter(webRtcWorkerFactory, "webRtcWorkerFactory");
        Intrinsics.checkNotNullParameter(cameraXControllerFactory, "cameraXControllerFactory");
        Intrinsics.checkNotNullParameter(camera2ControllerFactory, "camera2ControllerFactory");
        Intrinsics.checkNotNullParameter(navigationStateManager, "navigationStateManager");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        Intrinsics.checkNotNullParameter(permissionRequestWorker, "permissionRequestWorker");
        this.applicationContext = applicationContext;
        this.governmentIdAnalyzeWorkerFactory = governmentIdAnalyzeWorkerFactory;
        this.governmentIdHintWorkerFactory = governmentIdHintWorkerFactory;
        this.webRtcWorkerFactory = webRtcWorkerFactory;
        this.cameraXControllerFactory = cameraXControllerFactory;
        this.camera2ControllerFactory = camera2ControllerFactory;
        this.navigationStateManager = navigationStateManager;
        this.trackingEventsLogger = trackingEventsLogger;
        this.permissionRequestWorker = permissionRequestWorker;
    }

    /* JADX INFO: renamed from: D */
    public static final Unit m24477D(C7686g c7686g, C6636l c6636l) {
        InterfaceC7687h interfaceC7687hM31756i = c7686g.m31756i();
        AbstractC12189j0.WaitForAutocapture waitForAutocapture = interfaceC7687hM31756i instanceof AbstractC12189j0.WaitForAutocapture ? (AbstractC12189j0.WaitForAutocapture) interfaceC7687hM31756i : null;
        if (waitForAutocapture != null) {
            c7686g.m31762p(AbstractC12189j0.WaitForAutocapture.m47304L(waitForAutocapture, null, null, null, null, null, 0, null, c6636l.m28062d() ? EnumC6648x.Connected : EnumC6648x.Disconnected, null, null, false, false, null, null, null, 32639, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: F */
    public static final Unit m24478F(C7686g c7686g, InterfaceC3433d interfaceC3433d) {
        InterfaceC7687h interfaceC7687hM31756i = c7686g.m31756i();
        AbstractC12189j0.CountdownToCapture countdownToCapture = interfaceC7687hM31756i instanceof AbstractC12189j0.CountdownToCapture ? (AbstractC12189j0.CountdownToCapture) interfaceC7687hM31756i : null;
        if (countdownToCapture == null) {
            return Unit.f28062a;
        }
        c7686g.m31762p(AbstractC12189j0.CountdownToCapture.m47240H(countdownToCapture, null, null, null, null, null, 0, null, null, interfaceC3433d, 255, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: G */
    public static final Unit m24479G(InterfaceC7626h interfaceC7626h) {
        interfaceC7626h.mo21498a(C12161d2.b.C14250b.f44462a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: H */
    public static final Unit m24480H(C7686g c7686g, C12161d2.a aVar, C6636l c6636l, Function1 function1) {
        C4397e.m21392p(c7686g, aVar, c6636l, function1);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: I */
    public static final Unit m24481I(AbstractC12189j0.CountdownToCapture countdownToCapture, C5313m0 c5313m0, C12161d2.a aVar, C7686g c7686g, C6636l c6636l, List absolutePaths, C11060v cameraProperties) {
        Intrinsics.checkNotNullParameter(absolutePaths, "absolutePaths");
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        List<Frame> listMo47337j3 = countdownToCapture.getIdForReview().mo47337j3();
        ArrayList arrayList = new ArrayList(C7222q.m30228u(listMo47337j3, 10));
        Iterator<T> it = listMo47337j3.iterator();
        while (it.hasNext()) {
            arrayList.add(((Frame) it.next()).getAbsoluteFilePath());
        }
        List listW0 = CollectionsKt.m30052w0(arrayList, absolutePaths);
        InterfaceC12168f captureConfig = countdownToCapture.getCaptureConfig();
        InterfaceC12208n.GovernmentIdImage idForReview = countdownToCapture.getIdForReview();
        List list = listW0;
        ArrayList arrayList2 = new ArrayList(C7222q.m30228u(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new Frame((String) it2.next(), null, 2, null));
        }
        c5313m0.m24530C(aVar, countdownToCapture, c7686g, captureConfig, c6636l, cameraProperties, InterfaceC12208n.GovernmentIdImage.m47341f(idForReview, arrayList2, null, null, null, null, null, 62, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: J */
    public static final Unit m24482J(final C7686g c7686g, AbstractC12189j0.CountdownToCapture countdownToCapture, C12161d2.a aVar, final C6636l c6636l, Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        InterfaceC7687h interfaceC7687hM31756i = c7686g.m31756i();
        AbstractC12189j0.CountdownToCapture countdownToCapture2 = interfaceC7687hM31756i instanceof AbstractC12189j0.CountdownToCapture ? (AbstractC12189j0.CountdownToCapture) interfaceC7687hM31756i : null;
        if (countdownToCapture2 == null) {
            return Unit.f28062a;
        }
        c7686g.m31762p(new AbstractC12189j0.WaitForAutocapture(countdownToCapture.getCurrentPart(), countdownToCapture.mo47209D(), countdownToCapture.getCaptureConfig(), C12152b3.m46858O(aVar, countdownToCapture.getCurrentPart().getSide()), countdownToCapture2.mo47208C(), countdownToCapture2.getPartIndex(), C4397e.m21381e(c7686g, false), EnumC6648x.Disconnected, aVar.getVideoCaptureConfig().getWebRtcJwt(), error, false, false, countdownToCapture2.getCountryCode(), null, new Function0() { // from class: fp.z
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5313m0.m24483K(c7686g, c6636l);
            }
        }, 11264, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: K */
    public static final Unit m24483K(C7686g c7686g, C6636l c6636l) {
        InterfaceC7687h interfaceC7687hM31756i = c7686g.m31756i();
        AbstractC12189j0.WaitForAutocapture waitForAutocapture = interfaceC7687hM31756i instanceof AbstractC12189j0.WaitForAutocapture ? (AbstractC12189j0.WaitForAutocapture) interfaceC7687hM31756i : null;
        if (waitForAutocapture != null) {
            c7686g.m31762p(AbstractC12189j0.WaitForAutocapture.m47304L(waitForAutocapture, null, null, null, null, null, 0, null, c6636l.m28062d() ? EnumC6648x.Connected : EnumC6648x.Disconnected, null, null, false, false, null, null, null, 32639, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: L */
    public static final Unit m24484L(C5313m0 c5313m0, C7686g c7686g, C12161d2.a aVar, C6636l c6636l) {
        C4397e.m21393q(c5313m0.applicationContext, c7686g, aVar, c6636l.m28061c(aVar));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: N */
    public static final Unit m24485N(Function1 function1) {
        function1.invoke(C12161d2.b.C14250b.f44462a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: O */
    public static final Unit m24486O(C7686g c7686g, C12161d2.a aVar, C6636l c6636l, Function1 function1) {
        C4397e.m21392p(c7686g, aVar, c6636l, function1);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: P */
    public static final Unit m24487P(C5313m0 c5313m0, C7686g c7686g, C12161d2.a aVar) {
        C4397e.m21393q(c5313m0.applicationContext, c7686g, aVar, true);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: R */
    public static final Unit m24488R(C5313m0 c5313m0, AbstractC12189j0.WaitForAutocapture waitForAutocapture, C7686g c7686g) {
        TrackingEventsLogger.logGovernmentIdStateEvent$default(c5313m0.trackingEventsLogger, new GovernmentIdStateEventData(GovIdCaptureState.TAKING_PHOTO, GovIdCaptureMethod.MANUAL, C12152b3.m46877d0(waitForAutocapture.getCurrentPart().getSide()), null, 8, null), false, 2, null);
        c7686g.m31762p(AbstractC12189j0.WaitForAutocapture.m47304L(waitForAutocapture, null, null, null, InterfaceC12267y3.b.a.Disabled, null, 0, null, null, null, null, false, false, null, null, null, 32759, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: S */
    public static final Unit m24489S(C5313m0 c5313m0, C7686g c7686g, C12161d2.a aVar, C6636l c6636l) {
        C4397e.m21393q(c5313m0.applicationContext, c7686g, aVar, c6636l.m28061c(aVar));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: T */
    public static final Unit m24490T(C7686g c7686g, C12161d2.a aVar, Function1 function1, C6286i.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        int i10 = a.f20942a[it.getPermissionState().getResult().ordinal()];
        if (i10 == 1 || i10 == 2) {
            Parcelable parcelable = (AbstractC12189j0) c7686g.m31756i();
            if (parcelable != null && (parcelable instanceof InterfaceC12163e)) {
                c7686g.m31762p(((InterfaceC12163e) parcelable).mo47150r(false));
            }
        } else {
            if (i10 != 3) {
                throw new C13944l();
            }
            C4397e.m21392p(c7686g, aVar, null, function1);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: U */
    public static final Unit m24491U(C7686g c7686g, C12161d2.a aVar, Function1 function1, C6286i.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        int i10 = a.f20942a[it.getPermissionState().getResult().ordinal()];
        if (i10 == 1 || i10 == 2) {
            Parcelable parcelable = (AbstractC12189j0) c7686g.m31756i();
            if (parcelable != null && (parcelable instanceof InterfaceC12148b)) {
                c7686g.m31762p(((InterfaceC12148b) parcelable).mo46840q(false));
            }
        } else {
            if (i10 != 3) {
                throw new C13944l();
            }
            C4397e.m21392p(c7686g, aVar, null, function1);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: V */
    public static final Unit m24492V(C5313m0 c5313m0, AbstractC12189j0.WaitForAutocapture waitForAutocapture, C7686g c7686g, InterfaceC12168f interfaceC12168f, InterfaceC7626h interfaceC7626h, C13946n c13946n) {
        List<InterfaceC12208n> listM30215k;
        Object value = c13946n.getValue();
        Throwable thM52694e = C13946n.m52694e(value);
        if (thM52694e == null) {
            InterfaceC12208n.GovernmentIdImage governmentIdImage = (InterfaceC12208n.GovernmentIdImage) value;
            TrackingEventsLogger.logGovernmentIdStateEvent$default(c5313m0.trackingEventsLogger, new GovernmentIdStateEventData(GovIdCaptureState.TAKING_PHOTO, GovIdCaptureMethod.AUTO, C12152b3.m46877d0(waitForAutocapture.getCurrentPart().getSide()), null, 8, null), false, 2, null);
            InterfaceC7687h interfaceC7687hM31756i = c7686g.m31756i();
            AbstractC12189j0.WaitForAutocapture waitForAutocapture2 = interfaceC7687hM31756i instanceof AbstractC12189j0.WaitForAutocapture ? (AbstractC12189j0.WaitForAutocapture) interfaceC7687hM31756i : null;
            if (waitForAutocapture2 != null) {
                AbstractC12187i3.SideIdPart currentPart = waitForAutocapture.getCurrentPart();
                AbstractC12189j0 abstractC12189j0 = (AbstractC12189j0) c7686g.m31756i();
                if (abstractC12189j0 == null || (listM30215k = abstractC12189j0.mo47209D()) == null) {
                    listM30215k = C7220p.m30215k();
                }
                c7686g.m31762p(new AbstractC12189j0.CountdownToCapture(currentPart, listM30215k, interfaceC12168f, governmentIdImage, waitForAutocapture2.mo47208C(), waitForAutocapture2.getPartIndex(), C4397e.m21381e(c7686g, false), waitForAutocapture2.getCountryCode(), waitForAutocapture2.getHint()));
            }
        } else {
            String message = thM52694e.getMessage();
            if (message != null && StringsKt.m30482a0(message, "ENOSPC", false, 2, null)) {
                interfaceC7626h.mo21498a(new C12161d2.b.c(new InternalErrorInfo.NoDiskSpaceErrorInfo(null, 1, null)));
            } else if (waitForAutocapture.getManualCapture() == InterfaceC12267y3.b.a.Hidden) {
                c7686g.m31762p(AbstractC12189j0.WaitForAutocapture.m47304L(waitForAutocapture, null, null, null, InterfaceC12267y3.b.a.Enabled, null, 0, null, null, null, null, false, false, null, null, null, 32759, null));
            }
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: W */
    public static final Unit m24493W(C7686g c7686g, InterfaceC3433d interfaceC3433d) {
        InterfaceC7687h interfaceC7687hM31756i = c7686g.m31756i();
        AbstractC12189j0.WaitForAutocapture waitForAutocapture = interfaceC7687hM31756i instanceof AbstractC12189j0.WaitForAutocapture ? (AbstractC12189j0.WaitForAutocapture) interfaceC7687hM31756i : null;
        if (waitForAutocapture == null) {
            return Unit.f28062a;
        }
        c7686g.m31762p(AbstractC12189j0.WaitForAutocapture.m47304L(waitForAutocapture, null, null, null, null, null, 0, null, null, null, null, false, false, null, interfaceC3433d, null, 24575, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: X */
    public static final Unit m24494X(AbstractC12189j0.WaitForAutocapture waitForAutocapture, C7686g c7686g, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (waitForAutocapture.getManualCapture() == InterfaceC12267y3.b.a.Hidden) {
            c7686g.m31762p(AbstractC12189j0.WaitForAutocapture.m47304L(waitForAutocapture, null, null, null, InterfaceC12267y3.b.a.Enabled, null, 0, null, null, null, null, false, false, null, null, null, 32759, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Y */
    public static final Unit m24495Y(AbstractC12189j0.WaitForAutocapture waitForAutocapture, InterfaceC12168f interfaceC12168f, C5313m0 c5313m0, C12161d2.a aVar, C7686g c7686g, C6636l c6636l, List absolutePaths, C11060v cameraProperties) {
        Intrinsics.checkNotNullParameter(absolutePaths, "absolutePaths");
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        List list = absolutePaths;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new Frame((String) it.next(), null, 2, null));
        }
        c5313m0.m24530C(aVar, waitForAutocapture, c7686g, waitForAutocapture.getCaptureConfig(), c6636l, cameraProperties, new InterfaceC12208n.GovernmentIdImage(arrayList, C12152b3.m46879e0(waitForAutocapture.getCurrentPart().getSide()), C12173g.m47163b(interfaceC12168f), InterfaceC12208n.a.f44738b, null, null, 32, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Z */
    public static final Unit m24496Z(InterfaceC7626h interfaceC7626h) {
        interfaceC7626h.mo21498a(C12161d2.b.C14250b.f44462a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: a0 */
    public static final Unit m24498a0(C7686g c7686g, C12161d2.a aVar, C6636l c6636l, Function1 function1) {
        C4397e.m21392p(c7686g, aVar, c6636l, function1);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: b0 */
    public static final Unit m24500b0(C7686g c7686g, Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        InterfaceC7687h interfaceC7687hM31756i = c7686g.m31756i();
        AbstractC12189j0.WaitForAutocapture waitForAutocapture = interfaceC7687hM31756i instanceof AbstractC12189j0.WaitForAutocapture ? (AbstractC12189j0.WaitForAutocapture) interfaceC7687hM31756i : null;
        if (waitForAutocapture == null) {
            return Unit.f28062a;
        }
        c7686g.m31762p(AbstractC12189j0.WaitForAutocapture.m47304L(waitForAutocapture, null, null, null, InterfaceC12267y3.b.a.Enabled, null, 0, null, null, null, error, false, false, null, null, null, 32247, null));
        return Unit.f28062a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d0 */
    public static final Unit m24503d0(final C5313m0 c5313m0, final C7686g c7686g, final InterfaceC7375a interfaceC7375a, final AbstractC12189j0.WaitForAutocapture waitForAutocapture, final C12161d2.a aVar, C6917b.b it) throws CameraAccessException {
        int i10;
        C11812h0 primaryChoice;
        C11812h0 primaryChoice2;
        C11812h0 primaryChoice3;
        Size size;
        C11812h0 primaryChoice4;
        Size size2;
        Intrinsics.checkNotNullParameter(it, "it");
        CameraChoices cameraChoicesM45672b = C11808f0.m45672b(c5313m0.applicationContext, EnumC11822m0.FRONT);
        if (it instanceof C6917b.b.C14119b) {
            Object objM31756i = c7686g.m31756i();
            AbstractC12189j0.WaitForAutocapture waitForAutocapture2 = objM31756i instanceof AbstractC12189j0.WaitForAutocapture ? (AbstractC12189j0.WaitForAutocapture) objM31756i : null;
            if (waitForAutocapture2 != 0 && waitForAutocapture2.getWebRtcState() == EnumC6648x.Connecting) {
                return Unit.f28062a;
            }
            if (waitForAutocapture2 != 0) {
                c7686g.m31762p(AbstractC12189j0.WaitForAutocapture.m47304L(waitForAutocapture2, null, null, null, null, null, 0, null, EnumC6648x.Connecting, null, null, false, false, null, null, null, 32639, null));
            }
            if (interfaceC7375a != null) {
                interfaceC7375a.m30840b(c5313m0.webRtcWorkerFactory.getService());
            }
            if (interfaceC7375a != null) {
                interfaceC7375a.m30847i(c5313m0.applicationContext);
            }
            int height = 0;
            int width = (cameraChoicesM45672b == null || (primaryChoice4 = cameraChoicesM45672b.getPrimaryChoice()) == null || (size2 = primaryChoice4.getSize()) == null) ? 0 : size2.getWidth();
            if (cameraChoicesM45672b != null && (primaryChoice3 = cameraChoicesM45672b.getPrimaryChoice()) != null && (size = primaryChoice3.getSize()) != null) {
                height = size.getHeight();
            }
            if ((cameraChoicesM45672b == null || (primaryChoice2 = cameraChoicesM45672b.getPrimaryChoice()) == null || primaryChoice2.getRotation() != 90) && (cameraChoicesM45672b == null || (primaryChoice = cameraChoicesM45672b.getPrimaryChoice()) == null || primaryChoice.getRotation() != 270)) {
                i10 = width;
            } else {
                i10 = height;
                height = width;
            }
            if (interfaceC7375a != null) {
                C6917b.b.C14119b c14119b = (C6917b.b.C14119b) it;
                interfaceC7375a.m30844f(c14119b.getResult().getUsername(), c14119b.getResult().getCredential(), c14119b.getResult().getServerUrl(), waitForAutocapture.getWebRtcJwt(), i10, height, aVar.getVideoCaptureConfig().getRecordAudio(), new Function0() { // from class: fp.a0
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5313m0.m24505e0(this.f20848a, aVar, waitForAutocapture);
                    }
                }, new Function0() { // from class: fp.b0
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5313m0.m24507f0(interfaceC7375a, c7686g);
                    }
                }, new Function0() { // from class: fp.c0
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5313m0.m24509g0(this.f20860a, aVar);
                    }
                }, new Function1() { // from class: fp.d0
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5313m0.m24511h0(this.f20870a, (String) obj);
                    }
                });
            }
        } else {
            if (!(it instanceof C6917b.b.Error)) {
                throw new C13944l();
            }
            InterfaceC7687h interfaceC7687hM31756i = c7686g.m31756i();
            AbstractC12189j0.WaitForAutocapture waitForAutocapture3 = interfaceC7687hM31756i instanceof AbstractC12189j0.WaitForAutocapture ? (AbstractC12189j0.WaitForAutocapture) interfaceC7687hM31756i : null;
            if (waitForAutocapture3 == null || waitForAutocapture3.getWebRtcState() == EnumC6648x.Connecting) {
                return Unit.f28062a;
            }
            if (interfaceC7375a != null) {
                interfaceC7375a.m30839a();
            }
            AbstractC12189j0 abstractC12189j0 = (AbstractC12189j0) c7686g.m31756i();
            c7686g.m31762p(new AbstractC12189j0.RestartStep(null, null, null, null, 0, abstractC12189j0 != null ? abstractC12189j0.getCountryCode() : null, null, null, 223, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: e0 */
    public static final Unit m24505e0(C5313m0 c5313m0, C12161d2.a aVar, AbstractC12189j0.WaitForAutocapture waitForAutocapture) {
        TrackingEventsLogger.logVideoStartEvent$default(c5313m0.trackingEventsLogger, aVar.getFromStep(), "Stream", null, false, 12, null);
        waitForAutocapture.m47313U().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: f0 */
    public static final Unit m24507f0(InterfaceC7375a interfaceC7375a, C7686g c7686g) {
        interfaceC7375a.m30839a();
        AbstractC12189j0 abstractC12189j0 = (AbstractC12189j0) c7686g.m31756i();
        c7686g.m31762p(new AbstractC12189j0.RestartStep(null, null, null, null, 0, abstractC12189j0 != null ? abstractC12189j0.getCountryCode() : null, null, null, 223, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: g0 */
    public static final Unit m24509g0(C5313m0 c5313m0, C12161d2.a aVar) {
        TrackingEventsLogger.logWebRtcIceCompleteEvent$default(c5313m0.trackingEventsLogger, aVar.getFromStep(), null, false, 6, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: h0 */
    public static final Unit m24511h0(C5313m0 c5313m0, String step) {
        Intrinsics.checkNotNullParameter(step, "step");
        TrackingEventsLogger.logVideoStopRequestEvent$default(c5313m0.trackingEventsLogger, step, false, 2, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: C */
    public final void m24530C(C12161d2.a renderProps, AbstractC12189j0 renderState, final C7686g<AbstractC12189j0> workflowContext, InterfaceC12168f captureConfig, final C6636l videoCaptureHelper, C11060v cameraProperties, InterfaceC12208n.GovernmentIdImage capturedId) {
        List<InterfaceC12208n> listM30215k;
        List<AbstractC12187i3> listM30215k2;
        if (!(renderState instanceof AbstractC12189j0.HolographicTorchDelay)) {
            TrackingEventsLogger trackingEventsLogger = this.trackingEventsLogger;
            GovIdCaptureState govIdCaptureState = GovIdCaptureState.CAPTURED_PHOTO;
            GovIdCaptureMethod govIdCaptureMethodM47391b = C12258x.m47391b(capturedId.getCaptureMethod());
            IdConfig.e eVarM46860Q = C12152b3.m46860Q(renderState.getCurrentPart());
            TrackingEventsLogger.logGovernmentIdStateEvent$default(trackingEventsLogger, new GovernmentIdStateEventData(govIdCaptureState, govIdCaptureMethodM47391b, eVarM46860Q != null ? C12152b3.m46877d0(eVarM46860Q) : null, null, 8, null), false, 2, null);
        }
        Integer holographicTorchEnabledDurationMs = renderProps.getHolographicTorchEnabledDurationMs();
        int iIntValue = holographicTorchEnabledDurationMs != null ? holographicTorchEnabledDurationMs.intValue() : 0;
        AbstractC12187i3 currentPart = renderState.getCurrentPart();
        AbstractC12187i3.SideIdPart sideIdPart = currentPart instanceof AbstractC12187i3.SideIdPart ? (AbstractC12187i3.SideIdPart) currentPart : null;
        IdConfig idConfigM47164c = C12173g.m47164c(captureConfig);
        boolean z10 = videoCaptureHelper.m28061c(renderProps) && iIntValue > 0 && renderState.mo47209D().isEmpty() && sideIdPart != null;
        if (!(renderState instanceof AbstractC12189j0.HolographicTorchDelay) && z10) {
            workflowContext.m31762p(new AbstractC12189j0.HolographicTorchDelay(sideIdPart, renderState.mo47209D(), renderState.mo47208C(), renderState.getPartIndex(), renderState.getBackState(), renderState.getCountryCode(), captureConfig, cameraProperties, iIntValue, capturedId, false, Barcode.FORMAT_UPC_E, null));
            return;
        }
        AbstractC12187i3.SideIdPart sideIdPart2 = sideIdPart;
        boolean z11 = videoCaptureHelper.m28061c(renderProps) && !renderProps.getAutoClassificationConfig().getIsEnabled();
        boolean shouldSkipReviewScreen = renderProps.getShouldSkipReviewScreen();
        if (idConfigM47164c != null && (z11 || shouldSkipReviewScreen)) {
            C4397e.m21395s(renderState, workflowContext, renderProps, capturedId, idConfigM47164c, videoCaptureHelper, cameraProperties, false, null, 0, null, null, 3840, null);
            return;
        }
        if (sideIdPart2 == null) {
            return;
        }
        AbstractC12189j0.WaitForAutocapture waitForAutocapture = new AbstractC12189j0.WaitForAutocapture(sideIdPart2, renderState.mo47209D(), captureConfig, C12152b3.m46858O(renderProps, sideIdPart2.getSide()), renderState.mo47208C(), renderState.getPartIndex(), renderState.getBackState(), EnumC6648x.Disconnected, renderProps.getVideoCaptureConfig().getWebRtcJwt(), null, false, false, renderState.getCountryCode(), null, new Function0() { // from class: fp.x
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5313m0.m24477D(workflowContext, videoCaptureHelper);
            }
        }, 11776, null);
        AbstractC12187i3 currentPart2 = renderState.getCurrentPart();
        AbstractC12187i3.SideIdPart sideIdPart3 = currentPart2 instanceof AbstractC12187i3.SideIdPart ? (AbstractC12187i3.SideIdPart) currentPart2 : null;
        if (sideIdPart3 == null) {
            return;
        }
        AbstractC12189j0 abstractC12189j0 = (AbstractC12189j0) workflowContext.m31756i();
        if (abstractC12189j0 == null || (listM30215k = abstractC12189j0.mo47209D()) == null) {
            listM30215k = C7220p.m30215k();
        }
        List<InterfaceC12208n> list = listM30215k;
        AbstractC12189j0 abstractC12189j1 = (AbstractC12189j0) workflowContext.m31756i();
        if (abstractC12189j1 == null || (listM30215k2 = abstractC12189j1.mo47208C()) == null) {
            listM30215k2 = C7220p.m30215k();
        }
        List<AbstractC12187i3> list2 = listM30215k2;
        AbstractC12189j0 abstractC12189j2 = (AbstractC12189j0) workflowContext.m31756i();
        int partIndex = abstractC12189j2 != null ? abstractC12189j2.getPartIndex() : 0;
        AbstractC12189j0 abstractC12189j3 = (AbstractC12189j0) workflowContext.m31756i();
        workflowContext.m31762p(new AbstractC12189j0.ReviewCapturedImage(sideIdPart3, list, captureConfig, capturedId, list2, partIndex, waitForAutocapture, cameraProperties, null, false, abstractC12189j3 != null ? abstractC12189j3.getCountryCode() : null, 768, null));
    }

    @NotNull
    /* JADX INFO: renamed from: E */
    public final InterfaceC12267y3 m24531E(@NotNull final C12161d2.a renderProps, @NotNull final AbstractC12189j0.CountdownToCapture renderState, @NotNull final C7686g<AbstractC12189j0> workflowContext, @NotNull final C6636l videoCaptureHelper, @NotNull final InterfaceC7626h<? super C12161d2.b> sink, @NotNull final Function1<? super C12161d2.b, Unit> onOutput, @NotNull EnumC7360l transition) {
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        Intrinsics.checkNotNullParameter(workflowContext, "workflowContext");
        Intrinsics.checkNotNullParameter(videoCaptureHelper, "videoCaptureHelper");
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(onOutput, "onOutput");
        Intrinsics.checkNotNullParameter(transition, "transition");
        IdConfig.IdSideConfig idSideConfigM47165d = C12173g.m47165d(renderState.getCaptureConfig(), renderState.getCurrentPart().getSide());
        workflowContext.m31760n(this.governmentIdHintWorkerFactory.mo18266a(renderState.getCurrentPart().getSide()), new Function1() { // from class: fp.f0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5313m0.m24478F(workflowContext, (InterfaceC3433d) obj);
            }
        });
        String strM46854K = C12152b3.m46854K(renderProps.getStrings(), renderState.getCurrentPart().getSide(), C12173g.m47163b(renderState.getCaptureConfig()), renderState.getCountryCode());
        String strM46853J = C12152b3.m46853J(renderProps.getStrings(), renderState.getCurrentPart().getSide(), C12173g.m47163b(renderState.getCaptureConfig()), renderState.getCountryCode());
        String capturing = renderProps.getStrings().getCapturing();
        IdConfig.e side = renderState.getCurrentPart().getSide();
        InterfaceC12267y3.b.a aVar = InterfaceC12267y3.b.a.Disabled;
        InterfaceC12267y3.f overlay = idSideConfigM47165d.getOverlay();
        EnumC3881e enumC3881eM47162a = C12173g.m47162a(renderState.getCaptureConfig());
        C6663a c6663aM28161b = this.navigationStateManager.m28161b();
        List<AbstractC11019e> listM43420a = idSideConfigM47165d.getAutoCaptureConfig().getRuleSet().m43420a();
        int partIndex = renderState.getPartIndex();
        int imageCaptureCount = renderProps.getImageCaptureCount() - 1;
        Function1 function1M21383g = C4397e.m21383g(workflowContext, false, onOutput, 1, null);
        EnumC13875a enumC13875aM28063e = videoCaptureHelper.m28063e(renderProps);
        String strM46861R = C12152b3.m46861R(renderProps.getStrings(), renderState.getHint());
        InterfaceC7375a webRtcManager = videoCaptureHelper.getWebRtcManager();
        return C12184i0.m47190f(renderProps, strM46854K, strM46853J, capturing, aVar, overlay, enumC3881eM47162a, side, c6663aM28161b, (1610874880 & Barcode.FORMAT_UPC_A) != 0 ? 
        /*  JADX ERROR: Method code generation error
            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x014a: RETURN 
              (wrap vo.y3$b:0x0146: INVOKE 
              (r39v0 'renderProps' vo.d2$a)
              (r8v5 'strM46854K' java.lang.String)
              (r9v6 'strM46853J' java.lang.String)
              (r10v5 'capturing' java.lang.String)
              (r12v1 'aVar' vo.y3$b$a)
              (r6v9 'overlay' vo.y3$f)
              (r14v1 'enumC3881eM47162a' dp.e)
              (r11v4 'side' vo.d3$e)
              (r6v11 'c6663aM28161b' ir.a)
              (wrap kotlin.jvm.functions.Function2:?: TERNARY null = ((wrap int:0x0002: ARITH (1610874880 int) & (wrap ??:SGET  A[WRAPPED] com.google.mlkit.vision.barcode.common.Barcode.FORMAT_UPC_A int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x000b: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: vo.d0.<init>():void type: CONSTRUCTOR) : (null kotlin.jvm.functions.Function2))
              (wrap kotlin.jvm.functions.Function0:0x00f9: CONSTRUCTOR (r43v0 'sink' ln.h<? super vo.d2$b> A[DONT_INLINE]) A[MD:(ln.h):void (m), WRAPPED] call: fp.g0.<init>(ln.h):void type: CONSTRUCTOR)
              (wrap kotlin.jvm.functions.Function0:0x0100: CONSTRUCTOR 
              (r41v0 'workflowContext' ls.g<vo.j0> A[DONT_INLINE])
              (r39v0 'renderProps' vo.d2$a A[DONT_INLINE])
              (r42v0 'videoCaptureHelper' ip.l A[DONT_INLINE])
              (r44v0 'onOutput' kotlin.jvm.functions.Function1<? super vo.d2$b, kotlin.Unit> A[DONT_INLINE])
             A[MD:(ls.g, vo.d2$a, ip.l, kotlin.jvm.functions.Function1):void (m), WRAPPED] call: fp.h0.<init>(ls.g, vo.d2$a, ip.l, kotlin.jvm.functions.Function1):void type: CONSTRUCTOR)
              true
              (r13v3 'listM43420a' java.util.List<sn.e>)
              (r40v0 'renderState' vo.j0$d)
              (r16v1 'partIndex' int)
              (wrap sn.a0$a:0x00f2: IGET (r38v0 'this' fp.m0 A[IMMUTABLE_TYPE, THIS]) A[WRAPPED] fp.m0.e sn.a0$a)
              (wrap un.c$a:0x00f4: IGET (r38v0 'this' fp.m0 A[IMMUTABLE_TYPE, THIS]) A[WRAPPED] fp.m0.f un.c$a)
              (wrap kotlin.jvm.functions.Function2:?: TERNARY null = ((wrap int:0x0011: ARITH (262144 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0019: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: vo.e0.<init>():void type: CONSTRUCTOR) : (wrap kotlin.jvm.functions.Function2:0x0107: CONSTRUCTOR 
              (r40v0 'renderState' vo.j0$d A[DONT_INLINE])
              (r38v0 'this' fp.m0 A[DONT_INLINE, IMMUTABLE_TYPE, THIS])
              (r39v0 'renderProps' vo.d2$a A[DONT_INLINE])
              (r41v0 'workflowContext' ls.g<vo.j0> A[DONT_INLINE])
              (r42v0 'videoCaptureHelper' ip.l A[DONT_INLINE])
             A[MD:(vo.j0$d, fp.m0, vo.d2$a, ls.g, ip.l):void (m), WRAPPED] call: fp.i0.<init>(vo.j0$d, fp.m0, vo.d2$a, ls.g, ip.l):void type: CONSTRUCTOR))
              (wrap kotlin.jvm.functions.Function1:?: TERNARY null = ((wrap int:0x0020: ARITH (524288 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0028: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: vo.f0.<init>():void type: CONSTRUCTOR) : (wrap kotlin.jvm.functions.Function1:0x0116: CONSTRUCTOR 
              (r41v0 'workflowContext' ls.g<vo.j0> A[DONT_INLINE])
              (r40v0 'renderState' vo.j0$d A[DONT_INLINE])
              (r39v0 'renderProps' vo.d2$a A[DONT_INLINE])
              (r42v0 'videoCaptureHelper' ip.l A[DONT_INLINE])
             A[MD:(ls.g, vo.j0$d, vo.d2$a, ip.l):void (m), WRAPPED] call: fp.j0.<init>(ls.g, vo.j0$d, vo.d2$a, ip.l):void type: CONSTRUCTOR))
              (r21v0 'function1M21383g' kotlin.jvm.functions.Function1)
              (wrap zn.a:?: TERNARY null = ((wrap int:0x002f: ARITH (2097152 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0034: SGET  A[WRAPPED] zn.a.c zn.a) : (r22v0 'enumC13875aM28063e' zn.a))
              (wrap boolean:?: TERNARY null = ((wrap int:0x003b: ARITH (4194304 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? true : false)
              (wrap boolean:?: TERNARY null = ((wrap int:0x0046: ARITH (8388608 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? false : false)
              (wrap boolean:?: TERNARY null = ((wrap int:0x0051: ARITH (16777216 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? false : false)
              (wrap kotlin.jvm.functions.Function2:?: TERNARY null = ((wrap int:0x005b: ARITH (33554432 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0063: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: vo.g0.<init>():void type: CONSTRUCTOR) : (null kotlin.jvm.functions.Function2))
              (wrap kotlin.jvm.functions.Function0:?: TERNARY null = ((wrap int:0x006a: ARITH (67108864 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0072: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: vo.h0.<init>():void type: CONSTRUCTOR) : (null kotlin.jvm.functions.Function0))
              (wrap kotlin.jvm.functions.Function0:0x011d: CONSTRUCTOR 
              (r38v0 'this' fp.m0 A[DONT_INLINE, IMMUTABLE_TYPE, THIS])
              (r41v0 'workflowContext' ls.g<vo.j0> A[DONT_INLINE])
              (r39v0 'renderProps' vo.d2$a A[DONT_INLINE])
              (r42v0 'videoCaptureHelper' ip.l A[DONT_INLINE])
             A[MD:(fp.m0, ls.g, vo.d2$a, ip.l):void (m), WRAPPED] call: fp.k0.<init>(fp.m0, ls.g, vo.d2$a, ip.l):void type: CONSTRUCTOR)
              (wrap int:?: TERNARY null = ((wrap int:0x0079: ARITH (268435456 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0080: INVOKE (r39v0 'renderProps' vo.d2$a) VIRTUAL call: vo.d2.a.w():int A[MD:():int (m), WRAPPED]) : (r29v0 'imageCaptureCount' int))
              (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0087: ARITH (536870912 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r30v0 'strM46861R' java.lang.String))
              (wrap zo.i:?: TERNARY null = ((wrap int:0x0092: ARITH (1073741824 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (null zo.i) : (null zo.i))
              (wrap ks.a:?: TERNARY null = ((wrap int:0x009c: ARITH (1610874880 int) & (Integer.MIN_VALUE int) A[WRAPPED]) != (0 int)) ? (null ks.a) : (r32v0 'webRtcManager' ks.a))
              (wrap boolean:?: TERNARY null = ((wrap int:0x00a4: ARITH (3 int) & (1 int) A[WRAPPED]) != (0 int)) ? false : false)
              (wrap kr.l:?: TERNARY null = ((wrap int:0x00ad: ARITH (3 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x00b3: SGET  A[WRAPPED] kr.l.a kr.l) : (r45v0 'transition' kr.l))
             STATIC call: vo.i0.f(vo.d2$a, java.lang.String, java.lang.String, java.lang.String, vo.y3$b$a, vo.y3$f, dp.e, vo.d3$e, ir.a, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, java.util.List, vo.j0, int, sn.a0$a, un.c$a, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, zn.a, boolean, boolean, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, int, java.lang.String, zo.i, ks.a, boolean, kr.l):vo.y3$b A[MD:(vo.d2$a, java.lang.String, java.lang.String, java.lang.String, vo.y3$b$a, vo.y3$f, dp.e, vo.d3$e, ir.a, kotlin.jvm.functions.Function2<? super java.util.List<java.lang.String>, ? super sn.v, kotlin.Unit>, kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.jvm.functions.Function0<kotlin.Unit>, boolean, java.util.List<? extends sn.e>, vo.j0, int, sn.a0$a, un.c$a, kotlin.jvm.functions.Function2<? super java.util.List<java.lang.String>, ? super sn.v, kotlin.Unit>, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit>, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit>, zn.a, boolean, boolean, boolean, kotlin.jvm.functions.Function2<? super java.io.File, ? super sn.v, kotlin.Unit>, kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.jvm.functions.Function0<kotlin.Unit>, int, java.lang.String, zo.i, ks.a, boolean, kr.l):vo.y3$b (m), WRAPPED])
             in method: fp.m0.E(vo.d2$a, vo.j0$d, ls.g<vo.j0>, ip.l, ln.h<? super vo.d2$b>, kotlin.jvm.functions.Function1<? super vo.d2$b, kotlin.Unit>, kr.l):vo.y3, file: classes3.dex
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: vo.d0, state: NOT_LOADED
            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
            	at jadx.core.codegen.InsnGen.makeTernary(InsnGen.java:1187)
            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:536)
            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:368)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
            	... 15 more
            */
        /*
            Method dump skipped, instruction units count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p136fp.C5313m0.m24531E(vo.d2$a, vo.j0$d, ls.g, ip.l, ln.h, kotlin.jvm.functions.Function1, kr.l):vo.y3");
    }

    @NotNull
    /* JADX INFO: renamed from: M */
    public final InterfaceC12267y3 m24532M(@NotNull C12161d2.a renderProps, @NotNull AbstractC12189j0.HolographicTorchDelay renderState, @NotNull final C7686g<AbstractC12189j0> workflowContext, @NotNull final C6636l videoCaptureHelper, @NotNull final Function1<? super C12161d2.b, Unit> onOutput) {
        final C5313m0 c5313m0;
        final C12161d2.a renderProps2 = renderProps;
        Intrinsics.checkNotNullParameter(renderProps2, "renderProps");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        Intrinsics.checkNotNullParameter(workflowContext, "workflowContext");
        Intrinsics.checkNotNullParameter(videoCaptureHelper, "videoCaptureHelper");
        Intrinsics.checkNotNullParameter(onOutput, "onOutput");
        workflowContext.m31759m("holographic_torch_delay", new b(renderState, workflowContext, null));
        if (renderState.getHolographicTorchEnabled()) {
            c5313m0 = this;
        } else {
            c cVar = new c(renderProps2, renderState, workflowContext, videoCaptureHelper, null);
            c5313m0 = this;
            renderProps2 = renderProps2;
            workflowContext.m31759m("holographic_torch_complete", cVar);
        }
        InterfaceC12168f captureConfig = renderState.getCaptureConfig();
        IdConfig.IdSideConfig idSideConfigM47165d = C12173g.m47165d(captureConfig, renderState.getCurrentPart().getSide());
        String strM47163b = C12173g.m47163b(captureConfig);
        IdConfig.e side = renderState.getCurrentPart().getSide();
        String strM46854K = C12152b3.m46854K(renderProps2.getStrings(), side, strM47163b, renderState.getCountryCode());
        String strM46853J = C12152b3.m46853J(renderProps2.getStrings(), side, strM47163b, renderState.getCountryCode());
        String capturing = renderProps2.getStrings().getCapturing();
        InterfaceC12267y3.b.a aVar = InterfaceC12267y3.b.a.Disabled;
        InterfaceC12267y3.f overlay = idSideConfigM47165d.getOverlay();
        EnumC3881e enumC3881eM47162a = C12173g.m47162a(captureConfig);
        C6663a c6663aM28161b = c5313m0.navigationStateManager.m28161b();
        List listM30215k = C7220p.m30215k();
        int partIndex = renderState.getPartIndex();
        Function1 function1M21383g = C4397e.m21383g(workflowContext, false, onOutput, 1, null);
        EnumC13875a enumC13875aM28063e = videoCaptureHelper.m28063e(renderProps2);
        InterfaceC7375a webRtcManager = videoCaptureHelper.getWebRtcManager();
        return C12184i0.m47190f(renderProps2, strM46854K, strM46853J, capturing, aVar, overlay, enumC3881eM47162a, side, c6663aM28161b, (1610874880 & Barcode.FORMAT_UPC_A) != 0 ? 
        /*  JADX ERROR: Method code generation error
            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0100: RETURN 
              (wrap vo.y3$b:0x00fc: INVOKE 
              (r1v1 'renderProps2' vo.d2$a)
              (r10v1 'strM46854K' java.lang.String)
              (r6v1 'strM46853J' java.lang.String)
              (r11v3 'capturing' java.lang.String)
              (r12v1 'aVar' vo.y3$b$a)
              (r3v3 'overlay' vo.y3$f)
              (r2v2 'enumC3881eM47162a' dp.e)
              (r9v1 'side' vo.d3$e)
              (r13v1 'c6663aM28161b' ir.a)
              (wrap kotlin.jvm.functions.Function2:?: TERNARY null = ((wrap int:0x0002: ARITH (1610874880 int) & (wrap ??:SGET  A[WRAPPED] com.google.mlkit.vision.barcode.common.Barcode.FORMAT_UPC_A int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x000b: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: vo.d0.<init>():void type: CONSTRUCTOR) : (null kotlin.jvm.functions.Function2))
              (wrap kotlin.jvm.functions.Function0:0x00bb: CONSTRUCTOR (r44v0 'onOutput' kotlin.jvm.functions.Function1<? super vo.d2$b, kotlin.Unit> A[DONT_INLINE]) A[MD:(kotlin.jvm.functions.Function1):void (m), WRAPPED] call: fp.l.<init>(kotlin.jvm.functions.Function1):void type: CONSTRUCTOR)
              (wrap kotlin.jvm.functions.Function0:0x00c2: CONSTRUCTOR 
              (r42v0 'workflowContext' ls.g<vo.j0> A[DONT_INLINE])
              (r1v1 'renderProps2' vo.d2$a A[DONT_INLINE])
              (r43v0 'videoCaptureHelper' ip.l A[DONT_INLINE])
              (r44v0 'onOutput' kotlin.jvm.functions.Function1<? super vo.d2$b, kotlin.Unit> A[DONT_INLINE])
             A[MD:(ls.g, vo.d2$a, ip.l, kotlin.jvm.functions.Function1):void (m), WRAPPED] call: fp.w.<init>(ls.g, vo.d2$a, ip.l, kotlin.jvm.functions.Function1):void type: CONSTRUCTOR)
              false
              (r14v0 'listM30215k' java.util.List)
              (r41v0 'renderState' vo.j0$g)
              (r16v0 'partIndex' int)
              (wrap sn.a0$a:0x00b0: IGET (r0v8 'c5313m0' fp.m0) A[WRAPPED] fp.m0.e sn.a0$a)
              (wrap un.c$a:0x00b2: IGET (r0v8 'c5313m0' fp.m0) A[WRAPPED] fp.m0.f un.c$a)
              (wrap kotlin.jvm.functions.Function2:?: TERNARY null = ((wrap int:0x0011: ARITH (262144 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0019: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: vo.e0.<init>():void type: CONSTRUCTOR) : (null kotlin.jvm.functions.Function2))
              (wrap kotlin.jvm.functions.Function1:?: TERNARY null = ((wrap int:0x0020: ARITH (524288 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0028: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: vo.f0.<init>():void type: CONSTRUCTOR) : (null kotlin.jvm.functions.Function1))
              (r21v0 'function1M21383g' kotlin.jvm.functions.Function1)
              (wrap zn.a:?: TERNARY null = ((wrap int:0x002f: ARITH (2097152 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0034: SGET  A[WRAPPED] zn.a.c zn.a) : (r22v0 'enumC13875aM28063e' zn.a))
              (wrap boolean:?: TERNARY null = ((wrap int:0x003b: ARITH (4194304 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? true : false)
              (wrap boolean:?: TERNARY null = ((wrap int:0x0046: ARITH (8388608 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? false : false)
              (wrap boolean:?: TERNARY null = ((wrap int:0x0051: ARITH (16777216 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? false : false)
              (wrap kotlin.jvm.functions.Function2:?: TERNARY null = ((wrap int:0x005b: ARITH (33554432 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0063: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: vo.g0.<init>():void type: CONSTRUCTOR) : (null kotlin.jvm.functions.Function2))
              (wrap kotlin.jvm.functions.Function0:?: TERNARY null = ((wrap int:0x006a: ARITH (67108864 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0072: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: vo.h0.<init>():void type: CONSTRUCTOR) : (null kotlin.jvm.functions.Function0))
              (wrap kotlin.jvm.functions.Function0:0x00c7: CONSTRUCTOR 
              (r0v8 'c5313m0' fp.m0 A[DONT_INLINE])
              (r42v0 'workflowContext' ls.g<vo.j0> A[DONT_INLINE])
              (r1v1 'renderProps2' vo.d2$a A[DONT_INLINE])
             A[MD:(fp.m0, ls.g, vo.d2$a):void (m), WRAPPED] call: fp.e0.<init>(fp.m0, ls.g, vo.d2$a):void type: CONSTRUCTOR)
              (wrap int:?: TERNARY null = ((wrap int:0x0079: ARITH (268435456 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0080: INVOKE (r1v1 'renderProps2' vo.d2$a) VIRTUAL call: vo.d2.a.w():int A[MD:():int (m), WRAPPED]) : (0 int))
              (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0087: ARITH (536870912 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (null java.lang.String))
              (wrap zo.i:?: TERNARY null = ((wrap int:0x0092: ARITH (1073741824 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (null zo.i) : (null zo.i))
              (wrap ks.a:?: TERNARY null = ((wrap int:0x009c: ARITH (1610874880 int) & (Integer.MIN_VALUE int) A[WRAPPED]) != (0 int)) ? (null ks.a) : (r32v0 'webRtcManager' ks.a))
              (wrap boolean:?: TERNARY null = ((wrap int:0x00a4: ARITH (3 int) & (1 int) A[WRAPPED]) != (0 int)) ? false : (wrap boolean:0x00b4: INVOKE (r41v0 'renderState' vo.j0$g) VIRTUAL call: vo.j0.g.N():boolean A[MD:():boolean (m), WRAPPED]))
              (wrap kr.l:?: TERNARY null = ((wrap int:0x00ad: ARITH (3 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x00b3: SGET  A[WRAPPED] kr.l.a kr.l) : (null kr.l))
             STATIC call: vo.i0.f(vo.d2$a, java.lang.String, java.lang.String, java.lang.String, vo.y3$b$a, vo.y3$f, dp.e, vo.d3$e, ir.a, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, java.util.List, vo.j0, int, sn.a0$a, un.c$a, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, zn.a, boolean, boolean, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, int, java.lang.String, zo.i, ks.a, boolean, kr.l):vo.y3$b A[MD:(vo.d2$a, java.lang.String, java.lang.String, java.lang.String, vo.y3$b$a, vo.y3$f, dp.e, vo.d3$e, ir.a, kotlin.jvm.functions.Function2<? super java.util.List<java.lang.String>, ? super sn.v, kotlin.Unit>, kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.jvm.functions.Function0<kotlin.Unit>, boolean, java.util.List<? extends sn.e>, vo.j0, int, sn.a0$a, un.c$a, kotlin.jvm.functions.Function2<? super java.util.List<java.lang.String>, ? super sn.v, kotlin.Unit>, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit>, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit>, zn.a, boolean, boolean, boolean, kotlin.jvm.functions.Function2<? super java.io.File, ? super sn.v, kotlin.Unit>, kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.jvm.functions.Function0<kotlin.Unit>, int, java.lang.String, zo.i, ks.a, boolean, kr.l):vo.y3$b (m), WRAPPED])
             in method: fp.m0.M(vo.d2$a, vo.j0$g, ls.g<vo.j0>, ip.l, kotlin.jvm.functions.Function1<? super vo.d2$b, kotlin.Unit>):vo.y3, file: classes3.dex
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: vo.d0, state: NOT_LOADED
            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
            	at jadx.core.codegen.InsnGen.makeTernary(InsnGen.java:1187)
            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:536)
            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:368)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
            	... 15 more
            */
        /*
            Method dump skipped, instruction units count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p136fp.C5313m0.m24532M(vo.d2$a, vo.j0$g, ls.g, ip.l, kotlin.jvm.functions.Function1):vo.y3");
    }

    @NotNull
    /* JADX INFO: renamed from: Q */
    public final InterfaceC12267y3 m24533Q(@NotNull Context context, @NotNull final C12161d2.a renderProps, @NotNull final AbstractC12189j0.WaitForAutocapture renderState, @NotNull final C7686g<AbstractC12189j0> workflowContext, @NotNull final C6636l videoCaptureHelper, @NotNull final InterfaceC7626h<? super C12161d2.b> sink, @NotNull final Function1<? super C12161d2.b, Unit> onOutput, @NotNull EnumC7360l transition) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        Intrinsics.checkNotNullParameter(workflowContext, "workflowContext");
        Intrinsics.checkNotNullParameter(videoCaptureHelper, "videoCaptureHelper");
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(onOutput, "onOutput");
        Intrinsics.checkNotNullParameter(transition, "transition");
        final InterfaceC12168f captureConfig = renderState.getCaptureConfig();
        IdConfig.IdSideConfig idSideConfigM47165d = C12173g.m47165d(captureConfig, renderState.getCurrentPart().getSide());
        String strM47163b = C12173g.m47163b(captureConfig);
        boolean z10 = captureConfig instanceof InterfaceC12168f.AutoClassifyConfig;
        workflowContext.m31760n(this.governmentIdAnalyzeWorkerFactory.mo47355a(renderState.getCurrentPart().getSide(), strM47163b), new Function1() { // from class: fp.l0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5313m0.m24492V(this.f20925a, renderState, workflowContext, captureConfig, sink, (C13946n) obj);
            }
        });
        workflowContext.m31760n(this.governmentIdHintWorkerFactory.mo18266a(renderState.getCurrentPart().getSide()), new Function1() { // from class: fp.n
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5313m0.m24493W(workflowContext, (InterfaceC3433d) obj);
            }
        });
        EnumC13875a enumC13875aM28063e = videoCaptureHelper.m28063e(renderProps);
        EnumC13875a enumC13875a = EnumC13875a.Stream;
        boolean z11 = enumC13875aM28063e == enumC13875a && !videoCaptureHelper.m28062d();
        if (idSideConfigM47165d.getManualCaptureConfig().getIsEnabled() && !z11) {
            workflowContext.m31760n(new TimerWorker(C7285d.m30409d(idSideConfigM47165d.getManualCaptureConfig().getDelayMs(), 0L)), new Function1() { // from class: fp.o
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C5313m0.m24494X(renderState, workflowContext, (Unit) obj);
                }
            });
        }
        String strM46854K = C12152b3.m46854K(renderProps.getStrings(), renderState.getCurrentPart().getSide(), strM47163b, renderState.getCountryCode());
        String strM46853J = C12152b3.m46853J(renderProps.getStrings(), renderState.getCurrentPart().getSide(), strM47163b, renderState.getCountryCode());
        String strM46859P = C12152b3.m46859P(renderProps.getStrings(), renderState.getCurrentPart().getSide(), strM47163b, renderState.getCountryCode(), z10);
        IdConfig.e side = renderState.getCurrentPart().getSide();
        InterfaceC12267y3.b.a manualCapture = renderState.getManualCapture();
        InterfaceC12267y3.f overlay = idSideConfigM47165d.getOverlay();
        EnumC3881e enumC3881eM47162a = C12173g.m47162a(captureConfig);
        C6663a c6663aM28161b = this.navigationStateManager.m28161b();
        List<AbstractC11019e> listM43420a = idSideConfigM47165d.getAutoCaptureConfig().getRuleSet().m43420a();
        int partIndex = renderState.getPartIndex();
        Function1 function1M21383g = C4397e.m21383g(workflowContext, false, onOutput, 1, null);
        EnumC13875a enumC13875aM28063e2 = videoCaptureHelper.m28063e(renderProps);
        String strM46861R = C12152b3.m46861R(renderProps.getStrings(), renderState.getHint());
        InterfaceC13884i interfaceC13884iM46855L = C12152b3.m46855L(renderProps, renderState.getCurrentPart().getSide());
        InterfaceC7375a webRtcManager = videoCaptureHelper.getWebRtcManager();
        InterfaceC12267y3.b bVarM47190f = C12184i0.m47190f(renderProps, strM46854K, strM46853J, strM46859P, manualCapture, overlay, enumC3881eM47162a, side, c6663aM28161b, (1610874880 & Barcode.FORMAT_UPC_A) != 0 ? 
        /*  JADX ERROR: Method code generation error
            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x01b4: INVOKE (r4v3 'bVarM47190f' vo.y3$b) = 
              (r47v0 'renderProps' vo.d2$a)
              (r10v1 'strM46854K' java.lang.String)
              (r11v1 'strM46853J' java.lang.String)
              (r12v1 'strM46859P' java.lang.String)
              (r12v2 'manualCapture' vo.y3$b$a)
              (r13v2 'overlay' vo.y3$f)
              (r14v4 'enumC3881eM47162a' dp.e)
              (r13v1 'side' vo.d3$e)
              (r22v0 'c6663aM28161b' ir.a)
              (wrap kotlin.jvm.functions.Function2:?: TERNARY null = ((wrap int:0x0002: ARITH (1610874880 int) & (wrap ??:SGET  A[WRAPPED] com.google.mlkit.vision.barcode.common.Barcode.FORMAT_UPC_A int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x000b: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: vo.d0.<init>():void type: CONSTRUCTOR) : (wrap kotlin.jvm.functions.Function2:0x0160: CONSTRUCTOR 
              (r48v0 'renderState' vo.j0$n A[DONT_INLINE])
              (r4v0 'captureConfig' vo.f A[DONT_INLINE])
              (r45v0 'this' fp.m0 A[DONT_INLINE, IMMUTABLE_TYPE, THIS])
              (r47v0 'renderProps' vo.d2$a A[DONT_INLINE])
              (r49v0 'workflowContext' ls.g<vo.j0> A[DONT_INLINE])
              (r50v0 'videoCaptureHelper' ip.l A[DONT_INLINE])
             A[MD:(vo.j0$n, vo.f, fp.m0, vo.d2$a, ls.g, ip.l):void (m), WRAPPED] call: fp.p.<init>(vo.j0$n, vo.f, fp.m0, vo.d2$a, ls.g, ip.l):void type: CONSTRUCTOR))
              (wrap kotlin.jvm.functions.Function0:0x0168: CONSTRUCTOR (r51v0 'sink' ln.h<? super vo.d2$b> A[DONT_INLINE]) A[MD:(ln.h):void (m), WRAPPED] call: fp.q.<init>(ln.h):void type: CONSTRUCTOR)
              (wrap kotlin.jvm.functions.Function0:0x016d: CONSTRUCTOR 
              (r49v0 'workflowContext' ls.g<vo.j0> A[DONT_INLINE])
              (r47v0 'renderProps' vo.d2$a A[DONT_INLINE])
              (r50v0 'videoCaptureHelper' ip.l A[DONT_INLINE])
              (r52v0 'onOutput' kotlin.jvm.functions.Function1<? super vo.d2$b, kotlin.Unit> A[DONT_INLINE])
             A[MD:(ls.g, vo.d2$a, ip.l, kotlin.jvm.functions.Function1):void (m), WRAPPED] call: fp.r.<init>(ls.g, vo.d2$a, ip.l, kotlin.jvm.functions.Function1):void type: CONSTRUCTOR)
              false
              (r17v4 'listM43420a' java.util.List<sn.e>)
              (r48v0 'renderState' vo.j0$n)
              (r23v0 'partIndex' int)
              (wrap sn.a0$a:0x0151: IGET (r45v0 'this' fp.m0 A[IMMUTABLE_TYPE, THIS]) A[WRAPPED] fp.m0.e sn.a0$a)
              (wrap un.c$a:0x0153: IGET (r45v0 'this' fp.m0 A[IMMUTABLE_TYPE, THIS]) A[WRAPPED] fp.m0.f un.c$a)
              (wrap kotlin.jvm.functions.Function2:?: TERNARY null = ((wrap int:0x0011: ARITH (262144 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0019: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: vo.e0.<init>():void type: CONSTRUCTOR) : (null kotlin.jvm.functions.Function2))
              (wrap kotlin.jvm.functions.Function1:?: TERNARY null = ((wrap int:0x0020: ARITH (524288 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0028: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: vo.f0.<init>():void type: CONSTRUCTOR) : (wrap kotlin.jvm.functions.Function1:0x0172: CONSTRUCTOR (r49v0 'workflowContext' ls.g<vo.j0> A[DONT_INLINE]) A[MD:(ls.g):void (m), WRAPPED] call: fp.s.<init>(ls.g):void type: CONSTRUCTOR))
              (r28v0 'function1M21383g' kotlin.jvm.functions.Function1)
              (wrap zn.a:?: TERNARY null = ((wrap int:0x002f: ARITH (2097152 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0034: SGET  A[WRAPPED] zn.a.c zn.a) : (r29v0 'enumC13875aM28063e2' zn.a))
              (wrap boolean:?: TERNARY null = ((wrap int:0x003b: ARITH (4194304 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? true : false)
              (wrap boolean:?: TERNARY null = ((wrap int:0x0046: ARITH (8388608 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? false : false)
              (wrap boolean:?: TERNARY null = ((wrap int:0x0051: ARITH (16777216 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? false : false)
              (wrap kotlin.jvm.functions.Function2:?: TERNARY null = ((wrap int:0x005b: ARITH (33554432 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0063: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: vo.g0.<init>():void type: CONSTRUCTOR) : (null kotlin.jvm.functions.Function2))
              (wrap kotlin.jvm.functions.Function0:?: TERNARY null = ((wrap int:0x006a: ARITH (67108864 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0072: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: vo.h0.<init>():void type: CONSTRUCTOR) : (wrap kotlin.jvm.functions.Function0:0x0179: CONSTRUCTOR 
              (r45v0 'this' fp.m0 A[DONT_INLINE, IMMUTABLE_TYPE, THIS])
              (r48v0 'renderState' vo.j0$n A[DONT_INLINE])
              (r49v0 'workflowContext' ls.g<vo.j0> A[DONT_INLINE])
             A[MD:(fp.m0, vo.j0$n, ls.g):void (m), WRAPPED] call: fp.t.<init>(fp.m0, vo.j0$n, ls.g):void type: CONSTRUCTOR))
              (wrap kotlin.jvm.functions.Function0:0x0180: CONSTRUCTOR 
              (r45v0 'this' fp.m0 A[DONT_INLINE, IMMUTABLE_TYPE, THIS])
              (r49v0 'workflowContext' ls.g<vo.j0> A[DONT_INLINE])
              (r47v0 'renderProps' vo.d2$a A[DONT_INLINE])
              (r50v0 'videoCaptureHelper' ip.l A[DONT_INLINE])
             A[MD:(fp.m0, ls.g, vo.d2$a, ip.l):void (m), WRAPPED] call: fp.u.<init>(fp.m0, ls.g, vo.d2$a, ip.l):void type: CONSTRUCTOR)
              (wrap int:?: TERNARY null = ((wrap int:0x0079: ARITH (268435456 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0080: INVOKE (r47v0 'renderProps' vo.d2$a) VIRTUAL call: vo.d2.a.w():int A[MD:():int (m), WRAPPED]) : (0 int))
              (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0087: ARITH (536870912 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r37v0 'strM46861R' java.lang.String))
              (wrap zo.i:?: TERNARY null = ((wrap int:0x0092: ARITH (1073741824 int) & (1610874880 int) A[WRAPPED]) != (0 int)) ? (null zo.i) : (r38v0 'interfaceC13884iM46855L' zo.i))
              (wrap ks.a:?: TERNARY null = ((wrap int:0x009c: ARITH (1610874880 int) & (Integer.MIN_VALUE int) A[WRAPPED]) != (0 int)) ? (null ks.a) : (r39v0 'webRtcManager' ks.a))
              (wrap boolean:?: TERNARY null = ((wrap int:0x00a4: ARITH (3 int) & (1 int) A[WRAPPED]) != (0 int)) ? false : false)
              (wrap kr.l:?: TERNARY null = ((wrap int:0x00ad: ARITH (3 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x00b3: SGET  A[WRAPPED] kr.l.a kr.l) : (r53v0 'transition' kr.l))
             STATIC call: vo.i0.f(vo.d2$a, java.lang.String, java.lang.String, java.lang.String, vo.y3$b$a, vo.y3$f, dp.e, vo.d3$e, ir.a, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, java.util.List, vo.j0, int, sn.a0$a, un.c$a, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, zn.a, boolean, boolean, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, int, java.lang.String, zo.i, ks.a, boolean, kr.l):vo.y3$b A[DECLARE_VAR, MD:(vo.d2$a, java.lang.String, java.lang.String, java.lang.String, vo.y3$b$a, vo.y3$f, dp.e, vo.d3$e, ir.a, kotlin.jvm.functions.Function2<? super java.util.List<java.lang.String>, ? super sn.v, kotlin.Unit>, kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.jvm.functions.Function0<kotlin.Unit>, boolean, java.util.List<? extends sn.e>, vo.j0, int, sn.a0$a, un.c$a, kotlin.jvm.functions.Function2<? super java.util.List<java.lang.String>, ? super sn.v, kotlin.Unit>, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit>, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit>, zn.a, boolean, boolean, boolean, kotlin.jvm.functions.Function2<? super java.io.File, ? super sn.v, kotlin.Unit>, kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.jvm.functions.Function0<kotlin.Unit>, int, java.lang.String, zo.i, ks.a, boolean, kr.l):vo.y3$b (m)] in method: fp.m0.Q(android.content.Context, vo.d2$a, vo.j0$n, ls.g<vo.j0>, ip.l, ln.h<? super vo.d2$b>, kotlin.jvm.functions.Function1<? super vo.d2$b, kotlin.Unit>, kr.l):vo.y3, file: classes3.dex
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: vo.d0, state: NOT_LOADED
            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
            	at jadx.core.codegen.InsnGen.makeTernary(InsnGen.java:1187)
            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:536)
            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
            	... 15 more
            */
        /*
            Method dump skipped, instruction units count: 716
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p136fp.C5313m0.m24533Q(android.content.Context, vo.d2$a, vo.j0$n, ls.g, ip.l, ln.h, kotlin.jvm.functions.Function1, kr.l):vo.y3");
    }

    /* JADX INFO: renamed from: c0 */
    public final void m24534c0(final C12161d2.a renderProps, final AbstractC12189j0.WaitForAutocapture renderState, final C7686g<AbstractC12189j0> workflowContext, final InterfaceC7375a webRtcManager) {
        workflowContext.m31760n(this.webRtcWorkerFactory.m29023a(renderProps.getVideoCaptureConfig().getWebRtcJwt()), new Function1() { // from class: fp.y
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5313m0.m24503d0(this.f21023a, workflowContext, webRtcManager, renderState, renderProps, (C6917b.b) obj);
            }
        });
    }
}
