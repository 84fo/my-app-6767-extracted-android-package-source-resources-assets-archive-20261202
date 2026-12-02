package p352p;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.CollapsibleActionView;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.core.view.AbstractC0362b;
import java.lang.reflect.Method;
import p319o.InterfaceC9064c;
import p406r2.InterfaceMenuItemC10582b;

/* JADX INFO: renamed from: p.c */
/* JADX INFO: loaded from: classes.dex */
public class MenuItemC9813c extends AbstractC9812b implements MenuItem {

    /* JADX INFO: renamed from: d */
    public final InterfaceMenuItemC10582b f36948d;

    /* JADX INFO: renamed from: e */
    public Method f36949e;

    /* JADX INFO: renamed from: p.c$a */
    public class a extends AbstractC0362b implements ActionProvider.VisibilityListener {

        /* JADX INFO: renamed from: d */
        public AbstractC0362b.b f36950d;

        /* JADX INFO: renamed from: e */
        public final ActionProvider f36951e;

        public a(Context context, ActionProvider actionProvider) {
            super(context);
            this.f36951e = actionProvider;
        }

        @Override // androidx.core.view.AbstractC0362b
        /* JADX INFO: renamed from: a */
        public boolean mo1112a() {
            return this.f36951e.hasSubMenu();
        }

        @Override // androidx.core.view.AbstractC0362b
        /* JADX INFO: renamed from: b */
        public boolean mo2049b() {
            return this.f36951e.isVisible();
        }

        @Override // androidx.core.view.AbstractC0362b
        @NonNull
        /* JADX INFO: renamed from: c */
        public View mo1113c() {
            return this.f36951e.onCreateActionView();
        }

        @Override // androidx.core.view.AbstractC0362b
        /* JADX INFO: renamed from: d */
        public View mo2050d(MenuItem menuItem) {
            return this.f36951e.onCreateActionView(menuItem);
        }

        @Override // androidx.core.view.AbstractC0362b
        /* JADX INFO: renamed from: e */
        public boolean mo2051e() {
            return this.f36951e.onPerformDefaultAction();
        }

        @Override // androidx.core.view.AbstractC0362b
        /* JADX INFO: renamed from: f */
        public void mo1114f(SubMenu subMenu) {
            this.f36951e.onPrepareSubMenu(MenuItemC9813c.this.m39217d(subMenu));
        }

        @Override // androidx.core.view.AbstractC0362b
        /* JADX INFO: renamed from: g */
        public boolean mo2052g() {
            return this.f36951e.overridesItemVisibility();
        }

        @Override // androidx.core.view.AbstractC0362b
        /* JADX INFO: renamed from: j */
        public void mo2055j(AbstractC0362b.b bVar) {
            this.f36950d = bVar;
            this.f36951e.setVisibilityListener(bVar != null ? this : null);
        }

        @Override // android.view.ActionProvider.VisibilityListener
        public void onActionProviderVisibilityChanged(boolean z10) {
            AbstractC0362b.b bVar = this.f36950d;
            if (bVar != null) {
                bVar.onActionProviderVisibilityChanged(z10);
            }
        }
    }

    /* JADX INFO: renamed from: p.c$b */
    public static class b extends FrameLayout implements InterfaceC9064c {

        /* JADX INFO: renamed from: a */
        public final CollapsibleActionView f36953a;

        /* JADX WARN: Multi-variable type inference failed */
        public b(View view) {
            super(view.getContext());
            this.f36953a = (CollapsibleActionView) view;
            addView(view);
        }

        /* JADX INFO: renamed from: a */
        public View m39223a() {
            return (View) this.f36953a;
        }

        @Override // p319o.InterfaceC9064c
        public void onActionViewCollapsed() {
            this.f36953a.onActionViewCollapsed();
        }

        @Override // p319o.InterfaceC9064c
        public void onActionViewExpanded() {
            this.f36953a.onActionViewExpanded();
        }
    }

    /* JADX INFO: renamed from: p.c$c */
    public class c implements MenuItem.OnActionExpandListener {

        /* JADX INFO: renamed from: a */
        public final MenuItem.OnActionExpandListener f36954a;

        public c(MenuItem.OnActionExpandListener onActionExpandListener) {
            this.f36954a = onActionExpandListener;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return this.f36954a.onMenuItemActionCollapse(MenuItemC9813c.this.m39216c(menuItem));
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return this.f36954a.onMenuItemActionExpand(MenuItemC9813c.this.m39216c(menuItem));
        }
    }

