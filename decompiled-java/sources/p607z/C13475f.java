package p607z;

import android.util.Range;

/* JADX INFO: renamed from: z.f */
/* JADX INFO: loaded from: classes.dex */
public final class C13475f extends C13489g5.d {

    /* JADX INFO: renamed from: a */
    public final int f49091a;

    /* JADX INFO: renamed from: b */
    public final boolean f49092b;

    /* JADX INFO: renamed from: c */
    public final int f49093c;

    /* JADX INFO: renamed from: d */
    public final boolean f49094d;

    /* JADX INFO: renamed from: e */
    public final boolean f49095e;

    /* JADX INFO: renamed from: f */
    public final boolean f49096f;

    /* JADX INFO: renamed from: g */
    public final boolean f49097g;

    /* JADX INFO: renamed from: h */
    public final boolean f49098h;

    /* JADX INFO: renamed from: i */
    public final Range<Integer> f49099i;

    /* JADX INFO: renamed from: j */
    public final boolean f49100j;

    public C13475f(int i10, boolean z10, int i11, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, Range<Integer> range, boolean z16) {
        this.f49091a = i10;
        this.f49092b = z10;
        this.f49093c = i11;
        this.f49094d = z11;
        this.f49095e = z12;
        this.f49096f = z13;
        this.f49097g = z14;
        this.f49098h = z15;
        if (range == null) {
            throw new NullPointerException("Null getTargetFpsRange");
        }
        this.f49099i = range;
        this.f49100j = z16;
    }

    @Override // p607z.C13489g5.d
    /* JADX INFO: renamed from: a */
    public int mo51226a() {
        return this.f49091a;
    }

    @Override // p607z.C13489g5.d
    /* JADX INFO: renamed from: b */
    public int mo51227b() {
        return this.f49093c;
    }

    @Override // p607z.C13489g5.d
    /* JADX INFO: renamed from: c */
    public Range<Integer> mo51228c() {
        return this.f49099i;
    }

    @Override // p607z.C13489g5.d
    /* JADX INFO: renamed from: d */
    public boolean mo51229d() {
        return this.f49092b;
    }

    @Override // p607z.C13489g5.d
    /* JADX INFO: renamed from: e */
    public boolean mo51230e() {
        return this.f49097g;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C13489g5.d) {
            C13489g5.d dVar = (C13489g5.d) obj;
            if (this.f49091a == dVar.mo51226a() && this.f49092b == dVar.mo51229d() && this.f49093c == dVar.mo51227b() && this.f49094d == dVar.mo51232g() && this.f49095e == dVar.mo51234i() && this.f49096f == dVar.mo51231f() && this.f49097g == dVar.mo51230e() && this.f49098h == dVar.mo51235k() && this.f49099i.equals(dVar.mo51228c()) && this.f49100j == dVar.mo51233h()) {
                return true;
            }
        }
        return false;
    }

    @Override // p607z.C13489g5.d
    /* JADX INFO: renamed from: f */
    public boolean mo51231f() {
        return this.f49096f;
    }

    @Override // p607z.C13489g5.d
    /* JADX INFO: renamed from: g */
    public boolean mo51232g() {
        return this.f49094d;
    }

    @Override // p607z.C13489g5.d
    /* JADX INFO: renamed from: h */
    public boolean mo51233h() {
        return this.f49100j;
    }

    public int hashCode() {
        return ((((((((((((((((((this.f49091a ^ 1000003) * 1000003) ^ (this.f49092b ? 1231 : 1237)) * 1000003) ^ this.f49093c) * 1000003) ^ (this.f49094d ? 1231 : 1237)) * 1000003) ^ (this.f49095e ? 1231 : 1237)) * 1000003) ^ (this.f49096f ? 1231 : 1237)) * 1000003) ^ (this.f49097g ? 1231 : 1237)) * 1000003) ^ (this.f49098h ? 1231 : 1237)) * 1000003) ^ this.f49099i.hashCode()) * 1000003) ^ (this.f49100j ? 1231 : 1237);
    }

    @Override // p607z.C13489g5.d
    /* JADX INFO: renamed from: i */
    public boolean mo51234i() {
        return this.f49095e;
    }

    @Override // p607z.C13489g5.d
    /* JADX INFO: renamed from: k */
    public boolean mo51235k() {
        return this.f49098h;
    }

    public String toString() {
        return "FeatureSettings{getCameraMode=" + this.f49091a + ", hasVideoCapture=" + this.f49092b + ", getRequiredMaxBitDepth=" + this.f49093c + ", isPreviewStabilizationOn=" + this.f49094d + ", isUltraHdrOn=" + this.f49095e + ", isHighSpeedOn=" + this.f49096f + ", isFeatureComboInvocation=" + this.f49097g + ", requiresFeatureComboQuery=" + this.f49098h + ", getTargetFpsRange=" + this.f49099i + ", isStrictFpsRequired=" + this.f49100j + "}";
    }
}
