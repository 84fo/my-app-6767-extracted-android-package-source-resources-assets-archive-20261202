package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.q3 */
/* JADX INFO: loaded from: classes.dex */
public final class C2486q3 extends AbstractC2475p3 {

    /* JADX INFO: renamed from: c */
    public final byte[] f9375c;

    public C2486q3(byte[] bArr) {
        super(null);
        this.f9375c = bArr;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2508s3
    /* JADX INFO: renamed from: b */
    public final byte mo11964b(int i10) {
        return this.f9375c[i10];
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2508s3
    /* JADX INFO: renamed from: c */
    public final int mo11965c(int i10, int i11, int i12) {
        return C2586z4.m12237b(i10, this.f9375c, 0, i12);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2508s3
    /* JADX INFO: renamed from: d */
    public final int mo11966d() {
        return this.f9375c.length;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2508s3
    /* JADX INFO: renamed from: e */
    public final AbstractC2508s3 mo11967e(int i10, int i11) {
        byte[] bArr = this.f9375c;
        int iM12097i = AbstractC2508s3.m12097i(0, i11, bArr.length);
        return iM12097i == 0 ? AbstractC2508s3.f9397b : new C2442m3(bArr, 0, iM12097i);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2508s3
    /* JADX INFO: renamed from: f */
    public final void mo11968f(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f9375c, 0, bArr, 0, i12);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2508s3
    /* JADX INFO: renamed from: g */
    public final void mo11969g(C2398i3 c2398i3) throws C2574y3 {
        byte[] bArr = this.f9375c;
        ((C2563x3) c2398i3).m12202x(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2508s3
    /* JADX INFO: renamed from: h */
    public final boolean mo11970h(AbstractC2508s3 abstractC2508s3) {
        boolean z10 = abstractC2508s3 instanceof C2486q3;
        if (z10) {
            return Arrays.equals(this.f9375c, ((C2486q3) abstractC2508s3).f9375c);
        }
        boolean z11 = abstractC2508s3 instanceof C2442m3;
        if (!z11) {
            return abstractC2508s3.mo11970h(this);
        }
        byte[] bArr = this.f9375c;
        int iMo11966d = abstractC2508s3.mo11966d();
        int length = bArr.length;
        if (length > iMo11966d) {
            throw new IllegalArgumentException("Length too large: " + length + length);
        }
        if (length <= abstractC2508s3.mo11966d()) {
            if (z10) {
                return AbstractC2508s3.m12099l(bArr, 0, ((C2486q3) abstractC2508s3).f9375c, 0, length);
            }
            if (!z11) {
                return abstractC2508s3.mo11967e(0, length).equals(mo11967e(0, length));
            }
            C2442m3 c2442m3 = (C2442m3) abstractC2508s3;
            return AbstractC2508s3.m12099l(bArr, 0, c2442m3.f9323c, c2442m3.f9324d, length);
        }
        throw new IllegalArgumentException("Ran off end of other: 0, " + length + ", " + abstractC2508s3.mo11966d());
    }
}
