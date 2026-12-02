package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import p297n0.InterfaceC8479g3;

/* JADX INFO: loaded from: classes.dex */
public class RepeatingStreamConstraintForVideoRecordingQuirk implements InterfaceC8479g3 {
    /* JADX INFO: renamed from: g */
    public static boolean m1389g() {
        return "Huawei".equalsIgnoreCase(Build.BRAND) && "mha-l29".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m1390h() {
        return m1389g();
    }
}
