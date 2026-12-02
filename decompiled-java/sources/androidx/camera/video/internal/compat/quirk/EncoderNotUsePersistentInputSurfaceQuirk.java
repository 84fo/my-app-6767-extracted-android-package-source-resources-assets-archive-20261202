package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import java.util.Arrays;
import java.util.List;
import p297n0.InterfaceC8479g3;

/* JADX INFO: loaded from: classes.dex */
public class EncoderNotUsePersistentInputSurfaceQuirk implements InterfaceC8479g3 {

    /* JADX INFO: renamed from: a */
    public static final List<String> f1521a = Arrays.asList("SM-N9208", "SM-G920V");

    /* JADX INFO: renamed from: g */
    public static boolean m1525g() {
        return f1521a.contains(Build.MODEL.toUpperCase());
    }
}
