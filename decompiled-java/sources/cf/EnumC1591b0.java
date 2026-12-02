package cf;

import com.google.crypto.tink.shaded.protobuf.C2765a0;

/* JADX INFO: renamed from: cf.b0 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1591b0 implements C2765a0.c {
    UNKNOWN_HASH(0),
    SHA1(1),
    SHA384(2),
    SHA256(3),
    SHA512(4),
    SHA224(5),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: i */
    public static final C2765a0.d<EnumC1591b0> f6525i = new C2765a0.d<EnumC1591b0>() { // from class: cf.b0.a
        @Override // com.google.crypto.tink.shaded.protobuf.C2765a0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EnumC1591b0 mo8399a(int i10) {
            return EnumC1591b0.m8398a(i10);
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f6527a;

    EnumC1591b0(int i10) {
        this.f6527a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC1591b0 m8398a(int i10) {
        if (i10 == 0) {
            return UNKNOWN_HASH;
        }
        if (i10 == 1) {
            return SHA1;
        }
        if (i10 == 2) {
            return SHA384;
        }
        if (i10 == 3) {
            return SHA256;
        }
        if (i10 == 4) {
            return SHA512;
        }
        if (i10 != 5) {
            return null;
        }
        return SHA224;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2765a0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f6527a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
