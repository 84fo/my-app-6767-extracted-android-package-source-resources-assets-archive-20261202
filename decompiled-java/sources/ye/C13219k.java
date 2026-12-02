package ye;

import java.io.IOException;
import java.io.StringReader;
import java.math.BigDecimal;
import java.util.ArrayDeque;
import p272lg.AbstractC7542a0;
import p272lg.AbstractC7554l;
import p272lg.C7551i;
import p272lg.C7556n;
import p272lg.C7557o;
import p272lg.C7560r;
import tg.C11375a;
import tg.C11377c;
import tg.EnumC11376b;

/* JADX INFO: renamed from: ye.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C13219k {

    /* JADX INFO: renamed from: a */
    public static final b f48448a = new b(null);

    /* JADX INFO: renamed from: ye.k$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f48449a;

        static {
            int[] iArr = new int[EnumC11376b.values().length];
            f48449a = iArr;
            try {
                iArr[EnumC11376b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f48449a[EnumC11376b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f48449a[EnumC11376b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f48449a[EnumC11376b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f48449a[EnumC11376b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f48449a[EnumC11376b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: ye.k$b */
    public static final class b extends AbstractC7542a0<AbstractC7554l> {
        private b() {
        }

        @Override // p272lg.AbstractC7542a0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC7554l read(C11375a c11375a) throws IOException {
            String strMo38739E;
            EnumC11376b enumC11376bMo38746Q = c11375a.mo38746Q();
            AbstractC7554l abstractC7554lM50559c = m50559c(c11375a, enumC11376bMo38746Q);
            if (abstractC7554lM50559c == null) {
                return m50558b(c11375a, enumC11376bMo38746Q);
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            while (true) {
                if (c11375a.mo38754p()) {
                    if (abstractC7554lM50559c instanceof C7557o) {
                        strMo38739E = c11375a.mo38739E();
                        if (!C13219k.m50555b(strMo38739E)) {
                            throw new IOException("illegal characters in string");
                        }
                    } else {
                        strMo38739E = null;
                    }
                    EnumC11376b enumC11376bMo38746Q2 = c11375a.mo38746Q();
                    AbstractC7554l abstractC7554lM50559c2 = m50559c(c11375a, enumC11376bMo38746Q2);
                    boolean z10 = abstractC7554lM50559c2 != null;
                    if (abstractC7554lM50559c2 == null) {
                        abstractC7554lM50559c2 = m50558b(c11375a, enumC11376bMo38746Q2);
                    }
                    if (abstractC7554lM50559c instanceof C7551i) {
                        ((C7551i) abstractC7554lM50559c).m31344w(abstractC7554lM50559c2);
                    } else {
                        C7557o c7557o = (C7557o) abstractC7554lM50559c;
                        if (c7557o.m31362H(strMo38739E)) {
                            throw new IOException("duplicate key: " + strMo38739E);
                        }
                        c7557o.m31365v(strMo38739E, abstractC7554lM50559c2);
                    }
                    if (z10) {
                        arrayDeque.addLast(abstractC7554lM50559c);
                        if (arrayDeque.size() > 100) {
                            throw new IOException("too many recursions");
                        }
                        abstractC7554lM50559c = abstractC7554lM50559c2;
                    } else {
                        continue;
                    }
                } else {
                    if (abstractC7554lM50559c instanceof C7551i) {
                        c11375a.mo38749g();
                    } else {
                        c11375a.mo38750h();
                    }
                    if (arrayDeque.isEmpty()) {
                        return abstractC7554lM50559c;
                    }
                    abstractC7554lM50559c = (AbstractC7554l) arrayDeque.removeLast();
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final AbstractC7554l m50558b(C11375a c11375a, EnumC11376b enumC11376b) throws IOException {
            int i10 = a.f48449a[enumC11376b.ordinal()];
            if (i10 == 3) {
                String strMo38745N = c11375a.mo38745N();
                if (C13219k.m50555b(strMo38745N)) {
                    return new C7560r(strMo38745N);
                }
                throw new IOException("illegal characters in string");
            }
            if (i10 == 4) {
                return new C7560r(new c(c11375a.mo38745N()));
            }
            if (i10 == 5) {
                return new C7560r(Boolean.valueOf(c11375a.mo38755w()));
            }
            if (i10 == 6) {
                c11375a.mo38744K();
                return C7556n.f28860a;
            }
            throw new IllegalStateException("Unexpected token: " + enumC11376b);
        }

        /* JADX INFO: renamed from: c */
        public final AbstractC7554l m50559c(C11375a c11375a, EnumC11376b enumC11376b) throws IOException {
            int i10 = a.f48449a[enumC11376b.ordinal()];
            if (i10 == 1) {
                c11375a.mo38747b();
                return new C7551i();
            }
            if (i10 != 2) {
                return null;
            }
            c11375a.mo38748c();
            return new C7557o();
        }

        @Override // p272lg.AbstractC7542a0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void write(C11377c c11377c, AbstractC7554l abstractC7554l) {
            throw new UnsupportedOperationException("write is not supported");
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: ye.k$c */
    public static final class c extends Number {

        /* JADX INFO: renamed from: a */
        public final String f48450a;

        public c(String str) {
            this.f48450a = str;
        }

        @Override // java.lang.Number
        public double doubleValue() {
            return Double.parseDouble(this.f48450a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return this.f48450a.equals(((c) obj).f48450a);
            }
            return false;
        }

        @Override // java.lang.Number
        public float floatValue() {
            return Float.parseFloat(this.f48450a);
        }

        public int hashCode() {
            return this.f48450a.hashCode();
        }

        @Override // java.lang.Number
        public int intValue() {
            try {
                try {
                    return Integer.parseInt(this.f48450a);
                } catch (NumberFormatException unused) {
                    return (int) Long.parseLong(this.f48450a);
                }
            } catch (NumberFormatException unused2) {
                return new BigDecimal(this.f48450a).intValue();
            }
        }

        @Override // java.lang.Number
        public long longValue() {
            try {
                return Long.parseLong(this.f48450a);
            } catch (NumberFormatException unused) {
                return new BigDecimal(this.f48450a).longValue();
            }
        }

        public String toString() {
            return this.f48450a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m50554a(Number number) {
        if (number instanceof c) {
            return Long.parseLong(number.toString());
        }
        throw new IllegalArgumentException("does not contain a parsed number.");
    }

    /* JADX INFO: renamed from: b */
    public static boolean m50555b(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 != length) {
            char cCharAt = str.charAt(i10);
            int i11 = i10 + 1;
            if (!Character.isSurrogate(cCharAt)) {
                i10 = i11;
            } else {
                if (Character.isLowSurrogate(cCharAt) || i11 == length || !Character.isLowSurrogate(str.charAt(i11))) {
                    return false;
                }
                i10 += 2;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC7554l m50556c(String str) throws IOException {
        try {
            C11375a c11375a = new C11375a(new StringReader(str));
            c11375a.m44461d0(false);
            return f48448a.read(c11375a);
        } catch (NumberFormatException e10) {
            throw new IOException(e10);
        }
    }
}
