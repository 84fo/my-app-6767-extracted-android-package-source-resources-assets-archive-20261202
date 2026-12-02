package p569xo;

import android.content.Context;
import android.view.View;
import androidx.p637lifecycle.AbstractC0704m;
import androidx.p637lifecycle.C0718t;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import com.withpersona.sdk2.inquiry.tracking.model.GovIdCaptureButtonType;
import com.withpersona.sdk2.inquiry.tracking.model.GovIdCaptureState;
import com.withpersona.sdk2.inquiry.tracking.model.GovernmentIdButtonEventData;
import com.withpersona.sdk2.inquiry.tracking.model.GovernmentIdStateEventData;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.io.File;
import kr.C7349a0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.C1061z0;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p226jq.C6905b;
import p227jr.C6915c;
import p261l2.C7418b;
import p313nn.InterfaceC8801k;
import p313nn.ViewEnvironment;
import p509vo.AbstractC12189j0;
import p509vo.C12143a;
import p509vo.C12152b3;
import p509vo.C12177g3;
import p509vo.EnumC12183i;
import p509vo.IdConfig;
import p509vo.InterfaceC12267y3;
import p509vo.OverlayAssets;
import p538wn.C12634b;
import p571xq.C12928g;
import p628zn.EnumC13875a;
import p634zt.C13927a;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import sn.C11009a1;
import sn.C11029h0;
import sn.C11034j;
import sn.C11036j1;
import sn.C11057t0;
import sn.C11062w;
import sn.C11069z0;
import sn.InterfaceC11031i;
import sn.InterfaceC11066y;
import tn.C11418k;

