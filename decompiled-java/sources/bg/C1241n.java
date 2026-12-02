package bg;

import android.util.Base64;
import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.UUID;

/* JADX INFO: renamed from: bg.n */
/* JADX INFO: loaded from: classes2.dex */
public class C1241n {

    /* JADX INFO: renamed from: a */
    public static final byte f5098a = Byte.parseByte("01110000", 2);

    /* JADX INFO: renamed from: b */
    public static final byte f5099b = Byte.parseByte("00001111", 2);

    /* JADX INFO: renamed from: b */
    public static String m6706b(byte[] bArr) {
        return new String(Base64.encode(bArr, 11), Charset.defaultCharset()).substring(0, 22);
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m6707c(UUID uuid, byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.putLong(uuid.getMostSignificantBits());
        byteBufferWrap.putLong(uuid.getLeastSignificantBits());
        return byteBufferWrap.array();
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public String m6708a() {
        byte[] bArrM6707c = m6707c(UUID.randomUUID(), new byte[17]);
        byte b = bArrM6707c[0];
        bArrM6707c[16] = b;
        bArrM6707c[0] = (byte) ((b & f5099b) | f5098a);
        return m6706b(bArrM6707c);
    }
}
