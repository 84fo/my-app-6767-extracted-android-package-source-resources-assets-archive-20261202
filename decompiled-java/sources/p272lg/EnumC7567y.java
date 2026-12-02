package p272lg;

import java.io.IOException;
import java.math.BigDecimal;
import ng.C8681a0;
import ng.C8685c0;
import tg.C11375a;
import tg.C11378d;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: lg.y */
/* JADX INFO: loaded from: classes2.dex */
public abstract class EnumC7567y implements InterfaceC7568z {

    /* JADX INFO: renamed from: a */
    public static final EnumC7567y f28875a = new a("DOUBLE", 0);

    /* JADX INFO: renamed from: b */
    public static final EnumC7567y f28876b = new EnumC7567y("LAZILY_PARSED_NUMBER", 1) { // from class: lg.y.b
        {
            a aVar = null;
        }

        @Override // p272lg.InterfaceC7568z
        /* JADX INFO: renamed from: a */
        public Number mo31384a(C11375a c11375a) {
            return new C8681a0(c11375a.mo38745N());
        }
    };

    /* JADX INFO: renamed from: c */
    public static final EnumC7567y f28877c = new EnumC7567y("LONG_OR_DOUBLE", 2) { // from class: lg.y.c
        {
            a aVar = null;
        }

        @Override // p272lg.InterfaceC7568z
        /* JADX INFO: renamed from: a */
        public Number mo31384a(C11375a c11375a) throws IOException {
            String strMo38745N = c11375a.mo38745N();
            if (strMo38745N.indexOf(46) >= 0) {
                return m31386c(strMo38745N, c11375a);
            }
            try {
                return Long.valueOf(Long.parseLong(strMo38745N));
            } catch (NumberFormatException unused) {
                return m31386c(strMo38745N, c11375a);
            }
        }

        /* JADX INFO: renamed from: c */
        public final Number m31386c(String str, C11375a c11375a) throws C11378d {
            try {
                Double dValueOf = Double.valueOf(str);
                if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                    if (!c11375a.m44471r()) {
                        throw new C11378d("JSON forbids NaN and infinities: " + dValueOf + "; at path " + c11375a.mo38752n());
                    }
                }
                return dValueOf;
            } catch (NumberFormatException e10) {
                throw new C7558p("Cannot parse " + str + "; at path " + c11375a.mo38752n(), e10);
            }
        }
    };

    /* JADX INFO: renamed from: d */
    public static final EnumC7567y f28878d = new EnumC7567y("BIG_DECIMAL", 3) { // from class: lg.y.d
        {
            a aVar = null;
        }

        @Override // p272lg.InterfaceC7568z
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public BigDecimal mo31384a(C11375a c11375a) throws IOException {
            String strMo38745N = c11375a.mo38745N();
            try {
                return C8685c0.m35631b(strMo38745N);
            } catch (NumberFormatException e10) {
                throw new C7558p("Cannot parse " + strMo38745N + "; at path " + c11375a.mo38752n(), e10);
            }
        }
    };

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ EnumC7567y[] f28879e = m31383b();

    /* JADX INFO: renamed from: lg.y$a */
    public final enum a extends EnumC7567y {
        public a(String str, int i10) {
            super(str, i10, null);
        }

        @Override // p272lg.InterfaceC7568z
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Double mo31384a(C11375a c11375a) {
            return Double.valueOf(c11375a.mo38758y());
        }
    }

    public EnumC7567y(String str, int i10) {
        super(str, i10);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ EnumC7567y[] m31383b() {
        return new EnumC7567y[]{f28875a, f28876b, f28877c, f28878d};
    }

    public static EnumC7567y valueOf(String str) {
        return (EnumC7567y) Enum.valueOf(EnumC7567y.class, str);
    }

    public static EnumC7567y[] values() {
        return (EnumC7567y[]) f28879e.clone();
    }

    public /* synthetic */ EnumC7567y(String str, int i10, a aVar) {
        this(str, i10);
    }
}
