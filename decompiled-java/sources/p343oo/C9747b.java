package p343oo;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import com.withpersona.sdk2.inquiry.shared.p054ui.ThemeableLottieAnimationView;
import no.C8832c3;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: oo.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C9747b implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f36584a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final ThemeableLottieAnimationView f36585b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final MaterialCardView f36586c;

    public C9747b(@NonNull ConstraintLayout constraintLayout, @NonNull ThemeableLottieAnimationView themeableLottieAnimationView, @NonNull MaterialCardView materialCardView) {
        this.f36584a = constraintLayout;
        this.f36585b = themeableLottieAnimationView;
        this.f36586c = materialCardView;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C9747b m39068a(@NonNull View view) {
        int i10 = C8832c3.f33644a;
        ThemeableLottieAnimationView themeableLottieAnimationView = (ThemeableLottieAnimationView) C10881b.m43000a(view, i10);
        if (themeableLottieAnimationView != null) {
            i10 = C8832c3.f33649f;
            MaterialCardView materialCardView = (MaterialCardView) C10881b.m43000a(view, i10);
            if (materialCardView != null) {
                return new C9747b((ConstraintLayout) view, themeableLottieAnimationView, materialCardView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f36584a;
    }
}
