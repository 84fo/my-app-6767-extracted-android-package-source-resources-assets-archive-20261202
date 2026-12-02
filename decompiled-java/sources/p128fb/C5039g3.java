package p128fb;

/* JADX INFO: renamed from: fb.g3 */
/* JADX INFO: loaded from: classes.dex */
public final class C5039g3 extends C5057j3 {

    /* JADX INFO: renamed from: f */
    public final int f20252f;

    /* JADX INFO: renamed from: g */
    public final int f20253g;

    public C5039g3(byte[] bArr, int i10, int i11) {
        super(bArr);
        AbstractC5075m3.m23991j(i10, i10 + i11, bArr.length);
        this.f20252f = i10;
        this.f20253g = i11;
    }

    @Override // p128fb.C5057j3, p128fb.AbstractC5075m3
    /* JADX INFO: renamed from: b */
    public final byte mo23917b(int i10) {
        int i11 = this.f20253g;
        if (((i11 - (i10 + 1)) | i10) >= 0) {
            return this.f20276e[this.f20252f + i10];
        }
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i10);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i10 + ", " + i11);
    }

    @Override // p128fb.C5057j3, p128fb.AbstractC5075m3
    /* JADX INFO: renamed from: c */
    public final byte mo23918c(int i10) {
        return this.f20276e[this.f20252f + i10];
    }

    @Override // p128fb.C5057j3, p128fb.AbstractC5075m3
    /* JADX INFO: renamed from: d */
    public final int mo23919d() {
        return this.f20253g;
    }

    @Override // p128fb.C5057j3, p128fb.AbstractC5075m3
    /* JADX INFO: renamed from: e */
    public final void mo23920e(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f20276e, this.f20252f, bArr, 0, i12);
    }

    @Override // p128fb.C5057j3
    /* JADX INFO: renamed from: q */
    public final int mo23921q() {
        return this.f20252f;
    }
}
