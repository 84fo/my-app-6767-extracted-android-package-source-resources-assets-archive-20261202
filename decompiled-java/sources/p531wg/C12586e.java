package p531wg;

import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;

/* JADX INFO: renamed from: wg.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C12586e {

    /* JADX INFO: renamed from: a */
    public static final Charset f45995a = Charset.defaultCharset();

    /* JADX INFO: renamed from: b */
    public static final Charset f45996b;

    /* JADX INFO: renamed from: c */
    public static final Charset f45997c;

    /* JADX INFO: renamed from: d */
    public static final Charset f45998d;

    /* JADX INFO: renamed from: e */
    public static final boolean f45999e;

    static {
        Charset charsetForName;
        Charset charsetForName2;
        Charset charsetForName3 = null;
        try {
            charsetForName = Charset.forName("SJIS");
        } catch (UnsupportedCharsetException unused) {
            charsetForName = null;
        }
        f45996b = charsetForName;
        try {
            charsetForName2 = Charset.forName("GB2312");
        } catch (UnsupportedCharsetException unused2) {
            charsetForName2 = null;
        }
        f45997c = charsetForName2;
        try {
            charsetForName3 = Charset.forName("EUC_JP");
        } catch (UnsupportedCharsetException unused3) {
        }
        f45998d = charsetForName3;
        Charset charset = f45996b;
        f45999e = (charset != null && charset.equals(f45995a)) || (charsetForName3 != null && charsetForName3.equals(f45995a));
    }
}
