package tg;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import p272lg.C7547e;
import p272lg.EnumC7566x;

/* JADX INFO: renamed from: tg.c */
/* JADX INFO: loaded from: classes2.dex */
public class C11377c implements Closeable, Flushable {

    /* JADX INFO: renamed from: l */
    public static final Pattern f41801l = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* JADX INFO: renamed from: m */
    public static final String[] f41802m = new String[Barcode.FORMAT_ITF];

    /* JADX INFO: renamed from: n */
    public static final String[] f41803n;

    /* JADX INFO: renamed from: a */
    public final Writer f41804a;

    /* JADX INFO: renamed from: b */
    public int[] f41805b = new int[32];

    /* JADX INFO: renamed from: c */
    public int f41806c = 0;

    /* JADX INFO: renamed from: d */
    public C7547e f41807d;

    /* JADX INFO: renamed from: e */
    public String f41808e;

    /* JADX INFO: renamed from: f */
    public String f41809f;

    /* JADX INFO: renamed from: g */
    public boolean f41810g;

    /* JADX INFO: renamed from: h */
    public EnumC7566x f41811h;

    /* JADX INFO: renamed from: i */
    public boolean f41812i;

    /* JADX INFO: renamed from: j */
    public String f41813j;

    /* JADX INFO: renamed from: k */
    public boolean f41814k;

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f41802m[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f41802m;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f41803n = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public C11377c(Writer writer) {
        m44494y(6);
        this.f41811h = EnumC7566x.LEGACY_STRICT;
        this.f41814k = true;
        Objects.requireNonNull(writer, "out == null");
        this.f41804a = writer;
        m44478A(C7547e.f28798d);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m44477a(Class<? extends Number> cls) {
        return cls == Integer.class || cls == Long.class || cls == Byte.class || cls == Short.class || cls == BigDecimal.class || cls == BigInteger.class || cls == AtomicInteger.class || cls == AtomicLong.class;
    }

    /* JADX INFO: renamed from: A */
    public final void m44478A(C7547e c7547e) {
        Objects.requireNonNull(c7547e);
        this.f41807d = c7547e;
        this.f41809f = ",";
        if (c7547e.m31284c()) {
            this.f41808e = ": ";
            if (this.f41807d.m31283b().isEmpty()) {
                this.f41809f = ", ";
            }
        } else {
            this.f41808e = ":";
        }
        this.f41810g = this.f41807d.m31283b().isEmpty() && this.f41807d.m31282a().isEmpty();
    }

    /* JADX INFO: renamed from: E */
    public final void m44479E(boolean z10) {
        this.f41812i = z10;
    }

    /* JADX INFO: renamed from: I */
    public final void m44480I(boolean z10) {
        this.f41814k = z10;
    }

    /* JADX INFO: renamed from: K */
    public final void m44481K(EnumC7566x enumC7566x) {
        Objects.requireNonNull(enumC7566x);
        this.f41811h = enumC7566x;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    /* JADX INFO: renamed from: L */
    public final void m44482L(String str) throws IOException {
        String str2;
        String[] strArr = this.f41812i ? f41803n : f41802m;
        this.f41804a.write(34);
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i10 < i11) {
                        this.f41804a.write(str, i10, i11 - i10);
                    }
                    this.f41804a.write(str2);
                    i10 = i11 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i10 < i11) {
                    this.f41804a.write(str, i10, i11 - i10);
                }
                this.f41804a.write(str2);
                i10 = i11 + 1;
            }
        }
        if (i10 < length) {
            this.f41804a.write(str, i10, length - i10);
        }
        this.f41804a.write(34);
    }

    /* JADX INFO: renamed from: N */
    public C11377c mo38761N(double d10) throws IOException {
        m44485c0();
        if (this.f41811h == EnumC7566x.LENIENT || !(Double.isNaN(d10) || Double.isInfinite(d10))) {
            m44484c();
            this.f41804a.append((CharSequence) Double.toString(d10));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d10);
    }

    /* JADX INFO: renamed from: O */
    public C11377c mo38762O(long j10) throws IOException {
        m44485c0();
        m44484c();
        this.f41804a.write(Long.toString(j10));
        return this;
    }

    /* JADX INFO: renamed from: Q */
    public C11377c mo38763Q(Boolean bool) throws IOException {
        if (bool == null) {
            return mo38775s();
        }
        m44485c0();
        m44484c();
        this.f41804a.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    /* JADX INFO: renamed from: T */
    public C11377c mo38764T(Number number) throws IOException {
        if (number == null) {
            return mo38775s();
        }
        m44485c0();
        String string = number.toString();
        Class<?> cls = number.getClass();
        if (!m44477a(cls)) {
            if (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN")) {
                if (this.f41811h != EnumC7566x.LENIENT) {
                    throw new IllegalArgumentException("Numeric values must be finite, but was " + string);
                }
            } else if (cls != Float.class && cls != Double.class && !f41801l.matcher(string).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + string);
            }
        }
        m44484c();
        this.f41804a.append((CharSequence) string);
        return this;
    }

    /* JADX INFO: renamed from: Y */
    public C11377c mo38765Y(String str) throws IOException {
        if (str == null) {
            return mo38775s();
        }
        m44485c0();
        m44484c();
        m44482L(str);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final void m44483b() throws IOException {
        int iM44493w = m44493w();
        if (iM44493w == 5) {
            this.f41804a.write(this.f41809f);
        } else if (iM44493w != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        m44491r();
        m44495z(4);
    }

    /* JADX INFO: renamed from: b0 */
    public C11377c mo38766b0(boolean z10) throws IOException {
        m44485c0();
        m44484c();
        this.f41804a.write(z10 ? "true" : "false");
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final void m44484c() throws IOException {
        int iM44493w = m44493w();
        if (iM44493w == 1) {
            m44495z(2);
            m44491r();
            return;
        }
        if (iM44493w == 2) {
            this.f41804a.append((CharSequence) this.f41809f);
            m44491r();
        } else {
            if (iM44493w == 4) {
                this.f41804a.append((CharSequence) this.f41808e);
                m44495z(5);
                return;
            }
            if (iM44493w != 6) {
                if (iM44493w != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (this.f41811h != EnumC7566x.LENIENT) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            m44495z(7);
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m44485c0() throws IOException {
        if (this.f41813j != null) {
            m44483b();
            m44482L(this.f41813j);
            this.f41813j = null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f41804a.close();
        int i10 = this.f41806c;
        if (i10 > 1 || (i10 == 1 && this.f41805b[i10 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f41806c = 0;
    }

    /* JADX INFO: renamed from: d */
    public C11377c mo38767d() throws IOException {
        m44485c0();
        return m44492u(1, '[');
    }

    /* JADX INFO: renamed from: e */
    public C11377c mo38769e() throws IOException {
        m44485c0();
        return m44492u(3, '{');
    }

    /* JADX INFO: renamed from: f */
    public final C11377c m44486f(int i10, int i11, char c10) throws IOException {
        int iM44493w = m44493w();
        if (iM44493w != i11 && iM44493w != i10) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f41813j != null) {
            throw new IllegalStateException("Dangling name: " + this.f41813j);
        }
        this.f41806c--;
        if (iM44493w == i11) {
            m44491r();
        }
        this.f41804a.write(c10);
        return this;
    }

    public void flush() throws IOException {
        if (this.f41806c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f41804a.flush();
    }

    /* JADX INFO: renamed from: g */
    public C11377c mo38772g() {
        return m44486f(1, 2, ']');
    }

    /* JADX INFO: renamed from: h */
    public C11377c mo38773h() {
        return m44486f(3, 5, '}');
    }

    /* JADX INFO: renamed from: k */
    public final boolean m44487k() {
        return this.f41814k;
    }

    /* JADX INFO: renamed from: m */
    public final EnumC7566x m44488m() {
        return this.f41811h;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m44489n() {
        return this.f41812i;
    }

    /* JADX INFO: renamed from: o */
    public boolean m44490o() {
        return this.f41811h == EnumC7566x.LENIENT;
    }

    /* JADX INFO: renamed from: p */
    public C11377c mo38774p(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f41813j != null) {
            throw new IllegalStateException("Already wrote a name, expecting a value.");
        }
        int iM44493w = m44493w();
        if (iM44493w != 3 && iM44493w != 5) {
            throw new IllegalStateException("Please begin an object before writing a name.");
        }
        this.f41813j = str;
        return this;
    }

    /* JADX INFO: renamed from: r */
    public final void m44491r() throws IOException {
        if (this.f41810g) {
            return;
        }
        this.f41804a.write(this.f41807d.m31283b());
        int i10 = this.f41806c;
        for (int i11 = 1; i11 < i10; i11++) {
            this.f41804a.write(this.f41807d.m31282a());
        }
    }

    /* JADX INFO: renamed from: s */
    public C11377c mo38775s() throws IOException {
        if (this.f41813j != null) {
            if (!this.f41814k) {
                this.f41813j = null;
                return this;
            }
            m44485c0();
        }
        m44484c();
        this.f41804a.write("null");
        return this;
    }

    /* JADX INFO: renamed from: u */
    public final C11377c m44492u(int i10, char c10) throws IOException {
        m44484c();
        m44494y(i10);
        this.f41804a.write(c10);
        return this;
    }

    /* JADX INFO: renamed from: w */
    public final int m44493w() {
        int i10 = this.f41806c;
        if (i10 != 0) {
            return this.f41805b[i10 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX INFO: renamed from: y */
    public final void m44494y(int i10) {
        int i11 = this.f41806c;
        int[] iArr = this.f41805b;
        if (i11 == iArr.length) {
            this.f41805b = Arrays.copyOf(iArr, i11 * 2);
        }
        int[] iArr2 = this.f41805b;
        int i12 = this.f41806c;
        this.f41806c = i12 + 1;
        iArr2[i12] = i10;
    }

    /* JADX INFO: renamed from: z */
    public final void m44495z(int i10) {
        this.f41805b[this.f41806c - 1] = i10;
    }
}
