package p638kotlin.text;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import org.jetbrains.annotations.NotNull;
import p634zt.C13957y;
import p638kotlin.Metadata;
import p638kotlin.collections.AbstractC7196d;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.text.e */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\t\n\u0002\u0010\u0019\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u0016\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a1\u0010\t\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\t\u0010\n\u001a3\u0010\u000f\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a3\u0010\u0011\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0010\u001a3\u0010\u0012\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0010\u001a3\u0010\u0013\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0010\u001aC\u0010\u001a\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a3\u0010\u001c\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a/\u0010\"\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010#\u001aG\u0010'\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0000¢\u0006\u0004\b'\u0010(\u001a\u0017\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,\u001a#\u0010-\u001a\u00020\u0006*\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010.\"\u001a\u00102\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u0010/\u001a\u0004\b0\u00101\"\u0014\u00103\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010/\"\u0014\u00104\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010/\"\u0014\u00107\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00106¨\u00068"}, m29992d2 = {BuildConfig.FLAVOR, "Lkotlin/text/f;", "format", BuildConfig.FLAVOR, "h", "([BLkotlin/text/f;)Ljava/lang/String;", BuildConfig.FLAVOR, "startIndex", "endIndex", "g", "([BIILkotlin/text/f;)Ljava/lang/String;", "Lkotlin/text/f$a;", "bytesFormat", BuildConfig.FLAVOR, "byteToDigits", "j", "([BIILkotlin/text/f$a;[I)Ljava/lang/String;", "l", "k", "m", "index", "bytePrefix", "byteSuffix", BuildConfig.FLAVOR, "destination", "destinationOffset", "b", "([BILjava/lang/String;Ljava/lang/String;[I[CI)I", "c", "([BI[I[CI)I", "numberOfBytes", "byteSeparatorLength", "bytePrefixLength", "byteSuffixLength", "d", "(IIII)I", "bytesPerLine", "bytesPerGroup", "groupSeparatorLength", "e", "(IIIIIII)I", BuildConfig.FLAVOR, "formatLength", "a", "(J)I", "f", "(Ljava/lang/String;[CI)I", "[I", "getBYTE_TO_LOWER_CASE_HEX_DIGITS", "()[I", "BYTE_TO_LOWER_CASE_HEX_DIGITS", "BYTE_TO_UPPER_CASE_HEX_DIGITS", "HEX_DIGITS_TO_DECIMAL", BuildConfig.FLAVOR, "[J", "HEX_DIGITS_TO_LONG_DECIMAL", "kotlin-stdlib"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7299e {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final int[] f28255a;

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final int[] f28256b;

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final int[] f28257c;

    /* JADX INFO: renamed from: d */
    @NotNull
    public static final long[] f28258d;

    static {
        int[] iArr = new int[Barcode.FORMAT_QR_CODE];
        int i10 = 0;
        for (int i11 = 0; i11 < 256; i11++) {
            iArr[i11] = "0123456789abcdef".charAt(i11 & 15) | ("0123456789abcdef".charAt(i11 >> 4) << '\b');
        }
        f28255a = iArr;
        int[] iArr2 = new int[Barcode.FORMAT_QR_CODE];
        for (int i12 = 0; i12 < 256; i12++) {
            iArr2[i12] = "0123456789ABCDEF".charAt(i12 & 15) | ("0123456789ABCDEF".charAt(i12 >> 4) << '\b');
        }
        f28256b = iArr2;
        int[] iArr3 = new int[Barcode.FORMAT_QR_CODE];
        for (int i13 = 0; i13 < 256; i13++) {
            iArr3[i13] = -1;
        }
        int i14 = 0;
        int i15 = 0;
        while (i14 < "0123456789abcdef".length()) {
            iArr3["0123456789abcdef".charAt(i14)] = i15;
            i14++;
            i15++;
        }
        int i16 = 0;
        int i17 = 0;
        while (i16 < "0123456789ABCDEF".length()) {
            iArr3["0123456789ABCDEF".charAt(i16)] = i17;
            i16++;
            i17++;
        }
        f28257c = iArr3;
        long[] jArr = new long[Barcode.FORMAT_QR_CODE];
        for (int i18 = 0; i18 < 256; i18++) {
            jArr[i18] = -1;
        }
        int i19 = 0;
        int i20 = 0;
        while (i19 < "0123456789abcdef".length()) {
            jArr["0123456789abcdef".charAt(i19)] = i20;
            i19++;
            i20++;
        }
        int i21 = 0;
        while (i10 < "0123456789ABCDEF".length()) {
            jArr["0123456789ABCDEF".charAt(i10)] = i21;
            i10++;
            i21++;
        }
        f28258d = jArr;
    }

    /* JADX INFO: renamed from: a */
    public static final int m30546a(long j10) {
        if (0 <= j10 && j10 <= 2147483647L) {
            return (int) j10;
        }
        throw new IllegalArgumentException("The resulting string length is too big: " + ((Object) C13957y.m52749e(C13957y.m52746b(j10))));
    }

    /* JADX INFO: renamed from: b */
    public static final int m30547b(byte[] bArr, int i10, String str, String str2, int[] iArr, char[] cArr, int i11) {
        return m30551f(str2, cArr, m30548c(bArr, i10, iArr, cArr, m30551f(str, cArr, i11)));
    }

    /* JADX INFO: renamed from: c */
    public static final int m30548c(byte[] bArr, int i10, int[] iArr, char[] cArr, int i11) {
        int i12 = iArr[bArr[i10] & 255];
        cArr[i11] = (char) (i12 >> 8);
        cArr[i11 + 1] = (char) (i12 & 255);
        return i11 + 2;
    }

    /* JADX INFO: renamed from: d */
    public static final int m30549d(int i10, int i11, int i12, int i13) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        long j10 = i11;
        return m30546a((((long) i10) * (((((long) i12) + 2) + ((long) i13)) + j10)) - j10);
    }

    /* JADX INFO: renamed from: e */
    public static final int m30550e(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i17 = i10 - 1;
        int i18 = i17 / i11;
        int i19 = (i11 - 1) / i12;
        int i20 = i10 % i11;
        if (i20 != 0) {
            i11 = i20;
        }
        int i21 = (i19 * i18) + ((i11 - 1) / i12);
        return m30546a(((long) i18) + (((long) i21) * ((long) i13)) + (((long) ((i17 - i18) - i21)) * ((long) i14)) + (((long) i10) * (((long) i15) + 2 + ((long) i16))));
    }

    /* JADX INFO: renamed from: f */
    public static final int m30551f(String str, char[] cArr, int i10) {
        int length = str.length();
        if (length != 0) {
            if (length != 1) {
                int length2 = str.length();
                Intrinsics.m30302d(str, "null cannot be cast to non-null type java.lang.String");
                str.getChars(0, length2, cArr, i10);
            } else {
                cArr[i10] = str.charAt(0);
            }
        }
        return i10 + str.length();
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public static final String m30552g(@NotNull byte[] bArr, int i10, int i11, @NotNull HexFormat format) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        AbstractC7196d.INSTANCE.m30075a(i10, i11, bArr.length);
        if (i10 == i11) {
            return BuildConfig.FLAVOR;
        }
        int[] iArr = format.getUpperCase() ? f28256b : f28255a;
        HexFormat.BytesHexFormat bytes = format.getBytes();
        return bytes.getNoLineAndGroupSeparator() ? m30555j(bArr, i10, i11, bytes, iArr) : m30558m(bArr, i10, i11, bytes, iArr);
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public static final String m30553h(@NotNull byte[] bArr, @NotNull HexFormat format) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return m30552g(bArr, 0, bArr.length, format);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ String m30554i(byte[] bArr, HexFormat hexFormat, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hexFormat = HexFormat.INSTANCE.m30573a();
        }
        return m30553h(bArr, hexFormat);
    }

    /* JADX INFO: renamed from: j */
    public static final String m30555j(byte[] bArr, int i10, int i11, HexFormat.BytesHexFormat bytesHexFormat, int[] iArr) {
        return bytesHexFormat.getShortByteSeparatorNoPrefixAndSuffix() ? m30557l(bArr, i10, i11, bytesHexFormat, iArr) : m30556k(bArr, i10, i11, bytesHexFormat, iArr);
    }

    /* JADX INFO: renamed from: k */
    public static final String m30556k(byte[] bArr, int i10, int i11, HexFormat.BytesHexFormat bytesHexFormat, int[] iArr) {
        String bytePrefix = bytesHexFormat.getBytePrefix();
        String byteSuffix = bytesHexFormat.getByteSuffix();
        String byteSeparator = bytesHexFormat.getByteSeparator();
        char[] cArr = new char[m30549d(i11 - i10, byteSeparator.length(), bytePrefix.length(), byteSuffix.length())];
        int iM30547b = m30547b(bArr, i10, bytePrefix, byteSuffix, iArr, cArr, 0);
        for (int i12 = i10 + 1; i12 < i11; i12++) {
            iM30547b = m30547b(bArr, i12, bytePrefix, byteSuffix, iArr, cArr, m30551f(byteSeparator, cArr, iM30547b));
        }
        return C7318x.m30638v(cArr);
    }

    /* JADX INFO: renamed from: l */
    public static final String m30557l(byte[] bArr, int i10, int i11, HexFormat.BytesHexFormat bytesHexFormat, int[] iArr) {
        int length = bytesHexFormat.getByteSeparator().length();
        if (length > 1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i12 = i11 - i10;
        int iM30548c = 0;
        if (length == 0) {
            char[] cArr = new char[m30546a(((long) i12) * 2)];
            while (i10 < i11) {
                iM30548c = m30548c(bArr, i10, iArr, cArr, iM30548c);
                i10++;
            }
            return C7318x.m30638v(cArr);
        }
        char[] cArr2 = new char[m30546a((((long) i12) * 3) - 1)];
        char cCharAt = bytesHexFormat.getByteSeparator().charAt(0);
        int iM30548c2 = m30548c(bArr, i10, iArr, cArr2, 0);
        for (int i13 = i10 + 1; i13 < i11; i13++) {
            cArr2[iM30548c2] = cCharAt;
            iM30548c2 = m30548c(bArr, i13, iArr, cArr2, iM30548c2 + 1);
        }
        return C7318x.m30638v(cArr2);
    }

    /* JADX INFO: renamed from: m */
    public static final String m30558m(byte[] bArr, int i10, int i11, HexFormat.BytesHexFormat bytesHexFormat, int[] iArr) {
        int i12;
        int i13;
        int bytesPerLine = bytesHexFormat.getBytesPerLine();
        int bytesPerGroup = bytesHexFormat.getBytesPerGroup();
        String bytePrefix = bytesHexFormat.getBytePrefix();
        String byteSuffix = bytesHexFormat.getByteSuffix();
        String byteSeparator = bytesHexFormat.getByteSeparator();
        String groupSeparator = bytesHexFormat.getGroupSeparator();
        int iM30550e = m30550e(i11 - i10, bytesPerLine, bytesPerGroup, groupSeparator.length(), byteSeparator.length(), bytePrefix.length(), byteSuffix.length());
        char[] cArr = new char[iM30550e];
        int i14 = i10;
        int iM30551f = 0;
        int i15 = 0;
        int i16 = 0;
        while (i14 < i11) {
            if (i15 == bytesPerLine) {
                cArr[iM30551f] = '\n';
                iM30551f++;
                i12 = 0;
                i13 = 0;
            } else if (i16 == bytesPerGroup) {
                iM30551f = m30551f(groupSeparator, cArr, iM30551f);
                i12 = i15;
                i13 = 0;
            } else {
                i12 = i15;
                i13 = i16;
            }
            if (i13 != 0) {
                iM30551f = m30551f(byteSeparator, cArr, iM30551f);
            }
            String str = bytePrefix;
            int iM30547b = m30547b(bArr, i14, str, byteSuffix, iArr, cArr, iM30551f);
            i14++;
            i16 = i13 + 1;
            iM30551f = iM30547b;
            bytePrefix = str;
            i15 = i12 + 1;
        }
        if (iM30551f == iM30550e) {
            return C7318x.m30638v(cArr);
        }
        throw new IllegalStateException("Check failed.");
    }
}
