package p487ur;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import p346or.C9770f;
import p346or.C9771g;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: ur.n */
/* JADX INFO: loaded from: classes3.dex */
public final class C11891n implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final LinearLayout f43594a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final LinearLayout f43595b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final TextView f43596c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final TextView f43597d;

    public C11891n(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f43594a = linearLayout;
        this.f43595b = linearLayout2;
        this.f43596c = textView;
        this.f43597d = textView2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C11891n m46022a(@NonNull View view) {
        int i10 = C9770f.f36803u0;
        LinearLayout linearLayout = (LinearLayout) C10881b.m43000a(view, i10);
        if (linearLayout != null) {
            i10 = C9770f.f36809x0;
            TextView textView = (TextView) C10881b.m43000a(view, i10);
            if (textView != null) {
                i10 = C9770f.f36811y0;
                TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                if (textView2 != null) {
                    return new C11891n((LinearLayout) view, linearLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C11891n m46023c(@NonNull LayoutInflater layoutInflater) {
        return m46024d(layoutInflater, null, false);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C11891n m46024d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C9771g.f36829o, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m46022a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f43594a;
    }
}
