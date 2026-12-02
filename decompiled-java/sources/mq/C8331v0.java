package mq;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import as.C0934d;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.imageview.ShapeableImageView;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.ButtonCancelComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.ButtonSubmitComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.selfie.GridAutoFitLayoutManager;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaMaterialButton;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import ir.C6663a;
import java.util.ArrayList;
import java.util.List;
import kr.C7352d;
import kr.C7355g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p227jr.C6913a;
import p227jr.C6915c;
import p265l6.C7447d0;
import p313nn.C8816y;
import p313nn.InterfaceC8784b0;
import p313nn.InterfaceC8801k;
import p313nn.ViewEnvironment;
import p345oq.C9761f;
import p345oq.C9762g;
import p369pu.InterfaceC10125n;
import p568xn.EnumC12881a;
import p571xq.C12924e;
import p571xq.C12934j;
import p572xr.C12960c;
import p575xu.InterfaceC12969c;
import p584y6.C13151j;
import p584y6.ImageRequest;
import p603yr.C13374e;
import p603yr.C13381h0;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;
import sr.C11100h;

/* JADX INFO: renamed from: mq.v0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002#\u0015B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006$"}, m29992d2 = {"Lmq/v0;", "Lnn/k;", "Lmq/q5$d$f;", "Loq/f;", "binding", "<init>", "(Loq/f;)V", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;", "styles", "Ljr/a;", "systemUiController", BuildConfig.FLAVOR, "f", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;Ljr/a;)V", "rendering", "Lnn/z;", "viewEnvironment", "h", "(Lmq/q5$d$f;Lnn/z;)V", "g", "(Lmq/q5$d$f;Ljr/a;)V", "b", "Loq/f;", "Lmq/v0$b;", "c", "Lmq/v0$b;", "adapter", "Landroidx/recyclerview/widget/LinearLayoutManager;", "d", "Landroidx/recyclerview/widget/LinearLayoutManager;", "singleItemLayoutManager", "Lcom/withpersona/sdk2/inquiry/selfie/GridAutoFitLayoutManager;", "e", "Lcom/withpersona/sdk2/inquiry/selfie/GridAutoFitLayoutManager;", "multiItemLayoutManager", "a", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8331v0 implements InterfaceC8801k<C8301q5.d.f> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C9761f binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final b adapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final LinearLayoutManager singleItemLayoutManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final GridAutoFitLayoutManager multiItemLayoutManager;

    /* JADX INFO: renamed from: mq.v0$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J2\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00020\u000f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Lmq/v0$a;", "Lnn/b0;", "Lmq/q5$d$f;", "<init>", "()V", "initialRendering", "Lnn/z;", "initialViewEnvironment", "Landroid/content/Context;", "contextForNewView", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "b", "(Lmq/q5$d$f;Lnn/z;Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;", "Lxu/c;", "getType", "()Lxu/c;", Payload.TYPE, "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion implements InterfaceC8784b0<C8301q5.d.f> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC8784b0<C8301q5.d.f> f31320a;

        /* JADX INFO: renamed from: mq.v0$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class C14162a extends C7265k implements InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, C9761f> {

            /* JADX INFO: renamed from: a */
            public static final C14162a f31321a = new C14162a();

            public C14162a() {
                super(3, C9761f.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/selfie/databinding/Pi2SelfieReviewCapturesBinding;", 0);
            }

            /* JADX INFO: renamed from: d */
            public final C9761f m33916d(LayoutInflater p8, ViewGroup viewGroup, boolean z10) {
                Intrinsics.checkNotNullParameter(p8, "p0");
                return C9761f.m39109c(p8, viewGroup, z10);
            }

            @Override // p369pu.InterfaceC10125n
            public /* bridge */ /* synthetic */ C9761f invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
                return m33916d(layoutInflater, viewGroup, bool.booleanValue());
            }
        }

        /* JADX INFO: renamed from: mq.v0$a$b */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class b extends C7265k implements Function1<C9761f, C8331v0> {

            /* JADX INFO: renamed from: a */
            public static final b f31322a = new b();

            public b() {
                super(1, C8331v0.class, "<init>", "<init>(Lcom/withpersona/sdk2/inquiry/selfie/databinding/Pi2SelfieReviewCapturesBinding;)V", 0);
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final C8331v0 invoke(C9761f p8) {
                Intrinsics.checkNotNullParameter(p8, "p0");
                return new C8331v0(p8);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public View mo16600a(@NotNull C8301q5.d.f initialRendering, @NotNull ViewEnvironment initialViewEnvironment, @NotNull Context contextForNewView, @Nullable ViewGroup container) {
            Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
            Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
            Intrinsics.checkNotNullParameter(contextForNewView, "contextForNewView");
            return this.f31320a.mo16600a(initialRendering, initialViewEnvironment, contextForNewView, container);
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        public InterfaceC12969c<? super C8301q5.d.f> getType() {
            return this.f31320a.getType();
        }

        public Companion() {
            InterfaceC8801k.Companion companion = InterfaceC8801k.INSTANCE;
            this.f31320a = new C8816y(C7252d0.m30323b(C8301q5.d.f.class), C14162a.f31321a, b.f31322a);
        }
    }

    /* JADX INFO: renamed from: mq.v0$b */
    @Metadata(m29991d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001f\u001a\u00020\u00112\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0011H\u0002¢\u0006\u0004\b!\u0010\u0004R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010*¨\u0006-"}, m29992d2 = {"Lmq/v0$b;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "<init>", "()V", BuildConfig.FLAVOR, "position", "g", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "t", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "e", "()I", "holder", BuildConfig.FLAVOR, "r", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "Lmq/q5$d$f$a;", "strings", "J", "(Lmq/q5$d$f$a;)V", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/TextBasedComponentStyle;", "textStyle", "H", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/TextBasedComponentStyle;)V", BuildConfig.FLAVOR, "Lmq/b0;", "data", "I", "(Ljava/util/List;)V", "G", "d", "Lmq/q5$d$f$a;", "Ljava/util/List;", "f", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/TextBasedComponentStyle;", "bodyTextStyle", "Lxq/e;", "Lmq/v0$b$a;", "Lxq/e;", "adapterHelper", "a", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b extends RecyclerView.AbstractC0761h<RecyclerView.AbstractC0760g0> {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @Nullable
        public C8301q5.d.f.Strings strings;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        public List<? extends AbstractC8181b0> data = C7220p.m30215k();

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @Nullable
        public TextBasedComponentStyle bodyTextStyle;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @NotNull
        public final C12924e<SelfieItem> adapterHelper;

        /* JADX INFO: renamed from: mq.v0$b$a, reason: from toString */
        @Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m29992d2 = {"Lmq/v0$b$a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "label", "Lmq/b0;", "selfie", "<init>", "(Ljava/lang/String;Lmq/b0;)V", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Lmq/b0;", "()Lmq/b0;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class SelfieItem {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @Nullable
            public final String label;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final AbstractC8181b0 selfie;

            public SelfieItem(@Nullable String str, @NotNull AbstractC8181b0 selfie) {
                Intrinsics.checkNotNullParameter(selfie, "selfie");
                this.label = str;
                this.selfie = selfie;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final AbstractC8181b0 getSelfie() {
                return this.selfie;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SelfieItem)) {
                    return false;
                }
                SelfieItem selfieItem = (SelfieItem) other;
                return Intrinsics.m30301c(this.label, selfieItem.label) && Intrinsics.m30301c(this.selfie, selfieItem.selfie);
            }

            public int hashCode() {
                String str = this.label;
                return ((str == null ? 0 : str.hashCode()) * 31) + this.selfie.hashCode();
            }

            @NotNull
            public String toString() {
                return "SelfieItem(label=" + this.label + ", selfie=" + this.selfie + ")";
            }
        }

        /* JADX INFO: renamed from: mq.v0$b$b, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class C14163b {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f31329a;

            static {
                int[] iArr = new int[EnumC12881a.values().length];
                try {
                    iArr[EnumC12881a.Center.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC12881a.Left.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC12881a.Right.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC12881a.Up.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC12881a.Down.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f31329a = iArr;
            }
        }

        /* JADX INFO: renamed from: mq.v0$b$c */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class c extends C7265k implements InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, C9762g> {

            /* JADX INFO: renamed from: a */
            public static final c f31330a = new c();

            public c() {
                super(3, C9762g.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/selfie/databinding/Pi2SelfieReviewItemBinding;", 0);
            }

            /* JADX INFO: renamed from: d */
            public final C9762g m33928d(LayoutInflater p8, ViewGroup viewGroup, boolean z10) {
                Intrinsics.checkNotNullParameter(p8, "p0");
                return C9762g.m39112c(p8, viewGroup, z10);
            }

            @Override // p369pu.InterfaceC10125n
            public /* bridge */ /* synthetic */ C9762g invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
                return m33928d(layoutInflater, viewGroup, bool.booleanValue());
            }
        }

        public b() {
            C12924e<SelfieItem> c12924e = new C12924e<>(new Function2() { // from class: mq.w0
                @Override // p638kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Boolean.valueOf(C8331v0.b.m33920E((C8331v0.b.SelfieItem) obj, (C8331v0.b.SelfieItem) obj2));
                }
            }, null, null, 6, null);
            c12924e.m49471j(C7252d0.m30323b(SelfieItem.class), C7252d0.m30323b(C9762g.class), c.f31330a, new InterfaceC10125n() { // from class: mq.x0
                @Override // p369pu.InterfaceC10125n
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return C8331v0.b.m33921F(this.f31422a, (C8331v0.b.SelfieItem) obj, (C9762g) obj2, (RecyclerView.AbstractC0760g0) obj3);
                }
            }, null);
            this.adapterHelper = c12924e;
        }

        /* JADX INFO: renamed from: E */
        public static final boolean m33920E(SelfieItem old, SelfieItem selfieItem) {
            Intrinsics.checkNotNullParameter(old, "old");
            Intrinsics.checkNotNullParameter(selfieItem, "new");
            return Intrinsics.m30301c(old.getSelfie().getAbsoluteFilePath(), selfieItem.getSelfie().getAbsoluteFilePath());
        }

        /* JADX INFO: renamed from: F */
        public static final Unit m33921F(b bVar, SelfieItem item, C9762g b, RecyclerView.AbstractC0760g0 h10) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(b, "b");
            Intrinsics.checkNotNullParameter(h10, "h");
            b.f36697b.setScaleX(-1.0f);
            ShapeableImageView image = b.f36697b;
            Intrinsics.checkNotNullExpressionValue(image, "image");
            C7447d0.m31035a(image.getContext()).mo31125d(C13151j.m50342q(new ImageRequest.a(image.getContext()).m50267c(item.getSelfie().getAbsoluteFilePath()), image).m50266b());
            String label = item.getLabel();
            if (label == null || StringsKt.m30512p0(label)) {
                b.f36698c.setVisibility(8);
            } else {
                b.f36698c.setVisibility(0);
                TextView label2 = b.f36698c;
                Intrinsics.checkNotNullExpressionValue(label2, "label");
                C11100h.m43716e(label2, item.getLabel());
            }
            TextBasedComponentStyle textBasedComponentStyle = bVar.bodyTextStyle;
            if (textBasedComponentStyle != null) {
                TextView label3 = b.f36698c;
                Intrinsics.checkNotNullExpressionValue(label3, "label");
                C13381h0.m51043l(label3, textBasedComponentStyle, null, 2, null);
            }
            b.getRoot().setContentDescription(item.getLabel());
            return Unit.f28062a;
        }

        /* JADX INFO: renamed from: G */
        public final void m33922G() {
            ArrayList arrayList = new ArrayList();
            for (AbstractC8181b0 abstractC8181b0 : this.data) {
                SelfieItem selfieItem = null;
                strM33853d = null;
                strM33853d = null;
                strM33853d = null;
                strM33853d = null;
                String strM33853d = null;
                if (abstractC8181b0 instanceof AbstractC8181b0.SelfieImage) {
                    int i10 = C14163b.f31329a[((AbstractC8181b0.SelfieImage) abstractC8181b0).getPose().ordinal()];
                    if (i10 == 1) {
                        C8301q5.d.f.Strings aVar = this.strings;
                        if (aVar != null) {
                            strM33853d = aVar.getSelfieLabelFront();
                        }
                    } else if (i10 == 2) {
                        C8301q5.d.f.Strings aVar2 = this.strings;
                        if (aVar2 != null) {
                            strM33853d = aVar2.getSelfieLabelLeft();
                        }
                    } else if (i10 == 3) {
                        C8301q5.d.f.Strings aVar3 = this.strings;
                        if (aVar3 != null) {
                            strM33853d = aVar3.getSelfieLabelRight();
                        }
                    } else if (i10 == 4) {
                        C8301q5.d.f.Strings aVar4 = this.strings;
                        if (aVar4 != null) {
                            strM33853d = aVar4.getSelfieLabelUp();
                        }
                    } else {
                        if (i10 != 5) {
                            throw new C13944l();
                        }
                        C8301q5.d.f.Strings aVar5 = this.strings;
                        if (aVar5 != null) {
                            strM33853d = aVar5.getSelfieLabelDown();
                        }
                    }
                    selfieItem = new SelfieItem(strM33853d, abstractC8181b0);
                } else if (!(abstractC8181b0 instanceof AbstractC8181b0.SelfieVideo)) {
                    throw new C13944l();
                }
                if (selfieItem != null) {
                    arrayList.add(selfieItem);
                }
            }
            C12924e.m49469t(this.adapterHelper, arrayList, this, null, 4, null);
        }

        /* JADX INFO: renamed from: H */
        public final void m33923H(@NotNull TextBasedComponentStyle textStyle) {
            Intrinsics.checkNotNullParameter(textStyle, "textStyle");
            this.bodyTextStyle = textStyle;
            m33922G();
        }

        /* JADX INFO: renamed from: I */
        public final void m33924I(@NotNull List<? extends AbstractC8181b0> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
            m33922G();
        }

        /* JADX INFO: renamed from: J */
        public final void m33925J(@NotNull C8301q5.d.f.Strings strings) {
            Intrinsics.checkNotNullParameter(strings, "strings");
            this.strings = strings;
            m33922G();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0761h
        /* JADX INFO: renamed from: e */
        public int mo4216e() {
            return this.adapterHelper.m49472m();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0761h
        /* JADX INFO: renamed from: g */
        public int mo4218g(int position) {
            return this.adapterHelper.m49474o(position);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0761h
        /* JADX INFO: renamed from: r */
        public void mo4229r(@NotNull RecyclerView.AbstractC0760g0 holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            this.adapterHelper.m49476q(holder, position);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0761h
        @NotNull
        /* JADX INFO: renamed from: t */
        public RecyclerView.AbstractC0760g0 mo4231t(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return this.adapterHelper.m49477r(parent, viewType);
        }
    }

    public C8331v0(@NotNull C9761f binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        b bVar = new b();
        this.adapter = bVar;
        this.singleItemLayoutManager = new LinearLayoutManager(binding.getRoot().getContext());
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.multiItemLayoutManager = new GridAutoFitLayoutManager(context, binding.getRoot().getContext().getResources().getDimensionPixelSize(C8330v.f31314a));
        binding.f36691f.setAdapter(bVar);
        binding.f36691f.setHasFixedSize(true);
        binding.f36691f.m4060j(new C7352d((int) C12934j.m49514a(8.0d), false, false, false, 8, null));
        ConstraintLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        C7355g.m30811d(root, false, false, false, false, 15, null);
    }

    /* JADX INFO: renamed from: f */
    private final void m33908f(StepStyles.SelfieStepStyle styles, C6913a systemUiController) {
        StepStyles.StepPaddingStyleContainer screen;
        StyleElements.SizeSet base;
        StyleElements.Size right;
        Double dp2;
        StepStyles.StepPaddingStyleContainer screen2;
        StyleElements.SizeSet base2;
        StyleElements.Size left;
        Double dp3;
        StepStyles.StepCancelButtonComponentStyleContainer base3;
        ButtonCancelComponentStyle base4;
        TextBasedComponentStyle titleStyleValue = styles.getTitleStyleValue();
        if (titleStyleValue != null) {
            TextView textView = this.binding.f36694i;
            textView.setPadding(textView.getPaddingLeft(), 0, this.binding.f36694i.getPaddingRight(), 0);
            TextView title = this.binding.f36694i;
            Intrinsics.checkNotNullExpressionValue(title, "title");
            C13381h0.m51043l(title, titleStyleValue, null, 2, null);
        }
        TextBasedComponentStyle textStyleValue = styles.getTextStyleValue();
        if (textStyleValue != null) {
            TextView textView2 = this.binding.f36687b;
            textView2.setPadding(textView2.getPaddingLeft(), 0, this.binding.f36687b.getPaddingRight(), 0);
            TextView body = this.binding.f36687b;
            Intrinsics.checkNotNullExpressionValue(body, "body");
            C13381h0.m51043l(body, textStyleValue, null, 2, null);
            this.adapter.m33923H(textStyleValue);
        }
        Integer backgroundColorValue = styles.getBackgroundColorValue();
        if (backgroundColorValue != null) {
            int iIntValue = backgroundColorValue.intValue();
            this.binding.getRoot().setBackgroundColor(iIntValue);
            if (systemUiController != null) {
                Context context = this.binding.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                systemUiController.m29014a(context, iIntValue);
            }
        }
        Context context2 = this.binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Drawable drawableM5446a = C0934d.m5446a(styles, context2);
        if (drawableM5446a != null) {
            this.binding.getRoot().setBackground(drawableM5446a);
        }
        Integer headerButtonColorValue = styles.getHeaderButtonColorValue();
        if (headerButtonColorValue != null) {
            this.binding.f36690e.setControlsColor(headerButtonColorValue.intValue());
        }
        ButtonSubmitComponentStyle buttonPrimaryStyleValue = styles.getButtonPrimaryStyleValue();
        if (buttonPrimaryStyleValue != null) {
            PersonaMaterialButton usePhotosButton = this.binding.f36695j;
            Intrinsics.checkNotNullExpressionValue(usePhotosButton, "usePhotosButton");
            C13374e.m51015h(usePhotosButton, buttonPrimaryStyleValue, false, false, false, 14, null);
        }
        StepStyles.StepSecondaryButtonComponentStyle buttonSecondaryStyle = styles.getButtonSecondaryStyle();
        if (buttonSecondaryStyle != null && (base3 = buttonSecondaryStyle.getBase()) != null && (base4 = base3.getBase()) != null) {
            PersonaMaterialButton retakeButton = this.binding.f36692g;
            Intrinsics.checkNotNullExpressionValue(retakeButton, "retakeButton");
            C13374e.m51015h(retakeButton, base4, false, false, false, 14, null);
        }
        Integer headerButtonColorValue2 = styles.getHeaderButtonColorValue();
        if (headerButtonColorValue2 != null) {
            this.binding.f36690e.setControlsColor(headerButtonColorValue2.intValue());
        }
        StepStyles.StepPaddingStyle padding = styles.getPadding();
        if (padding != null && (screen2 = padding.getScreen()) != null && (base2 = screen2.getBase()) != null && (left = base2.getLeft()) != null && (dp3 = left.getDp()) != null) {
            this.binding.f36693h.setGuidelineBegin((int) C12934j.m49514a(dp3.doubleValue()));
        }
        StepStyles.StepPaddingStyle padding2 = styles.getPadding();
        if (padding2 == null || (screen = padding2.getScreen()) == null || (base = screen.getBase()) == null || (right = base.getRight()) == null || (dp2 = right.getDp()) == null) {
            return;
        }
        this.binding.f36688c.setGuidelineEnd((int) C12934j.m49514a(dp2.doubleValue()));
    }

    /* JADX INFO: renamed from: i */
    public static final void m33909i(C8301q5.d.f fVar, View view) {
        fVar.m33846f().invoke();
    }

    /* JADX INFO: renamed from: j */
    public static final void m33910j(C8301q5.d.f fVar, View view) {
        fVar.m33845e().invoke();
    }

    /* JADX INFO: renamed from: k */
    public static final Unit m33911k(C8301q5.d.f fVar) {
        fVar.m33843c().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: l */
    public static final Unit m33912l(C8301q5.d.f fVar) {
        fVar.m33844d().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: g */
    public final void m33913g(@NotNull final C8301q5.d.f rendering, @Nullable C6913a systemUiController) {
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        C9761f c9761f = this.binding;
        if (rendering.m33847g().size() <= 1) {
            c9761f.f36691f.setLayoutManager(this.singleItemLayoutManager);
        } else {
            c9761f.f36691f.setLayoutManager(this.multiItemLayoutManager);
        }
        if (StringsKt.m30512p0(rendering.getStrings().getTitle())) {
            c9761f.f36694i.setVisibility(8);
        } else {
            c9761f.f36694i.setVisibility(0);
            TextView title = c9761f.f36694i;
            Intrinsics.checkNotNullExpressionValue(title, "title");
            C11100h.m43716e(title, rendering.getStrings().getTitle());
        }
        TextView body = c9761f.f36687b;
        Intrinsics.checkNotNullExpressionValue(body, "body");
        C11100h.m43716e(body, rendering.getStrings().getDescription());
        c9761f.f36695j.setText(rendering.getStrings().getSubmitButton());
        c9761f.f36695j.setOnClickListener(new View.OnClickListener() { // from class: mq.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C8331v0.m33909i(rendering, view);
            }
        });
        c9761f.f36692g.setText(rendering.getStrings().getRetakeButton());
        c9761f.f36692g.setOnClickListener(new View.OnClickListener() { // from class: mq.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C8331v0.m33910j(rendering, view);
            }
        });
        if (rendering.getStyles() != null) {
            m33908f(rendering.getStyles(), systemUiController);
        }
        this.adapter.m33925J(rendering.getStrings());
        this.adapter.m33924I(rendering.m33847g());
        C6663a c6663aM33842b = rendering.getNavigationState();
        Function0 function0 = new Function0() { // from class: mq.t0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8331v0.m33911k(rendering);
            }
        };
        Function0 function1 = new Function0() { // from class: mq.u0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8331v0.m33912l(rendering);
            }
        };
        Pi2NavigationBar navigationBar = this.binding.f36690e;
        Intrinsics.checkNotNullExpressionValue(navigationBar, "navigationBar");
        ConstraintLayout root = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        StepStyles.SelfieStepStyle selfieStepStyleM33849i = rendering.getStyles();
        Rect rectM43719h = selfieStepStyleM33849i != null ? C11100h.m43719h(selfieStepStyleM33849i) : null;
        String strM33841a = rendering.getNavBarTitle();
        StepStyles.SelfieStepStyle selfieStepStyleM33849i2 = rendering.getStyles();
        C12960c.m49565e(c6663aM33842b, function0, function1, null, navigationBar, root, rectM43719h, strM33841a, selfieStepStyleM33849i2 != null ? selfieStepStyleM33849i2.getNavBarTitleStyleValue() : null, 8, null);
    }

    @Override // p313nn.InterfaceC8801k
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void mo21782a(@NotNull C8301q5.d.f rendering, @NotNull ViewEnvironment viewEnvironment) {
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
        m33913g(rendering, C6915c.m29018a(viewEnvironment));
    }
}
