package p346or;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.C0320c;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.C1390b;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.ActionButton;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.CancelButton;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.ClickableStack;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.CombinedStepButton;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.CombinedStepImagePreview;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.CompleteButton;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.ESignature;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Footer;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.GovernmentIdNfcScan;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.HorizontalStack;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputAddress;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputCheckbox;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputCheckboxGroup;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputConfirmationCode;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputCurrency;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputDate;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputFileUpload;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputInternationalDb;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputMaskedText;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputMultiSelect;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputNumber;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputPhoneNumber;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputRadioGroup;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputSelect;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputText;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputTextArea;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.JpMyNumberNfcScan;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.LinkButton;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.LocalImage;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Mdoc;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.PrivacyPolicy;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.QRCode;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.RemoteImage;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.SubmitButton;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Text;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Title;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.UiComponentConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.VerifyPersonaButton;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.C3386c;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.C3390g;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.ClickableStackComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.CreatePersonaSheetComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.ESignatureComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.GovernmentIdNfcScanComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputAddressComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputCheckboxComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputCheckboxGroupComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputConfirmationCodeComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputCurrencyComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputDateComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputFileUploadComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputInternationalDbComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputMaskedTextComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputMultiSelectComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputNumberComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputPhoneNumberComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputRadioGroupComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputSelectComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputTextAreaComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputTextComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.JpMyNumberNfcScanComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.MdocComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kr.C7349a0;
import kr.C7355g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p397qr.ActionButtonComponent;
import p397qr.BrandingComponent;
import p397qr.C10365b;
import p397qr.C10366b0;
import p397qr.C10368b2;
import p397qr.C10383d1;
import p397qr.C10386d4;
import p397qr.C10387d5;
import p397qr.C10388d6;
import p397qr.C10390e0;
import p397qr.C10396e6;
import p397qr.C10399f1;
import p397qr.C10411h;
import p397qr.C10413h1;
import p397qr.C10414h2;
import p397qr.C10423i4;
import p397qr.C10432k;
import p397qr.C10433k0;
import p397qr.C10434k1;
import p397qr.C10435k2;
import p397qr.C10446m;
import p397qr.C10449m2;
import p397qr.C10452m5;
import p397qr.C10454n0;
import p397qr.C10460o;
import p397qr.C10463o2;
import p397qr.C10472p4;
import p397qr.C10474q;
import p397qr.C10475q0;
import p397qr.C10477q2;
import p397qr.C10480q5;
import p397qr.C10481r;
import p397qr.C10493s4;
import p397qr.C10498t2;
import p397qr.C10501t5;
import p397qr.C10503u0;
import p397qr.C10504u1;
import p397qr.C10518w1;
import p397qr.C10522w5;
import p397qr.C10524x0;
import p397qr.C10530y;
import p397qr.C10532y1;
import p397qr.C10543z5;
import p397qr.CancelButtonComponent;
import p397qr.CombinedStepButtonComponent;
import p397qr.CompleteButtonComponent;
import p397qr.FooterComponent;
import p397qr.HorizontalStackComponent;
import p397qr.ImagePreviewComponent;
import p397qr.InterfaceC10405g0;
import p397qr.InterfaceC10529x5;
import p397qr.LinkButtonComponent;
import p397qr.LocalImageComponent;
import p397qr.PhoneNumberSnaComponent;
import p397qr.PrivacyPolicyComponent;
import p397qr.QRCodeComponent;
import p397qr.RemoteImageComponent;
import p397qr.SpacerComponent;
import p397qr.SubmitButtonComponent;
import p397qr.TextComponent;
import p397qr.TitleComponent;
import p487ur.C11897t;
import p571xq.C12928g;
import p571xq.C12934j;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: or.v */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JU\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042$\u0010\f\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t0\u00070\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0011\u0010\u0012JM\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042&\u0010\u0018\u001a\"\u0012\u0004\u0012\u00020\u0013\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00152\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ7\u0010\"\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'JU\u0010-\u001a\u00020,2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00192\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00170(2\u0006\u0010+\u001a\u00020*2\u0006\u0010!\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b-\u0010.Jg\u00106\u001a\u00020,2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u00100\u001a\u00020/2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u0002010\u00162\u0006\u0010 \u001a\u00020\u00192\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00170(2\u0006\u0010+\u001a\u00020*2\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u000203H\u0002¢\u0006\u0004\b6\u00107Jm\u0010;\u001a\b\u0012\u0004\u0012\u00020,0\u00062\f\u00108\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u0002010\u00162\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00192\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0017092\u0006\u0010+\u001a\u00020*2\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u000203H\u0002¢\u0006\u0004\b;\u0010<¨\u0006="}, m29992d2 = {"Lor/v;", BuildConfig.FLAVOR, "<init>", "()V", "Lor/i;", "uiScreen", BuildConfig.FLAVOR, "Lkotlin/Pair;", BuildConfig.FLAVOR, "Lkotlin/Function1;", "Lqr/x5;", BuildConfig.FLAVOR, "componentNamesToActions", "Lkotlin/Function0;", "onCancelled", "cancelButtonName", "Lor/s;", "j", "(Lor/i;Ljava/util/List;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)Lor/s;", "Lbr/b;", "binding", "Lkotlin/Function2;", BuildConfig.FLAVOR, "Lor/a;", "initialRendering", BuildConfig.FLAVOR, "shouldApplyFocus", "Lor/j;", "l", "(Lbr/b;Lor/i;Lkotlin/jvm/functions/Function2;Z)Lor/j;", "Landroid/content/Context;", "context", "isLoading", "isModal", "g", "(Landroid/content/Context;Lor/i;ZZZ)Lor/j;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "parentView", "c", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", BuildConfig.FLAVOR, "viewBindings", "Lqr/z5;", "uiComponentHelper", "Landroid/view/View;", "f", "(Landroid/content/Context;Lor/i;ZLjava/util/Map;Lqr/z5;ZZ)Landroid/view/View;", "Lqr/a0;", "component", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/UiComponentConfig;", "componentNameToComponent", BuildConfig.FLAVOR, "minLeftPadding", "minRightPadding", "e", "(Landroid/content/Context;Lqr/a0;Ljava/util/Map;ZLjava/util/Map;Lqr/z5;II)Landroid/view/View;", "components", BuildConfig.FLAVOR, "componentViews", "k", "(Ljava/util/List;Ljava/util/Map;Landroid/content/Context;ZLjava/util/List;Lqr/z5;II)Ljava/util/List;", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9786v {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C9786v f36872a = new C9786v();

    /* JADX INFO: renamed from: d */
    public static final void m39165d(View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(view, 1);
        }
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ C9774j m39166h(C9786v c9786v, Context context, UiComponentScreen c9773i, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            z12 = true;
        }
        return c9786v.m39171g(context, c9773i, z10, z11, z12);
    }

    /* JADX INFO: renamed from: i */
    public static final Unit m39167i(C10543z5 c10543z5) {
        c10543z5.m41739c();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: c */
    public final void m39168c(@NotNull ConstraintLayout parentView) {
        View view;
        Editable text;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        ArrayList<View> focusables = parentView.getFocusables(2);
        Intrinsics.checkNotNullExpressionValue(focusables, "getFocusables(...)");
        int size = focusables.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                view = null;
                break;
            }
            view = focusables.get(i10);
            i10++;
            View view2 = view;
            if ((view2 instanceof EditText) && ((text = ((EditText) view2).getText()) == null || StringsKt.m30512p0(text))) {
                break;
            }
        }
        final View view3 = view;
        if (view3 != null) {
            view3.requestFocus();
            view3.post(new Runnable() { // from class: or.u
                @Override // java.lang.Runnable
                public final void run() {
                    C9786v.m39165d(view3);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public final View m39169e(Context context, FooterComponent component, Map<String, ? extends UiComponentConfig> componentNameToComponent, boolean isLoading, Map<String, ComponentView> viewBindings, C10543z5 uiComponentHelper, int minLeftPadding, int minRightPadding) {
        ArrayList arrayList = new ArrayList();
        List<View> listM39173k = m39173k(C7218o.m30201d(component), componentNameToComponent, context, isLoading, arrayList, uiComponentHelper, minLeftPadding, minRightPadding);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            viewBindings.put(((ComponentView) obj).m39122c().getName(), obj);
        }
        return (View) CollectionsKt.m30033d0(listM39173k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public final View m39170f(Context context, UiComponentScreen uiScreen, boolean isLoading, Map<String, ComponentView> viewBindings, C10543z5 uiComponentHelper, boolean isModal, boolean shouldApplyFocus) {
        List<? extends InterfaceC10529x5> listM30215k;
        int i10;
        C0320c c0320c;
        ComponentView componentView;
        View viewM39123d;
        StepStyles.StepPaddingStyle padding;
        StepStyles.StepPaddingStyleContainer screen;
        StyleElements.SizeSet base;
        StyleElements.Size right;
        Double dp2;
        StepStyles.StepPaddingStyle padding2;
        StepStyles.StepPaddingStyleContainer screen2;
        StyleElements.SizeSet base2;
        StyleElements.Size left;
        Double dp3;
        C11897t c11897tM46046c = C11897t.m46046c(uiComponentHelper.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(c11897tM46046c, "inflate(...)");
        ConstraintLayout constraintLayoutM46048b = c11897tM46046c.getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutM46048b, "getRoot(...)");
        List<InterfaceC10529x5> components = uiScreen.getComponents();
        if (components != null) {
            listM30215k = new ArrayList<>();
            for (Object obj : components) {
                if (!(((InterfaceC10529x5) obj) instanceof FooterComponent)) {
                    listM30215k.add(obj);
                }
            }
        } else {
            listM30215k = C7220p.m30215k();
        }
        List<? extends InterfaceC10529x5> list = listM30215k;
        ArrayList arrayList = new ArrayList();
        Map<String, ? extends UiComponentConfig> mapM18109j = C3390g.m18109j(uiScreen.m39130W0());
        StepStyles.UiStepStyle styles = uiScreen.getStyles();
        int iM49514a = (int) ((styles == null || (padding2 = styles.getPadding()) == null || (screen2 = padding2.getScreen()) == null || (base2 = screen2.getBase()) == null || (left = base2.getLeft()) == null || (dp3 = left.getDp()) == null) ? C12934j.m49514a(24.0d) : C12934j.m49514a(dp3.doubleValue()));
        StepStyles.UiStepStyle styles2 = uiScreen.getStyles();
        List<View> listM39173k = m39173k(list, mapM18109j, context, isLoading, arrayList, uiComponentHelper, iM49514a, (int) ((styles2 == null || (padding = styles2.getPadding()) == null || (screen = padding.getScreen()) == null || (base = screen.getBase()) == null || (right = base.getRight()) == null || (dp2 = right.getDp()) == null) ? C12934j.m49514a(24.0d) : C12934j.m49514a(dp2.doubleValue())));
        C0320c c0320c2 = new C0320c();
        c0320c2.m1753f(constraintLayoutM46048b);
        Iterator<View> it = listM39173k.iterator();
        while (true) {
            i10 = 0;
            if (!it.hasNext()) {
                break;
            }
            View next = it.next();
            next.setId(View.generateViewId());
            next.setSaveEnabled(false);
            constraintLayoutM46048b.addView(next);
            c0320c2.m1755h(next.getId(), 6, 0, 6);
            c0320c2.m1755h(next.getId(), 7, 0, 7);
            c0320c2.m1759l(next.getId(), -2);
            c0320c2.m1758k(next.getId(), 0);
            c0320c2.m1747F(next.getId(), 0.5f);
        }
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj2 = arrayList.get(i11);
            i11++;
            viewBindings.put(((ComponentView) obj2).m39122c().getName(), obj2);
        }
        if (listM39173k.size() > 1) {
            List<View> list2 = listM39173k;
            ArrayList arrayList2 = new ArrayList(C7222q.m30228u(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Integer.valueOf(((View) it2.next()).getId()));
            }
            c0320c2.m1764q(0, 3, 0, 4, CollectionsKt.m30013L0(arrayList2), null, 3);
            c0320c = c0320c2;
            if (uiScreen.getStyles() == null) {
                for (InterfaceC10529x5 interfaceC10529x5 : list) {
                    int i12 = i10 + 1;
                    if (!(interfaceC10529x5 instanceof SpacerComponent) && (componentView = (ComponentView) viewBindings.get(interfaceC10529x5.getName())) != null && (viewM39123d = componentView.m39123d()) != null && i10 != C7220p.m30217m(list)) {
                        c0320c.m1746E(viewM39123d.getId(), 4, (int) C12934j.m49514a(16.0d));
                    }
                    i10 = i12;
                }
            }
        } else {
            c0320c = c0320c2;
        }
        if (!isModal) {
            constraintLayoutM46048b.setPadding(constraintLayoutM46048b.getPaddingLeft(), constraintLayoutM46048b.getPaddingTop(), constraintLayoutM46048b.getPaddingRight(), (int) C12934j.m49514a(24.0d));
        }
        c0320c.m1750c(constraintLayoutM46048b);
        Context context2 = c11897tM46046c.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        if (!C12928g.m49502g(context2) && shouldApplyFocus) {
            m39168c(constraintLayoutM46048b);
        }
        ConstraintLayout constraintLayoutM46048b2 = c11897tM46046c.getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutM46048b2, "getRoot(...)");
        return constraintLayoutM46048b2;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final C9774j m39171g(@NotNull Context context, @NotNull UiComponentScreen uiScreen, boolean isLoading, boolean isModal, boolean shouldApplyFocus) {
        FooterComponent c10358a0;
        StepStyles.StepPaddingStyle padding;
        StepStyles.StepPaddingStyleContainer screen;
        StyleElements.SizeSet base;
        StyleElements.Size right;
        Double dp2;
        StepStyles.StepPaddingStyle padding2;
        StepStyles.StepPaddingStyleContainer screen2;
        StyleElements.SizeSet base2;
        StyleElements.Size left;
        Double dp3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uiScreen, "uiScreen");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        final C10543z5 c10543z5 = new C10543z5(context);
        View viewM39170f = m39170f(context, uiScreen, isLoading, linkedHashMap, c10543z5, isModal, shouldApplyFocus);
        List<InterfaceC10529x5> components = uiScreen.getComponents();
        View viewM39169e = null;
        if (components != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : components) {
                if (obj instanceof FooterComponent) {
                    arrayList.add(obj);
                }
            }
            c10358a0 = (FooterComponent) CollectionsKt.firstOrNull(arrayList);
        } else {
            c10358a0 = null;
        }
        if (c10358a0 != null) {
            Map<String, UiComponentConfig> mapM18109j = C3390g.m18109j(uiScreen.m39130W0());
            StepStyles.UiStepStyle styles = uiScreen.getStyles();
            int iM49514a = (int) ((styles == null || (padding2 = styles.getPadding()) == null || (screen2 = padding2.getScreen()) == null || (base2 = screen2.getBase()) == null || (left = base2.getLeft()) == null || (dp3 = left.getDp()) == null) ? C12934j.m49514a(24.0d) : C12934j.m49514a(dp3.doubleValue()));
            StepStyles.UiStepStyle styles2 = uiScreen.getStyles();
            viewM39169e = m39169e(context, c10358a0, mapM18109j, isLoading, linkedHashMap, c10543z5, iM49514a, (int) ((styles2 == null || (padding = styles2.getPadding()) == null || (screen = padding.getScreen()) == null || (base = screen.getBase()) == null || (right = base.getRight()) == null || (dp2 = right.getDp()) == null) ? C12934j.m49514a(24.0d) : C12934j.m49514a(dp2.doubleValue())));
            linkedHashMap = linkedHashMap;
            c10543z5 = c10543z5;
        }
        C7349a0.m30798b(viewM39170f, new Function0() { // from class: or.t
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C9786v.m39167i(c10543z5);
            }
        });
        return new C9774j(new C9775k(linkedHashMap), viewM39170f, viewM39169e);
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final UiStepBottomSheet m39172j(@NotNull UiComponentScreen uiScreen, @NotNull List<? extends Pair<String, ? extends Function1<? super InterfaceC10529x5, Unit>>> componentNamesToActions, @NotNull Function0<Unit> onCancelled, @Nullable String cancelButtonName) {
        Intrinsics.checkNotNullParameter(uiScreen, "uiScreen");
        Intrinsics.checkNotNullParameter(componentNamesToActions, "componentNamesToActions");
        Intrinsics.checkNotNullParameter(onCancelled, "onCancelled");
        return new UiStepBottomSheet(uiScreen, componentNamesToActions, onCancelled, cancelButtonName, false, 16, null);
    }

    /* JADX WARN: Code duplicated, block: B:133:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:141:0x04b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x000d A[SYNTHETIC] */
    /* JADX INFO: renamed from: k */
    public final List<View> m39173k(List<? extends InterfaceC10529x5> components, Map<String, ? extends UiComponentConfig> componentNameToComponent, Context context, boolean isLoading, List<ComponentView> componentViews, C10543z5 uiComponentHelper, int minLeftPadding, int minRightPadding) {
        List<ComponentView> list;
        View viewM41584b;
        C10543z5 c10543z5 = uiComponentHelper;
        ArrayList arrayList = new ArrayList();
        for (InterfaceC10529x5 interfaceC10529x5 : components) {
            if (interfaceC10529x5 instanceof ActionButtonComponent) {
                ActionButtonComponent c10357a = (ActionButtonComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig = componentNameToComponent.get(c10357a.getName());
                Intrinsics.m30302d(uiComponentConfig, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.ActionButton");
                viewM41584b = C10365b.m41404a(c10357a, c10543z5, (ActionButton) uiComponentConfig);
            } else if (interfaceC10529x5 instanceof CancelButtonComponent) {
                CancelButtonComponent c10425j = (CancelButtonComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig2 = componentNameToComponent.get(c10425j.getName());
                Intrinsics.m30302d(uiComponentConfig2, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.CancelButton");
                viewM41584b = C10432k.m41590a(c10425j, c10543z5, (CancelButton) uiComponentConfig2);
            } else if (interfaceC10529x5 instanceof CombinedStepButtonComponent) {
                CombinedStepButtonComponent c10453n = (CombinedStepButtonComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig3 = componentNameToComponent.get(c10453n.getName());
                Intrinsics.m30302d(uiComponentConfig3, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.CombinedStepButton");
                viewM41584b = C10460o.m41639a(c10453n, c10543z5, (CombinedStepButton) uiComponentConfig3);
            } else if (interfaceC10529x5 instanceof CompleteButtonComponent) {
                CompleteButtonComponent c10467p = (CompleteButtonComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig4 = componentNameToComponent.get(c10467p.getName());
                Intrinsics.m30302d(uiComponentConfig4, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.CompleteButton");
                viewM41584b = C10474q.m41653a(c10467p, c10543z5, (CompleteButton) uiComponentConfig4);
            } else if (interfaceC10529x5 instanceof LinkButtonComponent) {
                LinkButtonComponent c10491s2 = (LinkButtonComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig5 = componentNameToComponent.get(c10491s2.getName());
                Intrinsics.m30302d(uiComponentConfig5, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.LinkButton");
                viewM41584b = C10498t2.m41684a(c10491s2, c10543z5, (LinkButton) uiComponentConfig5);
            } else if (interfaceC10529x5 instanceof SubmitButtonComponent) {
                SubmitButtonComponent c10473p5 = (SubmitButtonComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig6 = componentNameToComponent.get(c10473p5.getName());
                Intrinsics.m30302d(uiComponentConfig6, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.SubmitButton");
                viewM41584b = C10480q5.m41669a(c10473p5, c10543z5, (SubmitButton) uiComponentConfig6);
            } else if (interfaceC10529x5 instanceof ESignatureComponent) {
                ESignatureComponent eSignatureComponent = (ESignatureComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig7 = componentNameToComponent.get(eSignatureComponent.getName());
                Intrinsics.m30302d(uiComponentConfig7, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.ESignature");
                viewM41584b = C10530y.m41729c(eSignatureComponent, c10543z5, (ESignature) uiComponentConfig7);
            } else if (interfaceC10529x5 instanceof GovernmentIdNfcScanComponent) {
                GovernmentIdNfcScanComponent governmentIdNfcScanComponent = (GovernmentIdNfcScanComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig8 = componentNameToComponent.get(governmentIdNfcScanComponent.getName());
                Intrinsics.m30302d(uiComponentConfig8, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.GovernmentIdNfcScan");
                viewM41584b = C10390e0.m41527c(governmentIdNfcScanComponent, c10543z5, (GovernmentIdNfcScan) uiComponentConfig8);
            } else if (interfaceC10529x5 instanceof JpMyNumberNfcScanComponent) {
                JpMyNumberNfcScanComponent jpMyNumberNfcScanComponent = (JpMyNumberNfcScanComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig9 = componentNameToComponent.get(jpMyNumberNfcScanComponent.getName());
                Intrinsics.m30302d(uiComponentConfig9, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.JpMyNumberNfcScan");
                viewM41584b = C10477q2.m41664b(jpMyNumberNfcScanComponent, c10543z5, (JpMyNumberNfcScan) uiComponentConfig9);
            } else if (interfaceC10529x5 instanceof ImagePreviewComponent) {
                ImagePreviewComponent c10440l0 = (ImagePreviewComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig10 = componentNameToComponent.get(c10440l0.getName());
                Intrinsics.m30302d(uiComponentConfig10, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.CombinedStepImagePreview");
                viewM41584b = C10454n0.m41633b(c10440l0, c10543z5, (CombinedStepImagePreview) uiComponentConfig10);
            } else if (interfaceC10529x5 instanceof InputAddressComponent) {
                InputAddressComponent inputAddressComponent = (InputAddressComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig11 = componentNameToComponent.get(inputAddressComponent.getName());
                Intrinsics.m30302d(uiComponentConfig11, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.InputAddress");
                viewM41584b = C10475q0.m41660g(inputAddressComponent, c10543z5, (InputAddress) uiComponentConfig11);
            } else if (interfaceC10529x5 instanceof InputCheckboxComponent) {
                InputCheckboxComponent inputCheckboxComponent = (InputCheckboxComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig12 = componentNameToComponent.get(inputCheckboxComponent.getName());
                Intrinsics.m30302d(uiComponentConfig12, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.InputCheckbox");
                viewM41584b = C10503u0.m41693d(inputCheckboxComponent, c10543z5, (InputCheckbox) uiComponentConfig12);
            } else if (interfaceC10529x5 instanceof InputCheckboxGroupComponent) {
                InputCheckboxGroupComponent inputCheckboxGroupComponent = (InputCheckboxGroupComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig13 = componentNameToComponent.get(inputCheckboxGroupComponent.getName());
                Intrinsics.m30302d(uiComponentConfig13, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.InputCheckboxGroup");
                viewM41584b = C10524x0.m41723c(inputCheckboxGroupComponent, c10543z5, (InputCheckboxGroup) uiComponentConfig13);
            } else if (interfaceC10529x5 instanceof InputConfirmationCodeComponent) {
                InputConfirmationCodeComponent inputConfirmationCodeComponent = (InputConfirmationCodeComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig14 = componentNameToComponent.get(inputConfirmationCodeComponent.getName());
                Intrinsics.m30302d(uiComponentConfig14, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.InputConfirmationCode");
                viewM41584b = C10383d1.m41418f(inputConfirmationCodeComponent, c10543z5, (InputConfirmationCode) uiComponentConfig14);
            } else if (interfaceC10529x5 instanceof InputDateComponent) {
                InputDateComponent inputDateComponent = (InputDateComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig15 = componentNameToComponent.get(inputDateComponent.getName());
                Intrinsics.m30302d(uiComponentConfig15, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.InputDate");
                viewM41584b = C10413h1.m41565c(inputDateComponent, c10543z5, null, (InputDate) uiComponentConfig15, 2, null);
            } else if (interfaceC10529x5 instanceof InputFileUploadComponent) {
                InputFileUploadComponent inputFileUploadComponent = (InputFileUploadComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig16 = componentNameToComponent.get(inputFileUploadComponent.getName());
                Intrinsics.m30302d(uiComponentConfig16, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.InputFileUpload");
                viewM41584b = C10434k1.m41596c(inputFileUploadComponent, c10543z5, (InputFileUpload) uiComponentConfig16);
            } else if (interfaceC10529x5 instanceof InputMaskedTextComponent) {
                InputMaskedTextComponent inputMaskedTextComponent = (InputMaskedTextComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig17 = componentNameToComponent.get(inputMaskedTextComponent.getName());
                Intrinsics.m30302d(uiComponentConfig17, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.InputMaskedText");
                viewM41584b = C10504u1.m41705h(inputMaskedTextComponent, c10543z5, (InputMaskedText) uiComponentConfig17);
            } else if (interfaceC10529x5 instanceof InputMultiSelectComponent) {
                InputMultiSelectComponent c3387d = (InputMultiSelectComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig18 = componentNameToComponent.get(c3387d.getName());
                Intrinsics.m30302d(uiComponentConfig18, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.InputMultiSelect");
                viewM41584b = C10518w1.m41716b(c3387d, c10543z5, (InputMultiSelect) uiComponentConfig18);
            } else if (interfaceC10529x5 instanceof InputNumberComponent) {
                InputNumberComponent inputNumberComponent = (InputNumberComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig19 = componentNameToComponent.get(inputNumberComponent.getName());
                Intrinsics.m30302d(uiComponentConfig19, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.InputNumber");
                viewM41584b = C10532y1.m41732b(inputNumberComponent, c10543z5, (InputNumber) uiComponentConfig19);
            } else if (interfaceC10529x5 instanceof InputPhoneNumberComponent) {
                InputPhoneNumberComponent inputPhoneNumberComponent = (InputPhoneNumberComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig20 = componentNameToComponent.get(inputPhoneNumberComponent.getName());
                Intrinsics.m30302d(uiComponentConfig20, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.InputPhoneNumber");
                viewM41584b = C10368b2.m41408c(inputPhoneNumberComponent, c10543z5, (InputPhoneNumber) uiComponentConfig20);
            } else if (interfaceC10529x5 instanceof InputRadioGroupComponent) {
                InputRadioGroupComponent inputRadioGroupComponent = (InputRadioGroupComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig21 = componentNameToComponent.get(inputRadioGroupComponent.getName());
                Intrinsics.m30302d(uiComponentConfig21, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.InputRadioGroup");
                viewM41584b = C10414h2.m41572f(inputRadioGroupComponent, c10543z5, (InputRadioGroup) uiComponentConfig21);
            } else if (interfaceC10529x5 instanceof InputSelectComponent) {
                InputSelectComponent c3388e = (InputSelectComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig22 = componentNameToComponent.get(c3388e.getName());
                Intrinsics.m30302d(uiComponentConfig22, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.InputSelect");
                viewM41584b = C10435k2.m41600b(c3388e, c10543z5, (InputSelect) uiComponentConfig22);
            } else if (interfaceC10529x5 instanceof InputTextComponent) {
                InputTextComponent inputTextComponent = (InputTextComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig23 = componentNameToComponent.get(inputTextComponent.getName());
                Intrinsics.m30302d(uiComponentConfig23, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.InputText");
                viewM41584b = C10463o2.m41642c(inputTextComponent, c10543z5, (InputText) uiComponentConfig23, null, 4, null);
            } else if (interfaceC10529x5 instanceof LocalImageComponent) {
                LocalImageComponent c10512v2 = (LocalImageComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig24 = componentNameToComponent.get(c10512v2.getName());
                Intrinsics.m30302d(uiComponentConfig24, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.LocalImage");
                viewM41584b = C10386d4.m41439K(c10512v2, c10543z5, (LocalImage) uiComponentConfig24);
            } else if (interfaceC10529x5 instanceof PrivacyPolicyComponent) {
                PrivacyPolicyComponent c10458n4 = (PrivacyPolicyComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig25 = componentNameToComponent.get(c10458n4.getName());
                Intrinsics.m30302d(uiComponentConfig25, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.PrivacyPolicy");
                viewM41584b = C10472p4.m41649b(c10458n4, c10543z5, (PrivacyPolicy) uiComponentConfig25);
            } else if (interfaceC10529x5 instanceof QRCodeComponent) {
                QRCodeComponent c10479q4 = (QRCodeComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig26 = componentNameToComponent.get(c10479q4.getName());
                Intrinsics.m30302d(uiComponentConfig26, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.QRCode");
                viewM41584b = C10493s4.m41682b(c10479q4, c10543z5, (QRCode) uiComponentConfig26);
            } else if (interfaceC10529x5 instanceof RemoteImageComponent) {
                RemoteImageComponent c10500t4 = (RemoteImageComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig27 = componentNameToComponent.get(c10500t4.getName());
                Intrinsics.m30302d(uiComponentConfig27, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.RemoteImage");
                viewM41584b = C10387d5.m41510n(c10500t4, c10543z5, (RemoteImage) uiComponentConfig27);
            } else if (interfaceC10529x5 instanceof SpacerComponent) {
                viewM41584b = C10452m5.m41628b((SpacerComponent) interfaceC10529x5, c10543z5);
            } else if (interfaceC10529x5 instanceof TextComponent) {
                TextComponent c10487r5 = (TextComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig28 = componentNameToComponent.get(c10487r5.getName());
                Intrinsics.m30302d(uiComponentConfig28, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.Text");
                viewM41584b = C10501t5.m41688b(c10487r5, c10543z5, (Text) uiComponentConfig28);
            } else if (interfaceC10529x5 instanceof TitleComponent) {
                TitleComponent c10508u5 = (TitleComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig29 = componentNameToComponent.get(c10508u5.getName());
                Intrinsics.m30302d(uiComponentConfig29, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.Title");
                viewM41584b = C10522w5.m41719b(c10508u5, c10543z5, (Title) uiComponentConfig29);
            } else if (interfaceC10529x5 instanceof InputTextAreaComponent) {
                InputTextAreaComponent inputTextAreaComponent = (InputTextAreaComponent) interfaceC10529x5;
                UiComponentConfig uiComponentConfig30 = componentNameToComponent.get(inputTextAreaComponent.getName());
                Intrinsics.m30302d(uiComponentConfig30, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.InputTextArea");
                viewM41584b = C10449m2.m41616b(inputTextAreaComponent, c10543z5, (InputTextArea) uiComponentConfig30);
            } else if (interfaceC10529x5 instanceof BrandingComponent) {
                viewM41584b = C10411h.m41561b((BrandingComponent) interfaceC10529x5, c10543z5);
            } else if (interfaceC10529x5 instanceof CreatePersonaSheetComponent) {
                viewM41584b = C10481r.m41670a((CreatePersonaSheetComponent) interfaceC10529x5, c10543z5);
            } else {
                if (interfaceC10529x5 instanceof C10388d6) {
                    C10388d6 c10388d6 = (C10388d6) interfaceC10529x5;
                    UiComponentConfig uiComponentConfig31 = componentNameToComponent.get(c10388d6.getName());
                    Intrinsics.m30302d(uiComponentConfig31, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.VerifyPersonaButton");
                    viewM41584b = C10396e6.m41535a(c10388d6, c10543z5, (VerifyPersonaButton) uiComponentConfig31);
                } else if (interfaceC10529x5 instanceof ClickableStackComponent) {
                    ClickableStackComponent clickableStackComponent = (ClickableStackComponent) interfaceC10529x5;
                    list = componentViews;
                    List<View> listM39173k = f36872a.m39173k(clickableStackComponent.getChildren(), componentNameToComponent, context, isLoading, list, uiComponentHelper, minLeftPadding, minRightPadding);
                    c10543z5 = uiComponentHelper;
                    UiComponentConfig uiComponentConfig32 = componentNameToComponent.get(clickableStackComponent.getName());
                    Intrinsics.m30302d(uiComponentConfig32, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.ClickableStack");
                    viewM41584b = C10446m.m41613b(clickableStackComponent, c10543z5, list, listM39173k, (ClickableStack) uiComponentConfig32);
                } else {
                    list = componentViews;
                    if (interfaceC10529x5 instanceof HorizontalStackComponent) {
                        HorizontalStackComponent c10419i0 = (HorizontalStackComponent) interfaceC10529x5;
                        List<View> listM39173k2 = f36872a.m39173k(c10419i0.getChildren(), componentNameToComponent, context, isLoading, list, uiComponentHelper, minLeftPadding, minRightPadding);
                        c10543z5 = uiComponentHelper;
                        UiComponentConfig uiComponentConfig33 = componentNameToComponent.get(c10419i0.getName());
                        Intrinsics.m30302d(uiComponentConfig33, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.HorizontalStack");
                        viewM41584b = C10433k0.m41592b(c10419i0, c10543z5, list, listM39173k2, (HorizontalStack) uiComponentConfig33);
                    } else if (interfaceC10529x5 instanceof FooterComponent) {
                        FooterComponent c10358a0 = (FooterComponent) interfaceC10529x5;
                        List<View> listM39173k3 = f36872a.m39173k(c10358a0.getChildren(), componentNameToComponent, context, isLoading, list, uiComponentHelper, minLeftPadding, minRightPadding);
                        UiComponentConfig uiComponentConfig34 = componentNameToComponent.get(c10358a0.getName());
                        Intrinsics.m30302d(uiComponentConfig34, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.Footer");
                        Footer footer = (Footer) uiComponentConfig34;
                        c10543z5 = uiComponentHelper;
                        viewM41584b = C10366b0.m41405a(c10358a0, c10543z5, componentViews, listM39173k3, footer, minLeftPadding, minRightPadding);
                        list = componentViews;
                    } else if (interfaceC10529x5 instanceof InputCurrencyComponent) {
                        InputCurrencyComponent inputCurrencyComponent = (InputCurrencyComponent) interfaceC10529x5;
                        UiComponentConfig uiComponentConfig35 = componentNameToComponent.get(inputCurrencyComponent.getName());
                        Intrinsics.m30302d(uiComponentConfig35, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.InputCurrency");
                        viewM41584b = C10399f1.m41548b(inputCurrencyComponent, c10543z5, (InputCurrency) uiComponentConfig35);
                    } else if (interfaceC10529x5 instanceof InputInternationalDbComponent) {
                        InputInternationalDbComponent c3385b = (InputInternationalDbComponent) interfaceC10529x5;
                        UiComponentConfig uiComponentConfig36 = componentNameToComponent.get(c3385b.getName());
                        Intrinsics.m30302d(uiComponentConfig36, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.InputInternationalDb");
                        viewM41584b = C3386c.m18057j(c3385b, c10543z5, (InputInternationalDb) uiComponentConfig36);
                    } else if (interfaceC10529x5 instanceof MdocComponent) {
                        MdocComponent c3389f = (MdocComponent) interfaceC10529x5;
                        UiComponentConfig uiComponentConfig37 = componentNameToComponent.get(c3389f.getName());
                        Intrinsics.m30302d(uiComponentConfig37, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.Mdoc");
                        viewM41584b = C10423i4.m41584b(c3389f, c10543z5, (Mdoc) uiComponentConfig37);
                    } else {
                        if (!(interfaceC10529x5 instanceof PhoneNumberSnaComponent) && !(interfaceC10529x5 instanceof InterfaceC10405g0)) {
                            throw new C13944l();
                        }
                        viewM41584b = null;
                    }
                }
                if (viewM41584b != null) {
                    list.add(new ComponentView(interfaceC10529x5, viewM41584b));
                }
                if (viewM41584b != null) {
                    arrayList.add(viewM41584b);
                }
            }
            list = componentViews;
            if (viewM41584b != null) {
                list.add(new ComponentView(interfaceC10529x5, viewM41584b));
            }
            if (viewM41584b != null) {
                arrayList.add(viewM41584b);
            }
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: l */
    public final C9774j m39174l(@NotNull C1390b binding, @NotNull UiComponentScreen uiScreen, @Nullable Function2<? super C1390b, ? super Map<String, ComponentView>, Unit> initialRendering, boolean shouldApplyFocus) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(uiScreen, "uiScreen");
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNull(context);
        C9774j c9774jM39166h = m39166h(this, context, uiScreen, false, shouldApplyFocus, false, 16, null);
        if (uiScreen.m39135k() == StyleElements.PositionType.CENTER) {
            binding.f5878c.setFillViewport(true);
            c9774jM39166h.getContentView().setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            View viewM39138a = c9774jM39166h.getContentView();
            ViewGroup.LayoutParams layoutParams = viewM39138a.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.gravity = 16;
            viewM39138a.setLayoutParams(layoutParams2);
        }
        binding.f5877b.addView(c9774jM39166h.getContentView());
        ConstraintLayout constraintLayoutM7610b = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutM7610b, "getRoot(...)");
        C7355g.m30811d(constraintLayoutM7610b, false, false, false, false, 13, null);
        if (c9774jM39166h.getFooterView() != null) {
            binding.f5879d.addView(c9774jM39166h.getFooterView());
            C7355g.m30811d(c9774jM39166h.getFooterView(), false, false, false, false, 2, null);
        }
        if (initialRendering != null) {
            initialRendering.invoke(binding, c9774jM39166h.getViewBindings().m39141a());
        }
        Integer numM39134j = uiScreen.m39134j();
        if (numM39134j != null) {
            binding.f5880e.setControlsColor(numM39134j.intValue());
        }
        return c9774jM39166h;
    }
}
