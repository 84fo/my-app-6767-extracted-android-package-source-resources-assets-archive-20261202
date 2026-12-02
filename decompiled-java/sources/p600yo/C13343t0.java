package p600yo;

import android.R;
import android.content.Context;
import android.hardware.camera2.CameraAccessException;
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
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kr.EnumC7360l;
import org.jetbrains.annotations.NotNull;
import p019av.C1061z0;
import p019av.InterfaceC1021p0;
import p057cp.GovernmentIdHintWorker;
import p057cp.InterfaceC3433d;
import p058cq.C3438c;
import p081dp.EnumC3881e;
import p137fq.C5382n1;
import p137fq.C5415y1;
import p140fu.C5447c;
import p201ip.C6636l;
import p201ip.EnumC6648x;
import p226jq.C6910g;
import p228js.C6917b;
import p254ks.InterfaceC7375a;
import p277ln.AbstractC7629k;
import p277ln.AbstractC7636r;
import p277ln.C7619b0;
import p277ln.C7641w;
import p277ln.InterfaceC7626h;
import p277ln.InterfaceC7633o;
import p426rn.AlertContainerScreen;
import p426rn.AlertScreen;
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
import p509vo.InterfaceC12168f;
import p509vo.InterfaceC12208n;
import p509vo.InterfaceC12267y3;
import p571xq.C12928g;
import p628zn.EnumC13875a;
import p629zo.InterfaceC13884i;
import p634zt.C13944l;
import p634zt.C13946n;
import p634zt.C13947o;
import p634zt.C13951s;
import p635zu.EnumC13960b;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7209j0;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;
import p638kotlin.reflect.KTypeProjection;
import p638kotlin.text.StringsKt;
import p638kotlin.time.C7321a;
import p638kotlin.time.C7322b;
import sn.AbstractC11019e;
import sn.C11008a0;
import sn.C11060v;

