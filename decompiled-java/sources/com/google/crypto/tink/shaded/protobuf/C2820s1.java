package com.google.crypto.tink.shaded.protobuf;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.s1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2820s1 {

    /* JADX INFO: renamed from: a */
    public static final int f11064a = m14538c(1, 3);

    /* JADX INFO: renamed from: b */
    public static final int f11065b = m14538c(1, 4);

    /* JADX INFO: renamed from: c */
    public static final int f11066c = m14538c(2, 0);

    /* JADX INFO: renamed from: d */
    public static final int f11067d = m14538c(3, 2);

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
    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.s1$b */
    public static class b {

        /* JADX INFO: renamed from: c */
        public static final b f11068c;

        /* JADX INFO: renamed from: d */
        public static final b f11069d;

        /* JADX INFO: renamed from: e */
        public static final b f11070e;

        /* JADX INFO: renamed from: f */
        public static final b f11071f;

        /* JADX INFO: renamed from: g */
        public static final b f11072g;

        /* JADX INFO: renamed from: h */
        public static final b f11073h;

        /* JADX INFO: renamed from: i */
        public static final b f11074i;

        /* JADX INFO: renamed from: j */
        public static final b f11075j;

        /* JADX INFO: renamed from: k */
        public static final b f11076k;

        /* JADX INFO: renamed from: l */
        public static final b f11077l;

        /* JADX INFO: renamed from: m */
        public static final b f11078m;

        /* JADX INFO: renamed from: n */
        public static final b f11079n;

        /* JADX INFO: renamed from: o */
        public static final b f11080o;

        /* JADX INFO: renamed from: p */
        public static final b f11081p;

        /* JADX INFO: renamed from: q */
        public static final b f11082q;

        /* JADX INFO: renamed from: r */
        public static final b f11083r;

        /* JADX INFO: renamed from: s */
        public static final b f11084s;

        /* JADX INFO: renamed from: t */
        public static final b f11085t;

        /* JADX INFO: renamed from: u */
        public static final /* synthetic */ b[] f11086u;

        /* JADX INFO: renamed from: a */
        public final c f11087a;

        /* JADX INFO: renamed from: b */
        public final int f11088b;

        /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.s1$b$a */
        public final enum a extends b {
            public a(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }
        }

        /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.s1$b$b, reason: collision with other inner class name */
        public final enum C14009b extends b {
            public C14009b(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }
        }

        /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.s1$b$c */
        public final enum c extends b {
            public c(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }
        }

        /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.s1$b$d */
        public final enum d extends b {
            public d(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }
        }

        static {
            b bVar = new b("DOUBLE", 0, c.DOUBLE, 1);
            f11068c = bVar;
            b bVar2 = new b("FLOAT", 1, c.FLOAT, 5);
            f11069d = bVar2;
            c cVar = c.LONG;
            b bVar3 = new b("INT64", 2, cVar, 0);
            f11070e = bVar3;
            b bVar4 = new b("UINT64", 3, cVar, 0);
            f11071f = bVar4;
            c cVar2 = c.INT;
            b bVar5 = new b("INT32", 4, cVar2, 0);
            f11072g = bVar5;
            b bVar6 = new b("FIXED64", 5, cVar, 1);
            f11073h = bVar6;
            b bVar7 = new b("FIXED32", 6, cVar2, 5);
            f11074i = bVar7;
            b bVar8 = new b("BOOL", 7, c.BOOLEAN, 0);
            f11075j = bVar8;
            a aVar = new a("STRING", 8, c.STRING, 2);
            f11076k = aVar;
            c cVar3 = c.MESSAGE;
            C14009b c14009b = new C14009b("GROUP", 9, cVar3, 3);
            f11077l = c14009b;
            c cVar4 = new c("MESSAGE", 10, cVar3, 2);
            f11078m = cVar4;
            d dVar = new d("BYTES", 11, c.BYTE_STRING, 2);
            f11079n = dVar;
            b bVar9 = new b("UINT32", 12, cVar2, 0);
            f11080o = bVar9;
            b bVar10 = new b("ENUM", 13, c.ENUM, 0);
            f11081p = bVar10;
            b bVar11 = new b("SFIXED32", 14, cVar2, 5);
            f11082q = bVar11;
            b bVar12 = new b("SFIXED64", 15, cVar, 1);
            f11083r = bVar12;
            b bVar13 = new b("SINT32", 16, cVar2, 0);
            f11084s = bVar13;
            b bVar14 = new b("SINT64", 17, cVar, 0);
            f11085t = bVar14;
            f11086u = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, aVar, c14009b, cVar4, dVar, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f11086u.clone();
        }

        /* JADX INFO: renamed from: a */
        public c m14539a() {
            return this.f11087a;
        }

        public b(String str, int i10, c cVar, int i11) {
            super(str, i10);
            this.f11087a = cVar;
            this.f11088b = i11;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.s1$c */
    public enum c {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(0.0d)),
        BOOLEAN(Boolean.FALSE),
        STRING(BuildConfig.FLAVOR),
        BYTE_STRING(AbstractC2785h.f10925b),
        ENUM(null),
        MESSAGE(null);


        /* JADX INFO: renamed from: a */
        public final Object f11099a;

        c(Object obj) {
            this.f11099a = obj;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m14536a(int i10) {
        return i10 >>> 3;
    }

    /* JADX INFO: renamed from: b */
    public static int m14537b(int i10) {
        return i10 & 7;
    }

    /* JADX INFO: renamed from: c */
    public static int m14538c(int i10, int i11) {
        return (i10 << 3) | i11;
    }
}
