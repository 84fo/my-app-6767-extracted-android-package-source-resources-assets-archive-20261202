package gq;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaMaterialButton;
import p137fq.C5343a2;
import p137fq.C5418z1;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: gq.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C5993c implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final CoordinatorLayout f23214a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final FrameLayout f23215b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final ConstraintLayout f23216c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final Flow f23217d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final TextView f23218e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final PersonaMaterialButton f23219f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final PersonaMaterialButton f23220g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final View f23221h;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final TextView f23222i;

    public C5993c(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FrameLayout frameLayout, @NonNull ConstraintLayout constraintLayout, @NonNull Flow flow, @NonNull TextView textView, @NonNull PersonaMaterialButton personaMaterialButton, @NonNull PersonaMaterialButton personaMaterialButton2, @NonNull View view, @NonNull TextView textView2) {
        this.f23214a = coordinatorLayout;
        this.f23215b = frameLayout;
        this.f23216c = constraintLayout;
        this.f23217d = flow;
        this.f23218e = textView;
        this.f23219f = personaMaterialButton;
        this.f23220g = personaMaterialButton2;
        this.f23221h = view;
        this.f23222i = textView2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C5993c m26321a(@NonNull View view) {
        View viewM43000a;
        int i10 = C5418z1.f21278a;
        FrameLayout frameLayout = (FrameLayout) C10881b.m43000a(view, i10);
        if (frameLayout != null) {
            i10 = C5418z1.f21279b;
            ConstraintLayout constraintLayout = (ConstraintLayout) C10881b.m43000a(view, i10);
            if (constraintLayout != null) {
                i10 = C5418z1.f21281d;
                Flow flow = (Flow) C10881b.m43000a(view, i10);
                if (flow != null) {
                    i10 = C5418z1.f21282e;
                    TextView textView = (TextView) C10881b.m43000a(view, i10);
                    if (textView != null) {
                        i10 = C5418z1.f21283f;
                        PersonaMaterialButton personaMaterialButton = (PersonaMaterialButton) C10881b.m43000a(view, i10);
                        if (personaMaterialButton != null) {
                            i10 = C5418z1.f21284g;
                            PersonaMaterialButton personaMaterialButton2 = (PersonaMaterialButton) C10881b.m43000a(view, i10);
                            if (personaMaterialButton2 != null && (viewM43000a = C10881b.m43000a(view, (i10 = C5418z1.f21285h))) != null) {
                                i10 = C5418z1.f21286i;
                                TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                                if (textView2 != null) {
                                    return new C5993c((CoordinatorLayout) view, frameLayout, constraintLayout, flow, textView, personaMaterialButton, personaMaterialButton2, viewM43000a, textView2);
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
    public static C5993c m26322c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C5343a2.f21040c, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m26321a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CoordinatorLayout getRoot() {
        return this.f23214a;
    }
}
