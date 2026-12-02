package tg;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;
import ng.AbstractC8715z;
import ng.C8697i0;
import p272lg.EnumC7566x;
import p336og.C9677g;

/* JADX INFO: renamed from: tg.a */
/* JADX INFO: loaded from: classes2.dex */
public class C11375a implements Closeable {

    /* JADX INFO: renamed from: a */
    public final Reader f41774a;

    /* JADX INFO: renamed from: j */
    public long f41783j;

    /* JADX INFO: renamed from: k */
    public int f41784k;

    /* JADX INFO: renamed from: l */
    public String f41785l;

    /* JADX INFO: renamed from: m */
    public int[] f41786m;

    /* JADX INFO: renamed from: o */
    public String[] f41788o;

    /* JADX INFO: renamed from: p */
    public int[] f41789p;

    /* JADX INFO: renamed from: b */
    public EnumC7566x f41775b = EnumC7566x.LEGACY_STRICT;

    /* JADX INFO: renamed from: c */
    public int f41776c = 255;

    /* JADX INFO: renamed from: d */
    public final char[] f41777d = new char[Barcode.FORMAT_UPC_E];

    /* JADX INFO: renamed from: e */
    public int f41778e = 0;

    /* JADX INFO: renamed from: f */
    public int f41779f = 0;

    /* JADX INFO: renamed from: g */
    public int f41780g = 0;

    /* JADX INFO: renamed from: h */
    public int f41781h = 0;

    /* JADX INFO: renamed from: i */
    public int f41782i = 0;

    /* JADX INFO: renamed from: n */
    public int f41787n = 1;

    /* JADX INFO: renamed from: tg.a$a */
    public class a extends AbstractC8715z {
        @Override // ng.AbstractC8715z
        /* JADX INFO: renamed from: a */
        public void mo35715a(C11375a c11375a) throws IOException {
            if (c11375a instanceof C9677g) {
                ((C9677g) c11375a).m38742G0();
                return;
            }
            int iM44464f = c11375a.f41782i;
            if (iM44464f == 0) {
                iM44464f = c11375a.m44464f();
            }
            if (iM44464f == 13) {
                c11375a.f41782i = 9;
            } else if (iM44464f == 12) {
                c11375a.f41782i = 8;
            } else {
                if (iM44464f != 14) {
                    throw c11375a.m44475w0("a name");
                }
                c11375a.f41782i = 10;
            }
        }
    }

    static {
        AbstractC8715z.f33202a = new a();
    }

    public C11375a(Reader reader) {
        int[] iArr = new int[32];
        this.f41786m = iArr;
        iArr[0] = 6;
        this.f41788o = new String[32];
        this.f41789p = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.f41774a = reader;
    }

