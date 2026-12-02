package p487ur;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import p346or.C9770f;
import p346or.C9771g;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: ur.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C11882e implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f43558a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final Guideline f43559b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final Guideline f43560c;

    public C11882e(@NonNull ConstraintLayout constraintLayout, @NonNull Guideline guideline, @NonNull Guideline guideline2) {
        this.f43558a = constraintLayout;
        this.f43559b = guideline;
        this.f43560c = guideline2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C11882e m45986a(@NonNull View view) {
        int i10 = C9770f.f36733G;
        Guideline guideline = (Guideline) C10881b.m43000a(view, i10);
        if (guideline != null) {
            i10 = C9770f.f36736H0;
            Guideline guideline2 = (Guideline) C10881b.m43000a(view, i10);
            if (guideline2 != null) {
                return new C11882e((ConstraintLayout) view, guideline, guideline2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C11882e m45987c(@NonNull LayoutInflater layoutInflater) {
        return m45988d(layoutInflater, null, false);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C11882e m45988d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C9771g.f36819e, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m45986a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f43558a;
    }
}
