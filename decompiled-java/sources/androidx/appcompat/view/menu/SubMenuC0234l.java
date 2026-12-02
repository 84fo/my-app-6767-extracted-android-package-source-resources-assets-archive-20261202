package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.l */
/* JADX INFO: loaded from: classes.dex */
public class SubMenuC0234l extends C0227e implements SubMenu {

    /* JADX INFO: renamed from: B */
    public C0227e f1021B;

    /* JADX INFO: renamed from: C */
    public C0229g f1022C;

    public SubMenuC0234l(Context context, C0227e c0227e, C0229g c0229g) {
        super(context);
        this.f1021B = c0227e;
        this.f1022C = c0229g;
    }

    @Override // androidx.appcompat.view.menu.C0227e
    /* JADX INFO: renamed from: D */
    public C0227e mo870D() {
        return this.f1021B.mo870D();
    }

    @Override // androidx.appcompat.view.menu.C0227e
    /* JADX INFO: renamed from: G */
    public boolean mo873G() {
        return this.f1021B.mo873G();
    }

    @Override // androidx.appcompat.view.menu.C0227e
    /* JADX INFO: renamed from: H */
    public boolean mo874H() {
        return this.f1021B.mo874H();
    }

    @Override // androidx.appcompat.view.menu.C0227e
    /* JADX INFO: renamed from: I */
    public boolean mo875I() {
        return this.f1021B.mo875I();
    }

    @Override // androidx.appcompat.view.menu.C0227e
    /* JADX INFO: renamed from: S */
    public void mo885S(C0227e.a aVar) {
        this.f1021B.mo885S(aVar);
    }

    @Override // androidx.appcompat.view.menu.C0227e
    /* JADX INFO: renamed from: f */
    public boolean mo903f(C0229g c0229g) {
        return this.f1021B.mo903f(c0229g);
    }

    /* JADX INFO: renamed from: f0 */
    public Menu m972f0() {
        return this.f1021B;
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.f1022C;
    }

    @Override // androidx.appcompat.view.menu.C0227e
    /* JADX INFO: renamed from: h */
    public boolean mo905h(@NonNull C0227e c0227e, @NonNull MenuItem menuItem) {
        return super.mo905h(c0227e, menuItem) || this.f1021B.mo905h(c0227e, menuItem);
    }

    @Override // androidx.appcompat.view.menu.C0227e
    /* JADX INFO: renamed from: k */
    public boolean mo908k(C0229g c0229g) {
        return this.f1021B.mo908k(c0229g);
    }

    @Override // androidx.appcompat.view.menu.C0227e, android.view.Menu
    public void setGroupDividerEnabled(boolean z10) {
        this.f1021B.setGroupDividerEnabled(z10);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.m889W(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.m892Z(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.m894a0(view);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f1022C.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.C0227e, android.view.Menu
    public void setQwertyMode(boolean z10) {
        this.f1021B.setQwertyMode(z10);
    }

    @Override // androidx.appcompat.view.menu.C0227e
    /* JADX INFO: renamed from: t */
    public String mo916t() {
        C0229g c0229g = this.f1022C;
        int itemId = c0229g != null ? c0229g.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.mo916t() + ":" + itemId;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i10) {
        return (SubMenu) super.m888V(i10);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i10) {
        return (SubMenu) super.m891Y(i10);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i10) {
        this.f1022C.setIcon(i10);
        return this;
    }
}
