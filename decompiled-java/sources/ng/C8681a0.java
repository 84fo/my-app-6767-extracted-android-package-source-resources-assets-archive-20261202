package ng;

import java.math.BigDecimal;

/* JADX INFO: renamed from: ng.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8681a0 extends Number {

    /* JADX INFO: renamed from: a */
    public final String f33127a;

    public C8681a0(String str) {
        this.f33127a = str;
    }

    /* JADX INFO: renamed from: a */
    public final BigDecimal m35614a() {
        return C8685c0.m35631b(this.f33127a);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f33127a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8681a0) {
            return this.f33127a.equals(((C8681a0) obj).f33127a);
        }
        return false;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f33127a);
    }

    public int hashCode() {
        return this.f33127a.hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            try {
                return Integer.parseInt(this.f33127a);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f33127a);
            }
        } catch (NumberFormatException unused2) {
            return m35614a().intValue();
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.f33127a);
        } catch (NumberFormatException unused) {
            return m35614a().longValue();
        }
    }

    public String toString() {
        return this.f33127a;
    }
}
