package p487ur;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import p346or.C9770f;
import p346or.C9771g;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: ur.z */
/* JADX INFO: loaded from: classes3.dex */
public final class C11903z implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f43637a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final ImageView f43638b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final TextView f43639c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final TextView f43640d;

    public C11903z(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f43637a = constraintLayout;
        this.f43638b = imageView;
        this.f43639c = textView;
        this.f43640d = textView2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C11903z m46069a(@NonNull View view) {
        int i10 = C9770f.f36749O;
        ImageView imageView = (ImageView) C10881b.m43000a(view, i10);
        if (imageView != null) {
            i10 = C9770f.f36773f0;
            TextView textView = (TextView) C10881b.m43000a(view, i10);
            if (textView != null) {
                i10 = C9770f.f36738I0;
                TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                if (textView2 != null) {
                    return new C11903z((ConstraintLayout) view, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C11903z m46070c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C9771g.f36814A, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m46069a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f43637a;
    }
}
