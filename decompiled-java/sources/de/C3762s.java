package de;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: de.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C3762s implements InterfaceC3750o {
    /* JADX INFO: renamed from: c */
    public static Object m19375c(ClassLoader classLoader) {
        return C3727g0.m19317b(classLoader, "pathList", Object.class).m19283a();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m19376d(ClassLoader classLoader, File file, File file2, boolean z10, InterfaceC3759r interfaceC3759r, String str, InterfaceC3756q interfaceC3756q) {
        ArrayList arrayList = new ArrayList();
        Object objM19375c = m19375c(classLoader);
        C3721e0 c3721e0M19316a = C3727g0.m19316a(objM19375c, "dexElements", Object.class);
        List listAsList = Arrays.asList((Object[]) c3721e0M19316a.m19283a());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            arrayList2.add((File) C3727g0.m19317b(it.next(), str, File.class).m19283a());
        }
        if (arrayList2.contains(file2)) {
            return true;
        }
        if (!z10 && !interfaceC3756q.mo19267a(objM19375c, file2, file)) {
            Log.w("SplitCompat", "Should be optimized ".concat(String.valueOf(file2.getPath())));
            return false;
        }
        c3721e0M19316a.m19268d(Arrays.asList(interfaceC3759r.mo19371a(objM19375c, new ArrayList(Collections.singleton(file2)), file, arrayList)));
        if (arrayList.isEmpty()) {
            return true;
        }
        C3718d0 c3718d0 = new C3718d0("DexPathList.makeDexElement failed");
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            IOException iOException = (IOException) arrayList.get(i10);
            Log.e("SplitCompat", "DexPathList.makeDexElement failed", iOException);
            try {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(c3718d0, iOException);
            } catch (Exception unused) {
            }
        }
        C3727g0.m19316a(objM19375c, "dexElementsSuppressedExceptions", IOException.class).m19268d(arrayList);
        throw c3718d0;
    }
}
