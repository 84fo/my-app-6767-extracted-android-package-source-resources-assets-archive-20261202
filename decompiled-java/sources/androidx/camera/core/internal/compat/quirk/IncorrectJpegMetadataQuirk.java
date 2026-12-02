package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.InterfaceC0298d;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import p297n0.InterfaceC8479g3;

/* JADX INFO: loaded from: classes.dex */
public final class IncorrectJpegMetadataQuirk implements InterfaceC8479g3 {

    /* JADX INFO: renamed from: a */
    public static final Set<String> f1512a = new HashSet(Arrays.asList("A24", "BEYOND0", "BEYOND2"));

    /* JADX INFO: renamed from: i */
    public static boolean m1490i() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && f1512a.contains(Build.DEVICE.toUpperCase(Locale.US));
    }

    /* JADX INFO: renamed from: k */
    public static boolean m1491k() {
        return m1490i();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m1492g(byte[] bArr) {
        byte b;
        int i10 = 2;
        while (i10 + 4 <= bArr.length && (b = bArr[i10]) == -1) {
            if (b == -1 && bArr[i10 + 1] == -38) {
                return true;
            }
            i10 += (((bArr[i10 + 2] & 255) << 8) | (bArr[i10 + 3] & 255)) + 2;
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final int m1493h(byte[] bArr) {
        int i10 = 2;
        while (true) {
            int i11 = i10 + 1;
            if (i11 > bArr.length) {
                return -1;
            }
            if (bArr[i10] == -1 && bArr[i11] == -40) {
                return i10;
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: j */
    public byte[] m1494j(InterfaceC0298d interfaceC0298d) {
        int iM1493h = 0;
        ByteBuffer byteBufferMo1434l = interfaceC0298d.mo1432H1()[0].mo1434l();
        byte[] bArr = new byte[byteBufferMo1434l.capacity()];
        byteBufferMo1434l.rewind();
        byteBufferMo1434l.get(bArr);
        return (m1492g(bArr) || (iM1493h = m1493h(bArr)) != -1) ? Arrays.copyOfRange(bArr, iM1493h, byteBufferMo1434l.limit()) : bArr;
    }
}
