package p420rh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import bh.C1291n0;
import bh.C1294o0;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: rh.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C10721a implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f39747a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final AppCompatImageButton f39748b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final AppCompatImageButton f39749c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final ImageView f39750d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final TextView f39751e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final ConstraintLayout f39752f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final TextView f39753g;

    public C10721a(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatImageButton appCompatImageButton, @NonNull AppCompatImageButton appCompatImageButton2, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView2) {
        this.f39747a = constraintLayout;
        this.f39748b = appCompatImageButton;
        this.f39749c = appCompatImageButton2;
        this.f39750d = imageView;
        this.f39751e = textView;
        this.f39752f = constraintLayout2;
        this.f39753g = textView2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C10721a m42204a(@NonNull View view) {
        int i10 = C1291n0.f5247I;
        AppCompatImageButton appCompatImageButton = (AppCompatImageButton) C10881b.m43000a(view, i10);
        if (appCompatImageButton != null) {
            i10 = C1291n0.f5248J;
            AppCompatImageButton appCompatImageButton2 = (AppCompatImageButton) C10881b.m43000a(view, i10);
            if (appCompatImageButton2 != null) {
                i10 = C1291n0.f5249K;
                ImageView imageView = (ImageView) C10881b.m43000a(view, i10);
                if (imageView != null) {
                    i10 = C1291n0.f5250L;
                    TextView textView = (TextView) C10881b.m43000a(view, i10);
                    if (textView != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                        i10 = C1291n0.f5252N;
                        TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                        if (textView2 != null) {
                            return new C10721a(constraintLayout, appCompatImageButton, appCompatImageButton2, imageView, textView, constraintLayout, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C10721a m42205c(@NonNull LayoutInflater layoutInflater) {
        return m42206d(layoutInflater, null, false);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C10721a m42206d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C1294o0.f5329c, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m42204a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f39747a;
    }
}
