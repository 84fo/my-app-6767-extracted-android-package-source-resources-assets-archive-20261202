package p121f4;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.p637lifecycle.AbstractC0727x0;
import androidx.p637lifecycle.C0677a1;
import androidx.p637lifecycle.C0680b1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: f4.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4914n0 extends AbstractC0727x0 {

    /* JADX INFO: renamed from: i */
    public static final C0677a1.c f19869i = new a();

    /* JADX INFO: renamed from: e */
    public final boolean f19873e;

    /* JADX INFO: renamed from: b */
    public final HashMap<String, ComponentCallbacksC4919q> f19870b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    public final HashMap<String, C4914n0> f19871c = new HashMap<>();

    /* JADX INFO: renamed from: d */
    public final HashMap<String, C0680b1> f19872d = new HashMap<>();

    /* JADX INFO: renamed from: f */
    public boolean f19874f = false;

    /* JADX INFO: renamed from: g */
    public boolean f19875g = false;

    /* JADX INFO: renamed from: h */
    public boolean f19876h = false;

    /* JADX INFO: renamed from: f4.n0$a */
    public class a implements C0677a1.c {
        @Override // androidx.p637lifecycle.C0677a1.c
        @NonNull
        /* JADX INFO: renamed from: a */
        public <T extends AbstractC0727x0> T mo3584a(@NonNull Class<T> cls) {
            return new C4914n0(true);
        }
    }

    public C4914n0(boolean z10) {
        this.f19873e = z10;
    }

    @NonNull
    /* JADX INFO: renamed from: k */
    public static C4914n0 m23393k(C0680b1 c0680b1) {
        return (C4914n0) new C0677a1(c0680b1, f19869i).m3607a(C4914n0.class);
    }

    @Override // androidx.p637lifecycle.AbstractC0727x0
    /* JADX INFO: renamed from: d */
    public void mo3755d() {
        if (AbstractC4908k0.m23245N0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f19874f = true;
    }

    /* JADX INFO: renamed from: e */
    public void m23394e(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        if (this.f19876h) {
            if (AbstractC4908k0.m23245N0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f19870b.containsKey(componentCallbacksC4919q.f19936f)) {
                return;
            }
            this.f19870b.put(componentCallbacksC4919q.f19936f, componentCallbacksC4919q);
            if (AbstractC4908k0.m23245N0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + componentCallbacksC4919q);
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4914n0.class == obj.getClass()) {
            C4914n0 c4914n0 = (C4914n0) obj;
            if (this.f19870b.equals(c4914n0.f19870b) && this.f19871c.equals(c4914n0.f19871c) && this.f19872d.equals(c4914n0.f19872d)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public void m23395f(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q, boolean z10) {
        if (AbstractC4908k0.m23245N0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + componentCallbacksC4919q);
        }
        m23397h(componentCallbacksC4919q.f19936f, z10);
    }

    /* JADX INFO: renamed from: g */
    public void m23396g(@NonNull String str, boolean z10) {
        if (AbstractC4908k0.m23245N0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        m23397h(str, z10);
    }

    /* JADX INFO: renamed from: h */
    public final void m23397h(@NonNull String str, boolean z10) {
        C4914n0 c4914n0 = this.f19871c.get(str);
        if (c4914n0 != null) {
            if (z10) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(c4914n0.f19871c.keySet());
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    c4914n0.m23396g((String) obj, true);
                }
            }
            c4914n0.mo3755d();
            this.f19871c.remove(str);
        }
        C0680b1 c0680b1 = this.f19872d.get(str);
        if (c0680b1 != null) {
            c0680b1.m3626a();
            this.f19872d.remove(str);
        }
    }

    public int hashCode() {
        return (((this.f19870b.hashCode() * 31) + this.f19871c.hashCode()) * 31) + this.f19872d.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public ComponentCallbacksC4919q m23398i(String str) {
        return this.f19870b.get(str);
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public C4914n0 m23399j(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        C4914n0 c4914n0 = this.f19871c.get(componentCallbacksC4919q.f19936f);
        if (c4914n0 != null) {
            return c4914n0;
        }
        C4914n0 c4914n1 = new C4914n0(this.f19873e);
        this.f19871c.put(componentCallbacksC4919q.f19936f, c4914n1);
        return c4914n1;
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    public Collection<ComponentCallbacksC4919q> m23400l() {
        return new ArrayList(this.f19870b.values());
    }

    @NonNull
    /* JADX INFO: renamed from: m */
    public C0680b1 m23401m(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        C0680b1 c0680b1 = this.f19872d.get(componentCallbacksC4919q.f19936f);
        if (c0680b1 != null) {
            return c0680b1;
        }
        C0680b1 c0680b2 = new C0680b1();
        this.f19872d.put(componentCallbacksC4919q.f19936f, c0680b2);
        return c0680b2;
    }

    /* JADX INFO: renamed from: n */
    public boolean m23402n() {
        return this.f19874f;
    }

    /* JADX INFO: renamed from: o */
    public void m23403o(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        if (this.f19876h) {
            if (AbstractC4908k0.m23245N0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f19870b.remove(componentCallbacksC4919q.f19936f) == null || !AbstractC4908k0.m23245N0(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + componentCallbacksC4919q);
        }
    }

    /* JADX INFO: renamed from: p */
    public void m23404p(boolean z10) {
        this.f19876h = z10;
    }

    /* JADX INFO: renamed from: q */
    public boolean m23405q(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        if (this.f19870b.containsKey(componentCallbacksC4919q.f19936f)) {
            return this.f19873e ? this.f19874f : !this.f19875g;
        }
        return true;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentManagerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} Fragments (");
        Iterator<ComponentCallbacksC4919q> it = this.f19870b.values().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") Child Non Config (");
        Iterator<String> it2 = this.f19871c.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") ViewModelStores (");
        Iterator<String> it3 = this.f19872d.keySet().iterator();
        while (it3.hasNext()) {
            sb2.append(it3.next());
            if (it3.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        return sb2.toString();
    }
}
