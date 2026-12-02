package mq;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.camera.camera2.Camera2PreviewView;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p313nn.C8791f;
import p313nn.C8792f0;
import p313nn.InterfaceC8784b0;
import p313nn.ViewEnvironment;
import p345oq.C9756a;
import p369pu.InterfaceC10126o;
import p483un.C11801c;
import p483un.C11808f0;
import p483un.C11814i0;
import p483un.CameraChoices;
import p483un.EnumC11822m0;
import p483un.InterfaceC11809g;
import p575xu.InterfaceC12969c;
import p628zn.EnumC13875a;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.Intrinsics;
import sn.AbstractC11037k;
import sn.C11008a0;
import sn.C11012b1;
import sn.C11056t;
import sn.C11059u0;
import sn.C11061v0;
import sn.InterfaceC11031i;
import sn.InterfaceC11068z;
import tt.InterfaceC11562a;

/* JADX INFO: renamed from: mq.p */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ2\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001cR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001c\u0010\"\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00020\u001f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, m29992d2 = {"Lmq/p;", "Lnn/b0;", "Lmq/q5$d$c;", "Lsn/t;", "cameraPreview", "Ltt/a;", "Lsn/b1;", "selfieDirectionFeed", "Lun/i0;", "cameraChoiceHelper", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "trackingEventsLogger", "<init>", "(Lsn/t;Ltt/a;Lun/i0;Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;)V", "initialRendering", "Lnn/z;", "initialViewEnvironment", "Landroid/content/Context;", "contextForNewView", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "d", "(Lmq/q5$d$c;Lnn/z;Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;", "b", "Lsn/t;", "c", "Ltt/a;", "Lun/i0;", "e", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "Lxu/c;", "getType", "()Lxu/c;", Payload.TYPE, "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8288p implements InterfaceC8784b0<C8301q5.d.c> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8791f<C8301q5.d.c> f30873a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C11056t cameraPreview;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11562a<C11012b1> selfieDirectionFeed;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C11814i0 cameraChoiceHelper;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final TrackingEventsLogger trackingEventsLogger;

    /* JADX INFO: renamed from: mq.p$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a extends C7265k implements Function2<C8301q5.d.c, ViewEnvironment, Unit> {
        public a(Object obj) {
            super(2, obj, C8274n.class, "showRendering", "showRendering(Lcom/withpersona/sdk2/inquiry/selfie/SelfieWorkflow$Screen$OldCameraScreen;Lcom/squareup/workflow1/ui/ViewEnvironment;)V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m33367d(C8301q5.d.c p8, ViewEnvironment p10) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            Intrinsics.checkNotNullParameter(p10, "p1");
            ((C8274n) this.receiver).mo21782a(p8, p10);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C8301q5.d.c cVar, ViewEnvironment viewEnvironment) {
            m33367d(cVar, viewEnvironment);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: mq.p$b */
    @Metadata(m29991d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"mq/p$b", "Lsn/z;", BuildConfig.FLAVOR, "a", "()V", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b implements InterfaceC11068z {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C9756a f30878a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC11562a<C11012b1> f30879b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C11056t f30880c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C8301q5.d.c f30881d;

        public b(C9756a c9756a, InterfaceC11562a<C11012b1> interfaceC11562a, C11056t c11056t, C8301q5.d.c cVar) {
            this.f30878a = c9756a;
            this.f30879b = interfaceC11562a;
            this.f30880c = c11056t;
            this.f30881d = cVar;
        }

        /* JADX INFO: renamed from: c */
        public static final Unit m33369c(C8301q5.d.c cVar, AbstractC11037k it) {
            Intrinsics.checkNotNullParameter(it, "it");
            cVar.m33793i().invoke(it);
            return Unit.f28062a;
        }

        @Override // sn.InterfaceC11068z
        /* JADX INFO: renamed from: a */
        public void mo33370a() {
            PreviewView previewviewSelfieCamera = this.f30878a.f36627k;
            Intrinsics.checkNotNullExpressionValue(previewviewSelfieCamera, "previewviewSelfieCamera");
            C11056t.a aVar = C11056t.a.FRONT;
            C11012b1 c11012b1 = this.f30879b.get();
            C11056t c11056t = this.f30880c;
            final C8301q5.d.c cVar = this.f30881d;
            C11056t.m43536g(c11056t, previewviewSelfieCamera, aVar, c11012b1, true, false, new Function1() { // from class: mq.q
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8288p.b.m33369c(cVar, (AbstractC11037k) obj);
                }
            }, 16, null);
        }
    }

    public C8288p(@NotNull final C11056t cameraPreview, @NotNull final InterfaceC11562a<C11012b1> selfieDirectionFeed, @NotNull C11814i0 cameraChoiceHelper, @NotNull final TrackingEventsLogger trackingEventsLogger) {
        Intrinsics.checkNotNullParameter(cameraPreview, "cameraPreview");
        Intrinsics.checkNotNullParameter(selfieDirectionFeed, "selfieDirectionFeed");
        Intrinsics.checkNotNullParameter(cameraChoiceHelper, "cameraChoiceHelper");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        this.f30873a = new C8791f<>(C7252d0.m30323b(C8301q5.d.c.class), new InterfaceC10126o() { // from class: mq.o
            @Override // p369pu.InterfaceC10126o
            /* JADX INFO: renamed from: e */
            public final Object mo16603e(Object obj, Object obj2, Object obj3, Object obj4) {
                return C8288p.m33365c(selfieDirectionFeed, cameraPreview, trackingEventsLogger, (C8301q5.d.c) obj, (ViewEnvironment) obj2, (Context) obj3, (ViewGroup) obj4);
            }
        });
        this.cameraPreview = cameraPreview;
        this.selfieDirectionFeed = selfieDirectionFeed;
        this.cameraChoiceHelper = cameraChoiceHelper;
        this.trackingEventsLogger = trackingEventsLogger;
    }

    /* JADX INFO: renamed from: c */
    public static final View m33365c(InterfaceC11562a interfaceC11562a, C11056t c11056t, TrackingEventsLogger trackingEventsLogger, C8301q5.d.c initialRendering, ViewEnvironment initialViewEnvironment, Context context, ViewGroup viewGroup) throws CameraAccessException {
        Context context2;
        InterfaceC11031i interfaceC11031iMo43381a;
        Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
        Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
        Intrinsics.checkNotNullParameter(context, "context");
        if (viewGroup == null || (context2 = viewGroup.getContext()) == null) {
            context2 = context;
        }
        C9756a c9756aM39094c = C9756a.m39094c(LayoutInflater.from(context2).cloneInContext(context));
        if (initialRendering.getVideoCaptureMethod() != EnumC13875a.None) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            CameraChoices cameraChoicesM45672b = C11808f0.m45672b(applicationContext, EnumC11822m0.FRONT);
            if (cameraChoicesM45672b == null) {
                initialRendering.m33793i().invoke(new C11061v0());
                Camera2PreviewView camera2Preview = c9756aM39094c.f36619c;
                Intrinsics.checkNotNullExpressionValue(camera2Preview, "camera2Preview");
                interfaceC11031iMo43381a = new C11059u0(camera2Preview);
            } else {
                C11801c.a aVarM33786b = initialRendering.getCamera2ControllerFactory();
                Camera2PreviewView camera2Preview2 = c9756aM39094c.f36619c;
                Intrinsics.checkNotNullExpressionValue(camera2Preview2, "camera2Preview");
                Object obj = interfaceC11562a.get();
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                interfaceC11031iMo43381a = aVarM33786b.mo45656a(cameraChoicesM45672b, camera2Preview2, (InterfaceC11809g) obj, EnumC13875a.valueOf(initialRendering.getVideoCaptureMethod().toString()), initialRendering.getWebRtcManager(), initialRendering.getIsAudioRequired());
            }
        } else {
            C11008a0.a aVarM33787c = initialRendering.getCameraXControllerFactory();
            PreviewView previewviewSelfieCamera = c9756aM39094c.f36627k;
            Intrinsics.checkNotNullExpressionValue(previewviewSelfieCamera, "previewviewSelfieCamera");
            interfaceC11031iMo43381a = aVarM33787c.mo43381a(c11056t, previewviewSelfieCamera, new b(c9756aM39094c, interfaceC11562a, c11056t, initialRendering), initialRendering.getIsAudioRequired());
        }
        ConstraintLayout constraintLayoutM39096b = c9756aM39094c.getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutM39096b, "getRoot(...)");
        Intrinsics.checkNotNull(c9756aM39094c);
        Object obj2 = interfaceC11562a.get();
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        C8792f0.m36146a(constraintLayoutM39096b, initialRendering, initialViewEnvironment, new a(new C8274n(c9756aM39094c, interfaceC11031iMo43381a, (C11012b1) obj2, trackingEventsLogger)));
        ConstraintLayout constraintLayoutM39096b2 = c9756aM39094c.getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutM39096b2, "let(...)");
        return constraintLayoutM39096b2;
    }

    @Override // p313nn.InterfaceC8784b0
    @NotNull
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public View mo16600a(@NotNull C8301q5.d.c initialRendering, @NotNull ViewEnvironment initialViewEnvironment, @NotNull Context contextForNewView, @Nullable ViewGroup container) {
        Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
        Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
        Intrinsics.checkNotNullParameter(contextForNewView, "contextForNewView");
        return this.f30873a.mo16600a(initialRendering, initialViewEnvironment, contextForNewView, container);
    }

    @Override // p313nn.InterfaceC8784b0
    @NotNull
    public InterfaceC12969c<? super C8301q5.d.c> getType() {
        return this.f30873a.getType();
    }
}
