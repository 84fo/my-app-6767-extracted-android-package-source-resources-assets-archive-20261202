package p128fb;

import java.io.IOException;

/* JADX INFO: renamed from: fb.u2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5122u2 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC5122u2 f20423a = new C5110s2("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');

    /* JADX INFO: renamed from: b */
    public static final AbstractC5122u2 f20424b = new C5110s2("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');

    /* JADX INFO: renamed from: c */
    public static final AbstractC5122u2 f20425c = new C5116t2("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');

    /* JADX INFO: renamed from: d */
    public static final AbstractC5122u2 f20426d = new C5116t2("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');

    /* JADX INFO: renamed from: e */
    public static final AbstractC5122u2 f20427e = new C5104r2("base16()", "0123456789ABCDEF");

    /* JADX INFO: renamed from: d */
    public static AbstractC5122u2 m24026d() {
        return f20427e;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo24018a(Appendable appendable, byte[] bArr, int i10, int i11);

    /* JADX INFO: renamed from: b */
    public abstract int mo24020b(int i10);

    /* JADX INFO: renamed from: c */
    public abstract AbstractC5122u2 mo24021c();

    /* JADX INFO: renamed from: e */
    public final String m24027e(byte[] bArr, int i10, int i11) {
        C5078n0.m24000e(0, i11, bArr.length);
        StringBuilder sb2 = new StringBuilder(mo24020b(i11));
        try {
            mo24018a(sb2, bArr, 0, i11);
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }
}
