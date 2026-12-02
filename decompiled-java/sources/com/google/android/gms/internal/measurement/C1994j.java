package com.google.android.gms.internal.measurement;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1994j implements InterfaceC2123q {

    /* JADX INFO: renamed from: a */
    public final Double f8511a;

    public C1994j(Double d10) {
        if (d10 == null) {
            this.f8511a = Double.valueOf(Double.NaN);
        } else {
            this.f8511a = d10;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    /* JADX INFO: renamed from: a */
    public final InterfaceC2123q mo10508a() {
        return new C1994j(this.f8511a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    /* JADX INFO: renamed from: e */
    public final InterfaceC2123q mo10304e(String str, C2272y4 c2272y4, List list) {
        if ("toString".equals(str)) {
            return new C2195u(zzc());
        }
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", zzc(), str));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1994j) {
            return this.f8511a.equals(((C1994j) obj).f8511a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8511a.hashCode();
    }

    public final String toString() {
        return zzc();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final String zzc() {
        Double d10 = this.f8511a;
        if (Double.isNaN(d10.doubleValue())) {
            return "NaN";
        }
        if (Double.isInfinite(d10.doubleValue())) {
            return d10.doubleValue() > 0.0d ? "Infinity" : "-Infinity";
        }
        BigDecimal bigDecimalM10653a = C1976i.m10653a(BigDecimal.valueOf(d10.doubleValue()));
        DecimalFormat decimalFormat = new DecimalFormat("0E0");
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        decimalFormat.setMinimumFractionDigits((bigDecimalM10653a.scale() > 0 ? bigDecimalM10653a.precision() : bigDecimalM10653a.scale()) - 1);
        String str = decimalFormat.format(bigDecimalM10653a);
        int iIndexOf = str.indexOf("E");
        if (iIndexOf <= 0) {
            return str;
        }
        int i10 = Integer.parseInt(str.substring(iIndexOf + 1));
        return ((i10 >= 0 || i10 <= -7) && (i10 < 0 || i10 >= 21)) ? str.replace("E-", "e-").replace("E", "e+") : bigDecimalM10653a.toPlainString();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final Double zzd() {
        return this.f8511a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final Boolean zze() {
        Double d10 = this.f8511a;
        boolean z10 = false;
        if (!Double.isNaN(d10.doubleValue()) && d10.doubleValue() != 0.0d) {
            z10 = true;
        }
        return Boolean.valueOf(z10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final Iterator zzf() {
        return null;
    }
}
