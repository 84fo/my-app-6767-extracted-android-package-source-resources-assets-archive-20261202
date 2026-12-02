package p272lg;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;
import ng.C8681a0;
import ng.C8685c0;

/* JADX INFO: renamed from: lg.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C7560r extends AbstractC7554l {

    /* JADX INFO: renamed from: a */
    public final Object f28862a;

    public C7560r(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f28862a = bool;
    }

    /* JADX INFO: renamed from: B */
    public static boolean m31371B(C7560r c7560r) {
        Object obj = c7560r.f28862a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    /* JADX INFO: renamed from: A */
    public boolean m31372A() {
        return this.f28862a instanceof Boolean;
    }

    /* JADX INFO: renamed from: C */
    public boolean m31373C() {
        return this.f28862a instanceof Number;
    }

    /* JADX INFO: renamed from: D */
    public boolean m31374D() {
        return this.f28862a instanceof String;
    }

    @Override // p272lg.AbstractC7554l
    /* JADX INFO: renamed from: b */
    public boolean mo31336b() {
        return m31372A() ? ((Boolean) this.f28862a).booleanValue() : Boolean.parseBoolean(mo31342l());
    }

    @Override // p272lg.AbstractC7554l
    /* JADX INFO: renamed from: c */
    public double mo31337c() {
        return m31373C() ? mo31341j().doubleValue() : Double.parseDouble(mo31342l());
    }

    @Override // p272lg.AbstractC7554l
    /* JADX INFO: renamed from: d */
    public float mo31338d() {
        return m31373C() ? mo31341j().floatValue() : Float.parseFloat(mo31342l());
    }

    @Override // p272lg.AbstractC7554l
    /* JADX INFO: renamed from: e */
    public int mo31339e() {
        return m31373C() ? mo31341j().intValue() : Integer.parseInt(mo31342l());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7560r.class != obj.getClass()) {
            return false;
        }
        C7560r c7560r = (C7560r) obj;
        if (this.f28862a == null) {
            return c7560r.f28862a == null;
        }
        if (m31371B(this) && m31371B(c7560r)) {
            if ((this.f28862a instanceof BigInteger) || (c7560r.f28862a instanceof BigInteger)) {
                return m31377x().equals(c7560r.m31377x());
            }
            return mo31341j().longValue() == c7560r.mo31341j().longValue();
        }
        Object obj2 = this.f28862a;
        if (obj2 instanceof Number) {
            Object obj3 = c7560r.f28862a;
            if (obj3 instanceof Number) {
                if ((obj2 instanceof BigDecimal) && (obj3 instanceof BigDecimal)) {
                    return m31376w().compareTo(c7560r.m31376w()) == 0;
                }
                double dMo31337c = mo31337c();
                double dMo31337c2 = c7560r.mo31337c();
                return dMo31337c == dMo31337c2 || (Double.isNaN(dMo31337c) && Double.isNaN(dMo31337c2));
            }
        }
        return obj2.equals(c7560r.f28862a);
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.f28862a == null) {
            return 31;
        }
        if (m31371B(this)) {
            jDoubleToLongBits = mo31341j().longValue();
        } else {
            Object obj = this.f28862a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(mo31341j().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    @Override // p272lg.AbstractC7554l
    /* JADX INFO: renamed from: i */
    public long mo31340i() {
        return m31373C() ? mo31341j().longValue() : Long.parseLong(mo31342l());
    }

    @Override // p272lg.AbstractC7554l
    /* JADX INFO: renamed from: j */
    public Number mo31341j() {
        Object obj = this.f28862a;
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return new C8681a0((String) obj);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    @Override // p272lg.AbstractC7554l
    /* JADX INFO: renamed from: l */
    public String mo31342l() {
        Object obj = this.f28862a;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (m31373C()) {
            return mo31341j().toString();
        }
        if (m31372A()) {
            return ((Boolean) this.f28862a).toString();
        }
        throw new AssertionError("Unexpected value type: " + this.f28862a.getClass());
    }

    @Override // p272lg.AbstractC7554l
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public C7560r mo31335a() {
        return this;
    }

    /* JADX INFO: renamed from: w */
    public BigDecimal m31376w() {
        Object obj = this.f28862a;
        return obj instanceof BigDecimal ? (BigDecimal) obj : C8685c0.m35631b(mo31342l());
    }

    /* JADX INFO: renamed from: x */
    public BigInteger m31377x() {
        Object obj = this.f28862a;
        if (obj instanceof BigInteger) {
            return (BigInteger) obj;
        }
        return m31371B(this) ? BigInteger.valueOf(mo31341j().longValue()) : C8685c0.m35632c(mo31342l());
    }

    public C7560r(Number number) {
        Objects.requireNonNull(number);
        this.f28862a = number;
    }

    public C7560r(String str) {
        Objects.requireNonNull(str);
        this.f28862a = str;
    }
}
