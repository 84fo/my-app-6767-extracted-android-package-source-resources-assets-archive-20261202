package de;

import java.io.File;
import java.util.Set;

/* JADX INFO: renamed from: de.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C3780z implements InterfaceC3750o {
    /* JADX INFO: renamed from: c */
    public static void m19386c(ClassLoader classLoader, Set set) {
        C3771v.m19382c(classLoader, set, new C3776x());
    }

    /* JADX INFO: renamed from: d */
    public static boolean m19387d(ClassLoader classLoader, File file, File file2, boolean z10) {
        return C3762s.m19376d(classLoader, file, file2, z10, new C3765t(), "path", new C3778y());
    }

    @Override // de.InterfaceC3750o
    /* JADX INFO: renamed from: a */
    public final boolean mo19260a(ClassLoader classLoader, File file, File file2, boolean z10) {
        return m19387d(classLoader, file, file2, z10);
    }

    @Override // de.InterfaceC3750o
    /* JADX INFO: renamed from: b */
    public final void mo19261b(ClassLoader classLoader, Set set) {
        m19386c(classLoader, set);
    }
}
