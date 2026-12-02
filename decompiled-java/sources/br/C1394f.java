package br;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;
import p571xq.C12951t;
import p571xq.C12952u;

/* JADX INFO: renamed from: br.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C1394f implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final View f5901a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final ProgressBar f5902b;

    public C1394f(@NonNull View view, @NonNull ProgressBar progressBar) {
        this.f5901a = view;
        this.f5902b = progressBar;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C1394f m7619a(@NonNull View view) {
        int i10 = C12951t.f47533v;
        ProgressBar progressBar = (ProgressBar) C10881b.m43000a(view, i10);
        if (progressBar != null) {
            return new C1394f(view, progressBar);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static C1394f m7620b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(C12952u.f47543f, viewGroup);
        return m7619a(viewGroup);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    public View getRoot() {
        return this.f5901a;
    }
}
