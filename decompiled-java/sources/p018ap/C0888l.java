package p018ap;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;
import p509vo.C12212n3;
import p509vo.C12217o3;

/* JADX INFO: renamed from: ap.l */
/* JADX INFO: loaded from: classes3.dex */
public final class C0888l implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final LinearLayout f4191a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final ImageView f4192b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final ConstraintLayout f4193c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final TextView f4194d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final TextView f4195e;

    public C0888l(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f4191a = linearLayout;
        this.f4192b = imageView;
        this.f4193c = constraintLayout;
        this.f4194d = textView;
        this.f4195e = textView2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C0888l m5351a(@NonNull View view) {
        int i10 = C12212n3.f44787N;
        ImageView imageView = (ImageView) C10881b.m43000a(view, i10);
        if (imageView != null) {
            i10 = C12212n3.f44789O;
            ConstraintLayout constraintLayout = (ConstraintLayout) C10881b.m43000a(view, i10);
            if (constraintLayout != null) {
                i10 = C12212n3.f44772F0;
                TextView textView = (TextView) C10881b.m43000a(view, i10);
                if (textView != null) {
                    i10 = C12212n3.f44784L0;
                    TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                    if (textView2 != null) {
                        return new C0888l((LinearLayout) view, imageView, constraintLayout, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C0888l m5352c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C12217o3.f44897m, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m5351a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f4191a;
    }
}
