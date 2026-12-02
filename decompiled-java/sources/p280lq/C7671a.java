package p280lq;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.materialswitch.MaterialSwitch;
import p253kq.C7332a;
import p253kq.C7333b;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: lq.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C7671a implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f29234a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final MaterialSwitch f29235b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final MaterialToolbar f29236c;

    public C7671a(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialSwitch materialSwitch, @NonNull MaterialToolbar materialToolbar) {
        this.f29234a = constraintLayout;
        this.f29235b = materialSwitch;
        this.f29236c = materialToolbar;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C7671a m31726a(@NonNull View view) {
        int i10 = C7332a.f28352c;
        MaterialSwitch materialSwitch = (MaterialSwitch) C10881b.m43000a(view, i10);
        if (materialSwitch != null) {
            i10 = C7332a.f28353d;
            MaterialToolbar materialToolbar = (MaterialToolbar) C10881b.m43000a(view, i10);
            if (materialToolbar != null) {
                return new C7671a((ConstraintLayout) view, materialSwitch, materialToolbar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C7671a m31727c(@NonNull LayoutInflater layoutInflater) {
        return m31728d(layoutInflater, null, false);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C7671a m31728d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C7333b.f28354a, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m31726a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f29234a;
    }
}
