package mq;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.C0339c;
import androidx.p637lifecycle.AbstractC0704m;
import androidx.p637lifecycle.C0718t;
import androidx.p637lifecycle.InterfaceC0716s;
import as.C0933c;
import as.C0934d;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.RemoteImage;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.ButtonSubmitComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaMaterialButton;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import com.withpersona.sdk2.inquiry.shared.p054ui.ThemeableLottieAnimationView;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import ir.C6663a;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kr.C7355g;
import kr.C7369u;
import lt.AbstractC7694e;
import lu.C7713c;
import lu.C7724n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0997k;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p217jc.C6833b;
import p226jq.C6904a;
import p227jr.C6913a;
import p227jr.C6915c;
import p313nn.C8816y;
import p313nn.InterfaceC8784b0;
import p313nn.InterfaceC8801k;
import p313nn.ViewEnvironment;
import p345oq.C9760e;
import p369pu.InterfaceC10125n;
import p428rq.PoseInfo;
import p568xn.EnumC12881a;
import p571xq.C12928g;
import p571xq.C12929g0;
import p571xq.C12934j;
import p571xq.C12957z;
import p572xr.C12960c;
import p575xu.InterfaceC12969c;
import p603yr.C13374e;
import p603yr.C13378g;
import p603yr.C13381h0;
import p634zt.C13947o;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.Charsets;
import sr.C11100h;

