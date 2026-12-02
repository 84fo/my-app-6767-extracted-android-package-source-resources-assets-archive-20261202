package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.t3 */
/* JADX INFO: loaded from: classes.dex */
public class C2519t3 extends C2552w3 {

    /* JADX INFO: renamed from: b */
    public int f9557b;

    /* JADX INFO: renamed from: c */
    public int f9558c;

    /* JADX INFO: renamed from: d */
    public int f9559d;

    public /* synthetic */ C2519t3(byte[] bArr, int i10, int i11, boolean z10, C2541v3 c2541v3) {
        super(null);
        this.f9559d = Integer.MAX_VALUE;
        this.f9557b = 0;
    }

    /* JADX INFO: renamed from: c */
    public final int m12116c(int i10) {
        int i11 = this.f9559d;
        this.f9559d = 0;
        int i12 = this.f9557b + this.f9558c;
        this.f9557b = i12;
        if (i12 <= 0) {
            this.f9558c = 0;
            return i11;
        }
        this.f9558c = i12;
        this.f9557b = 0;
        return i11;
    }
}
