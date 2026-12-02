package com.google.crypto.tink.shaded.protobuf;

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
/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC2771c0 {

    /* JADX INFO: renamed from: d */
    public static final EnumC2771c0 f10880d;

    /* JADX INFO: renamed from: e */
    public static final EnumC2771c0 f10881e;

    /* JADX INFO: renamed from: f */
    public static final EnumC2771c0 f10882f;

    /* JADX INFO: renamed from: g */
    public static final EnumC2771c0 f10883g;

    /* JADX INFO: renamed from: h */
    public static final EnumC2771c0 f10884h;

    /* JADX INFO: renamed from: i */
    public static final EnumC2771c0 f10885i;

    /* JADX INFO: renamed from: j */
    public static final EnumC2771c0 f10886j;

    /* JADX INFO: renamed from: k */
    public static final EnumC2771c0 f10887k;

    /* JADX INFO: renamed from: l */
    public static final EnumC2771c0 f10888l;

    /* JADX INFO: renamed from: m */
    public static final EnumC2771c0 f10889m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ EnumC2771c0[] f10890n;

    /* JADX INFO: renamed from: a */
    public final Class<?> f10891a;

    /* JADX INFO: renamed from: b */
    public final Class<?> f10892b;

    /* JADX INFO: renamed from: c */
    public final Object f10893c;

    static {
        EnumC2771c0 enumC2771c0 = new EnumC2771c0("VOID", 0, Void.class, Void.class, null);
        f10880d = enumC2771c0;
        Class cls = Integer.TYPE;
        EnumC2771c0 enumC2771c1 = new EnumC2771c0("INT", 1, cls, Integer.class, 0);
        f10881e = enumC2771c1;
        EnumC2771c0 enumC2771c2 = new EnumC2771c0("LONG", 2, Long.TYPE, Long.class, 0L);
        f10882f = enumC2771c2;
        EnumC2771c0 enumC2771c3 = new EnumC2771c0("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f10883g = enumC2771c3;
        EnumC2771c0 enumC2771c4 = new EnumC2771c0("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f10884h = enumC2771c4;
        EnumC2771c0 enumC2771c5 = new EnumC2771c0("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f10885i = enumC2771c5;
        EnumC2771c0 enumC2771c6 = new EnumC2771c0("STRING", 6, String.class, String.class, BuildConfig.FLAVOR);
        f10886j = enumC2771c6;
        EnumC2771c0 enumC2771c7 = new EnumC2771c0("BYTE_STRING", 7, AbstractC2785h.class, AbstractC2785h.class, AbstractC2785h.f10925b);
        f10887k = enumC2771c7;
        EnumC2771c0 enumC2771c8 = new EnumC2771c0("ENUM", 8, cls, Integer.class, null);
        f10888l = enumC2771c8;
        EnumC2771c0 enumC2771c9 = new EnumC2771c0("MESSAGE", 9, Object.class, Object.class, null);
        f10889m = enumC2771c9;
        f10890n = new EnumC2771c0[]{enumC2771c0, enumC2771c1, enumC2771c2, enumC2771c3, enumC2771c4, enumC2771c5, enumC2771c6, enumC2771c7, enumC2771c8, enumC2771c9};
    }

    public EnumC2771c0(String str, int i10, Class cls, Class cls2, Object obj) {
        super(str, i10);
        this.f10891a = cls;
        this.f10892b = cls2;
        this.f10893c = obj;
    }

    public static EnumC2771c0 valueOf(String str) {
        return (EnumC2771c0) Enum.valueOf(EnumC2771c0.class, str);
    }

    public static EnumC2771c0[] values() {
        return (EnumC2771c0[]) f10890n.clone();
    }

    /* JADX INFO: renamed from: a */
    public Class<?> m13768a() {
        return this.f10892b;
    }
}
