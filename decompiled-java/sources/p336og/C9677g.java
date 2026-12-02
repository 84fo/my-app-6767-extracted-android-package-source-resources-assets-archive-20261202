package p336og;

import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import p272lg.AbstractC7554l;
import p272lg.C7551i;
import p272lg.C7556n;
import p272lg.C7557o;
import p272lg.C7560r;
import tg.C11375a;
import tg.C11378d;
import tg.EnumC11376b;

/* JADX INFO: renamed from: og.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C9677g extends C11375a {

    /* JADX INFO: renamed from: u */
    public static final Reader f36358u = new a();

    /* JADX INFO: renamed from: v */
    public static final Object f36359v = new Object();

    /* JADX INFO: renamed from: q */
    public Object[] f36360q;

    /* JADX INFO: renamed from: r */
    public int f36361r;

    /* JADX INFO: renamed from: s */
    public String[] f36362s;

    /* JADX INFO: renamed from: t */
    public int[] f36363t;

    /* JADX INFO: renamed from: og.g$a */
    public class a extends Reader {
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i10, int i11) {
            throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: og.g$b */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f36364a;

        static {
            int[] iArr = new int[EnumC11376b.values().length];
            f36364a = iArr;
            try {
                iArr[EnumC11376b.NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36364a[EnumC11376b.END_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36364a[EnumC11376b.END_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36364a[EnumC11376b.END_DOCUMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C9677g(AbstractC7554l abstractC7554l) {
        super(f36358u);
        this.f36360q = new Object[32];
        this.f36361r = 0;
        this.f36362s = new String[32];
        this.f36363t = new int[32];
        m38743I0(abstractC7554l);
    }

    /* JADX INFO: renamed from: u */
    private String m38736u() {
        return " at path " + mo38756x();
    }

    @Override // tg.C11375a
    /* JADX INFO: renamed from: A */
    public long mo38737A() throws C11378d {
        EnumC11376b enumC11376bMo38746Q = mo38746Q();
        EnumC11376b enumC11376b = EnumC11376b.NUMBER;
        if (enumC11376bMo38746Q != enumC11376b && enumC11376bMo38746Q != EnumC11376b.STRING) {
            throw new IllegalStateException("Expected " + enumC11376b + " but was " + enumC11376bMo38746Q + m38736u());
        }
        long jMo31340i = ((C7560r) m38740E0()).mo31340i();
        m38741F0();
        int i10 = this.f36361r;
        if (i10 > 0) {
            int[] iArr = this.f36363t;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return jMo31340i;
    }

    /* JADX INFO: renamed from: A0 */
    public final String m38738A0(boolean z10) {
        m38757x0(EnumC11376b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m38740E0()).next();
        String str = (String) entry.getKey();
        this.f36362s[this.f36361r - 1] = z10 ? "<skipped>" : str;
        m38743I0(entry.getValue());
        return str;
    }

    @Override // tg.C11375a
    /* JADX INFO: renamed from: E */
    public String mo38739E() {
        return m38738A0(false);
    }

    /* JADX INFO: renamed from: E0 */
    public final Object m38740E0() {
        return this.f36360q[this.f36361r - 1];
    }

    /* JADX INFO: renamed from: F0 */
    public final Object m38741F0() {
        Object[] objArr = this.f36360q;
        int i10 = this.f36361r - 1;
        this.f36361r = i10;
        Object obj = objArr[i10];
        objArr[i10] = null;
        return obj;
    }

    /* JADX INFO: renamed from: G0 */
    public void m38742G0() {
        m38757x0(EnumC11376b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m38740E0()).next();
        m38743I0(entry.getValue());
        m38743I0(new C7560r((String) entry.getKey()));
    }

    /* JADX INFO: renamed from: I0 */
    public final void m38743I0(Object obj) {
        int i10 = this.f36361r;
        Object[] objArr = this.f36360q;
        if (i10 == objArr.length) {
            int i11 = i10 * 2;
            this.f36360q = Arrays.copyOf(objArr, i11);
            this.f36363t = Arrays.copyOf(this.f36363t, i11);
            this.f36362s = (String[]) Arrays.copyOf(this.f36362s, i11);
        }
        Object[] objArr2 = this.f36360q;
        int i12 = this.f36361r;
        this.f36361r = i12 + 1;
        objArr2[i12] = obj;
    }

    @Override // tg.C11375a
    /* JADX INFO: renamed from: K */
    public void mo38744K() {
        m38757x0(EnumC11376b.NULL);
        m38741F0();
        int i10 = this.f36361r;
        if (i10 > 0) {
            int[] iArr = this.f36363t;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    @Override // tg.C11375a
    /* JADX INFO: renamed from: N */
    public String mo38745N() throws C11378d {
        EnumC11376b enumC11376bMo38746Q = mo38746Q();
        EnumC11376b enumC11376b = EnumC11376b.STRING;
        if (enumC11376bMo38746Q == enumC11376b || enumC11376bMo38746Q == EnumC11376b.NUMBER) {
            String strMo31342l = ((C7560r) m38741F0()).mo31342l();
            int i10 = this.f36361r;
            if (i10 > 0) {
                int[] iArr = this.f36363t;
                int i11 = i10 - 1;
                iArr[i11] = iArr[i11] + 1;
            }
            return strMo31342l;
        }
        throw new IllegalStateException("Expected " + enumC11376b + " but was " + enumC11376bMo38746Q + m38736u());
    }

    @Override // tg.C11375a
    /* JADX INFO: renamed from: Q */
    public EnumC11376b mo38746Q() throws C11378d {
        if (this.f36361r == 0) {
            return EnumC11376b.END_DOCUMENT;
        }
        Object objM38740E0 = m38740E0();
        if (objM38740E0 instanceof Iterator) {
            boolean z10 = this.f36360q[this.f36361r - 2] instanceof C7557o;
            Iterator it = (Iterator) objM38740E0;
            if (!it.hasNext()) {
                return z10 ? EnumC11376b.END_OBJECT : EnumC11376b.END_ARRAY;
            }
            if (z10) {
                return EnumC11376b.NAME;
            }
            m38743I0(it.next());
            return mo38746Q();
        }
        if (objM38740E0 instanceof C7557o) {
            return EnumC11376b.BEGIN_OBJECT;
        }
        if (objM38740E0 instanceof C7551i) {
            return EnumC11376b.BEGIN_ARRAY;
        }
        if (objM38740E0 instanceof C7560r) {
            C7560r c7560r = (C7560r) objM38740E0;
            if (c7560r.m31374D()) {
                return EnumC11376b.STRING;
            }
            if (c7560r.m31372A()) {
                return EnumC11376b.BOOLEAN;
            }
            if (c7560r.m31373C()) {
                return EnumC11376b.NUMBER;
            }
            throw new AssertionError();
        }
        if (objM38740E0 instanceof C7556n) {
            return EnumC11376b.NULL;
        }
        if (objM38740E0 == f36359v) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw new C11378d("Custom JsonElement subclass " + objM38740E0.getClass().getName() + " is not supported");
    }

    @Override // tg.C11375a
    /* JADX INFO: renamed from: b */
    public void mo38747b() {
        m38757x0(EnumC11376b.BEGIN_ARRAY);
        m38743I0(((C7551i) m38740E0()).iterator());
        this.f36363t[this.f36361r - 1] = 0;
    }

    @Override // tg.C11375a
    /* JADX INFO: renamed from: c */
    public void mo38748c() {
        m38757x0(EnumC11376b.BEGIN_OBJECT);
        m38743I0(((C7557o) m38740E0()).m31358D().iterator());
    }

    @Override // tg.C11375a, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f36360q = new Object[]{f36359v};
        this.f36361r = 1;
    }

    @Override // tg.C11375a
    /* JADX INFO: renamed from: g */
    public void mo38749g() {
        m38757x0(EnumC11376b.END_ARRAY);
        m38741F0();
        m38741F0();
        int i10 = this.f36361r;
        if (i10 > 0) {
            int[] iArr = this.f36363t;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    @Override // tg.C11375a
    /* JADX INFO: renamed from: h */
    public void mo38750h() {
        m38757x0(EnumC11376b.END_OBJECT);
        this.f36362s[this.f36361r - 1] = null;
        m38741F0();
        m38741F0();
        int i10 = this.f36361r;
        if (i10 > 0) {
            int[] iArr = this.f36363t;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    /* JADX INFO: renamed from: m */
    public final String m38751m(boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('$');
        int i10 = 0;
        while (true) {
            int i11 = this.f36361r;
            if (i10 >= i11) {
                return sb2.toString();
            }
            Object[] objArr = this.f36360q;
            Object obj = objArr[i10];
            if (obj instanceof C7551i) {
                i10++;
                if (i10 < i11 && (objArr[i10] instanceof Iterator)) {
                    int i12 = this.f36363t[i10];
                    if (z10 && i12 > 0 && (i10 == i11 - 1 || i10 == i11 - 2)) {
                        i12--;
                    }
                    sb2.append('[');
                    sb2.append(i12);
                    sb2.append(']');
                }
            } else if ((obj instanceof C7557o) && (i10 = i10 + 1) < i11 && (objArr[i10] instanceof Iterator)) {
                sb2.append('.');
                String str = this.f36362s[i10];
                if (str != null) {
                    sb2.append(str);
                }
            }
            i10++;
        }
    }

    @Override // tg.C11375a
    /* JADX INFO: renamed from: n */
    public String mo38752n() {
        return m38751m(true);
    }

    @Override // tg.C11375a
    /* JADX INFO: renamed from: n0 */
    public void mo38753n0() throws C11378d {
        int i10 = b.f36364a[mo38746Q().ordinal()];
        if (i10 == 1) {
            m38738A0(true);
            return;
        }
        if (i10 == 2) {
            mo38749g();
            return;
        }
        if (i10 == 3) {
            mo38750h();
            return;
        }
        if (i10 != 4) {
            m38741F0();
            int i11 = this.f36361r;
            if (i11 > 0) {
                int[] iArr = this.f36363t;
                int i12 = i11 - 1;
                iArr[i12] = iArr[i12] + 1;
            }
        }
    }

    @Override // tg.C11375a
    /* JADX INFO: renamed from: p */
    public boolean mo38754p() throws C11378d {
        EnumC11376b enumC11376bMo38746Q = mo38746Q();
        return (enumC11376bMo38746Q == EnumC11376b.END_OBJECT || enumC11376bMo38746Q == EnumC11376b.END_ARRAY || enumC11376bMo38746Q == EnumC11376b.END_DOCUMENT) ? false : true;
    }

    @Override // tg.C11375a
    public String toString() {
        return C9677g.class.getSimpleName() + m38736u();
    }

    @Override // tg.C11375a
    /* JADX INFO: renamed from: w */
    public boolean mo38755w() {
        m38757x0(EnumC11376b.BOOLEAN);
        boolean zMo31336b = ((C7560r) m38741F0()).mo31336b();
        int i10 = this.f36361r;
        if (i10 > 0) {
            int[] iArr = this.f36363t;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return zMo31336b;
    }

    @Override // tg.C11375a
    /* JADX INFO: renamed from: x */
    public String mo38756x() {
        return m38751m(false);
    }

    /* JADX INFO: renamed from: x0 */
    public final void m38757x0(EnumC11376b enumC11376b) {
        if (mo38746Q() == enumC11376b) {
            return;
        }
        throw new IllegalStateException("Expected " + enumC11376b + " but was " + mo38746Q() + m38736u());
    }

    @Override // tg.C11375a
    /* JADX INFO: renamed from: y */
    public double mo38758y() throws C11378d {
        EnumC11376b enumC11376bMo38746Q = mo38746Q();
        EnumC11376b enumC11376b = EnumC11376b.NUMBER;
        if (enumC11376bMo38746Q != enumC11376b && enumC11376bMo38746Q != EnumC11376b.STRING) {
            throw new IllegalStateException("Expected " + enumC11376b + " but was " + enumC11376bMo38746Q + m38736u());
        }
        double dMo31337c = ((C7560r) m38740E0()).mo31337c();
        if (!m44471r() && (Double.isNaN(dMo31337c) || Double.isInfinite(dMo31337c))) {
            throw new C11378d("JSON forbids NaN and infinities: " + dMo31337c);
        }
        m38741F0();
        int i10 = this.f36361r;
        if (i10 > 0) {
            int[] iArr = this.f36363t;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return dMo31337c;
    }

    @Override // tg.C11375a
    /* JADX INFO: renamed from: z */
    public int mo38759z() throws C11378d {
        EnumC11376b enumC11376bMo38746Q = mo38746Q();
        EnumC11376b enumC11376b = EnumC11376b.NUMBER;
        if (enumC11376bMo38746Q != enumC11376b && enumC11376bMo38746Q != EnumC11376b.STRING) {
            throw new IllegalStateException("Expected " + enumC11376b + " but was " + enumC11376bMo38746Q + m38736u());
        }
        int iMo31339e = ((C7560r) m38740E0()).mo31339e();
        m38741F0();
        int i10 = this.f36361r;
        if (i10 > 0) {
            int[] iArr = this.f36363t;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return iMo31339e;
    }

    /* JADX INFO: renamed from: z0 */
    public AbstractC7554l m38760z0() throws C11378d {
        EnumC11376b enumC11376bMo38746Q = mo38746Q();
        if (enumC11376bMo38746Q != EnumC11376b.NAME && enumC11376bMo38746Q != EnumC11376b.END_ARRAY && enumC11376bMo38746Q != EnumC11376b.END_OBJECT && enumC11376bMo38746Q != EnumC11376b.END_DOCUMENT) {
            AbstractC7554l abstractC7554l = (AbstractC7554l) m38740E0();
            mo38753n0();
            return abstractC7554l;
        }
        throw new IllegalStateException("Unexpected " + enumC11376bMo38746Q + " when reading a JsonElement.");
    }
}
