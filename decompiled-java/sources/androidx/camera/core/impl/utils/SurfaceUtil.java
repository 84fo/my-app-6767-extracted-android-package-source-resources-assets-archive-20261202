package androidx.camera.core.impl.utils;

import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public class SurfaceUtil {

    /* JADX INFO: renamed from: androidx.camera.core.impl.utils.SurfaceUtil$a */
    public static class C0301a {

        /* JADX INFO: renamed from: a */
        public int f1507a = 0;

        /* JADX INFO: renamed from: b */
        public int f1508b = 0;

        /* JADX INFO: renamed from: c */
        public int f1509c = 0;
    }

    static {
        System.loadLibrary("surface_util_jni");
    }

    /* JADX INFO: renamed from: a */
    public static C0301a m1474a(Surface surface) {
        int[] iArrNativeGetSurfaceInfo = nativeGetSurfaceInfo(surface);
        C0301a c0301a = new C0301a();
        c0301a.f1507a = iArrNativeGetSurfaceInfo[0];
        c0301a.f1508b = iArrNativeGetSurfaceInfo[1];
        c0301a.f1509c = iArrNativeGetSurfaceInfo[2];
        return c0301a;
    }

    private static native int[] nativeGetSurfaceInfo(Surface surface);
}
