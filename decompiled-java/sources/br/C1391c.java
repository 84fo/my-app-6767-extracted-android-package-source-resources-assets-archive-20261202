package br;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;
import p571xq.C12951t;
import p571xq.C12952u;

/* JADX INFO: renamed from: br.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C1391c implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final View f5881a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final ImageView f5882b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final ImageView f5883c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final ImageView f5884d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final TextView f5885e;

    public C1391c(@NonNull View view, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull TextView textView) {
        this.f5881a = view;
        this.f5882b = imageView;
        this.f5883c = imageView2;
        this.f5884d = imageView3;
        this.f5885e = textView;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C1391c m7611a(@NonNull View view) {
        int i10 = C12951t.f47524m;
        ImageView imageView = (ImageView) C10881b.m43000a(view, i10);
        if (imageView != null) {
            i10 = C12951t.f47525n;
            ImageView imageView2 = (ImageView) C10881b.m43000a(view, i10);
            if (imageView2 != null) {
                i10 = C12951t.f47526o;
                ImageView imageView3 = (ImageView) C10881b.m43000a(view, i10);
                if (imageView3 != null) {
                    i10 = C12951t.f47527p;
                    TextView textView = (TextView) C10881b.m43000a(view, i10);
                    if (textView != null) {
                        return new C1391c(view, imageView, imageView2, imageView3, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static C1391c m7612b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(C12952u.f47540c, viewGroup);
        return m7611a(viewGroup);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    public View getRoot() {
        return this.f5881a;
    }
}
