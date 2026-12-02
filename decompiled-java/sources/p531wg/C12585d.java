package p531wg;

import com.github.luben.zstd.BuildConfig;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: wg.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C12585d {

    /* JADX INFO: renamed from: c */
    public static final List<CharsetEncoder> f45992c = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final CharsetEncoder[] f45993a;

    /* JADX INFO: renamed from: b */
    public final int f45994b;

    static {
        String[] strArr = {"IBM437", "ISO-8859-2", "ISO-8859-3", "ISO-8859-4", "ISO-8859-5", "ISO-8859-6", "ISO-8859-7", "ISO-8859-8", "ISO-8859-9", "ISO-8859-10", "ISO-8859-11", "ISO-8859-13", "ISO-8859-14", "ISO-8859-15", "ISO-8859-16", "windows-1250", "windows-1251", "windows-1252", "windows-1256", "Shift_JIS"};
        for (int i10 = 0; i10 < 20; i10++) {
            String str = strArr[i10];
            if (EnumC12584c.m48175b(str) != null) {
                try {
                    f45992c.add(Charset.forName(str).newEncoder());
                } catch (UnsupportedCharsetException unused) {
                }
            }
        }
    }

    public C12585d(String str, Charset charset, int i10) {
        boolean z10;
        ArrayList arrayList = new ArrayList();
        arrayList.add(StandardCharsets.ISO_8859_1.newEncoder());
        int i11 = 0;
        boolean z11 = charset != null && charset.name().startsWith("UTF");
        for (int i12 = 0; i12 < str.length(); i12++) {
            int size = arrayList.size();
            int i13 = 0;
            while (true) {
                if (i13 >= size) {
                    z10 = false;
                    break;
                }
                Object obj = arrayList.get(i13);
                i13++;
                CharsetEncoder charsetEncoder = (CharsetEncoder) obj;
                char cCharAt = str.charAt(i12);
                if (cCharAt == i10 || charsetEncoder.canEncode(cCharAt)) {
                    z10 = true;
                    break;
                }
            }
            if (!z10) {
                for (CharsetEncoder charsetEncoder2 : f45992c) {
                    if (charsetEncoder2.canEncode(str.charAt(i12))) {
                        arrayList.add(charsetEncoder2);
                        z10 = true;
                        break;
                    }
                }
            }
            if (!z10) {
                z11 = true;
            }
        }
        if (arrayList.size() != 1 || z11) {
            this.f45993a = new CharsetEncoder[arrayList.size() + 2];
            int size2 = arrayList.size();
            int i14 = 0;
            int i15 = 0;
            while (i15 < size2) {
                Object obj2 = arrayList.get(i15);
                i15++;
                this.f45993a[i14] = (CharsetEncoder) obj2;
                i14++;
            }
            this.f45993a[i14] = StandardCharsets.UTF_8.newEncoder();
            this.f45993a[i14 + 1] = StandardCharsets.UTF_16BE.newEncoder();
        } else {
            this.f45993a = new CharsetEncoder[]{(CharsetEncoder) arrayList.get(0)};
        }
        if (charset != null) {
            while (true) {
                CharsetEncoder[] charsetEncoderArr = this.f45993a;
                if (i11 >= charsetEncoderArr.length) {
                    break;
                } else if (charsetEncoderArr[i11] == null || !charset.name().equals(this.f45993a[i11].charset().name())) {
                    i11++;
                }
            }
            i11 = -1;
        } else {
            i11 = -1;
        }
        this.f45994b = i11;
    }

    /* JADX INFO: renamed from: a */
    public boolean m48177a(char c10, int i10) {
        return this.f45993a[i10].canEncode(BuildConfig.FLAVOR + c10);
    }

    /* JADX INFO: renamed from: b */
    public byte[] m48178b(String str, int i10) {
        return str.getBytes(this.f45993a[i10].charset());
    }

    /* JADX INFO: renamed from: c */
    public Charset m48179c(int i10) {
        return this.f45993a[i10].charset();
    }

    /* JADX INFO: renamed from: d */
    public int m48180d(int i10) {
        return EnumC12584c.m48174a(this.f45993a[i10].charset()).m48176c();
    }

    /* JADX INFO: renamed from: e */
    public int m48181e() {
        return this.f45994b;
    }

    /* JADX INFO: renamed from: f */
    public int m48182f() {
        return this.f45993a.length;
    }
}
