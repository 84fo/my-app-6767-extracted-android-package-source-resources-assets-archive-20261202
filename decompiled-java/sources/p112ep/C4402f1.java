package p112ep;

import android.content.Context;
import androidx.p637lifecycle.C0703l0;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.governmentid.network.AutoClassifyWorker;
import com.withpersona.sdk2.inquiry.network.core.GenericFileUploadErrorResponse;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import com.withpersona.sdk2.inquiry.network.dto.government_id.CaptureOptionNativeMobile;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.RemoteImage;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import com.withpersona.sdk2.inquiry.tracking.model.GovIdCaptureButtonType;
import com.withpersona.sdk2.inquiry.tracking.model.GovIdCaptureState;
import com.withpersona.sdk2.inquiry.tracking.model.GovernmentIdButtonEventData;
import com.withpersona.sdk2.inquiry.tracking.model.GovernmentIdStateEventData;
import eu.InterfaceC4681b;
import gr.C5995b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import ir.C6663a;
import ir.C6664b;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kr.EnumC7360l;
import ls.AbstractC7683d;
import ls.InterfaceC7687h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.C0997k;
import p019av.InterfaceC1021p0;
import p081dp.C3882f;
import p081dp.EnumC3881e;
import p083dr.AbstractC3894i;
import p083dr.C3888c;
import p083dr.InterfaceC3893h;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3922i;
import p136fp.C5301i;
import p136fp.C5306j1;
import p136fp.C5313m0;
import p136fp.C5331v0;
import p140fu.C5447c;
import p201ip.C6636l;
import p201ip.EnumC6648x;
import p226jq.C6910g;
import p265l6.InterfaceC7468s;
import p277ln.InterfaceC7626h;
import p346or.C9766b;
import p346or.C9768d;
import p509vo.AbstractC12187i3;
import p509vo.AbstractC12189j0;
import p509vo.C12152b3;
import p509vo.C12161d2;
import p509vo.C12173g;
import p509vo.C12188j;
import p509vo.C12222p3;
import p509vo.EnabledIdClass;
import p509vo.EnumC12183i;
import p509vo.Frame;
import p509vo.IdConfig;
import p509vo.InterfaceC12168f;
import p509vo.InterfaceC12208n;
import p509vo.InterfaceC12267y3;
import p571xq.C12928g;
import p575xu.InterfaceC12969c;
import p599yn.InterfaceC13301a;
import p634zt.C13933d;
import p634zt.C13944l;
import p634zt.C13947o;
import p634zt.InterfaceC13929b;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7245a;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.InterfaceC7259h;
import p638kotlin.jvm.internal.Intrinsics;
import sn.C11042m;
import sn.C11060v;

