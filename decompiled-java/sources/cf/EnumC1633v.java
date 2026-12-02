package cf;

import com.google.crypto.tink.shaded.protobuf.C2765a0;

/* JADX INFO: renamed from: cf.v */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1633v implements C2765a0.c {
    UNKNOWN_ENCODING(0),
    IEEE_P1363(1),
    DER(2),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: f */
    public static final C2765a0.d<EnumC1633v> f6604f = new C2765a0.d<EnumC1633v>() { // from class: cf.v.a
        @Override // com.google.crypto.tink.shaded.protobuf.C2765a0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EnumC1633v mo8399a(int i10) {
            return EnumC1633v.m8863a(i10);
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f6606a;

    EnumC1633v(int i10) {
        this.f6606a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC1633v m8863a(int i10) {
        if (i10 == 0) {
            return UNKNOWN_ENCODING;
        }
        if (i10 == 1) {
            return IEEE_P1363;
        }
        if (i10 != 2) {
            return null;
        }
        return DER;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C2765a0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f6606a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
