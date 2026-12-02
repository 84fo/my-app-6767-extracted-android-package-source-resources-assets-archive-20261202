package p352p;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import p406r2.InterfaceSubMenuC10583c;

/* JADX INFO: renamed from: p.g */
/* JADX INFO: loaded from: classes.dex */
public class SubMenuC9817g extends MenuC9815e implements SubMenu {

    /* JADX INFO: renamed from: e */
    public final InterfaceSubMenuC10583c f36960e;

    public SubMenuC9817g(Context context, InterfaceSubMenuC10583c interfaceSubMenuC10583c) {
        super(context, interfaceSubMenuC10583c);
        this.f36960e = interfaceSubMenuC10583c;
    }

    @Override // android.view.SubMenu
    public void clearHeader() {
        this.f36960e.clearHeader();
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return m39216c(this.f36960e.getItem());
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i10) {
        this.f36960e.setHeaderIcon(i10);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i10) {
        this.f36960e.setHeaderTitle(i10);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        this.f36960e.setHeaderView(view);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i10) {
        this.f36960e.setIcon(i10);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        this.f36960e.setHeaderIcon(drawable);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        this.f36960e.setHeaderTitle(charSequence);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f36960e.setIcon(drawable);
        return this;
    }
}
