package cf;

import com.google.crypto.tink.shaded.protobuf.C2765a0;

/* JADX INFO: renamed from: cf.g0 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1604g0 implements C2765a0.c {
    UNKNOWN_STATUS(0),
    ENABLED(1),
    DISABLED(2),
    DESTROYED(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: g */
    public static final C2765a0.d<EnumC1604g0> f6554g = new C2765a0.d<EnumC1604g0>() { // from class: cf.g0.a
        @Override // com.google.crypto.tink.shaded.protobuf.C2765a0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EnumC1604g0 mo8399a(int i10) {
            return EnumC1604g0.m8530a(i10);
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f6556a;

    EnumC1604g0(int i10) {
        this.f6556a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC1604g0 m8530a(int i10) {
        if (i10 == 0) {
            return UNKNOWN_STATUS;
        }
        if (i10 == 1) {
            return ENABLED;
        }
        if (i10 == 2) {
            return DISABLED;
        }
        if (i10 != 3) {
            return null;
        }
        return DESTROYED;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2765a0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f6556a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
