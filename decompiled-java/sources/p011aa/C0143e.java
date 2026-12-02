package p011aa;

import dalvik.system.PathClassLoader;

/* JADX INFO: renamed from: aa.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0143e extends PathClassLoader {
    public C0143e(String str, ClassLoader classLoader) {
        super(str, classLoader);
    }

    @Override // java.lang.ClassLoader
    public final Class loadClass(String str, boolean z10) {
        if (!str.startsWith("java.") && !str.startsWith("android.")) {
            try {
                return findClass(str);
            } catch (ClassNotFoundException unused) {
            }
        }
        return super.loadClass(str, z10);
    }
}
