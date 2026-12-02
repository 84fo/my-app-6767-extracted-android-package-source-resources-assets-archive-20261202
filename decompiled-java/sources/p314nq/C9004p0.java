package p314nq;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.appsflyer.sdk_base.referrer.Payload;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import mq.C8301q5;
import mq.C8323u;
import mq.EnumC8188c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p227jr.C6915c;
import p251ko.C7185a;
import p251ko.EnumC7188d;
import p261l2.C7418b;
import p313nn.C8791f;
import p313nn.C8792f0;
import p313nn.InterfaceC8784b0;
import p313nn.ViewEnvironment;
import p369pu.InterfaceC10126o;
import p575xu.InterfaceC12969c;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.Intrinsics;
import sn.C11012b1;
import sn.C11056t;
import to.C11424a0;
import to.C11430e;
import tt.InterfaceC11562a;

/* JADX INFO: renamed from: nq.p0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ2\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001c\u0010#\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00020 8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, m29992d2 = {"Lnq/p0;", "Lnn/b0;", "Lmq/q5$d$a;", "Lsn/t;", "cameraPreview", "Ltt/a;", "Lsn/b1;", "selfieDirectionFeed", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "trackingEventsLogger", "Lto/e;", "featureFlagManager", "<init>", "(Lsn/t;Ltt/a;Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;Lto/e;)V", "initialRendering", "Lnn/z;", "initialViewEnvironment", "Landroid/content/Context;", "contextForNewView", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "f", "(Lmq/q5$d$a;Lnn/z;Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;", "b", "Lsn/t;", "c", "Ltt/a;", "d", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "e", "Lto/e;", "Lxu/c;", "getType", "()Lxu/c;", Payload.TYPE, "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9004p0 implements InterfaceC8784b0<C8301q5.d.a> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8791f<C8301q5.d.a> f34378a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C11056t cameraPreview;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11562a<C11012b1> selfieDirectionFeed;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final TrackingEventsLogger trackingEventsLogger;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C11430e featureFlagManager;

    /* JADX INFO: renamed from: nq.p0$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a extends C7265k implements Function2<C8301q5.d.a, ViewEnvironment, Unit> {
        public a(Object obj) {
            super(2, obj, C8994k0.class, "showRendering", "showRendering(Lcom/withpersona/sdk2/inquiry/selfie/SelfieWorkflow$Screen$CameraScreen;Lcom/squareup/workflow1/ui/ViewEnvironment;)V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m36826d(C8301q5.d.a p8, ViewEnvironment p10) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            Intrinsics.checkNotNullParameter(p10, "p1");
            ((C8994k0) this.receiver).mo21782a(p8, p10);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C8301q5.d.a aVar, ViewEnvironment viewEnvironment) {
            m36826d(aVar, viewEnvironment);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: nq.p0$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f34383a;

        static {
            int[] iArr = new int[EnumC8188c.values().length];
            try {
                iArr[EnumC8188c.V0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC8188c.V1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC8188c.K0000.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f34383a = iArr;
        }
    }

    public C9004p0(@NotNull final C11056t cameraPreview, @NotNull final InterfaceC11562a<C11012b1> selfieDirectionFeed, @NotNull final TrackingEventsLogger trackingEventsLogger, @NotNull final C11430e featureFlagManager) {
        Intrinsics.checkNotNullParameter(cameraPreview, "cameraPreview");
        Intrinsics.checkNotNullParameter(selfieDirectionFeed, "selfieDirectionFeed");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        Intrinsics.checkNotNullParameter(featureFlagManager, "featureFlagManager");
        this.f34378a = new C8791f<>(C7252d0.m30323b(C8301q5.d.a.class), new InterfaceC10126o() { // from class: nq.n0
            @Override // p369pu.InterfaceC10126o
            /* JADX INFO: renamed from: e */
            public final Object mo16603e(Object obj, Object obj2, Object obj3, Object obj4) {
                return C9004p0.m36823d(cameraPreview, selfieDirectionFeed, trackingEventsLogger, featureFlagManager, (C8301q5.d.a) obj, (ViewEnvironment) obj2, (Context) obj3, (ViewGroup) obj4);
            }
        });
        this.cameraPreview = cameraPreview;
        this.selfieDirectionFeed = selfieDirectionFeed;
        this.trackingEventsLogger = trackingEventsLogger;
        this.featureFlagManager = featureFlagManager;
    }

    /* JADX INFO: renamed from: d */
    public static final View m36823d(C11056t c11056t, InterfaceC11562a interfaceC11562a, TrackingEventsLogger trackingEventsLogger, C11430e c11430e, C8301q5.d.a initialRendering, ViewEnvironment initialViewEnvironment, Context context, ViewGroup viewGroup) {
        EnumC7188d enumC7188d;
        Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
        Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
        Intrinsics.checkNotNullParameter(context, "context");
        C7185a.a aVarM29986c = C7185a.f28045a.m29986c(InterfaceC9008r0.a.class, new InterfaceC9008r0.a() { // from class: nq.o0
            @Override // p314nq.InterfaceC9008r0.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC9008r0 mo36820a(Context context2, ViewGroup viewGroup2) {
                return C9004p0.m36824e(context2, viewGroup2);
            }
        });
        int i10 = b.f34383a[initialRendering.getDesignVersion().ordinal()];
        if (i10 == 1) {
            throw new IllegalStateException("Invalid design version.");
        }
        if (i10 == 2) {
            enumC7188d = EnumC7188d.DefaultSelfie;
        } else {
            if (i10 != 3) {
                throw new C13944l();
            }
            enumC7188d = EnumC7188d.K0000SelfieCapture;
        }
        InterfaceC9008r0 interfaceC9008r0Mo36820a = ((InterfaceC9008r0.a) aVarM29986c.m29987a(enumC7188d)).mo36820a(context, viewGroup);
        C6915c.m29019b(initialViewEnvironment, context, C7418b.m30983c(context, C8323u.f31301a));
        View root = interfaceC9008r0Mo36820a.getRoot();
        Object obj = interfaceC11562a.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        C8792f0.m36146a(root, initialRendering, initialViewEnvironment, new a(new C8994k0(context, interfaceC9008r0Mo36820a, c11056t, (C11012b1) obj, trackingEventsLogger, c11430e.m44600a(C11424a0.f42025a))));
        return interfaceC9008r0Mo36820a.getRoot();
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC9008r0 m36824e(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C9005q(context, viewGroup);
    }

    @Override // p313nn.InterfaceC8784b0
    @NotNull
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public View mo16600a(@NotNull C8301q5.d.a initialRendering, @NotNull ViewEnvironment initialViewEnvironment, @NotNull Context contextForNewView, @Nullable ViewGroup container) {
        Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
        Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
        Intrinsics.checkNotNullParameter(contextForNewView, "contextForNewView");
        return this.f34378a.mo16600a(initialRendering, initialViewEnvironment, contextForNewView, container);
    }

    @Override // p313nn.InterfaceC8784b0
    @NotNull
    public InterfaceC12969c<? super C8301q5.d.a> getType() {
        return this.f34378a.getType();
    }
}