/* JADX INFO: renamed from: xo.u */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00101\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u0016\u00104\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R*\u0010:\u001a\u0016\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u0012\u0018\u000105j\u0004\u0018\u0001`78\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u001e\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010@\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010.R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010K\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u001e\u0010M\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010=¨\u0006N"}, m29992d2 = {"Lxo/u;", "Lnn/k;", "Lvo/y3$b;", "Landroid/content/Context;", "context", "Lxo/w;", "viewController", "Lsn/i;", "cameraController", "Lsn/h0;", "governmentIdFeed", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "trackingEventsLogger", "<init>", "(Landroid/content/Context;Lxo/w;Lsn/i;Lsn/h0;Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;)V", "rendering", "Lnn/z;", "viewEnvironment", BuildConfig.FLAVOR, "t", "(Lvo/y3$b;Lnn/z;)V", BuildConfig.FLAVOR, "maxRecordingLengthMs", "A", "(Lvo/y3$b;J)V", "Landroidx/lifecycle/m;", "lifecycleScope", "s", "(Lvo/y3$b;Landroidx/lifecycle/m;J)V", "r", "()V", BuildConfig.FLAVOR, "q", "()Z", "b", "Landroid/content/Context;", "c", "Lxo/w;", "d", "Lsn/i;", "e", "Lsn/h0;", "f", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "Lav/d2;", "g", "Lav/d2;", "currentCaptureJob", "h", "maxRecordingLimitJob", "i", "Z", "currentHolographicTorchEnabled", "Lkotlin/Function1;", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/governmentid/CameraErrorHandler;", "j", "Lkotlin/jvm/functions/Function1;", "currentErrorHandler", "Lkotlin/Function0;", "k", "Lkotlin/jvm/functions/Function0;", "permissionChangedHandler", "l", "cameraStateListenerJob", BuildConfig.FLAVOR, "m", "Ljava/lang/Integer;", "lastAutoCaptureRulesId", "Lvo/d3$e;", "n", "Lvo/d3$e;", "lastLoggedIdleSide", "o", "I", "statusBarColor", "p", "currentPermissionChangedHandler", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12906u implements InterfaceC8801k<InterfaceC12267y3.b> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC12908w viewController;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11031i cameraController;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C11029h0 governmentIdFeed;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final TrackingEventsLogger trackingEventsLogger;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public InterfaceC0965d2 currentCaptureJob;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public InterfaceC0965d2 maxRecordingLimitJob;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean currentHolographicTorchEnabled;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Function1<? super Throwable, Unit> currentErrorHandler;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> permissionChangedHandler;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    public InterfaceC0965d2 cameraStateListenerJob;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    public Integer lastAutoCaptureRulesId;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    public IdConfig.e lastLoggedIdleSide;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final int statusBarColor;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> currentPermissionChangedHandler;

    /* JADX INFO: renamed from: xo.u$a */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"xo/u$a", "Landroidx/lifecycle/f;", "Landroidx/lifecycle/s;", "owner", BuildConfig.FLAVOR, "onResume", "(Landroidx/lifecycle/s;)V", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements InterfaceC0690f {
        public a() {
        }

        /* JADX INFO: renamed from: b */
        public static final void m49427b(C12906u c12906u) {
            Function0 function0 = c12906u.currentPermissionChangedHandler;
            if (function0 != null) {
                function0.invoke();
            }
            c12906u.m49423r();
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onCreate(InterfaceC0716s interfaceC0716s) {
            super.onCreate(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onDestroy(InterfaceC0716s interfaceC0716s) {
            super.onDestroy(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onPause(InterfaceC0716s interfaceC0716s) {
            super.onPause(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onResume(InterfaceC0716s owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            View root = C12906u.this.viewController.getRoot();
            final C12906u c12906u = C12906u.this;
            root.post(new Runnable() { // from class: xo.t
                @Override // java.lang.Runnable
                public final void run() {
                    C12906u.a.m49427b(c12906u);
                }
            });
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onStart(InterfaceC0716s interfaceC0716s) {
            super.onStart(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onStop(InterfaceC0716s interfaceC0716s) {
            super.onStop(interfaceC0716s);
        }
    }

    /* JADX INFO: renamed from: xo.u$b */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m29992d2 = {"xo/u$b", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", BuildConfig.FLAVOR, "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v8) {
            Intrinsics.checkNotNullParameter(v8, "v");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v8) {
            Intrinsics.checkNotNullParameter(v8, "v");
            InterfaceC0965d2 interfaceC0965d2 = C12906u.this.maxRecordingLimitJob;
            if (interfaceC0965d2 != null) {
                InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
            }
            C12906u.this.maxRecordingLimitJob = null;
        }
    }

    /* JADX INFO: renamed from: xo.u$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f47369a;

        static {
            int[] iArr = new int[EnumC12183i.values().length];
            try {
                iArr[EnumC12183i.K0000.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f47369a = iArr;
        }
    }

    /* JADX INFO: renamed from: xo.u$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner$registerCameraStateListener$1", m26366f = "CameraScreenRunner.kt", m26367l = {363}, m26368m = "invokeSuspend")
    public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f47370t;

        /* JADX INFO: renamed from: xo.u$d$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12906u f47372a;

            public a(C12906u c12906u) {
                this.f47372a = c12906u;
            }

            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(InterfaceC11066y interfaceC11066y, InterfaceC4681b<? super Unit> interfaceC4681b) {
                Function1 function1;
                if (interfaceC11066y instanceof InterfaceC11066y.Ready) {
                    TrackingEventsLogger.logCameraInfoEvent$default(this.f47372a.trackingEventsLogger, C11062w.m43560a(this.f47372a.cameraController.mo43374f()), false, 2, null);
                } else if (Intrinsics.m30301c(interfaceC11066y, InterfaceC11066y.b.f40984a)) {
                    Function1 function2 = this.f47372a.currentErrorHandler;
                    if (function2 != null) {
                        function2.invoke(new C11036j1());
                    }
                } else if (interfaceC11066y instanceof InterfaceC11066y.Closed) {
                    InterfaceC11066y.Closed closed = (InterfaceC11066y.Closed) interfaceC11066y;
                    if (closed.getWasRecordingInterrupted() && (function1 = this.f47372a.currentErrorHandler) != null) {
                        function1.invoke(new C11069z0(closed.getIsClosedDueToBadCameraConfiguration()));
                    }
                }
                return Unit.f28062a;
            }
        }

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C12906u.this.new d(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f47370t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3920h<InterfaceC11066y> interfaceC3920hM43475a = C11034j.m43475a(C12906u.this.cameraController.mo43370b());
                a aVar = new a(C12906u.this);
                this.f47370t = 1;
                if (interfaceC3920hM43475a.collect(aVar, this) == objM24843e) {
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

    /* JADX INFO: renamed from: xo.u$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner$setupMaxRecordingLimitJobIfNeeded$1", m26366f = "CameraScreenRunner.kt", m26367l = {329, 337}, m26368m = "invokeSuspend")
    public static final class e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f47373t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ long f47374u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C12906u f47375v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ InterfaceC12267y3.b f47376w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j10, C12906u c12906u, InterfaceC12267y3.b bVar, InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f47374u = j10;
            this.f47375v = c12906u;
            this.f47376w = bVar;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new e(this.f47374u, this.f47375v, this.f47376w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0075  */
        /* JADX WARN: Code duplicated, block: B:28:0x009f  */
        /* JADX WARN: Code duplicated, block: B:31:0x00e1  */
        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object value;
            Function1 function1;
            C12906u c12906u;
            InterfaceC12267y3.b bVar;
            C12906u c12906u2;
            InterfaceC12267y3.b bVar2;
            Throwable thM52694e;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f47373t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                long j10 = this.f47374u;
                this.f47373t = 1;
                if (C1061z0.m5964b(j10, this) != objM24843e) {
                }
                return objM24843e;
            }
            if (i10 == 1) {
                C13947o.m52701b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                value = ((C13946n) obj).getValue();
            }
            c12906u = this.f47375v;
            bVar = this.f47376w;
            if (C13946n.m52697h(value)) {
                ((File) value).delete();
                TrackingEventsLogger.logVideoStopEvent$default(c12906u.trackingEventsLogger, "government-id", bVar.getVideoCaptureMethod().toString(), null, null, null, null, false, 124, null);
            }
            c12906u2 = this.f47375v;
            bVar2 = this.f47376w;
            thM52694e = C13946n.m52694e(value);
            if (thM52694e != null) {
                TrackingEventsLogger.logVideoErrorEvent$default(c12906u2.trackingEventsLogger, "government-id", bVar2.getVideoCaptureMethod().toString(), null, C13927a.m52661b(thM52694e), false, 20, null);
            }
            TrackingEventsLogger.logGovernmentIdStateEvent$default(this.f47375v.trackingEventsLogger, new GovernmentIdStateEventData(GovIdCaptureState.RECORDING_TIMED_OUT, null, C12152b3.m46877d0(this.f47376w.getCaptureSide()), null, 8, null), false, 2, null);
            function1 = this.f47375v.currentErrorHandler;
            if (function1 != null) {
                function1.invoke(new C11009a1());
            }
            return Unit.f28062a;
            this.f47375v.maxRecordingLimitJob = null;
            if (this.f47375v.cameraController.mo43370b().getValue() instanceof InterfaceC11066y.Closed) {
                return Unit.f28062a;
            }
            if (this.f47376w.getVideoCaptureMethod() == EnumC13875a.Upload) {
                InterfaceC11031i interfaceC11031i = this.f47375v.cameraController;
                this.f47373t = 2;
                Object objMo43379k = interfaceC11031i.mo43379k(this);
                if (objMo43379k != objM24843e) {
                    value = objMo43379k;
                    c12906u = this.f47375v;
                    bVar = this.f47376w;
                    if (C13946n.m52697h(value)) {
                        ((File) value).delete();
                        TrackingEventsLogger.logVideoStopEvent$default(c12906u.trackingEventsLogger, "government-id", bVar.getVideoCaptureMethod().toString(), null, null, null, null, false, 124, null);
                    }
                    c12906u2 = this.f47375v;
                    bVar2 = this.f47376w;
                    thM52694e = C13946n.m52694e(value);
                    if (thM52694e != null) {
                        TrackingEventsLogger.logVideoErrorEvent$default(c12906u2.trackingEventsLogger, "government-id", bVar2.getVideoCaptureMethod().toString(), null, C13927a.m52661b(thM52694e), false, 20, null);
                    }
                }
                return objM24843e;
            }
            TrackingEventsLogger.logGovernmentIdStateEvent$default(this.f47375v.trackingEventsLogger, new GovernmentIdStateEventData(GovIdCaptureState.RECORDING_TIMED_OUT, null, C12152b3.m46877d0(this.f47376w.getCaptureSide()), null, 8, null), false, 2, null);
            function1 = this.f47375v.currentErrorHandler;
            if (function1 != null) {
                function1.invoke(new C11009a1());
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: xo.u$f */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner$showRendering$2$1", m26366f = "CameraScreenRunner.kt", m26367l = {209}, m26368m = "invokeSuspend")
    public static final class f extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: A */
        public Object f47377A;

        /* JADX INFO: renamed from: B */
        public int f47378B;

        /* JADX INFO: renamed from: C */
        public final /* synthetic */ InterfaceC12267y3.b f47379C;

        /* JADX INFO: renamed from: D */
        public final /* synthetic */ C12906u f47380D;

        /* JADX INFO: renamed from: t */
        public int f47381t;

        /* JADX INFO: renamed from: u */
        public int f47382u;

        /* JADX INFO: renamed from: v */
        public int f47383v;

        /* JADX INFO: renamed from: w */
        public int f47384w;

        /* JADX INFO: renamed from: x */
        public Object f47385x;

        /* JADX INFO: renamed from: y */
        public Object f47386y;

        /* JADX INFO: renamed from: z */
        public Object f47387z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC12267y3.b bVar, C12906u c12906u, InterfaceC4681b<? super f> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f47379C = bVar;
            this.f47380D = c12906u;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new f(this.f47379C, this.f47380D, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((f) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x004a  */
        /* JADX WARN: Code duplicated, block: B:12:0x0066 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:13:0x0067  */
        /* JADX WARN: Code duplicated, block: B:16:0x006e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0067 -> B:14:0x0068). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gu.AbstractC6004a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = p140fu.C5447c.m24843e()
                int r1 = r10.f47378B
                r2 = 0
                r3 = 1
                if (r1 == 0) goto L32
                if (r1 != r3) goto L2a
                int r1 = r10.f47382u
                int r4 = r10.f47381t
                java.lang.Object r5 = r10.f47377A
                java.util.ArrayList r5 = (java.util.ArrayList) r5
                java.lang.Object r6 = r10.f47387z
                java.util.ArrayList r6 = (java.util.ArrayList) r6
                java.lang.Object r7 = r10.f47386y
                vo.y3$b r7 = (p509vo.InterfaceC12267y3.b) r7
                java.lang.Object r8 = r10.f47385x
                xo.u r8 = (p569xo.C12906u) r8
                p634zt.C13947o.m52701b(r11)
                zt.n r11 = (p634zt.C13946n) r11
                java.lang.Object r11 = r11.getValue()
                goto L68
            L2a:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L32:
                p634zt.C13947o.m52701b(r11)
                vo.y3$b r11 = r10.f47379C
                int r11 = r11.getRemainingCaptureCount()
                xo.u r1 = r10.f47380D
                vo.y3$b r4 = r10.f47379C
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>(r11)
                r8 = r1
                r1 = r2
                r7 = r4
                r4 = r11
            L48:
                if (r1 >= r4) goto L8b
                sn.i r11 = p569xo.C12906u.m49406h(r8)
                r10.f47385x = r8
                r10.f47386y = r7
                r10.f47387z = r5
                r10.f47377A = r5
                r10.f47381t = r4
                r10.f47382u = r1
                r10.f47383v = r1
                r10.f47384w = r2
                r10.f47378B = r3
                java.lang.Object r11 = r11.mo43375g(r10)
                if (r11 != r0) goto L67
                return r0
            L67:
                r6 = r5
            L68:
                java.lang.Throwable r9 = p634zt.C13946n.m52694e(r11)
                if (r9 != 0) goto L7a
                java.io.File r11 = (java.io.File) r11
                java.lang.String r11 = r11.getAbsolutePath()
                r5.add(r11)
                int r1 = r1 + r3
                r5 = r6
                goto L48
            L7a:
                boolean r11 = r9 instanceof p483un.C11826o0
                if (r11 == 0) goto L81
                kotlin.Unit r11 = p638kotlin.Unit.f28062a
                return r11
            L81:
                kotlin.jvm.functions.Function1 r11 = r7.m47433E()
                r11.invoke(r9)
                kotlin.Unit r11 = p638kotlin.Unit.f28062a
                return r11
            L8b:
                xo.u r11 = r10.f47380D
                xo.w r11 = p569xo.C12906u.m49411m(r11)
                r11.mo49395f()
                vo.y3$b r11 = r10.f47379C
                kotlin.jvm.functions.Function2 r11 = r11.m47470y()
                xo.u r0 = r10.f47380D
                sn.i r0 = p569xo.C12906u.m49406h(r0)
                sn.v r0 = r0.mo43374f()
                r11.invoke(r5, r0)
                kotlin.Unit r11 = p638kotlin.Unit.f28062a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: p569xo.C12906u.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: xo.u$g */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner$showRendering$6", m26366f = "CameraScreenRunner.kt", m26367l = {249, 257}, m26368m = "invokeSuspend")
    public static final class g extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: A */
        public int f47388A;

        /* JADX INFO: renamed from: B */
        public final /* synthetic */ InterfaceC12267y3.b f47389B;

        /* JADX INFO: renamed from: C */
        public final /* synthetic */ C12906u f47390C;

        /* JADX INFO: renamed from: t */
        public int f47391t;

        /* JADX INFO: renamed from: u */
        public int f47392u;

        /* JADX INFO: renamed from: v */
        public int f47393v;

        /* JADX INFO: renamed from: w */
        public int f47394w;

        /* JADX INFO: renamed from: x */
        public Object f47395x;

        /* JADX INFO: renamed from: y */
        public Object f47396y;

        /* JADX INFO: renamed from: z */
        public Object f47397z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC12267y3.b bVar, C12906u c12906u, InterfaceC4681b<? super g> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f47389B = bVar;
            this.f47390C = c12906u;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new g(this.f47389B, this.f47390C, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((g) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x004f  */
        /* JADX WARN: Code duplicated, block: B:15:0x006a  */
        /* JADX WARN: Code duplicated, block: B:18:0x0074  */
        /* JADX WARN: Code duplicated, block: B:19:0x007b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x006a -> B:16:0x006e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gu.AbstractC6004a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = p140fu.C5447c.m24843e()
                int r1 = r11.f47388A
                r2 = 0
                r3 = 2
                r4 = 0
                r5 = 1
                if (r1 == 0) goto L3b
                if (r1 == r5) goto L21
                if (r1 != r3) goto L19
                java.lang.Object r0 = r11.f47395x
                java.util.List r0 = (java.util.List) r0
                p634zt.C13947o.m52701b(r12)
                goto La2
            L19:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L21:
                int r1 = r11.f47392u
                int r6 = r11.f47391t
                java.lang.Object r7 = r11.f47397z
                java.util.ArrayList r7 = (java.util.ArrayList) r7
                java.lang.Object r8 = r11.f47396y
                java.util.ArrayList r8 = (java.util.ArrayList) r8
                java.lang.Object r9 = r11.f47395x
                xo.u r9 = (p569xo.C12906u) r9
                p634zt.C13947o.m52701b(r12)
                zt.n r12 = (p634zt.C13946n) r12
                java.lang.Object r12 = r12.getValue()
                goto L6e
            L3b:
                p634zt.C13947o.m52701b(r12)
                vo.y3$b r12 = r11.f47389B
                int r12 = r12.getRemainingCaptureCount()
                xo.u r1 = r11.f47390C
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>(r12)
                r9 = r1
                r1 = r2
            L4d:
                if (r1 >= r12) goto L83
                sn.i r7 = p569xo.C12906u.m49406h(r9)
                r11.f47395x = r9
                r11.f47396y = r6
                r11.f47397z = r6
                r11.f47391t = r12
                r11.f47392u = r1
                r11.f47393v = r1
                r11.f47394w = r2
                r11.f47388A = r5
                java.lang.Object r7 = r7.mo43375g(r11)
                if (r7 != r0) goto L6a
                goto La0
            L6a:
                r8 = r6
                r6 = r12
                r12 = r7
                r7 = r8
            L6e:
                java.lang.Throwable r10 = p634zt.C13946n.m52694e(r12)
                if (r10 != 0) goto L7b
                java.io.File r12 = (java.io.File) r12
                java.lang.String r12 = r12.getAbsolutePath()
                goto L7c
            L7b:
                r12 = r4
            L7c:
                r7.add(r12)
                int r1 = r1 + r5
                r12 = r6
                r6 = r8
                goto L4d
            L83:
                xo.u r12 = r11.f47390C
                xo.w r12 = p569xo.C12906u.m49411m(r12)
                r12.mo49395f()
                xo.u r12 = r11.f47390C
                xo.w r12 = p569xo.C12906u.m49411m(r12)
                r11.f47395x = r6
                r11.f47396y = r4
                r11.f47397z = r4
                r11.f47388A = r3
                java.lang.Object r12 = r12.mo49393d(r11)
                if (r12 != r0) goto La1
            La0:
                return r0
            La1:
                r0 = r6
            La2:
                vo.y3$b r12 = r11.f47389B
                kotlin.jvm.functions.Function2 r12 = r12.m47449d()
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                java.util.List r0 = p638kotlin.collections.CollectionsKt.m30030a0(r0)
                xo.u r1 = r11.f47390C
                sn.i r1 = p569xo.C12906u.m49406h(r1)
                sn.v r1 = r1.mo43374f()
                r12.invoke(r0, r1)
                kotlin.Unit r12 = p638kotlin.Unit.f28062a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: p569xo.C12906u.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: xo.u$h */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner$showRendering$8", m26366f = "CameraScreenRunner.kt", m26367l = {271}, m26368m = "invokeSuspend")
    public static final class h extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f47398t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ InterfaceC12267y3.b f47400v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC12267y3.b bVar, InterfaceC4681b<? super h> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f47400v = bVar;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C12906u.this.new h(this.f47400v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((h) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f47398t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC11031i interfaceC11031i = C12906u.this.cameraController;
                this.f47398t = 1;
                Object objMo43379k = interfaceC11031i.mo43379k(this);
                if (objMo43379k == objM24843e) {
                    return objM24843e;
                }
                value = objMo43379k;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                value = ((C13946n) obj).getValue();
            }
            InterfaceC12267y3.b bVar = this.f47400v;
            C12906u c12906u = C12906u.this;
            if (C13946n.m52697h(value)) {
                bVar.m47434F().invoke((File) value, c12906u.cameraController.mo43374f());
                TrackingEventsLogger.logVideoStopEvent$default(c12906u.trackingEventsLogger, "government-id", bVar.getVideoCaptureMethod().toString(), null, null, null, null, false, 124, null);
            }
            C12906u c12906u2 = C12906u.this;
            InterfaceC12267y3.b bVar2 = this.f47400v;
            Throwable thM52694e = C13946n.m52694e(value);
            if (thM52694e != null) {
                TrackingEventsLogger.logVideoErrorEvent$default(c12906u2.trackingEventsLogger, "government-id", bVar2.getVideoCaptureMethod().toString(), null, C13927a.m52661b(thM52694e), false, 20, null);
                if (!(thM52694e instanceof C11057t0)) {
                    bVar2.m47432D().invoke(thM52694e);
                }
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: xo.u$i */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner$startLocalVideoCaptureIfNeeded$1", m26366f = "CameraScreenRunner.kt", m26367l = {MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE}, m26368m = "invokeSuspend")
    public static final class i extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f47401t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ InterfaceC12267y3.b f47403v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ AbstractC0704m f47404w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ long f47405x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC12267y3.b bVar, AbstractC0704m abstractC0704m, long j10, InterfaceC4681b<? super i> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f47403v = bVar;
            this.f47404w = abstractC0704m;
            this.f47405x = j10;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C12906u.this.new i(this.f47403v, this.f47404w, this.f47405x, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((i) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objMo43377i;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f47401t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC11031i interfaceC11031i = C12906u.this.cameraController;
                this.f47401t = 1;
                objMo43377i = interfaceC11031i.mo43377i(this);
                if (objMo43377i == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                objMo43377i = ((C13946n) obj).getValue();
            }
            C12906u c12906u = C12906u.this;
            InterfaceC12267y3.b bVar = this.f47403v;
            AbstractC0704m abstractC0704m = this.f47404w;
            long j10 = this.f47405x;
            if (C13946n.m52697h(objMo43377i)) {
                if (((Boolean) objMo43377i).booleanValue()) {
                    c12906u.m49424s(bVar, abstractC0704m, j10);
                }
                TrackingEventsLogger.logVideoStartEvent$default(c12906u.trackingEventsLogger, "government-id", bVar.getVideoCaptureMethod().toString(), null, false, 12, null);
            }
            C12906u c12906u2 = C12906u.this;
            InterfaceC12267y3.b bVar2 = this.f47403v;
            Throwable thM52694e = C13946n.m52694e(objMo43377i);
            if (thM52694e != null) {
                TrackingEventsLogger.logVideoErrorEvent$default(c12906u2.trackingEventsLogger, "government-id", bVar2.getVideoCaptureMethod().toString(), null, C13927a.m52661b(thM52694e), false, 20, null);
            }
            return Unit.f28062a;
        }
    }

    public C12906u(@NotNull Context context, @NotNull InterfaceC12908w viewController, @NotNull InterfaceC11031i cameraController, @NotNull C11029h0 governmentIdFeed, @NotNull TrackingEventsLogger trackingEventsLogger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewController, "viewController");
        Intrinsics.checkNotNullParameter(cameraController, "cameraController");
        Intrinsics.checkNotNullParameter(governmentIdFeed, "governmentIdFeed");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        this.context = context;
        this.viewController = viewController;
        this.cameraController = cameraController;
        this.governmentIdFeed = governmentIdFeed;
        this.trackingEventsLogger = trackingEventsLogger;
        this.statusBarColor = C7418b.m30983c(context, C6905b.f27202a);
        viewController.mo49391a();
        C12928g.m49504i(context).mo3649a().mo3678a(new a());
        m49423r();
        viewController.getRoot().addOnAttachStateChangeListener(new b());
    }

    /* JADX INFO: renamed from: u */
    public static final Unit m49415u(C12906u c12906u, boolean z10) {
        TrackingEventsLogger.logGovernmentIdButtonClickEvent$default(c12906u.trackingEventsLogger, new GovernmentIdButtonEventData(GovIdCaptureButtonType.FLASH, null, 2, null), false, 2, null);
        c12906u.cameraController.mo43369a(z10);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: v */
    public static final Unit m49416v(C12906u c12906u, InterfaceC12267y3.b bVar, AbstractC0704m abstractC0704m) {
        boolean zM49422q = c12906u.m49422q();
        TrackingEventsLogger.logGovernmentIdButtonClickEvent$default(c12906u.trackingEventsLogger, new GovernmentIdButtonEventData(GovIdCaptureButtonType.SHUTTER, null, 2, null), false, 2, null);
        if (!zM49422q) {
            c12906u.m49421A(bVar, bVar.getMaxRecordingLengthMs());
            bVar.m47469x().invoke();
            c12906u.currentCaptureJob = C0997k.m5804d(abstractC0704m, C0979g1.m5663c(), null, new f(bVar, c12906u, null), 2, null);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: w */
    public static final Unit m49417w(C12906u c12906u) {
        TrackingEventsLogger.logGovernmentIdButtonClickEvent$default(c12906u.trackingEventsLogger, new GovernmentIdButtonEventData(GovIdCaptureButtonType.CAPTURE_TIPS, null, 2, null), false, 2, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: x */
    public static final Unit m49418x(C12906u c12906u) {
        c12906u.cameraController.mo43372d();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: y */
    public static final void m49419y(C12906u c12906u, View view) {
        c12906u.cameraController.mo43372d();
    }

    /* JADX INFO: renamed from: z */
    public static final Unit m49420z(C12906u c12906u) {
        C12634b.m48298a(c12906u.governmentIdFeed, c12906u.cameraController, c12906u.viewController.mo49392b());
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: A */
    public final void m49421A(InterfaceC12267y3.b rendering, long maxRecordingLengthMs) {
        if (rendering.getVideoCaptureMethod() == EnumC13875a.Upload) {
            AbstractC0704m abstractC0704mM3722a = C0718t.m3722a(C12928g.m49504i(this.context));
            C0997k.m5804d(abstractC0704mM3722a, C0979g1.m5663c(), null, new i(rendering, abstractC0704mM3722a, maxRecordingLengthMs, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: q */
    public final boolean m49422q() {
        InterfaceC0965d2 interfaceC0965d2 = this.currentCaptureJob;
        return interfaceC0965d2 != null && interfaceC0965d2.mo5574b();
    }

    /* JADX INFO: renamed from: r */
    public final void m49423r() {
        InterfaceC0965d2 interfaceC0965d2 = this.cameraStateListenerJob;
        if (interfaceC0965d2 != null) {
            InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
        }
        this.cameraStateListenerJob = C0997k.m5804d(C0718t.m3722a(C12928g.m49504i(this.context)), null, null, new d(null), 3, null);
    }

    /* JADX INFO: renamed from: s */
    public final void m49424s(InterfaceC12267y3.b rendering, AbstractC0704m lifecycleScope, long maxRecordingLengthMs) {
        InterfaceC0965d2 interfaceC0965d2 = this.maxRecordingLimitJob;
        if (interfaceC0965d2 != null) {
            InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
        }
        this.maxRecordingLimitJob = C0997k.m5804d(lifecycleScope, C0979g1.m5662b(), null, new e(maxRecordingLengthMs, this, rendering, null), 2, null);
    }

    @Override // p313nn.InterfaceC8801k
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void mo21782a(@NotNull final InterfaceC12267y3.b rendering, @NotNull ViewEnvironment viewEnvironment) {
        InterfaceC0965d2 interfaceC0965d2;
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
        final AbstractC0704m abstractC0704mM3722a = C0718t.m3722a(C12928g.m49504i(this.context));
        if (this.lastLoggedIdleSide != rendering.getCaptureSide()) {
            this.lastLoggedIdleSide = rendering.getCaptureSide();
            TrackingEventsLogger.logGovernmentIdStateEvent$default(this.trackingEventsLogger, new GovernmentIdStateEventData(GovIdCaptureState.IDLE, null, C12152b3.m46877d0(rendering.getCaptureSide()), null, 8, null), false, 2, null);
        }
        this.cameraController.mo43378j();
        if (rendering.getHolographicTorchEnabled() != this.currentHolographicTorchEnabled) {
            this.currentHolographicTorchEnabled = rendering.getHolographicTorchEnabled();
            this.cameraController.mo43369a(rendering.getHolographicTorchEnabled());
        }
        if (C12909x.m49433b(rendering)) {
            m49424s(rendering, abstractC0704mM3722a, rendering.getMaxRecordingLengthMs());
        }
        this.cameraController.mo43373e(rendering.getEnableAnalyzer());
        C6915c.m29019b(viewEnvironment, this.context, this.statusBarColor);
        Integer num = this.lastAutoCaptureRulesId;
        int autoCaptureRulesId = rendering.getAutoCaptureRulesId();
        if (num == null || num.intValue() != autoCaptureRulesId) {
            this.governmentIdFeed.m43466o(C12907v.m49430b(rendering.getCaptureSide()), rendering.m47450e(), C7218o.m30201d(new C11418k()), c.f47369a[rendering.getDesignVersion().ordinal()] == 1);
            this.lastAutoCaptureRulesId = Integer.valueOf(rendering.getAutoCaptureRulesId());
        }
        this.currentErrorHandler = rendering.m47432D();
        this.permissionChangedHandler = rendering.m47459n();
        InterfaceC12908w interfaceC12908w = this.viewController;
        String message = rendering.getMessage();
        String scanInstructions = rendering.getScanInstructions();
        String disclaimer = rendering.getDisclaimer();
        String str = rendering.getCom.withpersona.sdk2.inquiry.network.dto.ui.components.Title.type java.lang.String();
        String description = rendering.getDescription();
        String hintText = rendering.getHintText();
        InterfaceC12267y3.b.a captureButtonState = (rendering.getCaptureButtonState() != InterfaceC12267y3.b.a.Enabled || rendering.getIsEnabled()) ? rendering.getCaptureButtonState() : InterfaceC12267y3.b.a.Disabled;
        IdConfig.e captureSide = rendering.getCaptureSide();
        InterfaceC12267y3.f overlay = rendering.getOverlay();
        OverlayAssets overlayAssetsM47167b = C12177g3.m47167b(this.context, rendering.getOverlay(), rendering.getCaptureSide());
        NextStep.GovernmentId.AssetConfig.CapturePage assetConfig = rendering.getAssetConfig();
        interfaceC12908w.mo49394e(message, scanInstructions, disclaimer, str, description, hintText, captureButtonState, captureSide, overlay, overlayAssetsM47167b, assetConfig != null ? C12143a.m46835a(assetConfig, rendering.getIdClass(), rendering.getCaptureSide()) : null, C12909x.m49432a(rendering), rendering.getShowFinalizeUi(), rendering.getNavigationState(), rendering.getNavBarTitle(), rendering.getCaptureTips(), rendering.getAssetConfig(), rendering.getPlaySideTransition(), rendering.m47453h(), rendering.m47460o(), new Function1() { // from class: xo.n
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12906u.m49415u(this.f47343a, ((Boolean) obj).booleanValue());
            }
        }, new Function0() { // from class: xo.o
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12906u.m49416v(this.f47344a, rendering, abstractC0704mM3722a);
            }
        }, new Function0() { // from class: xo.p
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12906u.m49417w(this.f47347a);
            }
        }, new Function0() { // from class: xo.q
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12906u.m49418x(this.f47348a);
            }
        }, rendering.getStyles(), rendering.getWatermarkText());
        this.cameraController.getPreviewView().setOnClickListener(new View.OnClickListener() { // from class: xo.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C12906u.m49419y(this.f47349a, view);
            }
        });
        if (rendering.getAutoCapturing() && !m49422q()) {
            m49421A(rendering, rendering.getMaxRecordingLengthMs());
            this.currentCaptureJob = C0997k.m5804d(abstractC0704mM3722a, C0979g1.m5663c(), null, new g(rendering, this, null), 2, null);
        }
        C7349a0.m30798b(this.cameraController.getPreviewView(), new Function0() { // from class: xo.s
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12906u.m49420z(this.f47350a);
            }
        });
        if (((rendering.getState() instanceof AbstractC12189j0.f) || rendering.getFinalizeLocalVideo()) && (interfaceC0965d2 = this.maxRecordingLimitJob) != null) {
            InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
        }
        if (rendering.getFinalizeLocalVideo()) {
            C0997k.m5804d(abstractC0704mM3722a, C0979g1.m5663c(), null, new h(rendering, null), 2, null);
        }
    }
}
