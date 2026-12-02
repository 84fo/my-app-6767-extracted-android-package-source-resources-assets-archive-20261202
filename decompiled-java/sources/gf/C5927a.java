package gf;

import java.util.Arrays;
import p131ff.C5204p;

/* JADX INFO: renamed from: gf.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5927a {

    /* JADX INFO: renamed from: a */
    public final byte[] f23011a;

    public C5927a(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        this.f23011a = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
    }

    /* JADX INFO: renamed from: a */
    public static C5927a m26152a(byte[] bArr) {
        if (bArr != null) {
            return m26153b(bArr, 0, bArr.length);
        }
        throw new NullPointerException("data must be non-null");
    }

    /* JADX INFO: renamed from: b */
    public static C5927a m26153b(byte[] bArr, int i10, int i11) {
        if (bArr == null) {
            throw new NullPointerException("data must be non-null");
        }
        if (i10 + i11 > bArr.length) {
            i11 = bArr.length - i10;
        }
        return new C5927a(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: c */
    public int m26154c() {
        return this.f23011a.length;
    }

    /* JADX INFO: renamed from: d */
    public byte[] m26155d() {
        byte[] bArr = this.f23011a;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C5927a) {
            return Arrays.equals(((C5927a) obj).f23011a, this.f23011a);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f23011a);
    }

    public String toString() {
        return "Bytes(" + C5204p.m24196b(this.f23011a) + ")";
    }
}
