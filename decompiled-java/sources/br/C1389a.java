package br;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;
import p571xq.C12951t;
import p571xq.C12952u;

/* JADX INFO: renamed from: br.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C1389a implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final CoordinatorLayout f5871a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final ConstraintLayout f5872b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final FrameLayout f5873c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final NestedScrollView f5874d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final View f5875e;

    public C1389a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull ConstraintLayout constraintLayout, @NonNull FrameLayout frameLayout, @NonNull NestedScrollView nestedScrollView, @NonNull View view) {
        this.f5871a = coordinatorLayout;
        this.f5872b = constraintLayout;
        this.f5873c = frameLayout;
        this.f5874d = nestedScrollView;
        this.f5875e = view;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C1389a m7605a(@NonNull View view) {
        View viewM43000a;
        int i10 = C12951t.f47514c;
        ConstraintLayout constraintLayout = (ConstraintLayout) C10881b.m43000a(view, i10);
        if (constraintLayout != null) {
            i10 = C12951t.f47517f;
            FrameLayout frameLayout = (FrameLayout) C10881b.m43000a(view, i10);
            if (frameLayout != null) {
                i10 = C12951t.f47518g;
                NestedScrollView nestedScrollView = (NestedScrollView) C10881b.m43000a(view, i10);
                if (nestedScrollView != null && (viewM43000a = C10881b.m43000a(view, (i10 = C12951t.f47536y))) != null) {
                    return new C1389a((CoordinatorLayout) view, constraintLayout, frameLayout, nestedScrollView, viewM43000a);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C1389a m7606c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C12952u.f47538a, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m7605a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CoordinatorLayout getRoot() {
        return this.f5871a;
    }
}
