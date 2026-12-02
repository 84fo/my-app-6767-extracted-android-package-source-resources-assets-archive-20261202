package p018ap;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import com.withpersona.sdk2.inquiry.shared.p054ui.ThemeableLottieAnimationView;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;
import p509vo.C12212n3;
import p509vo.C12217o3;

/* JADX INFO: renamed from: ap.m */
/* JADX INFO: loaded from: classes3.dex */
public final class C0889m implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f4196a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final ConstraintLayout f4197b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final TextView f4198c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final ConstraintLayout f4199d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final Pi2NavigationBar f4200e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final ThemeableLottieAnimationView f4201f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final TextView f4202g;

    public C0889m(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull ConstraintLayout constraintLayout3, @NonNull Pi2NavigationBar pi2NavigationBar, @NonNull ThemeableLottieAnimationView themeableLottieAnimationView, @NonNull TextView textView2) {
        this.f4196a = constraintLayout;
        this.f4197b = constraintLayout2;
        this.f4198c = textView;
        this.f4199d = constraintLayout3;
        this.f4200e = pi2NavigationBar;
        this.f4201f = themeableLottieAnimationView;
        this.f4202g = textView2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C0889m m5354a(@NonNull View view) {
        int i10 = C12212n3.f44805b;
        ConstraintLayout constraintLayout = (ConstraintLayout) C10881b.m43000a(view, i10);
        if (constraintLayout != null) {
            i10 = C12212n3.f44809d;
            TextView textView = (TextView) C10881b.m43000a(view, i10);
            if (textView != null) {
                i10 = C12212n3.f44841t;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) C10881b.m43000a(view, i10);
                if (constraintLayout2 != null) {
                    i10 = C12212n3.f44810d0;
                    Pi2NavigationBar pi2NavigationBar = (Pi2NavigationBar) C10881b.m43000a(view, i10);
                    if (pi2NavigationBar != null) {
                        i10 = C12212n3.f44824k0;
                        ThemeableLottieAnimationView themeableLottieAnimationView = (ThemeableLottieAnimationView) C10881b.m43000a(view, i10);
                        if (themeableLottieAnimationView != null) {
                            i10 = C12212n3.f44784L0;
                            TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                            if (textView2 != null) {
                                return new C0889m((ConstraintLayout) view, constraintLayout, textView, constraintLayout2, pi2NavigationBar, themeableLottieAnimationView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C0889m m5355c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C12217o3.f44898n, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m5354a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f4196a;
    }
}
