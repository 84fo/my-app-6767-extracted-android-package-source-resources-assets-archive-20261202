package p572xr;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.view.View;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import ir.C6663a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p571xq.C12941m0;
import p571xq.C12951t;
import p603yr.C13381h0;
import p603yr.EnumC13375e0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7223q0;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: xr.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001au\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001d\u0010\u0014\u001a\u00020\u0003*\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m29992d2 = {"Lir/a;", "navigationState", "Lkotlin/Function0;", BuildConfig.FLAVOR, "back", "cancel", "launchHelp", "Lcom/withpersona/sdk2/inquiry/shared/ui/Pi2NavigationBar;", "navigationBar", "Landroid/view/View;", "backPressHandler", "Landroid/graphics/Rect;", "navBarPadding", BuildConfig.FLAVOR, "navBarTitle", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/TextBasedComponentStyle;", "navBarTitleStyle", "d", "(Lir/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/withpersona/sdk2/inquiry/shared/ui/Pi2NavigationBar;Landroid/view/View;Landroid/graphics/Rect;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/TextBasedComponentStyle;)V", "style", "c", "(Lcom/withpersona/sdk2/inquiry/shared/ui/Pi2NavigationBar;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/TextBasedComponentStyle;)V", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12960c {

    /* JADX INFO: renamed from: xr.c$a */
    @Metadata(m29991d1 = {"\u0000\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m29992d2 = {"xr/c$a", BuildConfig.FLAVOR, "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function0<Unit> f47590a;

        public a(Function0<Unit> function0) {
            this.f47590a = function0;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m49563c(Pi2NavigationBar pi2NavigationBar, TextBasedComponentStyle textBasedComponentStyle) {
        if (textBasedComponentStyle == null) {
            return;
        }
        ColorStateList textColors = pi2NavigationBar.getNavBarTitleView().getTextColors();
        C13381h0.m51042k(pi2NavigationBar.getNavBarTitleView(), textBasedComponentStyle, C7223q0.m30234g(EnumC13375e0.Margin, EnumC13375e0.Justification));
        pi2NavigationBar.getNavBarTitleView().setTextColor(textColors);
    }

    /* JADX INFO: renamed from: d */
    public static final void m49564d(@NotNull final C6663a navigationState, @NotNull final Function0<Unit> back, @NotNull final Function0<Unit> cancel, @NotNull Function0<Unit> launchHelp, @NotNull Pi2NavigationBar navigationBar, @NotNull View backPressHandler, @Nullable Rect rect, @Nullable String str, @Nullable TextBasedComponentStyle textBasedComponentStyle) {
        Intrinsics.checkNotNullParameter(navigationState, "navigationState");
        Intrinsics.checkNotNullParameter(back, "back");
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        Intrinsics.checkNotNullParameter(launchHelp, "launchHelp");
        Intrinsics.checkNotNullParameter(navigationBar, "navigationBar");
        Intrinsics.checkNotNullParameter(backPressHandler, "backPressHandler");
        if (rect != null) {
            navigationBar.setPreferredPadding(rect);
        }
        navigationBar.m17759G(navigationState, back, cancel, launchHelp);
        navigationBar.setTitle(str);
        m49563c(navigationBar, textBasedComponentStyle);
        Function0 function0 = new Function0() { // from class: xr.b
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12960c.m49567g(navigationState, back, cancel);
            }
        };
        backPressHandler.setTag(C12951t.f47531t, new a(function0));
        if (navigationState.getHandleBackPress()) {
            C12941m0.m49531e(backPressHandler, function0);
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m49565e(C6663a c6663a, Function0 function0, Function0 function1, Function0 function2, Pi2NavigationBar pi2NavigationBar, View view, Rect rect, String str, TextBasedComponentStyle textBasedComponentStyle, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            function2 = new Function0() { // from class: xr.a
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C12960c.m49566f();
                }
            };
        }
        m49564d(c6663a, function0, function1, function2, pi2NavigationBar, view, (i10 & 64) != 0 ? null : rect, (i10 & Barcode.FORMAT_ITF) != 0 ? null : str, (i10 & Barcode.FORMAT_QR_CODE) != 0 ? null : textBasedComponentStyle);
    }

    /* JADX INFO: renamed from: f */
    public static final Unit m49566f() {
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: g */
    public static final Unit m49567g(C6663a c6663a, Function0 function0, Function0 function1) {
        if (c6663a.getShowBackButton()) {
            function0.invoke();
        } else {
            function1.invoke();
        }
        return Unit.f28062a;
    }
}
