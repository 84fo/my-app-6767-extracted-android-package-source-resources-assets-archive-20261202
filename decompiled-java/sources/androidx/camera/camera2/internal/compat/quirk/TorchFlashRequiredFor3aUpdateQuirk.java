package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p001a0.C0008c0;
import p297n0.InterfaceC8479g3;
import p607z.C13618y;

/* JADX INFO: loaded from: classes.dex */
public class TorchFlashRequiredFor3aUpdateQuirk implements InterfaceC8479g3 {

    /* JADX INFO: renamed from: b */
    public static final List<String> f1454b = Arrays.asList("PIXEL 6A", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7A", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO");

    /* JADX INFO: renamed from: a */
    public final C0008c0 f1455a;

    public TorchFlashRequiredFor3aUpdateQuirk(C0008c0 c0008c0) {
        this.f1455a = c0008c0;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m1397g(C0008c0 c0008c0) {
        return m1398h() && m1400k(c0008c0);
    }

    /* JADX INFO: renamed from: h */
    private static boolean m1398h() {
        Iterator<String> it = f1454b.iterator();
        while (it.hasNext()) {
            if (Build.MODEL.toUpperCase(Locale.US).equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m1399i(C0008c0 c0008c0) {
        return Build.VERSION.SDK_INT >= 28 && C13618y.m51753R(c0008c0, 5) == 5;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m1400k(C0008c0 c0008c0) {
        return ((Integer) c0008c0.m9a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m1401l(C0008c0 c0008c0) {
        return m1397g(c0008c0);
    }

    /* JADX INFO: renamed from: j */
    public boolean m1402j() {
        return !m1399i(this.f1455a);
    }
}
