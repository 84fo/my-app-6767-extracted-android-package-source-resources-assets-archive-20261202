package p283m1;

/* JADX INFO: renamed from: m1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C7804e extends AbstractC7842q1 {

    /* JADX INFO: renamed from: f */
    public final int f29599f;

    /* JADX INFO: renamed from: g */
    public final int f29600g;

    /* JADX INFO: renamed from: h */
    public final int f29601h;

    public C7804e(int i10, int i11, int i12) {
        this.f29599f = i10;
        this.f29600g = i11;
        this.f29601h = i12;
    }

    @Override // p283m1.AbstractC7842q1
    /* JADX INFO: renamed from: b */
    public int mo32163b() {
        return this.f29601h;
    }

    @Override // p283m1.AbstractC7842q1
    /* JADX INFO: renamed from: c */
    public int mo32164c() {
        return this.f29599f;
    }

    @Override // p283m1.AbstractC7842q1
    /* JADX INFO: renamed from: d */
    public int mo32165d() {
        return this.f29600g;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC7842q1) {
            AbstractC7842q1 abstractC7842q1 = (AbstractC7842q1) obj;
            if (this.f29599f == abstractC7842q1.mo32164c() && this.f29600g == abstractC7842q1.mo32165d() && this.f29601h == abstractC7842q1.mo32163b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f29599f ^ 1000003) * 1000003) ^ this.f29600g) * 1000003) ^ this.f29601h;
    }

    public String toString() {
        return "VideoEncoderDataSpace{standard=" + this.f29599f + ", transfer=" + this.f29600g + ", range=" + this.f29601h + "}";
    }
}
