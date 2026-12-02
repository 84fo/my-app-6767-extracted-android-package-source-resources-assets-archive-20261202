package fj;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.widget.SearchView;
import bh.C1267f2;
import bh.C1288m0;
import bh.C1291n0;
import bh.C1297p0;
import bh.C1303r0;
import bh.C1312u0;
import cm.EnumC1675a;
import com.roblox.client.components.RobloxToolbar;
import lk.InterfaceC7598c;
import p121f4.ComponentCallbacksC4919q;
import p183i.C6371f;
import p309nh.C8720e;
import p309nh.C8723h;
import p340ok.C9721q;
import p340ok.C9724t;

/* JADX INFO: renamed from: fj.f */
/* JADX INFO: loaded from: classes2.dex */
public class C5226f {

    /* JADX INFO: renamed from: a */
    public ComponentCallbacksC4919q f20739a;

    /* JADX INFO: renamed from: b */
    public MenuItem f20740b;

    /* JADX INFO: renamed from: c */
    public Menu f20741c;

    /* JADX INFO: renamed from: d */
    public RobloxToolbar f20742d;

    /* JADX INFO: renamed from: e */
    public e f20743e;

    /* JADX INFO: renamed from: fj.f$a */
    public class a implements MenuItem.OnActionExpandListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SearchView f20744a;

