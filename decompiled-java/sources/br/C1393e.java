package br;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.withpersona.sdk2.inquiry.shared.p054ui.ThemeableLottieAnimationView;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;
import p571xq.C12951t;
import p571xq.C12952u;

/* JADX INFO: renamed from: br.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C1393e implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final LinearLayout f5898a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final TextView f5899b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final ThemeableLottieAnimationView f5900c;

    public C1393e(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull ThemeableLottieAnimationView themeableLottieAnimationView) {
        this.f5898a = linearLayout;
        this.f5899b = textView;
        this.f5900c = themeableLottieAnimationView;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C1393e m7616a(@NonNull View view) {
        int i10 = C12951t.f47519h;
        TextView textView = (TextView) C10881b.m43000a(view, i10);
        if (textView != null) {
            i10 = C12951t.f47523l;
            ThemeableLottieAnimationView themeableLottieAnimationView = (ThemeableLottieAnimationView) C10881b.m43000a(view, i10);
            if (themeableLottieAnimationView != null) {
                return new C1393e((LinearLayout) view, textView, themeableLottieAnimationView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C1393e m7617c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C12952u.f47542e, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m7616a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f5898a;
    }
}
