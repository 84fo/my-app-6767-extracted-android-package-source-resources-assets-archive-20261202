package p345oq;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaMaterialButton;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import com.withpersona.sdk2.inquiry.shared.p054ui.ThemeableLottieAnimationView;
import mq.C8344x;
import mq.C8351y;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: oq.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C9760e implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ScrollView f36673a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final Guideline f36674b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final ConstraintLayout f36675c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final Guideline f36676d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final ImageView f36677e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final ThemeableLottieAnimationView f36678f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final Pi2NavigationBar f36679g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final ConstraintLayout f36680h;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final PersonaMaterialButton f36681i;

    /* JADX INFO: renamed from: j */
    @NonNull
    public final Guideline f36682j;

    /* JADX INFO: renamed from: k */
    @NonNull
    public final TextView f36683k;

    /* JADX INFO: renamed from: l */
    @NonNull
    public final TextView f36684l;

    /* JADX INFO: renamed from: m */
    @NonNull
    public final TextView f36685m;

    public C9760e(@NonNull ScrollView scrollView, @NonNull Guideline guideline, @NonNull ConstraintLayout constraintLayout, @NonNull Guideline guideline2, @NonNull ImageView imageView, @NonNull ThemeableLottieAnimationView themeableLottieAnimationView, @NonNull Pi2NavigationBar pi2NavigationBar, @NonNull ConstraintLayout constraintLayout2, @NonNull PersonaMaterialButton personaMaterialButton, @NonNull Guideline guideline3, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f36673a = scrollView;
        this.f36674b = guideline;
        this.f36675c = constraintLayout;
        this.f36676d = guideline2;
        this.f36677e = imageView;
        this.f36678f = themeableLottieAnimationView;
        this.f36679g = pi2NavigationBar;
        this.f36680h = constraintLayout2;
        this.f36681i = personaMaterialButton;
        this.f36682j = guideline3;
        this.f36683k = textView;
        this.f36684l = textView2;
        this.f36685m = textView3;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C9760e m39105a(@NonNull View view) {
        int i10 = C8344x.f31399f;
        Guideline guideline = (Guideline) C10881b.m43000a(view, i10);
        if (guideline != null) {
            i10 = C8344x.f31409n;
            ConstraintLayout constraintLayout = (ConstraintLayout) C10881b.m43000a(view, i10);
            if (constraintLayout != null) {
                i10 = C8344x.f31412q;
                Guideline guideline2 = (Guideline) C10881b.m43000a(view, i10);
                if (guideline2 != null) {
                    i10 = C8344x.f31364B;
                    ImageView imageView = (ImageView) C10881b.m43000a(view, i10);
                    if (imageView != null) {
                        i10 = C8344x.f31366D;
                        ThemeableLottieAnimationView themeableLottieAnimationView = (ThemeableLottieAnimationView) C10881b.m43000a(view, i10);
                        if (themeableLottieAnimationView != null) {
                            i10 = C8344x.f31368F;
                            Pi2NavigationBar pi2NavigationBar = (Pi2NavigationBar) C10881b.m43000a(view, i10);
                            if (pi2NavigationBar != null) {
                                i10 = C8344x.f31369G;
                                ConstraintLayout constraintLayout2 = (ConstraintLayout) C10881b.m43000a(view, i10);
                                if (constraintLayout2 != null) {
                                    i10 = C8344x.f31385W;
                                    PersonaMaterialButton personaMaterialButton = (PersonaMaterialButton) C10881b.m43000a(view, i10);
                                    if (personaMaterialButton != null) {
                                        i10 = C8344x.f31386X;
                                        Guideline guideline3 = (Guideline) C10881b.m43000a(view, i10);
                                        if (guideline3 != null) {
                                            i10 = C8344x.f31387Y;
                                            TextView textView = (TextView) C10881b.m43000a(view, i10);
                                            if (textView != null) {
                                                i10 = C8344x.f31388Z;
                                                TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                                                if (textView2 != null) {
                                                    i10 = C8344x.f31390a0;
                                                    TextView textView3 = (TextView) C10881b.m43000a(view, i10);
                                                    if (textView3 != null) {
                                                        return new C9760e((ScrollView) view, guideline, constraintLayout, guideline2, imageView, themeableLottieAnimationView, pi2NavigationBar, constraintLayout2, personaMaterialButton, guideline3, textView, textView2, textView3);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C9760e m39106c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C8351y.f31438e, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m39105a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.f36673a;
    }
}
