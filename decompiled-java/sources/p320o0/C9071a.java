package p320o0;

import android.media.CamcorderProfile;
import android.media.EncoderProfiles;
import android.os.Build;
import p144g0.C5555r1;
import p297n0.InterfaceC8442a2;

/* JADX INFO: renamed from: o0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C9071a {
    /* JADX INFO: renamed from: a */
    public static InterfaceC8442a2 m37088a(CamcorderProfile camcorderProfile) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            C5555r1.m25300l("EncoderProfilesProxyCompat", "Should use from(EncoderProfiles) on API " + i10 + "instead. CamcorderProfile is deprecated on API 31.");
        }
        return C9074d.m37096a(camcorderProfile);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC8442a2 m37089b(EncoderProfiles encoderProfiles) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            return C9073c.m37093a(encoderProfiles);
        }
        if (i10 >= 31) {
            return C9072b.m37090a(encoderProfiles);
        }
        throw new RuntimeException("Unable to call from(EncoderProfiles) on API " + i10 + ". Version 31 or higher required.");
    }
}
