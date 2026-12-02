package p343oo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import com.withpersona.sdk2.inquiry.shared.p054ui.ThemeableLottieAnimationView;
import no.C8832c3;
import no.C8837d3;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: oo.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C9746a implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f36577a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final ConstraintLayout f36578b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final TextView f36579c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final ConstraintLayout f36580d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final Pi2NavigationBar f36581e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final ThemeableLottieAnimationView f36582f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final TextView f36583g;

    public C9746a(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull ConstraintLayout constraintLayout3, @NonNull Pi2NavigationBar pi2NavigationBar, @NonNull ThemeableLottieAnimationView themeableLottieAnimationView, @NonNull TextView textView2) {
        this.f36577a = constraintLayout;
        this.f36578b = constraintLayout2;
        this.f36579c = textView;
        this.f36580d = constraintLayout3;
        this.f36581e = pi2NavigationBar;
        this.f36582f = themeableLottieAnimationView;
        this.f36583g = textView2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C9746a m39065a(@NonNull View view) {
        int i10 = C8832c3.f33645b;
        ConstraintLayout constraintLayout = (ConstraintLayout) C10881b.m43000a(view, i10);
        if (constraintLayout != null) {
            i10 = C8832c3.f33646c;
            TextView textView = (TextView) C10881b.m43000a(view, i10);
            if (textView != null) {
                i10 = C8832c3.f33651h;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) C10881b.m43000a(view, i10);
                if (constraintLayout2 != null) {
                    i10 = C8832c3.f33658o;
                    Pi2NavigationBar pi2NavigationBar = (Pi2NavigationBar) C10881b.m43000a(view, i10);
                    if (pi2NavigationBar != null) {
                        i10 = C8832c3.f33659p;
                        ThemeableLottieAnimationView themeableLottieAnimationView = (ThemeableLottieAnimationView) C10881b.m43000a(view, i10);
                        if (themeableLottieAnimationView != null) {
                            i10 = C8832c3.f33664u;
                            TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                            if (textView2 != null) {
                                return new C9746a((ConstraintLayout) view, constraintLayout, textView, constraintLayout2, pi2NavigationBar, themeableLottieAnimationView, textView2);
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
    public static C9746a m39066c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C8837d3.f33673a, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m39065a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f36577a;
    }
}
