package p297n0;

/* JADX INFO: renamed from: n0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C8499k extends InterfaceC8442a2.a {

    /* JADX INFO: renamed from: a */
    public final int f32488a;

    /* JADX INFO: renamed from: b */
    public final String f32489b;

    /* JADX INFO: renamed from: c */
    public final int f32490c;

    /* JADX INFO: renamed from: d */
    public final int f32491d;

    /* JADX INFO: renamed from: e */
    public final int f32492e;

    /* JADX INFO: renamed from: f */
    public final int f32493f;

    public C8499k(int i10, String str, int i11, int i12, int i13, int i14) {
        this.f32488a = i10;
        if (str == null) {
            throw new NullPointerException("Null mediaType");
        }
        this.f32489b = str;
        this.f32490c = i11;
        this.f32491d = i12;
        this.f32492e = i13;
        this.f32493f = i14;
    }

    @Override // p297n0.InterfaceC8442a2.a
    /* JADX INFO: renamed from: b */
    public int mo34694b() {
        return this.f32490c;
    }

    @Override // p297n0.InterfaceC8442a2.a
    /* JADX INFO: renamed from: c */
    public int mo34695c() {
        return this.f32492e;
    }

    @Override // p297n0.InterfaceC8442a2.a
    /* JADX INFO: renamed from: d */
    public int mo34696d() {
        return this.f32488a;
    }

    @Override // p297n0.InterfaceC8442a2.a
    /* JADX INFO: renamed from: e */
    public String mo34697e() {
        return this.f32489b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC8442a2.a) {
            InterfaceC8442a2.a aVar = (InterfaceC8442a2.a) obj;
            if (this.f32488a == aVar.mo34696d() && this.f32489b.equals(aVar.mo34697e()) && this.f32490c == aVar.mo34694b() && this.f32491d == aVar.mo34699g() && this.f32492e == aVar.mo34695c() && this.f32493f == aVar.mo34698f()) {
                return true;
            }
        }
        return false;
    }

    @Override // p297n0.InterfaceC8442a2.a
    /* JADX INFO: renamed from: f */
    public int mo34698f() {
        return this.f32493f;
    }

    @Override // p297n0.InterfaceC8442a2.a
    /* JADX INFO: renamed from: g */
    public int mo34699g() {
        return this.f32491d;
    }

    public int hashCode() {
        return ((((((((((this.f32488a ^ 1000003) * 1000003) ^ this.f32489b.hashCode()) * 1000003) ^ this.f32490c) * 1000003) ^ this.f32491d) * 1000003) ^ this.f32492e) * 1000003) ^ this.f32493f;
    }

    public String toString() {
        return "AudioProfileProxy{codec=" + this.f32488a + ", mediaType=" + this.f32489b + ", bitrate=" + this.f32490c + ", sampleRate=" + this.f32491d + ", channels=" + this.f32492e + ", profile=" + this.f32493f + "}";
    }
}
