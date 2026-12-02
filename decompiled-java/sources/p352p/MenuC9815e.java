package p352p;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import p406r2.InterfaceMenuC10581a;

/* JADX INFO: renamed from: p.e */
/* JADX INFO: loaded from: classes.dex */
public class MenuC9815e extends AbstractC9812b implements Menu {

    /* JADX INFO: renamed from: d */
    public final InterfaceMenuC10581a f36959d;

    public MenuC9815e(Context context, InterfaceMenuC10581a interfaceMenuC10581a) {
        super(context);
        if (interfaceMenuC10581a == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f36959d = interfaceMenuC10581a;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return m39216c(this.f36959d.add(charSequence));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i10, int i11, int i12, ComponentName componentName, Intent[] intentArr, Intent intent, int i13, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.f36959d.addIntentOptions(i10, i11, i12, componentName, intentArr, intent, i13, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i14 = 0; i14 < length; i14++) {
                menuItemArr[i14] = m39216c(menuItemArr2[i14]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return m39217d(this.f36959d.addSubMenu(charSequence));
    }

    @Override // android.view.Menu
    public void clear() {
        m39218e();
        this.f36959d.clear();
    }

    @Override // android.view.Menu
    public void close() {
        this.f36959d.close();
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i10) {
        return m39216c(this.f36959d.findItem(i10));
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i10) {
        return m39216c(this.f36959d.getItem(i10));
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        return this.f36959d.hasVisibleItems();
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i10, KeyEvent keyEvent) {
        return this.f36959d.isShortcutKey(i10, keyEvent);
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i10, int i11) {
        return this.f36959d.performIdentifierAction(i10, i11);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i10, KeyEvent keyEvent, int i11) {
        return this.f36959d.performShortcut(i10, keyEvent, i11);
    }

    @Override // android.view.Menu
    public void removeGroup(int i10) {
        m39219f(i10);
        this.f36959d.removeGroup(i10);
    }

    @Override // android.view.Menu
    public void removeItem(int i10) {
        m39220g(i10);
        this.f36959d.removeItem(i10);
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i10, boolean z10, boolean z11) {
        this.f36959d.setGroupCheckable(i10, z10, z11);
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i10, boolean z10) {
        this.f36959d.setGroupEnabled(i10, z10);
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i10, boolean z10) {
        this.f36959d.setGroupVisible(i10, z10);
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z10) {
        this.f36959d.setQwertyMode(z10);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f36959d.size();
    }

    @Override // android.view.Menu
    public MenuItem add(int i10) {
        return m39216c(this.f36959d.add(i10));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10) {
        return m39217d(this.f36959d.addSubMenu(i10));
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, CharSequence charSequence) {
        return m39216c(this.f36959d.add(i10, i11, i12, charSequence));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        return m39217d(this.f36959d.addSubMenu(i10, i11, i12, charSequence));
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, int i13) {
        return m39216c(this.f36959d.add(i10, i11, i12, i13));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, int i13) {
        return m39217d(this.f36959d.addSubMenu(i10, i11, i12, i13));
    }
}
