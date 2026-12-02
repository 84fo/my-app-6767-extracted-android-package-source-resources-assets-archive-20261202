package gq;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import p137fq.C5343a2;
import p137fq.C5418z1;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: gq.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C5992b implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f23212a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final FrameLayout f23213b;

    public C5992b(@NonNull ConstraintLayout constraintLayout, @NonNull FrameLayout frameLayout) {
        this.f23212a = constraintLayout;
        this.f23213b = frameLayout;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C5992b m26318a(@NonNull View view) {
        int i10 = C5418z1.f21280c;
        FrameLayout frameLayout = (FrameLayout) C10881b.m43000a(view, i10);
        if (frameLayout != null) {
            return new C5992b((ConstraintLayout) view, frameLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C5992b m26319c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C5343a2.f21039b, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m26318a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f23212a;
    }
}
