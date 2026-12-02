package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.d */
/* JADX INFO: loaded from: classes.dex */
public class C0226d extends BaseAdapter {

    /* JADX INFO: renamed from: a */
    public C0227e f916a;

    /* JADX INFO: renamed from: b */
    public int f917b = -1;

    /* JADX INFO: renamed from: c */
    public boolean f918c;

    /* JADX INFO: renamed from: d */
    public final boolean f919d;

    /* JADX INFO: renamed from: e */
    public final LayoutInflater f920e;

    /* JADX INFO: renamed from: f */
    public final int f921f;

    public C0226d(C0227e c0227e, LayoutInflater layoutInflater, boolean z10, int i10) {
        this.f919d = z10;
        this.f920e = layoutInflater;
        this.f916a = c0227e;
        this.f921f = i10;
        m862a();
    }

    /* JADX INFO: renamed from: a */
    public void m862a() {
        C0229g c0229gM918v = this.f916a.m918v();
        if (c0229gM918v != null) {
            ArrayList<C0229g> arrayListM922z = this.f916a.m922z();
            int size = arrayListM922z.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (arrayListM922z.get(i10) == c0229gM918v) {
                    this.f917b = i10;
                    return;
                }
            }
        }
        this.f917b = -1;
    }

    /* JADX INFO: renamed from: b */
    public C0227e m863b() {
        return this.f916a;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C0229g getItem(int i10) {
        ArrayList<C0229g> arrayListM922z = this.f919d ? this.f916a.m922z() : this.f916a.m871E();
        int i11 = this.f917b;
        if (i11 >= 0 && i10 >= i11) {
            i10++;
        }
        return arrayListM922z.get(i10);
    }

    /* JADX INFO: renamed from: d */
    public void m865d(boolean z10) {
        this.f918c = z10;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<C0229g> arrayListM922z = this.f919d ? this.f916a.m922z() : this.f916a.m871E();
        return this.f917b < 0 ? arrayListM922z.size() : arrayListM922z.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f920e.inflate(this.f921f, viewGroup, false);
        }
        int groupId = getItem(i10).getGroupId();
        int i11 = i10 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f916a.mo873G() && groupId != (i11 >= 0 ? getItem(i11).getGroupId() : groupId));
        InterfaceC0232j.a aVar = (InterfaceC0232j.a) view;
        if (this.f918c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.mo804c(getItem(i10), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        m862a();
        super.notifyDataSetChanged();
    }
}
