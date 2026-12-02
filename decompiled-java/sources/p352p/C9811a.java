package p352p;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.AbstractC0362b;
import com.google.mlkit.vision.barcode.common.Barcode;
import p261l2.C7418b;
import p374q2.C10220a;
import p406r2.InterfaceMenuItemC10582b;

/* JADX INFO: renamed from: p.a */
/* JADX INFO: loaded from: classes.dex */
public class C9811a implements InterfaceMenuItemC10582b {

    /* JADX INFO: renamed from: a */
    public final int f36925a;

    /* JADX INFO: renamed from: b */
    public final int f36926b;

    /* JADX INFO: renamed from: c */
    public final int f36927c;

    /* JADX INFO: renamed from: d */
    public CharSequence f36928d;

    /* JADX INFO: renamed from: e */
    public CharSequence f36929e;

    /* JADX INFO: renamed from: f */
    public Intent f36930f;

    /* JADX INFO: renamed from: g */
    public char f36931g;

    /* JADX INFO: renamed from: i */
    public char f36933i;

    /* JADX INFO: renamed from: k */
    public Drawable f36935k;

    /* JADX INFO: renamed from: l */
    public Context f36936l;

    /* JADX INFO: renamed from: m */
    public MenuItem.OnMenuItemClickListener f36937m;

    /* JADX INFO: renamed from: n */
    public CharSequence f36938n;

    /* JADX INFO: renamed from: o */
    public CharSequence f36939o;

    /* JADX INFO: renamed from: h */
    public int f36932h = Barcode.FORMAT_AZTEC;

    /* JADX INFO: renamed from: j */
    public int f36934j = Barcode.FORMAT_AZTEC;

    /* JADX INFO: renamed from: p */
    public ColorStateList f36940p = null;

    /* JADX INFO: renamed from: q */
    public PorterDuff.Mode f36941q = null;

    /* JADX INFO: renamed from: r */
    public boolean f36942r = false;

    /* JADX INFO: renamed from: s */
    public boolean f36943s = false;

    /* JADX INFO: renamed from: t */
    public int f36944t = 16;

    public C9811a(Context context, int i10, int i11, int i12, int i13, CharSequence charSequence) {
        this.f36936l = context;
        this.f36925a = i11;
        this.f36926b = i10;
        this.f36927c = i13;
        this.f36928d = charSequence;
    }

    @Override // p406r2.InterfaceMenuItemC10582b
    /* JADX INFO: renamed from: a */
    public AbstractC0362b mo932a() {
        return null;
    }

    @Override // p406r2.InterfaceMenuItemC10582b
    @NonNull
    /* JADX INFO: renamed from: b */
    public InterfaceMenuItemC10582b mo933b(AbstractC0362b abstractC0362b) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: c */
    public final void m39212c() {
        Drawable drawable = this.f36935k;
        if (drawable != null) {
            if (this.f36942r || this.f36943s) {
                Drawable drawableM40955r = C10220a.m40955r(drawable);
                this.f36935k = drawableM40955r;
                Drawable drawableMutate = drawableM40955r.mutate();
                this.f36935k = drawableMutate;
                if (this.f36942r) {
                    C10220a.m40952o(drawableMutate, this.f36940p);
                }
                if (this.f36943s) {
                    C10220a.m40953p(this.f36935k, this.f36941q);
                }
            }
        }
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    @NonNull
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC10582b setActionView(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    @NonNull
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC10582b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    @NonNull
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC10582b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f36934j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f36933i;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f36938n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f36926b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f36935k;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f36940p;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f36941q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f36930f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f36925a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f36932h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f36931g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f36927c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f36928d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f36929e;
        return charSequence != null ? charSequence : this.f36928d;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f36939o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f36944t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f36944t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f36944t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f36944t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        this.f36933i = Character.toLowerCase(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        this.f36944t = (z10 ? 1 : 0) | (this.f36944t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        this.f36944t = (z10 ? 2 : 0) | (this.f36944t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        this.f36944t = (z10 ? 16 : 0) | (this.f36944t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f36935k = drawable;
        m39212c();
        return this;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    @NonNull
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f36940p = colorStateList;
        this.f36942r = true;
        m39212c();
        return this;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    @NonNull
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f36941q = mode;
        this.f36943s = true;
        m39212c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f36930f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        this.f36931g = c10;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f36937m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f36931g = c10;
        this.f36933i = Character.toLowerCase(c11);
        return this;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    public void setShowAsAction(int i10) {
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f36928d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f36929e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        this.f36944t = (this.f36944t & 8) | (z10 ? 0 : 8);
        return this;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    @NonNull
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f36933i = Character.toLowerCase(c10);
        this.f36934j = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    @NonNull
    public InterfaceMenuItemC10582b setContentDescription(CharSequence charSequence) {
        this.f36938n = charSequence;
        return this;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    @NonNull
    public MenuItem setNumericShortcut(char c10, int i10) {
        this.f36931g = c10;
        this.f36932h = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        this.f36928d = this.f36936l.getResources().getString(i10);
        return this;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    @NonNull
    public InterfaceMenuItemC10582b setTooltipText(CharSequence charSequence) {
        this.f36939o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f36935k = C7418b.m30986f(this.f36936l, i10);
        m39212c();
        return this;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    @NonNull
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f36931g = c10;
        this.f36932h = KeyEvent.normalizeMetaState(i10);
        this.f36933i = Character.toLowerCase(c11);
        this.f36934j = KeyEvent.normalizeMetaState(i11);
        return this;
    }
}
