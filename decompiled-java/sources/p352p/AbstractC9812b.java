package p352p;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import p406r2.InterfaceMenuItemC10582b;
import p406r2.InterfaceSubMenuC10583c;
import p519w1.C12405j;

/* JADX INFO: renamed from: p.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9812b {

    /* JADX INFO: renamed from: a */
    public final Context f36945a;

    /* JADX INFO: renamed from: b */
    public C12405j<InterfaceMenuItemC10582b, MenuItem> f36946b;

    /* JADX INFO: renamed from: c */
    public C12405j<InterfaceSubMenuC10583c, SubMenu> f36947c;

    public AbstractC9812b(Context context) {
        this.f36945a = context;
    }

    /* JADX INFO: renamed from: c */
    public final MenuItem m39216c(MenuItem menuItem) {
        if (!(menuItem instanceof InterfaceMenuItemC10582b)) {
            return menuItem;
        }
        InterfaceMenuItemC10582b interfaceMenuItemC10582b = (InterfaceMenuItemC10582b) menuItem;
        if (this.f36946b == null) {
            this.f36946b = new C12405j<>();
        }
        MenuItem menuItem2 = this.f36946b.get(interfaceMenuItemC10582b);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemC9813c menuItemC9813c = new MenuItemC9813c(this.f36945a, interfaceMenuItemC10582b);
        this.f36946b.put(interfaceMenuItemC10582b, menuItemC9813c);
        return menuItemC9813c;
    }

    /* JADX INFO: renamed from: d */
    public final SubMenu m39217d(SubMenu subMenu) {
        if (!(subMenu instanceof InterfaceSubMenuC10583c)) {
            return subMenu;
        }
        InterfaceSubMenuC10583c interfaceSubMenuC10583c = (InterfaceSubMenuC10583c) subMenu;
        if (this.f36947c == null) {
            this.f36947c = new C12405j<>();
        }
        SubMenu subMenu2 = this.f36947c.get(interfaceSubMenuC10583c);
        if (subMenu2 != null) {
            return subMenu2;
        }
        SubMenuC9817g subMenuC9817g = new SubMenuC9817g(this.f36945a, interfaceSubMenuC10583c);
        this.f36947c.put(interfaceSubMenuC10583c, subMenuC9817g);
        return subMenuC9817g;
    }

    /* JADX INFO: renamed from: e */
    public final void m39218e() {
        C12405j<InterfaceMenuItemC10582b, MenuItem> c12405j = this.f36946b;
        if (c12405j != null) {
            c12405j.clear();
        }
        C12405j<InterfaceSubMenuC10583c, SubMenu> c12405j2 = this.f36947c;
        if (c12405j2 != null) {
            c12405j2.clear();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m39219f(int i10) {
        if (this.f36946b == null) {
            return;
        }
        int i11 = 0;
        while (i11 < this.f36946b.getSize()) {
            if (this.f36946b.m47904f(i11).getGroupId() == i10) {
                this.f36946b.m47906h(i11);
                i11--;
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m39220g(int i10) {
        if (this.f36946b == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f36946b.getSize(); i11++) {
            if (this.f36946b.m47904f(i11).getItemId() == i10) {
                this.f36946b.m47906h(i11);
                return;
            }
        }
    }
}
