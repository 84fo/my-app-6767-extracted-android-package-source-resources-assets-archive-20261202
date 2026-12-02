package br;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;
import p571xq.C12951t;
import p571xq.C12952u;

/* JADX INFO: renamed from: br.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C1390b implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f5876a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final FrameLayout f5877b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final NestedScrollView f5878c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final FrameLayout f5879d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final Pi2NavigationBar f5880e;

    public C1390b(@NonNull ConstraintLayout constraintLayout, @NonNull FrameLayout frameLayout, @NonNull NestedScrollView nestedScrollView, @NonNull FrameLayout frameLayout2, @NonNull Pi2NavigationBar pi2NavigationBar) {
        this.f5876a = constraintLayout;
        this.f5877b = frameLayout;
        this.f5878c = nestedScrollView;
        this.f5879d = frameLayout2;
        this.f5880e = pi2NavigationBar;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C1390b m7608a(@NonNull View view) {
        int i10 = C12951t.f47517f;
        FrameLayout frameLayout = (FrameLayout) C10881b.m43000a(view, i10);
        if (frameLayout != null) {
            i10 = C12951t.f47518g;
            NestedScrollView nestedScrollView = (NestedScrollView) C10881b.m43000a(view, i10);
            if (nestedScrollView != null) {
                i10 = C12951t.f47521j;
                FrameLayout frameLayout2 = (FrameLayout) C10881b.m43000a(view, i10);
                if (frameLayout2 != null) {
                    i10 = C12951t.f47528q;
                    Pi2NavigationBar pi2NavigationBar = (Pi2NavigationBar) C10881b.m43000a(view, i10);
                    if (pi2NavigationBar != null) {
                        return new C1390b((ConstraintLayout) view, frameLayout, nestedScrollView, frameLayout2, pi2NavigationBar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C1390b m7609c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C12952u.f47539b, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m7608a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f5876a;
    }
}
