package p128fb;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: fb.s3 */
/* JADX INFO: loaded from: classes.dex */
public final class C5111s3 {

    /* JADX INFO: renamed from: a */
    public static final Charset f20402a = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: b */
    public static final Charset f20403b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: c */
    public static final Charset f20404c = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: d */
    public static final byte[] f20405d;

    /* JADX INFO: renamed from: e */
    public static final ByteBuffer f20406e;

    /* JADX INFO: renamed from: f */
    public static final C5105r3 f20407f;

    static {
        byte[] bArr = new byte[0];
        f20405d = bArr;
        f20406e = ByteBuffer.wrap(bArr);
        int i10 = C5105r3.f20380a;
        C5087o3 c5087o3 = new C5087o3(bArr, 0, 0, false, null);
        c5087o3.m24005a(0);
        f20407f = c5087o3;
    }
}
