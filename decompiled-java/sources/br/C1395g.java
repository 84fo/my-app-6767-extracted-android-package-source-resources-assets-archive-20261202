package br;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.withpersona.sdk2.inquiry.shared.p054ui.ThemeableLottieAnimationView;
import p438s5.InterfaceC10880a;
import p571xq.C12952u;

/* JADX INFO: renamed from: br.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C1395g implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ThemeableLottieAnimationView f5903a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final ThemeableLottieAnimationView f5904b;

    public C1395g(@NonNull ThemeableLottieAnimationView themeableLottieAnimationView, @NonNull ThemeableLottieAnimationView themeableLottieAnimationView2) {
        this.f5903a = themeableLottieAnimationView;
        this.f5904b = themeableLottieAnimationView2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C1395g m7621a(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ThemeableLottieAnimationView themeableLottieAnimationView = (ThemeableLottieAnimationView) view;
        return new C1395g(themeableLottieAnimationView, themeableLottieAnimationView);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C1395g m7622c(@NonNull LayoutInflater layoutInflater) {
        return m7623d(layoutInflater, null, false);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C1395g m7623d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C12952u.f47544g, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m7621a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeableLottieAnimationView getRoot() {
        return this.f5903a;
    }
}
