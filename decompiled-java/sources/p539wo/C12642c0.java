package p539wo;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p251ko.C7185a;
import p251ko.EnumC7188d;
import p313nn.C8791f;
import p313nn.C8792f0;
import p313nn.InterfaceC8784b0;
import p313nn.InterfaceC8801k;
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
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: wo.c0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r¨\u0006\u0010"}, m29992d2 = {"Lwo/c0;", "Lnn/k;", "Lvo/y3$a;", "Lwo/d0;", "viewController", "<init>", "(Lwo/d0;)V", "rendering", "Lnn/z;", "viewEnvironment", BuildConfig.FLAVOR, "b", "(Lvo/y3$a;Lnn/z;)V", "Lwo/d0;", "c", "a", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12642c0 implements InterfaceC8801k<InterfaceC12267y3.a> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC12644d0 viewController;

    /* JADX INFO: renamed from: wo.c0$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J2\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00020\u000f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Lwo/c0$a;", "Lnn/b0;", "Lvo/y3$a;", "<init>", "()V", "initialRendering", "Lnn/z;", "initialViewEnvironment", "Landroid/content/Context;", "contextForNewView", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "d", "(Lvo/y3$a;Lnn/z;Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;", "Lxu/c;", "getType", "()Lxu/c;", Payload.TYPE, "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion implements InterfaceC8784b0<InterfaceC12267y3.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C8791f<InterfaceC12267y3.a> f46149a;

        /* JADX INFO: renamed from: wo.c0$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class C14274a extends C7265k implements Function2<InterfaceC12267y3.a, ViewEnvironment, Unit> {
            public C14274a(Object obj) {
                super(2, obj, C12642c0.class, "showRendering", "showRendering(Lcom/withpersona/sdk2/inquiry/governmentid/Screen$AutoClassificationSelectCountryAndIdClassScreen;Lcom/squareup/workflow1/ui/ViewEnvironment;)V", 0);
            }

            /* JADX INFO: renamed from: d */
            public final void m48314d(InterfaceC12267y3.a p8, ViewEnvironment p10) {
                Intrinsics.checkNotNullParameter(p8, "p0");
                Intrinsics.checkNotNullParameter(p10, "p1");
                ((C12642c0) this.receiver).mo21782a(p8, p10);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC12267y3.a aVar, ViewEnvironment viewEnvironment) {
                m48314d(aVar, viewEnvironment);
                return Unit.f28062a;
            }
        }

        /* JADX INFO: renamed from: wo.c0$a$b */
        @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"wo/c0$a$b", "Lwo/d0$a;", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "container", "Lwo/d0;", "a", "(Landroid/content/Context;Landroid/view/ViewGroup;)Lwo/d0;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class b implements InterfaceC12644d0.a {
            @Override // p539wo.InterfaceC12644d0.a
            /* JADX INFO: renamed from: a */
            public InterfaceC12644d0 mo21566a(Context context, ViewGroup container) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new C12666z(context, container);
            }
        }

        /* JADX INFO: renamed from: wo.c0$a$c */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class c {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f46150a;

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
                f46150a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: c */
        public static final View m48312c(InterfaceC12267y3.a initialRendering, ViewEnvironment initialViewEnvironment, Context context, ViewGroup viewGroup) {
            EnumC7188d enumC7188d;
            Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
            Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
            Intrinsics.checkNotNullParameter(context, "context");
            C7185a.a aVarM29986c = C7185a.f28045a.m29986c(InterfaceC12644d0.a.class, new b());
            int i10 = c.f46150a[initialRendering.getDesignVersion().ordinal()];
            if (i10 == 1) {
                enumC7188d = EnumC7188d.DefaultSelectCountryAndIdClass;
            } else {
                if (i10 != 2) {
                    throw new C13944l();
                }
                enumC7188d = EnumC7188d.K0000SelectCountryAndIdClass;
            }
            InterfaceC12644d0 interfaceC12644d0Mo21566a = ((InterfaceC12644d0.a) aVarM29986c.m29987a(enumC7188d)).mo21566a(context, viewGroup);
            C8792f0.m36146a(interfaceC12644d0Mo21566a.getRoot(), initialRendering, initialViewEnvironment, new C14274a(new C12642c0(interfaceC12644d0Mo21566a)));
            return interfaceC12644d0Mo21566a.getRoot();
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public View mo16600a(@NotNull InterfaceC12267y3.a initialRendering, @NotNull ViewEnvironment initialViewEnvironment, @NotNull Context contextForNewView, @Nullable ViewGroup container) {
            Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
            Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
            Intrinsics.checkNotNullParameter(contextForNewView, "contextForNewView");
            return this.f46149a.mo16600a(initialRendering, initialViewEnvironment, contextForNewView, container);
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        public InterfaceC12969c<? super InterfaceC12267y3.a> getType() {
            return this.f46149a.getType();
        }

        public Companion() {
            this.f46149a = new C8791f<>(C7252d0.m30323b(InterfaceC12267y3.a.class), new InterfaceC10126o() { // from class: wo.b0
                @Override // p369pu.InterfaceC10126o
                /* JADX INFO: renamed from: e */
                public final Object mo16603e(Object obj, Object obj2, Object obj3, Object obj4) {
                    return C12642c0.Companion.m48312c((InterfaceC12267y3.a) obj, (ViewEnvironment) obj2, (Context) obj3, (ViewGroup) obj4);
                }
            });
        }
    }

    public C12642c0(@NotNull InterfaceC12644d0 viewController) {
        Intrinsics.checkNotNullParameter(viewController, "viewController");
        this.viewController = viewController;
        viewController.mo48315a();
    }

    @Override // p313nn.InterfaceC8801k
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void mo21782a(@NotNull InterfaceC12267y3.a rendering, @NotNull ViewEnvironment viewEnvironment) {
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
        this.viewController.mo48316b(viewEnvironment, rendering);
    }
}
