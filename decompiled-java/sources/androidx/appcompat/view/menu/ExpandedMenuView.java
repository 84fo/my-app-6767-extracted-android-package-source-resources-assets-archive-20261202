package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import p371q.C10154b1;

/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements C0227e.b, InterfaceC0232j, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: c */
    public static final int[] f838c = {R.attr.background, R.attr.divider};

    /* JADX INFO: renamed from: a */
    public C0227e f839a;

    /* JADX INFO: renamed from: b */
    public int f840b;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0232j
    /* JADX INFO: renamed from: a */
    public void mo812a(C0227e c0227e) {
        this.f839a = c0227e;
    }

    @Override // androidx.appcompat.view.menu.C0227e.b
    /* JADX INFO: renamed from: b */
    public boolean mo813b(C0229g c0229g) {
        return this.f839a.m879M(c0229g, 0);
    }

    public int getWindowAnimations() {
        return this.f840b;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        mo813b((C0229g) getAdapter().getItem(i10));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        C10154b1 c10154b1M40545v = C10154b1.m40545v(context, attributeSet, f838c, i10, 0);
        if (c10154b1M40545v.m40564s(0)) {
            setBackgroundDrawable(c10154b1M40545v.m40552g(0));
        }
        if (c10154b1M40545v.m40564s(1)) {
            setDivider(c10154b1M40545v.m40552g(1));
        }
        c10154b1M40545v.m40566x();
    }
}
