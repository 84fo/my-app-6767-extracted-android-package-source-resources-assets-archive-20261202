package hn;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.IOException;
import p115ew.C4722e;
import p115ew.C4739m0;
import p115ew.C4751v;
import p115ew.InterfaceC4724f;
import p115ew.InterfaceC4733j0;

/* JADX INFO: renamed from: hn.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C6242p extends AbstractC6246t {

    /* JADX INFO: renamed from: m */
    public static final String[] f23788m = new String[Barcode.FORMAT_ITF];

    /* JADX INFO: renamed from: j */
    public final InterfaceC4724f f23789j;

    /* JADX INFO: renamed from: k */
    public String f23790k = ":";

    /* JADX INFO: renamed from: l */
    public String f23791l;

    /* JADX INFO: renamed from: hn.p$a */
    public class a implements InterfaceC4733j0 {
        public a() {
        }

        @Override // p115ew.InterfaceC4733j0
        /* JADX INFO: renamed from: R2 */
        public void mo22294R2(C4722e c4722e, long j10) {
            C6242p.this.f23789j.mo22294R2(c4722e, j10);
        }

        @Override // p115ew.InterfaceC4733j0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (C6242p.this.m27038s() != 9) {
                throw new AssertionError();
            }
            C6242p c6242p = C6242p.this;
            int i10 = c6242p.f23815a;
            c6242p.f23815a = i10 - 1;
            int[] iArr = c6242p.f23818d;
            int i11 = i10 - 2;
            iArr[i11] = iArr[i11] + 1;
        }

        @Override // p115ew.InterfaceC4733j0, java.io.Flushable
        public void flush() {
            C6242p.this.f23789j.flush();
        }

        @Override // p115ew.InterfaceC4733j0
        /* JADX INFO: renamed from: t */
        public C4739m0 getTimeout() {
            return C4739m0.f19064e;
        }
    }

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f23788m[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f23788m;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public C6242p(InterfaceC4724f interfaceC4724f) {
        if (interfaceC4724f == null) {
            throw new NullPointerException("sink == null");
        }
        this.f23789j = interfaceC4724f;
        m27040w(6);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    /* JADX INFO: renamed from: i0 */
    public static void m26996i0(InterfaceC4724f interfaceC4724f, String str) {
        String str2;
        String[] strArr = f23788m;
        interfaceC4724f.writeByte(34);
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i10 < i11) {
                        interfaceC4724f.mo22374L0(str, i10, i11);
                    }
                    interfaceC4724f.mo22363D0(str2);
                    i10 = i11 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i10 < i11) {
                    interfaceC4724f.mo22374L0(str, i10, i11);
                }
                interfaceC4724f.mo22363D0(str2);
                i10 = i11 + 1;
            }
        }
        if (i10 < length) {
            interfaceC4724f.mo22374L0(str, i10, length);
        }
        interfaceC4724f.writeByte(34);
    }

    @Override // hn.AbstractC6246t
    /* JADX INFO: renamed from: I */
    public AbstractC6246t mo26997I(double d10) {
        if (!this.f23820f && (Double.isNaN(d10) || Double.isInfinite(d10))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d10);
        }
        if (this.f23822h) {
            this.f23822h = false;
            return mo27014o(Double.toString(d10));
        }
        m27013k0();
        m27007d0();
        this.f23789j.mo22363D0(Double.toString(d10));
        int[] iArr = this.f23818d;
        int i10 = this.f23815a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // hn.AbstractC6246t
    /* JADX INFO: renamed from: K */
    public AbstractC6246t mo26998K(long j10) {
        if (this.f23822h) {
            this.f23822h = false;
            return mo27014o(Long.toString(j10));
        }
        m27013k0();
        m27007d0();
        this.f23789j.mo22363D0(Long.toString(j10));
        int[] iArr = this.f23818d;
        int i10 = this.f23815a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // hn.AbstractC6246t
    /* JADX INFO: renamed from: N */
    public AbstractC6246t mo26999N(Boolean bool) {
        return bool == null ? mo27015p() : mo27002T(bool.booleanValue());
    }

    @Override // hn.AbstractC6246t
    /* JADX INFO: renamed from: O */
    public AbstractC6246t mo27000O(Number number) {
        if (number == null) {
            return mo27015p();
        }
        String string = number.toString();
        if (!this.f23820f && (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
        }
        if (this.f23822h) {
            this.f23822h = false;
            return mo27014o(string);
        }
        m27013k0();
        m27007d0();
        this.f23789j.mo22363D0(string);
        int[] iArr = this.f23818d;
        int i10 = this.f23815a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // hn.AbstractC6246t
    /* JADX INFO: renamed from: Q */
    public AbstractC6246t mo27001Q(String str) {
        if (str == null) {
            return mo27015p();
        }
        if (this.f23822h) {
            this.f23822h = false;
            return mo27014o(str);
        }
        m27013k0();
        m27007d0();
        m26996i0(this.f23789j, str);
        int[] iArr = this.f23818d;
        int i10 = this.f23815a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // hn.AbstractC6246t
    /* JADX INFO: renamed from: T */
    public AbstractC6246t mo27002T(boolean z10) {
        if (this.f23822h) {
            throw new IllegalStateException("Boolean cannot be used as a map key in JSON at path " + m27041x());
        }
        m27013k0();
        m27007d0();
        this.f23789j.mo22363D0(z10 ? "true" : "false");
        int[] iArr = this.f23818d;
        int i10 = this.f23815a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // hn.AbstractC6246t
    /* JADX INFO: renamed from: Y */
    public InterfaceC4724f mo27003Y() {
        if (this.f23822h) {
            throw new IllegalStateException("BufferedSink cannot be used as a map key in JSON at path " + m27041x());
        }
        m27013k0();
        m27007d0();
        m27040w(9);
        return C4751v.m22555b(new a());
    }

    @Override // hn.AbstractC6246t
    /* JADX INFO: renamed from: a */
    public AbstractC6246t mo27004a() {
        if (!this.f23822h) {
            m27013k0();
            return m27012h0(1, 2, '[');
        }
        throw new IllegalStateException("Array cannot be used as a map key in JSON at path " + m27041x());
    }

    @Override // hn.AbstractC6246t
    /* JADX INFO: renamed from: c */
    public AbstractC6246t mo27005c() {
        if (!this.f23822h) {
            m27013k0();
            return m27012h0(3, 5, '{');
        }
        throw new IllegalStateException("Object cannot be used as a map key in JSON at path " + m27041x());
    }

    /* JADX INFO: renamed from: c0 */
    public final void m27006c0() {
        int iM27038s = m27038s();
        if (iM27038s == 5) {
            this.f23789j.writeByte(44);
        } else if (iM27038s != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        m27010f0();
        m27042y(4);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f23789j.close();
        int i10 = this.f23815a;
        if (i10 > 1 || (i10 == 1 && this.f23816b[i10 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f23815a = 0;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m27007d0() {
        int iM27038s = m27038s();
        int i10 = 2;
        if (iM27038s == 1) {
            m27010f0();
        } else if (iM27038s == 2) {
            this.f23789j.writeByte(44);
            m27010f0();
        } else if (iM27038s == 4) {
            this.f23789j.mo22363D0(this.f23790k);
            i10 = 5;
        } else {
            if (iM27038s == 9) {
                throw new IllegalStateException("Sink from valueSink() was not closed");
            }
            i10 = 7;
            if (iM27038s != 6) {
                if (iM27038s != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f23820f) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
        }
        m27042y(i10);
    }

    @Override // hn.AbstractC6246t
    /* JADX INFO: renamed from: e */
    public AbstractC6246t mo27008e() {
        return m27009e0(1, 2, ']');
    }

    /* JADX INFO: renamed from: e0 */
    public final AbstractC6246t m27009e0(int i10, int i11, char c10) {
        int iM27038s = m27038s();
        if (iM27038s != i11 && iM27038s != i10) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f23791l != null) {
            throw new IllegalStateException("Dangling name: " + this.f23791l);
        }
        int i12 = this.f23815a;
        int i13 = this.f23823i;
        if (i12 == (~i13)) {
            this.f23823i = ~i13;
            return this;
        }
        int i14 = i12 - 1;
        this.f23815a = i14;
        this.f23817c[i14] = null;
        int[] iArr = this.f23818d;
        int i15 = i12 - 2;
        iArr[i15] = iArr[i15] + 1;
        if (iM27038s == i11) {
            m27010f0();
        }
        this.f23789j.writeByte(c10);
        return this;
    }

    /* JADX INFO: renamed from: f0 */
    public final void m27010f0() {
        if (this.f23819e == null) {
            return;
        }
        this.f23789j.writeByte(10);
        int i10 = this.f23815a;
        for (int i11 = 1; i11 < i10; i11++) {
            this.f23789j.mo22363D0(this.f23819e);
        }
    }

    @Override // java.io.Flushable
    public void flush() {
        if (this.f23815a == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f23789j.flush();
    }

    @Override // hn.AbstractC6246t
    /* JADX INFO: renamed from: g */
    public AbstractC6246t mo27011g() {
        this.f23822h = false;
        return m27009e0(3, 5, '}');
    }

    /* JADX INFO: renamed from: h0 */
    public final AbstractC6246t m27012h0(int i10, int i11, char c10) {
        int i12 = this.f23815a;
        int i13 = this.f23823i;
        if (i12 == i13) {
            int[] iArr = this.f23816b;
            if (iArr[i12 - 1] == i10 || iArr[i12 - 1] == i11) {
                this.f23823i = ~i13;
                return this;
            }
        }
        m27007d0();
        m27032d();
        m27040w(i10);
        this.f23818d[this.f23815a - 1] = 0;
        this.f23789j.writeByte(c10);
        return this;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m27013k0() {
        if (this.f23791l != null) {
            m27006c0();
            m26996i0(this.f23789j, this.f23791l);
            this.f23791l = null;
        }
    }

    @Override // hn.AbstractC6246t
    /* JADX INFO: renamed from: o */
    public AbstractC6246t mo27014o(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.f23815a == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        int iM27038s = m27038s();
        if ((iM27038s != 3 && iM27038s != 5) || this.f23791l != null || this.f23822h) {
            throw new IllegalStateException("Nesting problem.");
        }
        this.f23791l = str;
        this.f23817c[this.f23815a - 1] = str;
        return this;
    }

    @Override // hn.AbstractC6246t
    /* JADX INFO: renamed from: p */
    public AbstractC6246t mo27015p() {
        if (this.f23822h) {
            throw new IllegalStateException("null cannot be used as a map key in JSON at path " + m27041x());
        }
        if (this.f23791l != null) {
            if (!this.f23821g) {
                this.f23791l = null;
                return this;
            }
            m27013k0();
        }
        m27007d0();
        this.f23789j.mo22363D0("null");
        int[] iArr = this.f23818d;
        int i10 = this.f23815a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // hn.AbstractC6246t
    /* JADX INFO: renamed from: z */
    public void mo27016z(String str) {
        super.mo27016z(str);
        this.f23790k = !str.isEmpty() ? ": " : ":";
    }
}
