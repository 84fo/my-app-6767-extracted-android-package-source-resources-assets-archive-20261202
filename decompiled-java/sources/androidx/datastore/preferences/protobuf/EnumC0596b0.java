package androidx.datastore.preferences.protobuf;

import com.github.luben.zstd.BuildConfig;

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
/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0596b0 {

    /* JADX INFO: renamed from: d */
    public static final EnumC0596b0 f2501d;

    /* JADX INFO: renamed from: e */
    public static final EnumC0596b0 f2502e;

    /* JADX INFO: renamed from: f */
    public static final EnumC0596b0 f2503f;

    /* JADX INFO: renamed from: g */
    public static final EnumC0596b0 f2504g;

    /* JADX INFO: renamed from: h */
    public static final EnumC0596b0 f2505h;

    /* JADX INFO: renamed from: i */
    public static final EnumC0596b0 f2506i;

    /* JADX INFO: renamed from: j */
    public static final EnumC0596b0 f2507j;

    /* JADX INFO: renamed from: k */
    public static final EnumC0596b0 f2508k;

    /* JADX INFO: renamed from: l */
    public static final EnumC0596b0 f2509l;

    /* JADX INFO: renamed from: m */
    public static final EnumC0596b0 f2510m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ EnumC0596b0[] f2511n;

    /* JADX INFO: renamed from: a */
    public final Class<?> f2512a;

    /* JADX INFO: renamed from: b */
    public final Class<?> f2513b;

    /* JADX INFO: renamed from: c */
    public final Object f2514c;

    static {
        EnumC0596b0 enumC0596b0 = new EnumC0596b0("VOID", 0, Void.class, Void.class, null);
        f2501d = enumC0596b0;
        Class cls = Integer.TYPE;
        EnumC0596b0 enumC0596b1 = new EnumC0596b0("INT", 1, cls, Integer.class, 0);
        f2502e = enumC0596b1;
        EnumC0596b0 enumC0596b2 = new EnumC0596b0("LONG", 2, Long.TYPE, Long.class, 0L);
        f2503f = enumC0596b2;
        EnumC0596b0 enumC0596b3 = new EnumC0596b0("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f2504g = enumC0596b3;
        EnumC0596b0 enumC0596b4 = new EnumC0596b0("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f2505h = enumC0596b4;
        EnumC0596b0 enumC0596b5 = new EnumC0596b0("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f2506i = enumC0596b5;
        EnumC0596b0 enumC0596b6 = new EnumC0596b0("STRING", 6, String.class, String.class, BuildConfig.FLAVOR);
        f2507j = enumC0596b6;
        EnumC0596b0 enumC0596b7 = new EnumC0596b0("BYTE_STRING", 7, AbstractC0610g.class, AbstractC0610g.class, AbstractC0610g.f2541b);
        f2508k = enumC0596b7;
        EnumC0596b0 enumC0596b8 = new EnumC0596b0("ENUM", 8, cls, Integer.class, null);
        f2509l = enumC0596b8;
        EnumC0596b0 enumC0596b9 = new EnumC0596b0("MESSAGE", 9, Object.class, Object.class, null);
        f2510m = enumC0596b9;
        f2511n = new EnumC0596b0[]{enumC0596b0, enumC0596b1, enumC0596b2, enumC0596b3, enumC0596b4, enumC0596b5, enumC0596b6, enumC0596b7, enumC0596b8, enumC0596b9};
    }

    public EnumC0596b0(String str, int i10, Class cls, Class cls2, Object obj) {
        super(str, i10);
        this.f2512a = cls;
        this.f2513b = cls2;
        this.f2514c = obj;
    }

    public static EnumC0596b0 valueOf(String str) {
        return (EnumC0596b0) Enum.valueOf(EnumC0596b0.class, str);
    }

    public static EnumC0596b0[] values() {
        return (EnumC0596b0[]) f2511n.clone();
    }

    /* JADX INFO: renamed from: a */
    public Class<?> m2596a() {
        return this.f2513b;
    }
}
