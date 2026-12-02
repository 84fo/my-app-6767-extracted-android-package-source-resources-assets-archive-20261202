package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import java.util.ArrayList;
import p183i.C6372g;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.c */
/* JADX INFO: loaded from: classes.dex */
public class C0225c implements InterfaceC0231i, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public Context f905a;

    /* JADX INFO: renamed from: b */
    public LayoutInflater f906b;

    /* JADX INFO: renamed from: c */
    public C0227e f907c;

    /* JADX INFO: renamed from: d */
    public ExpandedMenuView f908d;

    /* JADX INFO: renamed from: e */
    public int f909e;

    /* JADX INFO: renamed from: f */
    public int f910f;

    /* JADX INFO: renamed from: g */
    public int f911g;

    /* JADX INFO: renamed from: h */
    public InterfaceC0231i.a f912h;

    /* JADX INFO: renamed from: i */
    public a f913i;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.c$a */
    public class a extends BaseAdapter {

        /* JADX INFO: renamed from: a */
        public int f914a = -1;

        public a() {
            m860a();
        }

        /* JADX INFO: renamed from: a */
        public void m860a() {
            C0229g c0229gM918v = C0225c.this.f907c.m918v();
            if (c0229gM918v != null) {
                ArrayList<C0229g> arrayListM922z = C0225c.this.f907c.m922z();
                int size = arrayListM922z.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (arrayListM922z.get(i10) == c0229gM918v) {
                        this.f914a = i10;
                        return;
                    }
                }
            }
            this.f914a = -1;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0229g getItem(int i10) {
            ArrayList<C0229g> arrayListM922z = C0225c.this.f907c.m922z();
            int i11 = i10 + C0225c.this.f909e;
            int i12 = this.f914a;
            if (i12 >= 0 && i11 >= i12) {
                i11++;
            }
            return arrayListM922z.get(i11);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = C0225c.this.f907c.m922z().size() - C0225c.this.f909e;
            return this.f914a < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                C0225c c0225c = C0225c.this;
                view = c0225c.f906b.inflate(c0225c.f911g, viewGroup, false);
            }
            ((InterfaceC0232j.a) view).mo804c(getItem(i10), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            m860a();
            super.notifyDataSetChanged();
        }
    }

    public C0225c(Context context, int i10) {
        this(i10, 0);
        this.f905a = context;
        this.f906b = LayoutInflater.from(context);
    }

    /* JADX INFO: renamed from: a */
    public ListAdapter m858a() {
        if (this.f913i == null) {
            this.f913i = new a();
        }
        return this.f913i;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: b */
    public void mo820b(C0227e c0227e, boolean z10) {
        InterfaceC0231i.a aVar = this.f912h;
        if (aVar != null) {
            aVar.mo926b(c0227e, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: c */
    public boolean mo821c(C0227e c0227e, C0229g c0229g) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: d */
    public void mo822d(InterfaceC0231i.a aVar) {
        this.f912h = aVar;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: e */
    public boolean mo823e(SubMenuC0234l subMenuC0234l) {
        if (!subMenuC0234l.hasVisibleItems()) {
            return false;
        }
        new DialogInterfaceOnKeyListenerC0228f(subMenuC0234l).m928d(null);
        InterfaceC0231i.a aVar = this.f912h;
        if (aVar == null) {
            return true;
        }
        aVar.mo927c(subMenuC0234l);
        return true;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: f */
    public void mo824f(boolean z10) {
        a aVar = this.f913i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: g */
    public boolean mo842g() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: h */
    public boolean mo825h(C0227e c0227e, C0229g c0229g) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: i */
    public void mo826i(Context context, C0227e c0227e) {
        if (this.f910f != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f910f);
            this.f905a = contextThemeWrapper;
            this.f906b = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f905a != null) {
            this.f905a = context;
            if (this.f906b == null) {
                this.f906b = LayoutInflater.from(context);
            }
        }
        this.f907c = c0227e;
        a aVar = this.f913i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: j */
    public InterfaceC0232j m859j(ViewGroup viewGroup) {
        if (this.f908d == null) {
            this.f908d = (ExpandedMenuView) this.f906b.inflate(C6372g.f24407i, viewGroup, false);
            if (this.f913i == null) {
                this.f913i = new a();
            }
            this.f908d.setAdapter((ListAdapter) this.f913i);
            this.f908d.setOnItemClickListener(this);
        }
        return this.f908d;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        this.f907c.m880N(this.f913i.getItem(i10), this, 0);
    }

    public C0225c(int i10, int i11) {
        this.f911g = i10;
        this.f910f = i11;
    }
}
