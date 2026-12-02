package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2232w0 extends AbstractC1864c1 {

    /* JADX INFO: renamed from: a */
    public String f8966a;

    /* JADX INFO: renamed from: b */
    public byte f8967b;

    /* JADX INFO: renamed from: c */
    public int f8968c;

    /* JADX INFO: renamed from: d */
    public int f8969d;

    @Override // com.google.android.gms.internal.measurement.AbstractC1864c1
    /* JADX INFO: renamed from: a */
    public final AbstractC1864c1 mo10088a(boolean z10) {
        this.f8967b = (byte) 1;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1864c1
    /* JADX INFO: renamed from: b */
    public final AbstractC1902e1 mo10089b() {
        if (this.f8967b == 1 && this.f8966a != null && this.f8968c != 0 && this.f8969d != 0) {
            return new C2250x0(this.f8966a, false, this.f8968c, null, null, this.f8969d, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f8966a == null) {
            sb2.append(" fileOwner");
        }
        if (this.f8967b == 0) {
            sb2.append(" hasDifferentDmaOwner");
        }
        if (this.f8968c == 0) {
            sb2.append(" fileChecks");
        }
        if (this.f8969d == 0) {
            sb2.append(" filePurpose");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1864c1
    /* JADX INFO: renamed from: c */
    public final AbstractC1864c1 mo10090c(int i10) {
        this.f8968c = i10;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1864c1
    /* JADX INFO: renamed from: d */
    public final AbstractC1864c1 mo10091d(int i10) {
        this.f8969d = 1;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC1864c1 m11333e(String str) {
        this.f8966a = BuildConfig.FLAVOR;
        return this;
    }
}
