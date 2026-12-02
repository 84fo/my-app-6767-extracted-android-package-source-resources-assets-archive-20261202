package p313nn;

import android.view.View;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nn.i0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u0001:\u0002\n\u0010B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\b\u001a\u00028\u00008 X¡\u0004¢\u0006\f\u0012\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\f\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR0\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00028\u0000`\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0082\u0001\u0002\u0013\u0014¨\u0006\u0015"}, m29992d2 = {"Lnn/i0;", BuildConfig.FLAVOR, "RenderingT", "<init>", "()V", "c", "()Ljava/lang/Object;", "getShowing$annotations", "showing", "Lnn/z;", "a", "()Lnn/z;", "environment", "Lkotlin/Function2;", BuildConfig.FLAVOR, "Lcom/squareup/workflow1/ui/ViewShowRendering;", "b", "()Lkotlin/jvm/functions/Function2;", "showRendering", "Lnn/i0$a;", "Lnn/i0$b;", "wf1-core-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public abstract class AbstractC8798i0<RenderingT> {

    /* JADX INFO: renamed from: nn.i0$b, reason: from toString */
    @Metadata(m29991d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u0000*\n\b\u0001\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B;\u0012\u0006\u0010\u0004\u001a\u00028\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\"\u0010\n\u001a\u001e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00028\u0001`\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00028\u00018\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u001dR6\u0010\n\u001a\u001e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00028\u0001`\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001b\u0010 ¨\u0006!"}, m29992d2 = {"Lnn/i0$b;", BuildConfig.FLAVOR, "RenderingT", "Lnn/i0;", "showing", "Lnn/z;", "environment", "Lkotlin/Function2;", BuildConfig.FLAVOR, "Lcom/squareup/workflow1/ui/ViewShowRendering;", "showRendering", "<init>", "(Ljava/lang/Object;Lnn/z;Lkotlin/jvm/functions/Function2;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Object;", "d", "()Ljava/lang/Object;", "b", "Lnn/z;", "()Lnn/z;", "c", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "wf1-core-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final /* data */ class Started<RenderingT> extends AbstractC8798i0<RenderingT> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final RenderingT showing;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final ViewEnvironment environment;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final Function2<RenderingT, ViewEnvironment, Unit> showRendering;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Started(@NotNull RenderingT showing, @NotNull ViewEnvironment environment, @NotNull Function2<? super RenderingT, ? super ViewEnvironment, Unit> showRendering) {
            super(null);
            Intrinsics.checkNotNullParameter(showing, "showing");
            Intrinsics.checkNotNullParameter(environment, "environment");
            Intrinsics.checkNotNullParameter(showRendering, "showRendering");
            this.showing = showing;
            this.environment = environment;
            this.showRendering = showRendering;
        }

        @Override // p313nn.AbstractC8798i0
        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public ViewEnvironment getEnvironment() {
            return this.environment;
        }

        @Override // p313nn.AbstractC8798i0
        @NotNull
        /* JADX INFO: renamed from: b */
        public Function2<RenderingT, ViewEnvironment, Unit> mo36168b() {
            return this.showRendering;
        }

        @Override // p313nn.AbstractC8798i0
        @NotNull
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public RenderingT mo36169c() {
            return this.showing;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Started)) {
                return false;
            }
            Started started = (Started) other;
            return Intrinsics.m30301c(mo36169c(), started.mo36169c()) && Intrinsics.m30301c(getEnvironment(), started.getEnvironment()) && Intrinsics.m30301c(mo36168b(), started.mo36168b());
        }

        public int hashCode() {
            return (((mo36169c().hashCode() * 31) + getEnvironment().hashCode()) * 31) + mo36168b().hashCode();
        }

        @NotNull
        public String toString() {
            return "Started(showing=" + mo36169c() + ", environment=" + getEnvironment() + ", showRendering=" + mo36168b() + ')';
        }
    }

    public /* synthetic */ AbstractC8798i0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public abstract ViewEnvironment getEnvironment();

    @NotNull
    /* JADX INFO: renamed from: b */
    public abstract Function2<RenderingT, ViewEnvironment, Unit> mo36168b();

    @NotNull
    /* JADX INFO: renamed from: c */
    public abstract RenderingT mo36169c();

    /* JADX INFO: renamed from: nn.i0$a, reason: from toString */
    @Metadata(m29991d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u0000*\n\b\u0001\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003BQ\u0012\u0006\u0010\u0004\u001a\u00028\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\"\u0010\n\u001a\u001e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00028\u0001`\t\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJf\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u00052$\b\u0002\u0010\n\u001a\u001e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00028\u0001`\t2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u000bHÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00028\u00018\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\"R6\u0010\n\u001a\u001e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00028\u0001`\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b \u0010%R#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, m29992d2 = {"Lnn/i0$a;", BuildConfig.FLAVOR, "RenderingT", "Lnn/i0;", "showing", "Lnn/z;", "environment", "Lkotlin/Function2;", BuildConfig.FLAVOR, "Lcom/squareup/workflow1/ui/ViewShowRendering;", "showRendering", "Lkotlin/Function1;", "Landroid/view/View;", "starter", "<init>", "(Ljava/lang/Object;Lnn/z;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "d", "(Ljava/lang/Object;Lnn/z;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Lnn/i0$a;", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Object;", "f", "()Ljava/lang/Object;", "b", "Lnn/z;", "()Lnn/z;", "c", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function1;", "g", "()Lkotlin/jvm/functions/Function1;", "wf1-core-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final /* data */ class New<RenderingT> extends AbstractC8798i0<RenderingT> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final RenderingT showing;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final ViewEnvironment environment;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final Function2<RenderingT, ViewEnvironment, Unit> showRendering;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function1<View, Unit> starter;

        /* JADX INFO: renamed from: nn.i0$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\n\b\u0000\u0010\u0001 \u0001*\u00020\u0000\"\n\b\u0001\u0010\u0001 \u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m29992d2 = {BuildConfig.FLAVOR, "RenderingT", "Landroid/view/View;", "view", BuildConfig.FLAVOR, "a", "(Landroid/view/View;)V"}, m29993k = 3, m29994mv = {1, 6, 0})
        public static final class C14178a extends AbstractC7267m implements Function1<View, Unit> {

            /* JADX INFO: renamed from: i */
            public static final C14178a f33552i = new C14178a();

            public C14178a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m36174a(@NotNull View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                AbstractC8798i0<?> abstractC8798i0M36182d = C8800j0.m36182d(view);
                Object objMo36169c = abstractC8798i0M36182d == null ? null : abstractC8798i0M36182d.mo36169c();
                Object obj = objMo36169c != null ? objMo36169c : null;
                Intrinsics.checkNotNull(obj);
                ViewEnvironment viewEnvironmentM36148c = C8792f0.m36148c(view);
                Intrinsics.checkNotNull(viewEnvironmentM36148c);
                C8792f0.m36152g(view, obj, viewEnvironmentM36148c);
            }

            @Override // p638kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                m36174a(view);
                return Unit.f28062a;
            }
        }

        public /* synthetic */ New(Object obj, ViewEnvironment viewEnvironment, Function2 function2, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, viewEnvironment, function2, (i10 & 8) != 0 ? C14178a.f33552i : function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: e */
        public static /* synthetic */ New m36170e(New r10, Object obj, ViewEnvironment viewEnvironment, Function2 function2, Function1 function1, int i10, Object obj2) {
            if ((i10 & 1) != 0) {
                obj = r10.mo36169c();
            }
            if ((i10 & 2) != 0) {
                viewEnvironment = r10.getEnvironment();
            }
            if ((i10 & 4) != 0) {
                function2 = r10.mo36168b();
            }
            if ((i10 & 8) != 0) {
                function1 = r10.starter;
            }
            return r10.m36171d(obj, viewEnvironment, function2, function1);
        }

        @Override // p313nn.AbstractC8798i0
        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public ViewEnvironment getEnvironment() {
            return this.environment;
        }

        @Override // p313nn.AbstractC8798i0
        @NotNull
        /* JADX INFO: renamed from: b */
        public Function2<RenderingT, ViewEnvironment, Unit> mo36168b() {
            return this.showRendering;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final New<RenderingT> m36171d(@NotNull RenderingT showing, @NotNull ViewEnvironment environment, @NotNull Function2<? super RenderingT, ? super ViewEnvironment, Unit> showRendering, @NotNull Function1<? super View, Unit> starter) {
            Intrinsics.checkNotNullParameter(showing, "showing");
            Intrinsics.checkNotNullParameter(environment, "environment");
            Intrinsics.checkNotNullParameter(showRendering, "showRendering");
            Intrinsics.checkNotNullParameter(starter, "starter");
            return new New<>(showing, environment, showRendering, starter);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof New)) {
                return false;
            }
            New r10 = (New) other;
            return Intrinsics.m30301c(mo36169c(), r10.mo36169c()) && Intrinsics.m30301c(getEnvironment(), r10.getEnvironment()) && Intrinsics.m30301c(mo36168b(), r10.mo36168b()) && Intrinsics.m30301c(this.starter, r10.starter);
        }

        @Override // p313nn.AbstractC8798i0
        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public RenderingT mo36169c() {
            return this.showing;
        }

        @NotNull
        /* JADX INFO: renamed from: g */
        public final Function1<View, Unit> m36173g() {
            return this.starter;
        }

        public int hashCode() {
            return (((((mo36169c().hashCode() * 31) + getEnvironment().hashCode()) * 31) + mo36168b().hashCode()) * 31) + this.starter.hashCode();
        }

        @NotNull
        public String toString() {
            return "New(showing=" + mo36169c() + ", environment=" + getEnvironment() + ", showRendering=" + mo36168b() + ", starter=" + this.starter + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public New(@NotNull RenderingT showing, @NotNull ViewEnvironment environment, @NotNull Function2<? super RenderingT, ? super ViewEnvironment, Unit> showRendering, @NotNull Function1<? super View, Unit> starter) {
            super(null);
            Intrinsics.checkNotNullParameter(showing, "showing");
            Intrinsics.checkNotNullParameter(environment, "environment");
            Intrinsics.checkNotNullParameter(showRendering, "showRendering");
            Intrinsics.checkNotNullParameter(starter, "starter");
            this.showing = showing;
            this.environment = environment;
            this.showRendering = showRendering;
            this.starter = starter;
        }
    }

    public AbstractC8798i0() {
    }
}
