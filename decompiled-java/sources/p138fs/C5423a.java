package p138fs;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.divider.MaterialDivider;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import com.withpersona.sdk2.inquiry.steps.p055ui.view.ShadowedNestedScrollView;
import es.C4647w1;
import es.C4655x1;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: fs.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C5423a implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final CoordinatorLayout f21294a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final ConstraintLayout f21295b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final FrameLayout f21296c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final MaterialDivider f21297d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final LinearLayout f21298e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final CoordinatorLayout f21299f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final View f21300g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final NestedScrollView f21301h;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final Pi2NavigationBar f21302i;

    /* JADX INFO: renamed from: j */
    @NonNull
    public final ShadowedNestedScrollView f21303j;

    /* JADX INFO: renamed from: k */
    @NonNull
    public final ConstraintLayout f21304k;

    /* JADX INFO: renamed from: l */
    @NonNull
    public final FrameLayout f21305l;

    public C5423a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull ConstraintLayout constraintLayout, @NonNull FrameLayout frameLayout, @NonNull MaterialDivider materialDivider, @NonNull LinearLayout linearLayout, @NonNull CoordinatorLayout coordinatorLayout2, @NonNull View view, @NonNull NestedScrollView nestedScrollView, @NonNull Pi2NavigationBar pi2NavigationBar, @NonNull ShadowedNestedScrollView shadowedNestedScrollView, @NonNull ConstraintLayout constraintLayout2, @NonNull FrameLayout frameLayout2) {
        this.f21294a = coordinatorLayout;
        this.f21295b = constraintLayout;
        this.f21296c = frameLayout;
        this.f21297d = materialDivider;
        this.f21298e = linearLayout;
        this.f21299f = coordinatorLayout2;
        this.f21300g = view;
        this.f21301h = nestedScrollView;
        this.f21302i = pi2NavigationBar;
        this.f21303j = shadowedNestedScrollView;
        this.f21304k = constraintLayout2;
        this.f21305l = frameLayout2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C5423a m24802a(@NonNull View view) {
        View viewM43000a;
        int i10 = C4647w1.f18756d;
        ConstraintLayout constraintLayout = (ConstraintLayout) C10881b.m43000a(view, i10);
        if (constraintLayout != null) {
            i10 = C4647w1.f18758f;
            FrameLayout frameLayout = (FrameLayout) C10881b.m43000a(view, i10);
            if (frameLayout != null) {
                i10 = C4647w1.f18759g;
                MaterialDivider materialDivider = (MaterialDivider) C10881b.m43000a(view, i10);
                if (materialDivider != null) {
                    i10 = C4647w1.f18760h;
                    LinearLayout linearLayout = (LinearLayout) C10881b.m43000a(view, i10);
                    if (linearLayout != null) {
                        i10 = C4647w1.f18761i;
                        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) C10881b.m43000a(view, i10);
                        if (coordinatorLayout != null && (viewM43000a = C10881b.m43000a(view, (i10 = C4647w1.f18762j))) != null) {
                            i10 = C4647w1.f18764l;
                            NestedScrollView nestedScrollView = (NestedScrollView) C10881b.m43000a(view, i10);
                            if (nestedScrollView != null) {
                                i10 = C4647w1.f18765m;
                                Pi2NavigationBar pi2NavigationBar = (Pi2NavigationBar) C10881b.m43000a(view, i10);
                                if (pi2NavigationBar != null) {
                                    i10 = C4647w1.f18766n;
                                    ShadowedNestedScrollView shadowedNestedScrollView = (ShadowedNestedScrollView) C10881b.m43000a(view, i10);
                                    if (shadowedNestedScrollView != null) {
                                        i10 = C4647w1.f18767o;
                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) C10881b.m43000a(view, i10);
                                        if (constraintLayout2 != null) {
                                            i10 = C4647w1.f18774v;
                                            FrameLayout frameLayout2 = (FrameLayout) C10881b.m43000a(view, i10);
                                            if (frameLayout2 != null) {
                                                return new C5423a((CoordinatorLayout) view, constraintLayout, frameLayout, materialDivider, linearLayout, coordinatorLayout, viewM43000a, nestedScrollView, pi2NavigationBar, shadowedNestedScrollView, constraintLayout2, frameLayout2);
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
    public static C5423a m24803c(@NonNull LayoutInflater layoutInflater) {
        return m24804d(layoutInflater, null, false);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C5423a m24804d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C4655x1.f18811a, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m24802a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CoordinatorLayout getRoot() {
        return this.f21294a;
    }
}
