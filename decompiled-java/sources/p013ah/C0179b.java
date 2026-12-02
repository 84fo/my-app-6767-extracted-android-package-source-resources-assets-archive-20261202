package p013ah;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: renamed from: ah.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C0179b {

    /* JADX INFO: renamed from: a */
    public final byte[][] f529a;

    /* JADX INFO: renamed from: b */
    public final int f530b;

    /* JADX INFO: renamed from: c */
    public final int f531c;

    public C0179b(int i10, int i11) {
        this.f529a = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i11, i10);
        this.f530b = i10;
        this.f531c = i11;
    }

    /* JADX INFO: renamed from: a */
    public void m508a(byte b) {
        for (byte[] bArr : this.f529a) {
            Arrays.fill(bArr, b);
        }
    }

    /* JADX INFO: renamed from: b */
    public byte m509b(int i10, int i11) {
        return this.f529a[i11][i10];
    }

    /* JADX INFO: renamed from: c */
    public byte[][] m510c() {
        return this.f529a;
    }

    /* JADX INFO: renamed from: d */
    public int m511d() {
        return this.f531c;
    }

    /* JADX INFO: renamed from: e */
    public int m512e() {
        return this.f530b;
    }

    /* JADX INFO: renamed from: f */
    public void m513f(int i10, int i11, int i12) {
        this.f529a[i11][i10] = (byte) i12;
    }

    /* JADX INFO: renamed from: g */
    public void m514g(int i10, int i11, boolean z10) {
        this.f529a[i11][i10] = z10 ? (byte) 1 : (byte) 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder((this.f530b * 2 * this.f531c) + 2);
        for (int i10 = 0; i10 < this.f531c; i10++) {
            byte[] bArr = this.f529a[i10];
            for (int i11 = 0; i11 < this.f530b; i11++) {
                byte b = bArr[i11];
                if (b == 0) {
                    sb2.append(" 0");
                } else if (b != 1) {
                    sb2.append("  ");
                } else {
                    sb2.append(" 1");
                }
            }
            sb2.append('\n');
        }
        return sb2.toString();
    }
}
