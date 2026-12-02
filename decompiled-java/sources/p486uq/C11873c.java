package p486uq;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.C0320c;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.p637lifecycle.AbstractC0704m;
import androidx.p637lifecycle.C0718t;
import androidx.p637lifecycle.InterfaceC0716s;
import as.C0933c;
import as.C0934d;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.network.dto.PendingPageTextPosition;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.RemoteImage;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Title;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import er.C4468c;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import ir.C6663a;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import kr.C7349a0;
import kr.C7355g;
import lu.C7713c;
import lu.C7724n;
import mq.C8358z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0997k;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p226jq.C6904a;
import p227jr.C6913a;
import p345oq.C9764i;
import p571xq.C12928g;
import p571xq.C12934j;
import p571xq.C12957z;
import p572xr.C12960c;
import p603yr.C13378g;
import p603yr.C13381h0;
import p634zt.C13944l;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7214m;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.Charsets;
import p638kotlin.text.StringsKt;
import sr.C11100h;

/* JADX INFO: renamed from: uq.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ§\u0001\u0010#\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0\u001bH\u0016¢\u0006\u0004\b#\u0010$J)\u0010&\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010%\u001a\u00020\u0012H\u0002¢\u0006\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010,R\u0014\u00100\u001a\u00020+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00061"}, m29992d2 = {"Luq/c;", "Luq/g;", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "container", "<init>", "(Landroid/content/Context;Landroid/view/ViewGroup;)V", BuildConfig.FLAVOR, "a", "()V", "Ljr/a;", "systemUiController", "Ler/c;", "sdkFilesManager", BuildConfig.FLAVOR, Title.type, "description", "Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;", "pendingPageTextVerticalPosition", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;", "customLoadingAsset", "navBarTitle", "Lir/a;", "navigationState", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;", "styles", "Lkotlin/Function0;", "onBack", "onCancel", "centerSelfieFilePath", "uploadScanningHintText", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "recoverableSubmitError", "onRetrySubmit", "b", "(Ljr/a;Ler/c;Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;Ljava/lang/String;Lir/a;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;Lkotlin/jvm/functions/Function0;)V", "textPosition", "e", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;Ljr/a;Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;)V", "Loq/i;", "Loq/i;", "binding", "Landroid/view/View;", "Landroid/view/View;", "currentLoadingAssetView", "getRoot", "()Landroid/view/View;", "root", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11873c implements InterfaceC11877g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C9764i binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public View currentLoadingAssetView;

    /* JADX INFO: renamed from: uq.c$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f43509a;

        static {
            int[] iArr = new int[StyleElements.PositionType.values().length];
            try {
                iArr[StyleElements.PositionType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StyleElements.PositionType.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StyleElements.PositionType.END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f43509a = iArr;
        }
    }

    /* JADX INFO: renamed from: uq.c$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.submittingScreen.BasicSelfieSubmittingViewController$bind$1$3", m26366f = "BasicSelfieSubmittingViewController.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f43510t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ C9764i f43511u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ StepStyles.SelfieStepStyle f43512v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C9764i c9764i, StepStyles.SelfieStepStyle selfieStepStyle, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f43511u = c9764i;
            this.f43512v = selfieStepStyle;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new b(this.f43511u, this.f43512v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f43510t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            InputStream inputStreamOpenRawResource = this.f43511u.f36708h.getContext().getResources().openRawResource(C8358z.f31623f);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8), 8192);
            try {
                String strM31891h = C7724n.m31891h(bufferedReader);
                C7713c.m31849a(bufferedReader, null);
                StepStyles.SelfieStepStyle selfieStepStyle = this.f43512v;
                Integer strokeColorValue = selfieStepStyle != null ? selfieStepStyle.getStrokeColorValue() : null;
                StepStyles.SelfieStepStyle selfieStepStyle2 = this.f43512v;
                Integer fillColorValue = selfieStepStyle2 != null ? selfieStepStyle2.getFillColorValue() : null;
                StepStyles.SelfieStepStyle selfieStepStyle3 = this.f43512v;
                this.f43511u.f36708h.m9158z(C13378g.m51026h(strM31891h, strokeColorValue, fillColorValue, selfieStepStyle3 != null ? selfieStepStyle3.getBackgroundColorValue() : null, new String[]{"#01099C", "#02089C"}, new String[]{"#7378FD"}, new String[]{"#D3D5FF"}, new String[]{"#FFFFFF"}), "pi2_selfie_processing");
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

    public C11873c(@NotNull Context context, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        C9764i c9764iM39118c = C9764i.m39118c(LayoutInflater.from(context), viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(c9764iM39118c, "inflate(...)");
        this.binding = c9764iM39118c;
    }

    /* JADX INFO: renamed from: f */
    public static final Unit m45959f(Function0 function0) {
        function0.invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: g */
    public static final Unit m45960g(Function0 function0) {
        function0.invoke();
        return Unit.f28062a;
    }

    @Override // p486uq.InterfaceC11877g
    /* JADX INFO: renamed from: a */
    public void mo45961a() {
        ConstraintLayout root = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        C7355g.m30811d(root, false, false, false, false, 15, null);
    }

    @Override // p486uq.InterfaceC11877g
    /* JADX INFO: renamed from: b */
    public void mo45962b(@Nullable C6913a systemUiController, @NotNull C4468c sdkFilesManager, @NotNull String title, @NotNull String description, @NotNull PendingPageTextPosition pendingPageTextVerticalPosition, @Nullable RemoteImage customLoadingAsset, @Nullable String navBarTitle, @NotNull C6663a navigationState, @Nullable StepStyles.SelfieStepStyle styles, @NotNull final Function0<Unit> onBack, @NotNull final Function0<Unit> onCancel, @Nullable String centerSelfieFilePath, @Nullable String uploadScanningHintText, @Nullable InternalErrorInfo recoverableSubmitError, @NotNull Function0<Unit> onRetrySubmit) {
        InterfaceC0716s interfaceC0716sM49498c;
        AbstractC0704m abstractC0704mM3722a;
        Intrinsics.checkNotNullParameter(sdkFilesManager, "sdkFilesManager");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(pendingPageTextVerticalPosition, "pendingPageTextVerticalPosition");
        Intrinsics.checkNotNullParameter(navigationState, "navigationState");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Intrinsics.checkNotNullParameter(onRetrySubmit, "onRetrySubmit");
        C9764i c9764i = this.binding;
        Function0 function0 = new Function0() { // from class: uq.a
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11873c.m45959f(onBack);
            }
        };
        Function0 function1 = new Function0() { // from class: uq.b
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11873c.m45960g(onCancel);
            }
        };
        Pi2NavigationBar navigationBar = c9764i.f36707g;
        Intrinsics.checkNotNullExpressionValue(navigationBar, "navigationBar");
        ConstraintLayout root = c9764i.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        C12960c.m49565e(navigationState, function0, function1, null, navigationBar, root, styles != null ? C11100h.m43719h(styles) : null, navBarTitle, styles != null ? styles.getNavBarTitleStyleValue() : null, 8, null);
        Context context = c9764i.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Integer numM49559f = C12957z.m49559f(context, C6904a.f27195n, null, false, 6, null);
        if (numM49559f != null) {
            c9764i.f36708h.setAnimation(numM49559f.intValue());
            c9764i.f36708h.m9155w();
        } else {
            Context context2 = c9764i.f36708h.getContext();
            if (context2 != null && (interfaceC0716sM49498c = C12928g.m49498c(context2)) != null && (abstractC0704mM3722a = C0718t.m3722a(interfaceC0716sM49498c)) != null) {
                C0997k.m5804d(abstractC0704mM3722a, null, null, new b(c9764i, styles, null), 3, null);
            }
        }
        if (StringsKt.m30512p0(title)) {
            c9764i.f36710j.setVisibility(8);
        } else {
            c9764i.f36710j.setVisibility(0);
            c9764i.f36710j.setText(title);
            TextView title2 = c9764i.f36710j;
            Intrinsics.checkNotNullExpressionValue(title2, "title");
            C7349a0.m30802f(title2);
        }
        if (description.length() == 0) {
            c9764i.f36703c.setVisibility(8);
        } else {
            c9764i.f36703c.setText(description);
        }
        if (customLoadingAsset != null && this.currentLoadingAssetView == null) {
            ConstraintLayout animationContainer = c9764i.f36702b;
            Intrinsics.checkNotNullExpressionValue(animationContainer, "animationContainer");
            this.currentLoadingAssetView = C0933c.m5438e(customLoadingAsset, animationContainer, true);
            c9764i.f36708h.setVisibility(8);
        }
        if (styles != null) {
            m45963e(styles, systemUiController, pendingPageTextVerticalPosition);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m45963e(StepStyles.SelfieStepStyle styles, C6913a systemUiController, PendingPageTextPosition textPosition) {
        float f10;
        StepStyles.StepPaddingStyleContainer screen;
        StyleElements.SizeSet base;
        StyleElements.Size right;
        Double dp2;
        StepStyles.StepPaddingStyleContainer screen2;
        StyleElements.SizeSet base2;
        StyleElements.Size left;
        Double dp3;
        StyleElements.PositionType pendingPageAlignmentValue = styles.getPendingPageAlignmentValue();
        if (pendingPageAlignmentValue == null) {
            pendingPageAlignmentValue = textPosition == PendingPageTextPosition.TOP ? StyleElements.PositionType.START : StyleElements.PositionType.CENTER;
        }
        int[] iArr = textPosition == PendingPageTextPosition.TOP ? new int[]{this.binding.f36710j.getId(), this.binding.f36703c.getId(), this.binding.f36702b.getId(), this.binding.f36704d.getId()} : new int[]{this.binding.f36702b.getId(), this.binding.f36710j.getId(), this.binding.f36703c.getId(), this.binding.f36704d.getId()};
        C0320c c0320c = new C0320c();
        c0320c.m1753f(this.binding.f36705e);
        int i10 = a.f43509a[pendingPageAlignmentValue.ordinal()];
        if (i10 == 1) {
            f10 = 0.0f;
        } else if (i10 == 2) {
            f10 = 0.5f;
        } else {
            if (i10 != 3) {
                throw new C13944l();
            }
            f10 = 1.0f;
        }
        c0320c.m1764q(0, 3, 0, 4, iArr, null, 2);
        c0320c.m1747F(C7214m.m30165K(iArr), f10);
        c0320c.m1750c(this.binding.f36705e);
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
        TextBasedComponentStyle processingTitleStyleValue = styles.getProcessingTitleStyleValue();
        if (processingTitleStyleValue != null) {
            TextView title = this.binding.f36710j;
            Intrinsics.checkNotNullExpressionValue(title, "title");
            C13381h0.m51043l(title, processingTitleStyleValue, null, 2, null);
        }
        TextBasedComponentStyle processingTextStyleValue = styles.getProcessingTextStyleValue();
        if (processingTextStyleValue != null) {
            TextView body = this.binding.f36703c;
            Intrinsics.checkNotNullExpressionValue(body, "body");
            C13381h0.m51043l(body, processingTextStyleValue, null, 2, null);
        }
        StepStyles.StepPaddingStyle padding = styles.getPadding();
        if (padding != null && (screen2 = padding.getScreen()) != null && (base2 = screen2.getBase()) != null && (left = base2.getLeft()) != null && (dp3 = left.getDp()) != null) {
            this.binding.f36709i.setGuidelineBegin((int) C12934j.m49514a(dp3.doubleValue()));
        }
        StepStyles.StepPaddingStyle padding2 = styles.getPadding();
        if (padding2 == null || (screen = padding2.getScreen()) == null || (base = screen.getBase()) == null || (right = base.getRight()) == null || (dp2 = right.getDp()) == null) {
            return;
        }
        this.binding.f36706f.setGuidelineEnd((int) C12934j.m49514a(dp2.doubleValue()));
    }

    @Override // p486uq.InterfaceC11877g
    @NotNull
    public View getRoot() {
        ConstraintLayout root = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }
}
