package p297n0;

/* JADX INFO: renamed from: n0.m */
/* JADX INFO: loaded from: classes.dex */
public final class C8509m extends InterfaceC8442a2.c {

    /* JADX INFO: renamed from: a */
    public final int f32524a;

    /* JADX INFO: renamed from: b */
    public final String f32525b;

    /* JADX INFO: renamed from: c */
    public final int f32526c;

    /* JADX INFO: renamed from: d */
    public final int f32527d;

    /* JADX INFO: renamed from: e */
    public final int f32528e;

    /* JADX INFO: renamed from: f */
    public final int f32529f;

    /* JADX INFO: renamed from: g */
    public final int f32530g;

    /* JADX INFO: renamed from: h */
    public final int f32531h;

    /* JADX INFO: renamed from: i */
    public final int f32532i;

    /* JADX INFO: renamed from: j */
    public final int f32533j;

    public C8509m(int i10, String str, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.f32524a = i10;
        if (str == null) {
            throw new NullPointerException("Null mediaType");
        }
        this.f32525b = str;
        this.f32526c = i11;
        this.f32527d = i12;
        this.f32528e = i13;
        this.f32529f = i14;
        this.f32530g = i15;
        this.f32531h = i16;
        this.f32532i = i17;
        this.f32533j = i18;
    }

    @Override // p297n0.InterfaceC8442a2.c
    /* JADX INFO: renamed from: b */
    public int mo34702b() {
        return this.f32531h;
    }

    @Override // p297n0.InterfaceC8442a2.c
    /* JADX INFO: renamed from: c */
    public int mo34703c() {
        return this.f32526c;
    }

    @Override // p297n0.InterfaceC8442a2.c
    /* JADX INFO: renamed from: d */
    public int mo34704d() {
        return this.f32532i;
    }

    @Override // p297n0.InterfaceC8442a2.c
    /* JADX INFO: renamed from: e */
    public int mo34705e() {
        return this.f32524a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC8442a2.c) {
            InterfaceC8442a2.c cVar = (InterfaceC8442a2.c) obj;
            if (this.f32524a == cVar.mo34705e() && this.f32525b.equals(cVar.mo34709i()) && this.f32526c == cVar.mo34703c() && this.f32527d == cVar.mo34706f() && this.f32528e == cVar.mo34712l() && this.f32529f == cVar.mo34708h() && this.f32530g == cVar.mo34710j() && this.f32531h == cVar.mo34702b() && this.f32532i == cVar.mo34704d() && this.f32533j == cVar.mo34707g()) {
                return true;
            }
        }
        return false;
    }

    @Override // p297n0.InterfaceC8442a2.c
    /* JADX INFO: renamed from: f */
    public int mo34706f() {
        return this.f32527d;
    }

    @Override // p297n0.InterfaceC8442a2.c
    /* JADX INFO: renamed from: g */
    public int mo34707g() {
        return this.f32533j;
    }

    @Override // p297n0.InterfaceC8442a2.c
    /* JADX INFO: renamed from: h */
    public int mo34708h() {
        return this.f32529f;
    }

    public int hashCode() {
        return ((((((((((((((((((this.f32524a ^ 1000003) * 1000003) ^ this.f32525b.hashCode()) * 1000003) ^ this.f32526c) * 1000003) ^ this.f32527d) * 1000003) ^ this.f32528e) * 1000003) ^ this.f32529f) * 1000003) ^ this.f32530g) * 1000003) ^ this.f32531h) * 1000003) ^ this.f32532i) * 1000003) ^ this.f32533j;
    }

    @Override // p297n0.InterfaceC8442a2.c
    /* JADX INFO: renamed from: i */
    public String mo34709i() {
        return this.f32525b;
    }

    @Override // p297n0.InterfaceC8442a2.c
    /* JADX INFO: renamed from: j */
    public int mo34710j() {
        return this.f32530g;
    }

    @Override // p297n0.InterfaceC8442a2.c
    /* JADX INFO: renamed from: l */
    public int mo34712l() {
        return this.f32528e;
    }

    public String toString() {
        return "VideoProfileProxy{codec=" + this.f32524a + ", mediaType=" + this.f32525b + ", bitrate=" + this.f32526c + ", frameRate=" + this.f32527d + ", width=" + this.f32528e + ", height=" + this.f32529f + ", profile=" + this.f32530g + ", bitDepth=" + this.f32531h + ", chromaSubsampling=" + this.f32532i + ", hdrFormat=" + this.f32533j + "}";
    }
}
