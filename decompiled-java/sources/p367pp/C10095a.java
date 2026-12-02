package p367pp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaMaterialButton;
import np.C8941g0;
import np.C8943h0;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: pp.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C10095a implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f37908a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final ConstraintLayout f37909b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final PersonaMaterialButton f37910c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final TextView f37911d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final TextView f37912e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final PersonaMaterialButton f37913f;

    public C10095a(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull PersonaMaterialButton personaMaterialButton, @NonNull TextView textView, @NonNull TextView textView2, @NonNull PersonaMaterialButton personaMaterialButton2) {
        this.f37908a = constraintLayout;
        this.f37909b = constraintLayout2;
        this.f37910c = personaMaterialButton;
        this.f37911d = textView;
        this.f37912e = textView2;
        this.f37913f = personaMaterialButton2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C10095a m40276a(@NonNull View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = C8941g0.f34099b;
        PersonaMaterialButton personaMaterialButton = (PersonaMaterialButton) C10881b.m43000a(view, i10);
        if (personaMaterialButton != null) {
            i10 = C8941g0.f34104g;
            TextView textView = (TextView) C10881b.m43000a(view, i10);
            if (textView != null) {
                i10 = C8941g0.f34105h;
                TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                if (textView2 != null) {
                    i10 = C8941g0.f34109l;
                    PersonaMaterialButton personaMaterialButton2 = (PersonaMaterialButton) C10881b.m43000a(view, i10);
                    if (personaMaterialButton2 != null) {
                        return new C10095a(constraintLayout, constraintLayout, personaMaterialButton, textView, textView2, personaMaterialButton2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C10095a m40277c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C8943h0.f34115a, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m40276a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f37908a;
    }
}
