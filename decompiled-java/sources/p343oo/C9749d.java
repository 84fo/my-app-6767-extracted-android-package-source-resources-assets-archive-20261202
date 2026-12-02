package p343oo;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.withpersona.sdk2.inquiry.shared.p054ui.ThemeableLottieAnimationView;
import no.C8832c3;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: oo.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C9749d implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f36597a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final MaterialCardView f36598b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final TextView f36599c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final ImageView f36600d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final LinearLayout f36601e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final CircularProgressIndicator f36602f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final ThemeableLottieAnimationView f36603g;

    public C9749d(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialCardView materialCardView, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout, @NonNull CircularProgressIndicator circularProgressIndicator, @NonNull ThemeableLottieAnimationView themeableLottieAnimationView) {
        this.f36597a = constraintLayout;
        this.f36598b = materialCardView;
        this.f36599c = textView;
        this.f36600d = imageView;
        this.f36601e = linearLayout;
        this.f36602f = circularProgressIndicator;
        this.f36603g = themeableLottieAnimationView;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C9749d m39073a(@NonNull View view) {
        int i10 = C8832c3.f33649f;
        MaterialCardView materialCardView = (MaterialCardView) C10881b.m43000a(view, i10);
        if (materialCardView != null) {
            i10 = C8832c3.f33654k;
            TextView textView = (TextView) C10881b.m43000a(view, i10);
            if (textView != null) {
                i10 = C8832c3.f33655l;
                ImageView imageView = (ImageView) C10881b.m43000a(view, i10);
                if (imageView != null) {
                    i10 = C8832c3.f33656m;
                    LinearLayout linearLayout = (LinearLayout) C10881b.m43000a(view, i10);
                    if (linearLayout != null) {
                        i10 = C8832c3.f33657n;
                        CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) C10881b.m43000a(view, i10);
                        if (circularProgressIndicator != null) {
                            i10 = C8832c3.f33660q;
                            ThemeableLottieAnimationView themeableLottieAnimationView = (ThemeableLottieAnimationView) C10881b.m43000a(view, i10);
                            if (themeableLottieAnimationView != null) {
                                return new C9749d((ConstraintLayout) view, materialCardView, textView, imageView, linearLayout, circularProgressIndicator, themeableLottieAnimationView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f36597a;
    }
}
