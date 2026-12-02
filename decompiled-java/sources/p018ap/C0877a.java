package p018ap;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import com.withpersona.sdk2.inquiry.shared.p054ui.ThemeableLottieAnimationView;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;
import p509vo.C12212n3;
import p509vo.C12217o3;

/* JADX INFO: renamed from: ap.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C0877a implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final CoordinatorLayout f4054a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final LinearLayout f4055b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final Button f4056c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final LinearLayout f4057d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final ThemeableLottieAnimationView f4058e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final ConstraintLayout f4059f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final Pi2NavigationBar f4060g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final TextView f4061h;

    public C0877a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull LinearLayout linearLayout, @NonNull Button button, @NonNull LinearLayout linearLayout2, @NonNull ThemeableLottieAnimationView themeableLottieAnimationView, @NonNull ConstraintLayout constraintLayout, @NonNull Pi2NavigationBar pi2NavigationBar, @NonNull TextView textView) {
        this.f4054a = coordinatorLayout;
        this.f4055b = linearLayout;
        this.f4056c = button;
        this.f4057d = linearLayout2;
        this.f4058e = themeableLottieAnimationView;
        this.f4059f = constraintLayout;
        this.f4060g = pi2NavigationBar;
        this.f4061h = textView;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C0877a m5317a(@NonNull View view) {
        int i10 = C12212n3.f44843u;
        LinearLayout linearLayout = (LinearLayout) C10881b.m43000a(view, i10);
        if (linearLayout != null) {
            i10 = C12212n3.f44845v;
            Button button = (Button) C10881b.m43000a(view, i10);
            if (button != null) {
                i10 = C12212n3.f44779J;
                LinearLayout linearLayout2 = (LinearLayout) C10881b.m43000a(view, i10);
                if (linearLayout2 != null) {
                    i10 = C12212n3.f44796T;
                    ThemeableLottieAnimationView themeableLottieAnimationView = (ThemeableLottieAnimationView) C10881b.m43000a(view, i10);
                    if (themeableLottieAnimationView != null) {
                        i10 = C12212n3.f44801Y;
                        ConstraintLayout constraintLayout = (ConstraintLayout) C10881b.m43000a(view, i10);
                        if (constraintLayout != null) {
                            i10 = C12212n3.f44810d0;
                            Pi2NavigationBar pi2NavigationBar = (Pi2NavigationBar) C10881b.m43000a(view, i10);
                            if (pi2NavigationBar != null) {
                                i10 = C12212n3.f44784L0;
                                TextView textView = (TextView) C10881b.m43000a(view, i10);
                                if (textView != null) {
                                    return new C0877a((CoordinatorLayout) view, linearLayout, button, linearLayout2, themeableLottieAnimationView, constraintLayout, pi2NavigationBar, textView);
                                }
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
    public static C0877a m5318c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C12217o3.f44885a, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m5317a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CoordinatorLayout getRoot() {
        return this.f4054a;
    }
}
