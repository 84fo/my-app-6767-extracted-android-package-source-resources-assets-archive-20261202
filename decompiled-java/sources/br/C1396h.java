package br;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import p438s5.InterfaceC10880a;
import p571xq.C12952u;

/* JADX INFO: renamed from: br.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C1396h implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ImageView f5905a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final ImageView f5906b;

    public C1396h(@NonNull ImageView imageView, @NonNull ImageView imageView2) {
        this.f5905a = imageView;
        this.f5906b = imageView2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C1396h m7625a(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ImageView imageView = (ImageView) view;
        return new C1396h(imageView, imageView);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C1396h m7626c(@NonNull LayoutInflater layoutInflater) {
        return m7627d(layoutInflater, null, false);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C1396h m7627d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C12952u.f47545h, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m7625a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ImageView getRoot() {
        return this.f5905a;
    }
}
