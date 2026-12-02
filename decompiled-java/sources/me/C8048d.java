package me;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;
import je.C6866n;
import ne.C8667a;

/* JADX INFO: renamed from: me.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C8048d {

    /* JADX INFO: renamed from: a */
    public static final OutputStream f30198a = new a();

    /* JADX INFO: renamed from: me.d$a */
    public class a extends OutputStream {
        public String toString() {
            return "ByteStreams.nullOutputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i10) {
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) {
            C6866n.m28866l(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) {
            C6866n.m28866l(bArr);
            C6866n.m28871q(i10, i11 + i10, bArr.length);
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m32825a(Queue<byte[]> queue, int i10) {
        if (queue.isEmpty()) {
            return new byte[0];
        }
        byte[] bArrRemove = queue.remove();
        if (bArrRemove.length == i10) {
            return bArrRemove;
        }
        int length = i10 - bArrRemove.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArrRemove, i10);
        while (length > 0) {
            byte[] bArrRemove2 = queue.remove();
            int iMin = Math.min(length, bArrRemove2.length);
            System.arraycopy(bArrRemove2, 0, bArrCopyOf, i10 - length, iMin);
            length -= iMin;
        }
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: b */
    public static long m32826b(InputStream inputStream, OutputStream outputStream) throws IOException {
        C6866n.m28866l(inputStream);
        C6866n.m28866l(outputStream);
        byte[] bArrM32827c = m32827c();
        long j10 = 0;
        while (true) {
            int i10 = inputStream.read(bArrM32827c);
            if (i10 == -1) {
                return j10;
            }
            outputStream.write(bArrM32827c, 0, i10);
            j10 += (long) i10;
        }
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m32827c() {
        return new byte[8192];
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m32828d(InputStream inputStream) {
        C6866n.m28866l(inputStream);
        return m32829e(inputStream, new ArrayDeque(20), 0);
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m32829e(InputStream inputStream, Queue<byte[]> queue, int i10) throws IOException {
        int iMin = Math.min(8192, Math.max(Barcode.FORMAT_ITF, Integer.highestOneBit(i10) * 2));
        while (i10 < 2147483639) {
            int iMin2 = Math.min(iMin, 2147483639 - i10);
            byte[] bArr = new byte[iMin2];
            queue.add(bArr);
            int i11 = 0;
            while (i11 < iMin2) {
                int i12 = inputStream.read(bArr, i11, iMin2 - i11);
                if (i12 == -1) {
                    return m32825a(queue, i10);
                }
                i11 += i12;
                i10 += i12;
            }
            iMin = C8667a.m35605e(iMin, iMin < 4096 ? 4 : 2);
        }
        if (inputStream.read() == -1) {
            return m32825a(queue, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }
}
