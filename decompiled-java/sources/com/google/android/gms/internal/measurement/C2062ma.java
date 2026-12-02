package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ma */
/* JADX INFO: loaded from: classes.dex */
public final class C2062ma extends C2080na {

    /* JADX INFO: renamed from: b */
    public int f8586b;

    /* JADX INFO: renamed from: c */
    public int f8587c;

    /* JADX INFO: renamed from: d */
    public int f8588d;

    public /* synthetic */ C2062ma(byte[] bArr, int i10, int i11, boolean z10, byte[] bArr2) {
        super(null);
        this.f8588d = Integer.MAX_VALUE;
        this.f8586b = 0;
    }

    /* JADX INFO: renamed from: c */
    public final int m10996c(int i10) {
        int i11 = this.f8588d;
        this.f8588d = 0;
        int i12 = this.f8586b + this.f8587c;
        this.f8586b = i12;
        if (i12 <= 0) {
            this.f8587c = 0;
            return i11;
        }
        this.f8587c = i12;
        this.f8586b = 0;
        return i11;
    }
}
