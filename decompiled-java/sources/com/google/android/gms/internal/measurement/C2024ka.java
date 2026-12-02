package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ka */
/* JADX INFO: loaded from: classes.dex */
public class C2024ka extends AbstractC2005ja {

    /* JADX INFO: renamed from: c */
    public final byte[] f8536c;

    public C2024ka(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.f8536c = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2043la
    /* JADX INFO: renamed from: b */
    public byte mo10607b(int i10) {
        return this.f8536c[i10];
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2043la
    /* JADX INFO: renamed from: c */
    public byte mo10608c(int i10) {
        return this.f8536c[i10];
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2043la
    /* JADX INFO: renamed from: d */
    public int mo10609d() {
        return this.f8536c.length;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2043la
    /* JADX INFO: renamed from: e */
    public final AbstractC2043la mo10762e(int i10, int i11) {
        int iM10897j = AbstractC2043la.m10897j(0, i11, mo10609d());
        return iM10897j == 0 ? AbstractC2043la.f8558b : new C1949ga(this.f8536c, 0, iM10897j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2043la
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC2043la) || mo10609d() != ((AbstractC2043la) obj).mo10609d()) {
            return false;
        }
        if (mo10609d() == 0) {
            return true;
        }
        if (!(obj instanceof C2024ka)) {
            return obj.equals(this);
        }
        C2024ka c2024ka = (C2024ka) obj;
        int iM10898i = m10898i();
        int iM10898i2 = c2024ka.m10898i();
        if (iM10898i != 0 && iM10898i2 != 0 && iM10898i != iM10898i2) {
            return false;
        }
        int iMo10609d = mo10609d();
        if (iMo10609d > c2024ka.mo10609d()) {
            int iMo10609d2 = mo10609d();
            StringBuilder sb2 = new StringBuilder(String.valueOf(iMo10609d).length() + 18 + String.valueOf(iMo10609d2).length());
            sb2.append("Length too large: ");
            sb2.append(iMo10609d);
            sb2.append(iMo10609d2);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (iMo10609d > c2024ka.mo10609d()) {
            int iMo10609d3 = c2024ka.mo10609d();
            StringBuilder sb3 = new StringBuilder(String.valueOf(iMo10609d).length() + 27 + String.valueOf(iMo10609d3).length());
            sb3.append("Ran off end of other: 0, ");
            sb3.append(iMo10609d);
            sb3.append(", ");
            sb3.append(iMo10609d3);
            throw new IllegalArgumentException(sb3.toString());
        }
        byte[] bArr = this.f8536c;
        byte[] bArr2 = c2024ka.f8536c;
        c2024ka.mo10610l();
        int i10 = 0;
        int i11 = 0;
        while (i10 < iMo10609d) {
            if (bArr[i10] != bArr2[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2043la
    /* JADX INFO: renamed from: f */
    public final void mo10763f(C1873ca c1873ca) {
        ((C2098oa) c1873ca).m11042H(this.f8536c, 0, mo10609d());
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2043la
    /* JADX INFO: renamed from: g */
    public final int mo10764g(int i10, int i11, int i12) {
        return C2207ub.m11253c(i10, this.f8536c, 0, i12);
    }

    /* JADX INFO: renamed from: l */
    public int mo10610l() {
        return 0;
    }
}
