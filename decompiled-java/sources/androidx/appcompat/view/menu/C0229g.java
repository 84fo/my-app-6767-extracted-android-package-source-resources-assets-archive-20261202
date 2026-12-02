package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.core.view.AbstractC0362b;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import p183i.C6373h;
import p232k.C6936a;
import p374q2.C10220a;
import p406r2.InterfaceMenuItemC10582b;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0229g implements InterfaceMenuItemC10582b {

    /* JADX INFO: renamed from: A */
    public View f953A;

    /* JADX INFO: renamed from: B */
    public AbstractC0362b f954B;

    /* JADX INFO: renamed from: C */
    public MenuItem.OnActionExpandListener f955C;

    /* JADX INFO: renamed from: E */
    public ContextMenu.ContextMenuInfo f957E;

    /* JADX INFO: renamed from: a */
    public final int f958a;

    /* JADX INFO: renamed from: b */
    public final int f959b;

    /* JADX INFO: renamed from: c */
    public final int f960c;

    /* JADX INFO: renamed from: d */
    public final int f961d;

    /* JADX INFO: renamed from: e */
    public CharSequence f962e;

    /* JADX INFO: renamed from: f */
    public CharSequence f963f;

    /* JADX INFO: renamed from: g */
    public Intent f964g;

    /* JADX INFO: renamed from: h */
    public char f965h;

    /* JADX INFO: renamed from: j */
    public char f967j;

    /* JADX INFO: renamed from: l */
    public Drawable f969l;

    /* JADX INFO: renamed from: n */
    public C0227e f971n;

    /* JADX INFO: renamed from: o */
    public SubMenuC0234l f972o;

    /* JADX INFO: renamed from: p */
    public Runnable f973p;

    /* JADX INFO: renamed from: q */
    public MenuItem.OnMenuItemClickListener f974q;

    /* JADX INFO: renamed from: r */
    public CharSequence f975r;

    /* JADX INFO: renamed from: s */
    public CharSequence f976s;

    /* JADX INFO: renamed from: z */
    public int f983z;

    /* JADX INFO: renamed from: i */
    public int f966i = Barcode.FORMAT_AZTEC;

    /* JADX INFO: renamed from: k */
    public int f968k = Barcode.FORMAT_AZTEC;

    /* JADX INFO: renamed from: m */
    public int f970m = 0;

    /* JADX INFO: renamed from: t */
    public ColorStateList f977t = null;

    /* JADX INFO: renamed from: u */
    public PorterDuff.Mode f978u = null;

    /* JADX INFO: renamed from: v */
    public boolean f979v = false;

    /* JADX INFO: renamed from: w */
    public boolean f980w = false;

    /* JADX INFO: renamed from: x */
    public boolean f981x = false;

    /* JADX INFO: renamed from: y */
    public int f982y = 16;

    /* JADX INFO: renamed from: D */
    public boolean f956D = false;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.g$a */
    public class a implements AbstractC0362b.b {
        public a() {
        }

        @Override // androidx.core.view.AbstractC0362b.b
        public void onActionProviderVisibilityChanged(boolean z10) {
            C0229g c0229g = C0229g.this;
            c0229g.f971n.m877K(c0229g);
        }
    }

    public C0229g(C0227e c0227e, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        this.f971n = c0227e;
        this.f958a = i11;
        this.f959b = i10;
        this.f960c = i12;
        this.f961d = i13;
        this.f962e = charSequence;
        this.f983z = i14;
    }

    /* JADX INFO: renamed from: d */
    public static void m929d(StringBuilder sb2, int i10, int i11, String str) {
        if ((i10 & i11) == i11) {
            sb2.append(str);
        }
    }

    /* JADX INFO: renamed from: A */
    public boolean m930A() {
        return this.f971n.mo875I() && m937g() != 0;
    }

    /* JADX INFO: renamed from: B */
    public boolean m931B() {
        return (this.f983z & 4) == 4;
    }

    @Override // p406r2.InterfaceMenuItemC10582b
    /* JADX INFO: renamed from: a */
    public AbstractC0362b mo932a() {
        return this.f954B;
    }

    @Override // p406r2.InterfaceMenuItemC10582b
    @NonNull
    /* JADX INFO: renamed from: b */
    public InterfaceMenuItemC10582b mo933b(AbstractC0362b abstractC0362b) {
        AbstractC0362b abstractC0362b2 = this.f954B;
        if (abstractC0362b2 != null) {
            abstractC0362b2.m2053h();
        }
        this.f953A = null;
        this.f954B = abstractC0362b;
        this.f971n.m878L(true);
        AbstractC0362b abstractC0362b3 = this.f954B;
        if (abstractC0362b3 != null) {
            abstractC0362b3.mo2055j(new a());
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public void m934c() {
        this.f971n.m876J(this);
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f983z & 8) == 0) {
            return false;
        }
        if (this.f953A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f955C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f971n.mo903f(this);
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final Drawable m935e(Drawable drawable) {
        if (drawable != null && this.f981x && (this.f979v || this.f980w)) {
            drawable = C10220a.m40955r(drawable).mutate();
            if (this.f979v) {
                C10220a.m40952o(drawable, this.f977t);
            }
            if (this.f980w) {
                C10220a.m40953p(drawable, this.f978u);
            }
            this.f981x = false;
        }
        return drawable;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    public boolean expandActionView() {
        if (!m940j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f955C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f971n.mo908k(this);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public int m936f() {
        return this.f961d;
    }

    /* JADX INFO: renamed from: g */
    public char m937g() {
        return this.f971n.mo874H() ? this.f967j : this.f965h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    public View getActionView() {
        View view = this.f953A;
        if (view != null) {
            return view;
        }
        AbstractC0362b abstractC0362b = this.f954B;
        if (abstractC0362b == null) {
            return null;
        }
        View viewMo2050d = abstractC0362b.mo2050d(this);
        this.f953A = viewMo2050d;
        return viewMo2050d;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f968k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f967j;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f975r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f959b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f969l;
        if (drawable != null) {
            return m935e(drawable);
        }
        if (this.f970m == 0) {
            return null;
        }
        Drawable drawableM29095b = C6936a.m29095b(this.f971n.m917u(), this.f970m);
        this.f970m = 0;
        this.f969l = drawableM29095b;
        return m935e(drawableM29095b);
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f977t;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f978u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f964g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f958a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f957E;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f966i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f965h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f960c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f972o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f962e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f963f;
        return charSequence != null ? charSequence : this.f962e;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f976s;
    }

    /* JADX INFO: renamed from: h */
    public String m938h() {
        char cM937g = m937g();
        if (cM937g == 0) {
            return BuildConfig.FLAVOR;
        }
        Resources resources = this.f971n.m917u().getResources();
        StringBuilder sb2 = new StringBuilder();
        if (ViewConfiguration.get(this.f971n.m917u()).hasPermanentMenuKey()) {
            sb2.append(resources.getString(C6373h.f24434o));
        }
        int i10 = this.f971n.mo874H() ? this.f968k : this.f966i;
        m929d(sb2, i10, 65536, resources.getString(C6373h.f24430k));
        m929d(sb2, i10, Barcode.FORMAT_AZTEC, resources.getString(C6373h.f24426g));
        m929d(sb2, i10, 2, resources.getString(C6373h.f24425f));
        m929d(sb2, i10, 1, resources.getString(C6373h.f24431l));
        m929d(sb2, i10, 4, resources.getString(C6373h.f24433n));
        m929d(sb2, i10, 8, resources.getString(C6373h.f24429j));
        if (cM937g == '\b') {
            sb2.append(resources.getString(C6373h.f24427h));
        } else if (cM937g == '\n') {
            sb2.append(resources.getString(C6373h.f24428i));
        } else if (cM937g != ' ') {
            sb2.append(cM937g);
        } else {
            sb2.append(resources.getString(C6373h.f24432m));
        }
        return sb2.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f972o != null;
    }

    /* JADX INFO: renamed from: i */
    public CharSequence m939i(InterfaceC0232j.a aVar) {
        return (aVar == null || !aVar.mo805d()) ? getTitle() : getTitleCondensed();
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f956D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f982y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f982y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f982y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        AbstractC0362b abstractC0362b = this.f954B;
        if (abstractC0362b == null || !abstractC0362b.mo2052g()) {
            return (this.f982y & 8) == 0;
        }
        return (this.f982y & 8) == 0 && this.f954B.mo2049b();
    }

    /* JADX INFO: renamed from: j */
    public boolean m940j() {
        AbstractC0362b abstractC0362b;
        if ((this.f983z & 8) != 0) {
            if (this.f953A == null && (abstractC0362b = this.f954B) != null) {
                this.f953A = abstractC0362b.mo2050d(this);
            }
            if (this.f953A != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public boolean m941k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f974q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        C0227e c0227e = this.f971n;
        if (c0227e.mo905h(c0227e, this)) {
            return true;
        }
        Runnable runnable = this.f973p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f964g != null) {
            try {
                this.f971n.m917u().startActivity(this.f964g);
                return true;
            } catch (ActivityNotFoundException e10) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e10);
            }
        }
        AbstractC0362b abstractC0362b = this.f954B;
        return abstractC0362b != null && abstractC0362b.mo2051e();
    }

    /* JADX INFO: renamed from: l */
    public boolean m942l() {
        return (this.f982y & 32) == 32;
    }

    /* JADX INFO: renamed from: m */
    public boolean m943m() {
        return (this.f982y & 4) != 0;
    }

    /* JADX INFO: renamed from: n */
    public boolean m944n() {
        return (this.f983z & 1) == 1;
    }

    /* JADX INFO: renamed from: o */
    public boolean m945o() {
        return (this.f983z & 2) == 2;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    @NonNull
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC10582b setActionView(int i10) {
        Context contextM917u = this.f971n.m917u();
        setActionView(LayoutInflater.from(contextM917u).inflate(i10, (ViewGroup) new LinearLayout(contextM917u), false));
        return this;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    @NonNull
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC10582b setActionView(View view) {
        int i10;
        this.f953A = view;
        this.f954B = null;
        if (view != null && view.getId() == -1 && (i10 = this.f958a) > 0) {
            view.setId(i10);
        }
        this.f971n.m876J(this);
        return this;
    }

    /* JADX INFO: renamed from: r */
    public void m948r(boolean z10) {
        this.f956D = z10;
        this.f971n.m878L(false);
    }

    /* JADX INFO: renamed from: s */
    public void m949s(boolean z10) {
        int i10 = this.f982y;
        int i11 = (z10 ? 2 : 0) | (i10 & (-3));
        this.f982y = i11;
        if (i10 != i11) {
            this.f971n.m878L(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        if (this.f967j == c10) {
            return this;
        }
        this.f967j = Character.toLowerCase(c10);
        this.f971n.m878L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        int i10 = this.f982y;
        int i11 = (z10 ? 1 : 0) | (i10 & (-2));
        this.f982y = i11;
        if (i10 != i11) {
            this.f971n.m878L(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        if ((this.f982y & 4) != 0) {
            this.f971n.m887U(this);
            return this;
        }
        m949s(z10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        if (z10) {
            this.f982y |= 16;
        } else {
            this.f982y &= -17;
        }
        this.f971n.m878L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f970m = 0;
        this.f969l = drawable;
        this.f981x = true;
        this.f971n.m878L(false);
        return this;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    @NonNull
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f977t = colorStateList;
        this.f979v = true;
        this.f981x = true;
        this.f971n.m878L(false);
        return this;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    @NonNull
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f978u = mode;
        this.f980w = true;
        this.f981x = true;
        this.f971n.m878L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f964g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        if (this.f965h == c10) {
            return this;
        }
        this.f965h = c10;
        this.f971n.m878L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f955C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f974q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f965h = c10;
        this.f967j = Character.toLowerCase(c11);
        this.f971n.m878L(false);
        return this;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    public void setShowAsAction(int i10) {
        int i11 = i10 & 3;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f983z = i10;
        this.f971n.m876J(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f962e = charSequence;
        this.f971n.m878L(false);
        SubMenuC0234l subMenuC0234l = this.f972o;
        if (subMenuC0234l != null) {
            subMenuC0234l.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f963f = charSequence;
        this.f971n.m878L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        if (m955y(z10)) {
            this.f971n.m877K(this);
        }
        return this;
    }

    /* JADX INFO: renamed from: t */
    public void m950t(boolean z10) {
        this.f982y = (z10 ? 4 : 0) | (this.f982y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.f962e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public void m951u(boolean z10) {
        if (z10) {
            this.f982y |= 32;
        } else {
            this.f982y &= -33;
        }
    }

    /* JADX INFO: renamed from: v */
    public void m952v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f957E = contextMenuInfo;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    @NonNull
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC10582b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    /* JADX INFO: renamed from: x */
    public void m954x(SubMenuC0234l subMenuC0234l) {
        this.f972o = subMenuC0234l;
        subMenuC0234l.setHeaderTitle(getTitle());
    }

    /* JADX INFO: renamed from: y */
    public boolean m955y(boolean z10) {
        int i10 = this.f982y;
        int i11 = (z10 ? 0 : 8) | (i10 & (-9));
        this.f982y = i11;
        return i10 != i11;
    }

    /* JADX INFO: renamed from: z */
    public boolean m956z() {
        return this.f971n.m868A();
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    @NonNull
    public InterfaceMenuItemC10582b setContentDescription(CharSequence charSequence) {
        this.f975r = charSequence;
        this.f971n.m878L(false);
        return this;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    @NonNull
    public InterfaceMenuItemC10582b setTooltipText(CharSequence charSequence) {
        this.f976s = charSequence;
        this.f971n.m878L(false);
        return this;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    @NonNull
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        if (this.f967j == c10 && this.f968k == i10) {
            return this;
        }
        this.f967j = Character.toLowerCase(c10);
        this.f968k = KeyEvent.normalizeMetaState(i10);
        this.f971n.m878L(false);
        return this;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    @NonNull
    public MenuItem setNumericShortcut(char c10, int i10) {
        if (this.f965h == c10 && this.f966i == i10) {
            return this;
        }
        this.f965h = c10;
        this.f966i = KeyEvent.normalizeMetaState(i10);
        this.f971n.m878L(false);
        return this;
    }

    @Override // p406r2.InterfaceMenuItemC10582b, android.view.MenuItem
    @NonNull
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f965h = c10;
        this.f966i = KeyEvent.normalizeMetaState(i10);
        this.f967j = Character.toLowerCase(c11);
        this.f968k = KeyEvent.normalizeMetaState(i11);
        this.f971n.m878L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f969l = null;
        this.f970m = i10;
        this.f981x = true;
        this.f971n.m878L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        return setTitle(this.f971n.m917u().getString(i10));
    }
}
