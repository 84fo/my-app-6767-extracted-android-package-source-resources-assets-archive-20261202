package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.k */
/* JADX INFO: loaded from: classes.dex */
public class C0796k {

    /* JADX INFO: renamed from: b */
    public int f3643b;

    /* JADX INFO: renamed from: c */
    public int f3644c;

    /* JADX INFO: renamed from: d */
    public int f3645d;

    /* JADX INFO: renamed from: e */
    public int f3646e;

    /* JADX INFO: renamed from: h */
    public boolean f3649h;

    /* JADX INFO: renamed from: i */
    public boolean f3650i;

    /* JADX INFO: renamed from: a */
    public boolean f3642a = true;

    /* JADX INFO: renamed from: f */
    public int f3647f = 0;

    /* JADX INFO: renamed from: g */
    public int f3648g = 0;

    /* JADX INFO: renamed from: a */
    public boolean m4728a(RecyclerView.C0752c0 c0752c0) {
        int i10 = this.f3644c;
        return i10 >= 0 && i10 < c0752c0.m4135b();
    }

    /* JADX INFO: renamed from: b */
    public View m4729b(RecyclerView.C0777x c0777x) {
        View viewM4450o = c0777x.m4450o(this.f3644c);
        this.f3644c += this.f3645d;
        return viewM4450o;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f3643b + ", mCurrentPosition=" + this.f3644c + ", mItemDirection=" + this.f3645d + ", mLayoutDirection=" + this.f3646e + ", mStartLine=" + this.f3647f + ", mEndLine=" + this.f3648g + '}';
    }
}
