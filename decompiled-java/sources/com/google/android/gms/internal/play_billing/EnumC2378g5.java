package com.google.android.gms.internal.play_billing;

import com.github.luben.zstd.BuildConfig;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'c' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.g5 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2378g5 {

    /* JADX INFO: renamed from: b */
    public static final EnumC2378g5 f9154b;

    /* JADX INFO: renamed from: c */
    public static final EnumC2378g5 f9155c;

    /* JADX INFO: renamed from: d */
    public static final EnumC2378g5 f9156d;

    /* JADX INFO: renamed from: e */
    public static final EnumC2378g5 f9157e;

    /* JADX INFO: renamed from: f */
    public static final EnumC2378g5 f9158f;

    /* JADX INFO: renamed from: g */
    public static final EnumC2378g5 f9159g;

    /* JADX INFO: renamed from: h */
    public static final EnumC2378g5 f9160h;

    /* JADX INFO: renamed from: i */
    public static final EnumC2378g5 f9161i;

    /* JADX INFO: renamed from: j */
    public static final EnumC2378g5 f9162j;

    /* JADX INFO: renamed from: k */
    public static final EnumC2378g5 f9163k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ EnumC2378g5[] f9164l;

    /* JADX INFO: renamed from: a */
    public final Class f9165a;

    static {
        EnumC2378g5 enumC2378g5 = new EnumC2378g5("VOID", 0, Void.class, Void.class, null);
        f9154b = enumC2378g5;
        Class cls = Integer.TYPE;
        EnumC2378g5 enumC2378g6 = new EnumC2378g5("INT", 1, cls, Integer.class, 0);
        f9155c = enumC2378g6;
        EnumC2378g5 enumC2378g7 = new EnumC2378g5("LONG", 2, Long.TYPE, Long.class, 0L);
        f9156d = enumC2378g7;
        EnumC2378g5 enumC2378g8 = new EnumC2378g5("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f9157e = enumC2378g8;
        EnumC2378g5 enumC2378g9 = new EnumC2378g5("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f9158f = enumC2378g9;
        EnumC2378g5 enumC2378g10 = new EnumC2378g5("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f9159g = enumC2378g10;
        EnumC2378g5 enumC2378g11 = new EnumC2378g5("STRING", 6, String.class, String.class, BuildConfig.FLAVOR);
        f9160h = enumC2378g11;
        EnumC2378g5 enumC2378g12 = new EnumC2378g5("BYTE_STRING", 7, AbstractC2508s3.class, AbstractC2508s3.class, AbstractC2508s3.f9397b);
        f9161i = enumC2378g12;
        EnumC2378g5 enumC2378g13 = new EnumC2378g5("ENUM", 8, cls, Integer.class, null);
        f9162j = enumC2378g13;
        EnumC2378g5 enumC2378g14 = new EnumC2378g5("MESSAGE", 9, Object.class, Object.class, null);
        f9163k = enumC2378g14;
        f9164l = new EnumC2378g5[]{enumC2378g5, enumC2378g6, enumC2378g7, enumC2378g8, enumC2378g9, enumC2378g10, enumC2378g11, enumC2378g12, enumC2378g13, enumC2378g14};
    }

    public EnumC2378g5(String str, int i10, Class cls, Class cls2, Object obj) {
        super(str, i10);
        this.f9165a = cls2;
    }

    public static EnumC2378g5[] values() {
        return (EnumC2378g5[]) f9164l.clone();
    }

    /* JADX INFO: renamed from: a */
    public final Class m11816a() {
        return this.f9165a;
    }
}
