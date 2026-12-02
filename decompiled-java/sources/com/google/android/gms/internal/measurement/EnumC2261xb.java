package com.google.android.gms.internal.measurement;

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
/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.xb */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2261xb {

    /* JADX INFO: renamed from: b */
    public static final EnumC2261xb f9003b;

    /* JADX INFO: renamed from: c */
    public static final EnumC2261xb f9004c;

    /* JADX INFO: renamed from: d */
    public static final EnumC2261xb f9005d;

    /* JADX INFO: renamed from: e */
    public static final EnumC2261xb f9006e;

    /* JADX INFO: renamed from: f */
    public static final EnumC2261xb f9007f;

    /* JADX INFO: renamed from: g */
    public static final EnumC2261xb f9008g;

    /* JADX INFO: renamed from: h */
    public static final EnumC2261xb f9009h;

    /* JADX INFO: renamed from: i */
    public static final EnumC2261xb f9010i;

    /* JADX INFO: renamed from: j */
    public static final EnumC2261xb f9011j;

    /* JADX INFO: renamed from: k */
    public static final EnumC2261xb f9012k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ EnumC2261xb[] f9013l;

    /* JADX INFO: renamed from: a */
    public final Class f9014a;

    static {
        EnumC2261xb enumC2261xb = new EnumC2261xb("VOID", 0, Void.class, Void.class, null);
        f9003b = enumC2261xb;
        Class cls = Integer.TYPE;
        EnumC2261xb enumC2261xb2 = new EnumC2261xb("INT", 1, cls, Integer.class, 0);
        f9004c = enumC2261xb2;
        EnumC2261xb enumC2261xb3 = new EnumC2261xb("LONG", 2, Long.TYPE, Long.class, 0L);
        f9005d = enumC2261xb3;
        EnumC2261xb enumC2261xb4 = new EnumC2261xb("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f9006e = enumC2261xb4;
        EnumC2261xb enumC2261xb5 = new EnumC2261xb("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f9007f = enumC2261xb5;
        EnumC2261xb enumC2261xb6 = new EnumC2261xb("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f9008g = enumC2261xb6;
        EnumC2261xb enumC2261xb7 = new EnumC2261xb("STRING", 6, String.class, String.class, BuildConfig.FLAVOR);
        f9009h = enumC2261xb7;
        EnumC2261xb enumC2261xb8 = new EnumC2261xb("BYTE_STRING", 7, AbstractC2043la.class, AbstractC2043la.class, AbstractC2043la.f8558b);
        f9010i = enumC2261xb8;
        EnumC2261xb enumC2261xb9 = new EnumC2261xb("ENUM", 8, cls, Integer.class, null);
        f9011j = enumC2261xb9;
        EnumC2261xb enumC2261xb10 = new EnumC2261xb("MESSAGE", 9, Object.class, Object.class, null);
        f9012k = enumC2261xb10;
        f9013l = new EnumC2261xb[]{enumC2261xb, enumC2261xb2, enumC2261xb3, enumC2261xb4, enumC2261xb5, enumC2261xb6, enumC2261xb7, enumC2261xb8, enumC2261xb9, enumC2261xb10};
    }

    public EnumC2261xb(String str, int i10, Class cls, Class cls2, Object obj) {
        super(str, i10);
        this.f9014a = cls2;
    }

    public static EnumC2261xb[] values() {
        return (EnumC2261xb[]) f9013l.clone();
    }

    /* JADX INFO: renamed from: a */
    public final Class m11431a() {
        return this.f9014a;
    }
}
