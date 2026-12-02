package p018ap;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.withpersona.sdk2.inquiry.shared.p054ui.ButtonWithLoadingIndicator;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaMaterialButton;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;
import p509vo.C12212n3;
import p509vo.C12217o3;

/* JADX INFO: renamed from: ap.j */
/* JADX INFO: loaded from: classes3.dex */
public final class C0886j implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final CoordinatorLayout f4168a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final TextView f4169b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final PersonaMaterialButton f4170c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final Guideline f4171d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final ImageView f4172e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final TextView f4173f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final ImageView f4174g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final CardView f4175h;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final Pi2NavigationBar f4176i;

    /* JADX INFO: renamed from: j */
    @NonNull
    public final Guideline f4177j;

    /* JADX INFO: renamed from: k */
    @NonNull
    public final TextView f4178k;

    /* JADX INFO: renamed from: l */
    @NonNull
    public final ButtonWithLoadingIndicator f4179l;

    public C0886j(@NonNull CoordinatorLayout coordinatorLayout, @NonNull TextView textView, @NonNull PersonaMaterialButton personaMaterialButton, @NonNull Guideline guideline, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull ImageView imageView2, @NonNull CardView cardView, @NonNull Pi2NavigationBar pi2NavigationBar, @NonNull Guideline guideline2, @NonNull TextView textView3, @NonNull ButtonWithLoadingIndicator buttonWithLoadingIndicator) {
        this.f4168a = coordinatorLayout;
        this.f4169b = textView;
        this.f4170c = personaMaterialButton;
        this.f4171d = guideline;
        this.f4172e = imageView;
        this.f4173f = textView2;
        this.f4174g = imageView2;
        this.f4175h = cardView;
        this.f4176i = pi2NavigationBar;
        this.f4177j = guideline2;
        this.f4178k = textView3;
        this.f4179l = buttonWithLoadingIndicator;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C0886j m5345a(@NonNull View view) {
        int i10 = C12212n3.f44809d;
        TextView textView = (TextView) C10881b.m43000a(view, i10);
        if (textView != null) {
            i10 = C12212n3.f44837r;
            PersonaMaterialButton personaMaterialButton = (PersonaMaterialButton) C10881b.m43000a(view, i10);
            if (personaMaterialButton != null) {
                i10 = C12212n3.f44767D;
                Guideline guideline = (Guideline) C10881b.m43000a(view, i10);
                if (guideline != null) {
                    i10 = C12212n3.f44769E;
                    ImageView imageView = (ImageView) C10881b.m43000a(view, i10);
                    if (imageView != null) {
                        i10 = C12212n3.f44771F;
                        TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                        if (textView2 != null) {
                            i10 = C12212n3.f44798V;
                            ImageView imageView2 = (ImageView) C10881b.m43000a(view, i10);
                            if (imageView2 != null) {
                                i10 = C12212n3.f44799W;
                                CardView cardView = (CardView) C10881b.m43000a(view, i10);
                                if (cardView != null) {
                                    i10 = C12212n3.f44810d0;
                                    Pi2NavigationBar pi2NavigationBar = (Pi2NavigationBar) C10881b.m43000a(view, i10);
                                    if (pi2NavigationBar != null) {
                                        i10 = C12212n3.f44768D0;
                                        Guideline guideline2 = (Guideline) C10881b.m43000a(view, i10);
                                        if (guideline2 != null) {
                                            i10 = C12212n3.f44784L0;
                                            TextView textView3 = (TextView) C10881b.m43000a(view, i10);
                                            if (textView3 != null) {
                                                i10 = C12212n3.f44790O0;
                                                ButtonWithLoadingIndicator buttonWithLoadingIndicator = (ButtonWithLoadingIndicator) C10881b.m43000a(view, i10);
                                                if (buttonWithLoadingIndicator != null) {
                                                    return new C0886j((CoordinatorLayout) view, textView, personaMaterialButton, guideline, imageView, textView2, imageView2, cardView, pi2NavigationBar, guideline2, textView3, buttonWithLoadingIndicator);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C0886j m5346c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C12217o3.f44895k, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m5345a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CoordinatorLayout getRoot() {
        return this.f4168a;
    }
}
