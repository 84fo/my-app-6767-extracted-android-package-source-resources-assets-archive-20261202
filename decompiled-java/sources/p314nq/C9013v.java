package p314nq;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nq.v */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a-\u0010\b\u001a\u00020\u0001*\u00020\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"Landroid/widget/TextView;", BuildConfig.FLAVOR, "e", "(Landroid/widget/TextView;)V", "Landroid/view/View;", "Lkotlin/Function0;", "onMidWay", "onEnd", "g", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "selfie_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9013v {
    /* JADX INFO: renamed from: e */
    public static final void m36894e(@NotNull final TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setVisibility(0);
        textView.setAlpha(0.8f);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = textView.animate();
        viewPropertyAnimatorAnimate.setStartDelay(700L);
        viewPropertyAnimatorAnimate.setDuration(200L).alpha(0.0f).withEndAction(new Runnable() { // from class: nq.r
            @Override // java.lang.Runnable
            public final void run() {
                C9013v.m36895f(textView);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public static final void m36895f(TextView textView) {
        textView.setAlpha(0.8f);
        textView.setVisibility(8);
    }

    /* JADX INFO: renamed from: g */
    public static final void m36896g(@NotNull final View view, @NotNull final Function0<Unit> onMidWay, @NotNull final Function0<Unit> onEnd) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onMidWay, "onMidWay");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        view.setVisibility(0);
        view.setAlpha(0.0f);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        viewPropertyAnimatorAnimate.setStartDelay(0L);
        viewPropertyAnimatorAnimate.alpha(1.0f).withEndAction(new Runnable() { // from class: nq.s
            @Override // java.lang.Runnable
            public final void run() {
                C9013v.m36897h(onMidWay, view, onEnd);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public static final void m36897h(Function0 function0, final View view, final Function0 function1) {
        function0.invoke();
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        viewPropertyAnimatorAnimate.setStartDelay(1000L);
        viewPropertyAnimatorAnimate.withStartAction(new Runnable() { // from class: nq.t
            @Override // java.lang.Runnable
            public final void run() {
                C9013v.m36898i(function1);
            }
        }).withEndAction(new Runnable() { // from class: nq.u
            @Override // java.lang.Runnable
            public final void run() {
                C9013v.m36899j(view);
            }
        }).alpha(0.0f);
    }

    /* JADX INFO: renamed from: i */
    public static final void m36898i(Function0 function0) {
        function0.invoke();
    }

    /* JADX INFO: renamed from: j */
    public static final void m36899j(View view) {
        view.setVisibility(4);
    }
}
