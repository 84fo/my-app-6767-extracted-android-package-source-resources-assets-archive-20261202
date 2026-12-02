package p344op;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.C0367c1;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.bottomsheet.C2627b;
import com.withpersona.sdk2.inquiry.internal.C3250i;
import com.withpersona.sdk2.inquiry.internal.InterfaceC3253l;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.ButtonCancelComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.ButtonSubmitComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaMaterialButton;
import kr.C7349a0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p121f4.AbstractC4908k0;
import p121f4.ComponentCallbacksC4919q;
import p217jc.C6833b;
import p217jc.C6837f;
import p319o.C9065d;
import p367pp.C10095a;
import p467u2.C11580c;
import p571xq.C12932i;
import p571xq.C12947p0;
import p571xq.C12957z;
import p603yr.C13370c;
import p603yr.C13374e;
import p603yr.C13381h0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: op.e */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ,2\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0018\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0016\u0010#\u001a\u0004\u0018\u00010 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0016\u0010+\u001a\u0004\u0018\u00010(8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006."}, m29992d2 = {"Lop/e;", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "k2", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "J0", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", BuildConfig.FLAVOR, "e1", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyle;", "styles", "Lpp/a;", "binding", "C2", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyle;Lpp/a;)V", "w0", "Lpp/a;", "E2", "()Lpp/a;", "L2", "(Lpp/a;)V", "Lcom/withpersona/sdk2/inquiry/internal/l$a;", "D2", "()Lcom/withpersona/sdk2/inquiry/internal/l$a;", "args", BuildConfig.FLAVOR, "G2", "()I", "themeArg", "Lcom/withpersona/sdk2/inquiry/internal/i;", "F2", "()Lcom/withpersona/sdk2/inquiry/internal/i;", "inquiryFragment", "x0", "a", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9755e extends C2627b {

    /* JADX INFO: renamed from: x0, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: w0, reason: from kotlin metadata */
    public C10095a binding;

    /* JADX INFO: renamed from: op.e$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, m29992d2 = {"Lop/e$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lf4/k0;", "fragmentManager", BuildConfig.FLAVOR, "theme", "Lcom/withpersona/sdk2/inquiry/internal/l$a;", "cancelOutput", BuildConfig.FLAVOR, "a", "(Lf4/k0;ILcom/withpersona/sdk2/inquiry/internal/l$a;)V", BuildConfig.FLAVOR, "ARGUMENT_CANCEL_OUTPUT", "Ljava/lang/String;", "ARGUMENT_THEME", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m39092a(@NotNull AbstractC4908k0 fragmentManager, int theme, @NotNull InterfaceC3253l.Cancel cancelOutput) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(cancelOutput, "cancelOutput");
            C9755e c9755e = new C9755e();
            Bundle bundle = new Bundle();
            bundle.putParcelable("ARGUMENT_CANCEL_OUTPUT", cancelOutput);
            bundle.putInt("ARGUMENT_THEME", theme);
            c9755e.m23463O1(bundle);
            if (cancelOutput.getStyles() == null) {
                c9755e.m23424r2(0, theme);
            }
            C12932i.m49512a(c9755e, fragmentManager, "cancel_dialog_fragment");
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: H2 */
    public static final void m39080H2(Dialog dialog, C9755e c9755e, DialogInterface dialogInterface) {
        ViewGroup viewGroup = (ViewGroup) dialog.findViewById(C6837f.f26451f);
        viewGroup.setBackgroundResource(R.color.transparent);
        Intrinsics.checkNotNull(viewGroup);
        InterfaceC3253l.Cancel cancelM39087D2 = c9755e.m39087D2();
        StepStyle styles = cancelM39087D2 != null ? cancelM39087D2.getStyles() : null;
        ConstraintLayout bottomSheetContent = c9755e.m39088E2().f37909b;
        Intrinsics.checkNotNullExpressionValue(bottomSheetContent, "bottomSheetContent");
        C13370c.m50985c(viewGroup, styles, bottomSheetContent, null, false, 12, null);
    }

    /* JADX INFO: renamed from: I2 */
    public static final void m39081I2(C9755e c9755e, View view) {
        c9755e.mo12564e2();
    }

    /* JADX INFO: renamed from: J2 */
    public static final void m39082J2(C9755e c9755e, InterfaceC3253l.Cancel cancel, View view) {
        c9755e.mo12564e2();
        C3250i c3250iM39089F2 = c9755e.m39089F2();
        if (c3250iM39089F2 != null) {
            c3250iM39089F2.m17061n2(cancel);
        }
    }

    /* JADX INFO: renamed from: K2 */
    public static final Unit m39083K2(C9755e c9755e, InterfaceC3253l.Cancel cancel, C10095a c10095a) {
        c9755e.m39086C2(cancel.getStyles(), c10095a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: C2 */
    public final void m39086C2(StepStyle styles, C10095a binding) {
        ButtonCancelComponentStyle cancelDialogResumeStyleValue;
        ButtonSubmitComponentStyle cancelDialogCloseStyleValue;
        TextBasedComponentStyle modalTextStyleValue;
        TextBasedComponentStyle modalTitleStyleValue;
        if (styles != null && (modalTitleStyleValue = styles.getModalTitleStyleValue()) != null) {
            TextView hintTitle = binding.f37912e;
            Intrinsics.checkNotNullExpressionValue(hintTitle, "hintTitle");
            C13381h0.m51043l(hintTitle, modalTitleStyleValue, null, 2, null);
        }
        if (styles != null && (modalTextStyleValue = styles.getModalTextStyleValue()) != null) {
            TextView hintMessage = binding.f37911d;
            Intrinsics.checkNotNullExpressionValue(hintMessage, "hintMessage");
            C13381h0.m51043l(hintMessage, modalTextStyleValue, null, 2, null);
        }
        if (styles != null && (cancelDialogCloseStyleValue = styles.getCancelDialogCloseStyleValue()) != null) {
            PersonaMaterialButton closeButton = binding.f37910c;
            Intrinsics.checkNotNullExpressionValue(closeButton, "closeButton");
            C13374e.m51015h(closeButton, cancelDialogCloseStyleValue, false, false, false, 10, null);
        }
        if (styles == null || (cancelDialogResumeStyleValue = styles.getCancelDialogResumeStyleValue()) == null) {
            return;
        }
        PersonaMaterialButton retryButton = binding.f37913f;
        Intrinsics.checkNotNullExpressionValue(retryButton, "retryButton");
        C13374e.m51015h(retryButton, cancelDialogResumeStyleValue, false, false, false, 10, null);
    }

    /* JADX INFO: renamed from: D2 */
    public final InterfaceC3253l.Cancel m39087D2() {
        Bundle bundleM23527t = m23527t();
        if (bundleM23527t != null) {
            return (InterfaceC3253l.Cancel) C11580c.m44976a(bundleM23527t, "ARGUMENT_CANCEL_OUTPUT", InterfaceC3253l.Cancel.class);
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: E2 */
    public final C10095a m39088E2() {
        C10095a c10095a = this.binding;
        if (c10095a != null) {
            return c10095a;
        }
        Intrinsics.m30319u("binding");
        return null;
    }

    /* JADX INFO: renamed from: F2 */
    public final C3250i m39089F2() {
        ComponentCallbacksC4919q componentCallbacksC4919qM23452J = m23452J();
        if (componentCallbacksC4919qM23452J instanceof C3250i) {
            return (C3250i) componentCallbacksC4919qM23452J;
        }
        return null;
    }

    /* JADX INFO: renamed from: G2 */
    public final int m39090G2() {
        Bundle bundleM23527t = m23527t();
        if (bundleM23527t != null) {
            return bundleM23527t.getInt("ARGUMENT_THEME", 0);
        }
        return 0;
    }

    @Override // p121f4.ComponentCallbacksC4919q
    @NotNull
    /* JADX INFO: renamed from: J0 */
    public View mo6840J0(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.mo6840J0(inflater, container, savedInstanceState);
        if (m39090G2() != 0) {
            inflater = inflater.cloneInContext(new C9065d(inflater.getContext(), m39090G2()));
        }
        C10095a c10095aM40277c = C10095a.m40277c(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(c10095aM40277c, "inflate(...)");
        m39091L2(c10095aM40277c);
        ConstraintLayout root = m39088E2().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* JADX INFO: renamed from: L2 */
    public final void m39091L2(@NotNull C10095a c10095a) {
        Intrinsics.checkNotNullParameter(c10095a, "<set-?>");
        this.binding = c10095a;
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: e1 */
    public void mo6936e1(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Window window;
        int iM49557d;
        Integer modalBackgroundColorValue;
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo6936e1(view, savedInstanceState);
        final InterfaceC3253l.Cancel cancelM39087D2 = m39087D2();
        if (cancelM39087D2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Dialog dialogM23413h2 = m23413h2();
        if (dialogM23413h2 != null && (window = dialogM23413h2.getWindow()) != null) {
            window.setBackgroundDrawable(null);
            window.setLayout(-1, -1);
            C0367c1.m2063b(window, false);
            StepStyle styles = cancelM39087D2.getStyles();
            if (styles == null || (modalBackgroundColorValue = styles.getModalBackgroundColorValue()) == null) {
                Context context = window.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                iM49557d = C12957z.m49557d(context, C6833b.f26324o, null, false, 6, null);
            } else {
                iM49557d = modalBackgroundColorValue.intValue();
            }
            C12947p0.m49550a(window, iM49557d);
        }
        final C10095a c10095aM39088E2 = m39088E2();
        String title = cancelM39087D2.getTitle();
        if (title != null) {
            c10095aM39088E2.f37912e.setText(title);
        }
        String message = cancelM39087D2.getMessage();
        if (message != null) {
            c10095aM39088E2.f37911d.setText(message);
        }
        String cancelButtonText = cancelM39087D2.getCancelButtonText();
        if (cancelButtonText != null) {
            c10095aM39088E2.f37910c.setText(cancelButtonText);
        }
        String resumeButtonText = cancelM39087D2.getResumeButtonText();
        if (resumeButtonText != null) {
            c10095aM39088E2.f37913f.setText(resumeButtonText);
        }
        c10095aM39088E2.f37913f.setOnClickListener(new View.OnClickListener() { // from class: op.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                C9755e.m39081I2(this.f36607a, view2);
            }
        });
        c10095aM39088E2.f37910c.setOnClickListener(new View.OnClickListener() { // from class: op.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                C9755e.m39082J2(this.f36608a, cancelM39087D2, view2);
            }
        });
        PersonaMaterialButton closeButton = c10095aM39088E2.f37910c;
        Intrinsics.checkNotNullExpressionValue(closeButton, "closeButton");
        C7349a0.m30798b(closeButton, new Function0() { // from class: op.c
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C9755e.m39083K2(this.f36610a, cancelM39087D2, c10095aM39088E2);
            }
        });
    }

    @Override // com.google.android.material.bottomsheet.C2627b, p204j.C6701m, p121f4.DialogInterfaceOnCancelListenerC4915o
    @NotNull
    /* JADX INFO: renamed from: k2 */
    public Dialog mo6837k2(@Nullable Bundle savedInstanceState) {
        final Dialog dialogMo6837k2 = super.mo6837k2(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogMo6837k2, "onCreateDialog(...)");
        dialogMo6837k2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: op.d
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                C9755e.m39080H2(dialogMo6837k2, this, dialogInterface);
            }
        });
        return dialogMo6837k2;
    }
}
