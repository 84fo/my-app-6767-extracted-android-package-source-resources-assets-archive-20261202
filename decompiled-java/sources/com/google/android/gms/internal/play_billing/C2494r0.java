package com.google.android.gms.internal.play_billing;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2494r0 extends C2384h0 {
    public C2494r0() {
        super(4);
    }

    /* JADX INFO: renamed from: b */
    public final C2494r0 m12074b(Object obj) {
        obj.getClass();
        int length = this.f9191a.length;
        int iM11848a = C2395i0.m11848a(length, this.f9192b + 1);
        if (iM11848a > length || this.f9193c) {
            this.f9191a = Arrays.copyOf(this.f9191a, iM11848a);
            this.f9193c = false;
        }
        Object[] objArr = this.f9191a;
        int i10 = this.f9192b;
        this.f9192b = i10 + 1;
        objArr[i10] = obj;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC2505s0 m12075c() {
        int i10 = this.f9192b;
        if (i10 == 0) {
            return C2330c1.f9105i;
        }
        if (i10 == 1) {
            Object obj = this.f9191a[0];
            Objects.requireNonNull(obj);
            return new C2352e1(obj);
        }
        AbstractC2505s0 abstractC2505s0M12087m = AbstractC2505s0.m12087m(i10, this.f9191a);
        this.f9192b = abstractC2505s0M12087m.size();
        this.f9193c = true;
        return abstractC2505s0M12087m;
    }
}
