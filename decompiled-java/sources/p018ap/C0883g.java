package p018ap;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;
import p509vo.C12212n3;
import p509vo.C12217o3;

/* JADX INFO: renamed from: ap.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C0883g implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final CoordinatorLayout f4129a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final ConstraintLayout f4130b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final Barrier f4131c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final ConstraintLayout f4132d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final ImageView f4133e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final View f4134f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final Pi2NavigationBar f4135g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final RecyclerView f4136h;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final TextView f4137i;

    /* JADX INFO: renamed from: j */
    @NonNull
    public final TextView f4138j;

    /* JADX INFO: renamed from: k */
    @NonNull
    public final TextView f4139k;

    /* JADX INFO: renamed from: l */
    @NonNull
    public final TextView f4140l;

    public C0883g(@NonNull CoordinatorLayout coordinatorLayout, @NonNull ConstraintLayout constraintLayout, @NonNull Barrier barrier, @NonNull ConstraintLayout constraintLayout2, @NonNull ImageView imageView, @NonNull View view, @NonNull Pi2NavigationBar pi2NavigationBar, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f4129a = coordinatorLayout;
        this.f4130b = constraintLayout;
        this.f4131c = barrier;
        this.f4132d = constraintLayout2;
        this.f4133e = imageView;
        this.f4134f = view;
        this.f4135g = pi2NavigationBar;
        this.f4136h = recyclerView;
        this.f4137i = textView;
        this.f4138j = textView2;
        this.f4139k = textView3;
        this.f4140l = textView4;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C0883g m5336a(@NonNull View view) {
        View viewM43000a;
        int i10 = C12212n3.f44841t;
        ConstraintLayout constraintLayout = (ConstraintLayout) C10881b.m43000a(view, i10);
        if (constraintLayout != null) {
            i10 = C12212n3.f44781K;
            Barrier barrier = (Barrier) C10881b.m43000a(view, i10);
            if (barrier != null) {
                i10 = C12212n3.f44783L;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) C10881b.m43000a(view, i10);
                if (constraintLayout2 != null) {
                    i10 = C12212n3.f44800X;
                    ImageView imageView = (ImageView) C10881b.m43000a(view, i10);
                    if (imageView != null && (viewM43000a = C10881b.m43000a(view, (i10 = C12212n3.f44806b0))) != null) {
                        i10 = C12212n3.f44810d0;
                        Pi2NavigationBar pi2NavigationBar = (Pi2NavigationBar) C10881b.m43000a(view, i10);
                        if (pi2NavigationBar != null) {
                            i10 = C12212n3.f44846v0;
                            RecyclerView recyclerView = (RecyclerView) C10881b.m43000a(view, i10);
                            if (recyclerView != null) {
                                i10 = C12212n3.f44774G0;
                                TextView textView = (TextView) C10881b.m43000a(view, i10);
                                if (textView != null) {
                                    i10 = C12212n3.f44776H0;
                                    TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                                    if (textView2 != null) {
                                        i10 = C12212n3.f44778I0;
                                        TextView textView3 = (TextView) C10881b.m43000a(view, i10);
                                        if (textView3 != null) {
                                            i10 = C12212n3.f44780J0;
                                            TextView textView4 = (TextView) C10881b.m43000a(view, i10);
                                            if (textView4 != null) {
                                                return new C0883g((CoordinatorLayout) view, constraintLayout, barrier, constraintLayout2, imageView, viewM43000a, pi2NavigationBar, recyclerView, textView, textView2, textView3, textView4);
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
    public static C0883g m5337c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C12217o3.f44891g, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m5336a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CoordinatorLayout getRoot() {
        return this.f4129a;
    }
}
