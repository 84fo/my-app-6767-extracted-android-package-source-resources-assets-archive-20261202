package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import com.appsflyer.sdk_base.referrer.Payload;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import p144g0.AbstractC5576w2;
import p144g0.C5488a2;
import p144g0.C5507f1;
import p297n0.InterfaceC8479g3;
import p297n0.InterfaceC8492i4;
import p297n0.InterfaceC8498j4;

/* JADX INFO: loaded from: classes.dex */
public final class ImageCaptureFailedForSpecificCombinationQuirk implements InterfaceC8479g3 {

    /* JADX INFO: renamed from: a */
    public static final Set<String> f1511a = new HashSet(Arrays.asList("pixel 4a", "pixel 4a (5g)", "pixel 5", "pixel 5a"));

    /* JADX INFO: renamed from: g */
    public static boolean m1477g() {
        return "oneplus".equalsIgnoreCase(Build.BRAND) && "cph2583".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m1478h() {
        return Payload.SOURCE_GOOGLE.equalsIgnoreCase(Build.BRAND) && f1511a.contains(Build.MODEL.toLowerCase());
    }

    /* JADX INFO: renamed from: j */
    public static boolean m1479j() {
        return m1477g() || m1478h();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m1480i(Collection<AbstractC5576w2> collection) {
        if (collection.size() != 3) {
            return false;
        }
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        for (AbstractC5576w2 abstractC5576w2 : collection) {
            if (abstractC5576w2 instanceof C5488a2) {
                z10 = true;
            } else if (abstractC5576w2 instanceof C5507f1) {
                z12 = true;
            } else if (abstractC5576w2.m25435l().mo34737a(InterfaceC8492i4.f32464G)) {
                z11 = abstractC5576w2.m25435l().mo34921X() == InterfaceC8498j4.b.VIDEO_CAPTURE;
            }
        }
        return z10 && z11 && z12;
    }

    /* JADX INFO: renamed from: k */
    public boolean m1481k(String str, Collection<AbstractC5576w2> collection) {
        if (m1477g()) {
            return m1482l(str, collection);
        }
        if (m1478h()) {
            return m1483m(str, collection);
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m1482l(String str, Collection<AbstractC5576w2> collection) {
        return str.equals("1") && m1480i(collection);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m1483m(String str, Collection<AbstractC5576w2> collection) {
        return str.equals("1") && m1480i(collection);
    }
}
