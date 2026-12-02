package p297n0;

import android.util.Size;
import java.util.Map;

/* JADX INFO: renamed from: n0.t */
/* JADX INFO: loaded from: classes.dex */
public final class C8544t extends AbstractC8568x3 {

    /* JADX INFO: renamed from: a */
    public final Size f32652a;

    /* JADX INFO: renamed from: b */
    public final Map<Integer, Size> f32653b;

    /* JADX INFO: renamed from: c */
    public final Size f32654c;

    /* JADX INFO: renamed from: d */
    public final Map<Integer, Size> f32655d;

    /* JADX INFO: renamed from: e */
    public final Size f32656e;

    /* JADX INFO: renamed from: f */
    public final Map<Integer, Size> f32657f;

    /* JADX INFO: renamed from: g */
    public final Map<Integer, Size> f32658g;

    /* JADX INFO: renamed from: h */
    public final Map<Integer, Size> f32659h;

    /* JADX INFO: renamed from: i */
    public final Map<Integer, Size> f32660i;

    public C8544t(Size size, Map<Integer, Size> map, Size size2, Map<Integer, Size> map2, Size size3, Map<Integer, Size> map3, Map<Integer, Size> map4, Map<Integer, Size> map5, Map<Integer, Size> map6) {
        if (size == null) {
            throw new NullPointerException("Null analysisSize");
        }
        this.f32652a = size;
        if (map == null) {
            throw new NullPointerException("Null s720pSizeMap");
        }
        this.f32653b = map;
        if (size2 == null) {
            throw new NullPointerException("Null previewSize");
        }
        this.f32654c = size2;
        if (map2 == null) {
            throw new NullPointerException("Null s1440pSizeMap");
        }
        this.f32655d = map2;
        if (size3 == null) {
            throw new NullPointerException("Null recordSize");
        }
        this.f32656e = size3;
        if (map3 == null) {
            throw new NullPointerException("Null maximumSizeMap");
        }
        this.f32657f = map3;
        if (map4 == null) {
            throw new NullPointerException("Null maximum4x3SizeMap");
        }
        this.f32658g = map4;
        if (map5 == null) {
            throw new NullPointerException("Null maximum16x9SizeMap");
        }
        this.f32659h = map5;
        if (map6 == null) {
            throw new NullPointerException("Null ultraMaximumSizeMap");
        }
        this.f32660i = map6;
    }

    @Override // p297n0.AbstractC8568x3
    /* JADX INFO: renamed from: b */
    public Size mo35129b() {
        return this.f32652a;
    }

    @Override // p297n0.AbstractC8568x3
    /* JADX INFO: renamed from: d */
    public Map<Integer, Size> mo35130d() {
        return this.f32659h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC8568x3) {
            AbstractC8568x3 abstractC8568x3 = (AbstractC8568x3) obj;
            if (this.f32652a.equals(abstractC8568x3.mo35129b()) && this.f32653b.equals(abstractC8568x3.mo35136n()) && this.f32654c.equals(abstractC8568x3.mo35133i()) && this.f32655d.equals(abstractC8568x3.mo35135l()) && this.f32656e.equals(abstractC8568x3.mo35134j()) && this.f32657f.equals(abstractC8568x3.mo35132h()) && this.f32658g.equals(abstractC8568x3.mo35131f()) && this.f32659h.equals(abstractC8568x3.mo35130d()) && this.f32660i.equals(abstractC8568x3.mo35137p())) {
                return true;
            }
        }
        return false;
    }

    @Override // p297n0.AbstractC8568x3
    /* JADX INFO: renamed from: f */
    public Map<Integer, Size> mo35131f() {
        return this.f32658g;
    }

    @Override // p297n0.AbstractC8568x3
    /* JADX INFO: renamed from: h */
    public Map<Integer, Size> mo35132h() {
        return this.f32657f;
    }

    public int hashCode() {
        return ((((((((((((((((this.f32652a.hashCode() ^ 1000003) * 1000003) ^ this.f32653b.hashCode()) * 1000003) ^ this.f32654c.hashCode()) * 1000003) ^ this.f32655d.hashCode()) * 1000003) ^ this.f32656e.hashCode()) * 1000003) ^ this.f32657f.hashCode()) * 1000003) ^ this.f32658g.hashCode()) * 1000003) ^ this.f32659h.hashCode()) * 1000003) ^ this.f32660i.hashCode();
    }

    @Override // p297n0.AbstractC8568x3
    /* JADX INFO: renamed from: i */
    public Size mo35133i() {
        return this.f32654c;
    }

    @Override // p297n0.AbstractC8568x3
    /* JADX INFO: renamed from: j */
    public Size mo35134j() {
        return this.f32656e;
    }

    @Override // p297n0.AbstractC8568x3
    /* JADX INFO: renamed from: l */
    public Map<Integer, Size> mo35135l() {
        return this.f32655d;
    }

    @Override // p297n0.AbstractC8568x3
    /* JADX INFO: renamed from: n */
    public Map<Integer, Size> mo35136n() {
        return this.f32653b;
    }

    @Override // p297n0.AbstractC8568x3
    /* JADX INFO: renamed from: p */
    public Map<Integer, Size> mo35137p() {
        return this.f32660i;
    }

    public String toString() {
        return "SurfaceSizeDefinition{analysisSize=" + this.f32652a + ", s720pSizeMap=" + this.f32653b + ", previewSize=" + this.f32654c + ", s1440pSizeMap=" + this.f32655d + ", recordSize=" + this.f32656e + ", maximumSizeMap=" + this.f32657f + ", maximum4x3SizeMap=" + this.f32658g + ", maximum16x9SizeMap=" + this.f32659h + ", ultraMaximumSizeMap=" + this.f32660i + "}";
    }
}