    /* JADX INFO: renamed from: p.c$d */
    public class d implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: a */
        public final MenuItem.OnMenuItemClickListener f36956a;

        public d(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
            this.f36956a = onMenuItemClickListener;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            return this.f36956a.onMenuItemClick(MenuItemC9813c.this.m39216c(menuItem));
        }
    }

    public MenuItemC9813c(Context context, InterfaceMenuItemC10582b interfaceMenuItemC10582b) {
        super(context);
        if (interfaceMenuItemC10582b == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f36948d = interfaceMenuItemC10582b;
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return this.f36948d.collapseActionView();
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return this.f36948d.expandActionView();
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        AbstractC0362b abstractC0362bMo932a = this.f36948d.mo932a();
        if (abstractC0362bMo932a instanceof a) {
            return ((a) abstractC0362bMo932a).f36951e;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        View actionView = this.f36948d.getActionView();
        return actionView instanceof b ? ((b) actionView).m39223a() : actionView;
    }

    @Override // android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f36948d.getAlphabeticModifiers();
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f36948d.getAlphabeticShortcut();
    }

    @Override // android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f36948d.getContentDescription();
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f36948d.getGroupId();
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f36948d.getIcon();
    }

    @Override // android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f36948d.getIconTintList();
    }

    @Override // android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f36948d.getIconTintMode();
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f36948d.getIntent();
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f36948d.getItemId();
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f36948d.getMenuInfo();
    }

    @Override // android.view.MenuItem
    public int getNumericModifiers() {
        return this.f36948d.getNumericModifiers();
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f36948d.getNumericShortcut();
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f36948d.getOrder();
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return m39217d(this.f36948d.getSubMenu());
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f36948d.getTitle();
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        return this.f36948d.getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f36948d.getTooltipText();
    }

    /* JADX INFO: renamed from: h */
    public void m39221h(boolean z10) {
        try {
            if (this.f36949e == null) {
                this.f36949e = this.f36948d.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
            }
            this.f36949e.invoke(this.f36948d, Boolean.valueOf(z10));
        } catch (Exception e10) {
            Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e10);
        }
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f36948d.hasSubMenu();
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f36948d.isActionViewExpanded();
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return this.f36948d.isCheckable();
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return this.f36948d.isChecked();
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return this.f36948d.isEnabled();
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return this.f36948d.isVisible();
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        a aVar = new a(this.f36945a, actionProvider);
        InterfaceMenuItemC10582b interfaceMenuItemC10582b = this.f36948d;
        if (actionProvider == null) {
            aVar = null;
        }
        interfaceMenuItemC10582b.mo933b(aVar);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(View view) {
        if (view instanceof CollapsibleActionView) {
            view = new b(view);
        }
        this.f36948d.setActionView(view);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        this.f36948d.setAlphabeticShortcut(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        this.f36948d.setCheckable(z10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        this.f36948d.setChecked(z10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence) {
        this.f36948d.setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        this.f36948d.setEnabled(z10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f36948d.setIcon(drawable);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f36948d.setIconTintList(colorStateList);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f36948d.setIconTintMode(mode);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f36948d.setIntent(intent);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        this.f36948d.setNumericShortcut(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f36948d.setOnActionExpandListener(onActionExpandListener != null ? new c(onActionExpandListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f36948d.setOnMenuItemClickListener(onMenuItemClickListener != null ? new d(onMenuItemClickListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f36948d.setShortcut(c10, c11);
        return this;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i10) {
        this.f36948d.setShowAsAction(i10);
    }

    @Override // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i10) {
        this.f36948d.setShowAsActionFlags(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f36948d.setTitle(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f36948d.setTitleCondensed(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence) {
        this.f36948d.setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        return this.f36948d.setVisible(z10);
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f36948d.setAlphabeticShortcut(c10, i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f36948d.setIcon(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        this.f36948d.setNumericShortcut(c10, i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f36948d.setShortcut(c10, c11, i10, i11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        this.f36948d.setTitle(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(int i10) {
        this.f36948d.setActionView(i10);
        View actionView = this.f36948d.getActionView();
        if (actionView instanceof CollapsibleActionView) {
            this.f36948d.setActionView(new b(actionView));
        }
        return this;
    }
}