/* JADX INFO: renamed from: ep.f1 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001:\u0001fB\u0097\u0001\b\u0007\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\b\b\u0001\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J \u0010,\u001a\u00020+2\u0006\u0010)\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u0003H\u0082@¢\u0006\u0004\b,\u0010-J\u001f\u0010.\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u0003H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020+H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020+H\u0002¢\u0006\u0004\b2\u00101J\u001b\u00104\u001a\u000203*\u00020\u00032\u0006\u0010)\u001a\u00020\u0002H\u0002¢\u0006\u0004\b4\u00105J\u0015\u00107\u001a\u00020\u00032\u0006\u00106\u001a\u00020\u0002¢\u0006\u0004\b7\u00108J\u001d\u0010=\u001a\u00020+2\u0006\u0010:\u001a\u0002092\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020+¢\u0006\u0004\b?\u00101R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010a\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R \u0010e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0003\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010d¨\u0006g"}, m29992d2 = {"Lep/f1;", "Lls/d;", "Lvo/d2$a;", "Lvo/j0;", "Lvo/d2$b;", "Lvo/y3;", "initialProps", "Landroidx/lifecycle/l0;", "savedStateHandle", "Landroid/content/Context;", "applicationContext", "Ll6/s;", "imageLoader", "Ldp/f$a;", "submitVerificationWorkerFactory", "Lvo/j;", "documentSelectWorker", "Lfp/v0;", "localVideoCaptureRenderer", "Lfp/j1;", "webRtcRenderer", "Lfp/m0;", "captureRenderer", "Lcom/withpersona/sdk2/inquiry/governmentid/network/AutoClassifyWorker$b;", "autoClassifyWorkerFactory", "Lfp/i;", "autoClassificationRenderer", "Lyn/a;", "cameraStatsManager", "Lir/b;", "navigationStateManager", "Ldr/c;", "externalEventLogger", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "trackingEventsLogger", "Lgr/b;", "themeManager", "Lav/p0;", "coroutineScope", "<init>", "(Lvo/d2$a;Landroidx/lifecycle/l0;Landroid/content/Context;Ll6/s;Ldp/f$a;Lvo/j;Lfp/v0;Lfp/j1;Lfp/m0;Lcom/withpersona/sdk2/inquiry/governmentid/network/AutoClassifyWorker$b;Lfp/i;Lyn/a;Lir/b;Ldr/c;Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;Lgr/b;Lav/p0;)V", "renderProps", "renderState", BuildConfig.FLAVOR, "d0", "(Lvo/d2$a;Lvo/j0;Leu/b;)Ljava/lang/Object;", "g0", "(Lvo/d2$a;Lvo/j0;)Lvo/y3;", "c0", "()V", "Z", BuildConfig.FLAVOR, "V0", "(Lvo/j0;Lvo/d2$a;)Z", "props", "a0", "(Lvo/d2$a;)Lvo/j0;", "Ljava/io/File;", "file", "Lsn/v;", "cameraProperties", "f0", "(Ljava/io/File;Lsn/v;)V", "e0", "e", "Landroidx/lifecycle/l0;", "f", "Landroid/content/Context;", "g", "Ll6/s;", "h", "Ldp/f$a;", "i", "Lvo/j;", "j", "Lfp/v0;", "k", "Lfp/j1;", "l", "Lfp/m0;", "m", "Lcom/withpersona/sdk2/inquiry/governmentid/network/AutoClassifyWorker$b;", "n", "Lfp/i;", "o", "Lyn/a;", "p", "Lir/b;", "q", "Ldr/c;", "r", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "s", "Lgr/b;", "Lip/l;", "t", "Lip/l;", "videoCaptureHelper", "Lxu/c;", "u", "Lxu/c;", "previousStateClass", "c", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4402f1 extends AbstractC7683d<C12161d2.a, AbstractC12189j0, C12161d2.b, InterfaceC12267y3> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C0703l0 savedStateHandle;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Context applicationContext;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7468s imageLoader;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C3882f.a submitVerificationWorkerFactory;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C12188j documentSelectWorker;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C5331v0 localVideoCaptureRenderer;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C5306j1 webRtcRenderer;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C5313m0 captureRenderer;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final AutoClassifyWorker.C3220b autoClassifyWorkerFactory;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final C5301i autoClassificationRenderer;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13301a cameraStatsManager;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final C6664b navigationStateManager;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final C3888c externalEventLogger;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final TrackingEventsLogger trackingEventsLogger;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final C5995b themeManager;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final C6636l videoCaptureHelper;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @Nullable
    public InterfaceC12969c<? extends AbstractC12189j0> previousStateClass;

    /* JADX INFO: renamed from: ep.f1$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.persona_workflow.GovernmentIdStepStateManager$1$1", m26366f = "GovernmentIdStepStateManager.kt", m26367l = {119}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f17915t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ AbstractC12189j0 f17917v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC12189j0 abstractC12189j0, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f17917v = abstractC12189j0;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C4402f1.this.new a(this.f17917v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f17915t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C4402f1 c4402f1 = C4402f1.this;
                C12161d2.a value = c4402f1.m31740b().getValue();
                AbstractC12189j0 abstractC12189j0 = this.f17917v;
                this.f17915t = 1;
                if (c4402f1.m21490d0(value, abstractC12189j0, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: ep.f1$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.persona_workflow.GovernmentIdStepStateManager$2", m26366f = "GovernmentIdStepStateManager.kt", m26367l = {123}, m26368m = "invokeSuspend")
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f17918t;

        /* JADX INFO: renamed from: ep.f1$b$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C4402f1 f17920a;

            public a(C4402f1 c4402f1) {
                this.f17920a = c4402f1;
            }

            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(C12161d2.a aVar, InterfaceC4681b<? super Unit> interfaceC4681b) {
                Object objM21490d0;
                C4402f1 c4402f1 = this.f17920a;
                AbstractC12189j0 abstractC12189j0 = (AbstractC12189j0) c4402f1.m31742d().m31756i();
                return (abstractC12189j0 != null && (objM21490d0 = c4402f1.m21490d0(aVar, abstractC12189j0, interfaceC4681b)) == C5447c.m24843e()) ? objM21490d0 : Unit.f28062a;
            }
        }

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C4402f1.this.new b(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f17918t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3911c0<C12161d2.a> interfaceC3911c0M31740b = C4402f1.this.m31740b();
                a aVar = new a(C4402f1.this);
                this.f17918t = 1;
                if (interfaceC3911c0M31740b.collect(aVar, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            throw new C13933d();
        }
    }

    /* JADX INFO: renamed from: ep.f1$c */
    @Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, m29992d2 = {"Lep/f1$c;", BuildConfig.FLAVOR, "Lvo/d2$a;", "initialProps", "Landroidx/lifecycle/l0;", "savedStateHandle", "Lep/f1;", "a", "(Lvo/d2$a;Landroidx/lifecycle/l0;)Lep/f1;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface c {
        @NotNull
        /* JADX INFO: renamed from: a */
        C4402f1 mo21495a(@NotNull C12161d2.a initialProps, @NotNull C0703l0 savedStateHandle);
    }

    /* JADX INFO: renamed from: ep.f1$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17921a;

        static {
            int[] iArr = new int[IdConfig.e.values().length];
            try {
                iArr[IdConfig.e.Front.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IdConfig.e.Back.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IdConfig.e.FrontOrBack.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IdConfig.e.BarcodePdf417.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[IdConfig.e.PassportSignature.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f17921a = iArr;
        }
    }

    /* JADX INFO: renamed from: ep.f1$e */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.persona_workflow.GovernmentIdStepStateManager$handleState$2", m26366f = "GovernmentIdStepStateManager.kt", m26367l = {223}, m26368m = "invokeSuspend")
    public static final class e extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f17922t;

        public e(InterfaceC4681b<? super e> interfaceC4681b) {
            super(1, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C4402f1.this.new e(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f17922t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C11042m c11042m = C11042m.f40865a;
                Context context = C4402f1.this.applicationContext;
                this.f17922t = 1;
                if (c11042m.m43493b(context, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            C4402f1.this.videoCaptureHelper.m28059a();
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((e) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: ep.f1$f */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.persona_workflow.GovernmentIdStepStateManager$handleState$3", m26366f = "GovernmentIdStepStateManager.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class f extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f17924t;

        public f(InterfaceC4681b<? super f> interfaceC4681b) {
            super(1, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C4402f1.this.new f(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f17924t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C4402f1.this.m31743e(new C12161d2.b.c(new InternalErrorInfo.WebRtcIntegrationErrorInfo("WebRTC is listed as the preferred or only capture method, but it has not been configured for this project.")));
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((f) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: ep.f1$g */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.persona_workflow.GovernmentIdStepStateManager$handleState$4", m26366f = "GovernmentIdStepStateManager.kt", m26367l = {241}, m26368m = "invokeSuspend")
    public static final class g extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f17926t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ InterfaceC12267y3 f17928v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC12267y3 interfaceC12267y3, InterfaceC4681b<? super g> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f17928v = interfaceC12267y3;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C4402f1.this.new g(this.f17928v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((g) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f17926t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3911c0<InterfaceC12267y3> interfaceC3911c0M31741c = C4402f1.this.m31741c();
                InterfaceC12267y3 interfaceC12267y3 = this.f17928v;
                this.f17926t = 1;
                if (interfaceC3911c0M31741c.emit(interfaceC12267y3, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: ep.f1$h */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class h implements InterfaceC7626h, InterfaceC7259h {
        public h() {
        }

        @Override // p638kotlin.jvm.internal.InterfaceC7259h
        /* JADX INFO: renamed from: b */
        public final InterfaceC13929b<?> mo295b() {
            return new C7265k(1, C4402f1.this, C4402f1.class, "setOutput", "setOutput(Ljava/lang/Object;)V", 0);
        }

        @Override // p277ln.InterfaceC7626h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void mo21498a(C12161d2.b p8) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            C4402f1.this.m31743e(p8);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC7626h) && (obj instanceof InterfaceC7259h)) {
                return Intrinsics.m30301c(mo295b(), ((InterfaceC7259h) obj).mo295b());
            }
            return false;
        }

        public final int hashCode() {
            return mo295b().hashCode();
        }
    }

    /* JADX INFO: renamed from: ep.f1$i */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class i implements InterfaceC7626h, InterfaceC7259h {
        public i() {
        }

        @Override // p638kotlin.jvm.internal.InterfaceC7259h
        /* JADX INFO: renamed from: b */
        public final InterfaceC13929b<?> mo295b() {
            return new C7265k(1, C4402f1.this, C4402f1.class, "setOutput", "setOutput(Ljava/lang/Object;)V", 0);
        }

        @Override // p277ln.InterfaceC7626h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void mo21498a(C12161d2.b p8) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            C4402f1.this.m31743e(p8);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC7626h) && (obj instanceof InterfaceC7259h)) {
                return Intrinsics.m30301c(mo295b(), ((InterfaceC7259h) obj).mo295b());
            }
            return false;
        }

        public final int hashCode() {
            return mo295b().hashCode();
        }
    }

    /* JADX INFO: renamed from: ep.f1$j */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class j extends C7265k implements Function1<C12161d2.b, Unit> {
        public j(Object obj) {
            super(1, obj, C4402f1.class, "setOutput", "setOutput(Ljava/lang/Object;)V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m21501d(C12161d2.b p8) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            ((C4402f1) this.receiver).m31743e(p8);
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C12161d2.b bVar) {
            m21501d(bVar);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: ep.f1$k */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.persona_workflow.GovernmentIdStepStateManager$renderScreen$1", m26366f = "GovernmentIdStepStateManager.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class k extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f17931t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ C12161d2.a f17932u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ AbstractC12189j0 f17933v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C4402f1 f17934w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(C12161d2.a aVar, AbstractC12189j0 abstractC12189j0, C4402f1 c4402f1, InterfaceC4681b<? super k> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f17932u = aVar;
            this.f17933v = abstractC12189j0;
            this.f17934w = c4402f1;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return new k(this.f17932u, this.f17933v, this.f17934w, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f17931t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            if (this.f17932u.m47035o().size() == 1) {
                AbstractC12189j0 abstractC12189j0 = this.f17933v;
                C4402f1 c4402f1 = this.f17934w;
                C12161d2.a aVar = this.f17932u;
                C4402f1.m21439T0(abstractC12189j0, c4402f1, aVar, (IdConfig) CollectionsKt.m30033d0(aVar.m47035o()), false);
            }
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((k) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: ep.f1$l */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class l extends C7265k implements Function1<C12161d2.b, Unit> {
        public l(Object obj) {
            super(1, obj, C4402f1.class, "setOutput", "setOutput(Ljava/lang/Object;)V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m21503d(C12161d2.b p8) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            ((C4402f1) this.receiver).m31743e(p8);
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C12161d2.b bVar) {
            m21503d(bVar);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: ep.f1$m */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class m extends C7245a implements Function1<IdConfig, Unit> {

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ AbstractC12189j0 f17935h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C4402f1 f17936i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C12161d2.a f17937j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(AbstractC12189j0 abstractC12189j0, C4402f1 c4402f1, C12161d2.a aVar) {
            super(1, Intrinsics.C7244a.class, "selectIdClass", "renderScreen$selectIdClass(Lcom/withpersona/sdk2/inquiry/governmentid/GovernmentIdState;Lcom/withpersona/sdk2/inquiry/governmentid/persona_workflow/GovernmentIdStepStateManager;Lcom/withpersona/sdk2/inquiry/governmentid/GovernmentIdWorkflow$Input;Lcom/withpersona/sdk2/inquiry/governmentid/IdConfig;Z)V", 0);
            this.f17935h = abstractC12189j0;
            this.f17936i = c4402f1;
            this.f17937j = aVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m21504a(IdConfig p8) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            C4402f1.m21441U0(this.f17935h, this.f17936i, this.f17937j, p8, false, 16, null);
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IdConfig idConfig) {
            m21504a(idConfig);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: ep.f1$n */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.persona_workflow.GovernmentIdStepStateManager$renderScreen$42", m26366f = "GovernmentIdStepStateManager.kt", m26367l = {899}, m26368m = "invokeSuspend")
    public static final class n extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f17938t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ AbstractC12189j0 f17940v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(AbstractC12189j0 abstractC12189j0, InterfaceC4681b<? super n> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f17940v = abstractC12189j0;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C4402f1.this.new n(this.f17940v, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f17938t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C11042m c11042m = C11042m.f40865a;
                Context context = C4402f1.this.applicationContext;
                this.f17938t = 1;
                if (c11042m.m43493b(context, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            C4402f1.this.videoCaptureHelper.m28059a();
            C4402f1.this.m31742d().m31762p(this.f17940v);
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((n) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4402f1(@NotNull C12161d2.a initialProps, @NotNull C0703l0 savedStateHandle, @NotNull Context applicationContext, @NotNull InterfaceC7468s imageLoader, @NotNull C3882f.a submitVerificationWorkerFactory, @NotNull C12188j documentSelectWorker, @NotNull C5331v0 localVideoCaptureRenderer, @NotNull C5306j1 webRtcRenderer, @NotNull C5313m0 captureRenderer, @NotNull AutoClassifyWorker.C3220b autoClassifyWorkerFactory, @NotNull C5301i autoClassificationRenderer, @NotNull InterfaceC13301a cameraStatsManager, @NotNull C6664b navigationStateManager, @NotNull C3888c externalEventLogger, @NotNull TrackingEventsLogger trackingEventsLogger, @NotNull C5995b themeManager, @NotNull final InterfaceC1021p0 coroutineScope) {
        super(initialProps, savedStateHandle, coroutineScope);
        Intrinsics.checkNotNullParameter(initialProps, "initialProps");
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        Intrinsics.checkNotNullParameter(submitVerificationWorkerFactory, "submitVerificationWorkerFactory");
        Intrinsics.checkNotNullParameter(documentSelectWorker, "documentSelectWorker");
        Intrinsics.checkNotNullParameter(localVideoCaptureRenderer, "localVideoCaptureRenderer");
        Intrinsics.checkNotNullParameter(webRtcRenderer, "webRtcRenderer");
        Intrinsics.checkNotNullParameter(captureRenderer, "captureRenderer");
        Intrinsics.checkNotNullParameter(autoClassifyWorkerFactory, "autoClassifyWorkerFactory");
        Intrinsics.checkNotNullParameter(autoClassificationRenderer, "autoClassificationRenderer");
        Intrinsics.checkNotNullParameter(cameraStatsManager, "cameraStatsManager");
        Intrinsics.checkNotNullParameter(navigationStateManager, "navigationStateManager");
        Intrinsics.checkNotNullParameter(externalEventLogger, "externalEventLogger");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        Intrinsics.checkNotNullParameter(themeManager, "themeManager");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.savedStateHandle = savedStateHandle;
        this.applicationContext = applicationContext;
        this.imageLoader = imageLoader;
        this.submitVerificationWorkerFactory = submitVerificationWorkerFactory;
        this.documentSelectWorker = documentSelectWorker;
        this.localVideoCaptureRenderer = localVideoCaptureRenderer;
        this.webRtcRenderer = webRtcRenderer;
        this.captureRenderer = captureRenderer;
        this.autoClassifyWorkerFactory = autoClassifyWorkerFactory;
        this.autoClassificationRenderer = autoClassificationRenderer;
        this.cameraStatsManager = cameraStatsManager;
        this.navigationStateManager = navigationStateManager;
        this.externalEventLogger = externalEventLogger;
        this.trackingEventsLogger = trackingEventsLogger;
        this.themeManager = themeManager;
        this.videoCaptureHelper = new C6636l(null, 1, null);
        if (m31742d().m31756i() == null) {
            m31744f(m21488a0(m31740b().getValue()));
        }
        m31742d().m31761o(new Function1() { // from class: ep.s
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4402f1.m21438T(coroutineScope, this, (AbstractC12189j0) obj);
            }
        });
        C0997k.m5804d(coroutineScope, C0979g1.m5664d(), null, new b(null), 2, null);
    }

    /* JADX INFO: renamed from: A0 */
    public static final Unit m21401A0(C4402f1 c4402f1) {
        c4402f1.m31743e(C12161d2.b.C14250b.f44462a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: B0 */
    public static final Unit m21403B0(C4402f1 c4402f1) {
        c4402f1.m31743e(C12161d2.b.C14250b.f44462a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: C0 */
    public static final Unit m21405C0(C4402f1 c4402f1) {
        c4402f1.m31743e(C12161d2.b.C14250b.f44462a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: D0 */
    public static final Unit m21407D0(C4402f1 c4402f1) {
        c4402f1.m31743e(C12161d2.b.C14250b.f44462a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: E0 */
    public static final Unit m21409E0(C4402f1 c4402f1) {
        c4402f1.m31743e(C12161d2.b.C14250b.f44462a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: F0 */
    public static final Unit m21411F0(C4402f1 c4402f1) {
        c4402f1.m31743e(C12161d2.b.C14250b.f44462a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: G0 */
    public static final Unit m21413G0(C4402f1 c4402f1, C12161d2.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c4402f1.m31743e(it);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: H0 */
    public static final Unit m21415H0(C4402f1 c4402f1, C12161d2.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c4402f1.m31743e(it);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: I0 */
    public static final Unit m21417I0(C4402f1 c4402f1, C12161d2.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c4402f1.m31743e(it);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: J0 */
    public static final Unit m21419J0(C4402f1 c4402f1, C12161d2.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c4402f1.m31743e(it);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: K0 */
    public static final Unit m21421K0(C4402f1 c4402f1) {
        c4402f1.m21489c0();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: L0 */
    public static final Unit m21423L0(C4402f1 c4402f1, C12161d2.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c4402f1.m31743e(it);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: M0 */
    public static final Unit m21425M0(C4402f1 c4402f1, C12161d2.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c4402f1.m31743e(it);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: N0 */
    public static final Unit m21427N0(C4402f1 c4402f1) {
        c4402f1.m21487Z();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: O0 */
    public static final Unit m21429O0(C4402f1 c4402f1, AbstractC12189j0 abstractC12189j0) {
        c4402f1.m31744f(AbstractC12189j0.ShowInstructions.m47289H((AbstractC12189j0.ShowInstructions) abstractC12189j0, null, null, null, null, 0, null, null, null, 127, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: P0 */
    public static final Unit m21431P0(C4402f1 c4402f1, AbstractC12189j0 abstractC12189j0, AbstractC12187i3.SideIdPart sideIdPart, C12188j.a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C12188j.a.c) {
            C12188j.a.c cVar = (C12188j.a.c) it;
            m21437S0(sideIdPart, abstractC12189j0, c4402f1, cVar.getAbsoluteFilePath(), cVar.getFileName());
        } else if (Intrinsics.m30301c(it, C12188j.a.C14254a.f44547a)) {
            c4402f1.m31744f(AbstractC12189j0.ChooseCaptureMethod.m47232H((AbstractC12189j0.ChooseCaptureMethod) abstractC12189j0, null, null, null, 0, null, null, false, null, null, 447, null));
        } else {
            if (!(it instanceof C12188j.a.b)) {
                throw new C13944l();
            }
            c4402f1.m31743e(new C12161d2.b.c(((C12188j.a.b) it).getCause()));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Q0 */
    public static final Unit m21433Q0(final C4402f1 c4402f1, AbstractC12189j0 abstractC12189j0, C12161d2.a aVar) {
        InterfaceC7687h interfaceC7687hM31756i = c4402f1.m31742d().m31756i();
        AbstractC12189j0.ChooseCaptureMethod chooseCaptureMethod = interfaceC7687hM31756i instanceof AbstractC12189j0.ChooseCaptureMethod ? (AbstractC12189j0.ChooseCaptureMethod) interfaceC7687hM31756i : null;
        if (chooseCaptureMethod == null) {
            return Unit.f28062a;
        }
        AbstractC12189j0.ChooseCaptureMethod chooseCaptureMethod2 = (AbstractC12189j0.ChooseCaptureMethod) abstractC12189j0;
        c4402f1.m31744f(new AbstractC12189j0.WaitForAutocapture(chooseCaptureMethod2.getCurrentPart(), chooseCaptureMethod2.mo47209D(), chooseCaptureMethod2.getCaptureConfig(), C12152b3.m46858O(aVar, chooseCaptureMethod2.getCurrentPart().getSide()), chooseCaptureMethod.mo47208C(), chooseCaptureMethod.getPartIndex(), C4397e.m21381e(c4402f1.m31742d(), false), EnumC6648x.Disconnected, aVar.getVideoCaptureConfig().getWebRtcJwt(), null, false, false, chooseCaptureMethod2.getCountryCode(), null, new Function0() { // from class: ep.x0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4402f1.m21435R0(this.f18050a);
            }
        }, 11776, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: R0 */
    public static final Unit m21435R0(C4402f1 c4402f1) {
        InterfaceC7687h interfaceC7687hM31756i = c4402f1.m31742d().m31756i();
        AbstractC12189j0.WaitForAutocapture waitForAutocapture = interfaceC7687hM31756i instanceof AbstractC12189j0.WaitForAutocapture ? (AbstractC12189j0.WaitForAutocapture) interfaceC7687hM31756i : null;
        if (waitForAutocapture != null) {
            c4402f1.m31744f(AbstractC12189j0.WaitForAutocapture.m47304L(waitForAutocapture, null, null, null, null, null, 0, null, c4402f1.videoCaptureHelper.m28062d() ? EnumC6648x.Connected : EnumC6648x.Disconnected, null, null, false, false, null, null, null, 32639, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: S0 */
    public static final void m21437S0(AbstractC12187i3.SideIdPart sideIdPart, AbstractC12189j0 abstractC12189j0, C4402f1 c4402f1, String str, String str2) {
        List listM30201d = C7218o.m30201d(new Frame(str, null, 2, null));
        InterfaceC12208n.d dVarM46879e0 = C12152b3.m46879e0(sideIdPart.getSide());
        AbstractC12189j0.ChooseCaptureMethod chooseCaptureMethod = (AbstractC12189j0.ChooseCaptureMethod) abstractC12189j0;
        InterfaceC12208n.GovernmentIdImage governmentIdImage = new InterfaceC12208n.GovernmentIdImage(listM30201d, dVarM46879e0, C12173g.m47163b(chooseCaptureMethod.getCaptureConfig()), InterfaceC12208n.a.f44739c, null, null, 32, null);
        InterfaceC7687h interfaceC7687hM31756i = c4402f1.m31742d().m31756i();
        AbstractC12189j0.ChooseCaptureMethod chooseCaptureMethod2 = interfaceC7687hM31756i instanceof AbstractC12189j0.ChooseCaptureMethod ? (AbstractC12189j0.ChooseCaptureMethod) interfaceC7687hM31756i : null;
        if (chooseCaptureMethod2 == null) {
            return;
        }
        c4402f1.m31744f(new AbstractC12189j0.ReviewSelectedImage(chooseCaptureMethod.getCurrentPart(), chooseCaptureMethod.mo47209D(), chooseCaptureMethod.getCaptureConfig(), governmentIdImage, str2, chooseCaptureMethod2.mo47208C(), chooseCaptureMethod2.getPartIndex(), C4397e.m21381e(c4402f1.m31742d(), false), null, null, false, chooseCaptureMethod.getCountryCode(), 1792, null));
    }

    /* JADX INFO: renamed from: T */
    public static final Unit m21438T(InterfaceC1021p0 interfaceC1021p0, C4402f1 c4402f1, AbstractC12189j0 abstractC12189j0) {
        if (abstractC12189j0 == null) {
            return Unit.f28062a;
        }
        C0997k.m5804d(interfaceC1021p0, C0979g1.m5664d(), null, c4402f1.new a(abstractC12189j0, null), 2, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: T0 */
    public static final void m21439T0(AbstractC12189j0 abstractC12189j0, C4402f1 c4402f1, C12161d2.a aVar, IdConfig idConfig, boolean z10) {
        C4397e.m21395s((AbstractC12189j0.ShowInstructions) abstractC12189j0, c4402f1.m31742d(), aVar, null, idConfig, c4402f1.videoCaptureHelper, new C11060v(null, null, null, 0, 0, 31, null), z10, idConfig.m47123f(), 0, null, null, 3584, null);
    }

    /* JADX INFO: renamed from: U0 */
    public static /* synthetic */ void m21441U0(AbstractC12189j0 abstractC12189j0, C4402f1 c4402f1, C12161d2.a aVar, IdConfig idConfig, boolean z10, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            z10 = true;
        }
        m21439T0(abstractC12189j0, c4402f1, aVar, idConfig, z10);
    }

    /* JADX INFO: renamed from: b0 */
    public static final Unit m21446b0(C4402f1 c4402f1) {
        InterfaceC7687h interfaceC7687hM31756i = c4402f1.m31742d().m31756i();
        AbstractC12189j0.WaitForAutocapture waitForAutocapture = interfaceC7687hM31756i instanceof AbstractC12189j0.WaitForAutocapture ? (AbstractC12189j0.WaitForAutocapture) interfaceC7687hM31756i : null;
        if (waitForAutocapture != null) {
            c4402f1.m31744f(AbstractC12189j0.WaitForAutocapture.m47304L(waitForAutocapture, null, null, null, null, null, 0, null, c4402f1.videoCaptureHelper.m28062d() ? EnumC6648x.Connected : EnumC6648x.Disconnected, null, null, false, false, null, null, null, 32639, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: h0 */
    public static final Unit m21449h0(C4402f1 c4402f1, AbstractC12189j0 abstractC12189j0) {
        c4402f1.documentSelectWorker.m47203g();
        c4402f1.m31744f(AbstractC12189j0.ChooseCaptureMethod.m47232H((AbstractC12189j0.ChooseCaptureMethod) abstractC12189j0, null, null, null, 0, null, null, true, null, null, 447, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: i0 */
    public static final Unit m21451i0(C4402f1 c4402f1) {
        c4402f1.m21489c0();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: j0 */
    public static final Unit m21453j0(C4402f1 c4402f1) {
        c4402f1.m21487Z();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: k0 */
    public static final Unit m21455k0(C4402f1 c4402f1, AbstractC12189j0 abstractC12189j0) {
        c4402f1.m31744f(AbstractC12189j0.ChooseCaptureMethod.m47232H((AbstractC12189j0.ChooseCaptureMethod) abstractC12189j0, null, null, null, 0, null, null, false, null, null, 255, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: l0 */
    public static final Unit m21457l0(C4402f1 c4402f1, C12161d2.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c4402f1.m31743e(it);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: m0 */
    public static final Unit m21459m0(C4402f1 c4402f1, C12161d2.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c4402f1.m31743e(it);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: n0 */
    public static final Unit m21461n0(C12161d2.a aVar, AbstractC12189j0 abstractC12189j0, C4402f1 c4402f1) {
        C4397e.m21397u(aVar, (AbstractC12189j0.j) abstractC12189j0, c4402f1.m31742d(), c4402f1.videoCaptureHelper, c4402f1.trackingEventsLogger);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: o0 */
    public static final Unit m21463o0(final C4402f1 c4402f1, AbstractC12189j0 abstractC12189j0, C12161d2.a aVar, InterfaceC12168f interfaceC12168f) {
        TrackingEventsLogger.logGovernmentIdButtonClickEvent$default(c4402f1.trackingEventsLogger, new GovernmentIdButtonEventData(GovIdCaptureButtonType.RETAKE_PHOTO, null, 2, null), false, 2, null);
        AbstractC12189j0 abstractC12189j1 = (AbstractC12189j0) c4402f1.m31742d().m31756i();
        if (abstractC12189j1 != null) {
            AbstractC12189j0.ReviewCapturedImage reviewCapturedImage = (AbstractC12189j0.ReviewCapturedImage) abstractC12189j0;
            AbstractC12189j0.WaitForAutocapture waitForAutocapture = new AbstractC12189j0.WaitForAutocapture(reviewCapturedImage.getCurrentPart(), abstractC12189j1.mo47209D(), interfaceC12168f, C12152b3.m46858O(aVar, reviewCapturedImage.getCurrentPart().getSide()), abstractC12189j1.mo47208C(), abstractC12189j1.getPartIndex(), C4397e.m21381e(c4402f1.m31742d(), false), c4402f1.videoCaptureHelper.m28062d() ? EnumC6648x.Connected : EnumC6648x.Disconnected, aVar.getVideoCaptureConfig().getWebRtcJwt(), null, false, false, reviewCapturedImage.getCountryCode(), null, new Function0() { // from class: ep.w0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4402f1.m21465p0(this.f18048a);
                }
            }, 11776, null);
            waitForAutocapture.m47210F(true);
            c4402f1.m31744f(waitForAutocapture);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: p0 */
    public static final Unit m21465p0(C4402f1 c4402f1) {
        InterfaceC7687h interfaceC7687hM31756i = c4402f1.m31742d().m31756i();
        AbstractC12189j0.WaitForAutocapture waitForAutocapture = interfaceC7687hM31756i instanceof AbstractC12189j0.WaitForAutocapture ? (AbstractC12189j0.WaitForAutocapture) interfaceC7687hM31756i : null;
        if (waitForAutocapture != null) {
            c4402f1.m31744f(AbstractC12189j0.WaitForAutocapture.m47304L(waitForAutocapture, null, null, null, null, null, 0, null, c4402f1.videoCaptureHelper.m28062d() ? EnumC6648x.Connected : EnumC6648x.Disconnected, null, null, false, false, null, null, null, 32639, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: q0 */
    public static final Unit m21467q0(C4402f1 c4402f1) {
        c4402f1.m31743e(C12161d2.b.C14250b.f44462a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: r0 */
    public static final Unit m21469r0(C4402f1 c4402f1, AbstractC12189j0 abstractC12189j0) {
        c4402f1.m31744f(AbstractC12189j0.ReviewCapturedImage.m47271N((AbstractC12189j0.ReviewCapturedImage) abstractC12189j0, null, null, null, null, null, 0, null, null, null, false, null, 1791, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: s0 */
    public static final Unit m21471s0(C12161d2.a aVar, AbstractC12189j0 abstractC12189j0, C4402f1 c4402f1) {
        C4397e.m21397u(aVar, (AbstractC12189j0.j) abstractC12189j0, c4402f1.m31742d(), c4402f1.videoCaptureHelper, c4402f1.trackingEventsLogger);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: t0 */
    public static final Unit m21473t0(C4402f1 c4402f1) {
        c4402f1.m21489c0();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: u0 */
    public static final Unit m21475u0(C4402f1 c4402f1) {
        c4402f1.m21489c0();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: v0 */
    public static final Unit m21477v0(C4402f1 c4402f1) {
        c4402f1.m21487Z();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: w0 */
    public static final Unit m21479w0(C4402f1 c4402f1, AbstractC12189j0 abstractC12189j0) {
        c4402f1.m31744f(AbstractC12189j0.ReviewSelectedImage.m47282N((AbstractC12189j0.ReviewSelectedImage) abstractC12189j0, null, null, null, null, null, null, 0, null, null, null, false, null, 3583, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: x0 */
    public static final Unit m21481x0(C4402f1 c4402f1, AbstractC12189j0 abstractC12189j0, C3882f.b it) {
        AbstractC12189j0 backState;
        String string;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C3882f.b.c) {
            c4402f1.m31744f(AbstractC12189j0.Submit.m47294H((AbstractC12189j0.Submit) abstractC12189j0, null, null, null, null, 0, null, null, null, null, null, true, 1023, null));
            c4402f1.m31743e(C12161d2.b.d.f44464a);
        } else {
            if (it instanceof C3882f.b.C14038b) {
                C3882f.b.C14038b c14038b = (C3882f.b.C14038b) it;
                if (c14038b.getCause() instanceof GenericFileUploadErrorResponse.DocumentErrorResponse.GovernmentIdDimensionSizeError) {
                    string = c4402f1.applicationContext.getString(C6910g.f27278t, Integer.valueOf(((GenericFileUploadErrorResponse.DocumentErrorResponse.GovernmentIdDimensionSizeError) c14038b.getCause()).getDetails().getMinDimensionSize()));
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                } else {
                    string = c4402f1.applicationContext.getString(C6910g.f27279u);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                AbstractC12189j0 abstractC12189j1 = (AbstractC12189j0) c4402f1.m31742d().m31756i();
                backState = abstractC12189j1 != null ? abstractC12189j1.getBackState() : null;
                if (backState != null) {
                    c4402f1.m31744f(backState.m47211u(string));
                }
            } else {
                if (!(it instanceof C3882f.b.a)) {
                    throw new C13944l();
                }
                AbstractC12189j0 abstractC12189j2 = (AbstractC12189j0) c4402f1.m31742d().m31756i();
                backState = abstractC12189j2 != null ? abstractC12189j2.getBackState() : null;
                C3882f.b.a aVar = (C3882f.b.a) it;
                if ((aVar.getCause() instanceof InternalErrorInfo.NetworkErrorInfo) && ((InternalErrorInfo.NetworkErrorInfo) aVar.getCause()).isRecoverable() && backState != null) {
                    String string2 = c4402f1.applicationContext.getString(C6910g.f27231B);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    c4402f1.m31744f(backState.m47211u(string2));
                } else {
                    c4402f1.m31744f(AbstractC12189j0.Submit.m47294H((AbstractC12189j0.Submit) abstractC12189j0, null, null, null, null, 0, null, null, null, null, null, true, 1023, null));
                    c4402f1.m31743e(new C12161d2.b.c(aVar.getCause()));
                }
            }
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: y0 */
    public static final Unit m21483y0(C4402f1 c4402f1) {
        c4402f1.m31743e(C12161d2.b.C14250b.f44462a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: z0 */
    public static final Unit m21485z0(C4402f1 c4402f1) {
        c4402f1.m31743e(C12161d2.b.C14250b.f44462a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: V0 */
    public final boolean m21486V0(AbstractC12189j0 abstractC12189j0, C12161d2.a aVar) {
        if ((abstractC12189j0 instanceof AbstractC12189j0.CountdownToCapture) || (abstractC12189j0 instanceof AbstractC12189j0.f) || (abstractC12189j0 instanceof AbstractC12189j0.WaitForAutocapture) || (abstractC12189j0 instanceof AbstractC12189j0.FinalizeLocalVideoCapture) || (abstractC12189j0 instanceof AbstractC12189j0.HolographicTorchDelay)) {
            return true;
        }
        if (abstractC12189j0 instanceof AbstractC12189j0.ReviewCapturedImage) {
            return this.videoCaptureHelper.m28061c(aVar) && aVar.getAutoClassificationConfig().getIsEnabled();
        }
        if ((abstractC12189j0 instanceof AbstractC12189j0.ChooseCaptureMethod) || (abstractC12189j0 instanceof AbstractC12189j0.ReviewSelectedImage) || (abstractC12189j0 instanceof AbstractC12189j0.ShowInstructions) || (abstractC12189j0 instanceof AbstractC12189j0.Submit) || (abstractC12189j0 instanceof AbstractC12189j0.AutoClassificationError) || (abstractC12189j0 instanceof AbstractC12189j0.AutoClassificationManualSelect) || (abstractC12189j0 instanceof AbstractC12189j0.RestartStep)) {
            return false;
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: Z */
    public final void m21487Z() {
        m31743e(C12161d2.b.C14250b.f44462a);
    }

    @NotNull
    /* JADX INFO: renamed from: a0 */
    public final AbstractC12189j0 m21488a0(@NotNull C12161d2.a props) {
        Intrinsics.checkNotNullParameter(props, "props");
        if (!props.getAutoClassificationConfig().getIsEnabled()) {
            return new AbstractC12189j0.ShowInstructions(null, null, null, null, 0, props.getCountryCode(), null, null, 223, null);
        }
        if (props.m47041u()) {
            return new AbstractC12189j0.ChooseCaptureMethod(new AbstractC12187i3.SideIdPart(IdConfig.e.Front), C7220p.m30215k(), C7220p.m30215k(), 0, props.getCountryCode(), new InterfaceC12168f.AutoClassifyConfig(props.getAutoClassificationConfig()), false, null, null, 320, null);
        }
        return new AbstractC12189j0.WaitForAutocapture(new AbstractC12187i3.SideIdPart(IdConfig.e.Front), C7220p.m30215k(), new InterfaceC12168f.AutoClassifyConfig(props.getAutoClassificationConfig()), props.getDesignVersion() == EnumC12183i.K0000 ? InterfaceC12267y3.b.a.Hidden : InterfaceC12267y3.b.a.Enabled, C7220p.m30215k(), 0, null, EnumC6648x.Disconnected, props.getVideoCaptureConfig().getWebRtcJwt(), null, false, false, props.getCountryCode(), null, new Function0() { // from class: ep.v0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4402f1.m21446b0(this.f18045a);
            }
        }, 11776, null);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m21489c0() {
        AbstractC12189j0 abstractC12189j0 = (AbstractC12189j0) m31742d().m31756i();
        AbstractC12189j0 backState = abstractC12189j0 != null ? abstractC12189j0.getBackState() : null;
        this.videoCaptureHelper.m28059a();
        if (backState != null) {
            backState.m47210F(true);
            m31744f(backState);
        } else if (m31740b().getValue().getBackStepEnabled()) {
            m31743e(C12161d2.b.a.f44461a);
        } else {
            m31743e(C12161d2.b.C14250b.f44462a);
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final Object m21490d0(C12161d2.a aVar, AbstractC12189j0 abstractC12189j0, InterfaceC4681b<? super Unit> interfaceC4681b) {
        InterfaceC12267y3 interfaceC12267y3M21493g0 = m21493g0(aVar, abstractC12189j0);
        if (!m21486V0(abstractC12189j0, aVar)) {
            m31742d().m31759m("close_camera", new e(null));
        }
        if (!this.videoCaptureHelper.m28064f(aVar) && C12928g.m49500e(this.applicationContext)) {
            m31742d().m31759m("output_webrtc_error", new f(null));
        }
        Object objM5707g = C0987i.m5707g(C0979g1.m5663c(), new g(interfaceC12267y3M21493g0, null), interfaceC4681b);
        return objM5707g == C5447c.m24843e() ? objM5707g : Unit.f28062a;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m21491e0() {
        this.videoCaptureHelper.m28059a();
        this.cameraStatsManager.mo50816a();
    }

    /* JADX INFO: renamed from: f0 */
    public final void m21492f0(@NotNull File file, @NotNull C11060v cameraProperties) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        InterfaceC7687h interfaceC7687hM31756i = m31742d().m31756i();
        AbstractC12189j0.FinalizeLocalVideoCapture finalizeLocalVideoCapture = interfaceC7687hM31756i instanceof AbstractC12189j0.FinalizeLocalVideoCapture ? (AbstractC12189j0.FinalizeLocalVideoCapture) interfaceC7687hM31756i : null;
        if (finalizeLocalVideoCapture == null) {
            return;
        }
        C12161d2.a value = m31740b().getValue();
        TrackingEventsLogger.logVideoStopEvent$default(this.trackingEventsLogger, value.getFromStep(), "Upload", null, null, null, null, false, 124, null);
        List<InterfaceC12208n> listMo47209D = finalizeLocalVideoCapture.mo47209D();
        ArrayList arrayList = new ArrayList(C7222q.m30228u(listMo47209D, 10));
        Iterator<T> it = listMo47209D.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC12208n) it.next()).getSide());
        }
        InterfaceC12208n.d dVar = InterfaceC12208n.d.FRONT;
        boolean zContains = arrayList.contains(dVar);
        InterfaceC12208n.d dVar2 = InterfaceC12208n.d.BACK;
        boolean zContains2 = arrayList.contains(dVar2);
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        List listM30201d = C7218o.m30201d(new Frame(absolutePath, "video/*"));
        if (zContains && zContains2) {
            dVar = InterfaceC12208n.d.FRONT_AND_BACK;
        } else if (!zContains && zContains2) {
            dVar = dVar2;
        }
        C4397e.m21395s(finalizeLocalVideoCapture, m31742d(), value, new InterfaceC12208n.GovernmentIdVideo(listM30201d, dVar, finalizeLocalVideoCapture.getId().getIdClassKey(), InterfaceC12208n.a.f44738b), finalizeLocalVideoCapture.getId(), this.videoCaptureHelper, cameraProperties, false, null, 0, null, null, 3840, null);
    }

    /* JADX INFO: renamed from: g0 */
    public final InterfaceC12267y3 m21493g0(final C12161d2.a renderProps, final AbstractC12189j0 renderState) {
        InterfaceC3893h takePhoto;
        final C12161d2.a aVar;
        boolean z10;
        int i10;
        InterfaceC12969c<? extends AbstractC12189j0> interfaceC12969cM30323b = C7252d0.m30323b(renderState.getClass());
        C6664b.m28160d(this.navigationStateManager, renderProps.getBackStepEnabled(), renderProps.getCancelButtonEnabled(), renderProps.getIsEnabled() && !(renderState instanceof AbstractC12189j0.Submit), false, 8, null);
        boolean z11 = renderState instanceof AbstractC12189j0.AutoClassificationError;
        if (z11) {
            takePhoto = InterfaceC3893h.a.f16396a;
        } else if (renderState instanceof AbstractC12189j0.AutoClassificationManualSelect) {
            takePhoto = InterfaceC3893h.b.f16397a;
        } else if (renderState instanceof AbstractC12189j0.ShowInstructions) {
            takePhoto = InterfaceC3893h.h.f16403a;
        } else if (renderState instanceof AbstractC12189j0.ChooseCaptureMethod) {
            takePhoto = new InterfaceC3893h.Prompt(((AbstractC12189j0.ChooseCaptureMethod) renderState).getPartIndex());
        } else if ((renderState instanceof AbstractC12189j0.WaitForAutocapture) || (renderState instanceof AbstractC12189j0.CountdownToCapture) || (renderState instanceof AbstractC12189j0.FinalizeLocalVideoCapture) || (renderState instanceof AbstractC12189j0.f) || (renderState instanceof AbstractC12189j0.HolographicTorchDelay)) {
            takePhoto = new InterfaceC3893h.TakePhoto(renderState.getPartIndex());
        } else if (renderState instanceof AbstractC12189j0.ReviewCapturedImage) {
            takePhoto = new InterfaceC3893h.Check(((AbstractC12189j0.ReviewCapturedImage) renderState).getPartIndex());
        } else if (renderState instanceof AbstractC12189j0.ReviewSelectedImage) {
            takePhoto = new InterfaceC3893h.CheckUpload(((AbstractC12189j0.ReviewSelectedImage) renderState).getPartIndex());
        } else if (renderState instanceof AbstractC12189j0.Submit) {
            takePhoto = InterfaceC3893h.e.f16400a;
        } else {
            if (!(renderState instanceof AbstractC12189j0.RestartStep)) {
                throw new C13944l();
            }
            takePhoto = InterfaceC3893h.g.f16402a;
        }
        this.externalEventLogger.m19866c(new AbstractC3894i.c(renderProps.getFromStep(), takePhoto));
        RemoteImage idFrontPictograph = null;
        if (!Intrinsics.m30301c(this.previousStateClass, interfaceC12969cM30323b)) {
            TrackingEventsLogger.logInquiryPageViewEvent$default(this.trackingEventsLogger, renderProps.getFromStep(), takePhoto.toString(), false, 4, null);
            if (Intrinsics.m30301c(interfaceC12969cM30323b, C7252d0.m30323b(AbstractC12189j0.WaitForAutocapture.class))) {
                TrackingEventsLogger trackingEventsLogger = this.trackingEventsLogger;
                GovIdCaptureState govIdCaptureState = GovIdCaptureState.LOADING;
                IdConfig.e eVarM46860Q = C12152b3.m46860Q(renderState.getCurrentPart());
                TrackingEventsLogger.logGovernmentIdStateEvent$default(trackingEventsLogger, new GovernmentIdStateEventData(govIdCaptureState, null, eVarM46860Q != null ? C12152b3.m46877d0(eVarM46860Q) : null, null, 8, null), false, 2, null);
            }
            this.previousStateClass = interfaceC12969cM30323b;
        }
        EnumC7360l enumC7360l = renderState.getDidGoBack() ? EnumC7360l.SLIDE_OUT : EnumC7360l.SLIDE_IN;
        if (renderState instanceof AbstractC12189j0.ShowInstructions) {
            m31742d().m31759m("check_if_single_id_class", new k(renderProps, renderState, this, null));
            String title = renderProps.getStrings().getTitle();
            String prompt = renderProps.getStrings().getPrompt();
            String choose = renderProps.getStrings().getChoose();
            String instructionsDisclaimer = renderProps.getStrings().getInstructionsDisclaimer();
            List<EnabledIdClass> listM21389m = C4397e.m21389m(renderProps);
            m mVar = new m(renderState, this, renderProps);
            NextStep.GovernmentId.AssetConfig.SelectPage selectPage = renderProps.getAssetConfig().getSelectPage();
            return new InterfaceC12267y3.e(title, prompt, choose, instructionsDisclaimer, listM21389m, this.navigationStateManager.m28161b(), mVar, renderProps.getStyles(), selectPage, renderProps.getIsEnabled(), new Function0() { // from class: ep.d0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4402f1.m21421K0(this.f17890a);
                }
            }, new Function0() { // from class: ep.v
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4402f1.m21427N0(this.f18044a);
                }
            }, ((AbstractC12189j0.ShowInstructions) renderState).getError(), new Function0() { // from class: ep.h0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4402f1.m21429O0(this.f17961a, renderState);
                }
            }, this.themeManager.m26331a().getIconStyle(), renderProps.getStrings().getSelectPageNavBarTitle(), enumC7360l);
        }
        if (renderState instanceof AbstractC12189j0.ChooseCaptureMethod) {
            AbstractC12189j0.ChooseCaptureMethod chooseCaptureMethod = (AbstractC12189j0.ChooseCaptureMethod) renderState;
            final AbstractC12187i3.SideIdPart currentPart = chooseCaptureMethod.getCurrentPart();
            if (chooseCaptureMethod.getChoosingDocumentToUpload()) {
                m31742d().m31760n(this.documentSelectWorker, new Function1() { // from class: ep.n0
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C4402f1.m21431P0(this.f18024a, renderState, currentPart, (C12188j.a) obj);
                    }
                });
            }
            NextStep.GovernmentId.AssetConfig.PromptPage promptPage = renderProps.getAssetConfig().getPromptPage();
            List<CaptureOptionNativeMobile> listM47034n = renderProps.m47034n();
            String strM21386j = C4397e.m21386j(renderProps.getStrings(), currentPart.getSide(), C12173g.m47163b(chooseCaptureMethod.getCaptureConfig()), chooseCaptureMethod.getCountryCode());
            String strM21385i = C4397e.m21385i(renderProps.getStrings(), currentPart.getSide(), C12173g.m47163b(chooseCaptureMethod.getCaptureConfig()), chooseCaptureMethod.getCountryCode());
            String chooseCaptureMethodCameraButton = renderProps.getStrings().getChooseCaptureMethodCameraButton();
            String chooseCaptureMethodUploadButton = renderProps.getStrings().getChooseCaptureMethodUploadButton();
            C6663a c6663aM28161b = this.navigationStateManager.m28161b();
            Function0 function0 = new Function0() { // from class: ep.p0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4402f1.m21433Q0(this.f18029a, renderState, renderProps);
                }
            };
            Function0 function1 = new Function0() { // from class: ep.q0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4402f1.m21449h0(this.f18032a, renderState);
                }
            };
            Function0 function2 = new Function0() { // from class: ep.r0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4402f1.m21451i0(this.f18034a);
                }
            };
            Function0 function3 = new Function0() { // from class: ep.s0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4402f1.m21453j0(this.f18037a);
                }
            };
            String error = chooseCaptureMethod.getError();
            Function0 function4 = new Function0() { // from class: ep.t0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4402f1.m21455k0(this.f18039a, renderState);
                }
            };
            StepStyles.GovernmentIdStepStyle styles = renderProps.getStyles();
            IdConfig.e side = chooseCaptureMethod.getCurrentPart().getSide();
            int[] iArr = d.f17921a;
            int i11 = iArr[side.ordinal()];
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 != 5) {
                                throw new C13944l();
                            }
                            if (promptPage != null) {
                                idFrontPictograph = promptPage.getPassportSignaturePictograph();
                            }
                        } else if (promptPage != null) {
                            idFrontPictograph = promptPage.getBarcodePdf417Pictograph();
                        }
                    }
                } else if (promptPage != null) {
                    idFrontPictograph = promptPage.getIdBackPictograph();
                }
            } else if (C12173g.m47162a(chooseCaptureMethod.getCaptureConfig()) == EnumC3881e.Passport) {
                if (promptPage != null) {
                    idFrontPictograph = promptPage.getPassportFrontPictograph();
                }
            } else if (promptPage != null) {
                idFrontPictograph = promptPage.getIdFrontPictograph();
            }
            RemoteImage remoteImage = idFrontPictograph;
            int i12 = iArr[chooseCaptureMethod.getCurrentPart().getSide().ordinal()];
            if (i12 != 1) {
                i10 = (i12 == 2 || i12 == 4) ? C12222p3.f44911d : C12222p3.f44912e;
            } else {
                i10 = C12173g.m47162a(chooseCaptureMethod.getCaptureConfig()) == EnumC3881e.Passport ? C12222p3.f44913f : C12222p3.f44912e;
            }
            int i13 = i10;
            String requestPageNavBarTitle = renderProps.getStrings().getRequestPageNavBarTitle();
            if (requestPageNavBarTitle == null) {
                requestPageNavBarTitle = renderProps.getStrings().getCapturePageNavBarTitle();
            }
            return new InterfaceC12267y3.c(listM47034n, strM21386j, strM21385i, chooseCaptureMethodCameraButton, chooseCaptureMethodUploadButton, c6663aM28161b, function0, function1, function2, function3, error, function4, styles, remoteImage, i13, requestPageNavBarTitle, enumC7360l);
        }
        if (renderState instanceof AbstractC12189j0.WaitForAutocapture) {
            return this.captureRenderer.m24533Q(this.applicationContext, renderProps, (AbstractC12189j0.WaitForAutocapture) renderState, m31742d(), this.videoCaptureHelper, new h(), new Function1() { // from class: ep.u0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4402f1.m21457l0(this.f18043a, (C12161d2.b) obj);
                }
            }, enumC7360l);
        }
        if (renderState instanceof AbstractC12189j0.CountdownToCapture) {
            return this.captureRenderer.m24531E(renderProps, (AbstractC12189j0.CountdownToCapture) renderState, m31742d(), this.videoCaptureHelper, new i(), new Function1() { // from class: ep.o0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4402f1.m21459m0(this.f18028a, (C12161d2.b) obj);
                }
            }, enumC7360l);
        }
        if (renderState instanceof AbstractC12189j0.ReviewCapturedImage) {
            AbstractC12189j0.ReviewCapturedImage reviewCapturedImage = (AbstractC12189j0.ReviewCapturedImage) renderState;
            TrackingEventsLogger.logGovernmentIdStateEvent$default(this.trackingEventsLogger, new GovernmentIdStateEventData(GovIdCaptureState.CONFIRMING, null, C12152b3.m46877d0(reviewCapturedImage.getCurrentPart().getSide()), null, 8, null), false, 2, null);
            final InterfaceC12168f captureConfig = reviewCapturedImage.getCaptureConfig();
            IdConfig.IdSideConfig idSideConfigM47165d = C12173g.m47165d(captureConfig, reviewCapturedImage.getCurrentPart().getSide());
            Frame frame = (Frame) CollectionsKt.m30033d0(reviewCapturedImage.getIdForReview().mo47337j3());
            if (reviewCapturedImage.getSubmittingForAutoClassification()) {
                z10 = true;
                C4397e.m21398v(renderProps, (AbstractC12189j0.j) renderState, m31742d(), this.videoCaptureHelper, this.autoClassifyWorkerFactory, new j(this));
                aVar = renderProps;
            } else {
                aVar = renderProps;
                z10 = true;
            }
            return new InterfaceC12267y3.i(this.imageLoader, C4397e.m21387k(aVar.getStrings(), reviewCapturedImage.getCurrentPart().getSide(), C12173g.m47163b(reviewCapturedImage.getCaptureConfig()), reviewCapturedImage.getCountryCode()), aVar.getStrings().getCaptureDisclaimer(), idSideConfigM47165d.getOverlay(), frame.getAbsoluteFilePath(), reviewCapturedImage.getCurrentPart().getSide(), C12173g.m47162a(captureConfig), this.navigationStateManager.m28161b(), new Function0() { // from class: ep.y0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4402f1.m21461n0(aVar, renderState, this);
                }
            }, aVar.getStrings().getButtonSubmit(), new Function0() { // from class: ep.z0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4402f1.m21463o0(this.f18056a, renderState, aVar, captureConfig);
                }
            }, aVar.getStrings().getButtonRetake(), C4397e.m21388l(aVar.getStrings(), reviewCapturedImage.getCurrentPart().getSide(), C12173g.m47163b(reviewCapturedImage.getCaptureConfig()), reviewCapturedImage.getCountryCode()), new Function0() { // from class: ep.a1
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4402f1.m21467q0(this.f17872a);
                }
            }, aVar.getStyles(), reviewCapturedImage.getError(), new Function0() { // from class: ep.b1
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4402f1.m21469r0(this.f17876a, renderState);
                }
            }, aVar.getAssetConfig().getCapturePage(), (!aVar.getIsEnabled() || reviewCapturedImage.getSubmittingForAutoClassification()) ? false : z10, reviewCapturedImage.getSubmittingForAutoClassification(), aVar.getReviewCaptureButtonsAxis(), aVar.getDesignVersion(), (this.videoCaptureHelper.m28061c(aVar) && aVar.getAutoClassificationConfig().getIsEnabled()) ? z10 : false, aVar.getStrings().getCheckPageNavBarTitle(), enumC7360l);
        }
        final C12161d2.a aVar2 = renderProps;
        if (renderState instanceof AbstractC12189j0.ReviewSelectedImage) {
            AbstractC12189j0.ReviewSelectedImage reviewSelectedImage = (AbstractC12189j0.ReviewSelectedImage) renderState;
            TrackingEventsLogger.logGovernmentIdStateEvent$default(this.trackingEventsLogger, new GovernmentIdStateEventData(GovIdCaptureState.CONFIRMING, null, C12152b3.m46877d0(reviewSelectedImage.getCurrentPart().getSide()), null, 8, null), false, 2, null);
            AbstractC12187i3.SideIdPart currentPart2 = reviewSelectedImage.getCurrentPart();
            if (reviewSelectedImage.getSubmittingForAutoClassification()) {
                C4397e.m21398v(renderProps, (AbstractC12189j0.j) renderState, m31742d(), this.videoCaptureHelper, this.autoClassifyWorkerFactory, new l(this));
                aVar2 = renderProps;
            }
            InterfaceC7468s interfaceC7468s = this.imageLoader;
            String strM21391o = C4397e.m21391o(aVar2.getStrings(), currentPart2.getSide());
            String strM21390n = C4397e.m21390n(aVar2.getStrings(), currentPart2.getSide());
            String reviewSelectedImageConfirmButton = aVar2.getStrings().getReviewSelectedImageConfirmButton();
            String reviewSelectedImageChooseAnotherButton = aVar2.getStrings().getReviewSelectedImageChooseAnotherButton();
            String absoluteFilePath = ((Frame) CollectionsKt.m30033d0(reviewSelectedImage.getIdForReview().mo47337j3())).getAbsoluteFilePath();
            String mimeType = ((Frame) CollectionsKt.m30033d0(reviewSelectedImage.getIdForReview().mo47337j3())).getMimeType();
            String fileName = reviewSelectedImage.getFileName();
            C6663a c6663aM28161b2 = this.navigationStateManager.m28161b();
            String error2 = reviewSelectedImage.getError();
            boolean submittingForAutoClassification = reviewSelectedImage.getSubmittingForAutoClassification();
            StepStyles.GovernmentIdStepStyle styles2 = aVar2.getStyles();
            String reviewUploadPageNavBarTitle = aVar2.getStrings().getReviewUploadPageNavBarTitle();
            if (reviewUploadPageNavBarTitle == null) {
                reviewUploadPageNavBarTitle = aVar2.getStrings().getCapturePageNavBarTitle();
            }
            return new InterfaceC12267y3.j(interfaceC7468s, strM21391o, strM21390n, reviewSelectedImageConfirmButton, reviewSelectedImageChooseAnotherButton, absoluteFilePath, mimeType, fileName, c6663aM28161b2, new Function0() { // from class: ep.c1
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4402f1.m21471s0(aVar2, renderState, this);
                }
            }, new Function0() { // from class: ep.d1
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4402f1.m21473t0(this.f17891a);
                }
            }, new Function0() { // from class: ep.e1
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4402f1.m21475u0(this.f17893a);
                }
            }, new Function0() { // from class: ep.t
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4402f1.m21477v0(this.f18038a);
                }
            }, error2, new Function0() { // from class: ep.u
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4402f1.m21479w0(this.f18041a, renderState);
                }
            }, styles2, submittingForAutoClassification, reviewUploadPageNavBarTitle, enumC7360l);
        }
        if (renderState instanceof AbstractC12189j0.Submit) {
            AbstractC12189j0.Submit submit = (AbstractC12189j0.Submit) renderState;
            if (!submit.getHasSubmitted()) {
                m31742d().m31760n(this.submitVerificationWorkerFactory.mo19853a(aVar2.getSessionToken(), aVar2.getInquiryId(), aVar2.getFromComponent(), aVar2.getFromStep(), submit.getGovernmentIdRequestArguments(), submit.getWebRtcObjectId(), submit.getCameraProperties()), new Function1() { // from class: ep.w
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C4402f1.m21481x0(this.f18046a, renderState, (C3882f.b) obj);
                    }
                });
            }
            C6664b.m28160d(this.navigationStateManager, false, false, false, false, 12, null);
            C9766b customPendingPage = aVar2.getCustomPendingPage();
            return customPendingPage != null ? new InterfaceC12267y3.g(C9768d.m39128a(customPendingPage), this.navigationStateManager.m28161b(), aVar2.getStyles(), new Function0() { // from class: ep.x
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4402f1.m21483y0(this.f18049a);
                }
            }, new Function0() { // from class: ep.y
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4402f1.m21485z0(this.f18051a);
                }
            }, aVar2.getStrings().getPendingPageNavBarTitle(), false, enumC7360l, 64, null) : new InterfaceC12267y3.k(aVar2.getStrings().getProcessingTitle(), aVar2.getStrings().getProcessingDescription(), aVar2.getStyles(), aVar2.getAssetConfig().getPendingPage(), this.navigationStateManager.m28161b(), new Function0() { // from class: ep.z
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4402f1.m21401A0(this.f18055a);
                }
            }, new Function0() { // from class: ep.a0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4402f1.m21403B0(this.f17871a);
                }
            }, aVar2.getPendingPageTextVerticalPosition(), false, aVar2.getStrings().getPendingPageNavBarTitle(), enumC7360l, Barcode.FORMAT_QR_CODE, null);
        }
        if (renderState instanceof AbstractC12189j0.FinalizeLocalVideoCapture) {
            if (!aVar2.getAutoClassificationConfig().getIsEnabled()) {
                return this.localVideoCaptureRenderer.m24555i(aVar2, (AbstractC12189j0.FinalizeLocalVideoCapture) renderState, m31742d(), this.videoCaptureHelper, new Function1() { // from class: ep.g0
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C4402f1.m21413G0(this.f17944a, (C12161d2.b) obj);
                    }
                }, enumC7360l);
            }
            C6664b.m28160d(this.navigationStateManager, false, false, false, false, 12, null);
            C9766b customPendingPage2 = aVar2.getCustomPendingPage();
            return customPendingPage2 != null ? new InterfaceC12267y3.g(C9768d.m39128a(customPendingPage2), this.navigationStateManager.m28161b(), aVar2.getStyles(), new Function0() { // from class: ep.b0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4402f1.m21405C0(this.f17875a);
                }
            }, new Function0() { // from class: ep.c0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4402f1.m21407D0(this.f17883a);
                }
            }, aVar2.getStrings().getPendingPageNavBarTitle(), true, enumC7360l) : new InterfaceC12267y3.k(aVar2.getStrings().getProcessingTitle(), aVar2.getStrings().getProcessingDescription(), aVar2.getStyles(), aVar2.getAssetConfig().getPendingPage(), this.navigationStateManager.m28161b(), new Function0() { // from class: ep.e0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4402f1.m21409E0(this.f17892a);
                }
            }, new Function0() { // from class: ep.f0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4402f1.m21411F0(this.f17897a);
                }
            }, aVar2.getPendingPageTextVerticalPosition(), true, aVar2.getStrings().getPendingPageNavBarTitle(), enumC7360l);
        }
        if (renderState instanceof AbstractC12189j0.f) {
            return renderProps.getAutoClassificationConfig().getIsEnabled() ? this.webRtcRenderer.m24468u(renderProps, (AbstractC12189j0.f) renderState, m31742d(), this.videoCaptureHelper, new Function1() { // from class: ep.i0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4402f1.m21415H0(this.f17965a, (C12161d2.b) obj);
                }
            }, enumC7360l) : this.webRtcRenderer.m24467m(renderProps, (AbstractC12189j0.f) renderState, m31742d(), this.videoCaptureHelper, new Function1() { // from class: ep.j0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4402f1.m21417I0(this.f17967a, (C12161d2.b) obj);
                }
            }, enumC7360l);
        }
        if (renderState instanceof AbstractC12189j0.HolographicTorchDelay) {
            return this.captureRenderer.m24532M(renderProps, (AbstractC12189j0.HolographicTorchDelay) renderState, m31742d(), this.videoCaptureHelper, new Function1() { // from class: ep.k0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4402f1.m21419J0(this.f17969a, (C12161d2.b) obj);
                }
            });
        }
        if (z11) {
            return this.autoClassificationRenderer.m24439i(renderProps, (AbstractC12189j0.AutoClassificationError) renderState, m31742d(), this.videoCaptureHelper, new Function1() { // from class: ep.l0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4402f1.m21423L0(this.f17971a, (C12161d2.b) obj);
                }
            }, enumC7360l);
        }
        if (renderState instanceof AbstractC12189j0.AutoClassificationManualSelect) {
            return this.autoClassificationRenderer.m24440m(renderProps, (AbstractC12189j0.AutoClassificationManualSelect) renderState, m31742d(), this.videoCaptureHelper, new Function1() { // from class: ep.m0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4402f1.m21425M0(this.f18022a, (C12161d2.b) obj);
                }
            }, enumC7360l);
        }
        if (!(renderState instanceof AbstractC12189j0.RestartStep)) {
            throw new C13944l();
        }
        m31742d().m31759m("restart_step", new n(m21488a0(renderProps), null));
        return new InterfaceC12267y3.h(null, 1, null);
    }
}
