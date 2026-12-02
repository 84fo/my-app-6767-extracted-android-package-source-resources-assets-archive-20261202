package p458te;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: te.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C11321b0 {

    /* JADX INFO: renamed from: a */
    public static final int[] f41708a = m44328h(new byte[]{101, 120, 112, 97, 110, 100, 32, 51, 50, 45, 98, 121, 116, 101, 32, 107});

    /* JADX INFO: renamed from: a */
    public static byte[] m44321a(byte[] bArr, byte[] bArr2) {
        return m44327g(m44322b(m44328h(bArr), m44328h(bArr2)));
    }

    /* JADX INFO: renamed from: b */
    public static int[] m44322b(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        m44325e(iArr3, iArr);
        iArr3[12] = iArr2[0];
        iArr3[13] = iArr2[1];
        iArr3[14] = iArr2[2];
        iArr3[15] = iArr2[3];
        m44326f(iArr3);
        iArr3[4] = iArr3[12];
        iArr3[5] = iArr3[13];
        iArr3[6] = iArr3[14];
        iArr3[7] = iArr3[15];
        return Arrays.copyOf(iArr3, 8);
    }

    /* JADX INFO: renamed from: c */
    public static void m44323c(int[] iArr, int i10, int i11, int i12, int i13) {
        int i14 = iArr[i10] + iArr[i11];
        iArr[i10] = i14;
        int iM44324d = m44324d(i14 ^ iArr[i13], 16);
        iArr[i13] = iM44324d;
        int i15 = iArr[i12] + iM44324d;
        iArr[i12] = i15;
        int iM44324d2 = m44324d(iArr[i11] ^ i15, 12);
        iArr[i11] = iM44324d2;
        int i16 = iArr[i10] + iM44324d2;
        iArr[i10] = i16;
        int iM44324d3 = m44324d(iArr[i13] ^ i16, 8);
        iArr[i13] = iM44324d3;
        int i17 = iArr[i12] + iM44324d3;
        iArr[i12] = i17;
        iArr[i11] = m44324d(iArr[i11] ^ i17, 7);
    }

    /* JADX INFO: renamed from: d */
    public static int m44324d(int i10, int i11) {
        return (i10 >>> (-i11)) | (i10 << i11);
    }

    /* JADX INFO: renamed from: e */
    public static void m44325e(int[] iArr, int[] iArr2) {
        int[] iArr3 = f41708a;
        System.arraycopy(iArr3, 0, iArr, 0, iArr3.length);
        System.arraycopy(iArr2, 0, iArr, iArr3.length, 8);
    }

    /* JADX INFO: renamed from: f */
    public static void m44326f(int[] iArr) {
        for (int i10 = 0; i10 < 10; i10++) {
            m44323c(iArr, 0, 4, 8, 12);
            m44323c(iArr, 1, 5, 9, 13);
            m44323c(iArr, 2, 6, 10, 14);
            m44323c(iArr, 3, 7, 11, 15);
            m44323c(iArr, 0, 5, 10, 15);
            m44323c(iArr, 1, 6, 11, 12);
            m44323c(iArr, 2, 7, 8, 13);
            m44323c(iArr, 3, 4, 9, 14);
        }
    }

    /* JADX INFO: renamed from: g */
    public static byte[] m44327g(int[] iArr) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(iArr.length * 4).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArr);
        return byteBufferOrder.array();
    }

    /* JADX INFO: renamed from: h */
    public static int[] m44328h(byte[] bArr) {
        if (bArr.length % 4 != 0) {
            throw new IllegalArgumentException("invalid input length");
        }
        IntBuffer intBufferAsIntBuffer = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        intBufferAsIntBuffer.get(iArr);
        return iArr;
    }
}