/* JADX INFO: renamed from: mq.l0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00162\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006)"}, m29992d2 = {"Lmq/l0;", "Lnn/k;", "Lmq/q5$d$b;", "Loq/e;", "binding", "<init>", "(Loq/e;)V", "rendering", "Lnn/z;", "viewEnvironment", BuildConfig.FLAVOR, "h", "(Lmq/q5$d$b;Lnn/z;)V", "Ljr/a;", "systemUiController", "g", "(Lmq/q5$d$b;Ljr/a;)V", "Lmq/z0;", "selfieType", BuildConfig.FLAVOR, "Lxn/a;", "orderedPoses", "Lkotlin/Pair;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "f", "(Lmq/z0;Ljava/util/List;)Lkotlin/Pair;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;", "styles", "l", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;)V", "e", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;Ljr/a;)V", "b", "Loq/e;", "Landroid/view/View;", "c", "Landroid/view/View;", "currentInstructionAssetView", "d", "a", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8261l0 implements InterfaceC8801k<C8301q5.d.b> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C9760e binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public View currentInstructionAssetView;

    /* JADX INFO: renamed from: mq.l0$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J2\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00020\u000f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Lmq/l0$a;", "Lnn/b0;", "Lmq/q5$d$b;", "<init>", "()V", "initialRendering", "Lnn/z;", "initialViewEnvironment", "Landroid/content/Context;", "contextForNewView", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "b", "(Lmq/q5$d$b;Lnn/z;Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;", "Lxu/c;", "getType", "()Lxu/c;", Payload.TYPE, "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion implements InterfaceC8784b0<C8301q5.d.b> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC8784b0<C8301q5.d.b> f30757a;

        /* JADX INFO: renamed from: mq.l0$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class C14150a extends C7265k implements InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, C9760e> {

            /* JADX INFO: renamed from: a */
            public static final C14150a f30758a = new C14150a();

            public C14150a() {
                super(3, C9760e.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/selfie/databinding/Pi2SelfieInstructionsBinding;", 0);
            }

            /* JADX INFO: renamed from: d */
            public final C9760e m33316d(LayoutInflater p8, ViewGroup viewGroup, boolean z10) {
                Intrinsics.checkNotNullParameter(p8, "p0");
                return C9760e.m39106c(p8, viewGroup, z10);
            }

            @Override // p369pu.InterfaceC10125n
            public /* bridge */ /* synthetic */ C9760e invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
                return m33316d(layoutInflater, viewGroup, bool.booleanValue());
            }
        }

        /* JADX INFO: renamed from: mq.l0$a$b */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class b extends C7265k implements Function1<C9760e, C8261l0> {

            /* JADX INFO: renamed from: a */
            public static final b f30759a = new b();

            public b() {
                super(1, C8261l0.class, "<init>", "<init>(Lcom/withpersona/sdk2/inquiry/selfie/databinding/Pi2SelfieInstructionsBinding;)V", 0);
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final C8261l0 invoke(C9760e p8) {
                Intrinsics.checkNotNullParameter(p8, "p0");
                return new C8261l0(p8);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public View mo16600a(@NotNull C8301q5.d.b initialRendering, @NotNull ViewEnvironment initialViewEnvironment, @NotNull Context contextForNewView, @Nullable ViewGroup container) {
            Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
            Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
            Intrinsics.checkNotNullParameter(contextForNewView, "contextForNewView");
            return this.f30757a.mo16600a(initialRendering, initialViewEnvironment, contextForNewView, container);
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        public InterfaceC12969c<? super C8301q5.d.b> getType() {
            return this.f30757a.getType();
        }

        public Companion() {
            InterfaceC8801k.Companion companion = InterfaceC8801k.INSTANCE;
            this.f30757a = new C8816y(C7252d0.m30323b(C8301q5.d.b.class), C14150a.f30758a, b.f30759a);
        }
    }

    /* JADX INFO: renamed from: mq.l0$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.SelfieInstructionsRunner$showRendering$1$5", m26366f = "SelfieInstructionsRunner.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f30760t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ C9760e f30761u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ int f30762v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C8301q5.d.b f30763w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ String f30764x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C9760e c9760e, int i10, C8301q5.d.b bVar, String str, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f30761u = c9760e;
            this.f30762v = i10;
            this.f30763w = bVar;
            this.f30764x = str;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new b(this.f30761u, this.f30762v, this.f30763w, this.f30764x, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f30760t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            InputStream inputStreamOpenRawResource = this.f30761u.f36678f.getContext().getResources().openRawResource(this.f30762v);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8), 8192);
            try {
                String strM31891h = C7724n.m31891h(bufferedReader);
                C7713c.m31849a(bufferedReader, null);
                StepStyles.SelfieStepStyle selfieStepStyleM33783n = this.f30763w.getStyles();
                this.f30761u.f36678f.m9158z(C13378g.m51025g(strM31891h, selfieStepStyleM33783n != null ? selfieStepStyleM33783n.getSelfieStartIconStyle() : null, new String[]{"#01099C", "#02089C"}, new String[]{"#7378FD"}, new String[]{"#D3D5FF"}, new String[]{"#FFFFFF"}), this.f30764x);
                return Unit.f28062a;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C7713c.m31849a(bufferedReader, th2);
                    throw th3;
                }
            }
        }
    }

    public C8261l0(@NotNull C9760e binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        ScrollView root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        C7355g.m30811d(root, false, false, false, false, 15, null);
    }

    /* JADX INFO: renamed from: i */
    public static final void m33307i(C8301q5.d.b bVar, View view) {
        bVar.m33777h().invoke();
    }

    /* JADX INFO: renamed from: j */
    public static final Unit m33308j(C8301q5.d.b bVar) {
        bVar.m33775f().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: k */
    public static final Unit m33309k(C8301q5.d.b bVar) {
        bVar.m33776g().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: e */
    public final void m33310e(StepStyles.SelfieStepStyle styles, C6913a systemUiController) {
        StepStyles.StepPaddingStyleContainer screen;
        StyleElements.SizeSet base;
        StyleElements.Size right;
        Double dp2;
        StepStyles.StepPaddingStyleContainer screen2;
        StyleElements.SizeSet base2;
        StyleElements.Size left;
        Double dp3;
        TextBasedComponentStyle titleStyleValue = styles.getTitleStyleValue();
        if (titleStyleValue != null) {
            TextView textView = this.binding.f36685m;
            textView.setPadding(textView.getPaddingLeft(), 0, this.binding.f36685m.getPaddingRight(), 0);
            TextView textviewSelfieStartTitle = this.binding.f36685m;
            Intrinsics.checkNotNullExpressionValue(textviewSelfieStartTitle, "textviewSelfieStartTitle");
            C13381h0.m51043l(textviewSelfieStartTitle, titleStyleValue, null, 2, null);
        }
        TextBasedComponentStyle textStyleValue = styles.getTextStyleValue();
        if (textStyleValue != null) {
            TextView textView2 = this.binding.f36684l;
            textView2.setPadding(textView2.getPaddingLeft(), 0, this.binding.f36684l.getPaddingRight(), 0);
            TextView textviewSelfieStartBody = this.binding.f36684l;
            Intrinsics.checkNotNullExpressionValue(textviewSelfieStartBody, "textviewSelfieStartBody");
            C13381h0.m51043l(textviewSelfieStartBody, textStyleValue, null, 2, null);
        }
        TextBasedComponentStyle disclaimerStyleValue = styles.getDisclaimerStyleValue();
        if (disclaimerStyleValue != null) {
            TextView textView3 = this.binding.f36683k;
            textView3.setPadding(textView3.getPaddingLeft(), 0, this.binding.f36683k.getPaddingRight(), 0);
            TextView textviewSelfieDisclosure = this.binding.f36683k;
            Intrinsics.checkNotNullExpressionValue(textviewSelfieDisclosure, "textviewSelfieDisclosure");
            C13381h0.m51043l(textviewSelfieDisclosure, disclaimerStyleValue, null, 2, null);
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
            this.binding.f36679g.setControlsColor(headerButtonColorValue.intValue());
        }
        ButtonSubmitComponentStyle buttonPrimaryStyleValue = styles.getButtonPrimaryStyleValue();
        if (buttonPrimaryStyleValue != null) {
            PersonaMaterialButton startButton = this.binding.f36681i;
            Intrinsics.checkNotNullExpressionValue(startButton, "startButton");
            C13374e.m51015h(startButton, buttonPrimaryStyleValue, false, false, false, 14, null);
        }
        StepStyles.StepPaddingStyle padding = styles.getPadding();
        if (padding != null && (screen2 = padding.getScreen()) != null && (base2 = screen2.getBase()) != null && (left = base2.getLeft()) != null && (dp3 = left.getDp()) != null) {
            this.binding.f36682j.setGuidelineBegin((int) C12934j.m49514a(dp3.doubleValue()));
        }
        StepStyles.StepPaddingStyle padding2 = styles.getPadding();
        if (padding2 == null || (screen = padding2.getScreen()) == null || (base = screen.getBase()) == null || (right = base.getRight()) == null || (dp2 = right.getDp()) == null) {
            return;
        }
        this.binding.f36676d.setGuidelineEnd((int) C12934j.m49514a(dp2.doubleValue()));
    }

    /* JADX INFO: renamed from: f */
    public final Pair<Integer, String> m33311f(InterfaceC8359z0 selfieType, List<? extends EnumC12881a> orderedPoses) {
        if (Intrinsics.m30301c(selfieType, InterfaceC8359z0.a.f31625a) || orderedPoses.size() == 1) {
            return C13951s.m52708a(Integer.valueOf(C8358z.f31619b), "pi2_head_turning_center");
        }
        return CollectionsKt.m30035f0(orderedPoses, 1) == EnumC12881a.Right ? C13951s.m52708a(Integer.valueOf(C8358z.f31620c), "pi2_head_turning_reversed") : C13951s.m52708a(Integer.valueOf(C8358z.f31618a), "pi2_head_turning");
    }

    /* JADX INFO: renamed from: g */
    public final void m33312g(@NotNull final C8301q5.d.b rendering, @Nullable C6913a systemUiController) {
        InterfaceC0716s interfaceC0716sM49498c;
        AbstractC0704m abstractC0704mM3722a;
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        C9760e c9760e = this.binding;
        Context context = c9760e.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Integer numM49559f = C12957z.m49559f(context, C6904a.f27201t, null, false, 6, null);
        if (numM49559f != null) {
            this.binding.f36677e.setImageResource(numM49559f.intValue());
            this.binding.f36677e.setVisibility(0);
        }
        if (rendering.getErrorMessage() != null) {
            ScrollView root = this.binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            C12929g0.m49507b(root, rendering.getErrorMessage(), rendering.m33778i(), null, 4, 3000, 8, null);
        }
        TextView textviewSelfieStartTitle = c9760e.f36685m;
        Intrinsics.checkNotNullExpressionValue(textviewSelfieStartTitle, "textviewSelfieStartTitle");
        C7369u.m30836b(textviewSelfieStartTitle, rendering.getCom.withpersona.sdk2.inquiry.network.dto.ui.components.Title.type java.lang.String());
        c9760e.f36684l.setText(rendering.getPrompt());
        AbstractC7694e.m31781b(c9760e.f36683k.getContext()).mo31782c(c9760e.f36683k, rendering.getDisclosure());
        c9760e.f36681i.setText(rendering.getStart());
        c9760e.f36681i.setOnClickListener(new View.OnClickListener() { // from class: mq.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C8261l0.m33307i(rendering, view);
            }
        });
        C6663a c6663aM33774e = rendering.getNavigationState();
        Function0 function0 = new Function0() { // from class: mq.j0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8261l0.m33308j(rendering);
            }
        };
        Function0 function1 = new Function0() { // from class: mq.k0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8261l0.m33309k(rendering);
            }
        };
        Pi2NavigationBar navigationBar = c9760e.f36679g;
        Intrinsics.checkNotNullExpressionValue(navigationBar, "navigationBar");
        ScrollView root2 = c9760e.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        StepStyles.SelfieStepStyle selfieStepStyleM33783n = rendering.getStyles();
        Rect rectM43719h = selfieStepStyleM33783n != null ? C11100h.m43719h(selfieStepStyleM33783n) : null;
        String strM33773d = rendering.getNavBarTitle();
        StepStyles.SelfieStepStyle selfieStepStyleM33783n2 = rendering.getStyles();
        C12960c.m49565e(c6663aM33774e, function0, function1, null, navigationBar, root2, rectM43719h, strM33773d, selfieStepStyleM33783n2 != null ? selfieStepStyleM33783n2.getNavBarTitleStyleValue() : null, 8, null);
        Context context2 = this.binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Integer numM49559f2 = C12957z.m49559f(context2, C6904a.f27196o, null, false, 6, null);
        if (rendering.getInstructionAsset() != null) {
            if (this.currentInstructionAssetView == null) {
                RemoteImage remoteImageM33772c = rendering.getInstructionAsset();
                ConstraintLayout nestedUiContainer = c9760e.f36680h;
                Intrinsics.checkNotNullExpressionValue(nestedUiContainer, "nestedUiContainer");
                this.currentInstructionAssetView = C0933c.m5439f(remoteImageM33772c, nestedUiContainer, false, 2, null);
                c9760e.f36678f.setVisibility(8);
            }
        } else if (numM49559f2 != null) {
            c9760e.f36678f.setAnimation(numM49559f2.intValue());
            c9760e.f36678f.m9156x();
        } else {
            InterfaceC8359z0 interfaceC8359z0M33781l = rendering.getSelfieType();
            List<PoseInfo> listM33779j = rendering.m33779j();
            ArrayList arrayList = new ArrayList(C7222q.m30228u(listM33779j, 10));
            Iterator<T> it = listM33779j.iterator();
            while (it.hasNext()) {
                arrayList.add(((PoseInfo) it.next()).getPose());
            }
            Pair<Integer, String> pairM33311f = m33311f(interfaceC8359z0M33781l, arrayList);
            int iIntValue = pairM33311f.m29998a().intValue();
            String strM29999b = pairM33311f.m29999b();
            Context context3 = c9760e.f36678f.getContext();
            if (context3 != null && (interfaceC0716sM49498c = C12928g.m49498c(context3)) != null && (abstractC0704mM3722a = C0718t.m3722a(interfaceC0716sM49498c)) != null) {
                C0997k.m5804d(abstractC0704mM3722a, null, null, new b(c9760e, iIntValue, rendering, strM29999b, null), 3, null);
            }
            m33314l(rendering.getStyles());
        }
        if (rendering.getStyles() != null) {
            m33310e(rendering.getStyles(), systemUiController);
        }
    }

    @Override // p313nn.InterfaceC8801k
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void mo21782a(@NotNull C8301q5.d.b rendering, @NotNull ViewEnvironment viewEnvironment) {
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
        m33312g(rendering, C6915c.m29018a(viewEnvironment));
    }

    /* JADX INFO: renamed from: l */
    public final void m33314l(StepStyles.SelfieStepStyle styles) {
        if (styles == null) {
            ThemeableLottieAnimationView themeableLottieAnimationView = this.binding.f36678f;
            int color = Color.parseColor("#022050");
            Context context = this.binding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            themeableLottieAnimationView.m17773F(color, C12957z.m49557d(context, C6833b.f26322m, null, false, 6, null));
            ThemeableLottieAnimationView themeableLottieAnimationView2 = this.binding.f36678f;
            int color2 = Color.parseColor("#AA85FF");
            Context context2 = this.binding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            themeableLottieAnimationView2.m17773F(color2, C12957z.m49557d(context2, C6833b.f26323n, null, false, 6, null));
            Context context3 = this.binding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            int iM49557d = C12957z.m49557d(context3, C6833b.f26323n, null, false, 6, null);
            Context context4 = this.binding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            this.binding.f36678f.m17773F(Color.parseColor("#DBCCFF"), C0339c.m1915c(iM49557d, C12957z.m49557d(context4, C6833b.f26324o, null, false, 6, null), 0.66f));
        }
    }
}
