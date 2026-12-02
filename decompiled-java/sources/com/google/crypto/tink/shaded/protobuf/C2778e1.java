package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.e1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2778e1 implements InterfaceC2813q0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2819s0 f10918a;

    /* JADX INFO: renamed from: b */
    public final String f10919b;

    /* JADX INFO: renamed from: c */
    public final Object[] f10920c;

    /* JADX INFO: renamed from: d */
    public final int f10921d;

    public C2778e1(InterfaceC2819s0 interfaceC2819s0, String str, Object[] objArr) {
        this.f10918a = interfaceC2819s0;
        this.f10919b = str;
        this.f10920c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f10921d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 55296) {
                this.f10921d = i10 | (cCharAt2 << i11);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2813q0
    /* JADX INFO: renamed from: a */
    public boolean mo13832a() {
        return (this.f10921d & 2) == 2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2813q0
    /* JADX INFO: renamed from: b */
    public InterfaceC2819s0 mo13833b() {
        return this.f10918a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2813q0
    /* JADX INFO: renamed from: c */
    public EnumC2769b1 mo13834c() {
        int i10 = this.f10921d;
        if ((i10 & 1) != 0) {
            return EnumC2769b1.PROTO2;
        }
        return (i10 & 4) == 4 ? EnumC2769b1.EDITIONS : EnumC2769b1.PROTO3;
    }

    /* JADX INFO: renamed from: d */
    public Object[] m13835d() {
        return this.f10920c;
    }

    /* JADX INFO: renamed from: e */
    public String m13836e() {
        return this.f10919b;
    }
}
