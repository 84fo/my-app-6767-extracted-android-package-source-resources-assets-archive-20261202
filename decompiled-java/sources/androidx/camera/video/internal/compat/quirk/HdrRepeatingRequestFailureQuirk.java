package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import com.appsflyer.sdk_base.referrer.Payload;
import p144g0.C5526k0;
import p297n0.InterfaceC8479g3;

/* JADX INFO: loaded from: classes.dex */
public class HdrRepeatingRequestFailureQuirk implements InterfaceC8479g3 {
    /* JADX INFO: renamed from: g */
    public static boolean m1542g() {
        return Payload.SOURCE_SAMSUNG.equalsIgnoreCase(Build.BRAND) && "pa3q".equalsIgnoreCase(Build.DEVICE);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m1543h() {
        return m1542g();
    }

    /* JADX INFO: renamed from: i */
    public boolean m1544i(C5526k0 c5526k0) {
        return m1542g() && (c5526k0 != C5526k0.f21669d);
    }
}
