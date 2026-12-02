package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.lc */
/* JADX INFO: loaded from: classes.dex */
public final class C2045lc {

    /* JADX INFO: renamed from: a */
    public final C2026kc f8564a;

    public C2045lc(EnumC1839ae enumC1839ae, Object obj, EnumC1839ae enumC1839ae2, Object obj2) {
        this.f8564a = new C2026kc(enumC1839ae, BuildConfig.FLAVOR, enumC1839ae2, BuildConfig.FLAVOR);
    }

    /* JADX INFO: renamed from: a */
    public static C2045lc m10907a(EnumC1839ae enumC1839ae, Object obj, EnumC1839ae enumC1839ae2, Object obj2) {
        return new C2045lc(enumC1839ae, BuildConfig.FLAVOR, enumC1839ae2, BuildConfig.FLAVOR);
    }

    /* JADX INFO: renamed from: b */
    public static void m10908b(AbstractC2134qa abstractC2134qa, C2026kc c2026kc, Object obj, Object obj2) {
        C1836ab.m10021f(abstractC2134qa, c2026kc.f8537a, 1, obj);
        C1836ab.m10021f(abstractC2134qa, c2026kc.f8539c, 2, obj2);
    }

    /* JADX INFO: renamed from: c */
    public static int m10909c(C2026kc c2026kc, Object obj, Object obj2) {
        return C1836ab.m10022h(c2026kc.f8537a, 1, obj) + C1836ab.m10022h(c2026kc.f8539c, 2, obj2);
    }

    /* JADX INFO: renamed from: d */
    public final int m10910d(int i10, Object obj, Object obj2) {
        C2026kc c2026kc = this.f8564a;
        int iM11098G = AbstractC2134qa.m11098G(i10 << 3);
        int iM10909c = m10909c(c2026kc, obj, obj2);
        return iM11098G + AbstractC2134qa.m11098G(iM10909c) + iM10909c;
    }

    /* JADX INFO: renamed from: e */
    public final C2026kc m10911e() {
        return this.f8564a;
    }
}
