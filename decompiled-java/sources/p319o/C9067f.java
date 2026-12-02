package p319o;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.util.ArrayList;
import p352p.MenuC9815e;
import p352p.MenuItemC9813c;
import p406r2.InterfaceMenuC10581a;
import p406r2.InterfaceMenuItemC10582b;
import p519w1.C12405j;

/* JADX INFO: renamed from: o.f */
/* JADX INFO: loaded from: classes.dex */
public class C9067f extends ActionMode {

    /* JADX INFO: renamed from: a */
    public final Context f34493a;

    /* JADX INFO: renamed from: b */
    public final AbstractC9063b f34494b;

    /* JADX INFO: renamed from: o.f$a */
    public static class a implements AbstractC9063b.a {

        /* JADX INFO: renamed from: a */
        public final ActionMode.Callback f34495a;

        /* JADX INFO: renamed from: b */
        public final Context f34496b;

        /* JADX INFO: renamed from: c */
        public final ArrayList<C9067f> f34497c = new ArrayList<>();

        /* JADX INFO: renamed from: d */
        public final C12405j<Menu, Menu> f34498d = new C12405j<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f34496b = context;
            this.f34495a = callback;
        }

        @Override // p319o.AbstractC9063b.a
        /* JADX INFO: renamed from: a */
        public boolean mo28425a(AbstractC9063b abstractC9063b, Menu menu) {
            return this.f34495a.onCreateActionMode(m37060e(abstractC9063b), m37061f(menu));
        }

        @Override // p319o.AbstractC9063b.a
        /* JADX INFO: renamed from: b */
        public void mo28426b(AbstractC9063b abstractC9063b) {
            this.f34495a.onDestroyActionMode(m37060e(abstractC9063b));
        }

        @Override // p319o.AbstractC9063b.a
        /* JADX INFO: renamed from: c */
        public boolean mo28427c(AbstractC9063b abstractC9063b, MenuItem menuItem) {
            return this.f34495a.onActionItemClicked(m37060e(abstractC9063b), new MenuItemC9813c(this.f34496b, (InterfaceMenuItemC10582b) menuItem));
        }

        @Override // p319o.AbstractC9063b.a
        /* JADX INFO: renamed from: d */
        public boolean mo28428d(AbstractC9063b abstractC9063b, Menu menu) {
            return this.f34495a.onPrepareActionMode(m37060e(abstractC9063b), m37061f(menu));
        }

        /* JADX INFO: renamed from: e */
        public ActionMode m37060e(AbstractC9063b abstractC9063b) {
            int size = this.f34497c.size();
            for (int i10 = 0; i10 < size; i10++) {
                C9067f c9067f = this.f34497c.get(i10);
                if (c9067f != null && c9067f.f34494b == abstractC9063b) {
                    return c9067f;
                }
            }
            C9067f c9067f2 = new C9067f(this.f34496b, abstractC9063b);
            this.f34497c.add(c9067f2);
            return c9067f2;
        }

        /* JADX INFO: renamed from: f */
        public final Menu m37061f(Menu menu) {
            Menu menu2 = this.f34498d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            MenuC9815e menuC9815e = new MenuC9815e(this.f34496b, (InterfaceMenuC10581a) menu);
            this.f34498d.put(menu, menuC9815e);
            return menuC9815e;
        }
    }

    public C9067f(Context context, AbstractC9063b abstractC9063b) {
        this.f34493a = context;
        this.f34494b = abstractC9063b;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f34494b.mo28511c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f34494b.mo28512d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new MenuC9815e(this.f34493a, (InterfaceMenuC10581a) this.f34494b.mo28513e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f34494b.mo28514f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f34494b.mo28515g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f34494b.m37051h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f34494b.mo28516i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f34494b.m37052j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f34494b.mo28517k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f34494b.mo28518l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f34494b.mo28519m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f34494b.mo28521o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f34494b.m37053p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f34494b.mo28523r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z10) {
        this.f34494b.mo28524s(z10);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i10) {
        this.f34494b.mo28520n(i10);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i10) {
        this.f34494b.mo28522q(i10);
    }
}
