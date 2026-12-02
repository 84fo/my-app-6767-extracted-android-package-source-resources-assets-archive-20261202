package gq;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import p137fq.C5343a2;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: gq.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C5991a implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final View f23211a;

    public C5991a(@NonNull View view) {
        this.f23211a = view;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C5991a m26316a(@NonNull View view) {
        if (view != null) {
            return new C5991a(view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static C5991a m26317b(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C5343a2.f21038a, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m26316a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    public View getRoot() {
        return this.f23211a;
    }
}
