package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.core.view.AbstractC0362b;
import androidx.core.view.C0406r0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p261l2.C7418b;
import p406r2.InterfaceMenuC10581a;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.e */
/* JADX INFO: loaded from: classes.dex */
public class C0227e implements InterfaceMenuC10581a {

    /* JADX INFO: renamed from: A */
    public static final int[] f922A = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a */
    public final Context f923a;

    /* JADX INFO: renamed from: b */
    public final Resources f924b;

    /* JADX INFO: renamed from: c */
    public boolean f925c;

    /* JADX INFO: renamed from: d */
    public boolean f926d;

    /* JADX INFO: renamed from: e */
    public a f927e;

    /* JADX INFO: renamed from: m */
    public ContextMenu.ContextMenuInfo f935m;

    /* JADX INFO: renamed from: n */
    public CharSequence f936n;

    /* JADX INFO: renamed from: o */
    public Drawable f937o;

    /* JADX INFO: renamed from: p */
    public View f938p;

    /* JADX INFO: renamed from: x */
    public C0229g f946x;

    /* JADX INFO: renamed from: z */
    public boolean f948z;

    /* JADX INFO: renamed from: l */
    public int f934l = 0;

    /* JADX INFO: renamed from: q */
    public boolean f939q = false;

    /* JADX INFO: renamed from: r */
    public boolean f940r = false;

    /* JADX INFO: renamed from: s */
    public boolean f941s = false;

    /* JADX INFO: renamed from: t */
    public boolean f942t = false;

    /* JADX INFO: renamed from: u */
    public boolean f943u = false;

    /* JADX INFO: renamed from: v */
    public ArrayList<C0229g> f944v = new ArrayList<>();

    /* JADX INFO: renamed from: w */
    public CopyOnWriteArrayList<WeakReference<InterfaceC0231i>> f945w = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: y */
    public boolean f947y = false;

    /* JADX INFO: renamed from: f */
    public ArrayList<C0229g> f928f = new ArrayList<>();

    /* JADX INFO: renamed from: g */
    public ArrayList<C0229g> f929g = new ArrayList<>();

    /* JADX INFO: renamed from: h */
    public boolean f930h = true;

    /* JADX INFO: renamed from: i */
    public ArrayList<C0229g> f931i = new ArrayList<>();

    /* JADX INFO: renamed from: j */
    public ArrayList<C0229g> f932j = new ArrayList<>();

    /* JADX INFO: renamed from: k */
    public boolean f933k = true;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.e$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo923a(@NonNull C0227e c0227e, @NonNull MenuItem menuItem);

        /* JADX INFO: renamed from: b */
        void mo924b(@NonNull C0227e c0227e);
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.e$b */
    public interface b {
        /* JADX INFO: renamed from: b */
        boolean mo813b(C0229g c0229g);
    }

    public C0227e(Context context) {
        this.f923a = context;
        this.f924b = context.getResources();
        m898c0(true);
    }

