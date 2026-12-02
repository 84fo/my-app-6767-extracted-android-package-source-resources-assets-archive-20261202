package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.core.view.x */
/* JADX INFO: loaded from: classes.dex */
public class C0417x {

    /* JADX INFO: renamed from: a */
    public int f2184a;

    /* JADX INFO: renamed from: b */
    public int f2185b;

    public C0417x(ViewGroup viewGroup) {
    }

    /* JADX INFO: renamed from: a */
    public int m2462a() {
        return this.f2184a | this.f2185b;
    }

    /* JADX INFO: renamed from: b */
    public void m2463b(View view, View view2, int i10) {
        m2464c(view, view2, i10, 0);
    }

    /* JADX INFO: renamed from: c */
    public void m2464c(View view, View view2, int i10, int i11) {
        if (i11 == 1) {
            this.f2185b = i10;
        } else {
            this.f2184a = i10;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m2465d(View view) {
        m2466e(view, 0);
    }

    /* JADX INFO: renamed from: e */
    public void m2466e(View view, int i10) {
        if (i10 == 1) {
            this.f2185b = 0;
        } else {
            this.f2184a = 0;
        }
    }
}
