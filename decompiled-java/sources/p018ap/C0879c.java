package p018ap;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaMaterialButton;
import com.withpersona.sdk2.inquiry.shared.p054ui.ThemeableLottieAnimationView;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;
import p509vo.C12212n3;
import p509vo.C12217o3;

/* JADX INFO: renamed from: ap.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C0879c implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final FrameLayout f4098a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final Space f4099b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final FrameLayout f4100c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final LinearLayout f4101d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final ConstraintLayout f4102e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final PersonaMaterialButton f4103f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final ThemeableLottieAnimationView f4104g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final ConstraintLayout f4105h;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final TextView f4106i;

    /* JADX INFO: renamed from: j */
    @NonNull
    public final View f4107j;

    /* JADX INFO: renamed from: k */
    @NonNull
    public final LinearLayout f4108k;

    /* JADX INFO: renamed from: l */
    @NonNull
    public final TextView f4109l;

    public C0879c(@NonNull FrameLayout frameLayout, @NonNull Space space, @NonNull FrameLayout frameLayout2, @NonNull LinearLayout linearLayout, @NonNull ConstraintLayout constraintLayout, @NonNull PersonaMaterialButton personaMaterialButton, @NonNull ThemeableLottieAnimationView themeableLottieAnimationView, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull View view, @NonNull LinearLayout linearLayout2, @NonNull TextView textView2) {
        this.f4098a = frameLayout;
        this.f4099b = space;
        this.f4100c = frameLayout2;
        this.f4101d = linearLayout;
        this.f4102e = constraintLayout;
        this.f4103f = personaMaterialButton;
        this.f4104g = themeableLottieAnimationView;
        this.f4105h = constraintLayout2;
        this.f4106i = textView;
        this.f4107j = view;
        this.f4108k = linearLayout2;
        this.f4109l = textView2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C0879c m5324a(@NonNull View view) {
        View viewM43000a;
        int i10 = C12212n3.f44811e;
        Space space = (Space) C10881b.m43000a(view, i10);
        if (space != null) {
            i10 = C12212n3.f44813f;
            FrameLayout frameLayout = (FrameLayout) C10881b.m43000a(view, i10);
            if (frameLayout != null) {
                i10 = C12212n3.f44815g;
                LinearLayout linearLayout = (LinearLayout) C10881b.m43000a(view, i10);
                if (linearLayout != null) {
                    i10 = C12212n3.f44841t;
                    ConstraintLayout constraintLayout = (ConstraintLayout) C10881b.m43000a(view, i10);
                    if (constraintLayout != null) {
                        i10 = C12212n3.f44845v;
                        PersonaMaterialButton personaMaterialButton = (PersonaMaterialButton) C10881b.m43000a(view, i10);
                        if (personaMaterialButton != null) {
                            i10 = C12212n3.f44796T;
                            ThemeableLottieAnimationView themeableLottieAnimationView = (ThemeableLottieAnimationView) C10881b.m43000a(view, i10);
                            if (themeableLottieAnimationView != null) {
                                i10 = C12212n3.f44797U;
                                ConstraintLayout constraintLayout2 = (ConstraintLayout) C10881b.m43000a(view, i10);
                                if (constraintLayout2 != null) {
                                    i10 = C12212n3.f44844u0;
                                    TextView textView = (TextView) C10881b.m43000a(view, i10);
                                    if (textView != null && (viewM43000a = C10881b.m43000a(view, (i10 = C12212n3.f44762A0))) != null) {
                                        i10 = C12212n3.f44782K0;
                                        LinearLayout linearLayout2 = (LinearLayout) C10881b.m43000a(view, i10);
                                        if (linearLayout2 != null) {
                                            i10 = C12212n3.f44784L0;
                                            TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                                            if (textView2 != null) {
                                                return new C0879c((FrameLayout) view, space, frameLayout, linearLayout, constraintLayout, personaMaterialButton, themeableLottieAnimationView, constraintLayout2, textView, viewM43000a, linearLayout2, textView2);
                                            }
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
    public static C0879c m5325c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C12217o3.f44887c, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m5324a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f4098a;
    }
}
