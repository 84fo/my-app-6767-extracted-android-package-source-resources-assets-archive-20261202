package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ga */
/* JADX INFO: loaded from: classes.dex */
public final class C1949ga extends C2024ka {

    /* JADX INFO: renamed from: d */
    public final int f8467d;

    public C1949ga(byte[] bArr, int i10, int i11) {
        super(bArr);
        AbstractC2043la.m10897j(0, i11, bArr.length);
        this.f8467d = i11;
    }

    @Override // com.google.android.gms.internal.measurement.C2024ka, com.google.android.gms.internal.measurement.AbstractC2043la
    /* JADX INFO: renamed from: b */
    public final byte mo10607b(int i10) {
        int i11 = this.f8467d;
        if (((i11 - (i10 + 1)) | i10) >= 0) {
            return this.f8536c[i10];
        }
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 11);
            sb2.append("Index < 0: ");
            sb2.append(i10);
            throw new ArrayIndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(i10).length() + 18 + String.valueOf(i11).length());
        sb3.append("Index > length: ");
        sb3.append(i10);
        sb3.append(", ");
        sb3.append(i11);
        throw new ArrayIndexOutOfBoundsException(sb3.toString());
    }

    @Override // com.google.android.gms.internal.measurement.C2024ka, com.google.android.gms.internal.measurement.AbstractC2043la
    /* JADX INFO: renamed from: c */
    public final byte mo10608c(int i10) {
        return this.f8536c[i10];
    }

    @Override // com.google.android.gms.internal.measurement.C2024ka, com.google.android.gms.internal.measurement.AbstractC2043la
    /* JADX INFO: renamed from: d */
    public final int mo10609d() {
        return this.f8467d;
    }

    @Override // com.google.android.gms.internal.measurement.C2024ka
    /* JADX INFO: renamed from: l */
    public final int mo10610l() {
        return 0;
    }
}
