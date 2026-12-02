package p321o1;

import androidx.camera.video.internal.compat.quirk.ExtraSupportedQualityQuirk;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p283m1.InterfaceC7845r1;
import p297n0.C8503k3;
import p297n0.InterfaceC8442a2;
import p297n0.InterfaceC8520o0;
import p297n0.InterfaceC8576z1;
import p549x2.C12778g;

/* JADX INFO: renamed from: o1.d */
/* JADX INFO: loaded from: classes.dex */
public class C9078d implements InterfaceC8576z1 {

    /* JADX INFO: renamed from: c */
    public final InterfaceC8576z1 f34557c;

    /* JADX INFO: renamed from: d */
    public Map<Integer, InterfaceC8442a2> f34558d;

    public C9078d(InterfaceC8576z1 interfaceC8576z1, C8503k3 c8503k3, InterfaceC8520o0 interfaceC8520o0, InterfaceC7845r1.a aVar) {
        this.f34557c = interfaceC8576z1;
        List listM34949c = c8503k3.m34949c(ExtraSupportedQualityQuirk.class);
        if (listM34949c.isEmpty()) {
            return;
        }
        C12778g.m48589i(listM34949c.size() == 1);
        Map<Integer, InterfaceC8442a2> mapM1538g = ((ExtraSupportedQualityQuirk) listM34949c.get(0)).m1538g(interfaceC8520o0, interfaceC8576z1, aVar);
        if (mapM1538g != null) {
            this.f34558d = new HashMap(mapM1538g);
        }
    }

    /* JADX INFO: renamed from: c */
    private InterfaceC8442a2 m37116c(int i10) {
        Map<Integer, InterfaceC8442a2> map = this.f34558d;
        return (map == null || !map.containsKey(Integer.valueOf(i10))) ? this.f34557c.mo26584b(i10) : this.f34558d.get(Integer.valueOf(i10));
    }

    @Override // p297n0.InterfaceC8576z1
    /* JADX INFO: renamed from: a */
    public boolean mo26583a(int i10) {
        return m37116c(i10) != null;
    }

    @Override // p297n0.InterfaceC8576z1
    /* JADX INFO: renamed from: b */
    public InterfaceC8442a2 mo26584b(int i10) {
        return m37116c(i10);
    }
}
