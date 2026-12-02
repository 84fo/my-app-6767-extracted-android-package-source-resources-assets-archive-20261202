package p486uq;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import mq.C8301q5;
import mq.EnumC8188c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p227jr.C6913a;
import p227jr.C6915c;
import p251ko.C7185a;
import p251ko.EnumC7188d;
import p313nn.C8791f;
import p313nn.C8792f0;
import p313nn.InterfaceC8784b0;
import p313nn.InterfaceC8801k;
import p313nn.ViewEnvironment;
import p369pu.InterfaceC10126o;
import p575xu.InterfaceC12969c;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: uq.f */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Luq/f;", "Lnn/k;", "Lmq/q5$d$g;", "Luq/g;", "viewController", "<init>", "(Luq/g;)V", "rendering", "Lnn/z;", "viewEnvironment", BuildConfig.FLAVOR, "c", "(Lmq/q5$d$g;Lnn/z;)V", "Ljr/a;", "systemUiController", "b", "(Lmq/q5$d$g;Ljr/a;)V", "Luq/g;", "a", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11876f implements InterfaceC8801k<C8301q5.d.g> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11877g viewController;

    /* JADX INFO: renamed from: uq.f$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J2\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00020\u000f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Luq/f$a;", "Lnn/b0;", "Lmq/q5$d$g;", "<init>", "()V", "initialRendering", "Lnn/z;", "initialViewEnvironment", "Landroid/content/Context;", "contextForNewView", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "f", "(Lmq/q5$d$g;Lnn/z;Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;", "Lxu/c;", "getType", "()Lxu/c;", Payload.TYPE, "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion implements InterfaceC8784b0<C8301q5.d.g> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C8791f<C8301q5.d.g> f43515a;

        /* JADX INFO: renamed from: uq.f$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class C14244a extends C7265k implements Function2<C8301q5.d.g, ViewEnvironment, Unit> {
            public C14244a(Object obj) {
                super(2, obj, C11876f.class, "showRendering", "showRendering(Lcom/withpersona/sdk2/inquiry/selfie/SelfieWorkflow$Screen$SubmittingScreen;Lcom/squareup/workflow1/ui/ViewEnvironment;)V", 0);
            }

            /* JADX INFO: renamed from: d */
            public final void m45971d(C8301q5.d.g p8, ViewEnvironment p10) {
                Intrinsics.checkNotNullParameter(p8, "p0");
                Intrinsics.checkNotNullParameter(p10, "p1");
                ((C11876f) this.receiver).mo21782a(p8, p10);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(C8301q5.d.g gVar, ViewEnvironment viewEnvironment) {
                m45971d(gVar, viewEnvironment);
                return Unit.f28062a;
            }
        }

        /* JADX INFO: renamed from: uq.f$a$b */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class b {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f43516a;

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
                f43516a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: d */
        public static final View m45968d(C8301q5.d.g initialRendering, ViewEnvironment initialViewEnvironment, Context context, ViewGroup viewGroup) {
            EnumC7188d enumC7188d;
            Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
            Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
            Intrinsics.checkNotNullParameter(context, "context");
            C7185a.a aVarM29986c = C7185a.f28045a.m29986c(InterfaceC11877g.a.class, new InterfaceC11877g.a() { // from class: uq.e
                @Override // p486uq.InterfaceC11877g.a
                /* JADX INFO: renamed from: a */
                public final InterfaceC11877g mo43611a(Context context2, ViewGroup viewGroup2) {
                    return C11876f.Companion.m45969e(context2, viewGroup2);
                }
            });
            int i10 = b.f43516a[initialRendering.getDesignVersion().ordinal()];
            if (i10 == 1 || i10 == 2) {
                enumC7188d = EnumC7188d.DefaultSelfie;
            } else {
                if (i10 != 3) {
                    throw new C13944l();
                }
                enumC7188d = EnumC7188d.K0000SelfieSubmitting;
            }
            InterfaceC11877g interfaceC11877gMo43611a = ((InterfaceC11877g.a) aVarM29986c.m29987a(enumC7188d)).mo43611a(context, viewGroup);
            C8792f0.m36146a(interfaceC11877gMo43611a.getRoot(), initialRendering, initialViewEnvironment, new C14244a(new C11876f(interfaceC11877gMo43611a)));
            return interfaceC11877gMo43611a.getRoot();
        }

        /* JADX INFO: renamed from: e */
        public static final InterfaceC11877g m45969e(Context context, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new C11873c(context, viewGroup);
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public View mo16600a(@NotNull C8301q5.d.g initialRendering, @NotNull ViewEnvironment initialViewEnvironment, @NotNull Context contextForNewView, @Nullable ViewGroup container) {
            Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
            Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
            Intrinsics.checkNotNullParameter(contextForNewView, "contextForNewView");
            return this.f43515a.mo16600a(initialRendering, initialViewEnvironment, contextForNewView, container);
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        public InterfaceC12969c<? super C8301q5.d.g> getType() {
            return this.f43515a.getType();
        }

        public Companion() {
            this.f43515a = new C8791f<>(C7252d0.m30323b(C8301q5.d.g.class), new InterfaceC10126o() { // from class: uq.d
                @Override // p369pu.InterfaceC10126o
                /* JADX INFO: renamed from: e */
                public final Object mo16603e(Object obj, Object obj2, Object obj3, Object obj4) {
                    return C11876f.Companion.m45968d((C8301q5.d.g) obj, (ViewEnvironment) obj2, (Context) obj3, (ViewGroup) obj4);
                }
            });
        }
    }

    public C11876f(@NotNull InterfaceC11877g viewController) {
        Intrinsics.checkNotNullParameter(viewController, "viewController");
        this.viewController = viewController;
        viewController.mo45961a();
    }

    /* JADX INFO: renamed from: b */
    public final void m45964b(@NotNull C8301q5.d.g rendering, @Nullable C6913a systemUiController) {
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        this.viewController.mo45962b(systemUiController, rendering.getSdkFilesManager(), rendering.getCom.withpersona.sdk2.inquiry.network.dto.ui.components.Title.type java.lang.String(), rendering.getDescription(), rendering.getPendingPageTextVerticalPosition(), rendering.getCustomLoadingAsset(), rendering.getNavBarTitle(), rendering.getNavigationState(), rendering.getStyles(), rendering.m33865g(), rendering.m33866h(), rendering.getCenterSelfieFilePath(), rendering.getUploadScanningHintText(), rendering.getRecoverableSubmitError(), rendering.m33867i());
    }

    @Override // p313nn.InterfaceC8801k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo21782a(@NotNull C8301q5.d.g rendering, @NotNull ViewEnvironment viewEnvironment) {
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
        m45964b(rendering, C6915c.m29018a(viewEnvironment));
    }
}
