package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import p297n0.InterfaceC8479g3;

/* JADX INFO: loaded from: classes.dex */
public class PreviewPixelHDRnetQuirk implements InterfaceC8479g3 {

    /* JADX INFO: renamed from: a */
    public static final List<String> f1450a = Arrays.asList("sunfish", "bramble", "redfin", "barbet");

    /* JADX INFO: renamed from: g */
    public static boolean m1380g() {
        return "Google".equals(Build.MANUFACTURER) && f1450a.contains(Build.DEVICE.toLowerCase(Locale.getDefault()));
    }
}
