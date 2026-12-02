package p433s0;

/* JADX INFO: renamed from: s0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C10853a extends AbstractC10860h {

    /* JADX INFO: renamed from: a */
    public final float f40215a;

    /* JADX INFO: renamed from: b */
    public final float f40216b;

    /* JADX INFO: renamed from: c */
    public final float f40217c;

    /* JADX INFO: renamed from: d */
    public final float f40218d;

    public C10853a(float f10, float f11, float f12, float f13) {
        this.f40215a = f10;
        this.f40216b = f11;
        this.f40217c = f12;
        this.f40218d = f13;
    }

    @Override // p433s0.AbstractC10860h, p144g0.InterfaceC5588z2
    /* JADX INFO: renamed from: a */
    public float mo25488a() {
        return this.f40216b;
    }

    @Override // p433s0.AbstractC10860h, p144g0.InterfaceC5588z2
    /* JADX INFO: renamed from: b */
    public float mo25489b() {
        return this.f40218d;
    }

    @Override // p433s0.AbstractC10860h, p144g0.InterfaceC5588z2
    /* JADX INFO: renamed from: c */
    public float mo25490c() {
        return this.f40217c;
    }

    @Override // p433s0.AbstractC10860h, p144g0.InterfaceC5588z2
    /* JADX INFO: renamed from: d */
    public float mo25491d() {
        return this.f40215a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC10860h) {
            AbstractC10860h abstractC10860h = (AbstractC10860h) obj;
            if (Float.floatToIntBits(this.f40215a) == Float.floatToIntBits(abstractC10860h.mo25491d()) && Float.floatToIntBits(this.f40216b) == Float.floatToIntBits(abstractC10860h.mo25488a()) && Float.floatToIntBits(this.f40217c) == Float.floatToIntBits(abstractC10860h.mo25490c()) && Float.floatToIntBits(this.f40218d) == Float.floatToIntBits(abstractC10860h.mo25489b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((Float.floatToIntBits(this.f40215a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f40216b)) * 1000003) ^ Float.floatToIntBits(this.f40217c)) * 1000003) ^ Float.floatToIntBits(this.f40218d);
    }

    public String toString() {
        return "ImmutableZoomState{zoomRatio=" + this.f40215a + ", maxZoomRatio=" + this.f40216b + ", minZoomRatio=" + this.f40217c + ", linearZoom=" + this.f40218d + "}";
    }
}
