package p018ap;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaMaterialButton;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import com.withpersona.sdk2.inquiry.shared.p054ui.ThemeableLottieAnimationView;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;
import p509vo.C12212n3;
import p509vo.C12217o3;

/* JADX INFO: renamed from: ap.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C0880d implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final CoordinatorLayout f4110a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final TextView f4111b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final PersonaMaterialButton f4112c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final ConstraintLayout f4113d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final ThemeableLottieAnimationView f4114e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final View f4115f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final ConstraintLayout f4116g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final CardView f4117h;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final Pi2NavigationBar f4118i;

    /* JADX INFO: renamed from: j */
    @NonNull
    public final TextView f4119j;

    /* JADX INFO: renamed from: k */
    @NonNull
    public final PersonaMaterialButton f4120k;

    public C0880d(@NonNull CoordinatorLayout coordinatorLayout, @NonNull TextView textView, @NonNull PersonaMaterialButton personaMaterialButton, @NonNull ConstraintLayout constraintLayout, @NonNull ThemeableLottieAnimationView themeableLottieAnimationView, @NonNull View view, @NonNull ConstraintLayout constraintLayout2, @NonNull CardView cardView, @NonNull Pi2NavigationBar pi2NavigationBar, @NonNull TextView textView2, @NonNull PersonaMaterialButton personaMaterialButton2) {
        this.f4110a = coordinatorLayout;
        this.f4111b = textView;
        this.f4112c = personaMaterialButton;
        this.f4113d = constraintLayout;
        this.f4114e = themeableLottieAnimationView;
        this.f4115f = view;
        this.f4116g = constraintLayout2;
        this.f4117h = cardView;
        this.f4118i = pi2NavigationBar;
        this.f4119j = textView2;
        this.f4120k = personaMaterialButton2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C0880d m5327a(@NonNull View view) {
        View viewM43000a;
        int i10 = C12212n3.f44809d;
        TextView textView = (TextView) C10881b.m43000a(view, i10);
        if (textView != null) {
            i10 = C12212n3.f44821j;
            PersonaMaterialButton personaMaterialButton = (PersonaMaterialButton) C10881b.m43000a(view, i10);
            if (personaMaterialButton != null) {
                i10 = C12212n3.f44839s;
                ConstraintLayout constraintLayout = (ConstraintLayout) C10881b.m43000a(view, i10);
                if (constraintLayout != null) {
                    i10 = C12212n3.f44794R;
                    ThemeableLottieAnimationView themeableLottieAnimationView = (ThemeableLottieAnimationView) C10881b.m43000a(view, i10);
                    if (themeableLottieAnimationView != null && (viewM43000a = C10881b.m43000a(view, (i10 = C12212n3.f44795S))) != null) {
                        i10 = C12212n3.f44799W;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) C10881b.m43000a(view, i10);
                        if (constraintLayout2 != null) {
                            i10 = C12212n3.f44808c0;
                            CardView cardView = (CardView) C10881b.m43000a(view, i10);
                            if (cardView != null) {
                                i10 = C12212n3.f44810d0;
                                Pi2NavigationBar pi2NavigationBar = (Pi2NavigationBar) C10881b.m43000a(view, i10);
                                if (pi2NavigationBar != null) {
                                    i10 = C12212n3.f44784L0;
                                    TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                                    if (textView2 != null) {
                                        i10 = C12212n3.f44788N0;
                                        PersonaMaterialButton personaMaterialButton2 = (PersonaMaterialButton) C10881b.m43000a(view, i10);
                                        if (personaMaterialButton2 != null) {
                                            return new C0880d((CoordinatorLayout) view, textView, personaMaterialButton, constraintLayout, themeableLottieAnimationView, viewM43000a, constraintLayout2, cardView, pi2NavigationBar, textView2, personaMaterialButton2);
                                        }
                                    }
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
    public static C0880d m5328c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C12217o3.f44888d, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m5327a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CoordinatorLayout getRoot() {
        return this.f4110a;
    }
}
