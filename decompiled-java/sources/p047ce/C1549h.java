package p047ce;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import de.C3737j1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import p457tb.C11296m;

/* JADX INFO: renamed from: ce.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C1549h implements InterfaceC1536b {

    /* JADX INFO: renamed from: a */
    public final C1534a0 f6447a;

    /* JADX INFO: renamed from: b */
    public final C1535a1 f6448b;

    /* JADX INFO: renamed from: c */
    public final C1578v0 f6449c;

    /* JADX INFO: renamed from: d */
    public final C1540c0 f6450d;

    /* JADX INFO: renamed from: e */
    public final Handler f6451e = new Handler(Looper.getMainLooper());

    public C1549h(C1534a0 c1534a0, C1535a1 c1535a1, C1578v0 c1578v0, C1540c0 c1540c0) {
        this.f6447a = c1534a0;
        this.f6448b = c1535a1;
        this.f6449c = c1578v0;
        this.f6450d = c1540c0;
    }

    /* JADX INFO: renamed from: i */
    public static List m8310i(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Locale) it.next()).toLanguageTag());
        }
        return arrayList;
    }

    @Override // p047ce.InterfaceC1536b
    /* JADX INFO: renamed from: a */
    public final Task<Void> mo8270a(List<String> list) {
        this.f6450d.m8279c(list);
        return this.f6447a.m8263d(list);
    }

    @Override // p047ce.InterfaceC1536b
    /* JADX INFO: renamed from: b */
    public final Set<String> mo8271b() {
        return this.f6449c.m8330c();
    }

    @Override // p047ce.InterfaceC1536b
    /* JADX INFO: renamed from: c */
    public final synchronized void mo8272c(InterfaceC1545f interfaceC1545f) {
        this.f6448b.m19354b(interfaceC1545f);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0046  */
    @Override // p047ce.InterfaceC1536b
    /* JADX INFO: renamed from: d */
    public final Task<Integer> mo8273d(C1541d c1541d) {
        Set setM8331d;
        C3737j1 c3737j1 = new C3737j1();
        c3737j1.m19336b(1);
        c1541d.m8283a().isEmpty();
        List<Locale> listM8283a = c1541d.m8283a();
        if (!listM8283a.isEmpty() && (setM8331d = this.f6449c.m8331d()) != null) {
            HashSet hashSet = new HashSet();
            Iterator<Locale> it = listM8283a.iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().getLanguage());
            }
            if (setM8331d.containsAll(hashSet)) {
                if (this.f6449c.m8330c().containsAll(c1541d.m8284b()) && Collections.disjoint(c1541d.m8284b(), this.f6450d.m8277a())) {
                    this.f6451e.post(new RunnableC1538b1(this, c1541d));
                    return C11296m.m44272f(0);
                }
            }
        } else if (this.f6449c.m8330c().containsAll(c1541d.m8284b())) {
            this.f6451e.post(new RunnableC1538b1(this, c1541d));
            return C11296m.m44272f(0);
        }
        this.f6450d.m8280d(c1541d.m8284b());
        return this.f6447a.m8264e(c1541d.m8284b(), m8310i(c1541d.m8283a()), c3737j1);
    }

    @Override // p047ce.InterfaceC1536b
    /* JADX INFO: renamed from: e */
    public final Task<Void> mo8274e(List<String> list) {
        return this.f6447a.m8262c(list);
    }

    @Override // p047ce.InterfaceC1536b
    /* JADX INFO: renamed from: f */
    public final synchronized void mo8275f(InterfaceC1545f interfaceC1545f) {
        this.f6448b.m19356d(interfaceC1545f);
    }
}
