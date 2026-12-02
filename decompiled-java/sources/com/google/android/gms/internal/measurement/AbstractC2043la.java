package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.la */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2043la implements Iterable, Serializable {

    /* JADX INFO: renamed from: b */
    public static final AbstractC2043la f8558b = new C2024ka(C2207ub.f8934b);

    /* JADX INFO: renamed from: a */
    public int f8559a = 0;

    static {
        int i10 = C2277y9.f9027a;
    }

    /* JADX INFO: renamed from: h */
    public static AbstractC2043la m10896h(byte[] bArr, int i10, int i11) {
        m10897j(i10, i10 + i11, bArr.length);
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return new C2024ka(bArr2);
    }

    /* JADX INFO: renamed from: j */
    public static int m10897j(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 21);
            sb2.append("Beginning index: ");
            sb2.append(i10);
            sb2.append(" < 0");
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i11 < i10) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(i10).length() + 44 + String.valueOf(i11).length());
            sb3.append("Beginning index larger than ending index: ");
            sb3.append(i10);
            sb3.append(", ");
            sb3.append(i11);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        StringBuilder sb4 = new StringBuilder(String.valueOf(i11).length() + 15 + String.valueOf(i12).length());
        sb4.append("End index: ");
        sb4.append(i11);
        sb4.append(" >= ");
        sb4.append(i12);
        throw new IndexOutOfBoundsException(sb4.toString());
    }

    /* JADX INFO: renamed from: b */
    public abstract byte mo10607b(int i10);

    /* JADX INFO: renamed from: c */
    public abstract byte mo10608c(int i10);

    /* JADX INFO: renamed from: d */
    public abstract int mo10609d();

    /* JADX INFO: renamed from: e */
    public abstract AbstractC2043la mo10762e(int i10, int i11);

    public abstract boolean equals(Object obj);

    /* JADX INFO: renamed from: f */
    public abstract void mo10763f(C1873ca c1873ca);

    /* JADX INFO: renamed from: g */
    public abstract int mo10764g(int i10, int i11, int i12);

    public final int hashCode() {
        int iMo10764g = this.f8559a;
        if (iMo10764g == 0) {
            int iMo10609d = mo10609d();
            iMo10764g = mo10764g(iMo10609d, 0, iMo10609d);
            if (iMo10764g == 0) {
                iMo10764g = 1;
            }
            this.f8559a = iMo10764g;
        }
        return iMo10764g;
    }

    /* JADX INFO: renamed from: i */
    public final int m10898i() {
        return this.f8559a;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C1911ea(this);
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(mo10609d()), mo10609d() <= 50 ? C2083nd.m11015a(this) : C2083nd.m11015a(mo10762e(0, 47)).concat("..."));
    }
}
