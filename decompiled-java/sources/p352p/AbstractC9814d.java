package p352p;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.C0226d;
import androidx.appcompat.view.menu.C0227e;
import androidx.appcompat.view.menu.C0229g;
import androidx.appcompat.view.menu.InterfaceC0231i;

/* JADX INFO: renamed from: p.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9814d implements InterfaceC9816f, InterfaceC0231i, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public Rect f36958a;

    /* JADX INFO: renamed from: m */
    public static int m39224m(ListAdapter listAdapter, ViewGroup viewGroup, Context context, int i10) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        int i11 = 0;
        int i12 = 0;
        View view = null;
        for (int i13 = 0; i13 < count; i13++) {
            int itemViewType = listAdapter.getItemViewType(i13);
            if (itemViewType != i12) {
                view = null;
                i12 = itemViewType;
            }
            if (viewGroup == null) {
                viewGroup = new FrameLayout(context);
            }
            view = listAdapter.getView(i13, view, viewGroup);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i10) {
                return i10;
            }
            if (measuredWidth > i11) {
                i11 = measuredWidth;
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m39225w(C0227e c0227e) {
        int size = c0227e.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = c0227e.getItem(i10);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: x */
    public static C0226d m39226x(ListAdapter listAdapter) {
        return listAdapter instanceof HeaderViewListAdapter ? (C0226d) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (C0226d) listAdapter;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: c */
    public boolean mo821c(C0227e c0227e, C0229g c0229g) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: h */
    public boolean mo825h(C0227e c0227e, C0229g c0229g) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: i */
    public void mo826i(@NonNull Context context, C0227e c0227e) {
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo843j(C0227e c0227e);

    /* JADX INFO: renamed from: k */
    public boolean mo844k() {
        return true;
    }

    /* JADX INFO: renamed from: l */
    public Rect m39227l() {
        return this.f36958a;
    }

    /* JADX INFO: renamed from: n */
    public abstract void mo845n(View view);

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        m39226x(listAdapter).f916a.m880N((MenuItem) listAdapter.getItem(i10), this, mo844k() ? 0 : 4);
    }

    /* JADX INFO: renamed from: p */
    public void m39228p(Rect rect) {
        this.f36958a = rect;
    }

    /* JADX INFO: renamed from: q */
    public abstract void mo847q(boolean z10);

    /* JADX INFO: renamed from: r */
    public abstract void mo848r(int i10);

    /* JADX INFO: renamed from: s */
    public abstract void mo849s(int i10);

    /* JADX INFO: renamed from: t */
    public abstract void mo850t(PopupWindow.OnDismissListener onDismissListener);

    /* JADX INFO: renamed from: u */
    public abstract void mo851u(boolean z10);

    /* JADX INFO: renamed from: v */
    public abstract void mo852v(int i10);
}
