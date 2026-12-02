package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import com.appsflyer.sdk_base.referrer.Payload;
import p297n0.InterfaceC8479g3;

/* JADX INFO: loaded from: classes.dex */
public class CaptureSessionShouldUseMrirQuirk implements InterfaceC8479g3 {
    /* JADX INFO: renamed from: g */
    public static boolean m1295g() {
        return Payload.SOURCE_GOOGLE.equalsIgnoreCase(Build.BRAND) && Build.VERSION.SDK_INT >= 35;
    }
}
