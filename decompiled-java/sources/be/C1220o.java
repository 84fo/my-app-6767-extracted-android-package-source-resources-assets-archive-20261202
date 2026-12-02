package be;

import android.os.Build;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: be.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C1220o {

    /* JADX INFO: renamed from: b */
    public static final Pattern f5052b = Pattern.compile("lib/([^/]+)/(.*\\.so)$");

    /* JADX INFO: renamed from: a */
    public final C1211f f5053a;

    public C1220o(C1211f c1211f) {
        this.f5053a = c1211f;
    }

    /* JADX INFO: renamed from: a */
    public static /* bridge */ /* synthetic */ Set m6658a(C1220o c1220o, Set set, AbstractC1226u abstractC1226u, ZipFile zipFile) {
        HashSet hashSet = new HashSet();
        c1220o.m6663f(abstractC1226u, set, new C1216k(c1220o, hashSet, abstractC1226u, zipFile));
        return hashSet;
    }

    /* JADX INFO: renamed from: e */
    public static void m6660e(AbstractC1226u abstractC1226u, InterfaceC1217l interfaceC1217l) throws IllegalAccessException, IOException, InvocationTargetException {
        ZipFile zipFile;
        try {
            zipFile = new ZipFile(abstractC1226u.mo6628a());
            try {
                String strMo6629b = abstractC1226u.mo6629b();
                HashMap map = new HashMap();
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                while (enumerationEntries.hasMoreElements()) {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    Matcher matcher = f5052b.matcher(zipEntryNextElement.getName());
                    if (matcher.matches()) {
                        String strGroup = matcher.group(1);
                        String strGroup2 = matcher.group(2);
                        Log.d("SplitCompat", String.format("NativeLibraryExtractor: split '%s' has native library '%s' for ABI '%s'", strMo6629b, strGroup2, strGroup));
                        Set hashSet = (Set) map.get(strGroup);
                        if (hashSet == null) {
                            hashSet = new HashSet();
                            map.put(strGroup, hashSet);
                        }
                        hashSet.add(new C1219n(zipEntryNextElement, strGroup2));
                    }
                }
                HashMap map2 = new HashMap();
                for (String str : Build.SUPPORTED_ABIS) {
                    if (map.containsKey(str)) {
                        Log.d("SplitCompat", String.format("NativeLibraryExtractor: there are native libraries for supported ABI %s; will use this ABI", str));
                        for (C1219n c1219n : (Set) map.get(str)) {
                            if (map2.containsKey(c1219n.f5050a)) {
                                Log.d("SplitCompat", String.format("NativeLibraryExtractor: skipping library %s for ABI %s; already present for a better ABI", c1219n.f5050a, str));
                            } else {
                                map2.put(c1219n.f5050a, c1219n);
                                Log.d("SplitCompat", String.format("NativeLibraryExtractor: using library %s for ABI %s", c1219n.f5050a, str));
                            }
                        }
                    } else {
                        Log.d("SplitCompat", String.format("NativeLibraryExtractor: there are no native libraries for supported ABI %s", str));
                    }
                }
                interfaceC1217l.mo6657a(zipFile, new HashSet(map2.values()));
                zipFile.close();
            } catch (IOException e10) {
                e = e10;
                if (zipFile != null) {
                    try {
                        zipFile.close();
                    } catch (IOException e11) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(e, e11);
                    }
                }
                throw e;
            }
        } catch (IOException e12) {
            e = e12;
            zipFile = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final Set m6661b(AbstractC1226u abstractC1226u) throws IllegalAccessException, IOException, InvocationTargetException {
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        HashSet hashSet = new HashSet();
        m6660e(abstractC1226u, new C1214i(this, abstractC1226u, hashSet, atomicBoolean));
        if (atomicBoolean.get()) {
            return hashSet;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final Set m6662c() throws IllegalAccessException, IOException, InvocationTargetException {
        Log.d("SplitCompat", "NativeLibraryExtractor: synchronizing native libraries");
        Set<AbstractC1226u> setM6646j = this.f5053a.m6646j();
        for (String str : this.f5053a.m6644h()) {
            Iterator it = setM6646j.iterator();
            do {
                if (!it.hasNext()) {
                    Log.i("SplitCompat", String.format("NativeLibraryExtractor: extracted split '%s' has no corresponding split; deleting", str));
                    this.f5053a.m6648n(str);
                    break;
                }
            } while (!((AbstractC1226u) it.next()).mo6629b().equals(str));
        }
        HashSet hashSet = new HashSet();
        for (AbstractC1226u abstractC1226u : setM6646j) {
            HashSet hashSet2 = new HashSet();
            m6660e(abstractC1226u, new C1215j(this, hashSet2, abstractC1226u));
            for (File file : this.f5053a.m6645i(abstractC1226u.mo6629b())) {
                if (!hashSet2.contains(file)) {
                    Log.i("SplitCompat", String.format("NativeLibraryExtractor: file '%s' found in split '%s' that is not in the split file '%s'; removing", file.getAbsolutePath(), abstractC1226u.mo6629b(), abstractC1226u.mo6628a().getAbsolutePath()));
                    this.f5053a.m6649o(file);
                }
            }
            hashSet.addAll(hashSet2);
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: f */
    public final void m6663f(AbstractC1226u abstractC1226u, Set set, InterfaceC1218m interfaceC1218m) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C1219n c1219n = (C1219n) it.next();
            File fileM6639c = this.f5053a.m6639c(abstractC1226u.mo6629b(), c1219n.f5050a);
            boolean z10 = false;
            if (fileM6639c.exists() && fileM6639c.length() == c1219n.f5051b.getSize() && C1211f.m6633p(fileM6639c)) {
                z10 = true;
            }
            interfaceC1218m.mo6656a(c1219n, fileM6639c, z10);
        }
    }
}