/* JADX INFO: renamed from: yo.t0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015JQ\u0010#\u001a\u00020\"2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182&\u0010\u001f\u001a\"0\u001aR\u001a\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00010\u001cj\u0002`\u001b2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b#\u0010$Jg\u0010-\u001a\u00020\"2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001d2&\u0010\u001f\u001a\"0\u001aR\u001a\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00010\u001cj\u0002`\u001b2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J[\u00101\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182&\u0010\u001f\u001a\"0\u001aR\u001a\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00010\u001cj\u0002`\u001b2\u0006\u0010(\u001a\u00020'2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001e0/¢\u0006\u0004\b1\u00102J[\u00104\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u0002032&\u0010\u001f\u001a\"0\u001aR\u001a\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00010\u001cj\u0002`\u001b2\u0006\u0010(\u001a\u00020'2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001e0/¢\u0006\u0004\b4\u00105J[\u00107\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u0002062&\u0010\u001f\u001a\"0\u001aR\u001a\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00010\u001cj\u0002`\u001b2\u0006\u0010(\u001a\u00020'2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001e0/¢\u0006\u0004\b7\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006K"}, m29992d2 = {"Lyo/t0;", BuildConfig.FLAVOR, "Landroid/content/Context;", "applicationContext", "Lfq/n1;", "permissionRequestWorkflow", "Lvo/o$a;", "governmentIdAnalyzeWorkerFactory", "Lcp/a$b;", "governmentIdHintWorkerFactory", "Ljs/b$a;", "webRtcWorkerFactory", "Lsn/a0$a;", "cameraXControllerFactory", "Lun/c$a;", "camera2ControllerFactory", "Lir/b;", "navigationStateManager", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "trackingEventsLogger", "<init>", "(Landroid/content/Context;Lfq/n1;Lvo/o$a;Lcp/a$b;Ljs/b$a;Lsn/a0$a;Lun/c$a;Lir/b;Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;)V", "Lvo/d2$a;", "renderProps", "Lvo/j0$n;", "renderState", "Lln/k$a;", "Lcom/withpersona/sdk2/inquiry/governmentid/RenderContext;", "Lln/k;", "Lvo/j0;", "Lvo/d2$b;", "context", "Lks/a;", "webRtcManager", BuildConfig.FLAVOR, "G0", "(Lvo/d2$a;Lvo/j0$n;Lln/k$a;Lks/a;)V", "Lvo/f;", "captureConfig", "Lip/l;", "videoCaptureHelper", "Lsn/v;", "cameraProperties", "Lvo/n$b;", "capturedId", "T", "(Lvo/d2$a;Lvo/j0;Lln/k$a;Lvo/f;Lip/l;Lsn/v;Lvo/n$b;)V", "Lln/h;", "sink", "n0", "(Lvo/d2$a;Lvo/j0$n;Lln/k$a;Lip/l;Lln/h;)Ljava/lang/Object;", "Lvo/j0$d;", "Y", "(Lvo/d2$a;Lvo/j0$d;Lln/k$a;Lip/l;Lln/h;)Ljava/lang/Object;", "Lvo/j0$g;", "j0", "(Lvo/d2$a;Lvo/j0$g;Lln/k$a;Lip/l;Lln/h;)Ljava/lang/Object;", "a", "Landroid/content/Context;", "b", "Lfq/n1;", "c", "Lvo/o$a;", "d", "Lcp/a$b;", "e", "Ljs/b$a;", "f", "Lsn/a0$a;", "g", "Lun/c$a;", "h", "Lir/b;", "i", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13343t0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context applicationContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C5382n1 permissionRequestWorkflow;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final GovernmentIdAnalyzeWorker.a governmentIdAnalyzeWorkerFactory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final GovernmentIdHintWorker.b governmentIdHintWorkerFactory;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C6917b.a webRtcWorkerFactory;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C11008a0.a cameraXControllerFactory;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C11801c.a camera2ControllerFactory;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C6664b navigationStateManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final TrackingEventsLogger trackingEventsLogger;

    /* JADX INFO: renamed from: yo.t0$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.capture.CaptureRenderer$renderHolographicTorchDelay$1", m26366f = "CaptureRenderer.kt", m26367l = {454}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f48777t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ AbstractC12189j0.HolographicTorchDelay f48778u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ AbstractC7629k<C12161d2.a, AbstractC12189j0, C12161d2.b, Object>.a f48779v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(AbstractC12189j0.HolographicTorchDelay holographicTorchDelay, AbstractC7629k<? super C12161d2.a, AbstractC12189j0, ? extends C12161d2.b, ? extends Object>.a aVar, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f48778u = holographicTorchDelay;
            this.f48779v = aVar;
        }

        /* JADX INFO: renamed from: p */
        public static final Unit m50923p(AbstractC7636r.c cVar) {
            Object objM31587c = cVar.m31587c();
            AbstractC12189j0.HolographicTorchDelay holographicTorchDelay = objM31587c instanceof AbstractC12189j0.HolographicTorchDelay ? (AbstractC12189j0.HolographicTorchDelay) objM31587c : null;
            if (holographicTorchDelay == null) {
                return Unit.f28062a;
            }
            cVar.m31589e(AbstractC12189j0.HolographicTorchDelay.m47259H(holographicTorchDelay, null, null, null, 0, null, null, null, null, 0, null, false, 1023, null));
            return Unit.f28062a;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new a(this.f48778u, this.f48779v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f48777t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C7321a.Companion companion = C7321a.INSTANCE;
                long jM30699p = C7322b.m30699p(this.f48778u.getTorchDurationMs(), EnumC13960b.MILLISECONDS);
                this.f48777t = 1;
                if (C1061z0.m5965c(jM30699p, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            this.f48779v.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: yo.s0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C13343t0.a.m50923p((AbstractC7636r.c) obj2);
                }
            }, 1, null));
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: yo.t0$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.capture.CaptureRenderer$renderHolographicTorchDelay$2", m26366f = "CaptureRenderer.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f48780t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C12161d2.a f48782v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ AbstractC12189j0.HolographicTorchDelay f48783w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ AbstractC7629k<C12161d2.a, AbstractC12189j0, C12161d2.b, Object>.a f48784x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ C6636l f48785y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(C12161d2.a aVar, AbstractC12189j0.HolographicTorchDelay holographicTorchDelay, AbstractC7629k<? super C12161d2.a, AbstractC12189j0, ? extends C12161d2.b, ? extends Object>.a aVar2, C6636l c6636l, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f48782v = aVar;
            this.f48783w = holographicTorchDelay;
            this.f48784x = aVar2;
            this.f48785y = c6636l;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C13343t0.this.new b(this.f48782v, this.f48783w, this.f48784x, this.f48785y, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f48780t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C13343t0 c13343t0 = C13343t0.this;
            C12161d2.a aVar = this.f48782v;
            AbstractC12189j0.HolographicTorchDelay holographicTorchDelay = this.f48783w;
            c13343t0.m50918T(aVar, holographicTorchDelay, this.f48784x, holographicTorchDelay.getCaptureConfig(), this.f48785y, this.f48783w.getCameraProperties(), this.f48783w.getCapturedImage());
            return Unit.f28062a;
        }
    }

    public C13343t0(@NotNull Context applicationContext, @NotNull C5382n1 permissionRequestWorkflow, @NotNull GovernmentIdAnalyzeWorker.a governmentIdAnalyzeWorkerFactory, @NotNull GovernmentIdHintWorker.b governmentIdHintWorkerFactory, @NotNull C6917b.a webRtcWorkerFactory, @NotNull C11008a0.a cameraXControllerFactory, @NotNull C11801c.a camera2ControllerFactory, @NotNull C6664b navigationStateManager, @NotNull TrackingEventsLogger trackingEventsLogger) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(permissionRequestWorkflow, "permissionRequestWorkflow");
        Intrinsics.checkNotNullParameter(governmentIdAnalyzeWorkerFactory, "governmentIdAnalyzeWorkerFactory");
        Intrinsics.checkNotNullParameter(governmentIdHintWorkerFactory, "governmentIdHintWorkerFactory");
        Intrinsics.checkNotNullParameter(webRtcWorkerFactory, "webRtcWorkerFactory");
        Intrinsics.checkNotNullParameter(cameraXControllerFactory, "cameraXControllerFactory");
        Intrinsics.checkNotNullParameter(camera2ControllerFactory, "camera2ControllerFactory");
        Intrinsics.checkNotNullParameter(navigationStateManager, "navigationStateManager");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        this.applicationContext = applicationContext;
        this.permissionRequestWorkflow = permissionRequestWorkflow;
        this.governmentIdAnalyzeWorkerFactory = governmentIdAnalyzeWorkerFactory;
        this.governmentIdHintWorkerFactory = governmentIdHintWorkerFactory;
        this.webRtcWorkerFactory = webRtcWorkerFactory;
        this.cameraXControllerFactory = cameraXControllerFactory;
        this.camera2ControllerFactory = camera2ControllerFactory;
        this.navigationStateManager = navigationStateManager;
        this.trackingEventsLogger = trackingEventsLogger;
    }

    /* JADX INFO: renamed from: A0 */
    public static final Unit m50829A0(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(new C12161d2.b.c(new InternalErrorInfo.NoDiskSpaceErrorInfo(null, 1, null)));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: B0 */
    public static final Unit m50831B0(AbstractC12189j0.WaitForAutocapture waitForAutocapture, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        if (waitForAutocapture.getManualCapture() == InterfaceC12267y3.b.a.Hidden) {
            action.m31589e(AbstractC12189j0.WaitForAutocapture.m47304L(waitForAutocapture, null, null, null, InterfaceC12267y3.b.a.Enabled, null, 0, null, null, null, null, false, false, null, null, null, 32759, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: C0 */
    public static final AbstractC7636r m50833C0(final InterfaceC3433d interfaceC3433d) {
        return C7619b0.m31533c(null, new Function1() { // from class: yo.n
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13343t0.m50835D0(interfaceC3433d, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: D0 */
    public static final Unit m50835D0(InterfaceC3433d interfaceC3433d, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC12189j0.WaitForAutocapture waitForAutocapture = objM31587c instanceof AbstractC12189j0.WaitForAutocapture ? (AbstractC12189j0.WaitForAutocapture) objM31587c : null;
        if (waitForAutocapture == null) {
            return Unit.f28062a;
        }
        action.m31589e(AbstractC12189j0.WaitForAutocapture.m47304L(waitForAutocapture, null, null, null, null, null, 0, null, null, null, null, false, false, null, interfaceC3433d, null, 24575, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: E0 */
    public static final AbstractC7636r m50837E0(final AbstractC12189j0.WaitForAutocapture waitForAutocapture, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return C7619b0.m31533c(null, new Function1() { // from class: yo.o
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13343t0.m50839F0(waitForAutocapture, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: F0 */
    public static final Unit m50839F0(AbstractC12189j0.WaitForAutocapture waitForAutocapture, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        if (waitForAutocapture.getManualCapture() == InterfaceC12267y3.b.a.Hidden) {
            action.m31589e(AbstractC12189j0.WaitForAutocapture.m47304L(waitForAutocapture, null, null, null, InterfaceC12267y3.b.a.Enabled, null, 0, null, null, null, null, false, false, null, null, null, 32759, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: H0 */
    public static final AbstractC7636r m50842H0(final C13343t0 c13343t0, final InterfaceC7375a interfaceC7375a, final AbstractC12189j0.WaitForAutocapture waitForAutocapture, final C12161d2.a aVar, final AbstractC7629k.a aVar2, final C6917b.b it) throws CameraAccessException {
        Intrinsics.checkNotNullParameter(it, "it");
        final CameraChoices cameraChoicesM45672b = C11808f0.m45672b(c13343t0.applicationContext, EnumC11822m0.FRONT);
        if (it instanceof C6917b.b.C14119b) {
            return C7619b0.m31533c(null, new Function1() { // from class: yo.a0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C13343t0.m50844I0(interfaceC7375a, c13343t0, cameraChoicesM45672b, it, waitForAutocapture, aVar, aVar2, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if (it instanceof C6917b.b.Error) {
            return C7619b0.m31533c(null, new Function1() { // from class: yo.b0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C13343t0.m50856O0(aVar2, interfaceC7375a, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: I0 */
    public static final Unit m50844I0(final InterfaceC7375a interfaceC7375a, final C13343t0 c13343t0, CameraChoices cameraChoices, C6917b.b bVar, final AbstractC12189j0.WaitForAutocapture waitForAutocapture, final C12161d2.a aVar, final AbstractC7629k.a aVar2, AbstractC7636r.c action) {
        int i10;
        int i11;
        C11812h0 primaryChoice;
        C11812h0 primaryChoice2;
        C11812h0 primaryChoice3;
        Size size;
        C11812h0 primaryChoice4;
        Size size2;
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC12189j0.WaitForAutocapture waitForAutocapture2 = objM31587c instanceof AbstractC12189j0.WaitForAutocapture ? (AbstractC12189j0.WaitForAutocapture) objM31587c : null;
        if (waitForAutocapture2 != null && waitForAutocapture2.getWebRtcState() == EnumC6648x.Connecting) {
            return Unit.f28062a;
        }
        if (waitForAutocapture2 != null) {
            action.m31589e(AbstractC12189j0.WaitForAutocapture.m47304L(waitForAutocapture2, null, null, null, null, null, 0, null, EnumC6648x.Connecting, null, null, false, false, null, null, null, 32639, null));
        }
        if (interfaceC7375a != null) {
            interfaceC7375a.m30840b(c13343t0.webRtcWorkerFactory.getService());
        }
        if (interfaceC7375a != null) {
            interfaceC7375a.m30847i(c13343t0.applicationContext);
        }
        int height = 0;
        int width = (cameraChoices == null || (primaryChoice4 = cameraChoices.getPrimaryChoice()) == null || (size2 = primaryChoice4.getSize()) == null) ? 0 : size2.getWidth();
        if (cameraChoices != null && (primaryChoice3 = cameraChoices.getPrimaryChoice()) != null && (size = primaryChoice3.getSize()) != null) {
            height = size.getHeight();
        }
        if ((cameraChoices == null || (primaryChoice2 = cameraChoices.getPrimaryChoice()) == null || primaryChoice2.getRotation() != 90) && (cameraChoices == null || (primaryChoice = cameraChoices.getPrimaryChoice()) == null || primaryChoice.getRotation() != 270)) {
            i10 = height;
            i11 = width;
        } else {
            i11 = height;
            i10 = width;
        }
        if (interfaceC7375a != null) {
            C6917b.b.C14119b c14119b = (C6917b.b.C14119b) bVar;
            interfaceC7375a.m30844f(c14119b.getResult().getUsername(), c14119b.getResult().getCredential(), c14119b.getResult().getServerUrl(), waitForAutocapture.getWebRtcJwt(), i11, i10, aVar.getVideoCaptureConfig().getRecordAudio(), new Function0() { // from class: yo.f0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C13343t0.m50846J0(this.f48705a, aVar, waitForAutocapture);
                }
            }, new Function0() { // from class: yo.g0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C13343t0.m50848K0(aVar2, interfaceC7375a);
                }
            }, new Function0() { // from class: yo.i0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C13343t0.m50852M0(this.f48716a, aVar);
                }
            }, new Function1() { // from class: yo.j0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C13343t0.m50854N0(this.f48722a, (String) obj);
                }
            });
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: J0 */
    public static final Unit m50846J0(C13343t0 c13343t0, C12161d2.a aVar, AbstractC12189j0.WaitForAutocapture waitForAutocapture) {
        TrackingEventsLogger.logVideoStartEvent$default(c13343t0.trackingEventsLogger, aVar.getFromStep(), "Stream", null, false, 12, null);
        waitForAutocapture.m47313U().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: K0 */
    public static final Unit m50848K0(AbstractC7629k.a aVar, final InterfaceC7375a interfaceC7375a) {
        aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: yo.l0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13343t0.m50850L0(interfaceC7375a, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: L0 */
    public static final Unit m50850L0(InterfaceC7375a interfaceC7375a, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        interfaceC7375a.m30839a();
        action.m31589e(new AbstractC12189j0.RestartStep(null, null, null, null, 0, ((AbstractC12189j0) action.m31587c()).getCountryCode(), null, null, 223, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: M0 */
    public static final Unit m50852M0(C13343t0 c13343t0, C12161d2.a aVar) {
        TrackingEventsLogger.logWebRtcIceCompleteEvent$default(c13343t0.trackingEventsLogger, aVar.getFromStep(), null, false, 6, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: N0 */
    public static final Unit m50854N0(C13343t0 c13343t0, String step) {
        Intrinsics.checkNotNullParameter(step, "step");
        TrackingEventsLogger.logVideoStopRequestEvent$default(c13343t0.trackingEventsLogger, step, false, 2, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: O0 */
    public static final Unit m50856O0(AbstractC7629k.a aVar, final InterfaceC7375a interfaceC7375a, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC12189j0.WaitForAutocapture waitForAutocapture = objM31587c instanceof AbstractC12189j0.WaitForAutocapture ? (AbstractC12189j0.WaitForAutocapture) objM31587c : null;
        if (waitForAutocapture == null || waitForAutocapture.getWebRtcState() == EnumC6648x.Connecting) {
            return Unit.f28062a;
        }
        aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: yo.e0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13343t0.m50858P0(interfaceC7375a, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: P0 */
    public static final Unit m50858P0(InterfaceC7375a interfaceC7375a, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        if (interfaceC7375a != null) {
            interfaceC7375a.m30839a();
        }
        action.m31589e(new AbstractC12189j0.RestartStep(null, null, null, null, 0, ((AbstractC12189j0) action.m31587c()).getCountryCode(), null, null, 223, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: U */
    public static final Unit m50862U(AbstractC12189j0 abstractC12189j0, AbstractC12187i3.SideIdPart sideIdPart, InterfaceC12168f interfaceC12168f, C11060v c11060v, int i10, InterfaceC12208n.GovernmentIdImage governmentIdImage, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        if (action.m31587c().getClass() != abstractC12189j0.getClass()) {
            return Unit.f28062a;
        }
        action.m31589e(new AbstractC12189j0.HolographicTorchDelay(sideIdPart, abstractC12189j0.mo47209D(), abstractC12189j0.mo47208C(), abstractC12189j0.getPartIndex(), abstractC12189j0.getBackState(), abstractC12189j0.getCountryCode(), interfaceC12168f, c11060v, i10, governmentIdImage, false, Barcode.FORMAT_UPC_E, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: V */
    public static final Unit m50863V(AbstractC7629k.a aVar, final C6636l c6636l) {
        aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: yo.c0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13343t0.m50864W(c6636l, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: W */
    public static final Unit m50864W(C6636l c6636l, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC12189j0.WaitForAutocapture waitForAutocapture = objM31587c instanceof AbstractC12189j0.WaitForAutocapture ? (AbstractC12189j0.WaitForAutocapture) objM31587c : null;
        if (waitForAutocapture != null) {
            action.m31589e(AbstractC12189j0.WaitForAutocapture.m47304L(waitForAutocapture, null, null, null, null, null, 0, null, c6636l.m28062d() ? EnumC6648x.Connected : EnumC6648x.Disconnected, null, null, false, false, null, null, null, 32639, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: X */
    public static final Unit m50865X(AbstractC12189j0 abstractC12189j0, InterfaceC12168f interfaceC12168f, InterfaceC12208n.GovernmentIdImage governmentIdImage, AbstractC12189j0.WaitForAutocapture waitForAutocapture, C11060v c11060v, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        AbstractC12187i3 currentPart = abstractC12189j0.getCurrentPart();
        AbstractC12187i3.SideIdPart sideIdPart = currentPart instanceof AbstractC12187i3.SideIdPart ? (AbstractC12187i3.SideIdPart) currentPart : null;
        if (sideIdPart == null) {
            return Unit.f28062a;
        }
        action.m31589e(new AbstractC12189j0.ReviewCapturedImage(sideIdPart, ((AbstractC12189j0) action.m31587c()).mo47209D(), interfaceC12168f, governmentIdImage, ((AbstractC12189j0) action.m31587c()).mo47208C(), ((AbstractC12189j0) action.m31587c()).getPartIndex(), waitForAutocapture, c11060v, null, false, ((AbstractC12189j0) action.m31587c()).getCountryCode(), 768, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Z */
    public static final AbstractC7636r m50866Z(final InterfaceC3433d interfaceC3433d) {
        return C7619b0.m31533c(null, new Function1() { // from class: yo.p
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13343t0.m50868a0(interfaceC3433d, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: a0 */
    public static final Unit m50868a0(InterfaceC3433d interfaceC3433d, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC12189j0.CountdownToCapture countdownToCapture = objM31587c instanceof AbstractC12189j0.CountdownToCapture ? (AbstractC12189j0.CountdownToCapture) objM31587c : null;
        if (countdownToCapture == null) {
            return Unit.f28062a;
        }
        action.m31589e(AbstractC12189j0.CountdownToCapture.m47240H(countdownToCapture, null, null, null, null, null, 0, null, null, interfaceC3433d, 255, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: b0 */
    public static final Unit m50870b0(InterfaceC7626h interfaceC7626h) {
        interfaceC7626h.mo21498a(C12161d2.b.C14250b.f44462a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: c0 */
    public static final Unit m50872c0(AbstractC7629k.a aVar, C6636l c6636l) {
        C12152b3.m46862S(aVar, c6636l);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: d0 */
    public static final Unit m50874d0(AbstractC12189j0.CountdownToCapture countdownToCapture, C13343t0 c13343t0, C12161d2.a aVar, AbstractC7629k.a aVar2, C6636l c6636l, List absolutePaths, C11060v cameraProperties) {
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
        c13343t0.m50918T(aVar, countdownToCapture, aVar2, captureConfig, c6636l, cameraProperties, InterfaceC12208n.GovernmentIdImage.m47341f(idForReview, arrayList2, null, null, null, null, null, 62, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: e0 */
    public static final Unit m50876e0(final AbstractC7629k.a aVar, final AbstractC12189j0.CountdownToCapture countdownToCapture, final C12161d2.a aVar2, final C6636l c6636l, final Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: yo.y
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13343t0.m50878f0(countdownToCapture, aVar2, error, aVar, c6636l, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: f0 */
    public static final Unit m50878f0(AbstractC12189j0.CountdownToCapture countdownToCapture, C12161d2.a aVar, Throwable th2, final AbstractC7629k.a aVar2, final C6636l c6636l, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC12189j0.CountdownToCapture countdownToCapture2 = objM31587c instanceof AbstractC12189j0.CountdownToCapture ? (AbstractC12189j0.CountdownToCapture) objM31587c : null;
        if (countdownToCapture2 == null) {
            return Unit.f28062a;
        }
        action.m31589e(new AbstractC12189j0.WaitForAutocapture(countdownToCapture.getCurrentPart(), countdownToCapture.mo47209D(), countdownToCapture.getCaptureConfig(), C12152b3.m46858O((C12161d2.a) action.m31586b(), countdownToCapture.getCurrentPart().getSide()), countdownToCapture2.mo47208C(), countdownToCapture2.getPartIndex(), C12152b3.m46906x(action, false), EnumC6648x.Disconnected, aVar.getVideoCaptureConfig().getWebRtcJwt(), th2, false, false, countdownToCapture2.getCountryCode(), null, new Function0() { // from class: yo.d0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C13343t0.m50880g0(aVar2, c6636l);
            }
        }, 11264, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: g0 */
    public static final Unit m50880g0(AbstractC7629k.a aVar, final C6636l c6636l) {
        aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: yo.k0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13343t0.m50882h0(c6636l, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: h0 */
    public static final Unit m50882h0(C6636l c6636l, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC12189j0.WaitForAutocapture waitForAutocapture = objM31587c instanceof AbstractC12189j0.WaitForAutocapture ? (AbstractC12189j0.WaitForAutocapture) objM31587c : null;
        if (waitForAutocapture != null) {
            action.m31589e(AbstractC12189j0.WaitForAutocapture.m47304L(waitForAutocapture, null, null, null, null, null, 0, null, c6636l.m28062d() ? EnumC6648x.Connected : EnumC6648x.Disconnected, null, null, false, false, null, null, null, 32639, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: i0 */
    public static final Unit m50884i0(C13343t0 c13343t0, AbstractC7629k.a aVar, C12161d2.a aVar2, C6636l c6636l) {
        C12152b3.m46864U(c13343t0.applicationContext, aVar, aVar2, c6636l.m28061c(aVar2));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: k0 */
    public static final Unit m50887k0(InterfaceC7626h interfaceC7626h) {
        interfaceC7626h.mo21498a(C12161d2.b.C14250b.f44462a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: l0 */
    public static final Unit m50889l0(AbstractC7629k.a aVar, C6636l c6636l) {
        C12152b3.m46862S(aVar, c6636l);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: m0 */
    public static final Unit m50891m0(C13343t0 c13343t0, AbstractC7629k.a aVar, C12161d2.a aVar2) {
        C12152b3.m46864U(c13343t0.applicationContext, aVar, aVar2, true);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: o0 */
    public static final Unit m50894o0(AbstractC7629k.a aVar, AlertScreen.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: yo.m
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13343t0.m50896p0((AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: p0 */
    public static final Unit m50896p0(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        AbstractC12189j0 abstractC12189j0 = (AbstractC12189j0) action.m31587c();
        if (abstractC12189j0 instanceof AbstractC12189j0.WaitForAutocapture) {
            action.m31589e(AbstractC12189j0.WaitForAutocapture.m47304L((AbstractC12189j0.WaitForAutocapture) abstractC12189j0, null, null, null, null, null, 0, null, null, null, null, false, false, null, null, null, 32255, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: q0 */
    public static final Unit m50898q0(AbstractC12189j0.WaitForAutocapture waitForAutocapture, InterfaceC12168f interfaceC12168f, C13343t0 c13343t0, C12161d2.a aVar, AbstractC7629k.a aVar2, C6636l c6636l, List absolutePaths, C11060v cameraProperties) {
        Intrinsics.checkNotNullParameter(absolutePaths, "absolutePaths");
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        List list = absolutePaths;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new Frame((String) it.next(), null, 2, null));
        }
        c13343t0.m50918T(aVar, waitForAutocapture, aVar2, waitForAutocapture.getCaptureConfig(), c6636l, cameraProperties, new InterfaceC12208n.GovernmentIdImage(arrayList, C12152b3.m46879e0(waitForAutocapture.getCurrentPart().getSide()), C12173g.m47163b(interfaceC12168f), InterfaceC12208n.a.f44738b, null, null, 32, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: r0 */
    public static final Unit m50900r0(InterfaceC7626h interfaceC7626h) {
        interfaceC7626h.mo21498a(C12161d2.b.C14250b.f44462a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: s0 */
    public static final Unit m50902s0(AbstractC7629k.a aVar, C6636l c6636l) {
        C12152b3.m46862S(aVar, c6636l);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: t0 */
    public static final Unit m50904t0(AbstractC7629k.a aVar, final Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: yo.q
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13343t0.m50906u0(error, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: u0 */
    public static final Unit m50906u0(Throwable th2, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC12189j0.WaitForAutocapture waitForAutocapture = objM31587c instanceof AbstractC12189j0.WaitForAutocapture ? (AbstractC12189j0.WaitForAutocapture) objM31587c : null;
        if (waitForAutocapture == null) {
            return Unit.f28062a;
        }
        action.m31589e(AbstractC12189j0.WaitForAutocapture.m47304L(waitForAutocapture, null, null, null, InterfaceC12267y3.b.a.Enabled, null, 0, null, null, null, th2, false, false, null, null, null, 32247, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: v0 */
    public static final Unit m50908v0(C13343t0 c13343t0, final AbstractC12189j0.WaitForAutocapture waitForAutocapture, AbstractC7629k.a aVar) {
        TrackingEventsLogger.logGovernmentIdStateEvent$default(c13343t0.trackingEventsLogger, new GovernmentIdStateEventData(GovIdCaptureState.TAKING_PHOTO, GovIdCaptureMethod.MANUAL, C12152b3.m46877d0(waitForAutocapture.getCurrentPart().getSide()), null, 8, null), false, 2, null);
        aVar.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: yo.z
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13343t0.m50910w0(waitForAutocapture, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: w0 */
    public static final Unit m50910w0(AbstractC12189j0.WaitForAutocapture waitForAutocapture, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC12189j0.WaitForAutocapture.m47304L(waitForAutocapture, null, null, null, InterfaceC12267y3.b.a.Disabled, null, 0, null, null, null, null, false, false, null, null, null, 32759, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: x0 */
    public static final Unit m50912x0(C13343t0 c13343t0, AbstractC7629k.a aVar, C12161d2.a aVar2, C6636l c6636l) {
        C12152b3.m46864U(c13343t0.applicationContext, aVar, aVar2, c6636l.m28061c(aVar2));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: y0 */
    public static final AbstractC7636r m50914y0(final C13343t0 c13343t0, final AbstractC12189j0.WaitForAutocapture waitForAutocapture, final InterfaceC12168f interfaceC12168f, C13946n c13946n) {
        Object value = c13946n.getValue();
        Throwable thM52694e = C13946n.m52694e(value);
        if (thM52694e == null) {
            final InterfaceC12208n.GovernmentIdImage governmentIdImage = (InterfaceC12208n.GovernmentIdImage) value;
            return C7619b0.m31533c(null, new Function1() { // from class: yo.u
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C13343t0.m50916z0(this.f48786a, waitForAutocapture, interfaceC12168f, governmentIdImage, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        String message = thM52694e.getMessage();
        return (message == null || !StringsKt.m30482a0(message, "ENOSPC", false, 2, null)) ? C7619b0.m31533c(null, new Function1() { // from class: yo.x
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13343t0.m50831B0(waitForAutocapture, (AbstractC7636r.c) obj);
            }
        }, 1, null) : C7619b0.m31533c(null, new Function1() { // from class: yo.v
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13343t0.m50829A0((AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: z0 */
    public static final Unit m50916z0(C13343t0 c13343t0, AbstractC12189j0.WaitForAutocapture waitForAutocapture, InterfaceC12168f interfaceC12168f, InterfaceC12208n.GovernmentIdImage governmentIdImage, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        TrackingEventsLogger.logGovernmentIdStateEvent$default(c13343t0.trackingEventsLogger, new GovernmentIdStateEventData(GovIdCaptureState.TAKING_PHOTO, GovIdCaptureMethod.AUTO, C12152b3.m46877d0(waitForAutocapture.getCurrentPart().getSide()), null, 8, null), false, 2, null);
        Object objM31587c = action.m31587c();
        AbstractC12189j0.WaitForAutocapture waitForAutocapture2 = objM31587c instanceof AbstractC12189j0.WaitForAutocapture ? (AbstractC12189j0.WaitForAutocapture) objM31587c : null;
        if (waitForAutocapture2 == null) {
            return Unit.f28062a;
        }
        action.m31589e(new AbstractC12189j0.CountdownToCapture(waitForAutocapture.getCurrentPart(), ((AbstractC12189j0) action.m31587c()).mo47209D(), interfaceC12168f, governmentIdImage, waitForAutocapture2.mo47208C(), waitForAutocapture2.getPartIndex(), C12152b3.m46906x(action, false), waitForAutocapture2.getCountryCode(), waitForAutocapture2.getHint()));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: G0 */
    public final void m50917G0(final C12161d2.a renderProps, final AbstractC12189j0.WaitForAutocapture renderState, final AbstractC7629k<? super C12161d2.a, AbstractC12189j0, ? extends C12161d2.b, ? extends Object>.a context, final InterfaceC7375a webRtcManager) {
        C7641w.m31623l(context, this.webRtcWorkerFactory.m29023a(renderProps.getVideoCaptureConfig().getWebRtcJwt()), C7252d0.m30332k(C6917b.class), BuildConfig.FLAVOR, new Function1() { // from class: yo.k
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13343t0.m50842H0(this.f48723a, webRtcManager, renderState, renderProps, context, (C6917b.b) obj);
            }
        });
    }

    /* JADX INFO: renamed from: T */
    public final void m50918T(C12161d2.a renderProps, final AbstractC12189j0 renderState, final AbstractC7629k<? super C12161d2.a, AbstractC12189j0, ? extends C12161d2.b, ? extends Object>.a context, final InterfaceC12168f captureConfig, final C6636l videoCaptureHelper, final C11060v cameraProperties, final InterfaceC12208n.GovernmentIdImage capturedId) {
        boolean z10 = false;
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
        if (videoCaptureHelper.m28061c(renderProps) && iIntValue > 0 && renderState.mo47209D().isEmpty() && sideIdPart != null) {
            z10 = true;
        }
        if (!(renderState instanceof AbstractC12189j0.HolographicTorchDelay) && z10) {
            final int i10 = iIntValue;
            final AbstractC12187i3.SideIdPart sideIdPart2 = sideIdPart;
            context.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: yo.r
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C13343t0.m50862U(renderState, sideIdPart2, captureConfig, cameraProperties, i10, capturedId, (AbstractC7636r.c) obj);
                }
            }, 1, null));
            return;
        }
        boolean zM28061c = videoCaptureHelper.m28061c(renderProps);
        boolean shouldSkipReviewScreen = renderProps.getShouldSkipReviewScreen();
        if (idConfigM47164c != null && (zM28061c || shouldSkipReviewScreen)) {
            C12152b3.m46866W(renderState, context, renderProps, capturedId, idConfigM47164c, videoCaptureHelper, cameraProperties, (3584 & Barcode.FORMAT_ITF) != 0, (3584 & Barcode.FORMAT_QR_CODE) != 0 ? renderState.mo47208C() : null, (3584 & Barcode.FORMAT_UPC_A) != 0 ? renderState.getPartIndex() : 0, (3584 & Barcode.FORMAT_UPC_E) != 0 ? null : null, (3584 & Barcode.FORMAT_PDF417) != 0 ? renderState.getCountryCode() : null);
        } else {
            if (sideIdPart == null) {
                return;
            }
            final AbstractC12189j0.WaitForAutocapture waitForAutocapture = new AbstractC12189j0.WaitForAutocapture(sideIdPart, renderState.mo47209D(), captureConfig, C12152b3.m46858O(renderProps, sideIdPart.getSide()), renderState.mo47208C(), renderState.getPartIndex(), renderState.getBackState(), EnumC6648x.Disconnected, renderProps.getVideoCaptureConfig().getWebRtcJwt(), null, false, false, renderState.getCountryCode(), null, new Function0() { // from class: yo.s
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C13343t0.m50863V(context, videoCaptureHelper);
                }
            }, 11776, null);
            context.mo31523d().mo21498a(C7619b0.m31533c(null, new Function1() { // from class: yo.t
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C13343t0.m50865X(renderState, captureConfig, capturedId, waitForAutocapture, cameraProperties, (AbstractC7636r.c) obj);
                }
            }, 1, null));
        }
    }

    @NotNull
    /* JADX INFO: renamed from: Y */
    public final Object m50919Y(@NotNull final C12161d2.a renderProps, @NotNull final AbstractC12189j0.CountdownToCapture renderState, @NotNull final AbstractC7629k<? super C12161d2.a, AbstractC12189j0, ? extends C12161d2.b, ? extends Object>.a context, @NotNull final C6636l videoCaptureHelper, @NotNull final InterfaceC7626h<? super C12161d2.b> sink) {
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoCaptureHelper, "videoCaptureHelper");
        Intrinsics.checkNotNullParameter(sink, "sink");
        IdConfig.IdSideConfig idSideConfigM47165d = C12173g.m47165d(renderState.getCaptureConfig(), renderState.getCurrentPart().getSide());
        C7641w.m31623l(context, this.governmentIdHintWorkerFactory.mo18266a(renderState.getCurrentPart().getSide()), C7252d0.m30332k(GovernmentIdHintWorker.class), BuildConfig.FLAVOR, new Function1() { // from class: yo.h0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13343t0.m50866Z((InterfaceC3433d) obj);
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
        Function1 function1M46844A = C12152b3.m46844A(context, false, 1, null);
        EnumC13875a enumC13875aM28063e = videoCaptureHelper.m28063e(renderProps);
        String strM46861R = C12152b3.m46861R(renderProps.getStrings(), renderState.getHint());
        InterfaceC7375a webRtcManager = videoCaptureHelper.getWebRtcManager();
        return new AlertContainerScreen(C5415y1.m24789c(C12184i0.m47190f(renderProps, strM46854K, strM46853J, capturing, aVar, overlay, enumC3881eM47162a, side, c6663aM28161b, (1610874880 & Barcode.FORMAT_UPC_A) != 0 ? new Function2() { // from class: vo.d0
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C12184i0.m47192h((List) obj, (C11060v) obj2);
            }
        } : null, new Function0() { // from class: yo.m0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C13343t0.m50870b0(sink);
            }
        }, new Function0() { // from class: yo.n0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C13343t0.m50872c0(context, videoCaptureHelper);
            }
        }, true, listM43420a, renderState, partIndex, this.cameraXControllerFactory, this.camera2ControllerFactory, (262144 & 1610874880) != 0 ? new Function2() { // from class: vo.e0
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C12184i0.m47193i((List) obj, (C11060v) obj2);
            }
        } : new Function2() { // from class: yo.o0
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C13343t0.m50874d0(renderState, this, renderProps, context, videoCaptureHelper, (List) obj, (C11060v) obj2);
            }
        }, (524288 & 1610874880) != 0 ? new Function1() { // from class: vo.f0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12184i0.m47194j((Throwable) obj);
            }
        } : new Function1() { // from class: yo.p0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13343t0.m50876e0(context, renderState, renderProps, videoCaptureHelper, (Throwable) obj);
            }
        }, function1M46844A, (2097152 & 1610874880) != 0 ? EnumC13875a.None : enumC13875aM28063e, (4194304 & 1610874880) != 0, (8388608 & 1610874880) != 0 ? false : false, (16777216 & 1610874880) != 0 ? false : false, (33554432 & 1610874880) != 0 ? new Function2() { // from class: vo.g0
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C12184i0.m47195k((File) obj, (C11060v) obj2);
            }
        } : null, (67108864 & 1610874880) != 0 ? new Function0() { // from class: vo.h0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12184i0.m47196l();
            }
        } : null, new Function0() { // from class: yo.q0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C13343t0.m50884i0(this.f48748a, context, renderProps, videoCaptureHelper);
            }
        }, (268435456 & 1610874880) != 0 ? renderProps.getImageCaptureCount() : imageCaptureCount, (536870912 & 1610874880) != 0 ? null : strM46861R, (1073741824 & 1610874880) != 0 ? null : null, (1610874880 & Integer.MIN_VALUE) != 0 ? null : webRtcManager, (3 & 1) != 0 ? false : false, (3 & 2) != 0 ? EnumC7360l.SLIDE_IN : null)), null, 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: j0 */
    public final Object m50920j0(@NotNull C12161d2.a renderProps, @NotNull AbstractC12189j0.HolographicTorchDelay renderState, @NotNull final AbstractC7629k<? super C12161d2.a, AbstractC12189j0, ? extends C12161d2.b, ? extends Object>.a context, @NotNull final C6636l videoCaptureHelper, @NotNull final InterfaceC7626h<? super C12161d2.b> sink) {
        final C13343t0 c13343t0;
        final C12161d2.a renderProps2 = renderProps;
        Intrinsics.checkNotNullParameter(renderProps2, "renderProps");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoCaptureHelper, "videoCaptureHelper");
        Intrinsics.checkNotNullParameter(sink, "sink");
        context.mo31521b("holographic_torch_delay", new a(renderState, context, null));
        if (renderState.getHolographicTorchEnabled()) {
            c13343t0 = this;
        } else {
            b bVar = new b(renderProps2, renderState, context, videoCaptureHelper, null);
            c13343t0 = this;
            renderProps2 = renderProps2;
            context.mo31521b("holographic_torch_complete", bVar);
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
        C6663a c6663aM28161b = c13343t0.navigationStateManager.m28161b();
        List listM30215k = C7220p.m30215k();
        int partIndex = renderState.getPartIndex();
        Function1 function1M46844A = C12152b3.m46844A(context, false, 1, null);
        EnumC13875a enumC13875aM28063e = videoCaptureHelper.m28063e(renderProps2);
        InterfaceC7375a webRtcManager = videoCaptureHelper.getWebRtcManager();
        return new AlertContainerScreen(C5415y1.m24789c(C12184i0.m47190f(renderProps2, strM46854K, strM46853J, capturing, aVar, overlay, enumC3881eM47162a, side, c6663aM28161b, (1610874880 & Barcode.FORMAT_UPC_A) != 0 ? new Function2() { // from class: vo.d0
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C12184i0.m47192h((List) obj, (C11060v) obj2);
            }
        } : null, new Function0() { // from class: yo.a
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C13343t0.m50887k0(sink);
            }
        }, new Function0() { // from class: yo.l
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C13343t0.m50889l0(context, videoCaptureHelper);
            }
        }, false, listM30215k, renderState, partIndex, c13343t0.cameraXControllerFactory, c13343t0.camera2ControllerFactory, (262144 & 1610874880) != 0 ? new Function2() { // from class: vo.e0
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C12184i0.m47193i((List) obj, (C11060v) obj2);
            }
        } : null, (524288 & 1610874880) != 0 ? new Function1() { // from class: vo.f0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12184i0.m47194j((Throwable) obj);
            }
        } : null, function1M46844A, (2097152 & 1610874880) != 0 ? EnumC13875a.None : enumC13875aM28063e, (4194304 & 1610874880) != 0, (8388608 & 1610874880) != 0 ? false : false, (16777216 & 1610874880) != 0 ? false : false, (33554432 & 1610874880) != 0 ? new Function2() { // from class: vo.g0
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C12184i0.m47195k((File) obj, (C11060v) obj2);
            }
        } : null, (67108864 & 1610874880) != 0 ? new Function0() { // from class: vo.h0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12184i0.m47196l();
            }
        } : null, new Function0() { // from class: yo.w
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C13343t0.m50891m0(this.f48799a, context, renderProps2);
            }
        }, (268435456 & 1610874880) != 0 ? renderProps2.getImageCaptureCount() : 0, (536870912 & 1610874880) != 0 ? null : null, (1073741824 & 1610874880) != 0 ? null : null, (1610874880 & Integer.MIN_VALUE) != 0 ? null : webRtcManager, (3 & 1) != 0 ? false : renderState.getHolographicTorchEnabled(), (3 & 2) != 0 ? EnumC7360l.SLIDE_IN : null)), null, 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: n0 */
    public final Object m50921n0(@NotNull final C12161d2.a renderProps, @NotNull final AbstractC12189j0.WaitForAutocapture renderState, @NotNull final AbstractC7629k<? super C12161d2.a, AbstractC12189j0, ? extends C12161d2.b, ? extends Object>.a context, @NotNull final C6636l videoCaptureHelper, @NotNull final InterfaceC7626h<? super C12161d2.b> sink) {
        C6636l c6636l;
        C3438c<Object, Object> c3438cM24789c;
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoCaptureHelper, "videoCaptureHelper");
        Intrinsics.checkNotNullParameter(sink, "sink");
        final InterfaceC12168f captureConfig = renderState.getCaptureConfig();
        IdConfig.IdSideConfig idSideConfigM47165d = C12173g.m47165d(captureConfig, renderState.getCurrentPart().getSide());
        String strM47163b = C12173g.m47163b(captureConfig);
        boolean z10 = captureConfig instanceof InterfaceC12168f.AutoClassifyConfig;
        C7641w.m31623l(context, this.governmentIdAnalyzeWorkerFactory.mo47355a(renderState.getCurrentPart().getSide(), strM47163b), C7252d0.m30332k(GovernmentIdAnalyzeWorker.class), BuildConfig.FLAVOR, new Function1() { // from class: yo.r0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13343t0.m50914y0(this.f48758a, renderState, captureConfig, (C13946n) obj);
            }
        });
        C7641w.m31623l(context, this.governmentIdHintWorkerFactory.mo18266a(renderState.getCurrentPart().getSide()), C7252d0.m30332k(GovernmentIdHintWorker.class), BuildConfig.FLAVOR, new Function1() { // from class: yo.b
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13343t0.m50833C0((InterfaceC3433d) obj);
            }
        });
        EnumC13875a enumC13875aM28063e = videoCaptureHelper.m28063e(renderProps);
        EnumC13875a enumC13875a = EnumC13875a.Stream;
        boolean z11 = enumC13875aM28063e == enumC13875a && !videoCaptureHelper.m28062d();
        if (idSideConfigM47165d.getManualCaptureConfig().getIsEnabled() && !z11) {
            C7641w.m31623l(context, InterfaceC7633o.Companion.m31577b(InterfaceC7633o.INSTANCE, C7285d.m30409d(idSideConfigM47165d.getManualCaptureConfig().getDelayMs(), 0L), null, 2, null), C7252d0.m30333l(InterfaceC7633o.class, KTypeProjection.INSTANCE.m30425a(C7252d0.m30332k(Unit.class))), idSideConfigM47165d.getSideKey(), new Function1() { // from class: yo.c
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C13343t0.m50837E0(renderState, (Unit) obj);
                }
            });
        }
        ArrayList arrayList = new ArrayList();
        if (renderState.getError() != null) {
            Map mapM30113g = C7209j0.m30113g(C13951s.m52708a(AlertScreen.a.POSITIVE, this.applicationContext.getString(R.string.ok)));
            String string = this.applicationContext.getString(C6910g.f27272n);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            arrayList.add(new AlertScreen(mapM30113g, string, null, false, new Function1() { // from class: yo.d
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C13343t0.m50894o0(context, (AlertScreen.b) obj);
                }
            }, 12, null));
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
        Function1 function1M46844A = C12152b3.m46844A(context, false, 1, null);
        EnumC13875a enumC13875aM28063e2 = videoCaptureHelper.m28063e(renderProps);
        String strM46861R = C12152b3.m46861R(renderProps.getStrings(), renderState.getHint());
        InterfaceC13884i interfaceC13884iM46855L = C12152b3.m46855L(renderProps, renderState.getCurrentPart().getSide());
        InterfaceC7375a webRtcManager = videoCaptureHelper.getWebRtcManager();
        InterfaceC12267y3.b bVarM47190f = C12184i0.m47190f(renderProps, strM46854K, strM46853J, strM46859P, manualCapture, overlay, enumC3881eM47162a, side, c6663aM28161b, (1610874880 & Barcode.FORMAT_UPC_A) != 0 ? new Function2() { // from class: vo.d0
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C12184i0.m47192h((List) obj, (C11060v) obj2);
            }
        } : new Function2() { // from class: yo.e
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C13343t0.m50898q0(renderState, captureConfig, this, renderProps, context, videoCaptureHelper, (List) obj, (C11060v) obj2);
            }
        }, new Function0() { // from class: yo.f
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C13343t0.m50900r0(sink);
            }
        }, new Function0() { // from class: yo.g
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C13343t0.m50902s0(context, videoCaptureHelper);
            }
        }, false, listM43420a, renderState, partIndex, this.cameraXControllerFactory, this.camera2ControllerFactory, (262144 & 1610874880) != 0 ? new Function2() { // from class: vo.e0
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C12184i0.m47193i((List) obj, (C11060v) obj2);
            }
        } : null, (524288 & 1610874880) != 0 ? new Function1() { // from class: vo.f0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12184i0.m47194j((Throwable) obj);
            }
        } : new Function1() { // from class: yo.h
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13343t0.m50904t0(context, (Throwable) obj);
            }
        }, function1M46844A, (2097152 & 1610874880) != 0 ? EnumC13875a.None : enumC13875aM28063e2, (4194304 & 1610874880) != 0, (8388608 & 1610874880) != 0 ? false : false, (16777216 & 1610874880) != 0 ? false : false, (33554432 & 1610874880) != 0 ? new Function2() { // from class: vo.g0
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C12184i0.m47195k((File) obj, (C11060v) obj2);
            }
        } : null, (67108864 & 1610874880) != 0 ? new Function0() { // from class: vo.h0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12184i0.m47196l();
            }
        } : new Function0() { // from class: yo.i
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C13343t0.m50908v0(this.f48713a, renderState, context);
            }
        }, new Function0() { // from class: yo.j
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C13343t0.m50912x0(this.f48718a, context, renderProps, videoCaptureHelper);
            }
        }, (268435456 & 1610874880) != 0 ? renderProps.getImageCaptureCount() : 0, (536870912 & 1610874880) != 0 ? null : strM46861R, (1073741824 & 1610874880) != 0 ? null : interfaceC13884iM46855L, (1610874880 & Integer.MIN_VALUE) != 0 ? null : webRtcManager, (3 & 1) != 0 ? false : false, (3 & 2) != 0 ? EnumC7360l.SLIDE_IN : null);
        if (renderState.getCheckCameraPermissions()) {
            c3438cM24789c = C12152b3.m46889j0(bVarM47190f, this.applicationContext, context, renderProps, true, this.permissionRequestWorkflow);
        } else {
            if (renderState.getCheckAudioPermissions()) {
                c6636l = videoCaptureHelper;
                if (c6636l.m28061c(renderProps) && C12928g.m49501f(this.applicationContext) && renderProps.getVideoCaptureConfig().getRecordAudio()) {
                    c3438cM24789c = C12152b3.m46881f0(bVarM47190f, this.applicationContext, context, renderProps, true, this.permissionRequestWorkflow);
                }
            } else {
                c6636l = videoCaptureHelper;
            }
            if (c6636l.m28063e(renderProps) == enumC13875a && renderState.getWebRtcState() == EnumC6648x.Disconnected) {
                m50917G0(renderProps, renderState, context, c6636l.getWebRtcManager());
                c3438cM24789c = C5415y1.m24789c(bVarM47190f);
            } else {
                c3438cM24789c = C5415y1.m24789c(bVarM47190f);
            }
        }
        return new AlertContainerScreen(c3438cM24789c, arrayList);
    }
}
