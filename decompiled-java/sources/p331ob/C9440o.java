package p331ob;

import java.util.EnumMap;

/* JADX INFO: renamed from: ob.o */
/* JADX INFO: loaded from: classes.dex */
public final class C9440o {

    /* JADX INFO: renamed from: a */
    public final EnumMap f35732a;

    public C9440o() {
        this.f35732a = new EnumMap(EnumC9548u8.class);
    }

    /* JADX INFO: renamed from: d */
    public static C9440o m38084d(String str) {
        EnumMap enumMap = new EnumMap(EnumC9548u8.class);
        if (str.length() >= EnumC9548u8.values().length) {
            int i10 = 0;
            if (str.charAt(0) == '1') {
                EnumC9548u8[] enumC9548u8ArrValues = EnumC9548u8.values();
                int length = enumC9548u8ArrValues.length;
                int i11 = 1;
                while (i10 < length) {
                    enumMap.put(enumC9548u8ArrValues[i10], EnumC9423n.m38063a(str.charAt(i11)));
                    i10++;
                    i11++;
                }
                return new C9440o(enumMap);
            }
        }
        return new C9440o();
    }

    /* JADX INFO: renamed from: a */
    public final EnumC9423n m38085a(EnumC9548u8 enumC9548u8) {
        EnumC9423n enumC9423n = (EnumC9423n) this.f35732a.get(enumC9548u8);
        return enumC9423n == null ? EnumC9423n.UNSET : enumC9423n;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    /* JADX INFO: renamed from: b */
    public final void m38086b(EnumC9548u8 enumC9548u8, int i10) {
        EnumC9423n enumC9423n = EnumC9423n.UNSET;
        if (i10 == -30) {
            enumC9423n = EnumC9423n.TCF;
        } else if (i10 == -20) {
            enumC9423n = EnumC9423n.API;
        } else if (i10 == -10) {
            enumC9423n = EnumC9423n.MANIFEST;
        } else if (i10 == 0) {
            enumC9423n = EnumC9423n.API;
        } else if (i10 == 30) {
            enumC9423n = EnumC9423n.INITIALIZATION;
        }
        this.f35732a.put(enumC9548u8, enumC9423n);
    }

    /* JADX INFO: renamed from: c */
    public final void m38087c(EnumC9548u8 enumC9548u8, EnumC9423n enumC9423n) {
        this.f35732a.put(enumC9548u8, enumC9423n);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("1");
        for (EnumC9548u8 enumC9548u8 : EnumC9548u8.values()) {
            EnumC9423n enumC9423n = (EnumC9423n) this.f35732a.get(enumC9548u8);
            if (enumC9423n == null) {
                enumC9423n = EnumC9423n.UNSET;
            }
            sb2.append(enumC9423n.m38064b());
        }
        return sb2.toString();
    }

    public C9440o(EnumMap enumMap) {
        EnumMap enumMap2 = new EnumMap(EnumC9548u8.class);
        this.f35732a = enumMap2;
        enumMap2.putAll(enumMap);
    }
}
