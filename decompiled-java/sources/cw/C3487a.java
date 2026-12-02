package cw;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.EOFException;
import java.nio.charset.Charset;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.C4722e;
import p317nv.C9056n;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.Charsets;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: cw.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0019\n\u0002\b\u0005\u001a]\u0010\u000f\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001ac\u0010\u0011\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a3\u0010\u0014\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001aW\u0010\u0016\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a1\u0010\u0018\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a#\u0010\u001a\u001a\u00020\u0007*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\"\u001a\u0010 \u001a\u00020\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m29992d2 = {"Lew/e;", BuildConfig.FLAVOR, "input", BuildConfig.FLAVOR, "pos", "limit", "encodeSet", BuildConfig.FLAVOR, "alreadyEncoded", "strict", "plusIsSpace", "unicodeAllowed", "Ljava/nio/charset/Charset;", "charset", BuildConfig.FLAVOR, "h", "(Lew/e;Ljava/lang/String;IILjava/lang/String;ZZZZLjava/nio/charset/Charset;)V", "c", "(Ljava/lang/String;IILjava/lang/String;ZZZZLjava/nio/charset/Charset;)Ljava/lang/String;", "encoded", "i", "(Lew/e;Ljava/lang/String;IIZ)V", "a", "(Ljava/lang/String;IILjava/lang/String;ZZZZ)Ljava/lang/String;", "f", "(Ljava/lang/String;IIZ)Ljava/lang/String;", "e", "(Ljava/lang/String;II)Z", BuildConfig.FLAVOR, "[C", "getHEX_DIGITS", "()[C", "HEX_DIGITS", "okhttp"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3487a {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final char[] f15131a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final String m18547a(@NotNull String str, int i10, int i11, @NotNull String encodeSet, boolean z10, boolean z11, boolean z12, boolean z13) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(encodeSet, "encodeSet");
        return m18550d(str, i10, i11, encodeSet, z10, z11, z12, z13, null, Barcode.FORMAT_ITF, null);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ String m18548b(String str, int i10, int i11, String str2, boolean z10, boolean z11, boolean z12, boolean z13, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        if ((i12 & 8) != 0) {
            z10 = false;
        }
        if ((i12 & 16) != 0) {
            z11 = false;
        }
        if ((i12 & 32) != 0) {
            z12 = false;
        }
        if ((i12 & 64) != 0) {
            z13 = false;
        }
        return m18547a(str, i10, i11, str2, z10, z11, z12, z13);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final String m18549c(@NotNull String str, int i10, int i11, @NotNull String encodeSet, boolean z10, boolean z11, boolean z12, boolean z13, @Nullable Charset charset) throws EOFException {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(encodeSet, "encodeSet");
        int iCharCount = i10;
        while (iCharCount < i11) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z13) || StringsKt.m30480Z(encodeSet, (char) iCodePointAt, false, 2, null) || ((iCodePointAt == 37 && (!z10 || (z11 && !m18551e(str, iCharCount, i11)))) || (iCodePointAt == 43 && z12)))) {
                C4722e c4722e = new C4722e();
                c4722e.mo22374L0(str, i10, iCharCount);
                m18554h(c4722e, str, iCharCount, i11, encodeSet, z10, z11, z12, z13, charset);
                return c4722e.mo22381V2();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        String strSubstring = str.substring(i10, i11);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ String m18550d(String str, int i10, int i11, String str2, boolean z10, boolean z11, boolean z12, boolean z13, Charset charset, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        if ((i12 & 8) != 0) {
            z10 = false;
        }
        if ((i12 & 16) != 0) {
            z11 = false;
        }
        if ((i12 & 32) != 0) {
            z12 = false;
        }
        if ((i12 & 64) != 0) {
            z13 = false;
        }
        if ((i12 & Barcode.FORMAT_ITF) != 0) {
            charset = null;
        }
        return m18549c(str, i10, i11, str2, z10, z11, z12, z13, charset);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m18551e(@NotNull String str, int i10, int i11) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int i12 = i10 + 2;
        return i12 < i11 && str.charAt(i10) == '%' && C9056n.m37018z(str.charAt(i10 + 1)) != -1 && C9056n.m37018z(str.charAt(i12)) != -1;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public static final String m18552f(@NotNull String str, int i10, int i11, boolean z10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        for (int i12 = i10; i12 < i11; i12++) {
            char cCharAt = str.charAt(i12);
            if (cCharAt == '%' || (cCharAt == '+' && z10)) {
                C4722e c4722e = new C4722e();
                c4722e.mo22374L0(str, i10, i12);
                m18555i(c4722e, str, i12, i11, z10);
                return c4722e.mo22381V2();
            }
        }
        String strSubstring = str.substring(i10, i11);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ String m18553g(String str, int i10, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        return m18552f(str, i10, i11, z10);
    }

    /* JADX INFO: renamed from: h */
    public static final void m18554h(@NotNull C4722e c4722e, @NotNull String input, int i10, int i11, @NotNull String encodeSet, boolean z10, boolean z11, boolean z12, boolean z13, @Nullable Charset charset) throws EOFException {
        Intrinsics.checkNotNullParameter(c4722e, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(encodeSet, "encodeSet");
        C4722e c4722e2 = null;
        while (i10 < i11) {
            int iCodePointAt = input.codePointAt(i10);
            if (z10 && (iCodePointAt == 9 || iCodePointAt == 10 || iCodePointAt == 12 || iCodePointAt == 13)) {
                Unit unit = Unit.f28062a;
            } else {
                if (iCodePointAt == 32 && encodeSet == " !\"#$&'()+,/:;<=>?@[\\]^`{|}~") {
                    c4722e.mo22363D0("+");
                } else if (iCodePointAt == 43 && z12) {
                    c4722e.mo22363D0(z10 ? "+" : "%2B");
                } else if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z13) || StringsKt.m30480Z(encodeSet, (char) iCodePointAt, false, 2, null) || (iCodePointAt == 37 && (!z10 || (z11 && !m18551e(input, i10, i11)))))) {
                    if (c4722e2 == null) {
                        c4722e2 = new C4722e();
                    }
                    if (charset == null || Intrinsics.m30301c(charset, Charsets.UTF_8)) {
                        c4722e2.mo22382X(iCodePointAt);
                    } else {
                        c4722e2.m22359A0(input, i10, Character.charCount(iCodePointAt) + i10, charset);
                    }
                    while (!c4722e2.mo22391c2()) {
                        byte b = c4722e2.readByte();
                        c4722e.writeByte(37);
                        char[] cArr = f15131a;
                        c4722e.writeByte(cArr[((b & 255) >> 4) & 15]);
                        c4722e.writeByte(cArr[b & 15]);
                    }
                    Unit unit2 = Unit.f28062a;
                } else {
                    c4722e.mo22382X(iCodePointAt);
                }
            }
            i10 += Character.charCount(iCodePointAt);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m18555i(@NotNull C4722e c4722e, @NotNull String encoded, int i10, int i11, boolean z10) {
        int i12;
        Intrinsics.checkNotNullParameter(c4722e, "<this>");
        Intrinsics.checkNotNullParameter(encoded, "encoded");
        while (i10 < i11) {
            int iCodePointAt = encoded.codePointAt(i10);
            if (iCodePointAt == 37 && (i12 = i10 + 2) < i11) {
                int iM37018z = C9056n.m37018z(encoded.charAt(i10 + 1));
                int iM37018z2 = C9056n.m37018z(encoded.charAt(i12));
                if (iM37018z == -1 || iM37018z2 == -1) {
                    c4722e.mo22382X(iCodePointAt);
                    i10 += Character.charCount(iCodePointAt);
                } else {
                    c4722e.writeByte((iM37018z << 4) + iM37018z2);
                    i10 = Character.charCount(iCodePointAt) + i12;
                }
            } else if (iCodePointAt == 43 && z10) {
                c4722e.writeByte(32);
                i10++;
            } else {
                c4722e.mo22382X(iCodePointAt);
                i10 += Character.charCount(iCodePointAt);
            }
        }
    }
}
