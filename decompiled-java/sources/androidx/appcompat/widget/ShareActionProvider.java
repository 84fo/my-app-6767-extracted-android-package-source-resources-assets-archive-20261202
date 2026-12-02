package androidx.appcompat.widget;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.core.view.AbstractC0362b;
import p183i.C6366a;
import p183i.C6373h;
import p232k.C6936a;
import p371q.C10155c;

/* JADX INFO: loaded from: classes.dex */
public class ShareActionProvider extends AbstractC0362b {

    /* JADX INFO: renamed from: d */
    public int f1225d;

    /* JADX INFO: renamed from: e */
    public final MenuItemOnMenuItemClickListenerC0274a f1226e;

    /* JADX INFO: renamed from: f */
    public final Context f1227f;

    /* JADX INFO: renamed from: g */
    public String f1228g;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ShareActionProvider$a */
    public class MenuItemOnMenuItemClickListenerC0274a implements MenuItem.OnMenuItemClickListener {
        public MenuItemOnMenuItemClickListenerC0274a() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            ShareActionProvider shareActionProvider = ShareActionProvider.this;
            Intent intentM40569b = C10155c.m40567d(shareActionProvider.f1227f, shareActionProvider.f1228g).m40569b(menuItem.getItemId());
            if (intentM40569b == null) {
                return true;
            }
            String action = intentM40569b.getAction();
            if ("android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action)) {
                ShareActionProvider.this.m1115l(intentM40569b);
            }
            ShareActionProvider.this.f1227f.startActivity(intentM40569b);
            return true;
        }
    }

    public ShareActionProvider(Context context) {
        super(context);
        this.f1225d = 4;
        this.f1226e = new MenuItemOnMenuItemClickListenerC0274a();
        this.f1228g = "share_history.xml";
        this.f1227f = context;
    }

    @Override // androidx.core.view.AbstractC0362b
    /* JADX INFO: renamed from: a */
    public boolean mo1112a() {
        return true;
    }

    @Override // androidx.core.view.AbstractC0362b
    /* JADX INFO: renamed from: c */
    public View mo1113c() {
        ActivityChooserView activityChooserView = new ActivityChooserView(this.f1227f);
        if (!activityChooserView.isInEditMode()) {
            activityChooserView.setActivityChooserModel(C10155c.m40567d(this.f1227f, this.f1228g));
        }
        TypedValue typedValue = new TypedValue();
        this.f1227f.getTheme().resolveAttribute(C6366a.f24270j, typedValue, true);
        activityChooserView.setExpandActivityOverflowButtonDrawable(C6936a.m29095b(this.f1227f, typedValue.resourceId));
        activityChooserView.setProvider(this);
        activityChooserView.setDefaultActionButtonContentDescription(C6373h.f24437r);
        activityChooserView.setExpandActivityOverflowButtonContentDescription(C6373h.f24436q);
        return activityChooserView;
    }

    @Override // androidx.core.view.AbstractC0362b
    /* JADX INFO: renamed from: f */
    public void mo1114f(SubMenu subMenu) {
        subMenu.clear();
        C10155c c10155cM40567d = C10155c.m40567d(this.f1227f, this.f1228g);
        PackageManager packageManager = this.f1227f.getPackageManager();
        int iM40572f = c10155cM40567d.m40572f();
        int iMin = Math.min(iM40572f, this.f1225d);
        for (int i10 = 0; i10 < iMin; i10++) {
            ResolveInfo resolveInfoM40571e = c10155cM40567d.m40571e(i10);
            subMenu.add(0, i10, i10, resolveInfoM40571e.loadLabel(packageManager)).setIcon(resolveInfoM40571e.loadIcon(packageManager)).setOnMenuItemClickListener(this.f1226e);
        }
        if (iMin < iM40572f) {
            SubMenu subMenuAddSubMenu = subMenu.addSubMenu(0, iMin, iMin, this.f1227f.getString(C6373h.f24421b));
            for (int i11 = 0; i11 < iM40572f; i11++) {
                ResolveInfo resolveInfoM40571e2 = c10155cM40567d.m40571e(i11);
                subMenuAddSubMenu.add(0, i11, i11, resolveInfoM40571e2.loadLabel(packageManager)).setIcon(resolveInfoM40571e2.loadIcon(packageManager)).setOnMenuItemClickListener(this.f1226e);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m1115l(Intent intent) {
        intent.addFlags(134742016);
    }
}
