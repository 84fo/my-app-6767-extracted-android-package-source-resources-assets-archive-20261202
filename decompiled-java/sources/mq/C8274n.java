package mq;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.p637lifecycle.AbstractC0704m;
import androidx.p637lifecycle.C0718t;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.selfie.view.OldSelfieOverlayView;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import com.withpersona.sdk2.inquiry.tracking.model.SelfieCaptureState;
import com.withpersona.sdk2.inquiry.tracking.model.SelfieCaptureStateEventData;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.InterfaceC6009f;
import ir.C6663a;
import java.io.File;
import kr.C7355g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1015n2;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.C1061z0;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p226jq.C6905b;
import p226jq.C6910g;
import p227jr.C6915c;
import p261l2.C7418b;
import p313nn.InterfaceC8801k;
import p313nn.ViewEnvironment;
import p345oq.C9756a;
import p483un.C11826o0;
import p571xq.C12928g;
import p572xr.C12960c;
import p603yr.C13381h0;
import p634zt.C13944l;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;
import p638kotlin.text.StringsKt;
import sn.C11009a1;
import sn.C11012b1;
import sn.C11034j;
import sn.C11036j1;
import sn.C11057t0;
import sn.C11069z0;
import sn.InterfaceC11031i;
import sn.InterfaceC11066y;

