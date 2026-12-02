package com.google.android.gms.internal.measurement;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'e' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ae */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1839ae {

    /* JADX INFO: renamed from: c */
    public static final EnumC1839ae f8269c;

    /* JADX INFO: renamed from: d */
    public static final EnumC1839ae f8270d;

    /* JADX INFO: renamed from: e */
    public static final EnumC1839ae f8271e;

    /* JADX INFO: renamed from: f */
    public static final EnumC1839ae f8272f;

    /* JADX INFO: renamed from: g */
    public static final EnumC1839ae f8273g;

    /* JADX INFO: renamed from: h */
    public static final EnumC1839ae f8274h;

    /* JADX INFO: renamed from: i */
    public static final EnumC1839ae f8275i;

    /* JADX INFO: renamed from: j */
    public static final EnumC1839ae f8276j;

    /* JADX INFO: renamed from: k */
    public static final EnumC1839ae f8277k;

    /* JADX INFO: renamed from: l */
    public static final EnumC1839ae f8278l;

    /* JADX INFO: renamed from: m */
    public static final EnumC1839ae f8279m;

    /* JADX INFO: renamed from: n */
    public static final EnumC1839ae f8280n;

    /* JADX INFO: renamed from: o */
    public static final EnumC1839ae f8281o;

    /* JADX INFO: renamed from: p */
    public static final EnumC1839ae f8282p;

    /* JADX INFO: renamed from: q */
    public static final EnumC1839ae f8283q;

    /* JADX INFO: renamed from: r */
    public static final EnumC1839ae f8284r;

    /* JADX INFO: renamed from: s */
    public static final EnumC1839ae f8285s;

    /* JADX INFO: renamed from: t */
    public static final EnumC1839ae f8286t;

    /* JADX INFO: renamed from: u */
    public static final /* synthetic */ EnumC1839ae[] f8287u;

    /* JADX INFO: renamed from: a */
    public final EnumC1858be f8288a;

    /* JADX INFO: renamed from: b */
    public final int f8289b;

    static {
        EnumC1839ae enumC1839ae = new EnumC1839ae("DOUBLE", 0, EnumC1858be.DOUBLE, 1);
        f8269c = enumC1839ae;
        EnumC1839ae enumC1839ae2 = new EnumC1839ae("FLOAT", 1, EnumC1858be.FLOAT, 5);
        f8270d = enumC1839ae2;
        EnumC1858be enumC1858be = EnumC1858be.LONG;
        EnumC1839ae enumC1839ae3 = new EnumC1839ae("INT64", 2, enumC1858be, 0);
        f8271e = enumC1839ae3;
        EnumC1839ae enumC1839ae4 = new EnumC1839ae("UINT64", 3, enumC1858be, 0);
        f8272f = enumC1839ae4;
        EnumC1858be enumC1858be2 = EnumC1858be.INT;
        EnumC1839ae enumC1839ae5 = new EnumC1839ae("INT32", 4, enumC1858be2, 0);
        f8273g = enumC1839ae5;
        EnumC1839ae enumC1839ae6 = new EnumC1839ae("FIXED64", 5, enumC1858be, 1);
        f8274h = enumC1839ae6;
        EnumC1839ae enumC1839ae7 = new EnumC1839ae("FIXED32", 6, enumC1858be2, 5);
        f8275i = enumC1839ae7;
        EnumC1839ae enumC1839ae8 = new EnumC1839ae("BOOL", 7, EnumC1858be.BOOLEAN, 0);
        f8276j = enumC1839ae8;
        EnumC1839ae enumC1839ae9 = new EnumC1839ae("STRING", 8, EnumC1858be.STRING, 2);
        f8277k = enumC1839ae9;
        EnumC1858be enumC1858be3 = EnumC1858be.MESSAGE;
        EnumC1839ae enumC1839ae10 = new EnumC1839ae("GROUP", 9, enumC1858be3, 3);
        f8278l = enumC1839ae10;
        EnumC1839ae enumC1839ae11 = new EnumC1839ae("MESSAGE", 10, enumC1858be3, 2);
        f8279m = enumC1839ae11;
        EnumC1839ae enumC1839ae12 = new EnumC1839ae("BYTES", 11, EnumC1858be.BYTE_STRING, 2);
        f8280n = enumC1839ae12;
        EnumC1839ae enumC1839ae13 = new EnumC1839ae("UINT32", 12, enumC1858be2, 0);
        f8281o = enumC1839ae13;
        EnumC1839ae enumC1839ae14 = new EnumC1839ae("ENUM", 13, EnumC1858be.ENUM, 0);
        f8282p = enumC1839ae14;
        EnumC1839ae enumC1839ae15 = new EnumC1839ae("SFIXED32", 14, enumC1858be2, 5);
        f8283q = enumC1839ae15;
        EnumC1839ae enumC1839ae16 = new EnumC1839ae("SFIXED64", 15, enumC1858be, 1);
        f8284r = enumC1839ae16;
        EnumC1839ae enumC1839ae17 = new EnumC1839ae("SINT32", 16, enumC1858be2, 0);
        f8285s = enumC1839ae17;
        EnumC1839ae enumC1839ae18 = new EnumC1839ae("SINT64", 17, enumC1858be, 0);
        f8286t = enumC1839ae18;
        f8287u = new EnumC1839ae[]{enumC1839ae, enumC1839ae2, enumC1839ae3, enumC1839ae4, enumC1839ae5, enumC1839ae6, enumC1839ae7, enumC1839ae8, enumC1839ae9, enumC1839ae10, enumC1839ae11, enumC1839ae12, enumC1839ae13, enumC1839ae14, enumC1839ae15, enumC1839ae16, enumC1839ae17, enumC1839ae18};
    }

    public EnumC1839ae(String str, int i10, EnumC1858be enumC1858be, int i11) {
        super(str, i10);
        this.f8288a = enumC1858be;
        this.f8289b = i11;
    }

    public static EnumC1839ae[] values() {
        return (EnumC1839ae[]) f8287u.clone();
    }

    /* JADX INFO: renamed from: a */
    public final EnumC1858be m10036a() {
        return this.f8288a;
    }

    /* JADX INFO: renamed from: b */
    public final int m10037b() {
        return this.f8289b;
    }
}
