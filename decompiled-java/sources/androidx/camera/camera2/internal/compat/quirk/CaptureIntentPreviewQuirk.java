package androidx.camera.camera2.internal.compat.quirk;

import java.util.Iterator;
import p297n0.C8503k3;
import p297n0.InterfaceC8479g3;

/* JADX INFO: loaded from: classes.dex */
public interface CaptureIntentPreviewQuirk extends InterfaceC8479g3 {
    /* JADX INFO: renamed from: d */
    static boolean m1292d(C8503k3 c8503k3) {
        Iterator it = c8503k3.m34949c(CaptureIntentPreviewQuirk.class).iterator();
        while (it.hasNext()) {
            if (((CaptureIntentPreviewQuirk) it.next()).mo1281b()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    default boolean mo1281b() {
        return true;
    }
}
