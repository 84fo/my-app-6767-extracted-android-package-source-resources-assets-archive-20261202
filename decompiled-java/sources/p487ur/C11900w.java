package p487ur;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import p346or.C9770f;
import p346or.C9771g;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: ur.w */
/* JADX INFO: loaded from: classes3.dex */
public final class C11900w implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f43626a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final TextView f43627b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final ImageView f43628c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final TextView f43629d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final TextView f43630e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final MaterialCardView f43631f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final ImageView f43632g;

    public C11900w(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull MaterialCardView materialCardView, @NonNull ImageView imageView2) {
        this.f43626a = constraintLayout;
        this.f43627b = textView;
        this.f43628c = imageView;
        this.f43629d = textView2;
        this.f43630e = textView3;
        this.f43631f = materialCardView;
        this.f43632g = imageView2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C11900w m46057a(@NonNull View view) {
        int i10 = C9770f.f36762a;
        TextView textView = (TextView) C10881b.m43000a(view, i10);
        if (textView != null) {
            i10 = C9770f.f36721A;
            ImageView imageView = (ImageView) C10881b.m43000a(view, i10);
            if (imageView != null) {
                i10 = C9770f.f36735H;
                TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                if (textView2 != null) {
                    i10 = C9770f.f36759X;
                    TextView textView3 = (TextView) C10881b.m43000a(view, i10);
                    if (textView3 != null) {
                        i10 = C9770f.f36732F0;
                        MaterialCardView materialCardView = (MaterialCardView) C10881b.m43000a(view, i10);
                        if (materialCardView != null) {
                            i10 = C9770f.f36734G0;
                            ImageView imageView2 = (ImageView) C10881b.m43000a(view, i10);
                            if (imageView2 != null) {
                                return new C11900w((ConstraintLayout) view, textView, imageView, textView2, textView3, materialCardView, imageView2);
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
    public static C11900w m46058c(@NonNull LayoutInflater layoutInflater) {
        return m46059d(layoutInflater, null, false);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C11900w m46059d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C9771g.f36838x, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m46057a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f43626a;
    }
}
