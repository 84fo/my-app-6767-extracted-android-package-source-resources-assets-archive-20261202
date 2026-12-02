package p345oq;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import com.withpersona.sdk2.inquiry.shared.p054ui.ThemeableLottieAnimationView;
import mq.C8344x;
import mq.C8351y;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: oq.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C9764i implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f36701a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final ConstraintLayout f36702b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final TextView f36703c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final Space f36704d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final ConstraintLayout f36705e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final Guideline f36706f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final Pi2NavigationBar f36707g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final ThemeableLottieAnimationView f36708h;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final Guideline f36709i;

    /* JADX INFO: renamed from: j */
    @NonNull
    public final TextView f36710j;

    public C9764i(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull Space space, @NonNull ConstraintLayout constraintLayout3, @NonNull Guideline guideline, @NonNull Pi2NavigationBar pi2NavigationBar, @NonNull ThemeableLottieAnimationView themeableLottieAnimationView, @NonNull Guideline guideline2, @NonNull TextView textView2) {
        this.f36701a = constraintLayout;
        this.f36702b = constraintLayout2;
        this.f36703c = textView;
        this.f36704d = space;
        this.f36705e = constraintLayout3;
        this.f36706f = guideline;
        this.f36707g = pi2NavigationBar;
        this.f36708h = themeableLottieAnimationView;
        this.f36709i = guideline2;
        this.f36710j = textView2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C9764i m39117a(@NonNull View view) {
        int i10 = C8344x.f31389a;
        ConstraintLayout constraintLayout = (ConstraintLayout) C10881b.m43000a(view, i10);
        if (constraintLayout != null) {
            i10 = C8344x.f31397e;
            TextView textView = (TextView) C10881b.m43000a(view, i10);
            if (textView != null) {
                i10 = C8344x.f31401g;
                Space space = (Space) C10881b.m43000a(view, i10);
                if (space != null) {
                    i10 = C8344x.f31408m;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) C10881b.m43000a(view, i10);
                    if (constraintLayout2 != null) {
                        i10 = C8344x.f31412q;
                        Guideline guideline = (Guideline) C10881b.m43000a(view, i10);
                        if (guideline != null) {
                            i10 = C8344x.f31368F;
                            Pi2NavigationBar pi2NavigationBar = (Pi2NavigationBar) C10881b.m43000a(view, i10);
                            if (pi2NavigationBar != null) {
                                i10 = C8344x.f31371I;
                                ThemeableLottieAnimationView themeableLottieAnimationView = (ThemeableLottieAnimationView) C10881b.m43000a(view, i10);
                                if (themeableLottieAnimationView != null) {
                                    i10 = C8344x.f31386X;
                                    Guideline guideline2 = (Guideline) C10881b.m43000a(view, i10);
                                    if (guideline2 != null) {
                                        i10 = C8344x.f31392b0;
                                        TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                                        if (textView2 != null) {
                                            return new C9764i((ConstraintLayout) view, constraintLayout, textView, space, constraintLayout2, guideline, pi2NavigationBar, themeableLottieAnimationView, guideline2, textView2);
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
    public static C9764i m39118c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C8351y.f31442i, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m39117a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f36701a;
    }
}