    /* JADX INFO: renamed from: m */
    private String m44452m(boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('$');
        int i10 = 0;
        while (true) {
            int i11 = this.f41787n;
            if (i10 >= i11) {
                return sb2.toString();
            }
            int i12 = this.f41786m[i10];
            switch (i12) {
                case 1:
                case 2:
                    int i13 = this.f41789p[i10];
                    if (z10 && i13 > 0 && i10 == i11 - 1) {
                        i13--;
                    }
                    sb2.append('[');
                    sb2.append(i13);
                    sb2.append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sb2.append('.');
                    String str = this.f41788o[i10];
                    if (str != null) {
                        sb2.append(str);
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    throw new AssertionError("Unknown scope value: " + i12);
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: A */
    public long mo38737A() throws IOException {
        int iM44464f = this.f41782i;
        if (iM44464f == 0) {
            iM44464f = m44464f();
        }
        if (iM44464f == 15) {
            this.f41782i = 0;
            int[] iArr = this.f41789p;
            int i10 = this.f41787n - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f41783j;
        }
        if (iM44464f == 16) {
            this.f41785l = new String(this.f41777d, this.f41778e, this.f41784k);
            this.f41778e += this.f41784k;
        } else {
            if (iM44464f != 8 && iM44464f != 9 && iM44464f != 10) {
                throw m44475w0("a long");
            }
            if (iM44464f == 10) {
                this.f41785l = m44455O();
            } else {
                this.f41785l = m44454L(iM44464f == 8 ? '\'' : '\"');
            }
            try {
                long j10 = Long.parseLong(this.f41785l);
                this.f41782i = 0;
                int[] iArr2 = this.f41789p;
                int i11 = this.f41787n - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return j10;
            } catch (NumberFormatException unused) {
            }
        }
        this.f41782i = 11;
        double d10 = Double.parseDouble(this.f41785l);
        long j11 = (long) d10;
        if (j11 != d10) {
            throw new NumberFormatException("Expected a long but was " + this.f41785l + m44474u());
        }
        this.f41785l = null;
        this.f41782i = 0;
        int[] iArr3 = this.f41789p;
        int i12 = this.f41787n - 1;
        iArr3[i12] = iArr3[i12] + 1;
        return j11;
    }

    /* JADX INFO: renamed from: E */
    public String mo38739E() throws IOException {
        String strM44454L;
        int iM44464f = this.f41782i;
        if (iM44464f == 0) {
            iM44464f = m44464f();
        }
        if (iM44464f == 14) {
            strM44454L = m44455O();
        } else if (iM44464f == 12) {
            strM44454L = m44454L('\'');
        } else {
            if (iM44464f != 13) {
                throw m44475w0("a name");
            }
            strM44454L = m44454L('\"');
        }
        this.f41782i = 0;
        this.f41788o[this.f41787n - 1] = strM44454L;
        return strM44454L;
    }

    /* JADX INFO: renamed from: I */
    public final int m44453I(boolean z10) throws IOException {
        char[] cArr = this.f41777d;
        int i10 = this.f41778e;
        int i11 = this.f41779f;
        while (true) {
            if (i10 == i11) {
                this.f41778e = i10;
                if (!m44468k(1)) {
                    if (!z10) {
                        return -1;
                    }
                    throw new EOFException("End of input" + m44474u());
                }
                i10 = this.f41778e;
                i11 = this.f41779f;
            }
            int i12 = i10 + 1;
            char c10 = cArr[i10];
            if (c10 == '\n') {
                this.f41780g++;
                this.f41781h = i12;
            } else if (c10 != ' ' && c10 != '\r' && c10 != '\t') {
                if (c10 == '/') {
                    this.f41778e = i12;
                    if (i12 == i11) {
                        this.f41778e = i10;
                        boolean zM44468k = m44468k(2);
                        this.f41778e++;
                        if (!zM44468k) {
                        }
                        return c10;
                    }
                    m44460d();
                    int i13 = this.f41778e;
                    char c11 = cArr[i13];
                    if (c11 == '*') {
                        this.f41778e = i13 + 1;
                        if (!m44466h0("*/")) {
                            throw m44473s0("Unterminated comment");
                        }
                        i10 = this.f41778e + 2;
                        i11 = this.f41779f;
                    } else {
                        if (c11 != '/') {
                            return c10;
                        }
                        this.f41778e = i13 + 1;
                        m44467i0();
                        i10 = this.f41778e;
                        i11 = this.f41779f;
                    }
                } else {
                    if (c10 != '#') {
                        this.f41778e = i12;
                        return c10;
                    }
                    this.f41778e = i12;
                    m44460d();
                    m44467i0();
                    i10 = this.f41778e;
                    i11 = this.f41779f;
                }
            }
            i10 = i12;
        }
    }

    /* JADX INFO: renamed from: K */
    public void mo38744K() throws IOException {
        int iM44464f = this.f41782i;
        if (iM44464f == 0) {
            iM44464f = m44464f();
        }
        if (iM44464f != 7) {
            throw m44475w0("null");
        }
        this.f41782i = 0;
        int[] iArr = this.f41789p;
        int i10 = this.f41787n - 1;
        iArr[i10] = iArr[i10] + 1;
    }

    /* JADX INFO: renamed from: L */
    public final String m44454L(char c10) throws C11378d {
        int i10;
        char[] cArr = this.f41777d;
        StringBuilder sb2 = null;
        do {
            int i11 = this.f41778e;
            int i12 = this.f41779f;
            while (true) {
                int i13 = i12;
                i10 = i11;
                while (true) {
                    if (i11 < i13) {
                        int i14 = i11 + 1;
                        char c11 = cArr[i11];
                        if (this.f41775b == EnumC7566x.STRICT && c11 < ' ') {
                            throw m44473s0("Unescaped control characters (\\u0000-\\u001F) are not allowed in strict mode");
                        }
                        if (c11 == c10) {
                            this.f41778e = i14;
                            int i15 = (i14 - i10) - 1;
                            if (sb2 == null) {
                                return new String(cArr, i10, i15);
                            }
                            sb2.append(cArr, i10, i15);
                            return sb2.toString();
                        }
                        if (c11 == '\\') {
                            this.f41778e = i14;
                            int i16 = i14 - i10;
                            int i17 = i16 - 1;
                            if (sb2 == null) {
                                sb2 = new StringBuilder(Math.max(i16 * 2, 16));
                            }
                            sb2.append(cArr, i10, i17);
                            sb2.append(m44459c0());
                            i11 = this.f41778e;
                            i12 = this.f41779f;
                        } else {
                            if (c11 == '\n') {
                                this.f41780g++;
                                this.f41781h = i14;
                            }
                            i11 = i14;
                        }
                    }
                }
            }
            if (sb2 == null) {
                sb2 = new StringBuilder(Math.max((i11 - i10) * 2, 16));
            }
            sb2.append(cArr, i10, i11 - i10);
            this.f41778e = i11;
        } while (m44468k(1));
        throw m44473s0("Unterminated string");
    }

    /* JADX INFO: renamed from: N */
    public String mo38745N() throws IOException {
        String str;
        int iM44464f = this.f41782i;
        if (iM44464f == 0) {
            iM44464f = m44464f();
        }
        if (iM44464f == 10) {
            str = m44455O();
        } else if (iM44464f == 8) {
            str = m44454L('\'');
        } else if (iM44464f == 9) {
            str = m44454L('\"');
        } else if (iM44464f == 11) {
            str = this.f41785l;
            this.f41785l = null;
        } else if (iM44464f == 15) {
            str = Long.toString(this.f41783j);
        } else {
            if (iM44464f != 16) {
                throw m44475w0("a string");
            }
            str = new String(this.f41777d, this.f41778e, this.f41784k);
            this.f41778e += this.f41784k;
        }
        this.f41782i = 0;
        int[] iArr = this.f41789p;
        int i10 = this.f41787n - 1;
        iArr[i10] = iArr[i10] + 1;
        return str;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    /* JADX INFO: renamed from: O */
    public final String m44455O() throws C11378d {
        String string;
        StringBuilder sb2 = null;
        int i10 = 0;
        while (true) {
            int i11 = 0;
            while (true) {
                int i12 = this.f41778e;
                if (i12 + i11 < this.f41779f) {
                    char c10 = this.f41777d[i12 + i11];
                    if (c10 != '\t' && c10 != '\n' && c10 != '\f' && c10 != '\r' && c10 != ' ') {
                        if (c10 != '#') {
                            if (c10 != ',') {
                                if (c10 != '/' && c10 != '=') {
                                    if (c10 != '{' && c10 != '}' && c10 != ':') {
                                        if (c10 != ';') {
                                            switch (c10) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i11++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        m44460d();
                    }
                    i10 = i11;
                } else if (i11 >= this.f41777d.length) {
                    if (sb2 == null) {
                        sb2 = new StringBuilder(Math.max(i11, 16));
                    }
                    sb2.append(this.f41777d, this.f41778e, i11);
                    this.f41778e += i11;
                    if (!m44468k(1)) {
                    }
                } else if (!m44468k(i11 + 1)) {
                    i10 = i11;
                }
                if (sb2 == null) {
                    string = new String(this.f41777d, this.f41778e, i10);
                } else {
                    sb2.append(this.f41777d, this.f41778e, i10);
                    string = sb2.toString();
                }
                this.f41778e += i10;
                return string;
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    public EnumC11376b mo38746Q() throws IOException {
        int iM44464f = this.f41782i;
        if (iM44464f == 0) {
            iM44464f = m44464f();
        }
        switch (iM44464f) {
            case 1:
                return EnumC11376b.BEGIN_OBJECT;
            case 2:
                return EnumC11376b.END_OBJECT;
            case 3:
                return EnumC11376b.BEGIN_ARRAY;
            case 4:
                return EnumC11376b.END_ARRAY;
            case 5:
            case 6:
                return EnumC11376b.BOOLEAN;
            case 7:
                return EnumC11376b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return EnumC11376b.STRING;
            case 12:
            case 13:
            case 14:
                return EnumC11376b.NAME;
            case 15:
            case 16:
                return EnumC11376b.NUMBER;
            case 17:
                return EnumC11376b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: T */
    public final int m44456T() {
        String str;
        String str2;
        int i10;
        char c10 = this.f41777d[this.f41778e];
        if (c10 == 't' || c10 == 'T') {
            str = "true";
            str2 = "TRUE";
            i10 = 5;
        } else if (c10 == 'f' || c10 == 'F') {
            str = "false";
            str2 = "FALSE";
            i10 = 6;
        } else {
            if (c10 != 'n' && c10 != 'N') {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i10 = 7;
        }
        boolean z10 = this.f41775b != EnumC7566x.STRICT;
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (this.f41778e + i11 >= this.f41779f && !m44468k(i11 + 1)) {
                return 0;
            }
            char c11 = this.f41777d[this.f41778e + i11];
            if (c11 != str.charAt(i11) && (!z10 || c11 != str2.charAt(i11))) {
                return 0;
            }
        }
        if ((this.f41778e + length < this.f41779f || m44468k(length + 1)) && m44472s(this.f41777d[this.f41778e + length])) {
            return 0;
        }
        this.f41778e += length;
        this.f41782i = i10;
        return i10;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:85:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x00da  */
    /* JADX WARN: Code duplicated, block: B:91:0x00e1  */
    /* JADX INFO: renamed from: Y */
    public final int m44457Y() {
        char c10;
        int i10;
        char[] cArr = this.f41777d;
        int i11 = this.f41778e;
        int i12 = this.f41779f;
        int i13 = 0;
        int i14 = 0;
        char c11 = 0;
        boolean z10 = false;
        int i15 = 1;
        long j10 = 0;
        while (true) {
            char c12 = 2;
            if (i11 + i14 != i12) {
                c10 = cArr[i11 + i14];
                i10 = i13;
                if (c10 != '+') {
                    if (c10 != 'E' || c10 == 'e') {
                        if (c11 == 2 && c11 != 4) {
                            return i10;
                        }
                        c11 = 5;
                    } else if (c10 == '-') {
                        c12 = 6;
                        if (c11 == 0) {
                            c11 = 1;
                            z10 = true;
                        } else if (c11 != 5) {
                            return i10;
                        }
                    } else if (c10 != '.') {
                        if (c10 < '0' || c10 > '9') {
                            if (!m44472s(c10)) {
                                break;
                            }
                            return i10;
                        }
                        if (c11 == 1 || c11 == 0) {
                            j10 = -(c10 - '0');
                        } else if (c11 == 2) {
                            if (j10 == 0) {
                                return i10;
                            }
                            long j11 = (10 * j10) - ((long) (c10 - '0'));
                            i15 &= (j10 > -922337203685477580L || (j10 == -922337203685477580L && j11 < j10)) ? 1 : i10;
                            j10 = j11;
                        } else if (c11 == 3) {
                            c11 = 4;
                        } else if (c11 == 5 || c11 == 6) {
                            c11 = 7;
                        }
                    } else {
                        if (c11 != 2) {
                            return i10;
                        }
                        c11 = 3;
                    }
                    i14++;
                    i13 = i10;
                } else {
                    c12 = 6;
                    if (c11 != 5) {
                        return i10;
                    }
                }
                c11 = c12;
                i14++;
                i13 = i10;
            } else {
                if (i14 == cArr.length) {
                    return i13;
                }
                if (!m44468k(i14 + 1)) {
                    i10 = i13;
                    break;
                }
                i11 = this.f41778e;
                i12 = this.f41779f;
                c10 = cArr[i11 + i14];
                i10 = i13;
                if (c10 != '+') {
                    if (c10 != 'E') {
                        if (c11 == 2) {
                        }
                        c11 = 5;
                    } else {
                        if (c11 == 2) {
                        }
                        c11 = 5;
                    }
                    i14++;
                    i13 = i10;
                } else {
                    c12 = 6;
                    if (c11 != 5) {
                        return i10;
                    }
                }
                c11 = c12;
                i14++;
                i13 = i10;
            }
        }
        if (c11 == 2 && i15 != 0 && ((j10 != Long.MIN_VALUE || z10) && (j10 != 0 || !z10))) {
            if (!z10) {
                j10 = -j10;
            }
            this.f41783j = j10;
            this.f41778e += i14;
            this.f41782i = 15;
            return 15;
        }
        if (c11 != 2 && c11 != 4 && c11 != 7) {
            return i10;
        }
        this.f41784k = i14;
        this.f41782i = 16;
        return 16;
    }

    /* JADX INFO: renamed from: b */
    public void mo38747b() throws IOException {
        int iM44464f = this.f41782i;
        if (iM44464f == 0) {
            iM44464f = m44464f();
        }
        if (iM44464f != 3) {
            throw m44475w0("BEGIN_ARRAY");
        }
        m44458b0(1);
        this.f41789p[this.f41787n - 1] = 0;
        this.f41782i = 0;
    }

    /* JADX INFO: renamed from: b0 */
    public final void m44458b0(int i10) throws C11378d {
        int i11 = this.f41787n;
        if (i11 - 1 >= this.f41776c) {
            throw new C11378d("Nesting limit " + this.f41776c + " reached" + m44474u());
        }
        int[] iArr = this.f41786m;
        if (i11 == iArr.length) {
            int i12 = i11 * 2;
            this.f41786m = Arrays.copyOf(iArr, i12);
            this.f41789p = Arrays.copyOf(this.f41789p, i12);
            this.f41788o = (String[]) Arrays.copyOf(this.f41788o, i12);
        }
        int[] iArr2 = this.f41786m;
        int i13 = this.f41787n;
        this.f41787n = i13 + 1;
        iArr2[i13] = i10;
    }

    /* JADX INFO: renamed from: c */
    public void mo38748c() throws IOException {
        int iM44464f = this.f41782i;
        if (iM44464f == 0) {
            iM44464f = m44464f();
        }
        if (iM44464f != 1) {
            throw m44475w0("BEGIN_OBJECT");
        }
        m44458b0(3);
        this.f41782i = 0;
    }

    /* JADX INFO: renamed from: c0 */
    public final char m44459c0() throws C11378d {
        int i10;
        if (this.f41778e == this.f41779f && !m44468k(1)) {
            throw m44473s0("Unterminated escape sequence");
        }
        char[] cArr = this.f41777d;
        int i11 = this.f41778e;
        int i12 = i11 + 1;
        this.f41778e = i12;
        char c10 = cArr[i11];
        if (c10 != '\n') {
            if (c10 != '\"') {
                if (c10 != '\'') {
                    if (c10 != '/' && c10 != '\\') {
                        if (c10 == 'b') {
                            return '\b';
                        }
                        if (c10 == 'f') {
                            return '\f';
                        }
                        if (c10 == 'n') {
                            return '\n';
                        }
                        if (c10 == 'r') {
                            return '\r';
                        }
                        if (c10 == 't') {
                            return '\t';
                        }
                        if (c10 != 'u') {
                            throw m44473s0("Invalid escape sequence");
                        }
                        if (i11 + 5 > this.f41779f && !m44468k(4)) {
                            throw m44473s0("Unterminated escape sequence");
                        }
                        int i13 = this.f41778e;
                        int i14 = i13 + 4;
                        int i15 = 0;
                        while (i13 < i14) {
                            char c11 = this.f41777d[i13];
                            int i16 = i15 << 4;
                            if (c11 >= '0' && c11 <= '9') {
                                i10 = c11 - '0';
                            } else if (c11 >= 'a' && c11 <= 'f') {
                                i10 = c11 - 'W';
                            } else {
                                if (c11 < 'A' || c11 > 'F') {
                                    throw m44473s0("Malformed Unicode escape \\u" + new String(this.f41777d, this.f41778e, 4));
                                }
                                i10 = c11 - '7';
                            }
                            i15 = i16 + i10;
                            i13++;
                        }
                        this.f41778e += 4;
                        return (char) i15;
                    }
                }
            }
            return c10;
        }
        if (this.f41775b == EnumC7566x.STRICT) {
            throw m44473s0("Cannot escape a newline character in strict mode");
        }
        this.f41780g++;
        this.f41781h = i12;
        if (this.f41775b == EnumC7566x.STRICT) {
            throw m44473s0("Invalid escaped character \"'\" in strict mode");
        }
        return c10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f41782i = 0;
        this.f41786m[0] = 8;
        this.f41787n = 1;
        this.f41774a.close();
    }

    /* JADX INFO: renamed from: d */
    public final void m44460d() throws C11378d {
        if (this.f41775b != EnumC7566x.LENIENT) {
            throw m44473s0("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: d0 */
    public final void m44461d0(boolean z10) {
        m44463e0(z10 ? EnumC7566x.LENIENT : EnumC7566x.LEGACY_STRICT);
    }

    /* JADX INFO: renamed from: e */
    public final void m44462e() throws IOException {
        m44453I(true);
        int i10 = this.f41778e;
        this.f41778e = i10 - 1;
        if (i10 + 4 <= this.f41779f || m44468k(5)) {
            int i11 = this.f41778e;
            char[] cArr = this.f41777d;
            if (cArr[i11] == ')' && cArr[i11 + 1] == ']' && cArr[i11 + 2] == '}' && cArr[i11 + 3] == '\'' && cArr[i11 + 4] == '\n') {
                this.f41778e = i11 + 5;
            }
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final void m44463e0(EnumC7566x enumC7566x) {
        Objects.requireNonNull(enumC7566x);
        this.f41775b = enumC7566x;
    }

    /* JADX INFO: renamed from: f */
    public int m44464f() throws IOException {
        int iM44453I;
        int[] iArr = this.f41786m;
        int i10 = this.f41787n;
        int i11 = iArr[i10 - 1];
        if (i11 == 1) {
            iArr[i10 - 1] = 2;
        } else if (i11 == 2) {
            int iM44453I2 = m44453I(true);
            if (iM44453I2 != 44) {
                if (iM44453I2 != 59) {
                    if (iM44453I2 != 93) {
                        throw m44473s0("Unterminated array");
                    }
                    this.f41782i = 4;
                    return 4;
                }
                m44460d();
            }
        } else {
            if (i11 == 3 || i11 == 5) {
                iArr[i10 - 1] = 4;
                if (i11 == 5 && (iM44453I = m44453I(true)) != 44) {
                    if (iM44453I != 59) {
                        if (iM44453I != 125) {
                            throw m44473s0("Unterminated object");
                        }
                        this.f41782i = 2;
                        return 2;
                    }
                    m44460d();
                }
                int iM44453I3 = m44453I(true);
                if (iM44453I3 == 34) {
                    this.f41782i = 13;
                    return 13;
                }
                if (iM44453I3 == 39) {
                    m44460d();
                    this.f41782i = 12;
                    return 12;
                }
                if (iM44453I3 == 125) {
                    if (i11 == 5) {
                        throw m44473s0("Expected name");
                    }
                    this.f41782i = 2;
                    return 2;
                }
                m44460d();
                this.f41778e--;
                if (!m44472s((char) iM44453I3)) {
                    throw m44473s0("Expected name");
                }
                this.f41782i = 14;
                return 14;
            }
            if (i11 == 4) {
                iArr[i10 - 1] = 5;
                int iM44453I4 = m44453I(true);
                if (iM44453I4 != 58) {
                    if (iM44453I4 != 61) {
                        throw m44473s0("Expected ':'");
                    }
                    m44460d();
                    if (this.f41778e < this.f41779f || m44468k(1)) {
                        char[] cArr = this.f41777d;
                        int i12 = this.f41778e;
                        if (cArr[i12] == '>') {
                            this.f41778e = i12 + 1;
                        }
                    }
                }
            } else if (i11 == 6) {
                if (this.f41775b == EnumC7566x.LENIENT) {
                    m44462e();
                }
                this.f41786m[this.f41787n - 1] = 7;
            } else if (i11 == 7) {
                if (m44453I(false) == -1) {
                    this.f41782i = 17;
                    return 17;
                }
                m44460d();
                this.f41778e--;
            } else if (i11 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iM44453I5 = m44453I(true);
        if (iM44453I5 == 34) {
            this.f41782i = 9;
            return 9;
        }
        if (iM44453I5 == 39) {
            m44460d();
            this.f41782i = 8;
            return 8;
        }
        if (iM44453I5 != 44 && iM44453I5 != 59) {
            if (iM44453I5 == 91) {
                this.f41782i = 3;
                return 3;
            }
            if (iM44453I5 != 93) {
                if (iM44453I5 == 123) {
                    this.f41782i = 1;
                    return 1;
                }
                this.f41778e--;
                int iM44456T = m44456T();
                if (iM44456T != 0) {
                    return iM44456T;
                }
                int iM44457Y = m44457Y();
                if (iM44457Y != 0) {
                    return iM44457Y;
                }
                if (!m44472s(this.f41777d[this.f41778e])) {
                    throw m44473s0("Expected value");
                }
                m44460d();
                this.f41782i = 10;
                return 10;
            }
            if (i11 == 1) {
                this.f41782i = 4;
                return 4;
            }
        }
        if (i11 != 1 && i11 != 2) {
            throw m44473s0("Unexpected value");
        }
        m44460d();
        this.f41778e--;
        this.f41782i = 7;
        return 7;
    }

    /* JADX INFO: renamed from: f0 */
    public final void m44465f0(char c10) throws C11378d {
        char[] cArr = this.f41777d;
        do {
            int i10 = this.f41778e;
            int i11 = this.f41779f;
            while (i10 < i11) {
                int i12 = i10 + 1;
                char c11 = cArr[i10];
                if (c11 == c10) {
                    this.f41778e = i12;
                    return;
                }
                if (c11 == '\\') {
                    this.f41778e = i12;
                    m44459c0();
                    i10 = this.f41778e;
                    i11 = this.f41779f;
                } else {
                    if (c11 == '\n') {
                        this.f41780g++;
                        this.f41781h = i12;
                    }
                    i10 = i12;
                }
            }
            this.f41778e = i10;
        } while (m44468k(1));
        throw m44473s0("Unterminated string");
    }

    /* JADX INFO: renamed from: g */
    public void mo38749g() throws IOException {
        int iM44464f = this.f41782i;
        if (iM44464f == 0) {
            iM44464f = m44464f();
        }
        if (iM44464f != 4) {
            throw m44475w0("END_ARRAY");
        }
        int i10 = this.f41787n;
        this.f41787n = i10 - 1;
        int[] iArr = this.f41789p;
        int i11 = i10 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f41782i = 0;
    }

    /* JADX INFO: renamed from: h */
    public void mo38750h() throws IOException {
        int iM44464f = this.f41782i;
        if (iM44464f == 0) {
            iM44464f = m44464f();
        }
        if (iM44464f != 2) {
            throw m44475w0("END_OBJECT");
        }
        int i10 = this.f41787n;
        int i11 = i10 - 1;
        this.f41787n = i11;
        this.f41788o[i11] = null;
        int[] iArr = this.f41789p;
        int i12 = i10 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f41782i = 0;
    }

    /* JADX INFO: renamed from: h0 */
    public final boolean m44466h0(String str) {
        int length = str.length();
        while (true) {
            if (this.f41778e + length > this.f41779f && !m44468k(length)) {
                return false;
            }
            char[] cArr = this.f41777d;
            int i10 = this.f41778e;
            if (cArr[i10] != '\n') {
                for (int i11 = 0; i11 < length; i11++) {
                    if (this.f41777d[this.f41778e + i11] == str.charAt(i11)) {
                    }
                }
                return true;
            }
            this.f41780g++;
            this.f41781h = i10 + 1;
            this.f41778e++;
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final void m44467i0() {
        char c10;
        do {
            if (this.f41778e >= this.f41779f && !m44468k(1)) {
                return;
            }
            char[] cArr = this.f41777d;
            int i10 = this.f41778e;
            int i11 = i10 + 1;
            this.f41778e = i11;
            c10 = cArr[i10];
            if (c10 == '\n') {
                this.f41780g++;
                this.f41781h = i11;
                return;
            }
        } while (c10 != '\r');
    }

    /* JADX INFO: renamed from: k */
    public final boolean m44468k(int i10) throws IOException {
        int i11;
        int i12;
        char[] cArr = this.f41777d;
        int i13 = this.f41781h;
        int i14 = this.f41778e;
        this.f41781h = i13 - i14;
        int i15 = this.f41779f;
        if (i15 != i14) {
            int i16 = i15 - i14;
            this.f41779f = i16;
            System.arraycopy(cArr, i14, cArr, 0, i16);
        } else {
            this.f41779f = 0;
        }
        this.f41778e = 0;
        do {
            Reader reader = this.f41774a;
            int i17 = this.f41779f;
            int i18 = reader.read(cArr, i17, cArr.length - i17);
            if (i18 == -1) {
                return false;
            }
            i11 = this.f41779f + i18;
            this.f41779f = i11;
            if (this.f41780g == 0 && (i12 = this.f41781h) == 0 && i11 > 0 && cArr[0] == 65279) {
                this.f41778e++;
                this.f41781h = i12 + 1;
                i10++;
            }
        } while (i11 < i10);
        return true;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m44469k0() throws C11378d {
        do {
            int i10 = 0;
            while (true) {
                int i11 = this.f41778e;
                if (i11 + i10 < this.f41779f) {
                    char c10 = this.f41777d[i11 + i10];
                    if (c10 != '\t' && c10 != '\n' && c10 != '\f' && c10 != '\r' && c10 != ' ') {
                        if (c10 != '#') {
                            if (c10 != ',') {
                                if (c10 != '/' && c10 != '=') {
                                    if (c10 != '{' && c10 != '}' && c10 != ':') {
                                        if (c10 != ';') {
                                            switch (c10) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i10++;
                                                    break;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        m44460d();
                    }
                    this.f41778e += i10;
                    return;
                }
                this.f41778e = i11 + i10;
            }
        } while (m44468k(1));
    }

    /* JADX INFO: renamed from: n */
    public String mo38752n() {
        return m44452m(true);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: n0 */
    public void mo38753n0() throws IOException {
        int i10 = 0;
        do {
            int iM44464f = this.f41782i;
            if (iM44464f == 0) {
                iM44464f = m44464f();
            }
            switch (iM44464f) {
                case 1:
                    m44458b0(3);
                    i10++;
                    this.f41782i = 0;
                    break;
                case 2:
                    if (i10 == 0) {
                        this.f41788o[this.f41787n - 1] = null;
                    }
                    this.f41787n--;
                    i10--;
                    this.f41782i = 0;
                    break;
                case 3:
                    m44458b0(1);
                    i10++;
                    this.f41782i = 0;
                    break;
                case 4:
                    this.f41787n--;
                    i10--;
                    this.f41782i = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                default:
                    this.f41782i = 0;
                    break;
                case 8:
                    m44465f0('\'');
                    this.f41782i = 0;
                    break;
                case 9:
                    m44465f0('\"');
                    this.f41782i = 0;
                    break;
                case 10:
                    m44469k0();
                    this.f41782i = 0;
                    break;
                case 12:
                    m44465f0('\'');
                    if (i10 == 0) {
                        this.f41788o[this.f41787n - 1] = "<skipped>";
                    }
                    this.f41782i = 0;
                    break;
                case 13:
                    m44465f0('\"');
                    if (i10 == 0) {
                        this.f41788o[this.f41787n - 1] = "<skipped>";
                    }
                    this.f41782i = 0;
                    break;
                case 14:
                    m44469k0();
                    if (i10 == 0) {
                        this.f41788o[this.f41787n - 1] = "<skipped>";
                    }
                    this.f41782i = 0;
                    break;
                case 16:
                    this.f41778e += this.f41784k;
                    this.f41782i = 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i10 > 0);
        int[] iArr = this.f41789p;
        int i11 = this.f41787n - 1;
        iArr[i11] = iArr[i11] + 1;
    }

    /* JADX INFO: renamed from: o */
    public final EnumC7566x m44470o() {
        return this.f41775b;
    }

    /* JADX INFO: renamed from: p */
    public boolean mo38754p() throws IOException {
        int iM44464f = this.f41782i;
        if (iM44464f == 0) {
            iM44464f = m44464f();
        }
        return (iM44464f == 2 || iM44464f == 4 || iM44464f == 17) ? false : true;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m44471r() {
        return this.f41775b == EnumC7566x.LENIENT;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m44472s(char c10) throws C11378d {
        if (c10 == '\t' || c10 == '\n' || c10 == '\f' || c10 == '\r' || c10 == ' ') {
            return false;
        }
        if (c10 != '#') {
            if (c10 == ',') {
                return false;
            }
            if (c10 != '/' && c10 != '=') {
                if (c10 == '{' || c10 == '}' || c10 == ':') {
                    return false;
                }
                if (c10 != ';') {
                    switch (c10) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m44460d();
        return false;
    }

    /* JADX INFO: renamed from: s0 */
    public final C11378d m44473s0(String str) throws C11378d {
        throw new C11378d(str + m44474u() + "\nSee " + C8697i0.m35645a("malformed-json"));
    }

    public String toString() {
        return getClass().getSimpleName() + m44474u();
    }

    /* JADX INFO: renamed from: u */
    public String m44474u() {
        return " at line " + (this.f41780g + 1) + " column " + ((this.f41778e - this.f41781h) + 1) + " path " + mo38756x();
    }

    /* JADX INFO: renamed from: w */
    public boolean mo38755w() throws IOException {
        int iM44464f = this.f41782i;
        if (iM44464f == 0) {
            iM44464f = m44464f();
        }
        if (iM44464f == 5) {
            this.f41782i = 0;
            int[] iArr = this.f41789p;
            int i10 = this.f41787n - 1;
            iArr[i10] = iArr[i10] + 1;
            return true;
        }
        if (iM44464f != 6) {
            throw m44475w0("a boolean");
        }
        this.f41782i = 0;
        int[] iArr2 = this.f41789p;
        int i11 = this.f41787n - 1;
        iArr2[i11] = iArr2[i11] + 1;
        return false;
    }

    /* JADX INFO: renamed from: w0 */
    public final IllegalStateException m44475w0(String str) {
        return new IllegalStateException("Expected " + str + " but was " + mo38746Q() + m44474u() + "\nSee " + C8697i0.m35645a(mo38746Q() == EnumC11376b.NULL ? "adapter-not-null-safe" : "unexpected-json-structure"));
    }

    /* JADX INFO: renamed from: x */
    public String mo38756x() {
        return m44452m(false);
    }

    /* JADX INFO: renamed from: y */
    public double mo38758y() throws IOException {
        int iM44464f = this.f41782i;
        if (iM44464f == 0) {
            iM44464f = m44464f();
        }
        if (iM44464f == 15) {
            this.f41782i = 0;
            int[] iArr = this.f41789p;
            int i10 = this.f41787n - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f41783j;
        }
        if (iM44464f == 16) {
            this.f41785l = new String(this.f41777d, this.f41778e, this.f41784k);
            this.f41778e += this.f41784k;
        } else if (iM44464f == 8 || iM44464f == 9) {
            this.f41785l = m44454L(iM44464f == 8 ? '\'' : '\"');
        } else if (iM44464f == 10) {
            this.f41785l = m44455O();
        } else if (iM44464f != 11) {
            throw m44475w0("a double");
        }
        this.f41782i = 11;
        double d10 = Double.parseDouble(this.f41785l);
        if (this.f41775b != EnumC7566x.LENIENT && (Double.isNaN(d10) || Double.isInfinite(d10))) {
            throw m44473s0("JSON forbids NaN and infinities: " + d10);
        }
        this.f41785l = null;
        this.f41782i = 0;
        int[] iArr2 = this.f41789p;
        int i11 = this.f41787n - 1;
        iArr2[i11] = iArr2[i11] + 1;
        return d10;
    }

    /* JADX INFO: renamed from: z */
    public int mo38759z() throws IOException {
        int iM44464f = this.f41782i;
        if (iM44464f == 0) {
            iM44464f = m44464f();
        }
        if (iM44464f == 15) {
            long j10 = this.f41783j;
            int i10 = (int) j10;
            if (j10 == i10) {
                this.f41782i = 0;
                int[] iArr = this.f41789p;
                int i11 = this.f41787n - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
            throw new NumberFormatException("Expected an int but was " + this.f41783j + m44474u());
        }
        if (iM44464f == 16) {
            this.f41785l = new String(this.f41777d, this.f41778e, this.f41784k);
            this.f41778e += this.f41784k;
        } else {
            if (iM44464f != 8 && iM44464f != 9 && iM44464f != 10) {
                throw m44475w0("an int");
            }
            if (iM44464f == 10) {
                this.f41785l = m44455O();
            } else {
                this.f41785l = m44454L(iM44464f == 8 ? '\'' : '\"');
            }
            try {
                int i12 = Integer.parseInt(this.f41785l);
                this.f41782i = 0;
                int[] iArr2 = this.f41789p;
                int i13 = this.f41787n - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return i12;
            } catch (NumberFormatException unused) {
            }
        }
        this.f41782i = 11;
        double d10 = Double.parseDouble(this.f41785l);
        int i14 = (int) d10;
        if (i14 != d10) {
            throw new NumberFormatException("Expected an int but was " + this.f41785l + m44474u());
        }
        this.f41785l = null;
        this.f41782i = 0;
        int[] iArr3 = this.f41789p;
        int i15 = this.f41787n - 1;
        iArr3[i15] = iArr3[i15] + 1;
        return i14;
    }
}
