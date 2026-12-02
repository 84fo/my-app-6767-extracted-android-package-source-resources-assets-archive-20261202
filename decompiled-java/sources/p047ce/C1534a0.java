package p047ce;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import de.C3726g;
import de.C3737j1;
import de.C3748n0;
import de.C3757q0;
import de.C3758q1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p457tb.C11292k;
import p457tb.C11296m;

/* JADX INFO: renamed from: ce.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1534a0 {

    /* JADX INFO: renamed from: c */
    public static final C3758q1 f6420c = new C3758q1("SplitInstallService");

    /* JADX INFO: renamed from: d */
    public static final Intent f6421d = new Intent("com.google.android.play.core.splitinstall.BIND_SPLIT_INSTALL_SERVICE").setPackage("com.android.vending");

    /* JADX INFO: renamed from: a */
    public final String f6422a;

    /* JADX INFO: renamed from: b */
    public C3726g f6423b;

    public C1534a0(Context context, String str) {
        this.f6422a = str;
        if (C3757q0.m19364a(context)) {
            this.f6423b = new C3726g(C3748n0.m19351a(context), f6420c, "SplitInstallService", f6421d, C1569r.f6483a, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* bridge */ /* synthetic */ Bundle m8255b(C3737j1 c3737j1) {
        Bundle bundleM8260j = m8260j();
        bundleM8260j.putParcelableArrayList("event_timestamps", new ArrayList<>(c3737j1.m19335a()));
        return bundleM8260j;
    }

    /* JADX INFO: renamed from: h */
    public static /* bridge */ /* synthetic */ ArrayList m8258h(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("language", str);
            arrayList.add(bundle);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public static /* bridge */ /* synthetic */ ArrayList m8259i(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("module_name", str);
            arrayList.add(bundle);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public static Bundle m8260j() {
        Bundle bundle = new Bundle();
        bundle.putInt("playcore_version_code", 11004);
        return bundle;
    }

    /* JADX INFO: renamed from: k */
    public static Task m8261k() {
        f6420c.m19367b("onError(%d)", -14);
        return C11296m.m44271e(new C1533a(-14));
    }

    /* JADX INFO: renamed from: c */
    public final Task m8262c(List list) {
        if (this.f6423b == null) {
            return m8261k();
        }
        f6420c.m19369d("deferredInstall(%s)", list);
        C11292k c11292k = new C11292k();
        this.f6423b.m19311s(new C1575u(this, c11292k, list, c11292k), c11292k);
        return c11292k.m44262a();
    }

    /* JADX INFO: renamed from: d */
    public final Task m8263d(List list) {
        if (this.f6423b == null) {
            return m8261k();
        }
        f6420c.m19369d("deferredUninstall(%s)", list);
        C11292k c11292k = new C11292k();
        this.f6423b.m19311s(new C1573t(this, c11292k, list, c11292k), c11292k);
        return c11292k.m44262a();
    }

    /* JADX INFO: renamed from: e */
    public final Task m8264e(Collection collection, Collection collection2, C3737j1 c3737j1) {
        if (this.f6423b == null) {
            return m8261k();
        }
        f6420c.m19369d("startInstall(%s,%s)", collection, collection2);
        C11292k c11292k = new C11292k();
        this.f6423b.m19311s(new C1571s(this, c11292k, collection, collection2, c3737j1, c11292k), c11292k);
        return c11292k.m44262a();
    }
}
