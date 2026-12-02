package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.m3 */
/* JADX INFO: loaded from: classes.dex */
public final class C2442m3 extends AbstractC2475p3 {

    /* JADX INFO: renamed from: c */
    public final byte[] f9323c;

    /* JADX INFO: renamed from: d */
    public final int f9324d;

    /* JADX INFO: renamed from: e */
    public final int f9325e;

    public C2442m3(byte[] bArr, int i10, int i11) {
        super(null);
        AbstractC2508s3.m12097i(i10, i10 + i11, bArr.length);
        this.f9323c = bArr;
        this.f9324d = i10;
        this.f9325e = i11;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2508s3
    /* JADX INFO: renamed from: b */
    public final byte mo11964b(int i10) {
        return this.f9323c[this.f9324d + i10];
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2508s3
    /* JADX INFO: renamed from: c */
    public final int mo11965c(int i10, int i11, int i12) {
        return C2586z4.m12237b(i10, this.f9323c, this.f9324d, i12);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2508s3
    /* JADX INFO: renamed from: d */
    public final int mo11966d() {
        return this.f9325e;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2508s3
    /* JADX INFO: renamed from: e */
    public final AbstractC2508s3 mo11967e(int i10, int i11) {
        int iM12097i = AbstractC2508s3.m12097i(i10, i11, this.f9325e);
        return iM12097i == 0 ? AbstractC2508s3.f9397b : new C2442m3(this.f9323c, this.f9324d + i10, iM12097i);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2508s3
    /* JADX INFO: renamed from: f */
    public final void mo11968f(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f9323c, this.f9324d, bArr, 0, i12);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2508s3
    /* JADX INFO: renamed from: g */
    public final void mo11969g(C2398i3 c2398i3) throws C2574y3 {
        ((C2563x3) c2398i3).m12202x(this.f9323c, this.f9324d, this.f9325e);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2508s3
    /* JADX INFO: renamed from: h */
    public final boolean mo11970h(AbstractC2508s3 abstractC2508s3) {
        boolean z10 = abstractC2508s3 instanceof C2486q3;
        if (!z10 && !(abstractC2508s3 instanceof C2442m3)) {
            return abstractC2508s3.mo11970h(this);
        }
        int i10 = this.f9325e;
        if (i10 > abstractC2508s3.mo11966d()) {
            throw new IllegalArgumentException("Length too large: " + i10 + i10);
        }
        if (i10 > abstractC2508s3.mo11966d()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + i10 + ", " + abstractC2508s3.mo11966d());
        }
        if (z10) {
            return AbstractC2508s3.m12099l(this.f9323c, this.f9324d, ((C2486q3) abstractC2508s3).f9375c, 0, i10);
        }
        if (abstractC2508s3 instanceof C2442m3) {
            C2442m3 c2442m3 = (C2442m3) abstractC2508s3;
            return AbstractC2508s3.m12099l(this.f9323c, this.f9324d, c2442m3.f9323c, c2442m3.f9324d, i10);
        }
        AbstractC2508s3 abstractC2508s3Mo11967e = abstractC2508s3.mo11967e(0, i10);
        int i11 = this.f9324d;
        return abstractC2508s3Mo11967e.equals(mo11967e(i11, i10 + i11));
    }
}
