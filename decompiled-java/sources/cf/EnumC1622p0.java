package cf;

import com.google.crypto.tink.shaded.protobuf.C2765a0;

/* JADX INFO: renamed from: cf.p0 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1622p0 implements C2765a0.c {
    UNKNOWN_PREFIX(0),
    TINK(1),
    LEGACY(2),
    RAW(3),
    CRUNCHY(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: h */
    public static final C2765a0.d<EnumC1622p0> f6580h = new C2765a0.d<EnumC1622p0>() { // from class: cf.p0.a
        @Override // com.google.crypto.tink.shaded.protobuf.C2765a0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EnumC1622p0 mo8399a(int i10) {
            return EnumC1622p0.m8727a(i10);
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f6582a;

    EnumC1622p0(int i10) {
        this.f6582a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC1622p0 m8727a(int i10) {
        if (i10 == 0) {
            return UNKNOWN_PREFIX;
        }
        if (i10 == 1) {
            return TINK;
        }
        if (i10 == 2) {
            return LEGACY;
        }
        if (i10 == 3) {
            return RAW;
        }
        if (i10 != 4) {
            return null;
        }
        return CRUNCHY;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2765a0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f6582a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
