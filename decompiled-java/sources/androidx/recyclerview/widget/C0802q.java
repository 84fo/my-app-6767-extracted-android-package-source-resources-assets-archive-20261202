package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.q */
/* JADX INFO: loaded from: classes.dex */
public class C0802q {
    /* JADX INFO: renamed from: a */
    public static int m4781a(RecyclerView.C0752c0 c0752c0, AbstractC0799n abstractC0799n, View view, View view2, RecyclerView.AbstractC0770q abstractC0770q, boolean z10) {
        if (abstractC0770q.m4317O() == 0 || c0752c0.m4135b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return Math.abs(abstractC0770q.m4356l0(view) - abstractC0770q.m4356l0(view2)) + 1;
        }
        return Math.min(abstractC0799n.mo4760n(), abstractC0799n.mo4750d(view2) - abstractC0799n.mo4753g(view));
    }

    /* JADX INFO: renamed from: b */
    public static int m4782b(RecyclerView.C0752c0 c0752c0, AbstractC0799n abstractC0799n, View view, View view2, RecyclerView.AbstractC0770q abstractC0770q, boolean z10, boolean z11) {
        if (abstractC0770q.m4317O() == 0 || c0752c0.m4135b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z11 ? Math.max(0, (c0752c0.m4135b() - Math.max(abstractC0770q.m4356l0(view), abstractC0770q.m4356l0(view2))) - 1) : Math.max(0, Math.min(abstractC0770q.m4356l0(view), abstractC0770q.m4356l0(view2)));
        if (z10) {
            return Math.round((iMax * (Math.abs(abstractC0799n.mo4750d(view2) - abstractC0799n.mo4753g(view)) / (Math.abs(abstractC0770q.m4356l0(view) - abstractC0770q.m4356l0(view2)) + 1))) + (abstractC0799n.mo4759m() - abstractC0799n.mo4753g(view)));
        }
        return iMax;
    }

    /* JADX INFO: renamed from: c */
    public static int m4783c(RecyclerView.C0752c0 c0752c0, AbstractC0799n abstractC0799n, View view, View view2, RecyclerView.AbstractC0770q abstractC0770q, boolean z10) {
        if (abstractC0770q.m4317O() == 0 || c0752c0.m4135b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return c0752c0.m4135b();
        }
        return (int) (((abstractC0799n.mo4750d(view2) - abstractC0799n.mo4753g(view)) / (Math.abs(abstractC0770q.m4356l0(view) - abstractC0770q.m4356l0(view2)) + 1)) * c0752c0.m4135b());
    }
}
