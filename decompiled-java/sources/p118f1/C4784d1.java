package p118f1;

import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p144g0.C5526k0;
import p144g0.C5555r1;
import p160h1.AbstractC6082i;
import p160h1.C6075b;
import p160h1.C6078e;
import p160h1.C6081h;
import p234k1.C6944c;
import p283m1.InterfaceC7845r1;
import p297n0.C8503k3;
import p297n0.C8571y1;
import p297n0.InterfaceC8520o0;
import p297n0.InterfaceC8576z1;
import p321o1.C9077c;
import p321o1.C9078d;
import p321o1.C9079e;
import p321o1.C9080f;
import p549x2.C12778g;

/* JADX INFO: renamed from: f1.d1 */
/* JADX INFO: loaded from: classes.dex */
public class C4784d1 implements InterfaceC4796h1 {

    /* JADX INFO: renamed from: b */
    public final InterfaceC8576z1 f19160b;

    /* JADX INFO: renamed from: c */
    public final boolean f19161c;

    /* JADX INFO: renamed from: d */
    public final int f19162d;

    /* JADX INFO: renamed from: e */
    public final Map<C5526k0, C4815o> f19163e = new HashMap();

    /* JADX INFO: renamed from: f */
    public final Map<C5526k0, C4815o> f19164f = new HashMap();

    public C4784d1(int i10, InterfaceC8520o0 interfaceC8520o0, int i11, InterfaceC7845r1.a aVar) {
        C12778g.m48582b(i10 == 0 || i10 == 1, "Not a supported video capabilities source: " + i10);
        int i12 = i11 == 2 ? 2 : 1;
        this.f19162d = i12;
        this.f19160b = m22672h(i10, interfaceC8520o0, aVar, i12);
        for (C5526k0 c5526k0 : interfaceC8520o0.mo34757c()) {
            C4815o c4815o = new C4815o(new C6078e(this.f19160b, c5526k0), this.f19162d);
            if (!c4815o.m22740g().isEmpty()) {
                this.f19163e.put(c5526k0, c4815o);
            }
        }
        this.f19161c = interfaceC8520o0.mo34766o();
    }

    /* JADX INFO: renamed from: h */
    public static InterfaceC8576z1 m22672h(int i10, InterfaceC8520o0 interfaceC8520o0, InterfaceC7845r1.a aVar, int i11) {
        InterfaceC7845r1.a aVar2;
        InterfaceC8576z1 interfaceC8576z1Mo34772x = interfaceC8520o0.mo34772x();
        if (i11 == 2) {
            return !interfaceC8520o0.mo34769s() ? InterfaceC8576z1.f32802a : interfaceC8576z1Mo34772x;
        }
        if (!C4815o.m22735b(interfaceC8576z1Mo34772x, i11)) {
            C5555r1.m25300l("RecorderVideoCapabilities", "Camera EncoderProfilesProvider doesn't contain any supported Quality.");
            interfaceC8576z1Mo34772x = new C9077c(interfaceC8520o0, Arrays.asList(C4842x.f19461c, C4842x.f19460b, C4842x.f19459a), aVar);
        }
        C8503k3 c8503k3M29108c = C6944c.m29108c();
        InterfaceC8576z1 c9078d = new C9078d(interfaceC8576z1Mo34772x, c8503k3M29108c, interfaceC8520o0, aVar);
        if (i10 == 1) {
            aVar2 = aVar;
            c9078d = new C6081h(c9078d, C4842x.m22992b(), Collections.singleton(C5526k0.f21669d), interfaceC8520o0.mo34764m(34), aVar2);
        } else {
            aVar2 = aVar;
        }
        InterfaceC8576z1 c9079e = new C9079e(c9078d, c8503k3M29108c);
        if (m22673i(interfaceC8520o0)) {
            c9079e = new C6075b(c9079e, aVar2);
        }
        return new C9080f(c9079e, interfaceC8520o0, c8503k3M29108c);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m22673i(InterfaceC8520o0 interfaceC8520o0) {
        for (C5526k0 c5526k0 : interfaceC8520o0.mo34757c()) {
            Integer numValueOf = Integer.valueOf(c5526k0.m25245b());
            int iM25244a = c5526k0.m25244a();
            if (numValueOf.equals(3) && iM25244a == 10) {
                return true;
            }
        }
        return false;
    }

    @Override // p118f1.InterfaceC4796h1
    /* JADX INFO: renamed from: a */
    public C4842x mo22674a(Size size, C5526k0 c5526k0) {
        C4815o c4815oM22680g = m22680g(c5526k0);
        return c4815oM22680g == null ? C4842x.f19465g : c4815oM22680g.m22737d(size);
    }

    @Override // p118f1.InterfaceC4796h1
    /* JADX INFO: renamed from: b */
    public AbstractC6082i mo22675b(Size size, C5526k0 c5526k0) {
        C4815o c4815oM22680g = m22680g(c5526k0);
        if (c4815oM22680g == null) {
            return null;
        }
        return c4815oM22680g.m22736c(size);
    }

    @Override // p118f1.InterfaceC4796h1
    /* JADX INFO: renamed from: c */
    public Set<C5526k0> mo22676c() {
        return this.f19163e.keySet();
    }

    @Override // p118f1.InterfaceC4796h1
    /* JADX INFO: renamed from: d */
    public AbstractC6082i mo22677d(C4842x c4842x, C5526k0 c5526k0) {
        C4815o c4815oM22680g = m22680g(c5526k0);
        if (c4815oM22680g == null) {
            return null;
        }
        return c4815oM22680g.m22739f(c4842x);
    }

    @Override // p118f1.InterfaceC4796h1
    /* JADX INFO: renamed from: e */
    public List<C4842x> mo22678e(C5526k0 c5526k0) {
        C4815o c4815oM22680g = m22680g(c5526k0);
        return c4815oM22680g == null ? new ArrayList() : c4815oM22680g.m22740g();
    }

    /* JADX INFO: renamed from: f */
    public final C4815o m22679f(C5526k0 c5526k0) {
        if (C8571y1.m35260c(c5526k0, mo22676c())) {
            return new C4815o(new C6078e(this.f19160b, c5526k0), this.f19162d);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final C4815o m22680g(C5526k0 c5526k0) {
        if (c5526k0.m25247e()) {
            return this.f19163e.get(c5526k0);
        }
        if (this.f19164f.containsKey(c5526k0)) {
            return this.f19164f.get(c5526k0);
        }
        C4815o c4815oM22679f = m22679f(c5526k0);
        this.f19164f.put(c5526k0, c4815oM22679f);
        return c4815oM22679f;
    }
}
