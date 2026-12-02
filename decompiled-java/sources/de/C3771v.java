package de;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p047ce.C1568q0;

/* JADX INFO: renamed from: de.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C3771v implements InterfaceC3750o {
    /* JADX INFO: renamed from: c */
    public static void m19382c(ClassLoader classLoader, Set set, InterfaceC3768u interfaceC3768u) {
        if (set.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(((File) it.next()).getParentFile());
        }
        Object objM19375c = C3762s.m19375c(classLoader);
        C3724f0 c3724f0M19317b = C3727g0.m19317b(objM19375c, "nativeLibraryDirectories", List.class);
        synchronized (C1568q0.class) {
            ArrayList arrayList = new ArrayList((Collection) c3724f0M19317b.m19283a());
            hashSet.removeAll(arrayList);
            arrayList.addAll(hashSet);
            c3724f0M19317b.m19285c(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        Object[] objArrMo19381a = interfaceC3768u.mo19381a(objM19375c, new ArrayList(hashSet), null, arrayList2);
        if (arrayList2.isEmpty()) {
            synchronized (C1568q0.class) {
                C3727g0.m19316a(objM19375c, "nativeLibraryPathElements", Object.class).m19269e(Arrays.asList(objArrMo19381a));
            }
            return;
        }
        C3718d0 c3718d0 = new C3718d0("Error in makePathElements");
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(c3718d0, (IOException) arrayList2.get(i10));
            } catch (Exception unused) {
            }
        }
        throw c3718d0;
    }
}
