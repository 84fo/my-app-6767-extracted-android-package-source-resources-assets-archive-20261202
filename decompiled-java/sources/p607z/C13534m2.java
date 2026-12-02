package p607z;

import android.media.CamcorderProfile;
import android.media.EncoderProfiles;
import android.os.Build;
import androidx.camera.camera2.internal.compat.quirk.CamcorderProfileResolutionQuirk;
import androidx.camera.camera2.internal.compat.quirk.InvalidVideoProfilesQuirk;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p036c0.C1434e;
import p144g0.C5555r1;
import p297n0.C8503k3;
import p297n0.InterfaceC8442a2;
import p297n0.InterfaceC8576z1;
import p320o0.C9071a;

/* JADX INFO: renamed from: z.m2 */
/* JADX INFO: loaded from: classes.dex */
public class C13534m2 implements InterfaceC8576z1 {

    /* JADX INFO: renamed from: c */
    public final boolean f49332c;

    /* JADX INFO: renamed from: d */
    public final String f49333d;

    /* JADX INFO: renamed from: e */
    public final int f49334e;

    /* JADX INFO: renamed from: f */
    public final Map<Integer, InterfaceC8442a2> f49335f = new HashMap();

    /* JADX INFO: renamed from: g */
    public final C8503k3 f49336g;

    /* JADX INFO: renamed from: z.m2$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static EncoderProfiles m51510a(String str, int i10) {
            return CamcorderProfile.getAll(str, i10);
        }
    }

    public C13534m2(String str, C8503k3 c8503k3) {
        boolean z10;
        int i10;
        this.f49333d = str;
        try {
            i10 = Integer.parseInt(str);
            z10 = true;
        } catch (NumberFormatException unused) {
            C5555r1.m25300l("Camera2EncoderProfilesProvider", "Camera id is not an integer: " + str + ", unable to create Camera2EncoderProfilesProvider");
            z10 = false;
            i10 = -1;
        }
        this.f49332c = z10;
        this.f49334e = i10;
        this.f49336g = c8503k3;
    }

    @Override // p297n0.InterfaceC8576z1
    /* JADX INFO: renamed from: a */
    public boolean mo26583a(int i10) {
        return this.f49332c && mo26584b(i10) != null;
    }

    @Override // p297n0.InterfaceC8576z1
    /* JADX INFO: renamed from: b */
    public InterfaceC8442a2 mo26584b(int i10) {
        InterfaceC8442a2 interfaceC8442a2M51507e = null;
        if (!this.f49332c || !CamcorderProfile.hasProfile(this.f49334e, i10)) {
            return null;
        }
        if (this.f49335f.containsKey(Integer.valueOf(i10))) {
            return this.f49335f.get(Integer.valueOf(i10));
        }
        InterfaceC8442a2 interfaceC8442a2M51508f = m51508f(i10);
        if (interfaceC8442a2M51508f == null || m51509g(interfaceC8442a2M51508f)) {
            interfaceC8442a2M51507e = interfaceC8442a2M51508f;
        } else if (i10 == 1) {
            interfaceC8442a2M51507e = m51506d();
        } else if (i10 == 0) {
            interfaceC8442a2M51507e = m51507e();
        }
        this.f49335f.put(Integer.valueOf(i10), interfaceC8442a2M51507e);
        return interfaceC8442a2M51507e;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC8442a2 m51505c(int i10) {
        CamcorderProfile camcorderProfile;
        try {
            camcorderProfile = CamcorderProfile.get(this.f49334e, i10);
        } catch (RuntimeException e10) {
            C5555r1.m25301m("Camera2EncoderProfilesProvider", "Unable to get CamcorderProfile by quality: " + i10, e10);
            camcorderProfile = null;
        }
        if (camcorderProfile != null) {
            return C9071a.m37088a(camcorderProfile);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC8442a2 m51506d() {
        Iterator<Integer> it = InterfaceC8576z1.f32803b.iterator();
        while (it.hasNext()) {
            InterfaceC8442a2 interfaceC8442a2Mo26584b = mo26584b(it.next().intValue());
            if (interfaceC8442a2Mo26584b != null) {
                return interfaceC8442a2Mo26584b;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC8442a2 m51507e() {
        for (int size = InterfaceC8576z1.f32803b.size() - 1; size >= 0; size--) {
            InterfaceC8442a2 interfaceC8442a2Mo26584b = mo26584b(size);
            if (interfaceC8442a2Mo26584b != null) {
                return interfaceC8442a2Mo26584b;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC8442a2 m51508f(int i10) {
        if (Build.VERSION.SDK_INT >= 31) {
            EncoderProfiles encoderProfilesM51510a = a.m51510a(this.f49333d, i10);
            if (encoderProfilesM51510a == null) {
                return null;
            }
            if (C1434e.m7711b(InvalidVideoProfilesQuirk.class) != null) {
                C5555r1.m25289a("Camera2EncoderProfilesProvider", "EncoderProfiles contains invalid video profiles, use CamcorderProfile to create EncoderProfilesProxy.");
            } else {
                try {
                    return C9071a.m37089b(encoderProfilesM51510a);
                } catch (NullPointerException e10) {
                    C5555r1.m25301m("Camera2EncoderProfilesProvider", "Failed to create EncoderProfilesProxy, EncoderProfiles might  contain invalid video profiles. Use CamcorderProfile instead.", e10);
                }
            }
        }
        return m51505c(i10);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m51509g(InterfaceC8442a2 interfaceC8442a2) {
        CamcorderProfileResolutionQuirk camcorderProfileResolutionQuirk = (CamcorderProfileResolutionQuirk) this.f49336g.m34948b(CamcorderProfileResolutionQuirk.class);
        if (camcorderProfileResolutionQuirk == null) {
            return true;
        }
        List<InterfaceC8442a2.c> listMo26570b = interfaceC8442a2.mo26570b();
        if (listMo26570b.isEmpty()) {
            return true;
        }
        return camcorderProfileResolutionQuirk.m1290g().contains(listMo26570b.get(0).m34711k());
    }
}
