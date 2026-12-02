package p018ap;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.textfield.TextInputLayout;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaMaterialButton;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;
import p509vo.C12212n3;
import p509vo.C12217o3;

/* JADX INFO: renamed from: ap.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C0887k implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final CoordinatorLayout f4180a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final LinearLayout f4181b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final PersonaMaterialButton f4182c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final TextInputLayout f4183d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final TextView f4184e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final LinearLayout f4185f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final TextInputLayout f4186g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final TextView f4187h;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final ConstraintLayout f4188i;

    /* JADX INFO: renamed from: j */
    @NonNull
    public final Pi2NavigationBar f4189j;

    /* JADX INFO: renamed from: k */
    @NonNull
    public final TextView f4190k;

    public C0887k(@NonNull CoordinatorLayout coordinatorLayout, @NonNull LinearLayout linearLayout, @NonNull PersonaMaterialButton personaMaterialButton, @NonNull TextInputLayout textInputLayout, @NonNull TextView textView, @NonNull LinearLayout linearLayout2, @NonNull TextInputLayout textInputLayout2, @NonNull TextView textView2, @NonNull ConstraintLayout constraintLayout, @NonNull Pi2NavigationBar pi2NavigationBar, @NonNull TextView textView3) {
        this.f4180a = coordinatorLayout;
        this.f4181b = linearLayout;
        this.f4182c = personaMaterialButton;
        this.f4183d = textInputLayout;
        this.f4184e = textView;
        this.f4185f = linearLayout2;
        this.f4186g = textInputLayout2;
        this.f4187h = textView2;
        this.f4188i = constraintLayout;
        this.f4189j = pi2NavigationBar;
        this.f4190k = textView3;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C0887k m5348a(@NonNull View view) {
        int i10 = C12212n3.f44843u;
        LinearLayout linearLayout = (LinearLayout) C10881b.m43000a(view, i10);
        if (linearLayout != null) {
            i10 = C12212n3.f44845v;
            PersonaMaterialButton personaMaterialButton = (PersonaMaterialButton) C10881b.m43000a(view, i10);
            if (personaMaterialButton != null) {
                i10 = C12212n3.f44847w;
                TextInputLayout textInputLayout = (TextInputLayout) C10881b.m43000a(view, i10);
                if (textInputLayout != null) {
                    i10 = C12212n3.f44849x;
                    TextView textView = (TextView) C10881b.m43000a(view, i10);
                    if (textView != null) {
                        i10 = C12212n3.f44779J;
                        LinearLayout linearLayout2 = (LinearLayout) C10881b.m43000a(view, i10);
                        if (linearLayout2 != null) {
                            i10 = C12212n3.f44791P;
                            TextInputLayout textInputLayout2 = (TextInputLayout) C10881b.m43000a(view, i10);
                            if (textInputLayout2 != null) {
                                i10 = C12212n3.f44793Q;
                                TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                                if (textView2 != null) {
                                    i10 = C12212n3.f44801Y;
                                    ConstraintLayout constraintLayout = (ConstraintLayout) C10881b.m43000a(view, i10);
                                    if (constraintLayout != null) {
                                        i10 = C12212n3.f44810d0;
                                        Pi2NavigationBar pi2NavigationBar = (Pi2NavigationBar) C10881b.m43000a(view, i10);
                                        if (pi2NavigationBar != null) {
                                            i10 = C12212n3.f44784L0;
                                            TextView textView3 = (TextView) C10881b.m43000a(view, i10);
                                            if (textView3 != null) {
                                                return new C0887k((CoordinatorLayout) view, linearLayout, personaMaterialButton, textInputLayout, textView, linearLayout2, textInputLayout2, textView2, constraintLayout, pi2NavigationBar, textView3);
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
    public static C0887k m5349c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C12217o3.f44896l, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m5348a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CoordinatorLayout getRoot() {
        return this.f4180a;
    }
}
