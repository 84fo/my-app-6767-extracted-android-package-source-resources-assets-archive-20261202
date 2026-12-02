package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import java.util.Arrays;
import java.util.List;
import p297n0.InterfaceC8479g3;

/* JADX INFO: loaded from: classes.dex */
public class Nexus4AndroidLTargetAspectRatioQuirk implements InterfaceC8479g3 {

    /* JADX INFO: renamed from: a */
    public static final List<String> f1449a = Arrays.asList("NEXUS 4");

    /* JADX INFO: renamed from: h */
    public static boolean m1375h() {
        "GOOGLE".equalsIgnoreCase(Build.BRAND);
        return false;
    }

    /* JADX INFO: renamed from: g */
    public int m1376g() {
        return 2;
    }
}
