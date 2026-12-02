package p569xo;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.appsflyer.sdk_base.referrer.Payload;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p251ko.C7185a;
import p251ko.EnumC7188d;
import p313nn.C8791f;
import p313nn.C8792f0;
import p313nn.InterfaceC8784b0;
import p313nn.ViewEnvironment;
import p369pu.InterfaceC10126o;
import p509vo.EnumC12183i;
import p509vo.InterfaceC12267y3;
import p575xu.InterfaceC12969c;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.Intrinsics;
import sn.C11029h0;
import sn.C11056t;
import to.C11430e;

/* JADX INFO: renamed from: xo.z */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ2\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001c\u0010!\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00020\u001e8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m29992d2 = {"Lxo/z;", "Lnn/b0;", "Lvo/y3$b;", "Lsn/h0;", "governmentIdFeed", "Lsn/t;", "cameraPreview", "Lto/e;", "featureFlagManager", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "trackingEventsLogger", "<init>", "(Lsn/h0;Lsn/t;Lto/e;Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;)V", "initialRendering", "Lnn/z;", "initialViewEnvironment", "Landroid/content/Context;", "contextForNewView", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "d", "(Lvo/y3$b;Lnn/z;Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;", "b", "Lsn/h0;", "c", "Lsn/t;", "Lto/e;", "e", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "Lxu/c;", "getType", "()Lxu/c;", Payload.TYPE, "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12911z implements InterfaceC8784b0<InterfaceC12267y3.b> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8791f<InterfaceC12267y3.b> f47411a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C11029h0 governmentIdFeed;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C11056t cameraPreview;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C11430e featureFlagManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final TrackingEventsLogger trackingEventsLogger;

    /* JADX INFO: renamed from: xo.z$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a extends C7265k implements Function2<InterfaceC12267y3.b, ViewEnvironment, Unit> {
        public a(Object obj) {
            super(2, obj, C12906u.class, "showRendering", "showRendering(Lcom/withpersona/sdk2/inquiry/governmentid/Screen$CameraScreen;Lcom/squareup/workflow1/ui/ViewEnvironment;)V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m49437d(InterfaceC12267y3.b p8, ViewEnvironment p10) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            Intrinsics.checkNotNullParameter(p10, "p1");
            ((C12906u) this.receiver).mo21782a(p8, p10);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC12267y3.b bVar, ViewEnvironment viewEnvironment) {
            m49437d(bVar, viewEnvironment);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: xo.z$b */
    @Metadata(m29991d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JA\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m29992d2 = {"xo/z$b", "Lxo/w$a;", "Lsn/h0;", "governmentIdFeed", "Lsn/t;", "cameraPreview", "Lto/e;", "featureFlagManager", "Lvo/y3$b;", "initialRendering", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "container", "Lxo/w;", "b", "(Lsn/h0;Lsn/t;Lto/e;Lvo/y3$b;Landroid/content/Context;Landroid/view/ViewGroup;)Lxo/w;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b implements InterfaceC12908w.a {
        @Override // p569xo.InterfaceC12908w.a
        /* JADX INFO: renamed from: b */
        public InterfaceC12908w mo21513b(C11029h0 governmentIdFeed, C11056t cameraPreview, C11430e featureFlagManager, InterfaceC12267y3.b initialRendering, Context context, ViewGroup container) {
            Intrinsics.checkNotNullParameter(governmentIdFeed, "governmentIdFeed");
            Intrinsics.checkNotNullParameter(cameraPreview, "cameraPreview");
            Intrinsics.checkNotNullParameter(featureFlagManager, "featureFlagManager");
            Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
            Intrinsics.checkNotNullParameter(context, "context");
            return new C12898m(governmentIdFeed, cameraPreview, featureFlagManager, initialRendering, context, container);
        }
    }

    /* JADX INFO: renamed from: xo.z$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f47416a;

        static {
            int[] iArr = new int[EnumC12183i.values().length];
            try {
                iArr[EnumC12183i.V0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC12183i.K0000.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f47416a = iArr;
        }
    }

    public C12911z(@NotNull final C11029h0 governmentIdFeed, @NotNull final C11056t cameraPreview, @NotNull final C11430e featureFlagManager, @NotNull final TrackingEventsLogger trackingEventsLogger) {
        Intrinsics.checkNotNullParameter(governmentIdFeed, "governmentIdFeed");
        Intrinsics.checkNotNullParameter(cameraPreview, "cameraPreview");
        Intrinsics.checkNotNullParameter(featureFlagManager, "featureFlagManager");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        this.f47411a = new C8791f<>(C7252d0.m30323b(InterfaceC12267y3.b.class), new InterfaceC10126o() { // from class: xo.y
            @Override // p369pu.InterfaceC10126o
            /* JADX INFO: renamed from: e */
            public final Object mo16603e(Object obj, Object obj2, Object obj3, Object obj4) {
                return C12911z.m49435c(governmentIdFeed, cameraPreview, featureFlagManager, trackingEventsLogger, (InterfaceC12267y3.b) obj, (ViewEnvironment) obj2, (Context) obj3, (ViewGroup) obj4);
            }
        });
        this.governmentIdFeed = governmentIdFeed;
        this.cameraPreview = cameraPreview;
        this.featureFlagManager = featureFlagManager;
        this.trackingEventsLogger = trackingEventsLogger;
    }

    /* JADX INFO: renamed from: c */
    public static final View m49435c(C11029h0 c11029h0, C11056t c11056t, C11430e c11430e, TrackingEventsLogger trackingEventsLogger, InterfaceC12267y3.b initialRendering, ViewEnvironment initialViewEnvironment, Context context, ViewGroup viewGroup) {
        EnumC7188d enumC7188d;
        Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
        Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
        Intrinsics.checkNotNullParameter(context, "context");
        C7185a.a aVarM29986c = C7185a.f28045a.m29986c(InterfaceC12908w.a.class, new b());
        int i10 = c.f47416a[initialRendering.getDesignVersion().ordinal()];
        if (i10 == 1) {
            enumC7188d = EnumC7188d.DefaultGovIdCapture;
        } else {
            if (i10 != 2) {
                throw new C13944l();
            }
            enumC7188d = EnumC7188d.K0000GovIdCapture;
        }
        InterfaceC12908w interfaceC12908wMo21513b = ((InterfaceC12908w.a) aVarM29986c.m29987a(enumC7188d)).mo21513b(c11029h0, c11056t, c11430e, initialRendering, context, viewGroup);
        View root = interfaceC12908wMo21513b.getRoot();
        Context context2 = interfaceC12908wMo21513b.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C8792f0.m36146a(root, initialRendering, initialViewEnvironment, new a(new C12906u(context2, interfaceC12908wMo21513b, interfaceC12908wMo21513b.getCameraController(), c11029h0, trackingEventsLogger)));
        return interfaceC12908wMo21513b.getRoot();
    }

    @Override // p313nn.InterfaceC8784b0
    @NotNull
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public View mo16600a(@NotNull InterfaceC12267y3.b initialRendering, @NotNull ViewEnvironment initialViewEnvironment, @NotNull Context contextForNewView, @Nullable ViewGroup container) {
        Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
        Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
        Intrinsics.checkNotNullParameter(contextForNewView, "contextForNewView");
        return this.f47411a.mo16600a(initialRendering, initialViewEnvironment, contextForNewView, container);
    }

    @Override // p313nn.InterfaceC8784b0
    @NotNull
    public InterfaceC12969c<? super InterfaceC12267y3.b> getType() {
        return this.f47411a.getType();
    }
}
