package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u */
/* JADX INFO: loaded from: classes.dex */
public final class C2195u implements Iterable, InterfaceC2123q {

    /* JADX INFO: renamed from: a */
    public final String f8926a;

    public C2195u(String str) {
        if (str == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.f8926a = str;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    /* JADX INFO: renamed from: a */
    public final InterfaceC2123q mo10508a() {
        return new C2195u(this.f8926a);
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String m11227b() {
        return this.f8926a;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x02d8 A[PHI: r10
      0x02d8: PHI (r10v6 boolean) = (r10v12 boolean), (r10v13 boolean), (r10v16 boolean) binds: [B:100:0x02c4, B:101:0x02c6, B:103:0x02d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    /* JADX INFO: renamed from: e */
    public final InterfaceC2123q mo10304e(String str, C2272y4 c2272y4, List list) {
        String str2;
        int i10;
        C2195u c2195u;
        int i11;
        int i12;
        C2272y4 c2272y5;
        if ("charAt".equals(str) || "concat".equals(str) || "hasOwnProperty".equals(str) || "indexOf".equals(str) || "lastIndexOf".equals(str) || "match".equals(str) || "replace".equals(str) || "search".equals(str) || "slice".equals(str) || "split".equals(str) || "substring".equals(str) || "toLowerCase".equals(str) || "toLocaleLowerCase".equals(str) || "toString".equals(str) || "toUpperCase".equals(str) || "toLocaleUpperCase".equals(str)) {
            str2 = "trim";
        } else {
            str2 = "trim";
            if (!str2.equals(str)) {
                throw new IllegalArgumentException(String.format("%s is not a String function", str));
            }
        }
        String strZzc = "undefined";
        z = false;
        boolean z10 = false;
        switch (str.hashCode()) {
            case -1789698943:
                if (str.equals("hasOwnProperty")) {
                    C2291z5.m11497a("hasOwnProperty", 1, list);
                    String str3 = this.f8926a;
                    InterfaceC2123q interfaceC2123qM11440a = c2272y4.m11440a((InterfaceC2123q) list.get(0));
                    if ("length".equals(interfaceC2123qM11440a.zzc())) {
                        return InterfaceC2123q.f8824Ho;
                    }
                    double dDoubleValue = interfaceC2123qM11440a.zzd().doubleValue();
                    return (dDoubleValue != Math.floor(dDoubleValue) || (i10 = (int) dDoubleValue) < 0 || i10 >= str3.length()) ? InterfaceC2123q.f8825Jo : InterfaceC2123q.f8824Ho;
                }
                throw new IllegalArgumentException("Command not supported");
            case -1776922004:
                if (str.equals("toString")) {
                    C2291z5.m11497a("toString", 0, list);
                    return this;
                }
                throw new IllegalArgumentException("Command not supported");
            case -1464939364:
                if (str.equals("toLocaleLowerCase")) {
                    C2291z5.m11497a("toLocaleLowerCase", 0, list);
                    return new C2195u(this.f8926a.toLowerCase());
                }
                throw new IllegalArgumentException("Command not supported");
            case -1361633751:
                if (str.equals("charAt")) {
                    C2291z5.m11499c("charAt", 1, list);
                    int iM11505i = list.isEmpty() ? 0 : (int) C2291z5.m11505i(c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzd().doubleValue());
                    String str4 = this.f8926a;
                    return (iM11505i < 0 || iM11505i >= str4.length()) ? InterfaceC2123q.f8826Ko : new C2195u(String.valueOf(str4.charAt(iM11505i)));
                }
                throw new IllegalArgumentException("Command not supported");
            case -1354795244:
                c2195u = this;
                if (str.equals("concat")) {
                    if (!list.isEmpty()) {
                        StringBuilder sb2 = new StringBuilder(c2195u.f8926a);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            sb2.append(c2272y4.m11440a((InterfaceC2123q) list.get(i13)).zzc());
                        }
                        return new C2195u(sb2.toString());
                    }
                    return c2195u;
                }
                throw new IllegalArgumentException("Command not supported");
            case -1137582698:
                if (str.equals("toLowerCase")) {
                    C2291z5.m11497a("toLowerCase", 0, list);
                    return new C2195u(this.f8926a.toLowerCase(Locale.ENGLISH));
                }
                throw new IllegalArgumentException("Command not supported");
            case -906336856:
                if (str.equals("search")) {
                    C2291z5.m11499c("search", 1, list);
                    Matcher matcher = Pattern.compile(list.isEmpty() ? "undefined" : c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzc()).matcher(this.f8926a);
                    return matcher.find() ? new C1994j(Double.valueOf(matcher.start())) : new C1994j(Double.valueOf(-1.0d));
                }
                throw new IllegalArgumentException("Command not supported");
            case -726908483:
                if (str.equals("toLocaleUpperCase")) {
                    C2291z5.m11497a("toLocaleUpperCase", 0, list);
                    return new C2195u(this.f8926a.toUpperCase());
                }
                throw new IllegalArgumentException("Command not supported");
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    C2291z5.m11499c("lastIndexOf", 2, list);
                    String str5 = this.f8926a;
                    String strZzc2 = list.size() > 0 ? c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzc() : "undefined";
                    double dDoubleValue2 = list.size() < 2 ? Double.NaN : c2272y4.m11440a((InterfaceC2123q) list.get(1)).zzd().doubleValue();
                    return new C1994j(Double.valueOf(str5.lastIndexOf(strZzc2, (int) (Double.isNaN(dDoubleValue2) ? Double.POSITIVE_INFINITY : C2291z5.m11505i(dDoubleValue2)))));
                }
                throw new IllegalArgumentException("Command not supported");
            case -399551817:
                if (str.equals("toUpperCase")) {
                    C2291z5.m11497a("toUpperCase", 0, list);
                    return new C2195u(this.f8926a.toUpperCase(Locale.ENGLISH));
                }
                throw new IllegalArgumentException("Command not supported");
            case 3568674:
                if (str.equals(str2)) {
                    C2291z5.m11497a("toUpperCase", 0, list);
                    return new C2195u(this.f8926a.trim());
                }
                throw new IllegalArgumentException("Command not supported");
            case 103668165:
                if (str.equals("match")) {
                    C2291z5.m11499c("match", 1, list);
                    Matcher matcher2 = Pattern.compile(list.size() <= 0 ? BuildConfig.FLAVOR : c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzc()).matcher(this.f8926a);
                    return matcher2.find() ? new C1919f(Arrays.asList(new C2195u(matcher2.group()))) : InterfaceC2123q.f8820Do;
                }
                throw new IllegalArgumentException("Command not supported");
            case 109526418:
                if (str.equals("slice")) {
                    C2291z5.m11499c("slice", 2, list);
                    String str6 = this.f8926a;
                    double dM11505i = C2291z5.m11505i(!list.isEmpty() ? c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzd().doubleValue() : 0.0d);
                    double dMax = dM11505i < 0.0d ? Math.max(((double) str6.length()) + dM11505i, 0.0d) : Math.min(dM11505i, str6.length());
                    double dM11505i2 = C2291z5.m11505i(list.size() > 1 ? c2272y4.m11440a((InterfaceC2123q) list.get(1)).zzd().doubleValue() : str6.length());
                    int i14 = (int) dMax;
                    return new C2195u(str6.substring(i14, Math.max(0, ((int) (dM11505i2 < 0.0d ? Math.max(((double) str6.length()) + dM11505i2, 0.0d) : Math.min(dM11505i2, str6.length()))) - i14) + i14));
                }
                throw new IllegalArgumentException("Command not supported");
            case 109648666:
                if (str.equals("split")) {
                    C2291z5.m11499c("split", 2, list);
                    String str7 = this.f8926a;
                    if (str7.length() == 0) {
                        return new C1919f(Arrays.asList(this));
                    }
                    ArrayList arrayList = new ArrayList();
                    if (list.isEmpty()) {
                        arrayList.add(this);
                    } else {
                        String strZzc3 = c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzc();
                        long jM11504h = list.size() > 1 ? C2291z5.m11504h(c2272y4.m11440a((InterfaceC2123q) list.get(1)).zzd().doubleValue()) : 2147483647L;
                        if (jM11504h == 0) {
                            return new C1919f();
                        }
                        String[] strArrSplit = str7.split(Pattern.quote(strZzc3), ((int) jM11504h) + 1);
                        int length = strArrSplit.length;
                        if (!strZzc3.isEmpty() || length <= 0) {
                            i11 = length;
                            i12 = z10;
                        } else {
                            boolean zIsEmpty = strArrSplit[0].isEmpty();
                            i11 = length - 1;
                            i12 = zIsEmpty;
                            z10 = zIsEmpty;
                            if (!strArrSplit[i11].isEmpty()) {
                                i11 = length;
                                i12 = z10;
                            }
                        }
                        if (length > jM11504h) {
                            i11--;
                        }
                        while (i12 < i11) {
                            arrayList.add(new C2195u(strArrSplit[i12]));
                            i12++;
                        }
                    }
                    return new C1919f(arrayList);
                }
                throw new IllegalArgumentException("Command not supported");
            case 530542161:
                if (str.equals("substring")) {
                    C2291z5.m11499c("substring", 2, list);
                    String str8 = this.f8926a;
                    int iM11505i2 = !list.isEmpty() ? (int) C2291z5.m11505i(c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzd().doubleValue()) : 0;
                    int iM11505i3 = list.size() > 1 ? (int) C2291z5.m11505i(c2272y4.m11440a((InterfaceC2123q) list.get(1)).zzd().doubleValue()) : str8.length();
                    int iMin = Math.min(Math.max(iM11505i2, 0), str8.length());
                    int iMin2 = Math.min(Math.max(iM11505i3, 0), str8.length());
                    return new C2195u(str8.substring(Math.min(iMin, iMin2), Math.max(iMin, iMin2)));
                }
                throw new IllegalArgumentException("Command not supported");
            case 1094496948:
                c2195u = this;
                if (str.equals("replace")) {
                    C2291z5.m11499c("replace", 2, list);
                    InterfaceC2123q interfaceC2123qMo10119h = InterfaceC2123q.f8819Co;
                    if (!list.isEmpty()) {
                        strZzc = c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzc();
                        if (list.size() > 1) {
                            interfaceC2123qMo10119h = c2272y4.m11440a((InterfaceC2123q) list.get(1));
                        }
                    }
                    String str9 = strZzc;
                    String str10 = c2195u.f8926a;
                    int iIndexOf = str10.indexOf(str9);
                    if (iIndexOf >= 0) {
                        if (interfaceC2123qMo10119h instanceof AbstractC2013k) {
                            interfaceC2123qMo10119h = ((AbstractC2013k) interfaceC2123qMo10119h).mo10119h(c2272y4, Arrays.asList(new C2195u(str9), new C1994j(Double.valueOf(iIndexOf)), c2195u));
                        }
                        String strSubstring = str10.substring(0, iIndexOf);
                        String strZzc4 = interfaceC2123qMo10119h.zzc();
                        String strSubstring2 = str10.substring(iIndexOf + str9.length());
                        StringBuilder sb3 = new StringBuilder(String.valueOf(strSubstring).length() + String.valueOf(strZzc4).length() + String.valueOf(strSubstring2).length());
                        sb3.append(strSubstring);
                        sb3.append(strZzc4);
                        sb3.append(strSubstring2);
                        return new C2195u(sb3.toString());
                    }
                    return c2195u;
                }
                throw new IllegalArgumentException("Command not supported");
            case 1943291465:
                if (str.equals("indexOf")) {
                    C2291z5.m11499c("indexOf", 2, list);
                    String str11 = this.f8926a;
                    if (list.size() <= 0) {
                        c2272y5 = c2272y4;
                    } else {
                        c2272y5 = c2272y4;
                        strZzc = c2272y5.m11440a((InterfaceC2123q) list.get(0)).zzc();
                    }
                    return new C1994j(Double.valueOf(str11.indexOf(strZzc, (int) C2291z5.m11505i(list.size() < 2 ? 0.0d : c2272y5.m11440a((InterfaceC2123q) list.get(1)).zzd().doubleValue()))));
                }
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2195u) {
            return this.f8926a.equals(((C2195u) obj).f8926a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8926a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C2177t(this);
    }

    public final String toString() {
        String str = this.f8926a;
        StringBuilder sb2 = new StringBuilder(str.length() + 2);
        sb2.append("\"");
        sb2.append(str);
        sb2.append("\"");
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final String zzc() {
        return this.f8926a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final Double zzd() {
        String str = this.f8926a;
        if (str.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(str);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final Boolean zze() {
        return Boolean.valueOf(!this.f8926a.isEmpty());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2123q
    public final Iterator zzf() {
        return new C2159s(this);
    }
}
