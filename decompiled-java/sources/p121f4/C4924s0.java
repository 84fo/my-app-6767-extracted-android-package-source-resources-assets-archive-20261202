package p121f4;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: f4.s0 */
/* JADX INFO: loaded from: classes.dex */
public class C4924s0 {

    /* JADX INFO: renamed from: a */
    public final ArrayList<ComponentCallbacksC4919q> f20020a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    public final HashMap<String, C4922r0> f20021b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    public final HashMap<String, Bundle> f20022c = new HashMap<>();

    /* JADX INFO: renamed from: d */
    public C4914n0 f20023d;

    /* JADX INFO: renamed from: A */
    public void m23571A(@NonNull C4914n0 c4914n0) {
        this.f20023d = c4914n0;
    }

    /* JADX INFO: renamed from: B */
    public Bundle m23572B(@NonNull String str, Bundle bundle) {
        return bundle != null ? this.f20022c.put(str, bundle) : this.f20022c.remove(str);
    }

    /* JADX INFO: renamed from: a */
    public void m23573a(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        if (this.f20020a.contains(componentCallbacksC4919q)) {
            throw new IllegalStateException("Fragment already added: " + componentCallbacksC4919q);
        }
        synchronized (this.f20020a) {
            this.f20020a.add(componentCallbacksC4919q);
        }
        componentCallbacksC4919q.f19942l = true;
    }

    /* JADX INFO: renamed from: b */
    public void m23574b() {
        this.f20021b.values().removeAll(Collections.singleton(null));
    }

    /* JADX INFO: renamed from: c */
    public boolean m23575c(@NonNull String str) {
        return this.f20021b.get(str) != null;
    }

