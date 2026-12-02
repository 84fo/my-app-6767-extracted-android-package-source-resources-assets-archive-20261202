package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.g6 */
/* JADX INFO: loaded from: classes.dex */
public final class C2379g6 implements InterfaceC2532u5 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2565x5 f9166a;

    /* JADX INFO: renamed from: b */
    public final String f9167b;

    /* JADX INFO: renamed from: c */
    public final Object[] f9168c;

    /* JADX INFO: renamed from: d */
    public final int f9169d;

    public C2379g6(InterfaceC2565x5 interfaceC2565x5, String str, Object[] objArr) {
        this.f9166a = interfaceC2565x5;
        this.f9167b = str;
        this.f9168c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f9169d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 1;
        int i12 = 13;
        while (true) {
            int i13 = i11 + 1;
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 < 55296) {
                this.f9169d = i10 | (cCharAt2 << i12);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i11 = i13;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m11817a() {
        return this.f9167b;
    }

    /* JADX INFO: renamed from: b */
    public final Object[] m11818b() {
        return this.f9168c;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2532u5
    public final InterfaceC2565x5 zza() {
        return this.f9166a;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2532u5
    public final boolean zzb() {
        return (this.f9169d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2532u5
    public final int zzc() {
        int i10 = this.f9169d;
        if ((i10 & 1) != 0) {
            return 1;
        }
        return (i10 & 4) == 4 ? 3 : 2;
    }
}
