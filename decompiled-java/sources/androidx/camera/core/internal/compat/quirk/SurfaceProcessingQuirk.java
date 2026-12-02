package androidx.camera.core.internal.compat.quirk;

import java.util.Iterator;
import p297n0.C8503k3;
import p297n0.InterfaceC8479g3;

/* JADX INFO: loaded from: classes.dex */
public interface SurfaceProcessingQuirk extends InterfaceC8479g3 {
    /* JADX INFO: renamed from: e */
    static boolean m1506e(C8503k3 c8503k3) {
        Iterator it = c8503k3.m34949c(SurfaceProcessingQuirk.class).iterator();
        while (it.hasNext()) {
            if (((SurfaceProcessingQuirk) it.next()).mo1350f()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    default boolean mo1350f() {
        return true;
    }
}
