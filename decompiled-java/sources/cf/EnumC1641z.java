package cf;

import com.google.crypto.tink.shaded.protobuf.C2765a0;

/* JADX INFO: renamed from: cf.z */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1641z implements C2765a0.c {
    UNKNOWN_CURVE(0),
    NIST_P256(2),
    NIST_P384(3),
    NIST_P521(4),
    CURVE25519(5),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: h */
    public static final C2765a0.d<EnumC1641z> f6625h = new C2765a0.d<EnumC1641z>() { // from class: cf.z.a
        @Override // com.google.crypto.tink.shaded.protobuf.C2765a0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EnumC1641z mo8399a(int i10) {
            return EnumC1641z.m8979a(i10);
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f6627a;

    EnumC1641z(int i10) {
        this.f6627a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC1641z m8979a(int i10) {
        if (i10 == 0) {
            return UNKNOWN_CURVE;
        }
        if (i10 == 2) {
            return NIST_P256;
        }
        if (i10 == 3) {
            return NIST_P384;
        }
        if (i10 == 4) {
            return NIST_P521;
        }
        if (i10 != 5) {
            return null;
        }
        return CURVE25519;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2765a0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f6627a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
