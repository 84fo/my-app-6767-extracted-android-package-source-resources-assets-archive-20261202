package p539wo;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.textfield.TextInputLayout;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.RemoteImage;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.ButtonSubmitComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.InputSelectComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaMaterialButton;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import ir.C6663a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kr.C7355g;
import kr.C7369u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p018ap.C0887k;
import p227jr.C6915c;
import p313nn.ViewEnvironment;
import p397qr.InterfaceC10421i2;
import p397qr.Option;
import p509vo.InterfaceC12267y3;
import p512vr.C12349j;
import p572xr.C12960c;
import p603yr.C13374e;
import p603yr.C13381h0;
import p603yr.C13388o;
import p603yr.C13389p;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import sr.C11100h;

/* JADX INFO: renamed from: wo.z */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0014\u001a\u00020\b*\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\b0\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ1\u0010#\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J1\u0010'\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00190\u001f2\b\u0010&\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b'\u0010$J=\u0010,\u001a\u00020\u00162\u0006\u0010(\u001a\u00020!2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00190\u001f2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00190\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010.R\u0014\u00102\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00101R\u0014\u00106\u001a\u0002038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00067"}, m29992d2 = {"Lwo/z;", "Lwo/d0;", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "container", "<init>", "(Landroid/content/Context;Landroid/view/ViewGroup;)V", BuildConfig.FLAVOR, "a", "()V", "Lnn/z;", "viewEnvironment", "Lvo/y3$a;", "rendering", "b", "(Lnn/z;Lvo/y3$a;)V", "Lap/k;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;", "styles", "k", "(Lap/k;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;Lnn/z;)V", "Lqr/i2;", "inputSelectComponent", "Lkotlin/Function1;", "Lqr/l4;", "onOptionSelected", "v", "(Lqr/i2;Lkotlin/jvm/functions/Function1;)V", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepInputSelectStyle;", "style", BuildConfig.FLAVOR, "countryOptions", BuildConfig.FLAVOR, "selectedCountryCode", "s", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepInputSelectStyle;Ljava/util/List;Ljava/lang/String;)Lqr/i2;", "idClassOptions", "selectedIdClass", "t", "name", "options", "selectedOptions", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/InputSelectComponentStyle;", "u", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/InputSelectComponentStyle;)Lqr/i2;", "Lap/k;", "binding", "Lvr/j;", "Lvr/j;", "inputSelectBottomSheetController", "Landroid/view/View;", "getRoot", "()Landroid/view/View;", "root", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12666z implements InterfaceC12644d0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C0887k binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C12349j inputSelectBottomSheetController;

    /* JADX INFO: renamed from: wo.z$a */
    @Metadata(m29991d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\r¨\u0006\u0015"}, m29992d2 = {"wo/z$a", "Lqr/i2;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/InputSelectComponentStyle;", "a", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/InputSelectComponentStyle;", "styles", BuildConfig.FLAVOR, "j", "()Z", "canSelectMultipleValues", BuildConfig.FLAVOR, "Lqr/l4;", "g", "()Ljava/util/List;", "options", BuildConfig.FLAVOR, "f", "()Ljava/lang/String;", "label", "l", "selectedOptions", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements InterfaceC10421i2 {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InputSelectComponentStyle f46186a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ List<Option> f46187b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f46188c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ List<Option> f46189d;

        public a(InputSelectComponentStyle inputSelectComponentStyle, List<Option> list, String str, List<Option> list2) {
            this.f46186a = inputSelectComponentStyle;
            this.f46187b = list;
            this.f46188c = str;
            this.f46189d = list2;
        }

        @Override // p397qr.InterfaceC10421i2
        /* JADX INFO: renamed from: a, reason: from getter and merged with bridge method [inline-methods] */
        public InputSelectComponentStyle getStyles() {
            return this.f46186a;
        }

        @Override // p397qr.InterfaceC10421i2
        /* JADX INFO: renamed from: f */
        public String getLabel() {
            return null;
        }

        @Override // p397qr.InterfaceC10421i2
        /* JADX INFO: renamed from: g */
        public List<Option> mo17971g() {
            return this.f46187b;
        }

        @Override // p397qr.InterfaceC10421i2
        /* JADX INFO: renamed from: j */
        public boolean getCanSelectMultipleValues() {
            return false;
        }

        @Override // p397qr.InterfaceC10421i2
        /* JADX INFO: renamed from: l */
        public List<Option> mo17973l() {
            return this.f46189d;
        }

        @Override // p397qr.InterfaceC10421i2
        /* JADX INFO: renamed from: n */
        public RemoteImage getLeadingImageTemplate() {
            return super.getLeadingImageTemplate();
        }
    }

    public C12666z(@NotNull Context context, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        C0887k c0887kM5349c = C0887k.m5349c(LayoutInflater.from(context), viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(c0887kM5349c, "inflate(...)");
        this.binding = c0887kM5349c;
        CoordinatorLayout root = c0887kM5349c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.inputSelectBottomSheetController = new C12349j(root);
    }

    /* JADX INFO: renamed from: l */
    public static final Unit m48358l(InterfaceC12267y3.a aVar) {
        aVar.m47418l().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: m */
    public static final Unit m48359m(InterfaceC12267y3.a aVar) {
        aVar.m47419m().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: n */
    public static final void m48360n(C12666z c12666z, InterfaceC10421i2 interfaceC10421i2, InterfaceC12267y3.a aVar, View view) {
        c12666z.m48370v(interfaceC10421i2, aVar.m47421o());
    }

    /* JADX INFO: renamed from: o */
    public static final void m48361o(C12666z c12666z, InterfaceC10421i2 interfaceC10421i2, InterfaceC12267y3.a aVar, View view) {
        c12666z.m48370v(interfaceC10421i2, aVar.m47421o());
    }

    /* JADX INFO: renamed from: p */
    public static final void m48362p(C12666z c12666z, InterfaceC10421i2 interfaceC10421i2, InterfaceC12267y3.a aVar, View view) {
        c12666z.m48370v(interfaceC10421i2, aVar.m47422p());
    }

    /* JADX INFO: renamed from: q */
    public static final void m48363q(C12666z c12666z, InterfaceC10421i2 interfaceC10421i2, InterfaceC12267y3.a aVar, View view) {
        c12666z.m48370v(interfaceC10421i2, aVar.m47422p());
    }

    /* JADX INFO: renamed from: r */
    public static final void m48364r(InterfaceC12267y3.a aVar, View view) {
        aVar.m47420n().invoke();
    }

    /* JADX INFO: renamed from: w */
    public static final Unit m48365w(Function1 function1, List selectedItems) {
        Intrinsics.checkNotNullParameter(selectedItems, "selectedItems");
        Option option = (Option) CollectionsKt.firstOrNull(selectedItems);
        if (option == null) {
            return Unit.f28062a;
        }
        function1.invoke(option);
        return Unit.f28062a;
    }

    @Override // p539wo.InterfaceC12644d0
    /* JADX INFO: renamed from: a */
    public void mo48315a() {
        LinearLayout contentView = this.binding.f4181b;
        Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
        C7355g.m30811d(contentView, false, false, false, false, 15, null);
    }

    @Override // p539wo.InterfaceC12644d0
    /* JADX INFO: renamed from: b */
    public void mo48316b(@NotNull ViewEnvironment viewEnvironment, @NotNull final InterfaceC12267y3.a rendering) {
        Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        C0887k c0887k = this.binding;
        C6663a navigationState = rendering.getNavigationState();
        Function0 function0 = new Function0() { // from class: wo.r
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12666z.m48358l(rendering);
            }
        };
        Function0 function1 = new Function0() { // from class: wo.s
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12666z.m48359m(rendering);
            }
        };
        Pi2NavigationBar navigationBar = c0887k.f4189j;
        Intrinsics.checkNotNullExpressionValue(navigationBar, "navigationBar");
        CoordinatorLayout root = c0887k.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        StepStyles.GovernmentIdStepStyle styles = rendering.getStyles();
        Rect rectM43719h = styles != null ? C11100h.m43719h(styles) : null;
        String navBarTitle = rendering.getNavBarTitle();
        StepStyles.GovernmentIdStepStyle styles2 = rendering.getStyles();
        C12960c.m49565e(navigationState, function0, function1, null, navigationBar, root, rectM43719h, navBarTitle, styles2 != null ? styles2.getNavBarTitleStyleValue() : null, 8, null);
        TextView title = c0887k.f4190k;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        C7369u.m30836b(title, rendering.getManualClassificationTitle());
        StepStyles.GovernmentIdStepStyle styles3 = rendering.getStyles();
        StepStyles.GovernmentIdStepInputSelectStyle inputSelectStyle = styles3 != null ? styles3.getInputSelectStyle() : null;
        List<InterfaceC12267y3.a.CountryOption> listM47411e = rendering.m47411e();
        ArrayList arrayList = new ArrayList(C7222q.m30228u(listM47411e, 10));
        for (InterfaceC12267y3.a.CountryOption countryOption : listM47411e) {
            arrayList.add(new Option(countryOption.getCountryName(), countryOption.getCountryCode(), null, 4, null));
        }
        final InterfaceC10421i2 interfaceC10421i2M48367s = m48367s(inputSelectStyle, arrayList, rendering.getSelectedCountryCode());
        StepStyles.GovernmentIdStepStyle styles4 = rendering.getStyles();
        final InterfaceC10421i2 interfaceC10421i2M48368t = m48368t(styles4 != null ? styles4.getInputSelectStyle() : null, rendering.m47414h(), rendering.getSelectedIdClass());
        Option option = (Option) CollectionsKt.firstOrNull(interfaceC10421i2M48367s.mo17973l());
        String text = option != null ? option.getText() : null;
        c0887k.f4183d.setOnClickListener(new View.OnClickListener() { // from class: wo.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C12666z.m48360n(this.f46170a, interfaceC10421i2M48367s, rendering, view);
            }
        });
        EditText editText = c0887k.f4183d.getEditText();
        if (editText != null) {
            editText.setOnClickListener(new View.OnClickListener() { // from class: wo.u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C12666z.m48361o(this.f46173a, interfaceC10421i2M48367s, rendering, view);
                }
            });
        }
        EditText editText2 = c0887k.f4183d.getEditText();
        if (editText2 != null) {
            editText2.setText(text);
        }
        if (text != null) {
            c0887k.f4186g.setEnabled(true);
            EditText editText3 = c0887k.f4186g.getEditText();
            if (editText3 != null) {
                editText3.setEnabled(true);
            }
            c0887k.f4186g.setOnClickListener(new View.OnClickListener() { // from class: wo.v
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C12666z.m48362p(this.f46176a, interfaceC10421i2M48368t, rendering, view);
                }
            });
            EditText editText4 = c0887k.f4186g.getEditText();
            if (editText4 != null) {
                editText4.setOnClickListener(new View.OnClickListener() { // from class: wo.w
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C12666z.m48363q(this.f46179a, interfaceC10421i2M48368t, rendering, view);
                    }
                });
            }
            EditText editText5 = c0887k.f4186g.getEditText();
            if (editText5 != null) {
                Option option2 = (Option) CollectionsKt.firstOrNull(interfaceC10421i2M48368t.mo17973l());
                editText5.setText(option2 != null ? option2.getText() : null);
            }
        } else {
            c0887k.f4186g.setEnabled(false);
            EditText editText6 = c0887k.f4186g.getEditText();
            if (editText6 != null) {
                editText6.setEnabled(false);
            }
        }
        c0887k.f4184e.setText(rendering.getCountryInputTitle());
        c0887k.f4187h.setText(rendering.getIdClassInputTitle());
        c0887k.f4182c.setEnabled(rendering.getIsContinueEnabled());
        c0887k.f4182c.setOnClickListener(new View.OnClickListener() { // from class: wo.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C12666z.m48364r(rendering, view);
            }
        });
        c0887k.f4182c.setText(rendering.getContinueButtonText());
        m48366k(c0887k, rendering.getStyles(), viewEnvironment);
    }

    @Override // p539wo.InterfaceC12644d0
    @NotNull
    public View getRoot() {
        CoordinatorLayout root = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* JADX INFO: renamed from: k */
    public final void m48366k(C0887k c0887k, StepStyles.GovernmentIdStepStyle governmentIdStepStyle, ViewEnvironment viewEnvironment) {
        StepStyles.StepSubmitButtonComponentStyleContainer base;
        ButtonSubmitComponentStyle base2;
        StepStyles.InputSelectStyleContainer base3;
        InputSelectComponentStyle base4;
        StepStyles.StepTextBasedComponentStyleContainer base5;
        TextBasedComponentStyle base6;
        StepStyles.StepTextBasedComponentStyleContainer base7;
        TextBasedComponentStyle base8;
        if (governmentIdStepStyle == null) {
            return;
        }
        Integer backgroundColorValue = governmentIdStepStyle.getBackgroundColorValue();
        if (backgroundColorValue != null) {
            int iIntValue = backgroundColorValue.intValue();
            c0887k.getRoot().setBackgroundColor(iIntValue);
            Context context = c0887k.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C6915c.m29019b(viewEnvironment, context, iIntValue);
        }
        StepStyles.GovernmentIdStepTitleComponentStyle titleStyle = governmentIdStepStyle.getTitleStyle();
        if (titleStyle != null && (base7 = titleStyle.getBase()) != null && (base8 = base7.getBase()) != null) {
            TextView title = c0887k.f4190k;
            Intrinsics.checkNotNullExpressionValue(title, "title");
            C13381h0.m51043l(title, base8, null, 2, null);
        }
        StepStyles.GovernmentIdStepTextBasedComponentStyle textStyle = governmentIdStepStyle.getTextStyle();
        if (textStyle != null && (base5 = textStyle.getBase()) != null && (base6 = base5.getBase()) != null) {
            TextView countrySelectorText = c0887k.f4184e;
            Intrinsics.checkNotNullExpressionValue(countrySelectorText, "countrySelectorText");
            C13381h0.m51043l(countrySelectorText, base6, null, 2, null);
            TextView idClassSelectorText = c0887k.f4187h;
            Intrinsics.checkNotNullExpressionValue(idClassSelectorText, "idClassSelectorText");
            C13381h0.m51043l(idClassSelectorText, base6, null, 2, null);
        }
        StepStyles.GovernmentIdStepInputSelectStyle inputSelectStyle = governmentIdStepStyle.getInputSelectStyle();
        if (inputSelectStyle != null && (base3 = inputSelectStyle.getBase()) != null && (base4 = base3.getBase()) != null) {
            TextInputLayout countrySelector = c0887k.f4183d;
            Intrinsics.checkNotNullExpressionValue(countrySelector, "countrySelector");
            C13388o.m51052i(countrySelector, base4);
            TextInputLayout idClassSelector = c0887k.f4186g;
            Intrinsics.checkNotNullExpressionValue(idClassSelector, "idClassSelector");
            C13388o.m51052i(idClassSelector, base4);
        }
        StepStyles.GovernmentIdStepPrimaryButtonComponentStyle buttonPrimaryStyle = governmentIdStepStyle.getButtonPrimaryStyle();
        if (buttonPrimaryStyle != null && (base = buttonPrimaryStyle.getBase()) != null && (base2 = base.getBase()) != null) {
            PersonaMaterialButton continueButton = c0887k.f4182c;
            Intrinsics.checkNotNullExpressionValue(continueButton, "continueButton");
            C13374e.m51015h(continueButton, base2, false, false, false, 14, null);
        }
        ConstraintLayout innerContent = this.binding.f4188i;
        Intrinsics.checkNotNullExpressionValue(innerContent, "innerContent");
        C13389p.m51061b(innerContent, governmentIdStepStyle, false, false, 6, null);
    }

    /* JADX INFO: renamed from: s */
    public final InterfaceC10421i2 m48367s(StepStyles.GovernmentIdStepInputSelectStyle style, List<Option> countryOptions, String selectedCountryCode) {
        InputSelectComponentStyle base;
        Object next;
        List<Option> listM30215k;
        StepStyles.InputSelectStyleContainer base2;
        Iterator<T> it = countryOptions.iterator();
        do {
            base = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.m30301c(((Option) next).getValue(), selectedCountryCode));
        Option option = (Option) next;
        if (option == null || (listM30215k = C7218o.m30201d(option)) == null) {
            listM30215k = C7220p.m30215k();
        }
        if (style != null && (base2 = style.getBase()) != null) {
            base = base2.getBase();
        }
        return m48369u("country_select", countryOptions, listM30215k, base);
    }

    /* JADX INFO: renamed from: t */
    public final InterfaceC10421i2 m48368t(StepStyles.GovernmentIdStepInputSelectStyle style, List<Option> idClassOptions, String selectedIdClass) {
        StepStyles.InputSelectStyleContainer base;
        ArrayList arrayList = new ArrayList();
        for (Object obj : idClassOptions) {
            if (Intrinsics.m30301c(((Option) obj).getValue(), selectedIdClass)) {
                arrayList.add(obj);
            }
        }
        return m48369u("id_class_select", idClassOptions, arrayList, (style == null || (base = style.getBase()) == null) ? null : base.getBase());
    }

    /* JADX INFO: renamed from: u */
    public final InterfaceC10421i2 m48369u(String name, List<Option> options, List<Option> selectedOptions, InputSelectComponentStyle style) {
        return new a(style, options, name, selectedOptions);
    }

    /* JADX INFO: renamed from: v */
    public final void m48370v(InterfaceC10421i2 inputSelectComponent, final Function1<? super Option, Unit> onOptionSelected) {
        this.inputSelectBottomSheetController.m47769t(inputSelectComponent, new Function1() { // from class: wo.y
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12666z.m48365w(onOptionSelected, (List) obj);
            }
        });
    }
}
