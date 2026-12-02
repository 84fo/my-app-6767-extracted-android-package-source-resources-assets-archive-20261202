package com.google.crypto.tink.shaded.protobuf;

import backtraceio.library.services.BacktraceMetrics;
import com.appsflyer.share.attribution.RequestError;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.v0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2827v0<T> implements InterfaceC2784g1<T> {

    /* JADX INFO: renamed from: r */
    public static final int[] f11177r = new int[0];

    /* JADX INFO: renamed from: s */
    public static final Unsafe f11178s = C2814q1.m14426D();

    /* JADX INFO: renamed from: a */
    public final int[] f11179a;

    /* JADX INFO: renamed from: b */
    public final Object[] f11180b;

    /* JADX INFO: renamed from: c */
    public final int f11181c;

    /* JADX INFO: renamed from: d */
    public final int f11182d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC2819s0 f11183e;

    /* JADX INFO: renamed from: f */
    public final boolean f11184f;

    /* JADX INFO: renamed from: g */
    public final boolean f11185g;

    /* JADX INFO: renamed from: h */
    public final EnumC2769b1 f11186h;

    /* JADX INFO: renamed from: i */
    public final boolean f11187i;

    /* JADX INFO: renamed from: j */
    public final int[] f11188j;

    /* JADX INFO: renamed from: k */
    public final int f11189k;

    /* JADX INFO: renamed from: l */
    public final int f11190l;

    /* JADX INFO: renamed from: m */
    public final InterfaceC2831x0 f11191m;

    /* JADX INFO: renamed from: n */
    public final InterfaceC2783g0 f11192n;

    /* JADX INFO: renamed from: o */
    public final AbstractC2805n1<?, ?> f11193o;

    /* JADX INFO: renamed from: p */
    public final AbstractC2812q<?> f11194p;

    /* JADX INFO: renamed from: q */
    public final InterfaceC2804n0 f11195q;

    public C2827v0(int[] iArr, Object[] objArr, int i10, int i11, InterfaceC2819s0 interfaceC2819s0, EnumC2769b1 enumC2769b1, boolean z10, int[] iArr2, int i12, int i13, InterfaceC2831x0 interfaceC2831x0, InterfaceC2783g0 interfaceC2783g0, AbstractC2805n1<?, ?> abstractC2805n1, AbstractC2812q<?> abstractC2812q, InterfaceC2804n0 interfaceC2804n0) {
        this.f11179a = iArr;
        this.f11180b = objArr;
        this.f11181c = i10;
        this.f11182d = i11;
        this.f11185g = interfaceC2819s0 instanceof AbstractC2832y;
        this.f11186h = enumC2769b1;
        this.f11184f = abstractC2812q != null && abstractC2812q.mo14417e(interfaceC2819s0);
        this.f11187i = z10;
        this.f11188j = iArr2;
        this.f11189k = i12;
        this.f11190l = i13;
        this.f11191m = interfaceC2831x0;
        this.f11192n = interfaceC2783g0;
        this.f11193o = abstractC2805n1;
        this.f11194p = abstractC2812q;
        this.f11183e = interfaceC2819s0;
        this.f11195q = interfaceC2804n0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: C */
    public static boolean m14577C(Object obj, int i10, InterfaceC2784g1 interfaceC2784g1) {
        return interfaceC2784g1.mo13899c(C2814q1.m14425C(obj, m14585W(i10)));
    }

    /* JADX INFO: renamed from: D */
    public static boolean m14578D(int i10) {
        return (i10 & Integer.MIN_VALUE) != 0;
    }

    /* JADX INFO: renamed from: G */
    public static boolean m14579G(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC2832y) {
            return ((AbstractC2832y) obj).m14681H();
        }
        return true;
    }

    /* JADX INFO: renamed from: J */
    public static boolean m14580J(int i10) {
        return (i10 & 268435456) != 0;
    }

    /* JADX INFO: renamed from: K */
    public static <T> long m14581K(T t8, long j10) {
        return C2814q1.m14423A(t8, j10);
    }

    /* JADX INFO: renamed from: S */
    public static <T> C2827v0<T> m14582S(Class<T> cls, InterfaceC2813q0 interfaceC2813q0, InterfaceC2831x0 interfaceC2831x0, InterfaceC2783g0 interfaceC2783g0, AbstractC2805n1<?, ?> abstractC2805n1, AbstractC2812q<?> abstractC2812q, InterfaceC2804n0 interfaceC2804n0) {
        return interfaceC2813q0 instanceof C2778e1 ? m14584U((C2778e1) interfaceC2813q0, interfaceC2831x0, interfaceC2783g0, abstractC2805n1, abstractC2812q, interfaceC2804n0) : m14583T((C2796k1) interfaceC2813q0, interfaceC2831x0, interfaceC2783g0, abstractC2805n1, abstractC2812q, interfaceC2804n0);
    }

    /* JADX INFO: renamed from: T */
    public static <T> C2827v0<T> m14583T(C2796k1 c2796k1, InterfaceC2831x0 interfaceC2831x0, InterfaceC2783g0 interfaceC2783g0, AbstractC2805n1<?, ?> abstractC2805n1, AbstractC2812q<?> abstractC2812q, InterfaceC2804n0 interfaceC2804n0) {
        C2821t[] c2821tArrM14236e = c2796k1.m14236e();
        if (c2821tArrM14236e.length != 0) {
            C2821t c2821t = c2821tArrM14236e[0];
            throw null;
        }
        int length = c2821tArrM14236e.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        if (c2821tArrM14236e.length > 0) {
            C2821t c2821t2 = c2821tArrM14236e[0];
            throw null;
        }
        int[] iArrM14235d = c2796k1.m14235d();
        if (iArrM14235d == null) {
            iArrM14235d = f11177r;
        }
        if (c2821tArrM14236e.length > 0) {
            C2821t c2821t3 = c2821tArrM14236e[0];
            throw null;
        }
        int[] iArr2 = f11177r;
        int[] iArr3 = f11177r;
        int[] iArr4 = new int[iArrM14235d.length + iArr2.length + iArr3.length];
        System.arraycopy(iArrM14235d, 0, iArr4, 0, iArrM14235d.length);
        System.arraycopy(iArr2, 0, iArr4, iArrM14235d.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, iArrM14235d.length + iArr2.length, iArr3.length);
        return new C2827v0<>(iArr, objArr, 0, 0, c2796k1.mo13833b(), c2796k1.mo13834c(), true, iArr4, iArrM14235d.length, iArrM14235d.length + iArr2.length, interfaceC2831x0, interfaceC2783g0, abstractC2805n1, abstractC2812q, interfaceC2804n0);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0251  */
    /* JADX WARN: Code duplicated, block: B:122:0x0254  */
    /* JADX WARN: Code duplicated, block: B:125:0x026b  */
    /* JADX WARN: Code duplicated, block: B:126:0x026e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0326  */
    /* JADX WARN: Code duplicated, block: B:180:0x0375  */
    /* JADX WARN: Code duplicated, block: B:183:0x0383  */
    /* JADX INFO: renamed from: U */
    public static <T> C2827v0<T> m14584U(C2778e1 c2778e1, InterfaceC2831x0 interfaceC2831x0, InterfaceC2783g0 interfaceC2783g0, AbstractC2805n1<?, ?> abstractC2805n1, AbstractC2812q<?> abstractC2812q, InterfaceC2804n0 interfaceC2804n0) {
        int i10;
        int iCharAt;
        int i11;
        int i12;
        int i13;
        int i14;
        int[] iArr;
        int i15;
        int i16;
        int i17;
        char cCharAt;
        int i18;
        char cCharAt2;
        int i19;
        char cCharAt3;
        int i20;
        char cCharAt4;
        int i21;
        char cCharAt5;
        int i22;
        char cCharAt6;
        int i23;
        char cCharAt7;
        int i24;
        char cCharAt8;
        int i25;
        int i26;
        int i27;
        int i28;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i29;
        int i30;
        int iObjectFieldOffset3;
        int i31;
        Field fieldM14593n0;
        char cCharAt9;
        int i32;
        int i33;
        int i34;
        Object obj;
        Field fieldM14593n1;
        int i35;
        Object obj2;
        Field fieldM14593n2;
        int i36;
        char cCharAt10;
        int i37;
        char cCharAt11;
        int i38;
        char cCharAt12;
        int i39;
        char cCharAt13;
        String strM13836e = c2778e1.m13836e();
        int length = strM13836e.length();
        char c10 = 55296;
        if (strM13836e.charAt(0) >= 55296) {
            int i40 = 1;
            while (true) {
                i10 = i40 + 1;
                if (strM13836e.charAt(i40) < 55296) {
                    break;
                }
                i40 = i10;
            }
        } else {
            i10 = 1;
        }
        int i41 = i10 + 1;
        int iCharAt2 = strM13836e.charAt(i10);
        if (iCharAt2 >= 55296) {
            int i42 = iCharAt2 & 8191;
            int i43 = 13;
            while (true) {
                i39 = i41 + 1;
                cCharAt13 = strM13836e.charAt(i41);
                if (cCharAt13 < 55296) {
                    break;
                }
                i42 |= (cCharAt13 & 8191) << i43;
                i43 += 13;
                i41 = i39;
            }
            iCharAt2 = i42 | (cCharAt13 << i43);
            i41 = i39;
        }
        if (iCharAt2 == 0) {
            i13 = 0;
            iCharAt = 0;
            i12 = 0;
            i16 = 0;
            i11 = 0;
            i15 = 0;
            iArr = f11177r;
            i14 = 0;
        } else {
            int i44 = i41 + 1;
            int iCharAt3 = strM13836e.charAt(i41);
            if (iCharAt3 >= 55296) {
                int i45 = iCharAt3 & 8191;
                int i46 = 13;
                while (true) {
                    i24 = i44 + 1;
                    cCharAt8 = strM13836e.charAt(i44);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt8 & 8191) << i46;
                    i46 += 13;
                    i44 = i24;
                }
                iCharAt3 = i45 | (cCharAt8 << i46);
                i44 = i24;
            }
            int i47 = i44 + 1;
            int iCharAt4 = strM13836e.charAt(i44);
            if (iCharAt4 >= 55296) {
                int i48 = iCharAt4 & 8191;
                int i49 = 13;
                while (true) {
                    i23 = i47 + 1;
                    cCharAt7 = strM13836e.charAt(i47);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt7 & 8191) << i49;
                    i49 += 13;
                    i47 = i23;
                }
                iCharAt4 = i48 | (cCharAt7 << i49);
                i47 = i23;
            }
            int i50 = i47 + 1;
            int iCharAt5 = strM13836e.charAt(i47);
            if (iCharAt5 >= 55296) {
                int i51 = iCharAt5 & 8191;
                int i52 = 13;
                while (true) {
                    i22 = i50 + 1;
                    cCharAt6 = strM13836e.charAt(i50);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt6 & 8191) << i52;
                    i52 += 13;
                    i50 = i22;
                }
                iCharAt5 = i51 | (cCharAt6 << i52);
                i50 = i22;
            }
            int i53 = i50 + 1;
            int iCharAt6 = strM13836e.charAt(i50);
            if (iCharAt6 >= 55296) {
                int i54 = iCharAt6 & 8191;
                int i55 = 13;
                while (true) {
                    i21 = i53 + 1;
                    cCharAt5 = strM13836e.charAt(i53);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt5 & 8191) << i55;
                    i55 += 13;
                    i53 = i21;
                }
                iCharAt6 = i54 | (cCharAt5 << i55);
                i53 = i21;
            }
            int i56 = i53 + 1;
            iCharAt = strM13836e.charAt(i53);
            if (iCharAt >= 55296) {
                int i57 = iCharAt & 8191;
                int i58 = 13;
                while (true) {
                    i20 = i56 + 1;
                    cCharAt4 = strM13836e.charAt(i56);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i57 |= (cCharAt4 & 8191) << i58;
                    i58 += 13;
                    i56 = i20;
                }
                iCharAt = i57 | (cCharAt4 << i58);
                i56 = i20;
            }
            int i59 = i56 + 1;
            int iCharAt7 = strM13836e.charAt(i56);
            if (iCharAt7 >= 55296) {
                int i60 = iCharAt7 & 8191;
                int i61 = 13;
                while (true) {
                    i19 = i59 + 1;
                    cCharAt3 = strM13836e.charAt(i59);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i60 |= (cCharAt3 & 8191) << i61;
                    i61 += 13;
                    i59 = i19;
                }
                iCharAt7 = i60 | (cCharAt3 << i61);
                i59 = i19;
            }
            int i62 = i59 + 1;
            int iCharAt8 = strM13836e.charAt(i59);
            if (iCharAt8 >= 55296) {
                int i63 = iCharAt8 & 8191;
                int i64 = 13;
                while (true) {
                    i18 = i62 + 1;
                    cCharAt2 = strM13836e.charAt(i62);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i63 |= (cCharAt2 & 8191) << i64;
                    i64 += 13;
                    i62 = i18;
                }
                iCharAt8 = i63 | (cCharAt2 << i64);
                i62 = i18;
            }
            int i65 = i62 + 1;
            int iCharAt9 = strM13836e.charAt(i62);
            if (iCharAt9 >= 55296) {
                int i66 = iCharAt9 & 8191;
                int i67 = 13;
                while (true) {
                    i17 = i65 + 1;
                    cCharAt = strM13836e.charAt(i65);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i66 |= (cCharAt & 8191) << i67;
                    i67 += 13;
                    i65 = i17;
                }
                iCharAt9 = i66 | (cCharAt << i67);
                i65 = i17;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            i11 = (iCharAt3 * 2) + iCharAt4;
            int i68 = iCharAt7;
            i12 = iCharAt5;
            i13 = i68;
            i14 = iCharAt3;
            iArr = iArr2;
            i15 = iCharAt9;
            i41 = i65;
            i16 = iCharAt6;
        }
        Unsafe unsafe = f11178s;
        Object[] objArrM13835d = c2778e1.m13835d();
        Class<?> cls = c2778e1.mo13833b().getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[iCharAt * 2];
        int i69 = i15 + i13;
        int i70 = i69;
        int i71 = i15;
        int i72 = 0;
        int i73 = 0;
        while (i41 < length) {
            int i74 = i41 + 1;
            int iCharAt10 = strM13836e.charAt(i41);
            if (iCharAt10 >= c10) {
                int i75 = iCharAt10 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i38 = i76 + 1;
                    cCharAt12 = strM13836e.charAt(i76);
                    if (cCharAt12 < c10) {
                        break;
                    }
                    i75 |= (cCharAt12 & 8191) << i77;
                    i77 += 13;
                    i76 = i38;
                }
                iCharAt10 = i75 | (cCharAt12 << i77);
                i25 = i38;
            } else {
                i25 = i74;
            }
            int i78 = i25 + 1;
            int iCharAt11 = strM13836e.charAt(i25);
            if (iCharAt11 >= c10) {
                int i79 = iCharAt11 & 8191;
                int i80 = i78;
                int i81 = 13;
                while (true) {
                    i37 = i80 + 1;
                    cCharAt11 = strM13836e.charAt(i80);
                    if (cCharAt11 < c10) {
                        break;
                    }
                    i79 |= (cCharAt11 & 8191) << i81;
                    i81 += 13;
                    i80 = i37;
                }
                iCharAt11 = i79 | (cCharAt11 << i81);
                i26 = i37;
            } else {
                i26 = i78;
            }
            int i82 = iCharAt11 & 255;
            int i83 = length;
            if ((iCharAt11 & Barcode.FORMAT_UPC_E) != 0) {
                iArr[i72] = i73;
                i72++;
            }
            int[] iArr4 = iArr3;
            if (i82 >= 51) {
                int i84 = i26 + 1;
                int iCharAt12 = strM13836e.charAt(i26);
                char c11 = 55296;
                if (iCharAt12 >= 55296) {
                    int i85 = iCharAt12 & 8191;
                    int i86 = 13;
                    while (true) {
                        i36 = i84 + 1;
                        cCharAt10 = strM13836e.charAt(i84);
                        if (cCharAt10 < c11) {
                            break;
                        }
                        i85 |= (cCharAt10 & 8191) << i86;
                        i86 += 13;
                        i84 = i36;
                        c11 = 55296;
                    }
                    iCharAt12 = i85 | (cCharAt10 << i86);
                    i84 = i36;
                }
                int i87 = i82 - 51;
                int i88 = i84;
                if (i87 == 9 || i87 == 17) {
                    i33 = i11 + 1;
                    objArr[((i73 / 3) * 2) + 1] = objArrM13835d[i11];
                } else {
                    if (i87 == 12 && (c2778e1.mo13834c().equals(EnumC2769b1.PROTO2) || (iCharAt11 & Barcode.FORMAT_PDF417) != 0)) {
                        i33 = i11 + 1;
                        objArr[((i73 / 3) * 2) + 1] = objArrM13835d[i11];
                    }
                    i34 = iCharAt12 * 2;
                    obj = objArrM13835d[i34];
                    if (obj instanceof Field) {
                        fieldM14593n1 = (Field) obj;
                    } else {
                        fieldM14593n1 = m14593n0(cls, (String) obj);
                        objArrM13835d[i34] = fieldM14593n1;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM14593n1);
                    i35 = i34 + 1;
                    obj2 = objArrM13835d[i35];
                    if (obj2 instanceof Field) {
                        fieldM14593n2 = (Field) obj2;
                    } else {
                        fieldM14593n2 = m14593n0(cls, (String) obj2);
                        objArrM13835d[i35] = fieldM14593n2;
                    }
                    strM13836e = strM13836e;
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM14593n2);
                    i31 = iObjectFieldOffset4;
                    i30 = 0;
                    i27 = iCharAt10;
                    i41 = i88;
                }
                i11 = i33;
                i34 = iCharAt12 * 2;
                obj = objArrM13835d[i34];
                if (obj instanceof Field) {
                    fieldM14593n1 = (Field) obj;
                } else {
                    fieldM14593n1 = m14593n0(cls, (String) obj);
                    objArrM13835d[i34] = fieldM14593n1;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldM14593n1);
                i35 = i34 + 1;
                obj2 = objArrM13835d[i35];
                if (obj2 instanceof Field) {
                    fieldM14593n2 = (Field) obj2;
                } else {
                    fieldM14593n2 = m14593n0(cls, (String) obj2);
                    objArrM13835d[i35] = fieldM14593n2;
                }
                strM13836e = strM13836e;
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM14593n2);
                i31 = iObjectFieldOffset5;
                i30 = 0;
                i27 = iCharAt10;
                i41 = i88;
            } else {
                int i89 = i11 + 1;
                Field fieldM14593n3 = m14593n0(cls, (String) objArrM13835d[i11]);
                if (i82 == 9 || i82 == 17) {
                    i27 = iCharAt10;
                    objArr[((i73 / 3) * 2) + 1] = fieldM14593n3.getType();
                } else {
                    if (i82 == 27 || i82 == 49) {
                        i27 = iCharAt10;
                        i32 = i11 + 2;
                        objArr[((i73 / 3) * 2) + 1] = objArrM13835d[i89];
                    } else if (i82 == 12 || i82 == 30 || i82 == 44) {
                        i27 = iCharAt10;
                        if (c2778e1.mo13834c() == EnumC2769b1.PROTO2 || (iCharAt11 & Barcode.FORMAT_PDF417) != 0) {
                            i32 = i11 + 2;
                            objArr[((i73 / 3) * 2) + 1] = objArrM13835d[i89];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM14593n3);
                        if ((iCharAt11 & Barcode.FORMAT_AZTEC) != 0 || i82 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i29 = i26;
                            i30 = 0;
                        } else {
                            int i90 = i26 + 1;
                            int iCharAt13 = strM13836e.charAt(i26);
                            if (iCharAt13 >= 55296) {
                                int i91 = iCharAt13 & 8191;
                                int i92 = 13;
                                while (true) {
                                    i29 = i90 + 1;
                                    cCharAt9 = strM13836e.charAt(i90);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i91 |= (cCharAt9 & 8191) << i92;
                                    i92 += 13;
                                    i90 = i29;
                                }
                                iCharAt13 = i91 | (cCharAt9 << i92);
                            } else {
                                i29 = i90;
                            }
                            int i93 = (i14 * 2) + (iCharAt13 / 32);
                            Object obj3 = objArrM13835d[i93];
                            if (obj3 instanceof Field) {
                                fieldM14593n0 = (Field) obj3;
                            } else {
                                fieldM14593n0 = m14593n0(cls, (String) obj3);
                                objArrM13835d[i93] = fieldM14593n0;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM14593n0);
                            i30 = iCharAt13 % 32;
                        }
                        int i94 = iObjectFieldOffset2;
                        if (i82 >= 18 && i82 <= 49) {
                            iArr[i70] = iObjectFieldOffset;
                            i70++;
                        }
                        iObjectFieldOffset3 = i94;
                        i31 = iObjectFieldOffset;
                        i11 = i28;
                        i41 = i29;
                    } else {
                        if (i82 == 50) {
                            int i95 = i71 + 1;
                            iArr[i71] = i73;
                            int i96 = (i73 / 3) * 2;
                            int i97 = i11 + 2;
                            objArr[i96] = objArrM13835d[i89];
                            if ((iCharAt11 & Barcode.FORMAT_PDF417) != 0) {
                                i28 = i11 + 3;
                                objArr[i96 + 1] = objArrM13835d[i97];
                                i27 = iCharAt10;
                                i71 = i95;
                            } else {
                                i28 = i97;
                                i71 = i95;
                                i27 = iCharAt10;
                            }
                        } else {
                            i27 = iCharAt10;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM14593n3);
                        if ((iCharAt11 & Barcode.FORMAT_AZTEC) != 0) {
                            iObjectFieldOffset2 = 1048575;
                            i29 = i26;
                            i30 = 0;
                        } else {
                            iObjectFieldOffset2 = 1048575;
                            i29 = i26;
                            i30 = 0;
                        }
                        int i98 = iObjectFieldOffset2;
                        if (i82 >= 18) {
                            iArr[i70] = iObjectFieldOffset;
                            i70++;
                        }
                        iObjectFieldOffset3 = i98;
                        i31 = iObjectFieldOffset;
                        i11 = i28;
                        i41 = i29;
                    }
                    i28 = i32;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM14593n3);
                    if ((iCharAt11 & Barcode.FORMAT_AZTEC) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i29 = i26;
                        i30 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i29 = i26;
                        i30 = 0;
                    }
                    int i99 = iObjectFieldOffset2;
                    if (i82 >= 18) {
                        iArr[i70] = iObjectFieldOffset;
                        i70++;
                    }
                    iObjectFieldOffset3 = i99;
                    i31 = iObjectFieldOffset;
                    i11 = i28;
                    i41 = i29;
                }
                i28 = i89;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM14593n3);
                if ((iCharAt11 & Barcode.FORMAT_AZTEC) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i29 = i26;
                    i30 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i29 = i26;
                    i30 = 0;
                }
                int i910 = iObjectFieldOffset2;
                if (i82 >= 18) {
                    iArr[i70] = iObjectFieldOffset;
                    i70++;
                }
                iObjectFieldOffset3 = i910;
                i31 = iObjectFieldOffset;
                i11 = i28;
                i41 = i29;
            }
            int i100 = i73 + 1;
            iArr4[i73] = i27;
            int i101 = i73 + 2;
            int i102 = iObjectFieldOffset3;
            iArr4[i100] = ((iCharAt11 & Barcode.FORMAT_UPC_A) != 0 ? 536870912 : 0) | ((iCharAt11 & Barcode.FORMAT_QR_CODE) != 0 ? 268435456 : 0) | ((iCharAt11 & Barcode.FORMAT_PDF417) != 0 ? Integer.MIN_VALUE : 0) | (i82 << 20) | i31;
            i73 += 3;
            iArr4[i101] = (i30 << 20) | i102;
            length = i83;
            iArr3 = iArr4;
            strM13836e = strM13836e;
            c10 = 55296;
        }
        return new C2827v0<>(iArr3, objArr, i12, i16, c2778e1.mo13833b(), c2778e1.mo13834c(), false, iArr, i15, i69, interfaceC2831x0, interfaceC2783g0, abstractC2805n1, abstractC2812q, interfaceC2804n0);
    }

    /* JADX INFO: renamed from: W */
    public static long m14585W(int i10) {
        return i10 & 1048575;
    }

    /* JADX INFO: renamed from: X */
    public static <T> boolean m14586X(T t8, long j10) {
        return ((Boolean) C2814q1.m14425C(t8, j10)).booleanValue();
    }

    /* JADX INFO: renamed from: Y */
    public static <T> double m14587Y(T t8, long j10) {
        return ((Double) C2814q1.m14425C(t8, j10)).doubleValue();
    }

    /* JADX INFO: renamed from: Z */
    public static <T> float m14588Z(T t8, long j10) {
        return ((Float) C2814q1.m14425C(t8, j10)).floatValue();
    }

    /* JADX INFO: renamed from: a0 */
    public static <T> int m14589a0(T t8, long j10) {
        return ((Integer) C2814q1.m14425C(t8, j10)).intValue();
    }

    /* JADX INFO: renamed from: b0 */
    public static <T> long m14590b0(T t8, long j10) {
        return ((Long) C2814q1.m14425C(t8, j10)).longValue();
    }

    /* JADX INFO: renamed from: l */
    public static <T> boolean m14591l(T t8, long j10) {
        return C2814q1.m14460r(t8, j10);
    }

    /* JADX INFO: renamed from: m */
    public static void m14592m(Object obj) {
        if (m14579G(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    /* JADX INFO: renamed from: n0 */
    public static Field m14593n0(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    /* JADX INFO: renamed from: o */
    public static <T> double m14594o(T t8, long j10) {
        return C2814q1.m14466x(t8, j10);
    }

    /* JADX INFO: renamed from: s */
    public static <T> float m14595s(T t8, long j10) {
        return C2814q1.m14467y(t8, j10);
    }

    /* JADX INFO: renamed from: t0 */
    public static int m14596t0(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    /* JADX INFO: renamed from: w */
    public static C2808o1 m14597w(Object obj) {
        AbstractC2832y abstractC2832y = (AbstractC2832y) obj;
        C2808o1 c2808o1 = abstractC2832y.unknownFields;
        if (c2808o1 != C2808o1.m14374c()) {
            return c2808o1;
        }
        C2808o1 c2808o1M14378k = C2808o1.m14378k();
        abstractC2832y.unknownFields = c2808o1M14378k;
        return c2808o1M14378k;
    }

    /* JADX INFO: renamed from: y */
    public static <T> int m14598y(T t8, long j10) {
        return C2814q1.m14468z(t8, j10);
    }

    /* JADX INFO: renamed from: z */
    public static boolean m14599z(int i10) {
        return (i10 & 536870912) != 0;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m14600A(T t8, int i10) {
        boolean zEquals;
        int iM14620i0 = m14620i0(i10);
        long j10 = 1048575 & iM14620i0;
        if (j10 != 1048575) {
            return (C2814q1.m14468z(t8, j10) & (1 << (iM14620i0 >>> 20))) != 0;
        }
        int iM14637u0 = m14637u0(i10);
        long jM14585W = m14585W(iM14637u0);
        switch (m14596t0(iM14637u0)) {
            case 0:
                return Double.doubleToRawLongBits(C2814q1.m14466x(t8, jM14585W)) != 0;
            case 1:
                return Float.floatToRawIntBits(C2814q1.m14467y(t8, jM14585W)) != 0;
            case 2:
                return C2814q1.m14423A(t8, jM14585W) != 0;
            case 3:
                return C2814q1.m14423A(t8, jM14585W) != 0;
            case 4:
                return C2814q1.m14468z(t8, jM14585W) != 0;
            case 5:
                return C2814q1.m14423A(t8, jM14585W) != 0;
            case 6:
                return C2814q1.m14468z(t8, jM14585W) != 0;
            case 7:
                return C2814q1.m14460r(t8, jM14585W);
            case 8:
                Object objM14425C = C2814q1.m14425C(t8, jM14585W);
                if (objM14425C instanceof String) {
                    zEquals = ((String) objM14425C).isEmpty();
                } else {
                    if (!(objM14425C instanceof AbstractC2785h)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = AbstractC2785h.f10925b.equals(objM14425C);
                }
                break;
            case 9:
                return C2814q1.m14425C(t8, jM14585W) != null;
            case 10:
                zEquals = AbstractC2785h.f10925b.equals(C2814q1.m14425C(t8, jM14585W));
                break;
            case 11:
                return C2814q1.m14468z(t8, jM14585W) != 0;
            case 12:
                return C2814q1.m14468z(t8, jM14585W) != 0;
            case 13:
                return C2814q1.m14468z(t8, jM14585W) != 0;
            case 14:
                return C2814q1.m14423A(t8, jM14585W) != 0;
            case 15:
                return C2814q1.m14468z(t8, jM14585W) != 0;
            case 16:
                return C2814q1.m14423A(t8, jM14585W) != 0;
            case 17:
                return C2814q1.m14425C(t8, jM14585W) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m14601B(T t8, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return m14600A(t8, i10);
        }
        return (i12 & i13) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: E */
    public final <N> boolean m14602E(Object obj, int i10, int i11) {
        List list = (List) C2814q1.m14425C(obj, m14585W(i10));
        if (list.isEmpty()) {
            return true;
        }
        InterfaceC2784g1 interfaceC2784g1M14638v = m14638v(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (!interfaceC2784g1M14638v.mo13899c(list.get(i12))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m14603F(T t8, int i10, int i11) {
        if (this.f11195q.mo14345e(C2814q1.m14425C(t8, m14585W(i10))).isEmpty()) {
            return true;
        }
        this.f11195q.mo14342b(m14636u(i11));
        throw null;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m14604H(T t8, T t10, int i10) {
        long jM14620i0 = m14620i0(i10) & 1048575;
        return C2814q1.m14468z(t8, jM14620i0) == C2814q1.m14468z(t10, jM14620i0);
    }

    /* JADX INFO: renamed from: I */
    public final boolean m14605I(T t8, int i10, int i11) {
        return C2814q1.m14468z(t8, (long) (m14620i0(i11) & 1048575)) == i10;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 20401. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: L */
    public final <UT, UB, ET extends com.google.crypto.tink.shaded.protobuf.C2824u.b<ET>> void m14606L(com.google.crypto.tink.shaded.protobuf.AbstractC2805n1<UT, UB> r18, com.google.crypto.tink.shaded.protobuf.AbstractC2812q<ET> r19, T r20, com.google.crypto.tink.shaded.protobuf.InterfaceC2781f1 r21, com.google.crypto.tink.shaded.protobuf.C2809p r22) {
        /*
            Method dump skipped, instruction units count: 2040
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C2827v0.m14606L(com.google.crypto.tink.shaded.protobuf.n1, com.google.crypto.tink.shaded.protobuf.q, java.lang.Object, com.google.crypto.tink.shaded.protobuf.f1, com.google.crypto.tink.shaded.protobuf.p):void");
    }

    /* JADX INFO: renamed from: M */
    public final <K, V> void m14607M(Object obj, int i10, Object obj2, C2809p c2809p, InterfaceC2781f1 interfaceC2781f1) {
        long jM14585W = m14585W(m14637u0(i10));
        Object objM14425C = C2814q1.m14425C(obj, jM14585W);
        if (objM14425C == null) {
            objM14425C = this.f11195q.mo14344d(obj2);
            C2814q1.m14440R(obj, jM14585W, objM14425C);
        } else if (this.f11195q.mo14348h(objM14425C)) {
            Object objMo14344d = this.f11195q.mo14344d(obj2);
            this.f11195q.mo14341a(objMo14344d, objM14425C);
            C2814q1.m14440R(obj, jM14585W, objMo14344d);
            objM14425C = objMo14344d;
        }
        Map<?, ?> mapMo14343c = this.f11195q.mo14343c(objM14425C);
        this.f11195q.mo14342b(obj2);
        interfaceC2781f1.mo13862L(mapMo14343c, null, c2809p);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: N */
    public final void m14608N(T t8, T t10, int i10) {
        if (m14600A(t10, i10)) {
            long jM14585W = m14585W(m14637u0(i10));
            Unsafe unsafe = f11178s;
            Object object = unsafe.getObject(t10, jM14585W);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + m14613V(i10) + " is present but null: " + t10);
            }
            InterfaceC2784g1 interfaceC2784g1M14638v = m14638v(i10);
            if (!m14600A(t8, i10)) {
                if (m14579G(object)) {
                    Object objMo13901e = interfaceC2784g1M14638v.mo13901e();
                    interfaceC2784g1M14638v.mo13897a(objMo13901e, object);
                    unsafe.putObject(t8, jM14585W, objMo13901e);
                } else {
                    unsafe.putObject(t8, jM14585W, object);
                }
                m14627o0(t8, i10);
                return;
            }
            Object object2 = unsafe.getObject(t8, jM14585W);
            if (!m14579G(object2)) {
                Object objMo13901e2 = interfaceC2784g1M14638v.mo13901e();
                interfaceC2784g1M14638v.mo13897a(objMo13901e2, object2);
                unsafe.putObject(t8, jM14585W, objMo13901e2);
                object2 = objMo13901e2;
            }
            interfaceC2784g1M14638v.mo13897a(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: O */
    public final void m14609O(T t8, T t10, int i10) {
        int iM14613V = m14613V(i10);
        if (m14605I(t10, iM14613V, i10)) {
            long jM14585W = m14585W(m14637u0(i10));
            Unsafe unsafe = f11178s;
            Object object = unsafe.getObject(t10, jM14585W);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + m14613V(i10) + " is present but null: " + t10);
            }
            InterfaceC2784g1 interfaceC2784g1M14638v = m14638v(i10);
            if (!m14605I(t8, iM14613V, i10)) {
                if (m14579G(object)) {
                    Object objMo13901e = interfaceC2784g1M14638v.mo13901e();
                    interfaceC2784g1M14638v.mo13897a(objMo13901e, object);
                    unsafe.putObject(t8, jM14585W, objMo13901e);
                } else {
                    unsafe.putObject(t8, jM14585W, object);
                }
                m14629p0(t8, iM14613V, i10);
                return;
            }
            Object object2 = unsafe.getObject(t8, jM14585W);
            if (!m14579G(object2)) {
                Object objMo13901e2 = interfaceC2784g1M14638v.mo13901e();
                interfaceC2784g1M14638v.mo13897a(objMo13901e2, object2);
                unsafe.putObject(t8, jM14585W, objMo13901e2);
                object2 = objMo13901e2;
            }
            interfaceC2784g1M14638v.mo13897a(object2, object);
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m14610P(T t8, T t10, int i10) {
        int iM14637u0 = m14637u0(i10);
        long jM14585W = m14585W(iM14637u0);
        int iM14613V = m14613V(i10);
        switch (m14596t0(iM14637u0)) {
            case 0:
                if (m14600A(t10, i10)) {
                    C2814q1.m14436N(t8, jM14585W, C2814q1.m14466x(t10, jM14585W));
                    m14627o0(t8, i10);
                }
                break;
            case 1:
                if (m14600A(t10, i10)) {
                    C2814q1.m14437O(t8, jM14585W, C2814q1.m14467y(t10, jM14585W));
                    m14627o0(t8, i10);
                }
                break;
            case 2:
                if (m14600A(t10, i10)) {
                    C2814q1.m14439Q(t8, jM14585W, C2814q1.m14423A(t10, jM14585W));
                    m14627o0(t8, i10);
                }
                break;
            case 3:
                if (m14600A(t10, i10)) {
                    C2814q1.m14439Q(t8, jM14585W, C2814q1.m14423A(t10, jM14585W));
                    m14627o0(t8, i10);
                }
                break;
            case 4:
                if (m14600A(t10, i10)) {
                    C2814q1.m14438P(t8, jM14585W, C2814q1.m14468z(t10, jM14585W));
                    m14627o0(t8, i10);
                }
                break;
            case 5:
                if (m14600A(t10, i10)) {
                    C2814q1.m14439Q(t8, jM14585W, C2814q1.m14423A(t10, jM14585W));
                    m14627o0(t8, i10);
                }
                break;
            case 6:
                if (m14600A(t10, i10)) {
                    C2814q1.m14438P(t8, jM14585W, C2814q1.m14468z(t10, jM14585W));
                    m14627o0(t8, i10);
                }
                break;
            case 7:
                if (m14600A(t10, i10)) {
                    C2814q1.m14430H(t8, jM14585W, C2814q1.m14460r(t10, jM14585W));
                    m14627o0(t8, i10);
                }
                break;
            case 8:
                if (m14600A(t10, i10)) {
                    C2814q1.m14440R(t8, jM14585W, C2814q1.m14425C(t10, jM14585W));
                    m14627o0(t8, i10);
                }
                break;
            case 9:
                m14608N(t8, t10, i10);
                break;
            case 10:
                if (m14600A(t10, i10)) {
                    C2814q1.m14440R(t8, jM14585W, C2814q1.m14425C(t10, jM14585W));
                    m14627o0(t8, i10);
                }
                break;
            case 11:
                if (m14600A(t10, i10)) {
                    C2814q1.m14438P(t8, jM14585W, C2814q1.m14468z(t10, jM14585W));
                    m14627o0(t8, i10);
                }
                break;
            case 12:
                if (m14600A(t10, i10)) {
                    C2814q1.m14438P(t8, jM14585W, C2814q1.m14468z(t10, jM14585W));
                    m14627o0(t8, i10);
                }
                break;
            case 13:
                if (m14600A(t10, i10)) {
                    C2814q1.m14438P(t8, jM14585W, C2814q1.m14468z(t10, jM14585W));
                    m14627o0(t8, i10);
                }
                break;
            case 14:
                if (m14600A(t10, i10)) {
                    C2814q1.m14439Q(t8, jM14585W, C2814q1.m14423A(t10, jM14585W));
                    m14627o0(t8, i10);
                }
                break;
            case 15:
                if (m14600A(t10, i10)) {
                    C2814q1.m14438P(t8, jM14585W, C2814q1.m14468z(t10, jM14585W));
                    m14627o0(t8, i10);
                }
                break;
            case 16:
                if (m14600A(t10, i10)) {
                    C2814q1.m14439Q(t8, jM14585W, C2814q1.m14423A(t10, jM14585W));
                    m14627o0(t8, i10);
                }
                break;
            case 17:
                m14608N(t8, t10, i10);
                break;
            case MlKitException.UNSUPPORTED /* 18 */:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
            case 31:
            case Barcode.FORMAT_EAN_13 /* 32 */:
            case 33:
            case 34:
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
            case 36:
            case 37:
            case 38:
            case 39:
            case RequestError.NETWORK_FAILURE /* 40 */:
            case RequestError.NO_DEV_KEY /* 41 */:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.f11192n.mo13895b(t8, t10, jM14585W);
                break;
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                C2790i1.m14012F(this.f11195q, t8, t10, jM14585W);
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (m14605I(t10, iM14613V, i10)) {
                    C2814q1.m14440R(t8, jM14585W, C2814q1.m14425C(t10, jM14585W));
                    m14629p0(t8, iM14613V, i10);
                }
                break;
            case 60:
                m14609O(t8, t10, i10);
                break;
            case 61:
            case 62:
            case 63:
            case Barcode.FORMAT_EAN_8 /* 64 */:
            case 65:
            case 66:
            case 67:
                if (m14605I(t10, iM14613V, i10)) {
                    C2814q1.m14440R(t8, jM14585W, C2814q1.m14425C(t10, jM14585W));
                    m14629p0(t8, iM14613V, i10);
                }
                break;
            case 68:
                m14609O(t8, t10, i10);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Q */
    public final Object m14611Q(T t8, int i10) {
        InterfaceC2784g1 interfaceC2784g1M14638v = m14638v(i10);
        long jM14585W = m14585W(m14637u0(i10));
        if (!m14600A(t8, i10)) {
            return interfaceC2784g1M14638v.mo13901e();
        }
        Object object = f11178s.getObject(t8, jM14585W);
        if (m14579G(object)) {
            return object;
        }
        Object objMo13901e = interfaceC2784g1M14638v.mo13901e();
        if (object != null) {
            interfaceC2784g1M14638v.mo13897a(objMo13901e, object);
        }
        return objMo13901e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: R */
    public final Object m14612R(T t8, int i10, int i11) {
        InterfaceC2784g1 interfaceC2784g1M14638v = m14638v(i11);
        if (!m14605I(t8, i10, i11)) {
            return interfaceC2784g1M14638v.mo13901e();
        }
        Object object = f11178s.getObject(t8, m14585W(m14637u0(i11)));
        if (m14579G(object)) {
            return object;
        }
        Object objMo13901e = interfaceC2784g1M14638v.mo13901e();
        if (object != null) {
            interfaceC2784g1M14638v.mo13897a(objMo13901e, object);
        }
        return objMo13901e;
    }

    /* JADX INFO: renamed from: V */
    public final int m14613V(int i10) {
        return this.f11179a[i10];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2784g1
    /* JADX INFO: renamed from: a */
    public void mo13897a(T t8, T t10) {
        m14592m(t8);
        t10.getClass();
        for (int i10 = 0; i10 < this.f11179a.length; i10 += 3) {
            m14610P(t8, t10, i10);
        }
        C2790i1.m14013G(this.f11193o, t8, t10);
        if (this.f11184f) {
            C2790i1.m14011E(this.f11194p, t8, t10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2784g1
    /* JADX INFO: renamed from: b */
    public void mo13898b(T t8) {
        if (m14579G(t8)) {
            if (t8 instanceof AbstractC2832y) {
                AbstractC2832y abstractC2832y = (AbstractC2832y) t8;
                abstractC2832y.m14690s();
                abstractC2832y.m14689r();
                abstractC2832y.m14683J();
            }
            int length = this.f11179a.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iM14637u0 = m14637u0(i10);
                long jM14585W = m14585W(iM14637u0);
                int iM14596t0 = m14596t0(iM14637u0);
                if (iM14596t0 != 9) {
                    if (iM14596t0 != 60 && iM14596t0 != 68) {
                        switch (iM14596t0) {
                            case 17:
                                if (m14600A(t8, i10)) {
                                    m14638v(i10).mo13898b(f11178s.getObject(t8, jM14585W));
                                }
                                break;
                            case MlKitException.UNSUPPORTED /* 18 */:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
                            case 31:
                            case Barcode.FORMAT_EAN_13 /* 32 */:
                            case 33:
                            case 34:
                            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case RequestError.NETWORK_FAILURE /* 40 */:
                            case RequestError.NO_DEV_KEY /* 41 */:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.f11192n.mo13894a(t8, jM14585W);
                                break;
                            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                                Unsafe unsafe = f11178s;
                                Object object = unsafe.getObject(t8, jM14585W);
                                if (object != null) {
                                    unsafe.putObject(t8, jM14585W, this.f11195q.mo14346f(object));
                                }
                                break;
                        }
                    } else if (m14605I(t8, m14613V(i10), i10)) {
                        m14638v(i10).mo13898b(f11178s.getObject(t8, jM14585W));
                    }
                } else if (m14600A(t8, i10)) {
                    m14638v(i10).mo13898b(f11178s.getObject(t8, jM14585W));
                }
            }
            this.f11193o.mo14358j(t8);
            if (this.f11184f) {
                this.f11194p.mo14418f(t8);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0094 A[SYNTHETIC] */
    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2784g1
    /* JADX INFO: renamed from: c */
    public final boolean mo13899c(T t8) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i13 < this.f11189k) {
            int i15 = this.f11188j[i13];
            int iM14613V = m14613V(i15);
            int iM14637u0 = m14637u0(i15);
            int i16 = this.f11179a[i15 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i12) {
                if (i17 != 1048575) {
                    i14 = f11178s.getInt(t8, i17);
                }
                i11 = i14;
                i10 = i17;
            } else {
                i10 = i12;
                i11 = i14;
            }
            T t10 = t8;
            if (m14580J(iM14637u0) && !m14601B(t10, i15, i10, i11, i18)) {
                return false;
            }
            int iM14596t0 = m14596t0(iM14637u0);
            if (iM14596t0 == 9 || iM14596t0 == 17) {
                if (m14601B(t10, i15, i10, i11, i18) && !m14577C(t10, iM14637u0, m14638v(i15))) {
                    return false;
                }
            } else if (iM14596t0 == 27) {
                if (!m14602E(t10, iM14637u0, i15)) {
                    return false;
                }
            } else if (iM14596t0 == 60 || iM14596t0 == 68) {
                if (m14605I(t10, iM14613V, i15) && !m14577C(t10, iM14637u0, m14638v(i15))) {
                    return false;
                }
            } else if (iM14596t0 != 49) {
                if (iM14596t0 == 50 && !m14603F(t10, iM14637u0, i15)) {
                    return false;
                }
            } else if (!m14602E(t10, iM14637u0, i15)) {
                return false;
            }
            i13++;
            t8 = t10;
            i12 = i10;
            i14 = i11;
        }
        return !this.f11184f || this.f11194p.mo14415c(t8).m14558o();
    }

    /* JADX INFO: renamed from: c0 */
    public final <K, V> int m14614c0(T t8, byte[] bArr, int i10, int i11, int i12, long j10, C2776e.b bVar) {
        Unsafe unsafe = f11178s;
        Object objM14636u = m14636u(i12);
        Object object = unsafe.getObject(t8, j10);
        if (this.f11195q.mo14348h(object)) {
            Object objMo14344d = this.f11195q.mo14344d(objM14636u);
            this.f11195q.mo14341a(objMo14344d, object);
            unsafe.putObject(t8, j10, objMo14344d);
            object = objMo14344d;
        }
        this.f11195q.mo14342b(objM14636u);
        return m14626n(bArr, i10, i11, null, this.f11195q.mo14343c(object), bVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:247:0x0552 A[PHI: r0 r1
      0x0552: PHI (r0v2 com.google.crypto.tink.shaded.protobuf.v0<T>) = 
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v24 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v30 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
     binds: [B:22:0x005b, B:245:0x0548, B:215:0x04ab, B:201:0x0462, B:193:0x043b, B:187:0x0414, B:164:0x032b, B:158:0x030d, B:152:0x02ef, B:146:0x02d1, B:140:0x02b3, B:134:0x0295, B:128:0x0277, B:122:0x0259, B:116:0x023b, B:110:0x021e, B:104:0x0201, B:98:0x01e4, B:92:0x01c7, B:85:0x01a5, B:80:0x0171, B:77:0x0165, B:74:0x0155, B:71:0x0145, B:68:0x0135, B:65:0x0129, B:62:0x011d, B:59:0x0110, B:53:0x00f2, B:50:0x00df, B:47:0x00ce, B:44:0x00bf, B:41:0x00b0, B:38:0x00a5, B:35:0x009a, B:32:0x008b, B:29:0x007c, B:25:0x0064] A[DONT_GENERATE, DONT_INLINE]
      0x0552: PHI (r1v4 T) = 
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v5 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
     binds: [B:22:0x005b, B:245:0x0548, B:215:0x04ab, B:201:0x0462, B:193:0x043b, B:187:0x0414, B:164:0x032b, B:158:0x030d, B:152:0x02ef, B:146:0x02d1, B:140:0x02b3, B:134:0x0295, B:128:0x0277, B:122:0x0259, B:116:0x023b, B:110:0x021e, B:104:0x0201, B:98:0x01e4, B:92:0x01c7, B:85:0x01a5, B:80:0x0171, B:77:0x0165, B:74:0x0155, B:71:0x0145, B:68:0x0135, B:65:0x0129, B:62:0x011d, B:59:0x0110, B:53:0x00f2, B:50:0x00df, B:47:0x00ce, B:44:0x00bf, B:41:0x00b0, B:38:0x00a5, B:35:0x009a, B:32:0x008b, B:29:0x007c, B:25:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2784g1
    /* JADX INFO: renamed from: d */
    public int mo13900d(T t8) {
        int i10;
        int iM14148i;
        int iM14156q;
        int iM14163x;
        int iM14045i;
        int iM14132U;
        int iM14134W;
        C2827v0<T> c2827v0 = this;
        T t10 = t8;
        Unsafe unsafe = f11178s;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 1048575;
        while (i12 < c2827v0.f11179a.length) {
            int iM14637u0 = c2827v0.m14637u0(i12);
            int iM14596t0 = m14596t0(iM14637u0);
            int iM14613V = c2827v0.m14613V(i12);
            int i16 = c2827v0.f11179a[i12 + 2];
            int i17 = i16 & i11;
            if (iM14596t0 <= 17) {
                if (i17 != i15) {
                    i13 = i17 == i11 ? 0 : unsafe.getInt(t10, i17);
                    i15 = i17;
                }
                i10 = 1 << (i16 >>> 20);
            } else {
                i10 = 0;
            }
            int i18 = i14;
            long jM14585W = m14585W(iM14637u0);
            if (iM14596t0 < EnumC2826v.f11124O.m14576a() || iM14596t0 > EnumC2826v.f11137b0.m14576a()) {
                i17 = 0;
            }
            switch (iM14596t0) {
                case 0:
                    if (!c2827v0.m14601B(t10, i12, i15, i13, i10)) {
                        i14 = i18;
                    } else {
                        iM14148i = AbstractC2794k.m14148i(iM14613V, 0.0d);
                        i14 = i18 + iM14148i;
                    }
                    break;
                case 1:
                    if (c2827v0.m14601B(t10, i12, i15, i13, i10)) {
                        iM14156q = AbstractC2794k.m14156q(iM14613V, 0.0f);
                        i14 = i18 + iM14156q;
                        c2827v0 = this;
                        t10 = t8;
                    }
                    c2827v0 = this;
                    t10 = t8;
                    i14 = i18;
                    break;
                case 2:
                    if (c2827v0.m14601B(t10, i12, i15, i13, i10)) {
                        iM14163x = AbstractC2794k.m14163x(iM14613V, unsafe.getLong(t10, jM14585W));
                        i14 = i18 + iM14163x;
                        c2827v0 = this;
                    }
                    c2827v0 = this;
                    i14 = i18;
                    break;
                case 3:
                    if (c2827v0.m14601B(t10, i12, i15, i13, i10)) {
                        iM14163x = AbstractC2794k.m14135X(iM14613V, unsafe.getLong(t10, jM14585W));
                        i14 = i18 + iM14163x;
                        c2827v0 = this;
                    }
                    c2827v0 = this;
                    i14 = i18;
                    break;
                case 4:
                    if (c2827v0.m14601B(t10, i12, i15, i13, i10)) {
                        iM14163x = AbstractC2794k.m14161v(iM14613V, unsafe.getInt(t10, jM14585W));
                        i14 = i18 + iM14163x;
                        c2827v0 = this;
                    }
                    c2827v0 = this;
                    i14 = i18;
                    break;
                case 5:
                    if (c2827v0.m14601B(t10, i12, i15, i13, i10)) {
                        iM14156q = AbstractC2794k.m14154o(iM14613V, 0L);
                        i14 = i18 + iM14156q;
                        c2827v0 = this;
                        t10 = t8;
                    }
                    c2827v0 = this;
                    t10 = t8;
                    i14 = i18;
                    break;
                case 6:
                    if (c2827v0.m14601B(t10, i12, i15, i13, i10)) {
                        iM14156q = AbstractC2794k.m14152m(iM14613V, 0);
                        i14 = i18 + iM14156q;
                        c2827v0 = this;
                        t10 = t8;
                    }
                    c2827v0 = this;
                    t10 = t8;
                    i14 = i18;
                    break;
                case 7:
                    if (c2827v0.m14601B(t10, i12, i15, i13, i10)) {
                        iM14156q = AbstractC2794k.m14140d(iM14613V, true);
                        i14 = i18 + iM14156q;
                        c2827v0 = this;
                        t10 = t8;
                    }
                    c2827v0 = this;
                    t10 = t8;
                    i14 = i18;
                    break;
                case 8:
                    if (c2827v0.m14601B(t10, i12, i15, i13, i10)) {
                        Object object = unsafe.getObject(t10, jM14585W);
                        iM14163x = object instanceof AbstractC2785h ? AbstractC2794k.m14145g(iM14613V, (AbstractC2785h) object) : AbstractC2794k.m14130S(iM14613V, (String) object);
                        i14 = i18 + iM14163x;
                        c2827v0 = this;
                    }
                    c2827v0 = this;
                    i14 = i18;
                    break;
                case 9:
                    if (!c2827v0.m14601B(t10, i12, i15, i13, i10)) {
                        i14 = i18;
                    } else {
                        iM14148i = C2790i1.m14051o(iM14613V, unsafe.getObject(t10, jM14585W), c2827v0.m14638v(i12));
                        i14 = i18 + iM14148i;
                    }
                    break;
                case 10:
                    if (c2827v0.m14601B(t10, i12, i15, i13, i10)) {
                        iM14163x = AbstractC2794k.m14145g(iM14613V, (AbstractC2785h) unsafe.getObject(t10, jM14585W));
                        i14 = i18 + iM14163x;
                        c2827v0 = this;
                    }
                    c2827v0 = this;
                    i14 = i18;
                    break;
                case 11:
                    if (c2827v0.m14601B(t10, i12, i15, i13, i10)) {
                        iM14163x = AbstractC2794k.m14133V(iM14613V, unsafe.getInt(t10, jM14585W));
                        i14 = i18 + iM14163x;
                        c2827v0 = this;
                    }
                    c2827v0 = this;
                    i14 = i18;
                    break;
                case 12:
                    if (c2827v0.m14601B(t10, i12, i15, i13, i10)) {
                        iM14163x = AbstractC2794k.m14150k(iM14613V, unsafe.getInt(t10, jM14585W));
                        i14 = i18 + iM14163x;
                        c2827v0 = this;
                    }
                    c2827v0 = this;
                    i14 = i18;
                    break;
                case 13:
                    if (c2827v0.m14601B(t10, i12, i15, i13, i10)) {
                        iM14156q = AbstractC2794k.m14122K(iM14613V, 0);
                        i14 = i18 + iM14156q;
                        c2827v0 = this;
                        t10 = t8;
                    }
                    c2827v0 = this;
                    t10 = t8;
                    i14 = i18;
                    break;
                case 14:
                    if (c2827v0.m14601B(t10, i12, i15, i13, i10)) {
                        iM14156q = AbstractC2794k.m14124M(iM14613V, 0L);
                        i14 = i18 + iM14156q;
                        c2827v0 = this;
                        t10 = t8;
                    }
                    c2827v0 = this;
                    t10 = t8;
                    i14 = i18;
                    break;
                case 15:
                    if (c2827v0.m14601B(t10, i12, i15, i13, i10)) {
                        iM14163x = AbstractC2794k.m14126O(iM14613V, unsafe.getInt(t10, jM14585W));
                        i14 = i18 + iM14163x;
                        c2827v0 = this;
                    }
                    c2827v0 = this;
                    i14 = i18;
                    break;
                case 16:
                    if (c2827v0.m14601B(t10, i12, i15, i13, i10)) {
                        iM14163x = AbstractC2794k.m14128Q(iM14613V, unsafe.getLong(t10, jM14585W));
                        i14 = i18 + iM14163x;
                        c2827v0 = this;
                    }
                    c2827v0 = this;
                    i14 = i18;
                    break;
                case 17:
                    if (!c2827v0.m14601B(t10, i12, i15, i13, i10)) {
                        i14 = i18;
                    } else {
                        iM14148i = AbstractC2794k.m14158s(iM14613V, (InterfaceC2819s0) unsafe.getObject(t10, jM14585W), c2827v0.m14638v(i12));
                        i14 = i18 + iM14148i;
                    }
                    break;
                case MlKitException.UNSUPPORTED /* 18 */:
                    iM14148i = C2790i1.m14044h(iM14613V, (List) unsafe.getObject(t10, jM14585W), false);
                    i14 = i18 + iM14148i;
                    break;
                case 19:
                    iM14148i = C2790i1.m14042f(iM14613V, (List) unsafe.getObject(t10, jM14585W), false);
                    i14 = i18 + iM14148i;
                    break;
                case 20:
                    iM14148i = C2790i1.m14049m(iM14613V, (List) unsafe.getObject(t10, jM14585W), false);
                    i14 = i18 + iM14148i;
                    break;
                case 21:
                    iM14148i = C2790i1.m14060x(iM14613V, (List) unsafe.getObject(t10, jM14585W), false);
                    i14 = i18 + iM14148i;
                    break;
                case 22:
                    iM14148i = C2790i1.m14047k(iM14613V, (List) unsafe.getObject(t10, jM14585W), false);
                    i14 = i18 + iM14148i;
                    break;
                case 23:
                    iM14148i = C2790i1.m14044h(iM14613V, (List) unsafe.getObject(t10, jM14585W), false);
                    i14 = i18 + iM14148i;
                    break;
                case 24:
                    iM14148i = C2790i1.m14042f(iM14613V, (List) unsafe.getObject(t10, jM14585W), false);
                    i14 = i18 + iM14148i;
                    break;
                case 25:
                    iM14148i = C2790i1.m14033a(iM14613V, (List) unsafe.getObject(t10, jM14585W), false);
                    i14 = i18 + iM14148i;
                    break;
                case 26:
                    iM14148i = C2790i1.m14057u(iM14613V, (List) unsafe.getObject(t10, jM14585W));
                    i14 = i18 + iM14148i;
                    break;
                case 27:
                    iM14148i = C2790i1.m14052p(iM14613V, (List) unsafe.getObject(t10, jM14585W), c2827v0.m14638v(i12));
                    i14 = i18 + iM14148i;
                    break;
                case 28:
                    iM14148i = C2790i1.m14037c(iM14613V, (List) unsafe.getObject(t10, jM14585W));
                    i14 = i18 + iM14148i;
                    break;
                case 29:
                    iM14148i = C2790i1.m14058v(iM14613V, (List) unsafe.getObject(t10, jM14585W), false);
                    i14 = i18 + iM14148i;
                    break;
                case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
                    iM14148i = C2790i1.m14039d(iM14613V, (List) unsafe.getObject(t10, jM14585W), false);
                    i14 = i18 + iM14148i;
                    break;
                case 31:
                    iM14148i = C2790i1.m14042f(iM14613V, (List) unsafe.getObject(t10, jM14585W), false);
                    i14 = i18 + iM14148i;
                    break;
                case Barcode.FORMAT_EAN_13 /* 32 */:
                    iM14148i = C2790i1.m14044h(iM14613V, (List) unsafe.getObject(t10, jM14585W), false);
                    i14 = i18 + iM14148i;
                    break;
                case 33:
                    iM14148i = C2790i1.m14053q(iM14613V, (List) unsafe.getObject(t10, jM14585W), false);
                    i14 = i18 + iM14148i;
                    break;
                case 34:
                    iM14148i = C2790i1.m14055s(iM14613V, (List) unsafe.getObject(t10, jM14585W), false);
                    i14 = i18 + iM14148i;
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    iM14045i = C2790i1.m14045i((List) unsafe.getObject(t10, jM14585W));
                    if (iM14045i <= 0) {
                        i14 = i18;
                    } else {
                        if (c2827v0.f11187i) {
                            unsafe.putInt(t10, i17, iM14045i);
                        }
                        iM14132U = AbstractC2794k.m14132U(iM14613V);
                        iM14134W = AbstractC2794k.m14134W(iM14045i);
                        i14 = i18 + iM14132U + iM14134W + iM14045i;
                    }
                    break;
                case 36:
                    iM14045i = C2790i1.m14043g((List) unsafe.getObject(t10, jM14585W));
                    if (iM14045i <= 0) {
                        i14 = i18;
                    } else {
                        if (c2827v0.f11187i) {
                            unsafe.putInt(t10, i17, iM14045i);
                        }
                        iM14132U = AbstractC2794k.m14132U(iM14613V);
                        iM14134W = AbstractC2794k.m14134W(iM14045i);
                        i14 = i18 + iM14132U + iM14134W + iM14045i;
                    }
                    break;
                case 37:
                    iM14045i = C2790i1.m14050n((List) unsafe.getObject(t10, jM14585W));
                    if (iM14045i <= 0) {
                        i14 = i18;
                    } else {
                        if (c2827v0.f11187i) {
                            unsafe.putInt(t10, i17, iM14045i);
                        }
                        iM14132U = AbstractC2794k.m14132U(iM14613V);
                        iM14134W = AbstractC2794k.m14134W(iM14045i);
                        i14 = i18 + iM14132U + iM14134W + iM14045i;
                    }
                    break;
                case 38:
                    iM14045i = C2790i1.m14061y((List) unsafe.getObject(t10, jM14585W));
                    if (iM14045i <= 0) {
                        i14 = i18;
                    } else {
                        if (c2827v0.f11187i) {
                            unsafe.putInt(t10, i17, iM14045i);
                        }
                        iM14132U = AbstractC2794k.m14132U(iM14613V);
                        iM14134W = AbstractC2794k.m14134W(iM14045i);
                        i14 = i18 + iM14132U + iM14134W + iM14045i;
                    }
                    break;
                case 39:
                    iM14045i = C2790i1.m14048l((List) unsafe.getObject(t10, jM14585W));
                    if (iM14045i <= 0) {
                        i14 = i18;
                    } else {
                        if (c2827v0.f11187i) {
                            unsafe.putInt(t10, i17, iM14045i);
                        }
                        iM14132U = AbstractC2794k.m14132U(iM14613V);
                        iM14134W = AbstractC2794k.m14134W(iM14045i);
                        i14 = i18 + iM14132U + iM14134W + iM14045i;
                    }
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    iM14045i = C2790i1.m14045i((List) unsafe.getObject(t10, jM14585W));
                    if (iM14045i <= 0) {
                        i14 = i18;
                    } else {
                        if (c2827v0.f11187i) {
                            unsafe.putInt(t10, i17, iM14045i);
                        }
                        iM14132U = AbstractC2794k.m14132U(iM14613V);
                        iM14134W = AbstractC2794k.m14134W(iM14045i);
                        i14 = i18 + iM14132U + iM14134W + iM14045i;
                    }
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    iM14045i = C2790i1.m14043g((List) unsafe.getObject(t10, jM14585W));
                    if (iM14045i <= 0) {
                        i14 = i18;
                    } else {
                        if (c2827v0.f11187i) {
                            unsafe.putInt(t10, i17, iM14045i);
                        }
                        iM14132U = AbstractC2794k.m14132U(iM14613V);
                        iM14134W = AbstractC2794k.m14134W(iM14045i);
                        i14 = i18 + iM14132U + iM14134W + iM14045i;
                    }
                    break;
                case 42:
                    iM14045i = C2790i1.m14035b((List) unsafe.getObject(t10, jM14585W));
                    if (iM14045i <= 0) {
                        i14 = i18;
                    } else {
                        if (c2827v0.f11187i) {
                            unsafe.putInt(t10, i17, iM14045i);
                        }
                        iM14132U = AbstractC2794k.m14132U(iM14613V);
                        iM14134W = AbstractC2794k.m14134W(iM14045i);
                        i14 = i18 + iM14132U + iM14134W + iM14045i;
                    }
                    break;
                case 43:
                    iM14045i = C2790i1.m14059w((List) unsafe.getObject(t10, jM14585W));
                    if (iM14045i <= 0) {
                        i14 = i18;
                    } else {
                        if (c2827v0.f11187i) {
                            unsafe.putInt(t10, i17, iM14045i);
                        }
                        iM14132U = AbstractC2794k.m14132U(iM14613V);
                        iM14134W = AbstractC2794k.m14134W(iM14045i);
                        i14 = i18 + iM14132U + iM14134W + iM14045i;
                    }
                    break;
                case 44:
                    iM14045i = C2790i1.m14041e((List) unsafe.getObject(t10, jM14585W));
                    if (iM14045i <= 0) {
                        i14 = i18;
                    } else {
                        if (c2827v0.f11187i) {
                            unsafe.putInt(t10, i17, iM14045i);
                        }
                        iM14132U = AbstractC2794k.m14132U(iM14613V);
                        iM14134W = AbstractC2794k.m14134W(iM14045i);
                        i14 = i18 + iM14132U + iM14134W + iM14045i;
                    }
                    break;
                case 45:
                    iM14045i = C2790i1.m14043g((List) unsafe.getObject(t10, jM14585W));
                    if (iM14045i <= 0) {
                        i14 = i18;
                    } else {
                        if (c2827v0.f11187i) {
                            unsafe.putInt(t10, i17, iM14045i);
                        }
                        iM14132U = AbstractC2794k.m14132U(iM14613V);
                        iM14134W = AbstractC2794k.m14134W(iM14045i);
                        i14 = i18 + iM14132U + iM14134W + iM14045i;
                    }
                    break;
                case 46:
                    iM14045i = C2790i1.m14045i((List) unsafe.getObject(t10, jM14585W));
                    if (iM14045i <= 0) {
                        i14 = i18;
                    } else {
                        if (c2827v0.f11187i) {
                            unsafe.putInt(t10, i17, iM14045i);
                        }
                        iM14132U = AbstractC2794k.m14132U(iM14613V);
                        iM14134W = AbstractC2794k.m14134W(iM14045i);
                        i14 = i18 + iM14132U + iM14134W + iM14045i;
                    }
                    break;
                case 47:
                    iM14045i = C2790i1.m14054r((List) unsafe.getObject(t10, jM14585W));
                    if (iM14045i <= 0) {
                        i14 = i18;
                    } else {
                        if (c2827v0.f11187i) {
                            unsafe.putInt(t10, i17, iM14045i);
                        }
                        iM14132U = AbstractC2794k.m14132U(iM14613V);
                        iM14134W = AbstractC2794k.m14134W(iM14045i);
                        i14 = i18 + iM14132U + iM14134W + iM14045i;
                    }
                    break;
                case 48:
                    iM14045i = C2790i1.m14056t((List) unsafe.getObject(t10, jM14585W));
                    if (iM14045i <= 0) {
                        i14 = i18;
                    } else {
                        if (c2827v0.f11187i) {
                            unsafe.putInt(t10, i17, iM14045i);
                        }
                        iM14132U = AbstractC2794k.m14132U(iM14613V);
                        iM14134W = AbstractC2794k.m14134W(iM14045i);
                        i14 = i18 + iM14132U + iM14134W + iM14045i;
                    }
                    break;
                case 49:
                    iM14148i = C2790i1.m14046j(iM14613V, (List) unsafe.getObject(t10, jM14585W), c2827v0.m14638v(i12));
                    i14 = i18 + iM14148i;
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    iM14148i = c2827v0.f11195q.mo14347g(iM14613V, unsafe.getObject(t10, jM14585W), c2827v0.m14636u(i12));
                    i14 = i18 + iM14148i;
                    break;
                case 51:
                    if (!c2827v0.m14605I(t10, iM14613V, i12)) {
                        i14 = i18;
                    } else {
                        iM14148i = AbstractC2794k.m14148i(iM14613V, 0.0d);
                        i14 = i18 + iM14148i;
                    }
                    break;
                case 52:
                    if (!c2827v0.m14605I(t10, iM14613V, i12)) {
                        i14 = i18;
                    } else {
                        iM14148i = AbstractC2794k.m14156q(iM14613V, 0.0f);
                        i14 = i18 + iM14148i;
                    }
                    break;
                case 53:
                    if (!c2827v0.m14605I(t10, iM14613V, i12)) {
                        i14 = i18;
                    } else {
                        iM14148i = AbstractC2794k.m14163x(iM14613V, m14590b0(t10, jM14585W));
                        i14 = i18 + iM14148i;
                    }
                    break;
                case 54:
                    if (!c2827v0.m14605I(t10, iM14613V, i12)) {
                        i14 = i18;
                    } else {
                        iM14148i = AbstractC2794k.m14135X(iM14613V, m14590b0(t10, jM14585W));
                        i14 = i18 + iM14148i;
                    }
                    break;
                case 55:
                    if (!c2827v0.m14605I(t10, iM14613V, i12)) {
                        i14 = i18;
                    } else {
                        iM14148i = AbstractC2794k.m14161v(iM14613V, m14589a0(t10, jM14585W));
                        i14 = i18 + iM14148i;
                    }
                    break;
                case 56:
                    if (!c2827v0.m14605I(t10, iM14613V, i12)) {
                        i14 = i18;
                    } else {
                        iM14148i = AbstractC2794k.m14154o(iM14613V, 0L);
                        i14 = i18 + iM14148i;
                    }
                    break;
                case 57:
                    if (!c2827v0.m14605I(t10, iM14613V, i12)) {
                        i14 = i18;
                    } else {
                        iM14148i = AbstractC2794k.m14152m(iM14613V, 0);
                        i14 = i18 + iM14148i;
                    }
                    break;
                case 58:
                    if (!c2827v0.m14605I(t10, iM14613V, i12)) {
                        i14 = i18;
                    } else {
                        iM14148i = AbstractC2794k.m14140d(iM14613V, true);
                        i14 = i18 + iM14148i;
                    }
                    break;
                case 59:
                    if (!c2827v0.m14605I(t10, iM14613V, i12)) {
                        i14 = i18;
                    } else {
                        Object object2 = unsafe.getObject(t10, jM14585W);
                        iM14148i = object2 instanceof AbstractC2785h ? AbstractC2794k.m14145g(iM14613V, (AbstractC2785h) object2) : AbstractC2794k.m14130S(iM14613V, (String) object2);
                        i14 = i18 + iM14148i;
                    }
                    break;
                case 60:
                    if (!c2827v0.m14605I(t10, iM14613V, i12)) {
                        i14 = i18;
                    } else {
                        iM14148i = C2790i1.m14051o(iM14613V, unsafe.getObject(t10, jM14585W), c2827v0.m14638v(i12));
                        i14 = i18 + iM14148i;
                    }
                    break;
                case 61:
                    if (!c2827v0.m14605I(t10, iM14613V, i12)) {
                        i14 = i18;
                    } else {
                        iM14148i = AbstractC2794k.m14145g(iM14613V, (AbstractC2785h) unsafe.getObject(t10, jM14585W));
                        i14 = i18 + iM14148i;
                    }
                    break;
                case 62:
                    if (!c2827v0.m14605I(t10, iM14613V, i12)) {
                        i14 = i18;
                    } else {
                        iM14148i = AbstractC2794k.m14133V(iM14613V, m14589a0(t10, jM14585W));
                        i14 = i18 + iM14148i;
                    }
                    break;
                case 63:
                    if (!c2827v0.m14605I(t10, iM14613V, i12)) {
                        i14 = i18;
                    } else {
                        iM14148i = AbstractC2794k.m14150k(iM14613V, m14589a0(t10, jM14585W));
                        i14 = i18 + iM14148i;
                    }
                    break;
                case Barcode.FORMAT_EAN_8 /* 64 */:
                    if (!c2827v0.m14605I(t10, iM14613V, i12)) {
                        i14 = i18;
                    } else {
                        iM14148i = AbstractC2794k.m14122K(iM14613V, 0);
                        i14 = i18 + iM14148i;
                    }
                    break;
                case 65:
                    if (!c2827v0.m14605I(t10, iM14613V, i12)) {
                        i14 = i18;
                    } else {
                        iM14148i = AbstractC2794k.m14124M(iM14613V, 0L);
                        i14 = i18 + iM14148i;
                    }
                    break;
                case 66:
                    if (!c2827v0.m14605I(t10, iM14613V, i12)) {
                        i14 = i18;
                    } else {
                        iM14148i = AbstractC2794k.m14126O(iM14613V, m14589a0(t10, jM14585W));
                        i14 = i18 + iM14148i;
                    }
                    break;
                case 67:
                    if (!c2827v0.m14605I(t10, iM14613V, i12)) {
                        i14 = i18;
                    } else {
                        iM14148i = AbstractC2794k.m14128Q(iM14613V, m14590b0(t10, jM14585W));
                        i14 = i18 + iM14148i;
                    }
                    break;
                case 68:
                    if (!c2827v0.m14605I(t10, iM14613V, i12)) {
                        i14 = i18;
                    } else {
                        iM14148i = AbstractC2794k.m14158s(iM14613V, (InterfaceC2819s0) unsafe.getObject(t10, jM14585W), c2827v0.m14638v(i12));
                        i14 = i18 + iM14148i;
                    }
                    break;
                default:
                    i14 = i18;
                    break;
            }
            i12 += 3;
            i11 = 1048575;
        }
        int iM14641x = i14 + c2827v0.m14641x(c2827v0.f11193o, t10);
        return c2827v0.f11184f ? iM14641x + c2827v0.f11194p.mo14415c(t10).m14555l() : iM14641x;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 12321. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: d0 */
    public int m14615d0(T r27, byte[] r28, int r29, int r30, int r31, com.google.crypto.tink.shaded.protobuf.C2776e.b r32) {
        /*
            Method dump skipped, instruction units count: 1232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C2827v0.m14615d0(java.lang.Object, byte[], int, int, int, com.google.crypto.tink.shaded.protobuf.e$b):int");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2784g1
    /* JADX INFO: renamed from: e */
    public T mo13901e() {
        return (T) this.f11191m.mo14663a(this.f11183e);
    }

    /* JADX INFO: renamed from: e0 */
    public final int m14616e0(T t8, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, C2776e.b bVar) throws C2768b0 {
        Unsafe unsafe = f11178s;
        long j11 = this.f11179a[i17 + 2] & 1048575;
        switch (i16) {
            case 51:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(t8, j10, Double.valueOf(C2776e.m13805e(bArr, i10)));
                int i18 = i10 + 8;
                unsafe.putInt(t8, j11, i13);
                return i18;
            case 52:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(t8, j10, Float.valueOf(C2776e.m13813m(bArr, i10)));
                int i19 = i10 + 4;
                unsafe.putInt(t8, j11, i13);
                return i19;
            case 53:
            case 54:
                if (i14 != 0) {
                    return i10;
                }
                int iM13796M = C2776e.m13796M(bArr, i10, bVar);
                unsafe.putObject(t8, j10, Long.valueOf(bVar.f10910b));
                unsafe.putInt(t8, j11, i13);
                return iM13796M;
            case 55:
            case 62:
                if (i14 != 0) {
                    return i10;
                }
                int iM13793J = C2776e.m13793J(bArr, i10, bVar);
                unsafe.putObject(t8, j10, Integer.valueOf(bVar.f10909a));
                unsafe.putInt(t8, j11, i13);
                return iM13793J;
            case 56:
            case 65:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(t8, j10, Long.valueOf(C2776e.m13811k(bArr, i10)));
                int i20 = i10 + 8;
                unsafe.putInt(t8, j11, i13);
                return i20;
            case 57:
            case Barcode.FORMAT_EAN_8 /* 64 */:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(t8, j10, Integer.valueOf(C2776e.m13809i(bArr, i10)));
                int i21 = i10 + 4;
                unsafe.putInt(t8, j11, i13);
                return i21;
            case 58:
                if (i14 != 0) {
                    return i10;
                }
                int iM13796M2 = C2776e.m13796M(bArr, i10, bVar);
                unsafe.putObject(t8, j10, Boolean.valueOf(bVar.f10910b != 0));
                unsafe.putInt(t8, j11, i13);
                return iM13796M2;
            case 59:
                if (i14 != 2) {
                    return i10;
                }
                int iM13793J2 = C2776e.m13793J(bArr, i10, bVar);
                int i22 = bVar.f10909a;
                if (i22 == 0) {
                    unsafe.putObject(t8, j10, BuildConfig.FLAVOR);
                } else {
                    if ((i15 & 536870912) != 0 && !C2817r1.m14501m(bArr, iM13793J2, iM13793J2 + i22)) {
                        throw C2768b0.m13756d();
                    }
                    unsafe.putObject(t8, j10, new String(bArr, iM13793J2, i22, C2765a0.f10867b));
                    iM13793J2 += i22;
                }
                unsafe.putInt(t8, j11, i13);
                return iM13793J2;
            case 60:
                if (i14 != 2) {
                    return i10;
                }
                Object objM14612R = m14612R(t8, i13, i17);
                int iM13799P = C2776e.m13799P(objM14612R, m14638v(i17), bArr, i10, i11, bVar);
                m14634s0(t8, i13, i17, objM14612R);
                return iM13799P;
            case 61:
                if (i14 != 2) {
                    return i10;
                }
                int iM13803c = C2776e.m13803c(bArr, i10, bVar);
                unsafe.putObject(t8, j10, bVar.f10911c);
                unsafe.putInt(t8, j11, i13);
                return iM13803c;
            case 63:
                if (i14 != 0) {
                    return i10;
                }
                int iM13793J3 = C2776e.m13793J(bArr, i10, bVar);
                int i23 = bVar.f10909a;
                C2765a0.e eVarM14635t = m14635t(i17);
                if (eVarM14635t != null && !eVarM14635t.m13744a(i23)) {
                    m14597w(t8).m14389n(i12, Long.valueOf(i23));
                    return iM13793J3;
                }
                unsafe.putObject(t8, j10, Integer.valueOf(i23));
                unsafe.putInt(t8, j11, i13);
                return iM13793J3;
            case 66:
                if (i14 != 0) {
                    return i10;
                }
                int iM13793J4 = C2776e.m13793J(bArr, i10, bVar);
                unsafe.putObject(t8, j10, Integer.valueOf(AbstractC2788i.m13938c(bVar.f10909a)));
                unsafe.putInt(t8, j11, i13);
                return iM13793J4;
            case 67:
                if (i14 != 0) {
                    return i10;
                }
                int iM13796M3 = C2776e.m13796M(bArr, i10, bVar);
                unsafe.putObject(t8, j10, Long.valueOf(AbstractC2788i.m13939d(bVar.f10910b)));
                unsafe.putInt(t8, j11, i13);
                return iM13796M3;
            case 68:
                if (i14 == 3) {
                    Object objM14612R2 = m14612R(t8, i13, i17);
                    int iM13798O = C2776e.m13798O(objM14612R2, m14638v(i17), bArr, i10, i11, (i12 & (-8)) | 4, bVar);
                    m14634s0(t8, i13, i17, objM14612R2);
                    return iM13798O;
                }
                break;
        }
        return i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2784g1
    /* JADX INFO: renamed from: f */
    public int mo13902f(T t8) {
        int i10;
        int iM13741f;
        int length = this.f11179a.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iM14637u0 = m14637u0(i12);
            int iM14613V = m14613V(i12);
            long jM14585W = m14585W(iM14637u0);
            int iHashCode = 37;
            switch (m14596t0(iM14637u0)) {
                case 0:
                    i10 = i11 * 53;
                    iM13741f = C2765a0.m13741f(Double.doubleToLongBits(C2814q1.m14466x(t8, jM14585W)));
                    i11 = i10 + iM13741f;
                    break;
                case 1:
                    i10 = i11 * 53;
                    iM13741f = Float.floatToIntBits(C2814q1.m14467y(t8, jM14585W));
                    i11 = i10 + iM13741f;
                    break;
                case 2:
                    i10 = i11 * 53;
                    iM13741f = C2765a0.m13741f(C2814q1.m14423A(t8, jM14585W));
                    i11 = i10 + iM13741f;
                    break;
                case 3:
                    i10 = i11 * 53;
                    iM13741f = C2765a0.m13741f(C2814q1.m14423A(t8, jM14585W));
                    i11 = i10 + iM13741f;
                    break;
                case 4:
                    i10 = i11 * 53;
                    iM13741f = C2814q1.m14468z(t8, jM14585W);
                    i11 = i10 + iM13741f;
                    break;
                case 5:
                    i10 = i11 * 53;
                    iM13741f = C2765a0.m13741f(C2814q1.m14423A(t8, jM14585W));
                    i11 = i10 + iM13741f;
                    break;
                case 6:
                    i10 = i11 * 53;
                    iM13741f = C2814q1.m14468z(t8, jM14585W);
                    i11 = i10 + iM13741f;
                    break;
                case 7:
                    i10 = i11 * 53;
                    iM13741f = C2765a0.m13738c(C2814q1.m14460r(t8, jM14585W));
                    i11 = i10 + iM13741f;
                    break;
                case 8:
                    i10 = i11 * 53;
                    iM13741f = ((String) C2814q1.m14425C(t8, jM14585W)).hashCode();
                    i11 = i10 + iM13741f;
                    break;
                case 9:
                    Object objM14425C = C2814q1.m14425C(t8, jM14585W);
                    if (objM14425C != null) {
                        iHashCode = objM14425C.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i11 * 53;
                    iM13741f = C2814q1.m14425C(t8, jM14585W).hashCode();
                    i11 = i10 + iM13741f;
                    break;
                case 11:
                    i10 = i11 * 53;
                    iM13741f = C2814q1.m14468z(t8, jM14585W);
                    i11 = i10 + iM13741f;
                    break;
                case 12:
                    i10 = i11 * 53;
                    iM13741f = C2814q1.m14468z(t8, jM14585W);
                    i11 = i10 + iM13741f;
                    break;
                case 13:
                    i10 = i11 * 53;
                    iM13741f = C2814q1.m14468z(t8, jM14585W);
                    i11 = i10 + iM13741f;
                    break;
                case 14:
                    i10 = i11 * 53;
                    iM13741f = C2765a0.m13741f(C2814q1.m14423A(t8, jM14585W));
                    i11 = i10 + iM13741f;
                    break;
                case 15:
                    i10 = i11 * 53;
                    iM13741f = C2814q1.m14468z(t8, jM14585W);
                    i11 = i10 + iM13741f;
                    break;
                case 16:
                    i10 = i11 * 53;
                    iM13741f = C2765a0.m13741f(C2814q1.m14423A(t8, jM14585W));
                    i11 = i10 + iM13741f;
                    break;
                case 17:
                    Object objM14425C2 = C2814q1.m14425C(t8, jM14585W);
                    if (objM14425C2 != null) {
                        iHashCode = objM14425C2.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case MlKitException.UNSUPPORTED /* 18 */:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
                case 31:
                case Barcode.FORMAT_EAN_13 /* 32 */:
                case 33:
                case 34:
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                case 36:
                case 37:
                case 38:
                case 39:
                case RequestError.NETWORK_FAILURE /* 40 */:
                case RequestError.NO_DEV_KEY /* 41 */:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i10 = i11 * 53;
                    iM13741f = C2814q1.m14425C(t8, jM14585W).hashCode();
                    i11 = i10 + iM13741f;
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    i10 = i11 * 53;
                    iM13741f = C2814q1.m14425C(t8, jM14585W).hashCode();
                    i11 = i10 + iM13741f;
                    break;
                case 51:
                    if (m14605I(t8, iM14613V, i12)) {
                        i10 = i11 * 53;
                        iM13741f = C2765a0.m13741f(Double.doubleToLongBits(m14587Y(t8, jM14585W)));
                        i11 = i10 + iM13741f;
                    }
                    break;
                case 52:
                    if (m14605I(t8, iM14613V, i12)) {
                        i10 = i11 * 53;
                        iM13741f = Float.floatToIntBits(m14588Z(t8, jM14585W));
                        i11 = i10 + iM13741f;
                    }
                    break;
                case 53:
                    if (m14605I(t8, iM14613V, i12)) {
                        i10 = i11 * 53;
                        iM13741f = C2765a0.m13741f(m14590b0(t8, jM14585W));
                        i11 = i10 + iM13741f;
                    }
                    break;
                case 54:
                    if (m14605I(t8, iM14613V, i12)) {
                        i10 = i11 * 53;
                        iM13741f = C2765a0.m13741f(m14590b0(t8, jM14585W));
                        i11 = i10 + iM13741f;
                    }
                    break;
                case 55:
                    if (m14605I(t8, iM14613V, i12)) {
                        i10 = i11 * 53;
                        iM13741f = m14589a0(t8, jM14585W);
                        i11 = i10 + iM13741f;
                    }
                    break;
                case 56:
                    if (m14605I(t8, iM14613V, i12)) {
                        i10 = i11 * 53;
                        iM13741f = C2765a0.m13741f(m14590b0(t8, jM14585W));
                        i11 = i10 + iM13741f;
                    }
                    break;
                case 57:
                    if (m14605I(t8, iM14613V, i12)) {
                        i10 = i11 * 53;
                        iM13741f = m14589a0(t8, jM14585W);
                        i11 = i10 + iM13741f;
                    }
                    break;
                case 58:
                    if (m14605I(t8, iM14613V, i12)) {
                        i10 = i11 * 53;
                        iM13741f = C2765a0.m13738c(m14586X(t8, jM14585W));
                        i11 = i10 + iM13741f;
                    }
                    break;
                case 59:
                    if (m14605I(t8, iM14613V, i12)) {
                        i10 = i11 * 53;
                        iM13741f = ((String) C2814q1.m14425C(t8, jM14585W)).hashCode();
                        i11 = i10 + iM13741f;
                    }
                    break;
                case 60:
                    if (m14605I(t8, iM14613V, i12)) {
                        i10 = i11 * 53;
                        iM13741f = C2814q1.m14425C(t8, jM14585W).hashCode();
                        i11 = i10 + iM13741f;
                    }
                    break;
                case 61:
                    if (m14605I(t8, iM14613V, i12)) {
                        i10 = i11 * 53;
                        iM13741f = C2814q1.m14425C(t8, jM14585W).hashCode();
                        i11 = i10 + iM13741f;
                    }
                    break;
                case 62:
                    if (m14605I(t8, iM14613V, i12)) {
                        i10 = i11 * 53;
                        iM13741f = m14589a0(t8, jM14585W);
                        i11 = i10 + iM13741f;
                    }
                    break;
                case 63:
                    if (m14605I(t8, iM14613V, i12)) {
                        i10 = i11 * 53;
                        iM13741f = m14589a0(t8, jM14585W);
                        i11 = i10 + iM13741f;
                    }
                    break;
                case Barcode.FORMAT_EAN_8 /* 64 */:
                    if (m14605I(t8, iM14613V, i12)) {
                        i10 = i11 * 53;
                        iM13741f = m14589a0(t8, jM14585W);
                        i11 = i10 + iM13741f;
                    }
                    break;
                case 65:
                    if (m14605I(t8, iM14613V, i12)) {
                        i10 = i11 * 53;
                        iM13741f = C2765a0.m13741f(m14590b0(t8, jM14585W));
                        i11 = i10 + iM13741f;
                    }
                    break;
                case 66:
                    if (m14605I(t8, iM14613V, i12)) {
                        i10 = i11 * 53;
                        iM13741f = m14589a0(t8, jM14585W);
                        i11 = i10 + iM13741f;
                    }
                    break;
                case 67:
                    if (m14605I(t8, iM14613V, i12)) {
                        i10 = i11 * 53;
                        iM13741f = C2765a0.m13741f(m14590b0(t8, jM14585W));
                        i11 = i10 + iM13741f;
                    }
                    break;
                case 68:
                    if (m14605I(t8, iM14613V, i12)) {
                        i10 = i11 * 53;
                        iM13741f = C2814q1.m14425C(t8, jM14585W).hashCode();
                        i11 = i10 + iM13741f;
                    }
                    break;
            }
        }
        int iHashCode2 = (i11 * 53) + this.f11193o.mo14355g(t8).hashCode();
        return this.f11184f ? (iHashCode2 * 53) + this.f11194p.mo14415c(t8).hashCode() : iHashCode2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: f0 */
    public final int m14617f0(T t8, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, long j10, int i16, long j11, C2776e.b bVar) throws C2768b0 {
        int iM13794K;
        Unsafe unsafe = f11178s;
        C2765a0.i iVarMo13747p = (C2765a0.i) unsafe.getObject(t8, j11);
        if (!iVarMo13747p.mo13746o()) {
            int size = iVarMo13747p.size();
            iVarMo13747p = iVarMo13747p.mo13747p(size == 0 ? 10 : size * 2);
            unsafe.putObject(t8, j11, iVarMo13747p);
        }
        C2765a0.i iVar = iVarMo13747p;
        switch (i16) {
            case MlKitException.UNSUPPORTED /* 18 */:
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                if (i14 == 2) {
                    return C2776e.m13820t(bArr, i10, iVar, bVar);
                }
                if (i14 == 1) {
                    return C2776e.m13806f(i12, bArr, i10, i11, iVar, bVar);
                }
                return i10;
            case 19:
            case 36:
                if (i14 == 2) {
                    return C2776e.m13823w(bArr, i10, iVar, bVar);
                }
                if (i14 == 5) {
                    return C2776e.m13814n(i12, bArr, i10, i11, iVar, bVar);
                }
                return i10;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i14 == 2) {
                    return C2776e.m13784A(bArr, i10, iVar, bVar);
                }
                if (i14 == 0) {
                    return C2776e.m13797N(i12, bArr, i10, i11, iVar, bVar);
                }
                return i10;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i14 == 2) {
                    return C2776e.m13826z(bArr, i10, iVar, bVar);
                }
                if (i14 == 0) {
                    return C2776e.m13794K(i12, bArr, i10, i11, iVar, bVar);
                }
                return i10;
            case 23:
            case Barcode.FORMAT_EAN_13 /* 32 */:
            case RequestError.NETWORK_FAILURE /* 40 */:
            case 46:
                if (i14 == 2) {
                    return C2776e.m13822v(bArr, i10, iVar, bVar);
                }
                if (i14 == 1) {
                    return C2776e.m13812l(i12, bArr, i10, i11, iVar, bVar);
                }
                return i10;
            case 24:
            case 31:
            case RequestError.NO_DEV_KEY /* 41 */:
            case 45:
                if (i14 == 2) {
                    return C2776e.m13821u(bArr, i10, iVar, bVar);
                }
                if (i14 == 5) {
                    return C2776e.m13810j(i12, bArr, i10, i11, iVar, bVar);
                }
                return i10;
            case 25:
            case 42:
                if (i14 == 2) {
                    return C2776e.m13819s(bArr, i10, iVar, bVar);
                }
                if (i14 == 0) {
                    return C2776e.m13802b(i12, bArr, i10, i11, iVar, bVar);
                }
                return i10;
            case 26:
                if (i14 == 2) {
                    return (j10 & 536870912) == 0 ? C2776e.m13788E(i12, bArr, i10, i11, iVar, bVar) : C2776e.m13789F(i12, bArr, i10, i11, iVar, bVar);
                }
                return i10;
            case 27:
                if (i14 == 2) {
                    return C2776e.m13818r(m14638v(i15), i12, bArr, i10, i11, iVar, bVar);
                }
                return i10;
            case 28:
                if (i14 == 2) {
                    return C2776e.m13804d(i12, bArr, i10, i11, iVar, bVar);
                }
                return i10;
            case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
            case 44:
                if (i14 != 2) {
                    if (i14 == 0) {
                        iM13794K = C2776e.m13794K(i12, bArr, i10, i11, iVar, bVar);
                    }
                    return i10;
                }
                iM13794K = C2776e.m13826z(bArr, i10, iVar, bVar);
                C2790i1.m14007A(t8, i13, iVar, m14635t(i15), null, this.f11193o);
                return iM13794K;
            case 33:
            case 47:
                if (i14 == 2) {
                    return C2776e.m13824x(bArr, i10, iVar, bVar);
                }
                if (i14 == 0) {
                    return C2776e.m13785B(i12, bArr, i10, i11, iVar, bVar);
                }
                return i10;
            case 34:
            case 48:
                if (i14 == 2) {
                    return C2776e.m13825y(bArr, i10, iVar, bVar);
                }
                if (i14 == 0) {
                    return C2776e.m13786C(i12, bArr, i10, i11, iVar, bVar);
                }
                return i10;
            case 49:
                if (i14 == 3) {
                    return C2776e.m13816p(m14638v(i15), i12, bArr, i10, i11, iVar, bVar);
                }
                return i10;
            default:
                return i10;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2784g1
    /* JADX INFO: renamed from: g */
    public boolean mo13903g(T t8, T t10) {
        int length = this.f11179a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            if (!m14628p(t8, t10, i10)) {
                return false;
            }
        }
        if (!this.f11193o.mo14355g(t8).equals(this.f11193o.mo14355g(t10))) {
            return false;
        }
        if (this.f11184f) {
            return this.f11194p.mo14415c(t8).equals(this.f11194p.mo14415c(t10));
        }
        return true;
    }

    /* JADX INFO: renamed from: g0 */
    public final int m14618g0(int i10) {
        if (i10 < this.f11181c || i10 > this.f11182d) {
            return -1;
        }
        return m14631q0(i10, 0);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2784g1
    /* JADX INFO: renamed from: h */
    public void mo13904h(T t8, byte[] bArr, int i10, int i11, C2776e.b bVar) {
        m14615d0(t8, bArr, i10, i11, 0, bVar);
    }

    /* JADX INFO: renamed from: h0 */
    public final int m14619h0(int i10, int i11) {
        if (i10 < this.f11181c || i10 > this.f11182d) {
            return -1;
        }
        return m14631q0(i10, i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2784g1
    /* JADX INFO: renamed from: i */
    public void mo13905i(T t8, InterfaceC2781f1 interfaceC2781f1, C2809p c2809p) {
        c2809p.getClass();
        m14592m(t8);
        m14606L(this.f11193o, this.f11194p, t8, interfaceC2781f1, c2809p);
    }

    /* JADX INFO: renamed from: i0 */
    public final int m14620i0(int i10) {
        return this.f11179a[i10 + 2];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2784g1
    /* JADX INFO: renamed from: j */
    public void mo13906j(T t8, InterfaceC2823t1 interfaceC2823t1) {
        if (interfaceC2823t1.mo14301t() == InterfaceC2823t1.a.DESCENDING) {
            m14640w0(t8, interfaceC2823t1);
        } else {
            m14639v0(t8, interfaceC2823t1);
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final <E> void m14621j0(Object obj, long j10, InterfaceC2781f1 interfaceC2781f1, InterfaceC2784g1<E> interfaceC2784g1, C2809p c2809p) {
        interfaceC2781f1.mo13866P(this.f11192n.mo13896c(obj, j10), interfaceC2784g1, c2809p);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m14622k(T t8, T t10, int i10) {
        return m14600A(t8, i10) == m14600A(t10, i10);
    }

    /* JADX INFO: renamed from: k0 */
    public final <E> void m14623k0(Object obj, int i10, InterfaceC2781f1 interfaceC2781f1, InterfaceC2784g1<E> interfaceC2784g1, C2809p c2809p) {
        interfaceC2781f1.mo13864N(this.f11192n.mo13896c(obj, m14585W(i10)), interfaceC2784g1, c2809p);
    }

    /* JADX INFO: renamed from: l0 */
    public final void m14624l0(Object obj, int i10, InterfaceC2781f1 interfaceC2781f1) {
        if (m14599z(i10)) {
            C2814q1.m14440R(obj, m14585W(i10), interfaceC2781f1.mo13859I());
        } else if (this.f11185g) {
            C2814q1.m14440R(obj, m14585W(i10), interfaceC2781f1.mo13892z());
        } else {
            C2814q1.m14440R(obj, m14585W(i10), interfaceC2781f1.mo13881o());
        }
    }

    /* JADX INFO: renamed from: m0 */
    public final void m14625m0(Object obj, int i10, InterfaceC2781f1 interfaceC2781f1) {
        if (m14599z(i10)) {
            interfaceC2781f1.mo13880n(this.f11192n.mo13896c(obj, m14585W(i10)));
        } else {
            interfaceC2781f1.mo13852B(this.f11192n.mo13896c(obj, m14585W(i10)));
        }
    }

    /* JADX INFO: renamed from: n */
    public final <K, V> int m14626n(byte[] bArr, int i10, int i11, C2798l0.a<K, V> aVar, Map<K, V> map, C2776e.b bVar) throws C2768b0 {
        int iM13793J = C2776e.m13793J(bArr, i10, bVar);
        int i12 = bVar.f10909a;
        if (i12 < 0 || i12 > i11 - iM13793J) {
            throw C2768b0.m13763m();
        }
        throw null;
    }

    /* JADX INFO: renamed from: o0 */
    public final void m14627o0(T t8, int i10) {
        int iM14620i0 = m14620i0(i10);
        long j10 = 1048575 & iM14620i0;
        if (j10 == 1048575) {
            return;
        }
        C2814q1.m14438P(t8, j10, (1 << (iM14620i0 >>> 20)) | C2814q1.m14468z(t8, j10));
    }

    /* JADX INFO: renamed from: p */
    public final boolean m14628p(T t8, T t10, int i10) {
        int iM14637u0 = m14637u0(i10);
        long jM14585W = m14585W(iM14637u0);
        switch (m14596t0(iM14637u0)) {
            case 0:
                return m14622k(t8, t10, i10) && Double.doubleToLongBits(C2814q1.m14466x(t8, jM14585W)) == Double.doubleToLongBits(C2814q1.m14466x(t10, jM14585W));
            case 1:
                return m14622k(t8, t10, i10) && Float.floatToIntBits(C2814q1.m14467y(t8, jM14585W)) == Float.floatToIntBits(C2814q1.m14467y(t10, jM14585W));
            case 2:
                return m14622k(t8, t10, i10) && C2814q1.m14423A(t8, jM14585W) == C2814q1.m14423A(t10, jM14585W);
            case 3:
                return m14622k(t8, t10, i10) && C2814q1.m14423A(t8, jM14585W) == C2814q1.m14423A(t10, jM14585W);
            case 4:
                return m14622k(t8, t10, i10) && C2814q1.m14468z(t8, jM14585W) == C2814q1.m14468z(t10, jM14585W);
            case 5:
                return m14622k(t8, t10, i10) && C2814q1.m14423A(t8, jM14585W) == C2814q1.m14423A(t10, jM14585W);
            case 6:
                return m14622k(t8, t10, i10) && C2814q1.m14468z(t8, jM14585W) == C2814q1.m14468z(t10, jM14585W);
            case 7:
                return m14622k(t8, t10, i10) && C2814q1.m14460r(t8, jM14585W) == C2814q1.m14460r(t10, jM14585W);
            case 8:
                return m14622k(t8, t10, i10) && C2790i1.m14015I(C2814q1.m14425C(t8, jM14585W), C2814q1.m14425C(t10, jM14585W));
            case 9:
                return m14622k(t8, t10, i10) && C2790i1.m14015I(C2814q1.m14425C(t8, jM14585W), C2814q1.m14425C(t10, jM14585W));
            case 10:
                return m14622k(t8, t10, i10) && C2790i1.m14015I(C2814q1.m14425C(t8, jM14585W), C2814q1.m14425C(t10, jM14585W));
            case 11:
                return m14622k(t8, t10, i10) && C2814q1.m14468z(t8, jM14585W) == C2814q1.m14468z(t10, jM14585W);
            case 12:
                return m14622k(t8, t10, i10) && C2814q1.m14468z(t8, jM14585W) == C2814q1.m14468z(t10, jM14585W);
            case 13:
                return m14622k(t8, t10, i10) && C2814q1.m14468z(t8, jM14585W) == C2814q1.m14468z(t10, jM14585W);
            case 14:
                return m14622k(t8, t10, i10) && C2814q1.m14423A(t8, jM14585W) == C2814q1.m14423A(t10, jM14585W);
            case 15:
                return m14622k(t8, t10, i10) && C2814q1.m14468z(t8, jM14585W) == C2814q1.m14468z(t10, jM14585W);
            case 16:
                return m14622k(t8, t10, i10) && C2814q1.m14423A(t8, jM14585W) == C2814q1.m14423A(t10, jM14585W);
            case 17:
                return m14622k(t8, t10, i10) && C2790i1.m14015I(C2814q1.m14425C(t8, jM14585W), C2814q1.m14425C(t10, jM14585W));
            case MlKitException.UNSUPPORTED /* 18 */:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
            case 31:
            case Barcode.FORMAT_EAN_13 /* 32 */:
            case 33:
            case 34:
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
            case 36:
            case 37:
            case 38:
            case 39:
            case RequestError.NETWORK_FAILURE /* 40 */:
            case RequestError.NO_DEV_KEY /* 41 */:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                return C2790i1.m14015I(C2814q1.m14425C(t8, jM14585W), C2814q1.m14425C(t10, jM14585W));
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                return C2790i1.m14015I(C2814q1.m14425C(t8, jM14585W), C2814q1.m14425C(t10, jM14585W));
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case Barcode.FORMAT_EAN_8 /* 64 */:
            case 65:
            case 66:
            case 67:
            case 68:
                return m14604H(t8, t10, i10) && C2790i1.m14015I(C2814q1.m14425C(t8, jM14585W), C2814q1.m14425C(t10, jM14585W));
            default:
                return true;
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final void m14629p0(T t8, int i10, int i11) {
        C2814q1.m14438P(t8, m14620i0(i11) & 1048575, i10);
    }

    /* JADX INFO: renamed from: q */
    public final <UT, UB> UB m14630q(Object obj, int i10, UB ub, AbstractC2805n1<UT, UB> abstractC2805n1, Object obj2) {
        C2765a0.e eVarM14635t;
        int iM14613V = m14613V(i10);
        Object objM14425C = C2814q1.m14425C(obj, m14585W(m14637u0(i10)));
        return (objM14425C == null || (eVarM14635t = m14635t(i10)) == null) ? ub : (UB) m14632r(i10, iM14613V, this.f11195q.mo14343c(objM14425C), eVarM14635t, ub, abstractC2805n1, obj2);
    }

    /* JADX INFO: renamed from: q0 */
    public final int m14631q0(int i10, int i11) {
        int length = (this.f11179a.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int iM14613V = m14613V(i13);
            if (i10 == iM14613V) {
                return i13;
            }
            if (i10 < iM14613V) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: r */
    public final <K, V, UT, UB> UB m14632r(int i10, int i11, Map<K, V> map, C2765a0.e eVar, UB ub, AbstractC2805n1<UT, UB> abstractC2805n1, Object obj) {
        this.f11195q.mo14342b(m14636u(i10));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!eVar.m13744a(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = abstractC2805n1.mo14354f(obj);
                }
                AbstractC2785h.h hVarM13915l = AbstractC2785h.m13915l(C2798l0.m14309b(null, next.getKey(), next.getValue()));
                try {
                    C2798l0.m14310d(hVarM13915l.m13934b(), null, next.getKey(), next.getValue());
                    abstractC2805n1.mo14352d(ub, i11, hVarM13915l.m13933a());
                    it.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return ub;
    }

    /* JADX INFO: renamed from: r0 */
    public final void m14633r0(T t8, int i10, Object obj) {
        f11178s.putObject(t8, m14585W(m14637u0(i10)), obj);
        m14627o0(t8, i10);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m14634s0(T t8, int i10, int i11, Object obj) {
        f11178s.putObject(t8, m14585W(m14637u0(i11)), obj);
        m14629p0(t8, i10, i11);
    }

    /* JADX INFO: renamed from: t */
    public final C2765a0.e m14635t(int i10) {
        return (C2765a0.e) this.f11180b[((i10 / 3) * 2) + 1];
    }

    /* JADX INFO: renamed from: u */
    public final Object m14636u(int i10) {
        return this.f11180b[(i10 / 3) * 2];
    }

    /* JADX INFO: renamed from: u0 */
    public final int m14637u0(int i10) {
        return this.f11179a[i10 + 1];
    }

    /* JADX INFO: renamed from: v */
    public final InterfaceC2784g1 m14638v(int i10) {
        int i11 = (i10 / 3) * 2;
        InterfaceC2784g1 interfaceC2784g1 = (InterfaceC2784g1) this.f11180b[i11];
        if (interfaceC2784g1 != null) {
            return interfaceC2784g1;
        }
        InterfaceC2784g1<T> interfaceC2784g1M13771c = C2772c1.m13769a().m13771c((Class) this.f11180b[i11 + 1]);
        this.f11180b[i11] = interfaceC2784g1M13771c;
        return interfaceC2784g1M13771c;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    /* JADX INFO: renamed from: v0 */
    public final void m14639v0(T t8, InterfaceC2823t1 interfaceC2823t1) {
        Map.Entry<?, ?> entry;
        Iterator it;
        boolean z10;
        int i10;
        int i11;
        int i12;
        boolean z11;
        C2827v0<T> c2827v0 = this;
        if (c2827v0.f11184f) {
            C2824u<T> c2824uMo14415c = c2827v0.f11194p.mo14415c(t8);
            if (c2824uMo14415c.m14556m()) {
                entry = null;
                it = null;
            } else {
                Iterator itM14559s = c2824uMo14415c.m14559s();
                entry = (Map.Entry) itM14559s.next();
                it = itM14559s;
            }
        } else {
            entry = null;
            it = null;
        }
        int length = c2827v0.f11179a.length;
        Unsafe unsafe = f11178s;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        while (i14 < length) {
            int iM14637u0 = c2827v0.m14637u0(i14);
            int iM14613V = c2827v0.m14613V(i14);
            int iM14596t0 = m14596t0(iM14637u0);
            if (iM14596t0 <= 17) {
                int i16 = c2827v0.f11179a[i14 + 2];
                z10 = true;
                int i17 = i16 & 1048575;
                if (i17 != i13) {
                    i15 = i17 == 1048575 ? 0 : unsafe.getInt(t8, i17);
                    i13 = i17;
                }
                i10 = i13;
                i11 = i15;
                i12 = 1 << (i16 >>> 20);
            } else {
                z10 = true;
                i10 = i13;
                i11 = i15;
                i12 = 0;
            }
            while (entry != null && c2827v0.f11194p.mo14413a(entry) <= iM14613V) {
                c2827v0.f11194p.mo14422j(interfaceC2823t1, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long jM14585W = m14585W(iM14637u0);
            switch (iM14596t0) {
                case 0:
                    if (c2827v0.m14601B(t8, i14, i10, i11, i12)) {
                        interfaceC2823t1.mo14293p(iM14613V, m14594o(t8, jM14585W));
                    }
                    break;
                case 1:
                    if (c2827v0.m14601B(t8, i14, i10, i11, i12)) {
                        interfaceC2823t1.mo14239B(iM14613V, m14595s(t8, jM14585W));
                    }
                    c2827v0 = this;
                    break;
                case 2:
                    if (c2827v0.m14601B(t8, i14, i10, i11, i12)) {
                        interfaceC2823t1.mo14303u(iM14613V, unsafe.getLong(t8, jM14585W));
                    }
                    c2827v0 = this;
                    break;
                case 3:
                    if (c2827v0.m14601B(t8, i14, i10, i11, i12)) {
                        interfaceC2823t1.mo14273f(iM14613V, unsafe.getLong(t8, jM14585W));
                    }
                    c2827v0 = this;
                    break;
                case 4:
                    if (c2827v0.m14601B(t8, i14, i10, i11, i12)) {
                        interfaceC2823t1.mo14277h(iM14613V, unsafe.getInt(t8, jM14585W));
                    }
                    c2827v0 = this;
                    break;
                case 5:
                    if (c2827v0.m14601B(t8, i14, i10, i11, i12)) {
                        interfaceC2823t1.mo14299s(iM14613V, unsafe.getLong(t8, jM14585W));
                    }
                    c2827v0 = this;
                    break;
                case 6:
                    if (c2827v0.m14601B(t8, i14, i10, i11, i12)) {
                        interfaceC2823t1.mo14267c(iM14613V, unsafe.getInt(t8, jM14585W));
                    }
                    c2827v0 = this;
                    break;
                case 7:
                    if (c2827v0.m14601B(t8, i14, i10, i11, i12)) {
                        interfaceC2823t1.mo14304v(iM14613V, m14591l(t8, jM14585W));
                    }
                    c2827v0 = this;
                    break;
                case 8:
                    if (c2827v0.m14601B(t8, i14, i10, i11, i12)) {
                        c2827v0.m14643y0(iM14613V, unsafe.getObject(t8, jM14585W), interfaceC2823t1);
                    }
                    break;
                case 9:
                    if (c2827v0.m14601B(t8, i14, i10, i11, i12)) {
                        interfaceC2823t1.mo14251N(iM14613V, unsafe.getObject(t8, jM14585W), c2827v0.m14638v(i14));
                    }
                    break;
                case 10:
                    if (c2827v0.m14601B(t8, i14, i10, i11, i12)) {
                        interfaceC2823t1.mo14250M(iM14613V, (AbstractC2785h) unsafe.getObject(t8, jM14585W));
                    }
                    c2827v0 = this;
                    break;
                case 11:
                    if (c2827v0.m14601B(t8, i14, i10, i11, i12)) {
                        interfaceC2823t1.mo14291o(iM14613V, unsafe.getInt(t8, jM14585W));
                    }
                    c2827v0 = this;
                    break;
                case 12:
                    if (c2827v0.m14601B(t8, i14, i10, i11, i12)) {
                        interfaceC2823t1.mo14242E(iM14613V, unsafe.getInt(t8, jM14585W));
                    }
                    c2827v0 = this;
                    break;
                case 13:
                    if (c2827v0.m14601B(t8, i14, i10, i11, i12)) {
                        interfaceC2823t1.mo14305w(iM14613V, unsafe.getInt(t8, jM14585W));
                    }
                    c2827v0 = this;
                    break;
                case 14:
                    if (c2827v0.m14601B(t8, i14, i10, i11, i12)) {
                        interfaceC2823t1.mo14279i(iM14613V, unsafe.getLong(t8, jM14585W));
                    }
                    c2827v0 = this;
                    break;
                case 15:
                    if (c2827v0.m14601B(t8, i14, i10, i11, i12)) {
                        interfaceC2823t1.mo14245H(iM14613V, unsafe.getInt(t8, jM14585W));
                    }
                    c2827v0 = this;
                    break;
                case 16:
                    if (c2827v0.m14601B(t8, i14, i10, i11, i12)) {
                        interfaceC2823t1.mo14287m(iM14613V, unsafe.getLong(t8, jM14585W));
                    }
                    c2827v0 = this;
                    break;
                case 17:
                    if (c2827v0.m14601B(t8, i14, i10, i11, i12)) {
                        interfaceC2823t1.mo14248K(iM14613V, unsafe.getObject(t8, jM14585W), c2827v0.m14638v(i14));
                    }
                    break;
                case MlKitException.UNSUPPORTED /* 18 */:
                    C2790i1.m14021O(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, false);
                    break;
                case 19:
                    C2790i1.m14025S(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, false);
                    break;
                case 20:
                    C2790i1.m14028V(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, false);
                    break;
                case 21:
                    C2790i1.m14040d0(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, false);
                    break;
                case 22:
                    C2790i1.m14027U(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, false);
                    break;
                case 23:
                    C2790i1.m14024R(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, false);
                    break;
                case 24:
                    C2790i1.m14023Q(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, false);
                    break;
                case 25:
                    C2790i1.m14019M(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, false);
                    break;
                case 26:
                    C2790i1.m14036b0(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1);
                    break;
                case 27:
                    C2790i1.m14029W(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, c2827v0.m14638v(i14));
                    break;
                case 28:
                    C2790i1.m14020N(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1);
                    break;
                case 29:
                    z11 = false;
                    C2790i1.m14038c0(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, false);
                    break;
                case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
                    z11 = false;
                    C2790i1.m14022P(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, false);
                    break;
                case 31:
                    z11 = false;
                    C2790i1.m14030X(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, false);
                    break;
                case Barcode.FORMAT_EAN_13 /* 32 */:
                    z11 = false;
                    C2790i1.m14031Y(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, false);
                    break;
                case 33:
                    z11 = false;
                    C2790i1.m14032Z(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, false);
                    break;
                case 34:
                    z11 = false;
                    C2790i1.m14034a0(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, false);
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    C2790i1.m14021O(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, z10);
                    break;
                case 36:
                    C2790i1.m14025S(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, z10);
                    break;
                case 37:
                    C2790i1.m14028V(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, z10);
                    break;
                case 38:
                    C2790i1.m14040d0(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, z10);
                    break;
                case 39:
                    C2790i1.m14027U(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, z10);
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    C2790i1.m14024R(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, z10);
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    C2790i1.m14023Q(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, z10);
                    break;
                case 42:
                    C2790i1.m14019M(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, z10);
                    break;
                case 43:
                    C2790i1.m14038c0(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, z10);
                    break;
                case 44:
                    C2790i1.m14022P(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, z10);
                    break;
                case 45:
                    C2790i1.m14030X(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, z10);
                    break;
                case 46:
                    C2790i1.m14031Y(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, z10);
                    break;
                case 47:
                    C2790i1.m14032Z(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, z10);
                    break;
                case 48:
                    C2790i1.m14034a0(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, z10);
                    break;
                case 49:
                    C2790i1.m14026T(c2827v0.m14613V(i14), (List) unsafe.getObject(t8, jM14585W), interfaceC2823t1, c2827v0.m14638v(i14));
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    c2827v0.m14642x0(interfaceC2823t1, iM14613V, unsafe.getObject(t8, jM14585W), i14);
                    break;
                case 51:
                    if (c2827v0.m14605I(t8, iM14613V, i14)) {
                        interfaceC2823t1.mo14293p(iM14613V, m14587Y(t8, jM14585W));
                    }
                    break;
                case 52:
                    if (c2827v0.m14605I(t8, iM14613V, i14)) {
                        interfaceC2823t1.mo14239B(iM14613V, m14588Z(t8, jM14585W));
                    }
                    break;
                case 53:
                    if (c2827v0.m14605I(t8, iM14613V, i14)) {
                        interfaceC2823t1.mo14303u(iM14613V, m14590b0(t8, jM14585W));
                    }
                    break;
                case 54:
                    if (c2827v0.m14605I(t8, iM14613V, i14)) {
                        interfaceC2823t1.mo14273f(iM14613V, m14590b0(t8, jM14585W));
                    }
                    break;
                case 55:
                    if (c2827v0.m14605I(t8, iM14613V, i14)) {
                        interfaceC2823t1.mo14277h(iM14613V, m14589a0(t8, jM14585W));
                    }
                    break;
                case 56:
                    if (c2827v0.m14605I(t8, iM14613V, i14)) {
                        interfaceC2823t1.mo14299s(iM14613V, m14590b0(t8, jM14585W));
                    }
                    break;
                case 57:
                    if (c2827v0.m14605I(t8, iM14613V, i14)) {
                        interfaceC2823t1.mo14267c(iM14613V, m14589a0(t8, jM14585W));
                    }
                    break;
                case 58:
                    if (c2827v0.m14605I(t8, iM14613V, i14)) {
                        interfaceC2823t1.mo14304v(iM14613V, m14586X(t8, jM14585W));
                    }
                    break;
                case 59:
                    if (c2827v0.m14605I(t8, iM14613V, i14)) {
                        c2827v0.m14643y0(iM14613V, unsafe.getObject(t8, jM14585W), interfaceC2823t1);
                    }
                    break;
                case 60:
                    if (c2827v0.m14605I(t8, iM14613V, i14)) {
                        interfaceC2823t1.mo14251N(iM14613V, unsafe.getObject(t8, jM14585W), c2827v0.m14638v(i14));
                    }
                    break;
                case 61:
                    if (c2827v0.m14605I(t8, iM14613V, i14)) {
                        interfaceC2823t1.mo14250M(iM14613V, (AbstractC2785h) unsafe.getObject(t8, jM14585W));
                    }
                    break;
                case 62:
                    if (c2827v0.m14605I(t8, iM14613V, i14)) {
                        interfaceC2823t1.mo14291o(iM14613V, m14589a0(t8, jM14585W));
                    }
                    break;
                case 63:
                    if (c2827v0.m14605I(t8, iM14613V, i14)) {
                        interfaceC2823t1.mo14242E(iM14613V, m14589a0(t8, jM14585W));
                    }
                    break;
                case Barcode.FORMAT_EAN_8 /* 64 */:
                    if (c2827v0.m14605I(t8, iM14613V, i14)) {
                        interfaceC2823t1.mo14305w(iM14613V, m14589a0(t8, jM14585W));
                    }
                    break;
                case 65:
                    if (c2827v0.m14605I(t8, iM14613V, i14)) {
                        interfaceC2823t1.mo14279i(iM14613V, m14590b0(t8, jM14585W));
                    }
                    break;
                case 66:
                    if (c2827v0.m14605I(t8, iM14613V, i14)) {
                        interfaceC2823t1.mo14245H(iM14613V, m14589a0(t8, jM14585W));
                    }
                    break;
                case 67:
                    if (c2827v0.m14605I(t8, iM14613V, i14)) {
                        interfaceC2823t1.mo14287m(iM14613V, m14590b0(t8, jM14585W));
                    }
                    break;
                case 68:
                    if (c2827v0.m14605I(t8, iM14613V, i14)) {
                        interfaceC2823t1.mo14248K(iM14613V, unsafe.getObject(t8, jM14585W), c2827v0.m14638v(i14));
                    }
                    break;
                default:
                    break;
            }
            i14 += 3;
            i15 = i11;
            i13 = i10;
            entry = entry;
        }
        while (entry != null) {
            c2827v0.f11194p.mo14422j(interfaceC2823t1, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        c2827v0.m14644z0(c2827v0.f11193o, t8, interfaceC2823t1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX INFO: renamed from: w0 */
    public final void m14640w0(T t8, InterfaceC2823t1 interfaceC2823t1) {
        Iterator itM14551g;
        Map.Entry<?, ?> entry;
        m14644z0(this.f11193o, t8, interfaceC2823t1);
        if (this.f11184f) {
            C2824u<T> c2824uMo14415c = this.f11194p.mo14415c(t8);
            if (c2824uMo14415c.m14556m()) {
                itM14551g = null;
                entry = null;
            } else {
                itM14551g = c2824uMo14415c.m14551g();
                entry = (Map.Entry) itM14551g.next();
            }
        } else {
            itM14551g = null;
            entry = null;
        }
        for (int length = this.f11179a.length - 3; length >= 0; length -= 3) {
            int iM14637u0 = m14637u0(length);
            int iM14613V = m14613V(length);
            while (entry != null && this.f11194p.mo14413a(entry) > iM14613V) {
                this.f11194p.mo14422j(interfaceC2823t1, entry);
                entry = itM14551g.hasNext() ? (Map.Entry) itM14551g.next() : null;
            }
            switch (m14596t0(iM14637u0)) {
                case 0:
                    if (m14600A(t8, length)) {
                        interfaceC2823t1.mo14293p(iM14613V, m14594o(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 1:
                    if (m14600A(t8, length)) {
                        interfaceC2823t1.mo14239B(iM14613V, m14595s(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 2:
                    if (m14600A(t8, length)) {
                        interfaceC2823t1.mo14303u(iM14613V, m14581K(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 3:
                    if (m14600A(t8, length)) {
                        interfaceC2823t1.mo14273f(iM14613V, m14581K(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 4:
                    if (m14600A(t8, length)) {
                        interfaceC2823t1.mo14277h(iM14613V, m14598y(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 5:
                    if (m14600A(t8, length)) {
                        interfaceC2823t1.mo14299s(iM14613V, m14581K(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 6:
                    if (m14600A(t8, length)) {
                        interfaceC2823t1.mo14267c(iM14613V, m14598y(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 7:
                    if (m14600A(t8, length)) {
                        interfaceC2823t1.mo14304v(iM14613V, m14591l(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 8:
                    if (m14600A(t8, length)) {
                        m14643y0(iM14613V, C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1);
                    }
                    break;
                case 9:
                    if (m14600A(t8, length)) {
                        interfaceC2823t1.mo14251N(iM14613V, C2814q1.m14425C(t8, m14585W(iM14637u0)), m14638v(length));
                    }
                    break;
                case 10:
                    if (m14600A(t8, length)) {
                        interfaceC2823t1.mo14250M(iM14613V, (AbstractC2785h) C2814q1.m14425C(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 11:
                    if (m14600A(t8, length)) {
                        interfaceC2823t1.mo14291o(iM14613V, m14598y(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 12:
                    if (m14600A(t8, length)) {
                        interfaceC2823t1.mo14242E(iM14613V, m14598y(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 13:
                    if (m14600A(t8, length)) {
                        interfaceC2823t1.mo14305w(iM14613V, m14598y(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 14:
                    if (m14600A(t8, length)) {
                        interfaceC2823t1.mo14279i(iM14613V, m14581K(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 15:
                    if (m14600A(t8, length)) {
                        interfaceC2823t1.mo14245H(iM14613V, m14598y(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 16:
                    if (m14600A(t8, length)) {
                        interfaceC2823t1.mo14287m(iM14613V, m14581K(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 17:
                    if (m14600A(t8, length)) {
                        interfaceC2823t1.mo14248K(iM14613V, C2814q1.m14425C(t8, m14585W(iM14637u0)), m14638v(length));
                    }
                    break;
                case MlKitException.UNSUPPORTED /* 18 */:
                    C2790i1.m14021O(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, false);
                    break;
                case 19:
                    C2790i1.m14025S(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, false);
                    break;
                case 20:
                    C2790i1.m14028V(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, false);
                    break;
                case 21:
                    C2790i1.m14040d0(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, false);
                    break;
                case 22:
                    C2790i1.m14027U(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, false);
                    break;
                case 23:
                    C2790i1.m14024R(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, false);
                    break;
                case 24:
                    C2790i1.m14023Q(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, false);
                    break;
                case 25:
                    C2790i1.m14019M(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, false);
                    break;
                case 26:
                    C2790i1.m14036b0(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1);
                    break;
                case 27:
                    C2790i1.m14029W(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, m14638v(length));
                    break;
                case 28:
                    C2790i1.m14020N(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1);
                    break;
                case 29:
                    C2790i1.m14038c0(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, false);
                    break;
                case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
                    C2790i1.m14022P(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, false);
                    break;
                case 31:
                    C2790i1.m14030X(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, false);
                    break;
                case Barcode.FORMAT_EAN_13 /* 32 */:
                    C2790i1.m14031Y(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, false);
                    break;
                case 33:
                    C2790i1.m14032Z(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, false);
                    break;
                case 34:
                    C2790i1.m14034a0(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, false);
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    C2790i1.m14021O(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, true);
                    break;
                case 36:
                    C2790i1.m14025S(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, true);
                    break;
                case 37:
                    C2790i1.m14028V(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, true);
                    break;
                case 38:
                    C2790i1.m14040d0(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, true);
                    break;
                case 39:
                    C2790i1.m14027U(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, true);
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    C2790i1.m14024R(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, true);
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    C2790i1.m14023Q(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, true);
                    break;
                case 42:
                    C2790i1.m14019M(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, true);
                    break;
                case 43:
                    C2790i1.m14038c0(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, true);
                    break;
                case 44:
                    C2790i1.m14022P(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, true);
                    break;
                case 45:
                    C2790i1.m14030X(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, true);
                    break;
                case 46:
                    C2790i1.m14031Y(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, true);
                    break;
                case 47:
                    C2790i1.m14032Z(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, true);
                    break;
                case 48:
                    C2790i1.m14034a0(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, true);
                    break;
                case 49:
                    C2790i1.m14026T(m14613V(length), (List) C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1, m14638v(length));
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    m14642x0(interfaceC2823t1, iM14613V, C2814q1.m14425C(t8, m14585W(iM14637u0)), length);
                    break;
                case 51:
                    if (m14605I(t8, iM14613V, length)) {
                        interfaceC2823t1.mo14293p(iM14613V, m14587Y(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 52:
                    if (m14605I(t8, iM14613V, length)) {
                        interfaceC2823t1.mo14239B(iM14613V, m14588Z(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 53:
                    if (m14605I(t8, iM14613V, length)) {
                        interfaceC2823t1.mo14303u(iM14613V, m14590b0(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 54:
                    if (m14605I(t8, iM14613V, length)) {
                        interfaceC2823t1.mo14273f(iM14613V, m14590b0(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 55:
                    if (m14605I(t8, iM14613V, length)) {
                        interfaceC2823t1.mo14277h(iM14613V, m14589a0(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 56:
                    if (m14605I(t8, iM14613V, length)) {
                        interfaceC2823t1.mo14299s(iM14613V, m14590b0(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 57:
                    if (m14605I(t8, iM14613V, length)) {
                        interfaceC2823t1.mo14267c(iM14613V, m14589a0(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 58:
                    if (m14605I(t8, iM14613V, length)) {
                        interfaceC2823t1.mo14304v(iM14613V, m14586X(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 59:
                    if (m14605I(t8, iM14613V, length)) {
                        m14643y0(iM14613V, C2814q1.m14425C(t8, m14585W(iM14637u0)), interfaceC2823t1);
                    }
                    break;
                case 60:
                    if (m14605I(t8, iM14613V, length)) {
                        interfaceC2823t1.mo14251N(iM14613V, C2814q1.m14425C(t8, m14585W(iM14637u0)), m14638v(length));
                    }
                    break;
                case 61:
                    if (m14605I(t8, iM14613V, length)) {
                        interfaceC2823t1.mo14250M(iM14613V, (AbstractC2785h) C2814q1.m14425C(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 62:
                    if (m14605I(t8, iM14613V, length)) {
                        interfaceC2823t1.mo14291o(iM14613V, m14589a0(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 63:
                    if (m14605I(t8, iM14613V, length)) {
                        interfaceC2823t1.mo14242E(iM14613V, m14589a0(t8, m14585W(iM14637u0)));
                    }
                    break;
                case Barcode.FORMAT_EAN_8 /* 64 */:
                    if (m14605I(t8, iM14613V, length)) {
                        interfaceC2823t1.mo14305w(iM14613V, m14589a0(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 65:
                    if (m14605I(t8, iM14613V, length)) {
                        interfaceC2823t1.mo14279i(iM14613V, m14590b0(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 66:
                    if (m14605I(t8, iM14613V, length)) {
                        interfaceC2823t1.mo14245H(iM14613V, m14589a0(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 67:
                    if (m14605I(t8, iM14613V, length)) {
                        interfaceC2823t1.mo14287m(iM14613V, m14590b0(t8, m14585W(iM14637u0)));
                    }
                    break;
                case 68:
                    if (m14605I(t8, iM14613V, length)) {
                        interfaceC2823t1.mo14248K(iM14613V, C2814q1.m14425C(t8, m14585W(iM14637u0)), m14638v(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f11194p.mo14422j(interfaceC2823t1, entry);
            entry = itM14551g.hasNext() ? (Map.Entry) itM14551g.next() : null;
        }
    }

    /* JADX INFO: renamed from: x */
    public final <UT, UB> int m14641x(AbstractC2805n1<UT, UB> abstractC2805n1, T t8) {
        return abstractC2805n1.mo14356h(abstractC2805n1.mo14355g(t8));
    }

    /* JADX INFO: renamed from: x0 */
    public final <K, V> void m14642x0(InterfaceC2823t1 interfaceC2823t1, int i10, Object obj, int i11) {
        if (obj != null) {
            this.f11195q.mo14342b(m14636u(i11));
            interfaceC2823t1.mo14247J(i10, null, this.f11195q.mo14345e(obj));
        }
    }

    /* JADX INFO: renamed from: y0 */
    public final void m14643y0(int i10, Object obj, InterfaceC2823t1 interfaceC2823t1) {
        if (obj instanceof String) {
            interfaceC2823t1.mo14271e(i10, (String) obj);
        } else {
            interfaceC2823t1.mo14250M(i10, (AbstractC2785h) obj);
        }
    }

    /* JADX INFO: renamed from: z0 */
    public final <UT, UB> void m14644z0(AbstractC2805n1<UT, UB> abstractC2805n1, T t8, InterfaceC2823t1 interfaceC2823t1) {
        abstractC2805n1.mo14368t(abstractC2805n1.mo14355g(t8), interfaceC2823t1);
    }
}