/* JADX INFO: renamed from: mq.n */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001c\u001a\u00020\r*\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010 \u001a\u00020\u001f*\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R*\u00103\u001a\u0016\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\r\u0018\u00010.j\u0004\u0018\u0001`08\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001e\u00107\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00109\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010,R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006>"}, m29992d2 = {"Lmq/n;", "Lnn/k;", "Lmq/q5$d$c;", "Loq/a;", "binding", "Lsn/i;", "cameraController", "Lsn/b1;", "selfieDirectionFeed", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "trackingEventsLogger", "<init>", "(Loq/a;Lsn/i;Lsn/b1;Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;)V", BuildConfig.FLAVOR, "v", "()V", "rendering", "Lnn/z;", "viewEnvironment", "w", "(Lmq/q5$d$c;Lnn/z;)V", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;", "styles", "u", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;)V", "Landroid/widget/TextView;", BuildConfig.FLAVOR, "scale", "s", "(Landroid/widget/TextView;F)V", "Lmq/q5$d$c$c;", "Lcom/withpersona/sdk2/inquiry/selfie/view/OldSelfieOverlayView$b;", "H", "(Lmq/q5$d$c$c;)Lcom/withpersona/sdk2/inquiry/selfie/view/OldSelfieOverlayView$b;", "b", "Loq/a;", "c", "Lsn/i;", "d", "Lsn/b1;", "e", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "Lav/d2;", "f", "Lav/d2;", "maxRecordingLimitJob", "Lkotlin/Function1;", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/selfie/CameraErrorHandler;", "g", "Lkotlin/jvm/functions/Function1;", "currentErrorHandler", "Lkotlin/Function0;", "h", "Lkotlin/jvm/functions/Function0;", "permissionChangedHandler", "i", "cameraStateListenerJob", BuildConfig.FLAVOR, "j", "I", "confirmConst", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8274n implements InterfaceC8801k<C8301q5.d.c> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C9756a binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11031i cameraController;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C11012b1 selfieDirectionFeed;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final TrackingEventsLogger trackingEventsLogger;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public InterfaceC0965d2 maxRecordingLimitJob;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public Function1<? super Throwable, Unit> currentErrorHandler;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> permissionChangedHandler;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public InterfaceC0965d2 cameraStateListenerJob;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final int confirmConst;

    /* JADX INFO: renamed from: mq.n$a */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"mq/n$a", "Landroidx/lifecycle/f;", "Landroidx/lifecycle/s;", "owner", BuildConfig.FLAVOR, "onResume", "(Landroidx/lifecycle/s;)V", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements InterfaceC0690f {
        public a() {
        }

        /* JADX INFO: renamed from: b */
        public static final void m33356b(C8274n c8274n) {
            Function0 function0 = c8274n.permissionChangedHandler;
            if (function0 != null) {
                function0.invoke();
            }
            c8274n.m33347v();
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
            ConstraintLayout constraintLayoutM39096b = C8274n.this.binding.getRoot();
            final C8274n c8274n = C8274n.this;
            constraintLayoutM39096b.post(new Runnable() { // from class: mq.m
                @Override // java.lang.Runnable
                public final void run() {
                    C8274n.a.m33356b(c8274n);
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

    /* JADX INFO: renamed from: mq.n$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f30803a;

        static {
            int[] iArr = new int[C8301q5.d.c.EnumC14160c.values().length];
            try {
                iArr[C8301q5.d.c.EnumC14160c.CLEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.LOOK_LEFT_HINT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.LOOK_RIGHT_HINT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.LOOK_LEFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.LOOK_RIGHT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.LOOK_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.LOOK_DOWN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.COMPLETE_WITH_CAPTURE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.LOOK_UP_HINT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.LOOK_DOWN_HINT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.CENTER_COMPLETE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.LOOK_LEFT_COMPLETE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.LOOK_RIGHT_COMPLETE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.LOOK_UP_COMPLETE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.LOOK_DOWN_COMPLETE.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.FINALIZING.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[C8301q5.d.c.EnumC14160c.COMPLETE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            f30803a = iArr;
        }
    }

    /* JADX INFO: renamed from: mq.n$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.OldCameraScreenRunner$registerCameraStateListener$1", m26366f = "OldCameraScreenRunner.kt", m26367l = {126}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f30804t;

        /* JADX INFO: renamed from: mq.n$c$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C8274n f30806a;

            public a(C8274n c8274n) {
                this.f30806a = c8274n;
            }

            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(InterfaceC11066y interfaceC11066y, InterfaceC4681b<? super Unit> interfaceC4681b) {
                Function1 function1;
                if (Intrinsics.m30301c(interfaceC11066y, InterfaceC11066y.b.f40984a)) {
                    Function1 function2 = this.f30806a.currentErrorHandler;
                    if (function2 != null) {
                        function2.invoke(new C11036j1());
                    }
                } else if (interfaceC11066y instanceof InterfaceC11066y.Closed) {
                    InterfaceC11066y.Closed closed = (InterfaceC11066y.Closed) interfaceC11066y;
                    if (closed.getWasRecordingInterrupted() && (function1 = this.f30806a.currentErrorHandler) != null) {
                        function1.invoke(new C11069z0(closed.getIsClosedDueToBadCameraConfiguration()));
                    }
                }
                return Unit.f28062a;
            }
        }

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C8274n.this.new c(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f30804t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3920h<InterfaceC11066y> interfaceC3920hM43475a = C11034j.m43475a(C8274n.this.cameraController.mo43370b());
                a aVar = new a(C8274n.this);
                this.f30804t = 1;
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

    /* JADX INFO: renamed from: mq.n$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.OldCameraScreenRunner$showRendering$1$1", m26366f = "OldCameraScreenRunner.kt", m26367l = {236, 238}, m26368m = "invokeSuspend")
    public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f30807t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C8301q5.d.c.b f30809v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ AbstractC0704m f30810w;

        /* JADX INFO: renamed from: mq.n$d$a */
        @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lsn/y;", "it", BuildConfig.FLAVOR, "<anonymous>", "(Lsn/y;)Z"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.OldCameraScreenRunner$showRendering$1$1$1", m26366f = "OldCameraScreenRunner.kt", m26367l = {}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<InterfaceC11066y, InterfaceC4681b<? super Boolean>, Object> {

            /* JADX INFO: renamed from: t */
            public int f30811t;

            /* JADX INFO: renamed from: u */
            public /* synthetic */ Object f30812u;

            public a(InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                a aVar = new a(interfaceC4681b);
                aVar.f30812u = obj;
                return aVar;
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                InterfaceC11066y interfaceC11066y = (InterfaceC11066y) this.f30812u;
                C5447c.m24843e();
                if (this.f30811t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return C6005b.m26361a(!(interfaceC11066y instanceof InterfaceC11066y.Ready));
            }

            @Override // p638kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC11066y interfaceC11066y, InterfaceC4681b<? super Boolean> interfaceC4681b) {
                return ((a) create(interfaceC11066y, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX INFO: renamed from: mq.n$d$b */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.OldCameraScreenRunner$showRendering$1$1$2", m26366f = "OldCameraScreenRunner.kt", m26367l = {240}, m26368m = "invokeSuspend")
        public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f30813t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C8301q5.d.c.b f30814u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ C8274n f30815v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ AbstractC0704m f30816w;

            /* JADX INFO: renamed from: mq.n$d$b$a */
            @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
            @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.OldCameraScreenRunner$showRendering$1$1$2$1$1", m26366f = "OldCameraScreenRunner.kt", m26367l = {245, 249}, m26368m = "invokeSuspend")
            public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

                /* JADX INFO: renamed from: t */
                public int f30817t;

                /* JADX INFO: renamed from: u */
                public final /* synthetic */ C8301q5.d.c.b f30818u;

                /* JADX INFO: renamed from: v */
                public final /* synthetic */ C8274n f30819v;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(C8301q5.d.c.b bVar, C8274n c8274n, InterfaceC4681b<? super a> interfaceC4681b) {
                    super(2, interfaceC4681b);
                    this.f30818u = bVar;
                    this.f30819v = c8274n;
                }

                @Override // gu.AbstractC6004a
                public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                    return new a(this.f30818u, this.f30819v, interfaceC4681b);
                }

                @Override // p638kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                    return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
                }

                /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
                
                    if (r12 == r0) goto L19;
                 */
                @Override // gu.AbstractC6004a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) {
                    Object objMo43379k;
                    Object objM24843e = C5447c.m24843e();
                    int i10 = this.f30817t;
                    if (i10 == 0) {
                        C13947o.m52701b(obj);
                        long maxRecordingLengthMs = ((C8301q5.d.c.b.g) this.f30818u).getMaxRecordingLengthMs();
                        this.f30817t = 1;
                        if (C1061z0.m5964b(maxRecordingLengthMs, this) != objM24843e) {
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
                        objMo43379k = ((C13946n) obj).getValue();
                    }
                    if (C13946n.m52697h(objMo43379k)) {
                        ((File) objMo43379k).delete();
                    }
                    TrackingEventsLogger.logSelfieCaptureStateEvent$default(this.f30819v.trackingEventsLogger, new SelfieCaptureStateEventData(SelfieCaptureState.RECORDING_TIMED_OUT, "local_video", null, null, 8, null), false, 2, null);
                    Function1 function1 = this.f30819v.currentErrorHandler;
                    if (function1 != null) {
                        function1.invoke(new C11009a1());
                    }
                    return Unit.f28062a;
                    if (this.f30819v.cameraController.mo43370b().getValue() instanceof InterfaceC11066y.Closed) {
                        return Unit.f28062a;
                    }
                    InterfaceC11031i interfaceC11031i = this.f30819v.cameraController;
                    this.f30817t = 2;
                    objMo43379k = interfaceC11031i.mo43379k(this);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C8301q5.d.c.b bVar, C8274n c8274n, AbstractC0704m abstractC0704m, InterfaceC4681b<? super b> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f30814u = bVar;
                this.f30815v = c8274n;
                this.f30816w = abstractC0704m;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new b(this.f30814u, this.f30815v, this.f30816w, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objMo43377i;
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f30813t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    if (((C8301q5.d.c.b.g) this.f30814u).getRecordLocalVideo()) {
                        InterfaceC11031i interfaceC11031i = this.f30815v.cameraController;
                        this.f30813t = 1;
                        objMo43377i = interfaceC11031i.mo43377i(this);
                        if (objMo43377i == objM24843e) {
                            return objM24843e;
                        }
                    }
                    ((C8301q5.d.c.b.g) this.f30814u).m33826d().invoke(this.f30815v.cameraController.mo43374f());
                    return Unit.f28062a;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                objMo43377i = ((C13946n) obj).getValue();
                C8274n c8274n = this.f30815v;
                AbstractC0704m abstractC0704m = this.f30816w;
                C8301q5.d.c.b bVar = this.f30814u;
                if (C13946n.m52697h(objMo43377i) && ((Boolean) objMo43377i).booleanValue()) {
                    InterfaceC0965d2 interfaceC0965d2 = c8274n.maxRecordingLimitJob;
                    if (interfaceC0965d2 != null) {
                        InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
                    }
                    c8274n.maxRecordingLimitJob = C0997k.m5804d(abstractC0704m, C0979g1.m5662b(), null, new a(bVar, c8274n, null), 2, null);
                }
                C8301q5.d.c.b bVar2 = this.f30814u;
                Throwable thM52694e = C13946n.m52694e(objMo43377i);
                if (thM52694e != null) {
                    ((C8301q5.d.c.b.g) bVar2).m33825c().invoke(thM52694e);
                }
                ((C8301q5.d.c.b.g) this.f30814u).m33826d().invoke(this.f30815v.cameraController.mo43374f());
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C8301q5.d.c.b bVar, AbstractC0704m abstractC0704m, InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f30809v = bVar;
            this.f30810w = abstractC0704m;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C8274n.this.new d(this.f30809v, this.f30810w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0053, code lost:
        
            if (p019av.C0987i.m5707g(r8, r1, r7) == r0) goto L15;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f30807t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3920h interfaceC3920hM19993O = C3924j.m19993O(C8274n.this.cameraController.mo43370b(), new a(null));
                this.f30807t = 1;
                if (C3924j.m20008i(interfaceC3920hM19993O, this) != objM24843e) {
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
            }
            return Unit.f28062a;
            AbstractC1015n2 abstractC1015n2M5663c = C0979g1.m5663c();
            b bVar = new b(this.f30809v, C8274n.this, this.f30810w, null);
            this.f30807t = 2;
        }
    }

    /* JADX INFO: renamed from: mq.n$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.OldCameraScreenRunner$showRendering$1$2", m26366f = "OldCameraScreenRunner.kt", m26367l = {280}, m26368m = "invokeSuspend")
    public static final class e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f30820t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ C8301q5.d.c.b f30821u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C8274n f30822v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C8301q5.d.c.b bVar, C8274n c8274n, InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f30821u = bVar;
            this.f30822v = c8274n;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new e(this.f30821u, this.f30822v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f30820t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                long maxRecordingLengthMs = ((C8301q5.d.c.b.i) this.f30821u).getMaxRecordingLengthMs();
                this.f30820t = 1;
                if (C1061z0.m5964b(maxRecordingLengthMs, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            if (this.f30822v.cameraController.mo43370b().getValue() instanceof InterfaceC11066y.Closed) {
                return Unit.f28062a;
            }
            TrackingEventsLogger.logSelfieCaptureStateEvent$default(this.f30822v.trackingEventsLogger, new SelfieCaptureStateEventData(SelfieCaptureState.RECORDING_TIMED_OUT, "webrtc", null, null, 8, null), false, 2, null);
            Function1 function1 = this.f30822v.currentErrorHandler;
            if (function1 != null) {
                function1.invoke(new C11009a1());
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: mq.n$f */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.OldCameraScreenRunner$showRendering$1$6", m26366f = "OldCameraScreenRunner.kt", m26367l = {400}, m26368m = "invokeSuspend")
    public static final class f extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f30823t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C8301q5.d.c.b f30825v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C8301q5.d.c f30826w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C8301q5.d.c.b bVar, C8301q5.d.c cVar, InterfaceC4681b<? super f> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f30825v = bVar;
            this.f30826w = cVar;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C8274n.this.new f(this.f30825v, this.f30826w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((f) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objMo43379k;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f30823t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC11031i interfaceC11031i = C8274n.this.cameraController;
                this.f30823t = 1;
                objMo43379k = interfaceC11031i.mo43379k(this);
                if (objMo43379k == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                objMo43379k = ((C13946n) obj).getValue();
            }
            C8301q5.d.c.b bVar = this.f30825v;
            if (C13946n.m52697h(objMo43379k)) {
                ((C8301q5.d.c.b.C14158c) bVar).m33811b().invoke((File) objMo43379k);
            }
            C8301q5.d.c cVar = this.f30826w;
            Throwable thM52694e = C13946n.m52694e(objMo43379k);
            if (thM52694e != null && !(thM52694e instanceof C11057t0)) {
                cVar.m33793i().invoke(thM52694e);
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: mq.n$g */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.OldCameraScreenRunner$showRendering$1$takePhoto$1", m26366f = "OldCameraScreenRunner.kt", m26367l = {333}, m26368m = "invokeSuspend")
    public static final class g extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f30827t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C8301q5.d.c.b f30829v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C8301q5.d.c.b bVar, InterfaceC4681b<? super g> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f30829v = bVar;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C8274n.this.new g(this.f30829v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((g) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objMo43375g;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f30827t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC11031i interfaceC11031i = C8274n.this.cameraController;
                this.f30827t = 1;
                objMo43375g = interfaceC11031i.mo43375g(this);
                if (objMo43375g == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                objMo43375g = ((C13946n) obj).getValue();
            }
            C8301q5.d.c.b bVar = this.f30829v;
            if (C13946n.m52697h(objMo43375g)) {
                Function1<String, Unit> function1M33817d = ((C8301q5.d.c.b.C14159d) bVar).m33817d();
                String absolutePath = ((File) objMo43375g).getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                function1M33817d.invoke(absolutePath);
            }
            C8301q5.d.c.b bVar2 = this.f30829v;
            Throwable thM52694e = C13946n.m52694e(objMo43375g);
            if (thM52694e != null && !(thM52694e instanceof C11826o0)) {
                ((C8301q5.d.c.b.C14159d) bVar2).m33816c().invoke(thM52694e);
            }
            return Unit.f28062a;
        }
    }

    public C8274n(@NotNull C9756a binding, @NotNull InterfaceC11031i cameraController, @NotNull C11012b1 selfieDirectionFeed, @NotNull TrackingEventsLogger trackingEventsLogger) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(cameraController, "cameraController");
        Intrinsics.checkNotNullParameter(selfieDirectionFeed, "selfieDirectionFeed");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        this.binding = binding;
        this.cameraController = cameraController;
        this.selfieDirectionFeed = selfieDirectionFeed;
        this.trackingEventsLogger = trackingEventsLogger;
        binding.f36628l.setPreviewView(cameraController.getPreviewView());
        ConstraintLayout constraintLayoutM39096b = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutM39096b, "getRoot(...)");
        C7355g.m30811d(constraintLayoutM39096b, false, false, false, false, 15, null);
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C12928g.m49504i(context).mo3649a().mo3678a(new a());
        m33347v();
        this.confirmConst = Build.VERSION.SDK_INT >= 30 ? 16 : 3;
    }

    /* JADX INFO: renamed from: A */
    public static final void m33322A(C9756a c9756a, AbstractC0704m abstractC0704m, C8274n c8274n, C8301q5.d.c.b bVar, View view) {
        m33348x(c9756a, abstractC0704m, c8274n, bVar);
    }

    /* JADX INFO: renamed from: B */
    public static final void m33323B(C9756a c9756a, final C8301q5.d.c.b bVar, View view) {
        if (c9756a.f36628l.m17644a0()) {
            ((C8301q5.d.c.b.e) bVar).m33820b().invoke();
        } else {
            c9756a.f36628l.m17643X(new Function0() { // from class: mq.l
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8274n.m33324C(bVar);
                }
            });
        }
    }

    /* JADX INFO: renamed from: C */
    public static final Unit m33324C(C8301q5.d.c.b bVar) {
        ((C8301q5.d.c.b.e) bVar).m33820b().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: D */
    public static final Unit m33325D(C8301q5.d.c.b bVar) {
        ((C8301q5.d.c.b.C14158c) bVar).m33812c().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: E */
    public static final Unit m33326E(C8301q5.d.c cVar) {
        cVar.m33792h().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: F */
    public static final Unit m33327F(C8301q5.d.c cVar) {
        cVar.m33794j().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: G */
    public static final void m33328G(AbstractC0704m abstractC0704m, C8274n c8274n, C8301q5.d.c.b bVar) {
        C0997k.m5804d(abstractC0704m, C0979g1.m5663c(), null, c8274n.new g(bVar, null), 2, null);
    }

    /* JADX INFO: renamed from: t */
    public static final void m33346t(TextView textView) {
        textView.setAlpha(1.0f);
        textView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public final void m33347v() {
        InterfaceC0965d2 interfaceC0965d2 = this.cameraStateListenerJob;
        if (interfaceC0965d2 != null) {
            InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
        }
        Context context = this.binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.cameraStateListenerJob = C0997k.m5804d(C0718t.m3722a(C12928g.m49504i(context)), null, null, new c(null), 3, null);
    }

    /* JADX INFO: renamed from: x */
    public static final void m33348x(C9756a c9756a, final AbstractC0704m abstractC0704m, final C8274n c8274n, final C8301q5.d.c.b bVar) {
        c9756a.f36618b.setEnabled(false);
        if (c9756a.f36628l.m17644a0()) {
            m33328G(abstractC0704m, c8274n, bVar);
        } else {
            c9756a.f36628l.m17643X(new Function0() { // from class: mq.k
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8274n.m33349y(abstractC0704m, c8274n, bVar);
                }
            });
        }
    }

    /* JADX INFO: renamed from: y */
    public static final Unit m33349y(AbstractC0704m abstractC0704m, C8274n c8274n, C8301q5.d.c.b bVar) {
        m33328G(abstractC0704m, c8274n, bVar);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: z */
    public static final Unit m33350z(C8301q5.d.c.b bVar) {
        ((C8301q5.d.c.b.f) bVar).m33822b().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: H */
    public final OldSelfieOverlayView.EnumC3340b m33351H(C8301q5.d.c.EnumC14160c enumC14160c) {
        switch (b.f30803a[enumC14160c.ordinal()]) {
            case 1:
                return OldSelfieOverlayView.EnumC3340b.CLEAR;
            case 2:
                return OldSelfieOverlayView.EnumC3340b.LOOK_LEFT_HINT;
            case 3:
                return OldSelfieOverlayView.EnumC3340b.LOOK_RIGHT_HINT;
            case 4:
                return OldSelfieOverlayView.EnumC3340b.CENTER;
            case 5:
                return OldSelfieOverlayView.EnumC3340b.LOOK_LEFT;
            case 6:
                return OldSelfieOverlayView.EnumC3340b.LOOK_RIGHT;
            case 7:
                return OldSelfieOverlayView.EnumC3340b.LOOK_UP;
            case 8:
                return OldSelfieOverlayView.EnumC3340b.LOOK_DOWN;
            case 9:
                return OldSelfieOverlayView.EnumC3340b.COMPLETE_WITH_CAPTURE;
            case 10:
                return OldSelfieOverlayView.EnumC3340b.LOOK_UP_HINT;
            case 11:
                return OldSelfieOverlayView.EnumC3340b.LOOK_DOWN_HINT;
            case 12:
                return OldSelfieOverlayView.EnumC3340b.CENTER_COMPLETE;
            case 13:
                return OldSelfieOverlayView.EnumC3340b.LOOK_LEFT_COMPLETE;
            case 14:
                return OldSelfieOverlayView.EnumC3340b.LOOK_RIGHT_COMPLETE;
            case 15:
                return OldSelfieOverlayView.EnumC3340b.LOOK_UP_COMPLETE;
            case 16:
                return OldSelfieOverlayView.EnumC3340b.LOOK_DOWN_COMPLETE;
            case 17:
                return OldSelfieOverlayView.EnumC3340b.FINALIZING;
            case MlKitException.UNSUPPORTED /* 18 */:
                return OldSelfieOverlayView.EnumC3340b.COMPLETE;
            default:
                throw new C13944l();
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m33352s(final TextView textView, float f10) {
        textView.setVisibility(0);
        textView.animate().setDuration(500L).scaleX(f10).scaleY(f10).alpha(0.0f).withEndAction(new Runnable() { // from class: mq.j
            @Override // java.lang.Runnable
            public final void run() {
                C8274n.m33346t(textView);
            }
        });
    }

    /* JADX INFO: renamed from: u */
    public final void m33353u(StepStyles.SelfieStepStyle styles) {
        TextBasedComponentStyle titleStyleValue = styles.getTitleStyleValue();
        if (titleStyleValue != null) {
            TextView title = this.binding.f36629m;
            Intrinsics.checkNotNullExpressionValue(title, "title");
            C13381h0.m51043l(title, titleStyleValue, null, 2, null);
            this.binding.f36629m.setTextColor(-1);
        }
        TextBasedComponentStyle selfieCaptureHintTextStyle = styles.getSelfieCaptureHintTextStyle();
        if (selfieCaptureHintTextStyle != null) {
            TextView hintMessage = this.binding.f36622f;
            Intrinsics.checkNotNullExpressionValue(hintMessage, "hintMessage");
            C13381h0.m51043l(hintMessage, selfieCaptureHintTextStyle, null, 2, null);
            this.binding.f36622f.setTextColor(-1);
        }
        Integer capturePageHeaderIconColorValue = styles.getCapturePageHeaderIconColorValue();
        if (capturePageHeaderIconColorValue != null) {
            this.binding.f36624h.setControlsColor(capturePageHeaderIconColorValue.intValue());
        }
    }

    @Override // p313nn.InterfaceC8801k
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo21782a(@NotNull final C8301q5.d.c rendering, @NotNull ViewEnvironment viewEnvironment) {
        Function1<? super Throwable, Unit> function1;
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
        if (rendering.getRecordingLocallyRequired() && !this.cameraController.getRecordingStarted() && (function1 = this.currentErrorHandler) != null) {
            function1.invoke(new C11069z0(false));
        }
        this.currentErrorHandler = rendering.m33793i();
        this.permissionChangedHandler = rendering.m33795k();
        this.cameraController.mo43378j();
        this.cameraController.getPreviewView().setVisibility(0);
        if ((rendering.getMode() instanceof C8301q5.d.c.b.i) || (rendering.getMode() instanceof C8301q5.d.c.b.g)) {
            this.binding.f36620d.setVisibility(0);
        } else {
            this.binding.f36620d.setVisibility(8);
        }
        this.selfieDirectionFeed.m43391m(rendering.getRequireStrictSelfieCapture() ? 0.45d : 0.35d, 0.8d, false);
        final C9756a c9756a = this.binding;
        Context context = c9756a.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final AbstractC0704m abstractC0704mM3722a = C0718t.m3722a(C12928g.m49504i(context));
        TextView textView = this.binding.f36629m;
        String title = rendering.getCom.withpersona.sdk2.inquiry.network.dto.ui.components.Title.type java.lang.String();
        String str = BuildConfig.FLAVOR;
        if (title == null) {
            title = BuildConfig.FLAVOR;
        }
        textView.setText(title);
        TextView textView2 = this.binding.f36629m;
        CharSequence text = c9756a.f36629m.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        textView2.setVisibility(StringsKt.m30512p0(text) ? 8 : 0);
        String message = rendering.getMessage();
        if (message != null) {
            str = message;
        }
        if (!Intrinsics.m30301c(str, c9756a.f36622f.getText())) {
            c9756a.f36622f.setText(str);
        }
        c9756a.f36628l.setLeftPoseImage(rendering.getAssetOverrides().getLeftPoseImage());
        c9756a.f36628l.setRightPoseImage(rendering.getAssetOverrides().getRightPoseImage());
        int i10 = b.f30803a[rendering.getMode().getOverlay().ordinal()];
        if (i10 == 1) {
            TextView textView3 = c9756a.f36622f;
            textView3.announceForAccessibility(textView3.getContext().getString(C6910g.f27249T));
        } else if (i10 == 2) {
            TextView textView4 = c9756a.f36622f;
            textView4.announceForAccessibility(textView4.getContext().getString(C6910g.f27251V));
        } else if (i10 == 3) {
            TextView textView5 = c9756a.f36622f;
            textView5.announceForAccessibility(textView5.getContext().getString(C6910g.f27252W));
        } else if (rendering.getMode() instanceof C8301q5.d.c.b.C14159d) {
            TextView textView6 = c9756a.f36622f;
            textView6.announceForAccessibility(textView6.getContext().getString(C6910g.f27250U));
        }
        c9756a.f36618b.setEnabled(true);
        if (!(rendering.getMode() instanceof C8301q5.d.c.b.C14157b)) {
            c9756a.f36621e.setVisibility(8);
        }
        if (!(rendering.getMode() instanceof C8301q5.d.c.b.i)) {
            c9756a.f36623g.setVisibility(8);
        }
        final C8301q5.d.c.b mode = rendering.getMode();
        if (mode instanceof C8301q5.d.c.b.g) {
            c9756a.f36618b.setVisibility(4);
            C0997k.m5804d(abstractC0704mM3722a, C0979g1.m5661a(), null, new d(mode, abstractC0704mM3722a, null), 2, null);
            C8301q5.d.c.b.g gVar = (C8301q5.d.c.b.g) mode;
            OldSelfieOverlayView.m17632f0(c9756a.f36628l, m33351H(gVar.getOverlay()), gVar.getShowProgress(), null, 4, null);
        } else if (mode instanceof C8301q5.d.c.b.i) {
            c9756a.f36623g.setVisibility(0);
            c9756a.f36618b.setVisibility(4);
            InterfaceC0965d2 interfaceC0965d2 = this.maxRecordingLimitJob;
            if (interfaceC0965d2 != null) {
                InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
            }
            this.maxRecordingLimitJob = C0997k.m5804d(abstractC0704mM3722a, C0979g1.m5662b(), null, new e(mode, this, null), 2, null);
        } else if (mode instanceof C8301q5.d.c.b.f) {
            c9756a.f36618b.setVisibility(4);
            C8301q5.d.c.b.f fVar = (C8301q5.d.c.b.f) mode;
            c9756a.f36628l.m17646e0(m33351H(fVar.getOverlay()), fVar.getShowProgress(), new Function0() { // from class: mq.d
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8274n.m33350z(mode);
                }
            });
        } else if (mode instanceof C8301q5.d.c.b.C14157b) {
            c9756a.f36618b.setVisibility(4);
            C8301q5.d.c.b.C14157b c14157b = (C8301q5.d.c.b.C14157b) mode;
            if (!Intrinsics.m30301c(c9756a.f36621e.getTag(), Integer.valueOf(c14157b.getCountDown()))) {
                TextView countdown = c9756a.f36621e;
                Intrinsics.checkNotNullExpressionValue(countdown, "countdown");
                m33352s(countdown, C7285d.m30408c(4 - c14157b.getCountDown(), 1) * 1.5f);
                c9756a.f36621e.setText(String.valueOf(c14157b.getCountDown()));
                c9756a.f36621e.setTag(Integer.valueOf(c14157b.getCountDown()));
            }
            OldSelfieOverlayView.m17632f0(c9756a.f36628l, m33351H(c14157b.getOverlay()), c14157b.getShowProgress(), null, 4, null);
        } else if (mode instanceof C8301q5.d.c.b.h) {
            InterfaceC0965d2 interfaceC0965d3 = this.maxRecordingLimitJob;
            if (interfaceC0965d3 != null) {
                InterfaceC0965d2.a.m5621a(interfaceC0965d3, null, 1, null);
            }
            c9756a.f36618b.setEnabled(false);
            C8301q5.d.c.b.h hVar = (C8301q5.d.c.b.h) mode;
            c9756a.f36628l.m17646e0(m33351H(hVar.getOverlay()), hVar.getShowProgress(), hVar.m33830c());
            if (hVar.getImageCaptured()) {
                c9756a.getRoot().setHapticFeedbackEnabled(true);
                c9756a.getRoot().performHapticFeedback(this.confirmConst, 2);
            }
        } else if (mode instanceof C8301q5.d.c.b.C14159d) {
            c9756a.f36618b.setVisibility(0);
            c9756a.f36618b.setOnClickListener(new View.OnClickListener() { // from class: mq.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C8274n.m33322A(c9756a, abstractC0704mM3722a, this, mode, view);
                }
            });
            C8301q5.d.c.b.C14159d c14159d = (C8301q5.d.c.b.C14159d) mode;
            if (c14159d.getForceCapture()) {
                c9756a.f36618b.setVisibility(4);
                m33348x(c9756a, abstractC0704mM3722a, this, mode);
            }
            OldSelfieOverlayView.m17632f0(c9756a.f36628l, m33351H(c14159d.getOverlay()), c14159d.getShowProgress(), null, 4, null);
        } else if (mode instanceof C8301q5.d.c.b.e) {
            c9756a.f36618b.setVisibility(0);
            c9756a.f36618b.setOnClickListener(new View.OnClickListener() { // from class: mq.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C8274n.m33323B(c9756a, mode, view);
                }
            });
            C8301q5.d.c.b.e eVar = (C8301q5.d.c.b.e) mode;
            OldSelfieOverlayView.m17632f0(c9756a.f36628l, m33351H(eVar.getOverlay()), eVar.getShowProgress(), null, 4, null);
        } else if (mode instanceof C8301q5.d.c.b.a) {
            c9756a.f36618b.setVisibility(4);
            C8301q5.d.c.b.a aVar = (C8301q5.d.c.b.a) mode;
            OldSelfieOverlayView.m17632f0(c9756a.f36628l, m33351H(aVar.getOverlay()), aVar.getShowProgress(), null, 4, null);
        } else {
            if (!(mode instanceof C8301q5.d.c.b.C14158c)) {
                throw new C13944l();
            }
            c9756a.f36618b.setVisibility(4);
            C8301q5.d.c.b.C14158c c14158c = (C8301q5.d.c.b.C14158c) mode;
            if (c14158c.getStartFinalize()) {
                InterfaceC0965d2 interfaceC0965d4 = this.maxRecordingLimitJob;
                if (interfaceC0965d4 != null) {
                    InterfaceC0965d2.a.m5621a(interfaceC0965d4, null, 1, null);
                }
                C0997k.m5804d(abstractC0704mM3722a, C0979g1.m5663c(), null, new f(mode, rendering, null), 2, null);
            }
            c9756a.f36628l.m17646e0(m33351H(c14158c.getOverlay()), c14158c.getShowProgress(), new Function0() { // from class: mq.g
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8274n.m33325D(mode);
                }
            });
        }
        C6663a navigationState = rendering.getNavigationState();
        Function0 function0 = new Function0() { // from class: mq.h
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8274n.m33326E(rendering);
            }
        };
        Function0 function2 = new Function0() { // from class: mq.i
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8274n.m33327F(rendering);
            }
        };
        Pi2NavigationBar navigationBar = c9756a.f36624h;
        Intrinsics.checkNotNullExpressionValue(navigationBar, "navigationBar");
        ConstraintLayout constraintLayoutM39096b = c9756a.getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutM39096b, "getRoot(...)");
        String navBarTitle = rendering.getNavBarTitle();
        StepStyles.SelfieStepStyle styles = rendering.getStyles();
        C12960c.m49565e(navigationState, function0, function2, null, navigationBar, constraintLayoutM39096b, null, navBarTitle, styles != null ? styles.getNavBarTitleStyleValue() : null, 72, null);
        String watermarkText = rendering.getWatermarkText();
        if (watermarkText == null || StringsKt.m30512p0(watermarkText)) {
            c9756a.f36630n.setVisibility(8);
        } else {
            c9756a.f36630n.setText(rendering.getWatermarkText());
            c9756a.f36630n.setVisibility(0);
        }
        StepStyles.SelfieStepStyle styles2 = rendering.getStyles();
        if (styles2 != null) {
            m33353u(styles2);
            int iM30983c = C7418b.m30983c(this.binding.getRoot().getContext(), C6905b.f27202a);
            this.binding.f36628l.m17642W(styles2);
            Context context2 = this.binding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C6915c.m29019b(viewEnvironment, context2, iM30983c);
        }
    }
}
