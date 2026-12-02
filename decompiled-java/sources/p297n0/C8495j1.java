package p297n0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import p144g0.C5555r1;
import p144g0.C5569v;

/* JADX INFO: renamed from: n0.j1 */
/* JADX INFO: loaded from: classes.dex */
public final class C8495j1 {

    /* JADX INFO: renamed from: a */
    public static final C5569v f32478a = new C5569v.a().m25362b(2).m25361a();

    /* JADX INFO: renamed from: n0.j1$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static int m34935a(Context context) {
            return context.getDeviceId();
        }
    }

    /* JADX INFO: renamed from: n0.j1$b */
    public static class b extends Exception {

        /* JADX INFO: renamed from: a */
        public final int f32479a;

        public b(String str, int i10, Throwable th2) {
            super(str, th2);
            this.f32479a = i10;
        }

        /* JADX INFO: renamed from: a */
        public int m34936a() {
            return this.f32479a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m34934a(Context context, C8459d1 c8459d1, C5569v c5569v) throws b {
        Integer numM25357d;
        if (Build.VERSION.SDK_INT >= 34 && a.m34935a(context) != 0) {
            C5555r1.m25289a("CameraValidator", "Virtual device with ID: " + a.m34935a(context) + " has " + c8459d1.m34754m().size() + " cameras. Skipping validation.");
            return;
        }
        IllegalArgumentException e10 = null;
        if (c5569v != null) {
            try {
                numM25357d = c5569v.m25357d();
                if (numM25357d == null) {
                    C5555r1.m25300l("CameraValidator", "No lens facing info in the availableCamerasSelector, don't verify the camera lens facing.");
                    return;
                }
            } catch (IllegalStateException e11) {
                C5555r1.m25292d("CameraValidator", "Cannot get lens facing from the availableCamerasSelector don't verify the camera lens facing.", e11);
                return;
            }
        } else {
            numM25357d = null;
        }
        C5555r1.m25289a("CameraValidator", "Verifying camera lens facing on " + Build.DEVICE + ", lensFacingInteger: " + numM25357d);
        PackageManager packageManager = context.getPackageManager();
        int i10 = 0;
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera") && (c5569v == null || numM25357d.intValue() == 1)) {
                C5569v.f21757d.m25360g(c8459d1.m34754m());
                i10 = 1;
            }
        } catch (IllegalArgumentException e12) {
            e10 = e12;
            C5555r1.m25301m("CameraValidator", "Camera LENS_FACING_BACK verification failed", e10);
        }
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera.front") && (c5569v == null || numM25357d.intValue() == 0)) {
                C5569v.f21756c.m25360g(c8459d1.m34754m());
                i10++;
            }
        } catch (IllegalArgumentException e13) {
            e10 = e13;
            C5555r1.m25301m("CameraValidator", "Camera LENS_FACING_FRONT verification failed", e10);
        }
        try {
            f32478a.m25360g(c8459d1.m34754m());
            C5555r1.m25289a("CameraValidator", "Found a LENS_FACING_EXTERNAL camera");
            i10++;
        } catch (IllegalArgumentException unused) {
        }
        if (e10 == null) {
            return;
        }
        C5555r1.m25291c("CameraValidator", "Camera LensFacing verification failed, existing cameras: " + c8459d1.m34754m());
        throw new b("Expected camera missing from device.", i10, e10);
    }
}
