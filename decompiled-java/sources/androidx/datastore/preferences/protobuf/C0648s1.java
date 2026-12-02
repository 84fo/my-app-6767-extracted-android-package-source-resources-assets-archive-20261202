package androidx.datastore.preferences.protobuf;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0648s1 {

    /* JADX INFO: renamed from: a */
    public static final int f2685a = m3299c(1, 3);

    /* JADX INFO: renamed from: b */
    public static final int f2686b = m3299c(1, 4);

    /* JADX INFO: renamed from: c */
    public static final int f2687c = m3299c(2, 0);

    /* JADX INFO: renamed from: d */
    public static final int f2688d = m3299c(3, 2);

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
    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s1$b */
    public static class b {

        /* JADX INFO: renamed from: c */
        public static final b f2689c;

        /* JADX INFO: renamed from: d */
        public static final b f2690d;

        /* JADX INFO: renamed from: e */
        public static final b f2691e;

        /* JADX INFO: renamed from: f */
        public static final b f2692f;

        /* JADX INFO: renamed from: g */
        public static final b f2693g;

        /* JADX INFO: renamed from: h */
        public static final b f2694h;

        /* JADX INFO: renamed from: i */
        public static final b f2695i;

        /* JADX INFO: renamed from: j */
        public static final b f2696j;

        /* JADX INFO: renamed from: k */
        public static final b f2697k;

        /* JADX INFO: renamed from: l */
        public static final b f2698l;

        /* JADX INFO: renamed from: m */
        public static final b f2699m;

        /* JADX INFO: renamed from: n */
        public static final b f2700n;

        /* JADX INFO: renamed from: o */
        public static final b f2701o;

        /* JADX INFO: renamed from: p */
        public static final b f2702p;

        /* JADX INFO: renamed from: q */
        public static final b f2703q;

        /* JADX INFO: renamed from: r */
        public static final b f2704r;

        /* JADX INFO: renamed from: s */
        public static final b f2705s;

        /* JADX INFO: renamed from: t */
        public static final b f2706t;

        /* JADX INFO: renamed from: u */
        public static final /* synthetic */ b[] f2707u;

        /* JADX INFO: renamed from: a */
        public final c f2708a;

        /* JADX INFO: renamed from: b */
        public final int f2709b;

        /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s1$b$a */
        public final enum a extends b {
            public a(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }
        }

        /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s1$b$b, reason: collision with other inner class name */
        public final enum C13979b extends b {
            public C13979b(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }
        }

        /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s1$b$c */
        public final enum c extends b {
            public c(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }
        }

        /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s1$b$d */
        public final enum d extends b {
            public d(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }
        }

        static {
            b bVar = new b("DOUBLE", 0, c.DOUBLE, 1);
            f2689c = bVar;
            b bVar2 = new b("FLOAT", 1, c.FLOAT, 5);
            f2690d = bVar2;
            c cVar = c.LONG;
            b bVar3 = new b("INT64", 2, cVar, 0);
            f2691e = bVar3;
            b bVar4 = new b("UINT64", 3, cVar, 0);
            f2692f = bVar4;
            c cVar2 = c.INT;
            b bVar5 = new b("INT32", 4, cVar2, 0);
            f2693g = bVar5;
            b bVar6 = new b("FIXED64", 5, cVar, 1);
            f2694h = bVar6;
            b bVar7 = new b("FIXED32", 6, cVar2, 5);
            f2695i = bVar7;
            b bVar8 = new b("BOOL", 7, c.BOOLEAN, 0);
            f2696j = bVar8;
            a aVar = new a("STRING", 8, c.STRING, 2);
            f2697k = aVar;
            c cVar3 = c.MESSAGE;
            C13979b c13979b = new C13979b("GROUP", 9, cVar3, 3);
            f2698l = c13979b;
            c cVar4 = new c("MESSAGE", 10, cVar3, 2);
            f2699m = cVar4;
            d dVar = new d("BYTES", 11, c.BYTE_STRING, 2);
            f2700n = dVar;
            b bVar9 = new b("UINT32", 12, cVar2, 0);
            f2701o = bVar9;
            b bVar10 = new b("ENUM", 13, c.ENUM, 0);
            f2702p = bVar10;
            b bVar11 = new b("SFIXED32", 14, cVar2, 5);
            f2703q = bVar11;
            b bVar12 = new b("SFIXED64", 15, cVar, 1);
            f2704r = bVar12;
            b bVar13 = new b("SINT32", 16, cVar2, 0);
            f2705s = bVar13;
            b bVar14 = new b("SINT64", 17, cVar, 0);
            f2706t = bVar14;
            f2707u = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, aVar, c13979b, cVar4, dVar, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f2707u.clone();
        }

        /* JADX INFO: renamed from: a */
        public c m3300a() {
            return this.f2708a;
        }

        /* JADX INFO: renamed from: b */
        public int m3301b() {
            return this.f2709b;
        }

        public b(String str, int i10, c cVar, int i11) {
            super(str, i10);
            this.f2708a = cVar;
            this.f2709b = i11;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s1$c */
    public enum c {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(0.0d)),
        BOOLEAN(Boolean.FALSE),
        STRING(BuildConfig.FLAVOR),
        BYTE_STRING(AbstractC0610g.f2541b),
        ENUM(null),
        MESSAGE(null);


        /* JADX INFO: renamed from: a */
        public final Object f2720a;

        c(Object obj) {
            this.f2720a = obj;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m3297a(int i10) {
        return i10 >>> 3;
    }

    /* JADX INFO: renamed from: b */
    public static int m3298b(int i10) {
        return i10 & 7;
    }

    /* JADX INFO: renamed from: c */
    public static int m3299c(int i10, int i11) {
        return (i10 << 3) | i11;
    }
}
