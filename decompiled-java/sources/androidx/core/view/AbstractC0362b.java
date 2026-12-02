package androidx.core.view;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: renamed from: androidx.core.view.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0362b {

    /* JADX INFO: renamed from: a */
    public final Context f2044a;

    /* JADX INFO: renamed from: b */
    public a f2045b;

    /* JADX INFO: renamed from: c */
    public b f2046c;

    /* JADX INFO: renamed from: androidx.core.view.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo1211a(boolean z10);
    }

    /* JADX INFO: renamed from: androidx.core.view.b$b */
    public interface b {
        void onActionProviderVisibilityChanged(boolean z10);
    }

    public AbstractC0362b(Context context) {
        this.f2044a = context;
    }

    /* JADX INFO: renamed from: a */
    public boolean mo1112a() {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean mo2049b() {
        return true;
    }

    /* JADX INFO: renamed from: c */
    public abstract View mo1113c();

    /* JADX INFO: renamed from: d */
    public View mo2050d(MenuItem menuItem) {
        return mo1113c();
    }

    /* JADX INFO: renamed from: e */
    public boolean mo2051e() {
        return false;
    }

    /* JADX INFO: renamed from: f */
    public void mo1114f(SubMenu subMenu) {
    }

    /* JADX INFO: renamed from: g */
    public boolean mo2052g() {
        return false;
    }

    /* JADX INFO: renamed from: h */
    public void m2053h() {
        this.f2046c = null;
        this.f2045b = null;
    }

    /* JADX INFO: renamed from: i */
    public void m2054i(a aVar) {
        this.f2045b = aVar;
    }

    /* JADX INFO: renamed from: j */
    public void mo2055j(b bVar) {
        if (this.f2046c != null && bVar != null) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f2046c = bVar;
    }

    /* JADX INFO: renamed from: k */
    public void m2056k(boolean z10) {
        a aVar = this.f2045b;
        if (aVar != null) {
            aVar.mo1211a(z10);
        }
    }
}
