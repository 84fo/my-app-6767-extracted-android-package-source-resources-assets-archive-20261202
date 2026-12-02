package androidx.core.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.InterfaceC0710p;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: androidx.core.view.p */
/* JADX INFO: loaded from: classes.dex */
public class C0401p {

    /* JADX INFO: renamed from: a */
    public final Runnable f2160a;

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArrayList<InterfaceC0405r> f2161b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c */
    public final Map<InterfaceC0405r, a> f2162c = new HashMap();

    /* JADX INFO: renamed from: androidx.core.view.p$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final AbstractC0702l f2163a;

        /* JADX INFO: renamed from: b */
        public InterfaceC0710p f2164b;

        /* JADX INFO: renamed from: a */
        public void m2385a() {
            this.f2163a.mo3681d(this.f2164b);
            this.f2164b = null;
        }
    }

    public C0401p(Runnable runnable) {
        this.f2160a = runnable;
    }

    /* JADX INFO: renamed from: a */
    public void m2379a(InterfaceC0405r interfaceC0405r) {
        this.f2161b.add(interfaceC0405r);
        this.f2160a.run();
    }

    /* JADX INFO: renamed from: b */
    public void m2380b(Menu menu, MenuInflater menuInflater) {
        Iterator<InterfaceC0405r> it = this.f2161b.iterator();
        while (it.hasNext()) {
            it.next().mo2402d(menu, menuInflater);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m2381c(Menu menu) {
        Iterator<InterfaceC0405r> it = this.f2161b.iterator();
        while (it.hasNext()) {
            it.next().mo2399a(menu);
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m2382d(MenuItem menuItem) {
        Iterator<InterfaceC0405r> it = this.f2161b.iterator();
        while (it.hasNext()) {
            if (it.next().mo2401c(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public void m2383e(Menu menu) {
        Iterator<InterfaceC0405r> it = this.f2161b.iterator();
        while (it.hasNext()) {
            it.next().mo2400b(menu);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m2384f(InterfaceC0405r interfaceC0405r) {
        this.f2161b.remove(interfaceC0405r);
        a aVarRemove = this.f2162c.remove(interfaceC0405r);
        if (aVarRemove != null) {
            aVarRemove.m2385a();
        }
        this.f2160a.run();
    }
}
