package p018ap;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.withpersona.sdk2.inquiry.shared.p054ui.ClickableConstraintLayout;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;
import p509vo.C12212n3;
import p509vo.C12217o3;

/* JADX INFO: renamed from: ap.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C0882f implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ClickableConstraintLayout f4123a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final ImageView f4124b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final ImageView f4125c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final ConstraintLayout f4126d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final TextView f4127e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final ClickableConstraintLayout f4128f;

    public C0882f(@NonNull ClickableConstraintLayout clickableConstraintLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ClickableConstraintLayout clickableConstraintLayout2) {
        this.f4123a = clickableConstraintLayout;
        this.f4124b = imageView;
        this.f4125c = imageView2;
        this.f4126d = constraintLayout;
        this.f4127e = textView;
        this.f4128f = clickableConstraintLayout2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C0882f m5333a(@NonNull View view) {
        int i10 = C12212n3.f44835q;
        ImageView imageView = (ImageView) C10881b.m43000a(view, i10);
        if (imageView != null) {
            i10 = C12212n3.f44787N;
            ImageView imageView2 = (ImageView) C10881b.m43000a(view, i10);
            if (imageView2 != null) {
                i10 = C12212n3.f44789O;
                ConstraintLayout constraintLayout = (ConstraintLayout) C10881b.m43000a(view, i10);
                if (constraintLayout != null) {
                    i10 = C12212n3.f44804a0;
                    TextView textView = (TextView) C10881b.m43000a(view, i10);
                    if (textView != null) {
                        ClickableConstraintLayout clickableConstraintLayout = (ClickableConstraintLayout) view;
                        return new C0882f(clickableConstraintLayout, imageView, imageView2, constraintLayout, textView, clickableConstraintLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C0882f m5334c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C12217o3.f44890f, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m5333a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ClickableConstraintLayout getRoot() {
        return this.f4123a;
    }
}
