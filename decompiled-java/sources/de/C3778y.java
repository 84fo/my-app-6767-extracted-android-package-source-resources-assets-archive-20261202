package de;

import android.util.Log;
import java.io.File;

/* JADX INFO: renamed from: de.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C3778y implements InterfaceC3756q {
    @Override // de.InterfaceC3756q
    /* JADX INFO: renamed from: a */
    public final boolean mo19267a(Object obj, File file, File file2) {
        try {
            return !((Boolean) C3727g0.m19321f(Class.forName("dalvik.system.DexFile"), "isDexOptNeeded", Boolean.class, String.class, file.getPath())).booleanValue();
        } catch (ClassNotFoundException unused) {
            Log.e("SplitCompat", "Unexpected missing dalvik.system.DexFile.");
            return false;
        }
    }
}
