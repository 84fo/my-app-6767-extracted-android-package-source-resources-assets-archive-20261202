package es;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p313nn.C8792f0;
import p313nn.InterfaceC8784b0;
import p313nn.ViewEnvironment;
import p346or.C9774j;
import p346or.UiStepBottomSheet;
import p397qr.InterfaceC10410g5;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: es.v1 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R$\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m29992d2 = {"Les/v1;", BuildConfig.FLAVOR, "Landroid/view/ViewGroup;", "contentView", "<init>", "(Landroid/view/ViewGroup;)V", "Lqr/g5;", "sheetComponent", "Lnn/z;", "viewEnvironment", BuildConfig.FLAVOR, "g", "(Lqr/g5;Lnn/z;)V", "f", "()V", "a", "Landroid/view/ViewGroup;", "Lor/s;", "b", "Lor/s;", "currentBottomSheet", "c", "Lqr/g5;", "d", "()Lqr/g5;", "setCurrentSheetComponent", "(Lqr/g5;)V", "currentSheetComponent", "Lor/j;", "e", "()Lor/j;", "uiScreenGenerationResult", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4639v1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ViewGroup contentView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public UiStepBottomSheet currentBottomSheet;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public InterfaceC10410g5 currentSheetComponent;

    public C4639v1(@NotNull ViewGroup contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.contentView = contentView;
    }

    /* JADX INFO: renamed from: h */
    public static final Unit m22210h() {
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: i */
    public static final Unit m22211i(C7250c0 c7250c0) {
        ((Function0) c7250c0.f28156a).invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: j */
    public static final Unit m22212j(InterfaceC10410g5 interfaceC10410g5, C4639v1 c4639v1, View view) {
        interfaceC10410g5.mo18012e1(true);
        interfaceC10410g5.mo18016s2(false);
        c4639v1.contentView.removeView(view);
        c4639v1.currentSheetComponent = null;
        c4639v1.currentBottomSheet = null;
        return Unit.f28062a;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final InterfaceC10410g5 getCurrentSheetComponent() {
        return this.currentSheetComponent;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final C9774j m22214e() {
        UiStepBottomSheet uiStepBottomSheet = this.currentBottomSheet;
        if (uiStepBottomSheet != null) {
            return uiStepBottomSheet.getUiScreenGenerationResult();
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final void m22215f() {
        BottomSheetBehavior<?> bottomSheetBehaviorM39154h;
        UiStepBottomSheet uiStepBottomSheet = this.currentBottomSheet;
        if (uiStepBottomSheet != null && (bottomSheetBehaviorM39154h = uiStepBottomSheet.m39154h()) != null) {
            bottomSheetBehaviorM39154h.m12495X0(5);
        }
        this.currentSheetComponent = null;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, es.s1] */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, es.u1] */
    /* JADX INFO: renamed from: g */
    public final void m22216g(@NotNull final InterfaceC10410g5 sheetComponent, @NotNull ViewEnvironment viewEnvironment) {
        Intrinsics.checkNotNullParameter(sheetComponent, "sheetComponent");
        Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
        this.currentSheetComponent = sheetComponent;
        final C7250c0 c7250c0 = new C7250c0();
        c7250c0.f28156a = new Function0() { // from class: es.s1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4639v1.m22210h();
            }
        };
        UiStepBottomSheet uiStepBottomSheet = new UiStepBottomSheet(sheetComponent.getScreen(), C7220p.m30215k(), new Function0() { // from class: es.t1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4639v1.m22211i(c7250c0);
            }
        }, null, sheetComponent.getHideWhenTappedOutside());
        this.currentBottomSheet = uiStepBottomSheet;
        InterfaceC8784b0<UiStepBottomSheet> interfaceC8784b0Mo24609a = uiStepBottomSheet.mo24609a();
        Context context = this.contentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final View viewMo16600a = interfaceC8784b0Mo24609a.mo16600a(uiStepBottomSheet, viewEnvironment, context, this.contentView);
        this.contentView.addView(viewMo16600a);
        C8792f0.m36153h(viewMo16600a);
        c7250c0.f28156a = new Function0() { // from class: es.u1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4639v1.m22212j(sheetComponent, this, viewMo16600a);
            }
        };
    }
}
