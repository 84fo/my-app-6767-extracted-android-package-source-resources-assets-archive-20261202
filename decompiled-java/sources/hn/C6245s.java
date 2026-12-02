package hn;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p115ew.AbstractC4738m;
import p115ew.C4722e;
import p115ew.C4751v;
import p115ew.InterfaceC4724f;
import p115ew.InterfaceC4733j0;

/* JADX INFO: renamed from: hn.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C6245s extends AbstractC6246t {

    /* JADX INFO: renamed from: j */
    public Object[] f23811j = new Object[32];

    /* JADX INFO: renamed from: k */
    public String f23812k;

    /* JADX INFO: renamed from: hn.s$a */
    public class a extends AbstractC4738m {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C4722e f23813b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC4733j0 interfaceC4733j0, C4722e c4722e) {
            super(interfaceC4733j0);
            this.f23813b = c4722e;
        }

        @Override // p115ew.AbstractC4738m, p115ew.InterfaceC4733j0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (C6245s.this.m27038s() == 9) {
                C6245s c6245s = C6245s.this;
                Object[] objArr = c6245s.f23811j;
                int i10 = c6245s.f23815a;
                if (objArr[i10] == null) {
                    c6245s.f23815a = i10 - 1;
                    Object objM26949E = AbstractC6239m.m26947u(this.f23813b).m26949E();
                    C6245s c6245s2 = C6245s.this;
                    boolean z10 = c6245s2.f23821g;
                    c6245s2.f23821g = true;
                    try {
                        c6245s2.m27025c0(objM26949E);
                        C6245s c6245s3 = C6245s.this;
                        c6245s3.f23821g = z10;
                        int[] iArr = c6245s3.f23818d;
                        int i11 = c6245s3.f23815a - 1;
                        iArr[i11] = iArr[i11] + 1;
                        return;
                    } catch (Throwable th2) {
                        C6245s.this.f23821g = z10;
                        throw th2;
                    }
                }
            }
            throw new AssertionError();
        }
    }

    public C6245s() {
        m27040w(6);
    }

    @Override // hn.AbstractC6246t
    /* JADX INFO: renamed from: I */
    public AbstractC6246t mo26997I(double d10) {
        if (!this.f23820f && (Double.isNaN(d10) || d10 == Double.NEGATIVE_INFINITY || d10 == Double.POSITIVE_INFINITY)) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d10);
        }
        if (this.f23822h) {
            this.f23822h = false;
            return mo27014o(Double.toString(d10));
        }
        m27025c0(Double.valueOf(d10));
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
        m27025c0(Long.valueOf(j10));
        int[] iArr = this.f23818d;
        int i10 = this.f23815a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // hn.AbstractC6246t
    /* JADX INFO: renamed from: N */
    public AbstractC6246t mo26999N(Boolean bool) {
        if (this.f23822h) {
            throw new IllegalStateException("Boolean cannot be used as a map key in JSON at path " + m27041x());
        }
        m27025c0(bool);
        int[] iArr = this.f23818d;
        int i10 = this.f23815a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // hn.AbstractC6246t
    /* JADX INFO: renamed from: O */
    public AbstractC6246t mo27000O(Number number) {
        if ((number instanceof Byte) || (number instanceof Short) || (number instanceof Integer) || (number instanceof Long)) {
            return mo26998K(number.longValue());
        }
        if ((number instanceof Float) || (number instanceof Double)) {
            return mo26997I(number.doubleValue());
        }
        if (number == null) {
            return mo27015p();
        }
        BigDecimal bigDecimal = number instanceof BigDecimal ? (BigDecimal) number : new BigDecimal(number.toString());
        if (this.f23822h) {
            this.f23822h = false;
            return mo27014o(bigDecimal.toString());
        }
        m27025c0(bigDecimal);
        int[] iArr = this.f23818d;
        int i10 = this.f23815a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // hn.AbstractC6246t
    /* JADX INFO: renamed from: Q */
    public AbstractC6246t mo27001Q(String str) {
        if (this.f23822h) {
            this.f23822h = false;
            return mo27014o(str);
        }
        m27025c0(str);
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
        m27025c0(Boolean.valueOf(z10));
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
        if (m27038s() == 9) {
            throw new IllegalStateException("Sink from valueSink() was not closed");
        }
        m27040w(9);
        C4722e c4722e = new C4722e();
        return C4751v.m22555b(new a(c4722e, c4722e));
    }

    @Override // hn.AbstractC6246t
    /* JADX INFO: renamed from: a */
    public AbstractC6246t mo27004a() {
        if (this.f23822h) {
            throw new IllegalStateException("Array cannot be used as a map key in JSON at path " + m27041x());
        }
        int i10 = this.f23815a;
        int i11 = this.f23823i;
        if (i10 == i11 && this.f23816b[i10 - 1] == 1) {
            this.f23823i = ~i11;
            return this;
        }
        m27032d();
        ArrayList arrayList = new ArrayList();
        m27025c0(arrayList);
        Object[] objArr = this.f23811j;
        int i12 = this.f23815a;
        objArr[i12] = arrayList;
        this.f23818d[i12] = 0;
        m27040w(1);
        return this;
    }

    @Override // hn.AbstractC6246t
    /* JADX INFO: renamed from: c */
    public AbstractC6246t mo27005c() {
        if (this.f23822h) {
            throw new IllegalStateException("Object cannot be used as a map key in JSON at path " + m27041x());
        }
        int i10 = this.f23815a;
        int i11 = this.f23823i;
        if (i10 == i11 && this.f23816b[i10 - 1] == 3) {
            this.f23823i = ~i11;
            return this;
        }
        m27032d();
        C6247u c6247u = new C6247u();
        m27025c0(c6247u);
        this.f23811j[this.f23815a] = c6247u;
        m27040w(3);
        return this;
    }

    /* JADX INFO: renamed from: c0 */
    public final C6245s m27025c0(Object obj) {
        String str;
        Object objPut;
        int iM27038s = m27038s();
        int i10 = this.f23815a;
        if (i10 == 1) {
            if (iM27038s != 6) {
                throw new IllegalStateException("JSON must have only one top-level value.");
            }
            this.f23816b[i10 - 1] = 7;
            this.f23811j[i10 - 1] = obj;
            return this;
        }
        if (iM27038s != 3 || (str = this.f23812k) == null) {
            if (iM27038s == 1) {
                ((List) this.f23811j[i10 - 1]).add(obj);
                return this;
            }
            if (iM27038s == 9) {
                throw new IllegalStateException("Sink from valueSink() was not closed");
            }
            throw new IllegalStateException("Nesting problem.");
        }
        if ((obj == null && !this.f23821g) || (objPut = ((Map) this.f23811j[i10 - 1]).put(str, obj)) == null) {
            this.f23812k = null;
            return this;
        }
        throw new IllegalArgumentException("Map key '" + this.f23812k + "' has multiple values at path " + m27041x() + ": " + objPut + " and " + obj);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        int i10 = this.f23815a;
        if (i10 > 1 || (i10 == 1 && this.f23816b[i10 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f23815a = 0;
    }

    /* JADX INFO: renamed from: d0 */
    public Object m27026d0() {
        int i10 = this.f23815a;
        if (i10 > 1 || (i10 == 1 && this.f23816b[i10 - 1] != 7)) {
            throw new IllegalStateException("Incomplete document");
        }
        return this.f23811j[0];
    }

    @Override // hn.AbstractC6246t
    /* JADX INFO: renamed from: e */
    public AbstractC6246t mo27008e() {
        if (m27038s() != 1) {
            throw new IllegalStateException("Nesting problem.");
        }
        int i10 = this.f23815a;
        int i11 = this.f23823i;
        if (i10 == (~i11)) {
            this.f23823i = ~i11;
            return this;
        }
        int i12 = i10 - 1;
        this.f23815a = i12;
        this.f23811j[i12] = null;
        int[] iArr = this.f23818d;
        int i13 = i10 - 2;
        iArr[i13] = iArr[i13] + 1;
        return this;
    }

    @Override // java.io.Flushable
    public void flush() {
        if (this.f23815a == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
    }

    @Override // hn.AbstractC6246t
    /* JADX INFO: renamed from: g */
    public AbstractC6246t mo27011g() {
        if (m27038s() != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f23812k != null) {
            throw new IllegalStateException("Dangling name: " + this.f23812k);
        }
        int i10 = this.f23815a;
        int i11 = this.f23823i;
        if (i10 == (~i11)) {
            this.f23823i = ~i11;
            return this;
        }
        this.f23822h = false;
        int i12 = i10 - 1;
        this.f23815a = i12;
        this.f23811j[i12] = null;
        this.f23817c[i12] = null;
        int[] iArr = this.f23818d;
        int i13 = i10 - 2;
        iArr[i13] = iArr[i13] + 1;
        return this;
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
        if (m27038s() != 3 || this.f23812k != null || this.f23822h) {
            throw new IllegalStateException("Nesting problem.");
        }
        this.f23812k = str;
        this.f23817c[this.f23815a - 1] = str;
        return this;
    }

    @Override // hn.AbstractC6246t
    /* JADX INFO: renamed from: p */
    public AbstractC6246t mo27015p() {
        if (this.f23822h) {
            throw new IllegalStateException("null cannot be used as a map key in JSON at path " + m27041x());
        }
        m27025c0(null);
        int[] iArr = this.f23818d;
        int i10 = this.f23815a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }
}
