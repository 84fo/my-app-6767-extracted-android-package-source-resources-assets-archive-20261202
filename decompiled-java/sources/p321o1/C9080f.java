package p321o1;

import androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk;
import androidx.camera.video.internal.compat.quirk.VideoQualityQuirk;
import java.util.HashMap;
import java.util.Map;
import p118f1.C4842x;
import p297n0.C8503k3;
import p297n0.InterfaceC8442a2;
import p297n0.InterfaceC8479g3;
import p297n0.InterfaceC8520o0;
import p297n0.InterfaceC8576z1;

/* JADX INFO: renamed from: o1.f */
/* JADX INFO: loaded from: classes.dex */
public class C9080f implements InterfaceC8576z1 {

    /* JADX INFO: renamed from: f */
    public static final Map<Integer, C4842x> f34562f;

    /* JADX INFO: renamed from: c */
    public final InterfaceC8576z1 f34563c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC8520o0 f34564d;

    /* JADX INFO: renamed from: e */
    public final C8503k3 f34565e;

    static {
        HashMap map = new HashMap();
        f34562f = map;
        map.put(1, C4842x.f19464f);
        map.put(8, C4842x.f19462d);
        map.put(6, C4842x.f19461c);
        map.put(5, C4842x.f19460b);
        map.put(4, C4842x.f19459a);
        map.put(0, C4842x.f19463e);
    }

    public C9080f(InterfaceC8576z1 interfaceC8576z1, InterfaceC8520o0 interfaceC8520o0, C8503k3 c8503k3) {
        this.f34563c = interfaceC8576z1;
        this.f34564d = interfaceC8520o0;
        this.f34565e = c8503k3;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m37121d(InterfaceC8479g3 interfaceC8479g3) {
        return (interfaceC8479g3 instanceof SurfaceProcessingQuirk) && ((SurfaceProcessingQuirk) interfaceC8479g3).mo1350f();
    }

    @Override // p297n0.InterfaceC8576z1
    /* JADX INFO: renamed from: a */
    public boolean mo26583a(int i10) {
        return this.f34563c.mo26583a(i10) && m37122c(i10);
    }

    @Override // p297n0.InterfaceC8576z1
    /* JADX INFO: renamed from: b */
    public InterfaceC8442a2 mo26584b(int i10) {
        if (mo26583a(i10)) {
            return this.f34563c.mo26584b(i10);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m37122c(int i10) {
        C4842x c4842x = f34562f.get(Integer.valueOf(i10));
        if (c4842x == null) {
            return true;
        }
        for (VideoQualityQuirk videoQualityQuirk : this.f34565e.m34949c(VideoQualityQuirk.class)) {
            if (videoQualityQuirk != null && videoQualityQuirk.mo1534c(this.f34564d, c4842x) && !m37121d(videoQualityQuirk)) {
                return false;
            }
        }
        return true;
    }
}