    /* JADX INFO: renamed from: d */
    public void m23576d(int i10) {
        for (C4922r0 c4922r0 : this.f20021b.values()) {
            if (c4922r0 != null) {
                c4922r0.m23568s(i10);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m23577e(@NonNull String str, FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f20021b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (C4922r0 c4922r0 : this.f20021b.values()) {
                printWriter.print(str);
                if (c4922r0 != null) {
                    ComponentCallbacksC4919q componentCallbacksC4919qM23560k = c4922r0.m23560k();
                    printWriter.println(componentCallbacksC4919qM23560k);
                    componentCallbacksC4919qM23560k.mo23506l(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f20020a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i10 = 0; i10 < size; i10++) {
                ComponentCallbacksC4919q componentCallbacksC4919q = this.f20020a.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(componentCallbacksC4919q.toString());
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public ComponentCallbacksC4919q m23578f(@NonNull String str) {
        C4922r0 c4922r0 = this.f20021b.get(str);
        if (c4922r0 != null) {
            return c4922r0.m23560k();
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public ComponentCallbacksC4919q m23579g(int i10) {
        for (int size = this.f20020a.size() - 1; size >= 0; size--) {
            ComponentCallbacksC4919q componentCallbacksC4919q = this.f20020a.get(size);
            if (componentCallbacksC4919q != null && componentCallbacksC4919q.f19956z == i10) {
                return componentCallbacksC4919q;
            }
        }
        for (C4922r0 c4922r0 : this.f20021b.values()) {
            if (c4922r0 != null) {
                ComponentCallbacksC4919q componentCallbacksC4919qM23560k = c4922r0.m23560k();
                if (componentCallbacksC4919qM23560k.f19956z == i10) {
                    return componentCallbacksC4919qM23560k;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public ComponentCallbacksC4919q m23580h(String str) {
        if (str != null) {
            for (int size = this.f20020a.size() - 1; size >= 0; size--) {
                ComponentCallbacksC4919q componentCallbacksC4919q = this.f20020a.get(size);
                if (componentCallbacksC4919q != null && str.equals(componentCallbacksC4919q.f19902B)) {
                    return componentCallbacksC4919q;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (C4922r0 c4922r0 : this.f20021b.values()) {
            if (c4922r0 != null) {
                ComponentCallbacksC4919q componentCallbacksC4919qM23560k = c4922r0.m23560k();
                if (str.equals(componentCallbacksC4919qM23560k.f19902B)) {
                    return componentCallbacksC4919qM23560k;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public ComponentCallbacksC4919q m23581i(@NonNull String str) {
        ComponentCallbacksC4919q componentCallbacksC4919qM23511n;
        for (C4922r0 c4922r0 : this.f20021b.values()) {
            if (c4922r0 != null && (componentCallbacksC4919qM23511n = c4922r0.m23560k().m23511n(str)) != null) {
                return componentCallbacksC4919qM23511n;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public int m23582j(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        View view;
        View view2;
        ViewGroup viewGroup = componentCallbacksC4919q.f19910J;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.f20020a.indexOf(componentCallbacksC4919q);
        for (int i10 = iIndexOf - 1; i10 >= 0; i10--) {
            ComponentCallbacksC4919q componentCallbacksC4919q2 = this.f20020a.get(i10);
            if (componentCallbacksC4919q2.f19910J == viewGroup && (view2 = componentCallbacksC4919q2.f19911K) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.f20020a.size()) {
                return -1;
            }
            ComponentCallbacksC4919q componentCallbacksC4919q3 = this.f20020a.get(iIndexOf);
            if (componentCallbacksC4919q3.f19910J == viewGroup && (view = componentCallbacksC4919q3.f19911K) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: k */
    public List<C4922r0> m23583k() {
        ArrayList arrayList = new ArrayList();
        for (C4922r0 c4922r0 : this.f20021b.values()) {
            if (c4922r0 != null) {
                arrayList.add(c4922r0);
            }
        }
        return arrayList;
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    public List<ComponentCallbacksC4919q> m23584l() {
        ArrayList arrayList = new ArrayList();
        for (C4922r0 c4922r0 : this.f20021b.values()) {
            if (c4922r0 != null) {
                arrayList.add(c4922r0.m23560k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    @NonNull
    /* JADX INFO: renamed from: m */
    public HashMap<String, Bundle> m23585m() {
        return this.f20022c;
    }

    /* JADX INFO: renamed from: n */
    public C4922r0 m23586n(@NonNull String str) {
        return this.f20021b.get(str);
    }

    @NonNull
    /* JADX INFO: renamed from: o */
    public List<ComponentCallbacksC4919q> m23587o() {
        ArrayList arrayList;
        if (this.f20020a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f20020a) {
            arrayList = new ArrayList(this.f20020a);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: p */
    public C4914n0 m23588p() {
        return this.f20023d;
    }

    /* JADX INFO: renamed from: q */
    public Bundle m23589q(@NonNull String str) {
        return this.f20022c.get(str);
    }

    /* JADX INFO: renamed from: r */
    public void m23590r(@NonNull C4922r0 c4922r0) {
        ComponentCallbacksC4919q componentCallbacksC4919qM23560k = c4922r0.m23560k();
        if (m23575c(componentCallbacksC4919qM23560k.f19936f)) {
            return;
        }
        this.f20021b.put(componentCallbacksC4919qM23560k.f19936f, c4922r0);
        if (componentCallbacksC4919qM23560k.f19906F) {
            if (componentCallbacksC4919qM23560k.f19905E) {
                this.f20023d.m23394e(componentCallbacksC4919qM23560k);
            } else {
                this.f20023d.m23403o(componentCallbacksC4919qM23560k);
            }
            componentCallbacksC4919qM23560k.f19906F = false;
        }
        if (AbstractC4908k0.m23245N0(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + componentCallbacksC4919qM23560k);
        }
    }

    /* JADX INFO: renamed from: s */
    public void m23591s(@NonNull C4922r0 c4922r0) {
        ComponentCallbacksC4919q componentCallbacksC4919qM23560k = c4922r0.m23560k();
        if (componentCallbacksC4919qM23560k.f19905E) {
            this.f20023d.m23403o(componentCallbacksC4919qM23560k);
        }
        if (this.f20021b.get(componentCallbacksC4919qM23560k.f19936f) == c4922r0 && this.f20021b.put(componentCallbacksC4919qM23560k.f19936f, null) != null && AbstractC4908k0.m23245N0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + componentCallbacksC4919qM23560k);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m23592t() {
        ArrayList<ComponentCallbacksC4919q> arrayList = this.f20020a;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            ComponentCallbacksC4919q componentCallbacksC4919q = arrayList.get(i10);
            i10++;
            C4922r0 c4922r0 = this.f20021b.get(componentCallbacksC4919q.f19936f);
            if (c4922r0 != null) {
                c4922r0.m23562m();
            }
        }
        for (C4922r0 c4922r1 : this.f20021b.values()) {
            if (c4922r1 != null) {
                c4922r1.m23562m();
                ComponentCallbacksC4919q componentCallbacksC4919qM23560k = c4922r1.m23560k();
                if (componentCallbacksC4919qM23560k.f19943m && !componentCallbacksC4919qM23560k.m23525s0()) {
                    if (componentCallbacksC4919qM23560k.f19945o && !this.f20022c.containsKey(componentCallbacksC4919qM23560k.f19936f)) {
                        m23572B(componentCallbacksC4919qM23560k.f19936f, c4922r1.m23566q());
                    }
                    m23591s(c4922r1);
                }
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public void m23593u(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        synchronized (this.f20020a) {
            this.f20020a.remove(componentCallbacksC4919q);
        }
        componentCallbacksC4919q.f19942l = false;
    }

    /* JADX INFO: renamed from: v */
    public void m23594v() {
        this.f20021b.clear();
    }

    /* JADX INFO: renamed from: w */
    public void m23595w(List<String> list) {
        this.f20020a.clear();
        if (list != null) {
            for (String str : list) {
                ComponentCallbacksC4919q componentCallbacksC4919qM23578f = m23578f(str);
                if (componentCallbacksC4919qM23578f == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (AbstractC4908k0.m23245N0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + componentCallbacksC4919qM23578f);
                }
                m23573a(componentCallbacksC4919qM23578f);
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public void m23596x(@NonNull HashMap<String, Bundle> map) {
        this.f20022c.clear();
        this.f20022c.putAll(map);
    }

    @NonNull
    /* JADX INFO: renamed from: y */
    public ArrayList<String> m23597y() {
        ArrayList<String> arrayList = new ArrayList<>(this.f20021b.size());
        for (C4922r0 c4922r0 : this.f20021b.values()) {
            if (c4922r0 != null) {
                ComponentCallbacksC4919q componentCallbacksC4919qM23560k = c4922r0.m23560k();
                m23572B(componentCallbacksC4919qM23560k.f19936f, c4922r0.m23566q());
                arrayList.add(componentCallbacksC4919qM23560k.f19936f);
                if (AbstractC4908k0.m23245N0(2)) {
                    Log.v("FragmentManager", "Saved state of " + componentCallbacksC4919qM23560k + ": " + componentCallbacksC4919qM23560k.f19929b);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: z */
    public ArrayList<String> m23598z() {
        synchronized (this.f20020a) {
            try {
                if (this.f20020a.isEmpty()) {
                    return null;
                }
                ArrayList<String> arrayList = new ArrayList<>(this.f20020a.size());
                ArrayList<ComponentCallbacksC4919q> arrayList2 = this.f20020a;
                int size = arrayList2.size();
                int i10 = 0;
                while (i10 < size) {
                    ComponentCallbacksC4919q componentCallbacksC4919q = arrayList2.get(i10);
                    i10++;
                    ComponentCallbacksC4919q componentCallbacksC4919q2 = componentCallbacksC4919q;
                    arrayList.add(componentCallbacksC4919q2.f19936f);
                    if (AbstractC4908k0.m23245N0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding fragment (" + componentCallbacksC4919q2.f19936f + "): " + componentCallbacksC4919q2);
                    }
                }
                return arrayList;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
