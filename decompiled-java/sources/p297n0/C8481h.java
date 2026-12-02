package p297n0;

import android.util.Range;
import android.util.Size;
import java.util.List;
import p144g0.C5526k0;

/* JADX INFO: renamed from: n0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C8481h extends AbstractC8475g {

    /* JADX INFO: renamed from: a */
    public final SurfaceConfig f32407a;

    /* JADX INFO: renamed from: b */
    public final int f32408b;

    /* JADX INFO: renamed from: c */
    public final Size f32409c;

    /* JADX INFO: renamed from: d */
    public final C5526k0 f32410d;

    /* JADX INFO: renamed from: e */
    public final List<InterfaceC8498j4.b> f32411e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC8516n1 f32412f;

    /* JADX INFO: renamed from: g */
    public final int f32413g;

    /* JADX INFO: renamed from: h */
    public final Range<Integer> f32414h;

    /* JADX INFO: renamed from: i */
    public final boolean f32415i;

    public C8481h(SurfaceConfig surfaceConfig, int i10, Size size, C5526k0 c5526k0, List<InterfaceC8498j4.b> list, InterfaceC8516n1 interfaceC8516n1, int i11, Range<Integer> range, boolean z10) {
        if (surfaceConfig == null) {
            throw new NullPointerException("Null surfaceConfig");
        }
        this.f32407a = surfaceConfig;
        this.f32408b = i10;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f32409c = size;
        if (c5526k0 == null) {
            throw new NullPointerException("Null dynamicRange");
        }
        this.f32410d = c5526k0;
        if (list == null) {
            throw new NullPointerException("Null captureTypes");
        }
        this.f32411e = list;
        this.f32412f = interfaceC8516n1;
        this.f32413g = i11;
        if (range == null) {
            throw new NullPointerException("Null targetFrameRate");
        }
        this.f32414h = range;
        this.f32415i = z10;
    }

    @Override // p297n0.AbstractC8475g
    /* JADX INFO: renamed from: b */
    public List<InterfaceC8498j4.b> mo34809b() {
        return this.f32411e;
    }

    @Override // p297n0.AbstractC8475g
    /* JADX INFO: renamed from: c */
    public C5526k0 mo34810c() {
        return this.f32410d;
    }

    @Override // p297n0.AbstractC8475g
    /* JADX INFO: renamed from: d */
    public int mo34811d() {
        return this.f32408b;
    }

    @Override // p297n0.AbstractC8475g
    /* JADX INFO: renamed from: e */
    public InterfaceC8516n1 mo34812e() {
        return this.f32412f;
    }

    public boolean equals(Object obj) {
        InterfaceC8516n1 interfaceC8516n1;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC8475g) {
            AbstractC8475g abstractC8475g = (AbstractC8475g) obj;
            if (this.f32407a.equals(abstractC8475g.mo34815h()) && this.f32408b == abstractC8475g.mo34811d() && this.f32409c.equals(abstractC8475g.mo34814g()) && this.f32410d.equals(abstractC8475g.mo34810c()) && this.f32411e.equals(abstractC8475g.mo34809b()) && ((interfaceC8516n1 = this.f32412f) != null ? interfaceC8516n1.equals(abstractC8475g.mo34812e()) : abstractC8475g.mo34812e() == null) && this.f32413g == abstractC8475g.mo34813f() && this.f32414h.equals(abstractC8475g.mo34816i()) && this.f32415i == abstractC8475g.mo34817j()) {
                return true;
            }
        }
        return false;
    }

    @Override // p297n0.AbstractC8475g
    /* JADX INFO: renamed from: f */
    public int mo34813f() {
        return this.f32413g;
    }

    @Override // p297n0.AbstractC8475g
    /* JADX INFO: renamed from: g */
    public Size mo34814g() {
        return this.f32409c;
    }

    @Override // p297n0.AbstractC8475g
    /* JADX INFO: renamed from: h */
    public SurfaceConfig mo34815h() {
        return this.f32407a;
    }

    public int hashCode() {
        int iHashCode = (((((((((this.f32407a.hashCode() ^ 1000003) * 1000003) ^ this.f32408b) * 1000003) ^ this.f32409c.hashCode()) * 1000003) ^ this.f32410d.hashCode()) * 1000003) ^ this.f32411e.hashCode()) * 1000003;
        InterfaceC8516n1 interfaceC8516n1 = this.f32412f;
        return ((((((iHashCode ^ (interfaceC8516n1 == null ? 0 : interfaceC8516n1.hashCode())) * 1000003) ^ this.f32413g) * 1000003) ^ this.f32414h.hashCode()) * 1000003) ^ (this.f32415i ? 1231 : 1237);
    }

    @Override // p297n0.AbstractC8475g
    /* JADX INFO: renamed from: i */
    public Range<Integer> mo34816i() {
        return this.f32414h;
    }

    @Override // p297n0.AbstractC8475g
    /* JADX INFO: renamed from: j */
    public boolean mo34817j() {
        return this.f32415i;
    }

    public String toString() {
        return "AttachedSurfaceInfo{surfaceConfig=" + this.f32407a + ", imageFormat=" + this.f32408b + ", size=" + this.f32409c + ", dynamicRange=" + this.f32410d + ", captureTypes=" + this.f32411e + ", implementationOptions=" + this.f32412f + ", sessionType=" + this.f32413g + ", targetFrameRate=" + this.f32414h + ", strictFrameRateRequired=" + this.f32415i + "}";
    }
}
