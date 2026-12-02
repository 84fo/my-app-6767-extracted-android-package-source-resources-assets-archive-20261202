package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.o5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2466o5 {

    /* JADX INFO: renamed from: b */
    public static final InterfaceC2543v5 f9350b = new C2444m5();

    /* JADX INFO: renamed from: a */
    public final InterfaceC2543v5 f9351a;

    public C2466o5() {
        C2465o4 c2465o4M12012c = C2465o4.m12012c();
        int i10 = C2354e3.f9126a;
        this.f9351a = new C2455n5(c2465o4M12012c, f9350b);
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC2390h6 m12013a(Class cls) {
        AbstractC2522t6 abstractC2522t6 = C2401i6.f9218a;
        if (!AbstractC2520t4.class.isAssignableFrom(cls)) {
            int i10 = C2354e3.f9126a;
        }
        InterfaceC2532u5 interfaceC2532u5Mo11971a = this.f9351a.mo11971a(cls);
        if (interfaceC2532u5Mo11971a.zzb()) {
            int i11 = C2354e3.f9126a;
            return C2324b6.m11694g(C2401i6.m11872r(), C2399i4.m11849a(), interfaceC2532u5Mo11971a.zza());
        }
        int i12 = C2354e3.f9126a;
        return C2313a6.m11582x(cls, interfaceC2532u5Mo11971a, C2346d6.m11745a(), C2411j5.m11887a(), C2401i6.m11872r(), interfaceC2532u5Mo11971a.zzc() + (-1) != 1 ? C2399i4.m11849a() : null, C2521t5.m12138a());
    }
}
