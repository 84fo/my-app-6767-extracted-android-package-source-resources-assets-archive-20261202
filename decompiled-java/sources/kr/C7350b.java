package kr;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;

/* JADX INFO: renamed from: kr.b */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a?\u0010\b\u001a\u00020\u0002*\u0006\u0012\u0002\b\u00030\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Lkotlin/Function0;", BuildConfig.FLAVOR, "onCancel", "Landroid/view/View;", "bottomSheet", "contentContainer", "tintView", "b", "(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Lkotlin/jvm/functions/Function0;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V", "shared_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7350b {

    /* JADX INFO: renamed from: kr.b$a */
    @Metadata(m29991d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"kr/b$a", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$g;", "Landroid/view/View;", "bottomSheet", BuildConfig.FLAVOR, "newState", BuildConfig.FLAVOR, "c", "(Landroid/view/View;I)V", BuildConfig.FLAVOR, "slideOffset", "b", "(Landroid/view/View;F)V", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a extends BottomSheetBehavior.AbstractC2623g {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function0<Unit> f28394a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f28395b;

        public a(Function0<Unit> function0, View view) {
            this.f28394a = function0;
            this.f28395b = view;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC2623g
        /* JADX INFO: renamed from: b */
        public void mo12541b(View bottomSheet, float slideOffset) {
            View view;
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            if (slideOffset > 0.0f && (view = this.f28395b) != null) {
                view.setVisibility(0);
            }
            View view2 = this.f28395b;
            if (view2 != null) {
                view2.setAlpha(C7285d.m30407b(slideOffset, 0.0f));
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC2623g
        /* JADX INFO: renamed from: c */
        public void mo12542c(View bottomSheet, int newState) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            if (newState == 4 || newState == 5) {
                this.f28394a.invoke();
                View view = this.f28395b;
                if (view != null) {
                    view.setVisibility(8);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m30804b(@NotNull BottomSheetBehavior<?> bottomSheetBehavior, @NotNull Function0<Unit> onCancel, @NotNull final View bottomSheet, @Nullable View view, @Nullable View view2) {
        Intrinsics.checkNotNullParameter(bottomSheetBehavior, "<this>");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        bottomSheetBehavior.m12504c0(new a(onCancel, view2));
        bottomSheetBehavior.m12494W0(true);
        if (view != null) {
            bottomSheet = view;
        }
        C7355g.m30814g(bottomSheet, new Function1() { // from class: kr.a
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C7350b.m30805c(bottomSheet, (WindowInsetsCompat) obj);
            }
        });
        C7355g.m30816i(bottomSheet);
    }

    /* JADX INFO: renamed from: c */
    public static final Unit m30805c(View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insetsIgnoringVisibility = insets.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.ime());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), Integer.max(insetsIgnoringVisibility.bottom, insets2.bottom));
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = insetsIgnoringVisibility.top;
        view.setLayoutParams(marginLayoutParams);
        return Unit.f28062a;
    }
}
