package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t9 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC2187t9 implements InterfaceC2099ob {
    PURPOSE_RESTRICTION_NOT_ALLOWED(0),
    PURPOSE_RESTRICTION_REQUIRE_CONSENT(1),
    PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST(2),
    PURPOSE_RESTRICTION_UNDEFINED(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: a */
    public final int f8921a;

    EnumC2187t9(int i10) {
        this.f8921a = i10;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f8921a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2099ob
    public final int zza() {
        if (this != UNRECOGNIZED) {
            return this.f8921a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
