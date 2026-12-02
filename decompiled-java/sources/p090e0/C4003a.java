package p090e0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p001a0.C0013f;
import p001a0.C0034p0;
import p117f0.C4765h;
import p144g0.C5547p1;
import p144g0.C5555r1;
import p144g0.InterfaceC5561t;
import p159h0.InterfaceC6073a;
import p297n0.C8489i1;
import p607z.C13614x2;

/* JADX INFO: renamed from: e0.a */
/* JADX INFO: loaded from: classes.dex */
public class C4003a implements InterfaceC6073a {

    /* JADX INFO: renamed from: b */
    public final C0034p0 f16895b;

    /* JADX INFO: renamed from: a */
    public final Object f16894a = new Object();

    /* JADX INFO: renamed from: d */
    public Map<String, List<String>> f16897d = new HashMap();

    /* JADX INFO: renamed from: e */
    public Set<Set<String>> f16898e = new HashSet();

    /* JADX INFO: renamed from: f */
    public List<InterfaceC5561t> f16899f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public int f16900g = 0;

    /* JADX INFO: renamed from: c */
    public final List<InterfaceC6073a.a> f16896c = new ArrayList();

    public C4003a(C0034p0 c0034p0) {
        this.f16895b = c0034p0;
        try {
            mo20256f(Arrays.asList(c0034p0.m65d()));
        } catch (C0013f | C8489i1 e10) {
            C5555r1.m25292d("Camera2CameraCoordinator", "Failed to get concurrent camera ids", e10);
        }
    }

    @Override // p159h0.InterfaceC6073a
    /* JADX INFO: renamed from: c */
    public void mo20253c(InterfaceC6073a.a aVar) {
        synchronized (this.f16894a) {
            this.f16896c.add(aVar);
        }
    }

    @Override // p159h0.InterfaceC6073a
    /* JADX INFO: renamed from: d */
    public String mo20254d(String str) {
        synchronized (this.f16894a) {
            try {
                if (!this.f16897d.containsKey(str)) {
                    return null;
                }
                List<String> list = this.f16897d.get(str);
                if (list == null) {
                    return null;
                }
                for (String str2 : list) {
                    Iterator<InterfaceC5561t> it = this.f16899f.iterator();
                    while (it.hasNext()) {
                        if (str2.equals(C4765h.m22607a(it.next()).m22609c())) {
                            return str2;
                        }
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p159h0.InterfaceC6073a
    /* JADX INFO: renamed from: e */
    public int mo20255e() {
        int i10;
        synchronized (this.f16894a) {
            i10 = this.f16900g;
        }
        return i10;
    }

    @Override // p297n0.InterfaceC8507l2
    /* JADX INFO: renamed from: f */
    public void mo20256f(List<String> list) throws C8489i1 {
        HashMap map = new HashMap();
        HashSet hashSet = new HashSet();
        try {
            for (Set<String> set : this.f16895b.m66e()) {
                if (list.containsAll(set)) {
                    ArrayList arrayList = new ArrayList(set);
                    if (arrayList.size() >= 2) {
                        String str = (String) arrayList.get(0);
                        String str2 = (String) arrayList.get(1);
                        try {
                            if (C13614x2.m51740a(this.f16895b, str) && C13614x2.m51740a(this.f16895b, str2)) {
                                hashSet.add(new HashSet(Arrays.asList(str, str2)));
                                if (!map.containsKey(str)) {
                                    map.put(str, new ArrayList());
                                }
                                ((List) map.get(str)).add(str2);
                                if (!map.containsKey(str2)) {
                                    map.put(str2, new ArrayList());
                                }
                                ((List) map.get(str2)).add(str);
                            }
                        } catch (C5547p1 unused) {
                            C5555r1.m25289a("Camera2CameraCoordinator", "Concurrent camera id pair: (" + str + ", " + str + ") is not backward compatible");
                        }
                    }
                }
            }
            synchronized (this.f16894a) {
                this.f16897d = map;
                this.f16898e = hashSet;
                C5555r1.m25289a("Camera2CameraCoordinator", "Updated concurrent camera map: " + this.f16897d);
            }
        } catch (C0013f e10) {
            throw new C8489i1("Failed to retrieve concurrent camera id info.", e10);
        }
    }

    @Override // p159h0.InterfaceC6073a
    /* JADX INFO: renamed from: h */
    public void mo20257h(int i10) {
        synchronized (this.f16894a) {
            try {
                int i11 = this.f16900g;
                if (i10 == i11) {
                    return;
                }
                this.f16900g = i10;
                ArrayList arrayList = new ArrayList(this.f16896c);
                if (i11 == 2 && i10 != 2) {
                    this.f16899f.clear();
                }
                m20258i(arrayList, i11, i10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m20258i(List<InterfaceC6073a.a> list, int i10, int i11) {
        Iterator<InterfaceC6073a.a> it = list.iterator();
        while (it.hasNext()) {
            it.next().mo26568a(i10, i11);
        }
    }

    @Override // p159h0.InterfaceC6073a
    public void shutdown() {
        synchronized (this.f16894a) {
            this.f16896c.clear();
            this.f16897d.clear();
            this.f16899f.clear();
            this.f16898e.clear();
            this.f16900g = 0;
        }
    }
}