        /* JADX INFO: renamed from: fj.f$a$a, reason: collision with other inner class name */
        public class RunnableC14081a implements Runnable {
            public RunnableC14081a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C8723h.m35749b(C5226f.this.f20742d, C5226f.this.m24269i());
            }
        }

        public a(SearchView searchView) {
            this.f20744a = searchView;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            C5226f c5226f = C5226f.this;
            c5226f.m24273m(c5226f.f20741c, C5226f.this.f20740b, true);
            C5226f c5226f2 = C5226f.this;
            c5226f2.m24272l(c5226f2.f20743e.mo24282d(), "searchClose");
            return true;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            if (C5226f.this.f20742d != null) {
                this.f20744a.post(new RunnableC14081a());
            }
            C5226f c5226f = C5226f.this;
            c5226f.m24273m(c5226f.f20741c, C5226f.this.f20740b, false);
            C5226f c5226f2 = C5226f.this;
            c5226f2.m24272l(c5226f2.f20743e.mo24282d(), "searchOpen");
            return true;
        }
    }

    /* JADX INFO: renamed from: fj.f$b */
    public class b implements SearchView.InterfaceC0269m {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SearchView f20747a;

        public b(SearchView searchView) {
            this.f20747a = searchView;
        }

        @Override // androidx.appcompat.widget.SearchView.InterfaceC0269m
        /* JADX INFO: renamed from: a */
        public boolean mo1102a(String str) {
            return C5226f.this.f20743e.mo24279a(str);
        }

        @Override // androidx.appcompat.widget.SearchView.InterfaceC0269m
        /* JADX INFO: renamed from: b */
        public boolean mo1103b(String str) {
            return C5226f.this.f20743e.mo24280b(this.f20747a, str);
        }
    }

    /* JADX INFO: renamed from: fj.f$c */
    public class c implements View.OnFocusChangeListener {
        public c() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            C9721q.m38948h("SearchMenuOption", "... onFocusChange: hasFocus = " + z10);
            if (z10) {
                return;
            }
            if (C5226f.this.f20739a != null) {
                C1267f2.m6848h(C5226f.this.f20739a.m23516p());
            }
            C5226f.this.f20740b.collapseActionView();
        }
    }

    /* JADX INFO: renamed from: fj.f$d */
    public static /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20750a;

        static {
            int[] iArr = new int[EnumC1675a.values().length];
            f20750a = iArr;
            try {
                iArr[EnumC1675a.LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20750a[EnumC1675a.CLASSIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20750a[EnumC1675a.DARK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: fj.f$e */
    public interface e extends InterfaceC7598c {
        /* JADX INFO: renamed from: a */
        boolean mo24279a(String str);

        /* JADX INFO: renamed from: b */
        boolean mo24280b(SearchView searchView, String str);

        /* JADX INFO: renamed from: c */
        String mo24281c();

        /* JADX INFO: renamed from: d */
        int mo24282d();
    }

    public C5226f(ComponentCallbacksC4919q componentCallbacksC4919q) {
        this.f20739a = componentCallbacksC4919q;
    }

    /* JADX INFO: renamed from: i */
    public final int m24269i() {
        int i10 = d.f20750a[this.f20743e.getTheme().ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? C1288m0.f5225o : C1288m0.f5224n;
        }
        return C1288m0.f5226p;
    }

    /* JADX INFO: renamed from: j */
    public final int m24270j() {
        int i10 = d.f20750a[this.f20743e.getTheme().ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? C1288m0.f5209A : C1288m0.f5236z;
        }
        return C1288m0.f5210B;
    }

    /* JADX INFO: renamed from: k */
    public MenuItem m24271k(Menu menu, MenuInflater menuInflater) {
        menuInflater.inflate(C1297p0.f5360c, menu);
        MenuItem menuItemFindItem = menu.findItem(C1291n0.f5269c);
        this.f20740b = menuItemFindItem;
        menuItemFindItem.setIcon(this.f20739a.m23471S().getDrawable(m24270j()));
        m24277q();
        return this.f20740b;
    }

    /* JADX INFO: renamed from: l */
    public final void m24272l(int i10, String str) {
        C9721q.m38948h("SearchMenuOption", "reportEvents: searchType = " + i10 + ", buttonEvent = " + str);
        if (i10 == 1) {
            C1312u0.m6892e("nativeMain", str, "users");
            return;
        }
        if (i10 == 2) {
            C1312u0.m6892e("nativeMain", str, "games");
        } else if (i10 == 3) {
            C1312u0.m6892e("nativeMain", str, "catalog");
        } else {
            if (i10 != 4) {
                return;
            }
            C1312u0.m6891d("nativeMain|friends", str);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m24273m(Menu menu, MenuItem menuItem, boolean z10) {
        if (menu != null) {
            for (int i10 = 0; i10 < menu.size(); i10++) {
                MenuItem item = menu.getItem(i10);
                if (item != menuItem) {
                    item.setVisible(z10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public void m24274n(Menu menu) {
        this.f20741c = menu;
    }

    /* JADX INFO: renamed from: o */
    public void m24275o(e eVar) {
        this.f20743e = eVar;
    }

    /* JADX INFO: renamed from: p */
    public void m24276p(RobloxToolbar robloxToolbar) {
        this.f20742d = robloxToolbar;
    }

    /* JADX INFO: renamed from: q */
    public final void m24277q() {
        SearchView searchView = (SearchView) this.f20740b.getActionView();
        this.f20740b.setOnActionExpandListener(new a(searchView));
        EditText editText = (EditText) searchView.findViewById(C6371f.f24360I);
        editText.setTextColor(-16777216);
        editText.setHintTextColor(-7829368);
        C8720e.m35731d(editText, editText.getContext(), "SourceSansPro-Regular.ttf");
        searchView.findViewById(C6371f.f24359H).setBackgroundResource(C1288m0.f5223m);
        searchView.setQueryHint(searchView.getContext().getString(C1303r0.f5408M1));
        searchView.setOnQueryTextListener(new b(searchView));
        editText.setOnFocusChangeListener(new c());
    }

    /* JADX INFO: renamed from: r */
    public void m24278r() {
        ((SearchView) this.f20740b.getActionView()).setQueryHint(this.f20743e.mo24281c());
        boolean z10 = (C9724t.m38980k() && this.f20743e.mo24282d() == 2) ? false : true;
        this.f20740b.setVisible(z10);
        this.f20740b.setEnabled(z10);
    }
}
