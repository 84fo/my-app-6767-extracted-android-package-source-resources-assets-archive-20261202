package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.cd */
/* JADX INFO: loaded from: classes.dex */
public final class C1876cd implements InterfaceC2118pc {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2172sc f8397a;

    /* JADX INFO: renamed from: b */
    public final String f8398b;

    /* JADX INFO: renamed from: c */
    public final Object[] f8399c;

    /* JADX INFO: renamed from: d */
    public final int f8400d;

    public C1876cd(InterfaceC2172sc interfaceC2172sc, String str, Object[] objArr) {
        this.f8397a = interfaceC2172sc;
        this.f8398b = str;
        this.f8399c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f8400d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 1;
        int i12 = 13;
        while (true) {
            int i13 = i11 + 1;
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 < 55296) {
                this.f8400d = i10 | (cCharAt2 << i12);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i11 = i13;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m10127a() {
        return this.f8398b;
    }

    /* JADX INFO: renamed from: b */
    public final Object[] m10128b() {
        return this.f8399c;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2118pc
    public final boolean zza() {
        return (this.f8400d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2118pc
    public final InterfaceC2172sc zzb() {
        return this.f8397a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2118pc
    public final int zzc() {
        int i10 = this.f8400d;
        if ((i10 & 1) != 0) {
            return 1;
        }
        return (i10 & 4) == 4 ? 3 : 2;
    }
}
