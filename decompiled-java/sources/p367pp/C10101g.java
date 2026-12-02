package p367pp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import np.C8941g0;
import np.C8943h0;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: pp.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C10101g implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f37926a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final LottieAnimationView f37927b;

    public C10101g(@NonNull ConstraintLayout constraintLayout, @NonNull LottieAnimationView lottieAnimationView) {
        this.f37926a = constraintLayout;
        this.f37927b = lottieAnimationView;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C10101g m40294a(@NonNull View view) {
        int i10 = C8941g0.f34098a;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) C10881b.m43000a(view, i10);
        if (lottieAnimationView != null) {
            return new C10101g((ConstraintLayout) view, lottieAnimationView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C10101g m40295c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C8943h0.f34121g, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m40294a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f37926a;
    }
}