    /* JADX INFO: renamed from: B */
    public static int m866B(int i10) {
        int i11 = ((-65536) & i10) >> 16;
        if (i11 >= 0) {
            int[] iArr = f922A;
            if (i11 < iArr.length) {
                return (i10 & 65535) | (iArr[i11] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    /* JADX INFO: renamed from: n */
    public static int m867n(ArrayList<C0229g> arrayList, int i10) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).m936f() <= i10) {
                return size + 1;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: A */
    public boolean m868A() {
        return this.f942t;
    }

    /* JADX INFO: renamed from: C */
    public Resources m869C() {
        return this.f924b;
    }

    /* JADX INFO: renamed from: D */
    public C0227e mo870D() {
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: E */
    public ArrayList<C0229g> m871E() {
        if (!this.f930h) {
            return this.f929g;
        }
        this.f929g.clear();
        int size = this.f928f.size();
        for (int i10 = 0; i10 < size; i10++) {
            C0229g c0229g = this.f928f.get(i10);
            if (c0229g.isVisible()) {
                this.f929g.add(c0229g);
            }
        }
        this.f930h = false;
        this.f933k = true;
        return this.f929g;
    }

    /* JADX INFO: renamed from: F */
    public boolean m872F() {
        return !this.f939q;
    }

    /* JADX INFO: renamed from: G */
    public boolean mo873G() {
        return this.f947y;
    }

    /* JADX INFO: renamed from: H */
    public boolean mo874H() {
        return this.f925c;
    }

    /* JADX INFO: renamed from: I */
    public boolean mo875I() {
        return this.f926d;
    }

    /* JADX INFO: renamed from: J */
    public void m876J(C0229g c0229g) {
        this.f933k = true;
        m878L(true);
    }

    /* JADX INFO: renamed from: K */
    public void m877K(C0229g c0229g) {
        this.f930h = true;
        m878L(true);
    }

    /* JADX INFO: renamed from: L */
    public void m878L(boolean z10) {
        if (this.f939q) {
            this.f940r = true;
            if (z10) {
                this.f941s = true;
                return;
            }
            return;
        }
        if (z10) {
            this.f930h = true;
            this.f933k = true;
        }
        m906i(z10);
    }

    /* JADX INFO: renamed from: M */
    public boolean m879M(MenuItem menuItem, int i10) {
        return m880N(menuItem, null, i10);
    }

    /* JADX INFO: renamed from: N */
    public boolean m880N(MenuItem menuItem, InterfaceC0231i interfaceC0231i, int i10) {
        C0229g c0229g = (C0229g) menuItem;
        if (c0229g == null || !c0229g.isEnabled()) {
            return false;
        }
        boolean zM941k = c0229g.m941k();
        AbstractC0362b abstractC0362bMo932a = c0229g.mo932a();
        boolean z10 = abstractC0362bMo932a != null && abstractC0362bMo932a.mo1112a();
        if (c0229g.m940j()) {
            boolean zExpandActionView = c0229g.expandActionView() | zM941k;
            if (zExpandActionView) {
                m901e(true);
            }
            return zExpandActionView;
        }
        if (!c0229g.hasSubMenu() && !z10) {
            if ((i10 & 1) == 0) {
                m901e(true);
            }
            return zM941k;
        }
        if ((i10 & 4) == 0) {
            m901e(false);
        }
        if (!c0229g.hasSubMenu()) {
            c0229g.m954x(new SubMenuC0234l(m917u(), this, c0229g));
        }
        SubMenuC0234l subMenuC0234l = (SubMenuC0234l) c0229g.getSubMenu();
        if (z10) {
            abstractC0362bMo932a.mo1114f(subMenuC0234l);
        }
        boolean zM907j = m907j(subMenuC0234l, interfaceC0231i) | zM941k;
        if (!zM907j) {
            m901e(true);
        }
        return zM907j;
    }

    /* JADX INFO: renamed from: O */
    public final void m881O(int i10, boolean z10) {
        if (i10 < 0 || i10 >= this.f928f.size()) {
            return;
        }
        this.f928f.remove(i10);
        if (z10) {
            m878L(true);
        }
    }

    /* JADX INFO: renamed from: P */
    public void m882P(InterfaceC0231i interfaceC0231i) {
        for (WeakReference<InterfaceC0231i> weakReference : this.f945w) {
            InterfaceC0231i interfaceC0231i2 = weakReference.get();
            if (interfaceC0231i2 == null || interfaceC0231i2 == interfaceC0231i) {
                this.f945w.remove(weakReference);
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    public void m883Q(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(mo916t());
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((SubMenuC0234l) item.getSubMenu()).m883Q(bundle);
            }
        }
        int i11 = bundle.getInt("android:menu:expandedactionview");
        if (i11 <= 0 || (menuItemFindItem = findItem(i11)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    /* JADX INFO: renamed from: R */
    public void m884R(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((SubMenuC0234l) item.getSubMenu()).m884R(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(mo916t(), sparseArray);
        }
    }

    /* JADX INFO: renamed from: S */
    public void mo885S(a aVar) {
        this.f927e = aVar;
    }

    /* JADX INFO: renamed from: T */
    public C0227e m886T(int i10) {
        this.f934l = i10;
        return this;
    }

    /* JADX INFO: renamed from: U */
    public void m887U(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f928f.size();
        m902e0();
        for (int i10 = 0; i10 < size; i10++) {
            C0229g c0229g = this.f928f.get(i10);
            if (c0229g.getGroupId() == groupId && c0229g.m943m() && c0229g.isCheckable()) {
                c0229g.m949s(c0229g == menuItem);
            }
        }
        m900d0();
    }

    /* JADX INFO: renamed from: V */
    public C0227e m888V(int i10) {
        m890X(0, null, i10, null, null);
        return this;
    }

    /* JADX INFO: renamed from: W */
    public C0227e m889W(Drawable drawable) {
        m890X(0, null, 0, drawable, null);
        return this;
    }

    /* JADX INFO: renamed from: X */
    public final void m890X(int i10, CharSequence charSequence, int i11, Drawable drawable, View view) {
        Resources resourcesM869C = m869C();
        if (view != null) {
            this.f938p = view;
            this.f936n = null;
            this.f937o = null;
        } else {
            if (i10 > 0) {
                this.f936n = resourcesM869C.getText(i10);
            } else if (charSequence != null) {
                this.f936n = charSequence;
            }
            if (i11 > 0) {
                this.f937o = C7418b.m30986f(m917u(), i11);
            } else if (drawable != null) {
                this.f937o = drawable;
            }
            this.f938p = null;
        }
        m878L(false);
    }

    /* JADX INFO: renamed from: Y */
    public C0227e m891Y(int i10) {
        m890X(i10, null, 0, null, null);
        return this;
    }

    /* JADX INFO: renamed from: Z */
    public C0227e m892Z(CharSequence charSequence) {
        m890X(0, charSequence, 0, null, null);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public MenuItem m893a(int i10, int i11, int i12, CharSequence charSequence) {
        int iM866B = m866B(i12);
        C0229g c0229gM904g = m904g(i10, i11, i12, iM866B, charSequence, this.f934l);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f935m;
        if (contextMenuInfo != null) {
            c0229gM904g.m952v(contextMenuInfo);
        }
        ArrayList<C0229g> arrayList = this.f928f;
        arrayList.add(m867n(arrayList, iM866B), c0229gM904g);
        m878L(true);
        return c0229gM904g;
    }

    /* JADX INFO: renamed from: a0 */
    public C0227e m894a0(View view) {
        m890X(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return m893a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i10, int i11, int i12, ComponentName componentName, Intent[] intentArr, Intent intent, int i13, MenuItem[] menuItemArr) {
        int i14;
        PackageManager packageManager = this.f923a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i13 & 1) == 0) {
            removeGroup(i10);
        }
        for (int i15 = 0; i15 < size; i15++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i15);
            int i16 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i16 < 0 ? intent : intentArr[i16]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i10, i11, i12, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i14 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i14] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    /* JADX INFO: renamed from: b */
    public void m895b(InterfaceC0231i interfaceC0231i) {
        m897c(interfaceC0231i, this.f923a);
    }

    /* JADX INFO: renamed from: b0 */
    public void m896b0(boolean z10) {
        this.f948z = z10;
    }

    /* JADX INFO: renamed from: c */
    public void m897c(InterfaceC0231i interfaceC0231i, Context context) {
        this.f945w.add(new WeakReference<>(interfaceC0231i));
        interfaceC0231i.mo826i(context, this);
        this.f933k = true;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX INFO: renamed from: c0 */
    public final void m898c0(boolean z10) {
        boolean z11;
        if (z10) {
            z11 = this.f924b.getConfiguration().keyboard != 1 && C0406r0.m2412j(ViewConfiguration.get(this.f923a), this.f923a);
        }
        this.f926d = z11;
    }

    @Override // android.view.Menu
    public void clear() {
        C0229g c0229g = this.f946x;
        if (c0229g != null) {
            mo903f(c0229g);
        }
        this.f928f.clear();
        m878L(true);
    }

    public void clearHeader() {
        this.f937o = null;
        this.f936n = null;
        this.f938p = null;
        m878L(false);
    }

    @Override // android.view.Menu
    public void close() {
        m901e(true);
    }

    /* JADX INFO: renamed from: d */
    public void m899d() {
        a aVar = this.f927e;
        if (aVar != null) {
            aVar.mo924b(this);
        }
    }

    /* JADX INFO: renamed from: d0 */
    public void m900d0() {
        this.f939q = false;
        if (this.f940r) {
            this.f940r = false;
            m878L(this.f941s);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m901e(boolean z10) {
        if (this.f943u) {
            return;
        }
        this.f943u = true;
        for (WeakReference<InterfaceC0231i> weakReference : this.f945w) {
            InterfaceC0231i interfaceC0231i = weakReference.get();
            if (interfaceC0231i == null) {
                this.f945w.remove(weakReference);
            } else {
                interfaceC0231i.mo820b(this, z10);
            }
        }
        this.f943u = false;
    }

    /* JADX INFO: renamed from: e0 */
    public void m902e0() {
        if (this.f939q) {
            return;
        }
        this.f939q = true;
        this.f940r = false;
        this.f941s = false;
    }

    /* JADX INFO: renamed from: f */
    public boolean mo903f(C0229g c0229g) {
        boolean zMo825h = false;
        if (!this.f945w.isEmpty() && this.f946x == c0229g) {
            m902e0();
            for (WeakReference<InterfaceC0231i> weakReference : this.f945w) {
                InterfaceC0231i interfaceC0231i = weakReference.get();
                if (interfaceC0231i != null) {
                    zMo825h = interfaceC0231i.mo825h(this, c0229g);
                    if (zMo825h) {
                        break;
                    }
                } else {
                    this.f945w.remove(weakReference);
                }
            }
            m900d0();
            if (zMo825h) {
                this.f946x = null;
            }
        }
        return zMo825h;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i10) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            C0229g c0229g = this.f928f.get(i11);
            if (c0229g.getItemId() == i10) {
                return c0229g;
            }
            if (c0229g.hasSubMenu() && (menuItemFindItem = c0229g.getSubMenu().findItem(i10)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final C0229g m904g(int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        return new C0229g(this, i10, i11, i12, i13, charSequence, i14);
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i10) {
        return this.f928f.get(i10);
    }

    /* JADX INFO: renamed from: h */
    public boolean mo905h(@NonNull C0227e c0227e, @NonNull MenuItem menuItem) {
        a aVar = this.f927e;
        return aVar != null && aVar.mo923a(c0227e, menuItem);
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f948z) {
            return true;
        }
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f928f.get(i10).isVisible()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final void m906i(boolean z10) {
        if (this.f945w.isEmpty()) {
            return;
        }
        m902e0();
        for (WeakReference<InterfaceC0231i> weakReference : this.f945w) {
            InterfaceC0231i interfaceC0231i = weakReference.get();
            if (interfaceC0231i == null) {
                this.f945w.remove(weakReference);
            } else {
                interfaceC0231i.mo824f(z10);
            }
        }
        m900d0();
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i10, KeyEvent keyEvent) {
        return m912p(i10, keyEvent) != null;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m907j(SubMenuC0234l subMenuC0234l, InterfaceC0231i interfaceC0231i) {
        if (this.f945w.isEmpty()) {
            return false;
        }
        boolean zMo823e = interfaceC0231i != null ? interfaceC0231i.mo823e(subMenuC0234l) : false;
        for (WeakReference<InterfaceC0231i> weakReference : this.f945w) {
            InterfaceC0231i interfaceC0231i2 = weakReference.get();
            if (interfaceC0231i2 == null) {
                this.f945w.remove(weakReference);
            } else if (!zMo823e) {
                zMo823e = interfaceC0231i2.mo823e(subMenuC0234l);
            }
        }
        return zMo823e;
    }

    /* JADX INFO: renamed from: k */
    public boolean mo908k(C0229g c0229g) {
        boolean zMo821c = false;
        if (this.f945w.isEmpty()) {
            return false;
        }
        m902e0();
        for (WeakReference<InterfaceC0231i> weakReference : this.f945w) {
            InterfaceC0231i interfaceC0231i = weakReference.get();
            if (interfaceC0231i != null) {
                zMo821c = interfaceC0231i.mo821c(this, c0229g);
                if (zMo821c) {
                    break;
                }
            } else {
                this.f945w.remove(weakReference);
            }
        }
        m900d0();
        if (zMo821c) {
            this.f946x = c0229g;
        }
        return zMo821c;
    }

    /* JADX INFO: renamed from: l */
    public int m909l(int i10) {
        return m910m(i10, 0);
    }

    /* JADX INFO: renamed from: m */
    public int m910m(int i10, int i11) {
        int size = size();
        if (i11 < 0) {
            i11 = 0;
        }
        while (i11 < size) {
            if (this.f928f.get(i11).getGroupId() == i10) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: o */
    public int m911o(int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.f928f.get(i11).getItemId() == i10) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: p */
    public C0229g m912p(int i10, KeyEvent keyEvent) {
        ArrayList<C0229g> arrayList = this.f944v;
        arrayList.clear();
        m913q(arrayList, i10, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean zMo874H = mo874H();
        for (int i11 = 0; i11 < size; i11++) {
            C0229g c0229g = arrayList.get(i11);
            char alphabeticShortcut = zMo874H ? c0229g.getAlphabeticShortcut() : c0229g.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (zMo874H && alphabeticShortcut == '\b' && i10 == 67))) {
                return c0229g;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i10, int i11) {
        return m879M(findItem(i10), i11);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i10, KeyEvent keyEvent, int i11) {
        C0229g c0229gM912p = m912p(i10, keyEvent);
        boolean zM879M = c0229gM912p != null ? m879M(c0229gM912p, i11) : false;
        if ((i11 & 2) != 0) {
            m901e(true);
        }
        return zM879M;
    }

    /* JADX INFO: renamed from: q */
    public void m913q(List<C0229g> list, int i10, KeyEvent keyEvent) {
        boolean zMo874H = mo874H();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i10 == 67) {
            int size = this.f928f.size();
            for (int i11 = 0; i11 < size; i11++) {
                C0229g c0229g = this.f928f.get(i11);
                if (c0229g.hasSubMenu()) {
                    ((C0227e) c0229g.getSubMenu()).m913q(list, i10, keyEvent);
                }
                char alphabeticShortcut = zMo874H ? c0229g.getAlphabeticShortcut() : c0229g.getNumericShortcut();
                if ((modifiers & 69647) == ((zMo874H ? c0229g.getAlphabeticModifiers() : c0229g.getNumericModifiers()) & 69647) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (zMo874H && alphabeticShortcut == '\b' && i10 == 67)) && c0229g.isEnabled()) {
                        list.add(c0229g);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public void m914r() {
        ArrayList<C0229g> arrayListM871E = m871E();
        if (this.f933k) {
            boolean zMo842g = false;
            for (WeakReference<InterfaceC0231i> weakReference : this.f945w) {
                InterfaceC0231i interfaceC0231i = weakReference.get();
                if (interfaceC0231i == null) {
                    this.f945w.remove(weakReference);
                } else {
                    zMo842g |= interfaceC0231i.mo842g();
                }
            }
            if (zMo842g) {
                this.f931i.clear();
                this.f932j.clear();
                int size = arrayListM871E.size();
                for (int i10 = 0; i10 < size; i10++) {
                    C0229g c0229g = arrayListM871E.get(i10);
                    if (c0229g.m942l()) {
                        this.f931i.add(c0229g);
                    } else {
                        this.f932j.add(c0229g);
                    }
                }
            } else {
                this.f931i.clear();
                this.f932j.clear();
                this.f932j.addAll(m871E());
            }
            this.f933k = false;
        }
    }

    @Override // android.view.Menu
    public void removeGroup(int i10) {
        int iM909l = m909l(i10);
        if (iM909l >= 0) {
            int size = this.f928f.size() - iM909l;
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                if (i11 >= size || this.f928f.get(iM909l).getGroupId() != i10) {
                    break;
                }
                m881O(iM909l, false);
                i11 = i12;
            }
            m878L(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i10) {
        m881O(m911o(i10), true);
    }

    /* JADX INFO: renamed from: s */
    public ArrayList<C0229g> m915s() {
        m914r();
        return this.f931i;
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i10, boolean z10, boolean z11) {
        int size = this.f928f.size();
        for (int i11 = 0; i11 < size; i11++) {
            C0229g c0229g = this.f928f.get(i11);
            if (c0229g.getGroupId() == i10) {
                c0229g.m950t(z11);
                c0229g.setCheckable(z10);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z10) {
        this.f947y = z10;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i10, boolean z10) {
        int size = this.f928f.size();
        for (int i11 = 0; i11 < size; i11++) {
            C0229g c0229g = this.f928f.get(i11);
            if (c0229g.getGroupId() == i10) {
                c0229g.setEnabled(z10);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i10, boolean z10) {
        int size = this.f928f.size();
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            C0229g c0229g = this.f928f.get(i11);
            if (c0229g.getGroupId() == i10 && c0229g.m955y(z10)) {
                z11 = true;
            }
        }
        if (z11) {
            m878L(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z10) {
        this.f925c = z10;
        m878L(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f928f.size();
    }

    /* JADX INFO: renamed from: t */
    public String mo916t() {
        return "android:menu:actionviewstates";
    }

    /* JADX INFO: renamed from: u */
    public Context m917u() {
        return this.f923a;
    }

    /* JADX INFO: renamed from: v */
    public C0229g m918v() {
        return this.f946x;
    }

    /* JADX INFO: renamed from: w */
    public Drawable m919w() {
        return this.f937o;
    }

    /* JADX INFO: renamed from: x */
    public CharSequence m920x() {
        return this.f936n;
    }

    /* JADX INFO: renamed from: y */
    public View m921y() {
        return this.f938p;
    }

    /* JADX INFO: renamed from: z */
    public ArrayList<C0229g> m922z() {
        m914r();
        return this.f932j;
    }

    @Override // android.view.Menu
    public MenuItem add(int i10) {
        return m893a(0, 0, 0, this.f924b.getString(i10));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10) {
        return addSubMenu(0, 0, 0, this.f924b.getString(i10));
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, CharSequence charSequence) {
        return m893a(i10, i11, i12, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        C0229g c0229g = (C0229g) m893a(i10, i11, i12, charSequence);
        SubMenuC0234l subMenuC0234l = new SubMenuC0234l(this.f923a, this, c0229g);
        c0229g.m954x(subMenuC0234l);
        return subMenuC0234l;
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, int i13) {
        return m893a(i10, i11, i12, this.f924b.getString(i13));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, int i13) {
        return addSubMenu(i10, i11, i12, this.f924b.getString(i13));
    }
}
