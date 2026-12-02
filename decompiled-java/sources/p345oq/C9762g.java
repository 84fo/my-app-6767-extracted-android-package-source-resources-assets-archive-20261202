package p345oq;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;
import mq.C8344x;
import mq.C8351y;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: oq.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C9762g implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f36696a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final ShapeableImageView f36697b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final TextView f36698c;

    public C9762g(@NonNull ConstraintLayout constraintLayout, @NonNull ShapeableImageView shapeableImageView, @NonNull TextView textView) {
        this.f36696a = constraintLayout;
        this.f36697b = shapeableImageView;
        this.f36698c = textView;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C9762g m39111a(@NonNull View view) {
        int i10 = C8344x.f31421z;
        ShapeableImageView shapeableImageView = (ShapeableImageView) C10881b.m43000a(view, i10);
        if (shapeableImageView != null) {
            i10 = C8344x.f31367E;
            TextView textView = (TextView) C10881b.m43000a(view, i10);
            if (textView != null) {
                return new C9762g((ConstraintLayout) view, shapeableImageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C9762g m39112c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C8351y.f31440g, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m39111a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f36696a;
    }
}
