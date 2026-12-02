package p321o1;

import android.util.Size;
import androidx.camera.video.internal.compat.quirk.StretchedVideoResolutionQuirk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import p297n0.C8503k3;
import p297n0.InterfaceC8442a2;
import p297n0.InterfaceC8576z1;

/* JADX INFO: renamed from: o1.e */
/* JADX INFO: loaded from: classes.dex */
public class C9079e implements InterfaceC8576z1 {

    /* JADX INFO: renamed from: c */
    public final InterfaceC8576z1 f34559c;

    /* JADX INFO: renamed from: d */
    public final C8503k3 f34560d;

    /* JADX INFO: renamed from: e */
    public final Map<Integer, InterfaceC8442a2> f34561e = new HashMap();

    public C9079e(InterfaceC8576z1 interfaceC8576z1, C8503k3 c8503k3) {
        this.f34559c = interfaceC8576z1;
        this.f34560d = c8503k3;
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC8442a2.c m37117d(InterfaceC8442a2.c cVar, Size size) {
        return InterfaceC8442a2.c.m34701a(cVar.mo34705e(), cVar.mo34709i(), cVar.mo34703c(), cVar.mo34706f(), size.getWidth(), size.getHeight(), cVar.mo34710j(), cVar.mo34702b(), cVar.mo34704d(), cVar.mo34707g());
    }

    /* JADX INFO: renamed from: f */
    private InterfaceC8442a2 m37118f(int i10) {
        InterfaceC8442a2 interfaceC8442a2M37119c;
        if (this.f34561e.containsKey(Integer.valueOf(i10))) {
            return this.f34561e.get(Integer.valueOf(i10));
        }
        if (this.f34559c.mo26583a(i10)) {
            InterfaceC8442a2 interfaceC8442a2Mo26584b = this.f34559c.mo26584b(i10);
            Objects.requireNonNull(interfaceC8442a2Mo26584b);
            interfaceC8442a2M37119c = interfaceC8442a2Mo26584b;
            Size sizeM37120e = m37120e(i10);
            if (sizeM37120e != null) {
                interfaceC8442a2M37119c = m37119c(interfaceC8442a2M37119c, sizeM37120e);
            }
        } else {
            interfaceC8442a2M37119c = null;
        }
        this.f34561e.put(Integer.valueOf(i10), interfaceC8442a2M37119c);
        return interfaceC8442a2M37119c;
    }

    @Override // p297n0.InterfaceC8576z1
    /* JADX INFO: renamed from: a */
    public boolean mo26583a(int i10) {
        return this.f34559c.mo26583a(i10) && m37118f(i10) != null;
    }

    @Override // p297n0.InterfaceC8576z1
    /* JADX INFO: renamed from: b */
    public InterfaceC8442a2 mo26584b(int i10) {
        return m37118f(i10);
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC8442a2 m37119c(InterfaceC8442a2 interfaceC8442a2, Size size) {
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC8442a2.c> it = interfaceC8442a2.mo26570b().iterator();
        while (it.hasNext()) {
            arrayList.add(m37117d(it.next(), size));
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return InterfaceC8442a2.b.m34700h(interfaceC8442a2.mo26569a(), interfaceC8442a2.mo26571e(), interfaceC8442a2.mo26572f(), arrayList);
    }

    /* JADX INFO: renamed from: e */
    public final Size m37120e(int i10) {
        for (StretchedVideoResolutionQuirk stretchedVideoResolutionQuirk : this.f34560d.m34949c(StretchedVideoResolutionQuirk.class)) {
            if (stretchedVideoResolutionQuirk != null) {
                return stretchedVideoResolutionQuirk.m1585g(i10);
            }
        }
        return null;
    }
}
