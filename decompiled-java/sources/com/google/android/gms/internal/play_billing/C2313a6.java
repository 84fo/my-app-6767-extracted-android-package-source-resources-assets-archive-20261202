package com.google.android.gms.internal.play_billing;

import backtraceio.library.services.BacktraceMetrics;
import com.appsflyer.share.attribution.RequestError;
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

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.a6 */
/* JADX INFO: loaded from: classes.dex */
public final class C2313a6<T> implements InterfaceC2390h6<T> {

    /* JADX INFO: renamed from: l */
    public static final int[] f9072l = new int[0];

    /* JADX INFO: renamed from: m */
    public static final Unsafe f9073m = C2314a7.m11626k();

    /* JADX INFO: renamed from: a */
    public final int[] f9074a;

    /* JADX INFO: renamed from: b */
    public final Object[] f9075b;

    /* JADX INFO: renamed from: c */
    public final int f9076c;

    /* JADX INFO: renamed from: d */
    public final int f9077d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC2565x5 f9078e;

    /* JADX INFO: renamed from: f */
    public final boolean f9079f;

    /* JADX INFO: renamed from: g */
    public final int[] f9080g;

    /* JADX INFO: renamed from: h */
    public final int f9081h;

    /* JADX INFO: renamed from: i */
    public final int f9082i;

    /* JADX INFO: renamed from: j */
    public final AbstractC2522t6 f9083j;

    /* JADX INFO: renamed from: k */
    public final AbstractC2377g4 f9084k;

    public C2313a6(int[] iArr, Object[] objArr, int i10, int i11, InterfaceC2565x5 interfaceC2565x5, boolean z10, int[] iArr2, int i12, int i13, C2335c6 c2335c6, C2400i5 c2400i5, AbstractC2522t6 abstractC2522t6, AbstractC2377g4 abstractC2377g4, C2510s5 c2510s5) {
        this.f9074a = iArr;
        this.f9075b = objArr;
        this.f9076c = i10;
        this.f9077d = i11;
        boolean z11 = false;
        if (abstractC2377g4 != null && (interfaceC2565x5 instanceof AbstractC2487q4)) {
            z11 = true;
        }
        this.f9079f = z11;
        this.f9080g = iArr2;
        this.f9081h = i12;
        this.f9082i = i13;
        this.f9083j = abstractC2522t6;
        this.f9084k = abstractC2377g4;
        this.f9078e = interfaceC2565x5;
    }

    /* JADX INFO: renamed from: B */
    public static int m11574B(int i10) {
        return (i10 >>> 20) & 255;
    }

    /* JADX INFO: renamed from: D */
    public static long m11575D(Object obj, long j10) {
        return ((Long) C2314a7.m11625j(obj, j10)).longValue();
    }

    /* JADX INFO: renamed from: K */
    public static Field m11576K(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e10) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields), e10);
        }
    }

    /* JADX INFO: renamed from: L */
    public static void m11577L(Object obj) {
        if (!m11579q(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    /* JADX INFO: renamed from: p */
    public static boolean m11578p(Object obj, int i10, InterfaceC2390h6 interfaceC2390h6) {
        return interfaceC2390h6.mo11592a(C2314a7.m11625j(obj, i10 & 1048575));
    }

    /* JADX INFO: renamed from: q */
    public static boolean m11579q(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC2520t4) {
            return ((AbstractC2520t4) obj).m12132l();
        }
        return true;
    }

    /* JADX INFO: renamed from: u */
    public static final void m11580u(int i10, Object obj, InterfaceC2402i7 interfaceC2402i7) {
        if (obj instanceof String) {
            interfaceC2402i7.mo11681n(i10, (String) obj);
        } else {
            interfaceC2402i7.mo11660E(i10, (AbstractC2508s3) obj);
        }
    }

    /* JADX INFO: renamed from: w */
    public static C2533u6 m11581w(Object obj) {
        AbstractC2520t4 abstractC2520t4 = (AbstractC2520t4) obj;
        C2533u6 c2533u6 = abstractC2520t4.zzc;
        if (c2533u6 != C2533u6.m12155c()) {
            return c2533u6;
        }
        C2533u6 c2533u6M12157f = C2533u6.m12157f();
        abstractC2520t4.zzc = c2533u6M12157f;
        return c2533u6M12157f;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0261  */
    /* JADX WARN: Code duplicated, block: B:127:0x0267  */
    /* JADX WARN: Code duplicated, block: B:130:0x0285  */
    /* JADX WARN: Code duplicated, block: B:131:0x0288  */
    /* JADX WARN: Code duplicated, block: B:171:0x0347  */
    /* JADX WARN: Code duplicated, block: B:189:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:190:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:193:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:194:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:196:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:197:0x03c3  */
    /* JADX INFO: renamed from: x */
    public static C2313a6 m11582x(Class cls, InterfaceC2532u5 interfaceC2532u5, C2335c6 c2335c6, C2400i5 c2400i5, AbstractC2522t6 abstractC2522t6, AbstractC2377g4 abstractC2377g4, C2510s5 c2510s5) {
        int i10;
        int iCharAt;
        int i11;
        int i12;
        int i13;
        int[] iArr;
        int i14;
        int i15;
        int i16;
        int i17;
        char cCharAt;
        int i18;
        int i19;
        char cCharAt2;
        int i20;
        char cCharAt3;
        int i21;
        char cCharAt4;
        int i22;
        char cCharAt5;
        int i23;
        char cCharAt6;
        int i24;
        char cCharAt7;
        int i25;
        int i26;
        int i27;
        int i28;
        int iObjectFieldOffset;
        int i29;
        char c10;
        int i30;
        int i31;
        int i32;
        int i33;
        Field fieldM11576K;
        int iObjectFieldOffset2;
        int i34;
        char cCharAt8;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        int i43;
        Object obj;
        Field fieldM11576K2;
        int i44;
        Object obj2;
        Field fieldM11576K3;
        int i45;
        char cCharAt9;
        int i46;
        char cCharAt10;
        int i47;
        char cCharAt11;
        int i48;
        char cCharAt12;
        if (!(interfaceC2532u5 instanceof C2379g6)) {
            throw null;
        }
        C2379g6 c2379g6 = (C2379g6) interfaceC2532u5;
        String strM11817a = c2379g6.m11817a();
        int length = strM11817a.length();
        char c11 = 55296;
        if (strM11817a.charAt(0) >= 55296) {
            int i49 = 1;
            while (true) {
                i10 = i49 + 1;
                if (strM11817a.charAt(i49) < 55296) {
                    break;
                }
                i49 = i10;
            }
        } else {
            i10 = 1;
        }
        int i50 = i10 + 1;
        int iCharAt2 = strM11817a.charAt(i10);
        if (iCharAt2 >= 55296) {
            int i51 = iCharAt2 & 8191;
            int i52 = 13;
            while (true) {
                i48 = i50 + 1;
                cCharAt12 = strM11817a.charAt(i50);
                if (cCharAt12 < 55296) {
                    break;
                }
                i51 |= (cCharAt12 & 8191) << i52;
                i52 += 13;
                i50 = i48;
            }
            iCharAt2 = i51 | (cCharAt12 << i52);
            i50 = i48;
        }
        if (iCharAt2 == 0) {
            i15 = 0;
            i13 = 0;
            iCharAt = 0;
            i14 = 0;
            i12 = 0;
            i16 = 0;
            iArr = f9072l;
            i11 = 0;
        } else {
            int i53 = i50 + 1;
            int iCharAt3 = strM11817a.charAt(i50);
            if (iCharAt3 >= 55296) {
                int i54 = iCharAt3 & 8191;
                int i55 = 13;
                while (true) {
                    i24 = i53 + 1;
                    cCharAt7 = strM11817a.charAt(i53);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt7 & 8191) << i55;
                    i55 += 13;
                    i53 = i24;
                }
                iCharAt3 = i54 | (cCharAt7 << i55);
                i53 = i24;
            }
            int i56 = i53 + 1;
            int iCharAt4 = strM11817a.charAt(i53);
            if (iCharAt4 >= 55296) {
                int i57 = iCharAt4 & 8191;
                int i58 = 13;
                while (true) {
                    i23 = i56 + 1;
                    cCharAt6 = strM11817a.charAt(i56);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i57 |= (cCharAt6 & 8191) << i58;
                    i58 += 13;
                    i56 = i23;
                }
                iCharAt4 = i57 | (cCharAt6 << i58);
                i56 = i23;
            }
            int i59 = i56 + 1;
            int iCharAt5 = strM11817a.charAt(i56);
            if (iCharAt5 >= 55296) {
                int i60 = iCharAt5 & 8191;
                int i61 = 13;
                while (true) {
                    i22 = i59 + 1;
                    cCharAt5 = strM11817a.charAt(i59);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i60 |= (cCharAt5 & 8191) << i61;
                    i61 += 13;
                    i59 = i22;
                }
                iCharAt5 = i60 | (cCharAt5 << i61);
                i59 = i22;
            }
            int i62 = i59 + 1;
            int iCharAt6 = strM11817a.charAt(i59);
            if (iCharAt6 >= 55296) {
                int i63 = iCharAt6 & 8191;
                int i64 = 13;
                while (true) {
                    i21 = i62 + 1;
                    cCharAt4 = strM11817a.charAt(i62);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i63 |= (cCharAt4 & 8191) << i64;
                    i64 += 13;
                    i62 = i21;
                }
                iCharAt6 = i63 | (cCharAt4 << i64);
                i62 = i21;
            }
            int i65 = i62 + 1;
            iCharAt = strM11817a.charAt(i62);
            if (iCharAt >= 55296) {
                int i66 = iCharAt & 8191;
                int i67 = 13;
                while (true) {
                    i20 = i65 + 1;
                    cCharAt3 = strM11817a.charAt(i65);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i66 |= (cCharAt3 & 8191) << i67;
                    i67 += 13;
                    i65 = i20;
                }
                iCharAt = i66 | (cCharAt3 << i67);
                i65 = i20;
            }
            int i68 = i65 + 1;
            int iCharAt7 = strM11817a.charAt(i65);
            if (iCharAt7 >= 55296) {
                int i69 = iCharAt7 & 8191;
                int i70 = 13;
                while (true) {
                    i19 = i68 + 1;
                    cCharAt2 = strM11817a.charAt(i68);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i69 |= (cCharAt2 & 8191) << i70;
                    i70 += 13;
                    i68 = i19;
                }
                iCharAt7 = i69 | (cCharAt2 << i70);
                i68 = i19;
            }
            int i71 = i68 + 1;
            if (strM11817a.charAt(i68) >= 55296) {
                while (true) {
                    i18 = i71 + 1;
                    if (strM11817a.charAt(i71) < 55296) {
                        break;
                    }
                    i71 = i18;
                }
                i71 = i18;
            }
            int i72 = i71 + 1;
            int iCharAt8 = strM11817a.charAt(i71);
            if (iCharAt8 >= 55296) {
                int i73 = iCharAt8 & 8191;
                int i74 = 13;
                while (true) {
                    i17 = i72 + 1;
                    cCharAt = strM11817a.charAt(i72);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i73 |= (cCharAt & 8191) << i74;
                    i74 += 13;
                    i72 = i17;
                }
                iCharAt8 = i73 | (cCharAt << i74);
                i72 = i17;
            }
            int i75 = iCharAt3 + iCharAt3 + iCharAt4;
            int[] iArr2 = new int[iCharAt8 + iCharAt7 + iCharAt3];
            i11 = iCharAt3;
            i50 = i72;
            i12 = iCharAt6;
            i13 = i75;
            iArr = iArr2;
            int i76 = iCharAt7;
            i14 = iCharAt5;
            i15 = i76;
            i16 = iCharAt8;
        }
        Unsafe unsafe = f9073m;
        Object[] objArrM11818b = c2379g6.m11818b();
        Class<?> cls2 = c2379g6.zza().getClass();
        int i77 = i16 + i15;
        int i78 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i78];
        int i79 = i16;
        int i80 = i77;
        int i81 = 0;
        int i82 = 0;
        while (i50 < length) {
            int i83 = i50 + 1;
            int iCharAt9 = strM11817a.charAt(i50);
            if (iCharAt9 >= c11) {
                int i84 = iCharAt9 & 8191;
                int i85 = i83;
                int i86 = 13;
                while (true) {
                    i47 = i85 + 1;
                    cCharAt11 = strM11817a.charAt(i85);
                    if (cCharAt11 < c11) {
                        break;
                    }
                    i84 |= (cCharAt11 & 8191) << i86;
                    i86 += 13;
                    i85 = i47;
                }
                iCharAt9 = i84 | (cCharAt11 << i86);
                i25 = i47;
            } else {
                i25 = i83;
            }
            int i87 = i25 + 1;
            int iCharAt10 = strM11817a.charAt(i25);
            if (iCharAt10 >= c11) {
                int i88 = iCharAt10 & 8191;
                int i89 = i87;
                int i90 = 13;
                while (true) {
                    i46 = i89 + 1;
                    cCharAt10 = strM11817a.charAt(i89);
                    if (cCharAt10 < c11) {
                        break;
                    }
                    i88 |= (cCharAt10 & 8191) << i90;
                    i90 += 13;
                    i89 = i46;
                }
                iCharAt10 = i88 | (cCharAt10 << i90);
                i26 = i46;
            } else {
                i26 = i87;
            }
            if ((iCharAt10 & Barcode.FORMAT_UPC_E) != 0) {
                iArr[i81] = i82;
                i81++;
            }
            int i91 = iCharAt10 & 255;
            C2379g6 c2379g7 = c2379g6;
            int i92 = iCharAt10 & Barcode.FORMAT_PDF417;
            if (i91 >= 51) {
                int i93 = i26 + 1;
                int iCharAt11 = strM11817a.charAt(i26);
                char c12 = 55296;
                if (iCharAt11 >= 55296) {
                    int i94 = iCharAt11 & 8191;
                    int i95 = i93;
                    int i96 = 13;
                    while (true) {
                        i45 = i95 + 1;
                        cCharAt9 = strM11817a.charAt(i95);
                        if (cCharAt9 < c12) {
                            break;
                        }
                        i94 |= (cCharAt9 & 8191) << i96;
                        i96 += 13;
                        i95 = i45;
                        c12 = 55296;
                    }
                    iCharAt11 = i94 | (cCharAt9 << i96);
                    i40 = i45;
                } else {
                    i40 = i93;
                }
                i30 = i40;
                int i97 = i91 - 51;
                i27 = length;
                if (i97 == 9 || i97 == 17) {
                    i41 = i13 + 1;
                    int i98 = i82 / 3;
                    objArr[i98 + i98 + 1] = objArrM11818b[i13];
                } else {
                    if (i97 != 12) {
                        i42 = i92;
                    } else if (c2379g7.zzc() == 1 || i92 != 0) {
                        i41 = i13 + 1;
                        int i99 = i82 / 3;
                        objArr[i99 + i99 + 1] = objArrM11818b[i13];
                    } else {
                        i42 = 0;
                    }
                    i43 = iCharAt11 + iCharAt11;
                    obj = objArrM11818b[i43];
                    i92 = i42;
                    if (obj instanceof Field) {
                        fieldM11576K2 = (Field) obj;
                    } else {
                        fieldM11576K2 = m11576K(cls2, (String) obj);
                        objArrM11818b[i43] = fieldM11576K2;
                        iArr[i80] = i82;
                        i80++;
                    }
                    int i100 = i11;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM11576K2);
                    i44 = i43 + 1;
                    obj2 = objArrM11818b[i44];
                    i28 = i100;
                    if (obj2 instanceof Field) {
                        fieldM11576K3 = (Field) obj2;
                    } else {
                        fieldM11576K3 = m11576K(cls2, (String) obj2);
                        objArrM11818b[i44] = fieldM11576K3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM11576K3);
                    strM11817a = strM11817a;
                    i32 = iObjectFieldOffset3;
                    i33 = 0;
                    c10 = 55296;
                }
                i13 = i41;
                i42 = i92;
                i43 = iCharAt11 + iCharAt11;
                obj = objArrM11818b[i43];
                i92 = i42;
                if (obj instanceof Field) {
                    fieldM11576K2 = (Field) obj;
                } else {
                    fieldM11576K2 = m11576K(cls2, (String) obj);
                    objArrM11818b[i43] = fieldM11576K2;
                    iArr[i80] = i82;
                    i80++;
                }
                int i101 = i11;
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM11576K2);
                i44 = i43 + 1;
                obj2 = objArrM11818b[i44];
                i28 = i101;
                if (obj2 instanceof Field) {
                    fieldM11576K3 = (Field) obj2;
                } else {
                    fieldM11576K3 = m11576K(cls2, (String) obj2);
                    objArrM11818b[i44] = fieldM11576K3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM11576K3);
                strM11817a = strM11817a;
                i32 = iObjectFieldOffset4;
                i33 = 0;
                c10 = 55296;
            } else {
                i27 = length;
                i28 = i11;
                int i102 = i13 + 1;
                Field fieldM11576K4 = m11576K(cls2, (String) objArrM11818b[i13]);
                if (i91 == 9 || i91 == 17) {
                    int i103 = i82 / 3;
                    objArr[i103 + i103 + 1] = fieldM11576K4.getType();
                } else {
                    if (i91 != 27) {
                        if (i91 == 49) {
                            i13 += 2;
                            i35 = 1;
                        } else if (i91 == 12 || i91 == 30 || i91 == 44) {
                            if (c2379g7.zzc() == 1 || i92 != 0) {
                                i13 += 2;
                                int i104 = i82 / 3;
                                objArr[i104 + i104 + 1] = objArrM11818b[i102];
                            } else {
                                i13 = i102;
                                i92 = 0;
                            }
                        } else if (i91 == 50) {
                            int i105 = i13 + 2;
                            int i106 = i79 + 1;
                            iArr[i79] = i82;
                            int i107 = i82 / 3;
                            int i108 = i107 + i107;
                            objArr[i108] = objArrM11818b[i102];
                            if (i92 != 0) {
                                objArr[i108 + 1] = objArrM11818b[i105];
                                i13 += 3;
                                i79 = i106;
                            } else {
                                i13 = i105;
                                i79 = i106;
                                i92 = 0;
                            }
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM11576K4);
                        i29 = 1048575;
                        if ((iCharAt10 & Barcode.FORMAT_AZTEC) != 0 || i91 > 17) {
                            c10 = 55296;
                            i30 = i26;
                            i31 = i92;
                            i32 = iObjectFieldOffset;
                            i33 = 0;
                        } else {
                            int i109 = i26 + 1;
                            int iCharAt12 = strM11817a.charAt(i26);
                            if (iCharAt12 >= 55296) {
                                int i110 = iCharAt12 & 8191;
                                int i111 = 13;
                                while (true) {
                                    i34 = i109 + 1;
                                    cCharAt8 = strM11817a.charAt(i109);
                                    if (cCharAt8 < 55296) {
                                        break;
                                    }
                                    i110 |= (cCharAt8 & 8191) << i111;
                                    i111 += 13;
                                    i109 = i34;
                                }
                                iCharAt12 = i110 | (cCharAt8 << i111);
                                i109 = i34;
                            }
                            int i112 = i28 + i28 + (iCharAt12 / 32);
                            Object obj3 = objArrM11818b[i112];
                            int i113 = i109;
                            if (obj3 instanceof Field) {
                                fieldM11576K = (Field) obj3;
                            } else {
                                fieldM11576K = m11576K(cls2, (String) obj3);
                                objArrM11818b[i112] = fieldM11576K;
                            }
                            int i114 = iCharAt12;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM11576K);
                            int i115 = i114 % 32;
                            i32 = iObjectFieldOffset;
                            i30 = i113;
                            c10 = 55296;
                            i33 = i115;
                        }
                        int i116 = i82 + 1;
                        iArr3[i82] = iCharAt9;
                        int i117 = i82 + 2;
                        i36 = i31;
                        if ((iCharAt10 & Barcode.FORMAT_UPC_A) != 0) {
                            i37 = 536870912;
                        } else {
                            i37 = 0;
                        }
                        if ((iCharAt10 & Barcode.FORMAT_QR_CODE) != 0) {
                            i38 = 268435456;
                        } else {
                            i38 = 0;
                        }
                        if (i36 != 0) {
                            i39 = Integer.MIN_VALUE;
                        } else {
                            i39 = 0;
                        }
                        iArr3[i116] = i37 | i38 | i39 | (i91 << 20) | i32;
                        i82 += 3;
                        iArr3[i117] = (i33 << 20) | i29;
                        strM11817a = strM11817a;
                        c11 = c10;
                        c2379g6 = c2379g7;
                        i50 = i30;
                        length = i27;
                        i11 = i28;
                    } else {
                        i35 = 1;
                        i13 += 2;
                    }
                    int i118 = i82 / 3;
                    objArr[i118 + i118 + i35] = objArrM11818b[i102];
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM11576K4);
                    i29 = 1048575;
                    if ((iCharAt10 & Barcode.FORMAT_AZTEC) != 0) {
                    }
                    c10 = 55296;
                    i30 = i26;
                    i31 = i92;
                    i32 = iObjectFieldOffset;
                    i33 = 0;
                    int i119 = i82 + 1;
                    iArr3[i82] = iCharAt9;
                    int i1110 = i82 + 2;
                    i36 = i31;
                    if ((iCharAt10 & Barcode.FORMAT_UPC_A) != 0) {
                        i37 = 536870912;
                    } else {
                        i37 = 0;
                    }
                    if ((iCharAt10 & Barcode.FORMAT_QR_CODE) != 0) {
                        i38 = 268435456;
                    } else {
                        i38 = 0;
                    }
                    if (i36 != 0) {
                        i39 = Integer.MIN_VALUE;
                    } else {
                        i39 = 0;
                    }
                    iArr3[i119] = i37 | i38 | i39 | (i91 << 20) | i32;
                    i82 += 3;
                    iArr3[i1110] = (i33 << 20) | i29;
                    strM11817a = strM11817a;
                    c11 = c10;
                    c2379g6 = c2379g7;
                    i50 = i30;
                    length = i27;
                    i11 = i28;
                }
                i13 = i102;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM11576K4);
                i29 = 1048575;
                if ((iCharAt10 & Barcode.FORMAT_AZTEC) != 0) {
                }
                c10 = 55296;
                i30 = i26;
                i31 = i92;
                i32 = iObjectFieldOffset;
                i33 = 0;
                int i1111 = i82 + 1;
                iArr3[i82] = iCharAt9;
                int i1112 = i82 + 2;
                i36 = i31;
                if ((iCharAt10 & Barcode.FORMAT_UPC_A) != 0) {
                    i37 = 536870912;
                } else {
                    i37 = 0;
                }
                if ((iCharAt10 & Barcode.FORMAT_QR_CODE) != 0) {
                    i38 = 268435456;
                } else {
                    i38 = 0;
                }
                if (i36 != 0) {
                    i39 = Integer.MIN_VALUE;
                } else {
                    i39 = 0;
                }
                iArr3[i1111] = i37 | i38 | i39 | (i91 << 20) | i32;
                i82 += 3;
                iArr3[i1112] = (i33 << 20) | i29;
                strM11817a = strM11817a;
                c11 = c10;
                c2379g6 = c2379g7;
                i50 = i30;
                length = i27;
                i11 = i28;
            }
            i29 = iObjectFieldOffset2;
            i31 = i92;
            int i1113 = i82 + 1;
            iArr3[i82] = iCharAt9;
            int i1114 = i82 + 2;
            i36 = i31;
            if ((iCharAt10 & Barcode.FORMAT_UPC_A) != 0) {
                i37 = 536870912;
            } else {
                i37 = 0;
            }
            if ((iCharAt10 & Barcode.FORMAT_QR_CODE) != 0) {
                i38 = 268435456;
            } else {
                i38 = 0;
            }
            if (i36 != 0) {
                i39 = Integer.MIN_VALUE;
            } else {
                i39 = 0;
            }
            iArr3[i1113] = i37 | i38 | i39 | (i91 << 20) | i32;
            i82 += 3;
            iArr3[i1114] = (i33 << 20) | i29;
            strM11817a = strM11817a;
            c11 = c10;
            c2379g6 = c2379g7;
            i50 = i30;
            length = i27;
            i11 = i28;
        }
        return new C2313a6(iArr3, objArr, i14, i12, c2379g6.zza(), false, iArr, i16, i77, c2335c6, c2400i5, abstractC2522t6, abstractC2377g4, c2510s5);
    }

    /* JADX INFO: renamed from: y */
    public static int m11583y(Object obj, long j10) {
        return ((Integer) C2314a7.m11625j(obj, j10)).intValue();
    }

    /* JADX INFO: renamed from: A */
    public final int m11584A(int i10, int i11) {
        int[] iArr = this.f9074a;
        int length = (iArr.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int i14 = iArr[i13];
            if (i10 == i14) {
                return i13;
            }
            if (i10 < i14) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: C */
    public final int m11585C(int i10) {
        return this.f9074a[i10 + 1];
    }

    /* JADX INFO: renamed from: E */
    public final InterfaceC2553w4 m11586E(int i10) {
        int i11 = i10 / 3;
        return (InterfaceC2553w4) this.f9075b[i11 + i11 + 1];
    }

    /* JADX INFO: renamed from: F */
    public final InterfaceC2390h6 m11587F(int i10) {
        Object[] objArr = this.f9075b;
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        InterfaceC2390h6 interfaceC2390h6 = (InterfaceC2390h6) objArr[i12];
        if (interfaceC2390h6 != null) {
            return interfaceC2390h6;
        }
        InterfaceC2390h6 interfaceC2390h6M11757b = C2357e6.m11756a().m11757b((Class) objArr[i12 + 1]);
        objArr[i12] = interfaceC2390h6M11757b;
        return interfaceC2390h6M11757b;
    }

    /* JADX INFO: renamed from: G */
    public final Object m11588G(Object obj, int i10, Object obj2, AbstractC2522t6 abstractC2522t6, Object obj3) {
        InterfaceC2553w4 interfaceC2553w4M11586E;
        int i11 = this.f9074a[i10];
        Object objM11625j = C2314a7.m11625j(obj, m11585C(i10) & 1048575);
        if (objM11625j == null || (interfaceC2553w4M11586E = m11586E(i10)) == null) {
            return obj2;
        }
        ((C2488q5) m11589H(i10)).m12066c();
        Iterator it = ((C2499r5) objM11625j).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!interfaceC2553w4M11586E.mo11700a(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = abstractC2522t6.mo12139a(obj3);
                }
                int iM12063b = C2488q5.m12063b(null, entry.getKey(), entry.getValue());
                AbstractC2508s3 abstractC2508s3 = AbstractC2508s3.f9397b;
                byte[] bArr = new byte[iM12063b];
                boolean z10 = AbstractC2311a4.f9069b;
                C2563x3 c2563x3 = new C2563x3(bArr, 0, iM12063b);
                try {
                    C2488q5.m12064d(c2563x3, null, entry.getKey(), entry.getValue());
                    ((C2533u6) obj2).m12164j((i11 << 3) | 2, C2464o3.m12011a(c2563x3, bArr));
                    it.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return obj2;
    }

    /* JADX INFO: renamed from: H */
    public final Object m11589H(int i10) {
        int i11 = i10 / 3;
        return this.f9075b[i11 + i11];
    }

    /* JADX INFO: renamed from: I */
    public final Object m11590I(Object obj, int i10) {
        InterfaceC2390h6 interfaceC2390h6M11587F = m11587F(i10);
        int iM11585C = m11585C(i10) & 1048575;
        if (!m11605n(obj, i10)) {
            return interfaceC2390h6M11587F.zze();
        }
        Object object = f9073m.getObject(obj, iM11585C);
        if (m11579q(object)) {
            return object;
        }
        Object objZze = interfaceC2390h6M11587F.zze();
        if (object != null) {
            interfaceC2390h6M11587F.mo11594c(objZze, object);
        }
        return objZze;
    }

    /* JADX INFO: renamed from: J */
    public final Object m11591J(Object obj, int i10, int i11) {
        InterfaceC2390h6 interfaceC2390h6M11587F = m11587F(i11);
        if (!m11608s(obj, i10, i11)) {
            return interfaceC2390h6M11587F.zze();
        }
        Object object = f9073m.getObject(obj, m11585C(i11) & 1048575);
        if (m11579q(object)) {
            return object;
        }
        Object objZze = interfaceC2390h6M11587F.zze();
        if (object != null) {
            interfaceC2390h6M11587F.mo11594c(objZze, object);
        }
        return objZze;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x008d  */
    /* JADX WARN: Code duplicated, block: B:43:0x009c  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b2 A[LOOP:1: B:44:0x00a1->B:49:0x00b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00c6 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC2390h6
    /* JADX INFO: renamed from: a */
    public final boolean mo11592a(Object obj) {
        int i10;
        int i11;
        List list;
        InterfaceC2390h6 interfaceC2390h6M11587F;
        int i12;
        int i13 = 0;
        int i14 = 0;
        int i15 = 1048575;
        while (i13 < this.f9081h) {
            int i16 = this.f9080g[i13];
            int iM11585C = m11585C(i16);
            int[] iArr = this.f9074a;
            int i17 = iArr[i16 + 2];
            int i18 = i17 & 1048575;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i15) {
                if (i18 != 1048575) {
                    i14 = f9073m.getInt(obj, i18);
                }
                i11 = i14;
                i10 = i18;
            } else {
                i10 = i15;
                i11 = i14;
            }
            Object obj2 = obj;
            if ((268435456 & iM11585C) != 0 && !m11606o(obj2, i16, i10, i11, i19)) {
                return false;
            }
            int iM11574B = m11574B(iM11585C);
            if (iM11574B == 9 || iM11574B == 17) {
                if (m11606o(obj2, i16, i10, i11, i19) && !m11578p(obj2, iM11585C, m11587F(i16))) {
                    return false;
                }
            } else if (iM11574B == 27) {
                list = (List) C2314a7.m11625j(obj2, iM11585C & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    interfaceC2390h6M11587F = m11587F(i16);
                    for (i12 = 0; i12 < list.size(); i12++) {
                        if (!interfaceC2390h6M11587F.mo11592a(list.get(i12))) {
                            return false;
                        }
                    }
                }
            } else if (iM11574B == 60 || iM11574B == 68) {
                if (m11608s(obj2, iArr[i16], i16) && !m11578p(obj2, iM11585C, m11587F(i16))) {
                    return false;
                }
            } else if (iM11574B == 49) {
                list = (List) C2314a7.m11625j(obj2, iM11585C & 1048575);
                if (list.isEmpty()) {
                    interfaceC2390h6M11587F = m11587F(i16);
                    while (i12 < list.size()) {
                        if (!interfaceC2390h6M11587F.mo11592a(list.get(i12))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iM11574B == 50 && !((C2499r5) C2314a7.m11625j(obj2, iM11585C & 1048575)).isEmpty()) {
                ((C2488q5) m11589H(i16)).m12066c();
                throw null;
            }
            i13++;
            obj = obj2;
            i15 = i10;
            i14 = i11;
        }
        return !this.f9079f || ((AbstractC2487q4) obj).zzb.m11908i();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC2390h6
    /* JADX INFO: renamed from: b */
    public final void mo11593b(Object obj) {
        if (m11579q(obj)) {
            if (obj instanceof AbstractC2520t4) {
                AbstractC2520t4 abstractC2520t4 = (AbstractC2520t4) obj;
                abstractC2520t4.m12131j(Integer.MAX_VALUE);
                abstractC2520t4.zza = 0;
                abstractC2520t4.m12130h();
            }
            int[] iArr = this.f9074a;
            for (int i10 = 0; i10 < iArr.length; i10 += 3) {
                int iM11585C = m11585C(i10);
                int i11 = 1048575 & iM11585C;
                int iM11574B = m11574B(iM11585C);
                long j10 = i11;
                if (iM11574B != 9) {
                    if (iM11574B != 60 && iM11574B != 68) {
                        switch (iM11574B) {
                            case 17:
                                if (m11605n(obj, i10)) {
                                    m11587F(i10).mo11593b(f9073m.getObject(obj, j10));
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
                                ((InterfaceC2575y4) C2314a7.m11625j(obj, j10)).zzb();
                                break;
                            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                                Unsafe unsafe = f9073m;
                                Object object = unsafe.getObject(obj, j10);
                                if (object != null) {
                                    ((C2499r5) object).m12079c();
                                    unsafe.putObject(obj, j10, object);
                                }
                                break;
                        }
                    } else if (m11608s(obj, iArr[i10], i10)) {
                        m11587F(i10).mo11593b(f9073m.getObject(obj, j10));
                    }
                } else if (m11605n(obj, i10)) {
                    m11587F(i10).mo11593b(f9073m.getObject(obj, j10));
                }
            }
            this.f9083j.mo12140b(obj);
            if (this.f9079f) {
                this.f9084k.mo11815a(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2390h6
    /* JADX INFO: renamed from: c */
    public final void mo11594c(Object obj, Object obj2) {
        m11577L(obj);
        obj2.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f9074a;
            if (i10 >= iArr.length) {
                C2401i6.m11875u(this.f9083j, obj, obj2);
                if (this.f9079f) {
                    C2401i6.m11874t(this.f9084k, obj, obj2);
                    return;
                }
                return;
            }
            int iM11585C = m11585C(i10);
            int i11 = 1048575 & iM11585C;
            int iM11574B = m11574B(iM11585C);
            int i12 = iArr[i10];
            long j10 = i11;
            switch (iM11574B) {
                case 0:
                    if (m11605n(obj2, i10)) {
                        C2314a7.m11634s(obj, j10, C2314a7.m11620e(obj2, j10));
                        m11600i(obj, i10);
                    }
                    break;
                case 1:
                    if (m11605n(obj2, i10)) {
                        C2314a7.m11635t(obj, j10, C2314a7.m11621f(obj2, j10));
                        m11600i(obj, i10);
                    }
                    break;
                case 2:
                    if (m11605n(obj2, i10)) {
                        C2314a7.m11637v(obj, j10, C2314a7.m11623h(obj2, j10));
                        m11600i(obj, i10);
                    }
                    break;
                case 3:
                    if (m11605n(obj2, i10)) {
                        C2314a7.m11637v(obj, j10, C2314a7.m11623h(obj2, j10));
                        m11600i(obj, i10);
                    }
                    break;
                case 4:
                    if (m11605n(obj2, i10)) {
                        C2314a7.m11636u(obj, j10, C2314a7.m11622g(obj2, j10));
                        m11600i(obj, i10);
                    }
                    break;
                case 5:
                    if (m11605n(obj2, i10)) {
                        C2314a7.m11637v(obj, j10, C2314a7.m11623h(obj2, j10));
                        m11600i(obj, i10);
                    }
                    break;
                case 6:
                    if (m11605n(obj2, i10)) {
                        C2314a7.m11636u(obj, j10, C2314a7.m11622g(obj2, j10));
                        m11600i(obj, i10);
                    }
                    break;
                case 7:
                    if (m11605n(obj2, i10)) {
                        C2314a7.m11632q(obj, j10, C2314a7.m11612A(obj2, j10));
                        m11600i(obj, i10);
                    }
                    break;
                case 8:
                    if (m11605n(obj2, i10)) {
                        C2314a7.m11638w(obj, j10, C2314a7.m11625j(obj2, j10));
                        m11600i(obj, i10);
                    }
                    break;
                case 9:
                    m11598g(obj, obj2, i10);
                    break;
                case 10:
                    if (m11605n(obj2, i10)) {
                        C2314a7.m11638w(obj, j10, C2314a7.m11625j(obj2, j10));
                        m11600i(obj, i10);
                    }
                    break;
                case 11:
                    if (m11605n(obj2, i10)) {
                        C2314a7.m11636u(obj, j10, C2314a7.m11622g(obj2, j10));
                        m11600i(obj, i10);
                    }
                    break;
                case 12:
                    if (m11605n(obj2, i10)) {
                        C2314a7.m11636u(obj, j10, C2314a7.m11622g(obj2, j10));
                        m11600i(obj, i10);
                    }
                    break;
                case 13:
                    if (m11605n(obj2, i10)) {
                        C2314a7.m11636u(obj, j10, C2314a7.m11622g(obj2, j10));
                        m11600i(obj, i10);
                    }
                    break;
                case 14:
                    if (m11605n(obj2, i10)) {
                        C2314a7.m11637v(obj, j10, C2314a7.m11623h(obj2, j10));
                        m11600i(obj, i10);
                    }
                    break;
                case 15:
                    if (m11605n(obj2, i10)) {
                        C2314a7.m11636u(obj, j10, C2314a7.m11622g(obj2, j10));
                        m11600i(obj, i10);
                    }
                    break;
                case 16:
                    if (m11605n(obj2, i10)) {
                        C2314a7.m11637v(obj, j10, C2314a7.m11623h(obj2, j10));
                        m11600i(obj, i10);
                    }
                    break;
                case 17:
                    m11598g(obj, obj2, i10);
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
                    InterfaceC2575y4 interfaceC2575y4Mo11719s = (InterfaceC2575y4) C2314a7.m11625j(obj, j10);
                    InterfaceC2575y4 interfaceC2575y4 = (InterfaceC2575y4) C2314a7.m11625j(obj2, j10);
                    int size = interfaceC2575y4Mo11719s.size();
                    int size2 = interfaceC2575y4.size();
                    if (size > 0 && size2 > 0) {
                        if (!interfaceC2575y4Mo11719s.zzc()) {
                            interfaceC2575y4Mo11719s = interfaceC2575y4Mo11719s.mo11719s(size2 + size);
                        }
                        interfaceC2575y4Mo11719s.addAll(interfaceC2575y4);
                    }
                    if (size > 0) {
                        interfaceC2575y4 = interfaceC2575y4Mo11719s;
                    }
                    C2314a7.m11638w(obj, j10, interfaceC2575y4);
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    AbstractC2522t6 abstractC2522t6 = C2401i6.f9218a;
                    C2314a7.m11638w(obj, j10, C2510s5.m12101a(C2314a7.m11625j(obj, j10), C2314a7.m11625j(obj2, j10)));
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
                    if (m11608s(obj2, i12, i10)) {
                        C2314a7.m11638w(obj, j10, C2314a7.m11625j(obj2, j10));
                        m11601j(obj, i12, i10);
                    }
                    break;
                case 60:
                    m11599h(obj, obj2, i10);
                    break;
                case 61:
                case 62:
                case 63:
                case Barcode.FORMAT_EAN_8 /* 64 */:
                case 65:
                case 66:
                case 67:
                    if (m11608s(obj2, i12, i10)) {
                        C2314a7.m11638w(obj, j10, C2314a7.m11625j(obj2, j10));
                        m11601j(obj, i12, i10);
                    }
                    break;
                case 68:
                    m11599h(obj, obj2, i10);
                    break;
            }
            i10 += 3;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2390h6
    /* JADX INFO: renamed from: d */
    public final boolean mo11595d(Object obj, Object obj2) {
        boolean zM11859e;
        for (int i10 = 0; i10 < this.f9074a.length; i10 += 3) {
            int iM11585C = m11585C(i10);
            int iM11574B = m11574B(iM11585C);
            if (iM11574B <= 50 || iM11574B >= 69) {
                long j10 = iM11585C & 1048575;
                switch (iM11574B) {
                    case 0:
                        if (!m11604m(obj, obj2, i10) || Double.doubleToLongBits(C2314a7.m11620e(obj, j10)) != Double.doubleToLongBits(C2314a7.m11620e(obj2, j10))) {
                            return false;
                        }
                        continue;
                        break;
                    case 1:
                        if (!m11604m(obj, obj2, i10) || Float.floatToIntBits(C2314a7.m11621f(obj, j10)) != Float.floatToIntBits(C2314a7.m11621f(obj2, j10))) {
                            return false;
                        }
                        continue;
                        break;
                    case 2:
                        if (!m11604m(obj, obj2, i10) || C2314a7.m11623h(obj, j10) != C2314a7.m11623h(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 3:
                        if (!m11604m(obj, obj2, i10) || C2314a7.m11623h(obj, j10) != C2314a7.m11623h(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 4:
                        if (!m11604m(obj, obj2, i10) || C2314a7.m11622g(obj, j10) != C2314a7.m11622g(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 5:
                        if (!m11604m(obj, obj2, i10) || C2314a7.m11623h(obj, j10) != C2314a7.m11623h(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 6:
                        if (!m11604m(obj, obj2, i10) || C2314a7.m11622g(obj, j10) != C2314a7.m11622g(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 7:
                        if (!m11604m(obj, obj2, i10) || C2314a7.m11612A(obj, j10) != C2314a7.m11612A(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 8:
                        if (!m11604m(obj, obj2, i10) || !C2401i6.m11859e(C2314a7.m11625j(obj, j10), C2314a7.m11625j(obj2, j10))) {
                            return false;
                        }
                        continue;
                        break;
                    case 9:
                        if (!m11604m(obj, obj2, i10) || !C2401i6.m11859e(C2314a7.m11625j(obj, j10), C2314a7.m11625j(obj2, j10))) {
                            return false;
                        }
                        continue;
                        break;
                    case 10:
                        if (!m11604m(obj, obj2, i10) || !C2401i6.m11859e(C2314a7.m11625j(obj, j10), C2314a7.m11625j(obj2, j10))) {
                            return false;
                        }
                        continue;
                        break;
                    case 11:
                        if (!m11604m(obj, obj2, i10) || C2314a7.m11622g(obj, j10) != C2314a7.m11622g(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 12:
                        if (!m11604m(obj, obj2, i10) || C2314a7.m11622g(obj, j10) != C2314a7.m11622g(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 13:
                        if (!m11604m(obj, obj2, i10) || C2314a7.m11622g(obj, j10) != C2314a7.m11622g(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 14:
                        if (!m11604m(obj, obj2, i10) || C2314a7.m11623h(obj, j10) != C2314a7.m11623h(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 15:
                        if (!m11604m(obj, obj2, i10) || C2314a7.m11622g(obj, j10) != C2314a7.m11622g(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 16:
                        if (!m11604m(obj, obj2, i10) || C2314a7.m11623h(obj, j10) != C2314a7.m11623h(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 17:
                        if (!m11604m(obj, obj2, i10) || !C2401i6.m11859e(C2314a7.m11625j(obj, j10), C2314a7.m11625j(obj2, j10))) {
                            return false;
                        }
                        continue;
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
                        zM11859e = C2401i6.m11859e(C2314a7.m11625j(obj, j10), C2314a7.m11625j(obj2, j10));
                        break;
                    case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                        zM11859e = C2401i6.m11859e(C2314a7.m11625j(obj, j10), C2314a7.m11625j(obj2, j10));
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
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case Barcode.FORMAT_EAN_8 /* 64 */:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        if (!m11607r(obj, obj2, i10) || !C2401i6.m11859e(C2314a7.m11625j(obj, j10), C2314a7.m11625j(obj2, j10))) {
                            return false;
                        }
                        continue;
                        break;
                    default:
                        continue;
                }
                if (!zM11859e) {
                    return false;
                }
            }
        }
        int i11 = this.f9082i;
        while (true) {
            int[] iArr = this.f9080g;
            if (i11 >= iArr.length) {
                if (!((AbstractC2520t4) obj).zzc.equals(((AbstractC2520t4) obj2).zzc)) {
                    return false;
                }
                if (this.f9079f) {
                    return ((AbstractC2487q4) obj).zzb.equals(((AbstractC2487q4) obj2).zzb);
                }
                return true;
            }
            int i12 = iArr[i11];
            if (!m11607r(obj, obj2, i12)) {
                return false;
            }
            if (!m11608s(obj, 0, i12)) {
                long jM11585C = m11585C(i12) & 1048575;
                if (!C2401i6.m11859e(C2314a7.m11625j(obj, jM11585C), C2314a7.m11625j(obj2, jM11585C))) {
                    return false;
                }
            }
            i11++;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.lang.Throwable] */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC2390h6
    /* JADX INFO: renamed from: e */
    public final void mo11596e(Object obj, InterfaceC2402i7 interfaceC2402i7) {
        Map.Entry entry;
        boolean z10;
        int i10;
        C2477p5 c2477p5;
        C2313a6<T> c2313a6 = this;
        C2477p5 c2477p6 = null;
        if (c2313a6.f9079f) {
            C2421k4 c2421k4 = ((AbstractC2487q4) obj).zzb;
            if (c2421k4.f9233a.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) c2421k4.m11905f().next();
            }
        } else {
            entry = null;
        }
        int[] iArr = c2313a6.f9074a;
        Unsafe unsafe = f9073m;
        int i11 = 1048575;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i13 < iArr.length) {
            int iM11585C = c2313a6.m11585C(i13);
            int iM11574B = m11574B(iM11585C);
            int i15 = iArr[i13];
            if (iM11574B <= 17) {
                int i16 = iArr[i13 + 2];
                z10 = true;
                int i17 = i16 & i11;
                if (i17 != i12) {
                    i14 = i17 == i11 ? 0 : unsafe.getInt(obj, i17);
                    i12 = i17;
                }
                i10 = 1 << (i16 >>> 20);
            } else {
                z10 = true;
                i10 = 0;
            }
            if (entry != null) {
                ?? r17 = c2477p6;
                throw r17;
            }
            long j10 = iM11585C & i11;
            switch (iM11574B) {
                case 0:
                    c2477p5 = c2477p6;
                    if (c2313a6.m11606o(obj, i13, i12, i14, i10)) {
                        interfaceC2402i7.mo11668a(i15, C2314a7.m11620e(obj, j10));
                    }
                    break;
                case 1:
                    c2477p5 = c2477p6;
                    if (c2313a6.m11606o(obj, i13, i12, i14, i10)) {
                        interfaceC2402i7.mo11661F(i15, C2314a7.m11621f(obj, j10));
                    }
                    break;
                case 2:
                    c2477p5 = c2477p6;
                    if (c2313a6.m11606o(obj, i13, i12, i14, i10)) {
                        interfaceC2402i7.mo11678k(i15, unsafe.getLong(obj, j10));
                    }
                    break;
                case 3:
                    c2477p5 = c2477p6;
                    if (c2313a6.m11606o(obj, i13, i12, i14, i10)) {
                        interfaceC2402i7.mo11658C(i15, unsafe.getLong(obj, j10));
                    }
                    break;
                case 4:
                    c2477p5 = c2477p6;
                    if (c2313a6.m11606o(obj, i13, i12, i14, i10)) {
                        interfaceC2402i7.mo11682o(i15, unsafe.getInt(obj, j10));
                    }
                    break;
                case 5:
                    c2477p5 = c2477p6;
                    if (c2313a6.m11606o(obj, i13, i12, i14, i10)) {
                        interfaceC2402i7.mo11667L(i15, unsafe.getLong(obj, j10));
                    }
                    break;
                case 6:
                    c2477p5 = c2477p6;
                    if (c2313a6.m11606o(obj, i13, i12, i14, i10)) {
                        interfaceC2402i7.mo11671d(i15, unsafe.getInt(obj, j10));
                    }
                    break;
                case 7:
                    c2477p5 = c2477p6;
                    if (c2313a6.m11606o(obj, i13, i12, i14, i10)) {
                        interfaceC2402i7.mo11676i(i15, C2314a7.m11612A(obj, j10));
                    }
                    break;
                case 8:
                    c2477p5 = c2477p6;
                    if (c2313a6.m11606o(obj, i13, i12, i14, i10)) {
                        m11580u(i15, unsafe.getObject(obj, j10), interfaceC2402i7);
                    }
                    break;
                case 9:
                    c2477p5 = c2477p6;
                    if (c2313a6.m11606o(obj, i13, i12, i14, i10)) {
                        interfaceC2402i7.mo11663H(i15, unsafe.getObject(obj, j10), c2313a6.m11587F(i13));
                    }
                    break;
                case 10:
                    c2477p5 = c2477p6;
                    if (c2313a6.m11606o(obj, i13, i12, i14, i10)) {
                        interfaceC2402i7.mo11660E(i15, (AbstractC2508s3) unsafe.getObject(obj, j10));
                    }
                    break;
                case 11:
                    c2477p5 = c2477p6;
                    if (c2313a6.m11606o(obj, i13, i12, i14, i10)) {
                        interfaceC2402i7.mo11666K(i15, unsafe.getInt(obj, j10));
                    }
                    break;
                case 12:
                    c2477p5 = c2477p6;
                    if (c2313a6.m11606o(obj, i13, i12, i14, i10)) {
                        interfaceC2402i7.mo11672e(i15, unsafe.getInt(obj, j10));
                    }
                    break;
                case 13:
                    c2477p5 = c2477p6;
                    if (c2313a6.m11606o(obj, i13, i12, i14, i10)) {
                        interfaceC2402i7.mo11692y(i15, unsafe.getInt(obj, j10));
                    }
                    break;
                case 14:
                    c2477p5 = c2477p6;
                    if (c2313a6.m11606o(obj, i13, i12, i14, i10)) {
                        interfaceC2402i7.mo11677j(i15, unsafe.getLong(obj, j10));
                    }
                    break;
                case 15:
                    c2477p5 = c2477p6;
                    if (c2313a6.m11606o(obj, i13, i12, i14, i10)) {
                        interfaceC2402i7.mo11690w(i15, unsafe.getInt(obj, j10));
                    }
                    break;
                case 16:
                    c2477p5 = c2477p6;
                    if (c2313a6.m11606o(obj, i13, i12, i14, i10)) {
                        interfaceC2402i7.mo11685r(i15, unsafe.getLong(obj, j10));
                    }
                    break;
                case 17:
                    c2477p5 = c2477p6;
                    if (c2313a6.m11606o(obj, i13, i12, i14, i10)) {
                        interfaceC2402i7.mo11686s(i15, unsafe.getObject(obj, j10), c2313a6.m11587F(i13));
                    }
                    break;
                case MlKitException.UNSUPPORTED /* 18 */:
                    c2477p5 = c2477p6;
                    C2401i6.m11877w(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, false);
                    break;
                case 19:
                    c2477p5 = c2477p6;
                    C2401i6.m11850A(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, false);
                    break;
                case 20:
                    c2477p5 = c2477p6;
                    C2401i6.m11852C(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, false);
                    break;
                case 21:
                    c2477p5 = c2477p6;
                    C2401i6.m11858d(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, false);
                    break;
                case 22:
                    c2477p5 = c2477p6;
                    C2401i6.m11851B(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, false);
                    break;
                case 23:
                    c2477p5 = c2477p6;
                    C2401i6.m11880z(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, false);
                    break;
                case 24:
                    c2477p5 = c2477p6;
                    C2401i6.m11879y(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, false);
                    break;
                case 25:
                    c2477p5 = c2477p6;
                    C2401i6.m11876v(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, false);
                    break;
                case 26:
                    c2477p5 = c2477p6;
                    int i18 = iArr[i13];
                    List list = (List) unsafe.getObject(obj, j10);
                    AbstractC2522t6 abstractC2522t6 = C2401i6.f9218a;
                    if (list != null && !list.isEmpty()) {
                        interfaceC2402i7.mo11664I(i18, list);
                    }
                    break;
                case 27:
                    c2477p5 = c2477p6;
                    int i19 = iArr[i13];
                    List list2 = (List) unsafe.getObject(obj, j10);
                    InterfaceC2390h6 interfaceC2390h6M11587F = c2313a6.m11587F(i13);
                    AbstractC2522t6 abstractC2522t7 = C2401i6.f9218a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i20 = 0; i20 < list2.size(); i20++) {
                            ((C2322b4) interfaceC2402i7).mo11663H(i19, list2.get(i20), interfaceC2390h6M11587F);
                        }
                    }
                    break;
                case 28:
                    c2477p5 = c2477p6;
                    int i21 = iArr[i13];
                    List list3 = (List) unsafe.getObject(obj, j10);
                    AbstractC2522t6 abstractC2522t8 = C2401i6.f9218a;
                    if (list3 != null && !list3.isEmpty()) {
                        interfaceC2402i7.mo11675h(i21, list3);
                    }
                    break;
                case 29:
                    c2477p5 = c2477p6;
                    C2401i6.m11857c(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, false);
                    break;
                case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
                    c2477p5 = c2477p6;
                    C2401i6.m11878x(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, false);
                    break;
                case 31:
                    c2477p5 = c2477p6;
                    C2401i6.m11853D(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, false);
                    break;
                case Barcode.FORMAT_EAN_13 /* 32 */:
                    c2477p5 = c2477p6;
                    C2401i6.m11854E(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, false);
                    break;
                case 33:
                    c2477p5 = c2477p6;
                    C2401i6.m11855a(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, false);
                    break;
                case 34:
                    c2477p5 = c2477p6;
                    C2401i6.m11856b(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, false);
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    c2477p5 = c2477p6;
                    C2401i6.m11877w(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, z10);
                    break;
                case 36:
                    c2477p5 = c2477p6;
                    C2401i6.m11850A(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, z10);
                    break;
                case 37:
                    c2477p5 = c2477p6;
                    C2401i6.m11852C(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, z10);
                    break;
                case 38:
                    c2477p5 = c2477p6;
                    C2401i6.m11858d(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, z10);
                    break;
                case 39:
                    c2477p5 = c2477p6;
                    C2401i6.m11851B(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, z10);
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    c2477p5 = c2477p6;
                    C2401i6.m11880z(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, z10);
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    c2477p5 = c2477p6;
                    C2401i6.m11879y(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, z10);
                    break;
                case 42:
                    c2477p5 = c2477p6;
                    C2401i6.m11876v(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, z10);
                    break;
                case 43:
                    c2477p5 = c2477p6;
                    C2401i6.m11857c(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, z10);
                    break;
                case 44:
                    c2477p5 = c2477p6;
                    C2401i6.m11878x(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, z10);
                    break;
                case 45:
                    c2477p5 = c2477p6;
                    C2401i6.m11853D(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, z10);
                    break;
                case 46:
                    c2477p5 = c2477p6;
                    C2401i6.m11854E(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, z10);
                    break;
                case 47:
                    c2477p5 = c2477p6;
                    C2401i6.m11855a(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, z10);
                    break;
                case 48:
                    c2477p5 = c2477p6;
                    C2401i6.m11856b(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC2402i7, z10);
                    break;
                case 49:
                    int i22 = iArr[i13];
                    List list4 = (List) unsafe.getObject(obj, j10);
                    InterfaceC2390h6 interfaceC2390h6M11587F2 = c2313a6.m11587F(i13);
                    AbstractC2522t6 abstractC2522t9 = C2401i6.f9218a;
                    if (list4 != null && !list4.isEmpty()) {
                        int i23 = 0;
                        while (i23 < list4.size()) {
                            ((C2322b4) interfaceC2402i7).mo11686s(i22, list4.get(i23), interfaceC2390h6M11587F2);
                            i23++;
                            c2477p6 = c2477p6;
                        }
                    }
                    c2477p5 = c2477p6;
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    Object object = unsafe.getObject(obj, j10);
                    if (object != null) {
                        ((C2488q5) c2313a6.m11589H(i13)).m12066c();
                        interfaceC2402i7.mo11688u(i15, c2477p6, (C2499r5) object);
                    }
                    c2477p5 = c2477p6;
                    break;
                case 51:
                    if (c2313a6.m11608s(obj, i15, i13)) {
                        interfaceC2402i7.mo11668a(i15, ((Double) C2314a7.m11625j(obj, j10)).doubleValue());
                    }
                    c2477p5 = c2477p6;
                    break;
                case 52:
                    if (c2313a6.m11608s(obj, i15, i13)) {
                        interfaceC2402i7.mo11661F(i15, ((Float) C2314a7.m11625j(obj, j10)).floatValue());
                    }
                    c2477p5 = c2477p6;
                    break;
                case 53:
                    if (c2313a6.m11608s(obj, i15, i13)) {
                        interfaceC2402i7.mo11678k(i15, m11575D(obj, j10));
                    }
                    c2477p5 = c2477p6;
                    break;
                case 54:
                    if (c2313a6.m11608s(obj, i15, i13)) {
                        interfaceC2402i7.mo11658C(i15, m11575D(obj, j10));
                    }
                    c2477p5 = c2477p6;
                    break;
                case 55:
                    if (c2313a6.m11608s(obj, i15, i13)) {
                        interfaceC2402i7.mo11682o(i15, m11583y(obj, j10));
                    }
                    c2477p5 = c2477p6;
                    break;
                case 56:
                    if (c2313a6.m11608s(obj, i15, i13)) {
                        interfaceC2402i7.mo11667L(i15, m11575D(obj, j10));
                    }
                    c2477p5 = c2477p6;
                    break;
                case 57:
                    if (c2313a6.m11608s(obj, i15, i13)) {
                        interfaceC2402i7.mo11671d(i15, m11583y(obj, j10));
                    }
                    c2477p5 = c2477p6;
                    break;
                case 58:
                    if (c2313a6.m11608s(obj, i15, i13)) {
                        interfaceC2402i7.mo11676i(i15, ((Boolean) C2314a7.m11625j(obj, j10)).booleanValue());
                    }
                    c2477p5 = c2477p6;
                    break;
                case 59:
                    if (c2313a6.m11608s(obj, i15, i13)) {
                        m11580u(i15, unsafe.getObject(obj, j10), interfaceC2402i7);
                    }
                    c2477p5 = c2477p6;
                    break;
                case 60:
                    if (c2313a6.m11608s(obj, i15, i13)) {
                        interfaceC2402i7.mo11663H(i15, unsafe.getObject(obj, j10), c2313a6.m11587F(i13));
                    }
                    c2477p5 = c2477p6;
                    break;
                case 61:
                    if (c2313a6.m11608s(obj, i15, i13)) {
                        interfaceC2402i7.mo11660E(i15, (AbstractC2508s3) unsafe.getObject(obj, j10));
                    }
                    c2477p5 = c2477p6;
                    break;
                case 62:
                    if (c2313a6.m11608s(obj, i15, i13)) {
                        interfaceC2402i7.mo11666K(i15, m11583y(obj, j10));
                    }
                    c2477p5 = c2477p6;
                    break;
                case 63:
                    if (c2313a6.m11608s(obj, i15, i13)) {
                        interfaceC2402i7.mo11672e(i15, m11583y(obj, j10));
                    }
                    c2477p5 = c2477p6;
                    break;
                case Barcode.FORMAT_EAN_8 /* 64 */:
                    if (c2313a6.m11608s(obj, i15, i13)) {
                        interfaceC2402i7.mo11692y(i15, m11583y(obj, j10));
                    }
                    c2477p5 = c2477p6;
                    break;
                case 65:
                    if (c2313a6.m11608s(obj, i15, i13)) {
                        interfaceC2402i7.mo11677j(i15, m11575D(obj, j10));
                    }
                    c2477p5 = c2477p6;
                    break;
                case 66:
                    if (c2313a6.m11608s(obj, i15, i13)) {
                        interfaceC2402i7.mo11690w(i15, m11583y(obj, j10));
                    }
                    c2477p5 = c2477p6;
                    break;
                case 67:
                    if (c2313a6.m11608s(obj, i15, i13)) {
                        interfaceC2402i7.mo11685r(i15, m11575D(obj, j10));
                    }
                    c2477p5 = c2477p6;
                    break;
                case 68:
                    if (c2313a6.m11608s(obj, i15, i13)) {
                        interfaceC2402i7.mo11686s(i15, unsafe.getObject(obj, j10), c2313a6.m11587F(i13));
                    }
                    c2477p5 = c2477p6;
                    break;
                default:
                    c2477p5 = c2477p6;
                    break;
            }
            i13 += 3;
            c2313a6 = this;
            c2477p6 = c2477p5;
            i11 = 1048575;
        }
        ?? r18 = c2477p6;
        if (entry != null) {
            throw r18;
        }
        ((AbstractC2520t4) obj).zzc.m12166l(interfaceC2402i7);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2390h6
    /* JADX INFO: renamed from: f */
    public final void mo11597f(Object obj, byte[] bArr, int i10, int i11, C2365f3 c2365f3) {
        m11610v(obj, bArr, i10, i11, 0, c2365f3);
    }

    /* JADX INFO: renamed from: g */
    public final void m11598g(Object obj, Object obj2, int i10) {
        if (m11605n(obj2, i10)) {
            int iM11585C = m11585C(i10) & 1048575;
            Unsafe unsafe = f9073m;
            long j10 = iM11585C;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f9074a[i10] + " is present but null: " + obj2.toString());
            }
            InterfaceC2390h6 interfaceC2390h6M11587F = m11587F(i10);
            if (!m11605n(obj, i10)) {
                if (m11579q(object)) {
                    Object objZze = interfaceC2390h6M11587F.zze();
                    interfaceC2390h6M11587F.mo11594c(objZze, object);
                    unsafe.putObject(obj, j10, objZze);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                m11600i(obj, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!m11579q(object2)) {
                Object objZze2 = interfaceC2390h6M11587F.zze();
                interfaceC2390h6M11587F.mo11594c(objZze2, object2);
                unsafe.putObject(obj, j10, objZze2);
                object2 = objZze2;
            }
            interfaceC2390h6M11587F.mo11594c(object2, object);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m11599h(Object obj, Object obj2, int i10) {
        int[] iArr = this.f9074a;
        int i11 = iArr[i10];
        if (m11608s(obj2, i11, i10)) {
            int iM11585C = m11585C(i10) & 1048575;
            Unsafe unsafe = f9073m;
            long j10 = iM11585C;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i10] + " is present but null: " + obj2.toString());
            }
            InterfaceC2390h6 interfaceC2390h6M11587F = m11587F(i10);
            if (!m11608s(obj, i11, i10)) {
                if (m11579q(object)) {
                    Object objZze = interfaceC2390h6M11587F.zze();
                    interfaceC2390h6M11587F.mo11594c(objZze, object);
                    unsafe.putObject(obj, j10, objZze);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                m11601j(obj, i11, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!m11579q(object2)) {
                Object objZze2 = interfaceC2390h6M11587F.zze();
                interfaceC2390h6M11587F.mo11594c(objZze2, object2);
                unsafe.putObject(obj, j10, objZze2);
                object2 = objZze2;
            }
            interfaceC2390h6M11587F.mo11594c(object2, object);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m11600i(Object obj, int i10) {
        int iM11611z = m11611z(i10);
        long j10 = 1048575 & iM11611z;
        if (j10 == 1048575) {
            return;
        }
        C2314a7.m11636u(obj, j10, (1 << (iM11611z >>> 20)) | C2314a7.m11622g(obj, j10));
    }

    /* JADX INFO: renamed from: j */
    public final void m11601j(Object obj, int i10, int i11) {
        C2314a7.m11636u(obj, m11611z(i11) & 1048575, i10);
    }

    /* JADX INFO: renamed from: k */
    public final void m11602k(Object obj, int i10, Object obj2) {
        f9073m.putObject(obj, m11585C(i10) & 1048575, obj2);
        m11600i(obj, i10);
    }

    /* JADX INFO: renamed from: l */
    public final void m11603l(Object obj, int i10, int i11, Object obj2) {
        f9073m.putObject(obj, m11585C(i11) & 1048575, obj2);
        m11601j(obj, i10, i11);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m11604m(Object obj, Object obj2, int i10) {
        return m11605n(obj, i10) == m11605n(obj2, i10);
    }

    /* JADX INFO: renamed from: n */
    public final boolean m11605n(Object obj, int i10) {
        int iM11611z = m11611z(i10);
        long j10 = iM11611z & 1048575;
        if (j10 != 1048575) {
            return (C2314a7.m11622g(obj, j10) & (1 << (iM11611z >>> 20))) != 0;
        }
        int iM11585C = m11585C(i10);
        long j11 = iM11585C & 1048575;
        switch (m11574B(iM11585C)) {
            case 0:
                return Double.doubleToRawLongBits(C2314a7.m11620e(obj, j11)) != 0;
            case 1:
                return Float.floatToRawIntBits(C2314a7.m11621f(obj, j11)) != 0;
            case 2:
                return C2314a7.m11623h(obj, j11) != 0;
            case 3:
                return C2314a7.m11623h(obj, j11) != 0;
            case 4:
                return C2314a7.m11622g(obj, j11) != 0;
            case 5:
                return C2314a7.m11623h(obj, j11) != 0;
            case 6:
                return C2314a7.m11622g(obj, j11) != 0;
            case 7:
                return C2314a7.m11612A(obj, j11);
            case 8:
                Object objM11625j = C2314a7.m11625j(obj, j11);
                if (objM11625j instanceof String) {
                    return !((String) objM11625j).isEmpty();
                }
                if (objM11625j instanceof AbstractC2508s3) {
                    return !AbstractC2508s3.f9397b.equals(objM11625j);
                }
                return m11609t();
            case 9:
                return C2314a7.m11625j(obj, j11) != null;
            case 10:
                return !AbstractC2508s3.f9397b.equals(C2314a7.m11625j(obj, j11));
            case 11:
                return C2314a7.m11622g(obj, j11) != 0;
            case 12:
                return C2314a7.m11622g(obj, j11) != 0;
            case 13:
                return C2314a7.m11622g(obj, j11) != 0;
            case 14:
                return C2314a7.m11623h(obj, j11) != 0;
            case 15:
                return C2314a7.m11622g(obj, j11) != 0;
            case 16:
                return C2314a7.m11623h(obj, j11) != 0;
            case 17:
                return C2314a7.m11625j(obj, j11) != null;
            default:
                return m11609t();
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m11606o(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return m11605n(obj, i10);
        }
        return (i12 & i13) != 0;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m11607r(Object obj, Object obj2, int i10) {
        long jM11611z = m11611z(i10) & 1048575;
        return C2314a7.m11622g(obj, jM11611z) == C2314a7.m11622g(obj2, jM11611z);
    }

    /* JADX INFO: renamed from: s */
    public final boolean m11608s(Object obj, int i10, int i11) {
        return C2314a7.m11622g(obj, (long) (m11611z(i11) & 1048575)) == i10;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m11609t() {
        throw new IllegalArgumentException();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 38661. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: v */
    public final int m11610v(java.lang.Object r34, byte[] r35, int r36, int r37, int r38, com.google.android.gms.internal.play_billing.C2365f3 r39) {
        /*
            Method dump skipped, instruction units count: 3866
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.C2313a6.m11610v(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.play_billing.f3):int");
    }

    /* JADX INFO: renamed from: z */
    public final int m11611z(int i10) {
        return this.f9074a[i10 + 2];
    }

    /* JADX WARN: Code duplicated, block: B:143:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f1  */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC2390h6
    public final int zza(Object obj) {
        int i10;
        int iM11552v;
        int iM11552v2;
        int iM11553w;
        int iM11552v3;
        int iM11552v4;
        int iM11552v5;
        int iM11721b;
        int iM11552v6;
        int iM11552v7;
        int iMo11711c;
        int iM11552v8;
        int iM11860f;
        int iM11867m;
        int size;
        int iM11871q;
        int iM11552v9;
        int iM11721b2;
        int iM11552v10;
        int iM11721b3;
        int iM11552v11;
        int iM11552v12;
        int iM11552v13;
        int iM11553w2;
        int iM11865k;
        int iM11552v14;
        int iM11552v15;
        int iM11860f2;
        int iM11552v16;
        int iM11552v17;
        C2313a6<T> c2313a6 = this;
        Unsafe unsafe = f9073m;
        int i11 = 0;
        int i12 = 0;
        int iM11552v18 = 0;
        int i13 = 1048575;
        while (true) {
            int[] iArr = c2313a6.f9074a;
            if (i11 >= iArr.length) {
                int iM12158a = iM11552v18 + ((AbstractC2520t4) obj).zzc.m12158a();
                if (!c2313a6.f9079f) {
                    return iM12158a;
                }
                C2478p6 c2478p6 = ((AbstractC2487q4) obj).zzb.f9233a;
                int iM12033c = c2478p6.m12033c();
                int iM11898c = 0;
                for (int i14 = 0; i14 < iM12033c; i14++) {
                    Map.Entry entryM12036g = c2478p6.m12036g(i14);
                    iM11898c += C2421k4.m11898c((InterfaceC2410j4) ((C2423k6) entryM12036g).m11910a(), entryM12036g.getValue());
                }
                for (Map.Entry entry : c2478p6.m12034d()) {
                    iM11898c += C2421k4.m11898c((InterfaceC2410j4) entry.getKey(), entry.getValue());
                }
                return iM12158a + iM11898c;
            }
            int iM11585C = c2313a6.m11585C(i11);
            int iM11574B = m11574B(iM11585C);
            int i15 = iArr[i11];
            int i16 = iArr[i11 + 2];
            int i17 = i16 & 1048575;
            if (iM11574B <= 17) {
                if (i17 != i13) {
                    i12 = i17 == 1048575 ? 0 : unsafe.getInt(obj, i17);
                    i13 = i17;
                }
                i10 = 1 << (i16 >>> 20);
            } else {
                i10 = 0;
            }
            int i18 = iM11585C & 1048575;
            if (iM11574B >= EnumC2432l4.f9275K.zza()) {
                EnumC2432l4.f9288X.zza();
            }
            long j10 = i18;
            switch (iM11574B) {
                case 0:
                    if (c2313a6.m11606o(obj, i11, i13, i12, i10)) {
                        iM11552v18 += AbstractC2311a4.m11552v(i15 << 3) + 8;
                    }
                    break;
                case 1:
                    if (c2313a6.m11606o(obj, i11, i13, i12, i10)) {
                        iM11552v = AbstractC2311a4.m11552v(i15 << 3);
                        iM11552v4 = iM11552v + 4;
                        iM11552v18 += iM11552v4;
                    }
                    c2313a6 = this;
                    break;
                case 2:
                    if (c2313a6.m11606o(obj, i11, i13, i12, i10)) {
                        long j11 = unsafe.getLong(obj, j10);
                        iM11552v2 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11553w = AbstractC2311a4.m11553w(j11);
                        iM11552v4 = iM11552v2 + iM11553w;
                        iM11552v18 += iM11552v4;
                    }
                    c2313a6 = this;
                    break;
                case 3:
                    if (c2313a6.m11606o(obj, i11, i13, i12, i10)) {
                        long j12 = unsafe.getLong(obj, j10);
                        iM11552v2 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11553w = AbstractC2311a4.m11553w(j12);
                        iM11552v4 = iM11552v2 + iM11553w;
                        iM11552v18 += iM11552v4;
                    }
                    c2313a6 = this;
                    break;
                case 4:
                    if (c2313a6.m11606o(obj, i11, i13, i12, i10)) {
                        long j13 = unsafe.getInt(obj, j10);
                        iM11552v2 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11553w = AbstractC2311a4.m11553w(j13);
                        iM11552v4 = iM11552v2 + iM11553w;
                        iM11552v18 += iM11552v4;
                    }
                    c2313a6 = this;
                    break;
                case 5:
                    if (c2313a6.m11606o(obj, i11, i13, i12, i10)) {
                        iM11552v3 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11552v4 = iM11552v3 + 8;
                        iM11552v18 += iM11552v4;
                    }
                    c2313a6 = this;
                    break;
                case 6:
                    if (c2313a6.m11606o(obj, i11, i13, i12, i10)) {
                        iM11552v = AbstractC2311a4.m11552v(i15 << 3);
                        iM11552v4 = iM11552v + 4;
                        iM11552v18 += iM11552v4;
                    }
                    c2313a6 = this;
                    break;
                case 7:
                    if (c2313a6.m11606o(obj, i11, i13, i12, i10)) {
                        iM11552v4 = AbstractC2311a4.m11552v(i15 << 3) + 1;
                        iM11552v18 += iM11552v4;
                    }
                    c2313a6 = this;
                    break;
                case 8:
                    if (c2313a6.m11606o(obj, i11, i13, i12, i10)) {
                        int i19 = i15 << 3;
                        Object object = unsafe.getObject(obj, j10);
                        if (object instanceof AbstractC2508s3) {
                            iM11552v5 = AbstractC2311a4.m11552v(i19);
                            iM11721b = ((AbstractC2508s3) object).mo11966d();
                            iM11552v6 = AbstractC2311a4.m11552v(iM11721b);
                        } else {
                            iM11552v5 = AbstractC2311a4.m11552v(i19);
                            int i20 = C2358e7.f9132a;
                            iM11721b = C2336c7.m11721b((String) object);
                            iM11552v6 = AbstractC2311a4.m11552v(iM11721b);
                        }
                        iM11552v4 = iM11552v5 + iM11552v6 + iM11721b;
                        iM11552v18 += iM11552v4;
                    }
                    c2313a6 = this;
                    break;
                case 9:
                    if (c2313a6.m11606o(obj, i11, i13, i12, i10)) {
                        int i21 = i15 << 3;
                        Object object2 = unsafe.getObject(obj, j10);
                        InterfaceC2390h6 interfaceC2390h6M11587F = c2313a6.m11587F(i11);
                        AbstractC2522t6 abstractC2522t6 = C2401i6.f9218a;
                        iM11552v7 = AbstractC2311a4.m11552v(i21);
                        iMo11711c = ((AbstractC2332c3) object2).mo11711c(interfaceC2390h6M11587F);
                        iM11552v8 = AbstractC2311a4.m11552v(iMo11711c);
                        iM11860f = iM11552v7 + iM11552v8 + iMo11711c;
                        iM11552v18 += iM11860f;
                    }
                    break;
                case 10:
                    if (c2313a6.m11606o(obj, i11, i13, i12, i10)) {
                        AbstractC2508s3 abstractC2508s3 = (AbstractC2508s3) unsafe.getObject(obj, j10);
                        iM11552v5 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11721b = abstractC2508s3.mo11966d();
                        iM11552v6 = AbstractC2311a4.m11552v(iM11721b);
                        iM11552v4 = iM11552v5 + iM11552v6 + iM11721b;
                        iM11552v18 += iM11552v4;
                    }
                    c2313a6 = this;
                    break;
                case 11:
                    if (c2313a6.m11606o(obj, i11, i13, i12, i10)) {
                        int i22 = unsafe.getInt(obj, j10);
                        iM11552v2 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11553w = AbstractC2311a4.m11552v(i22);
                        iM11552v4 = iM11552v2 + iM11553w;
                        iM11552v18 += iM11552v4;
                    }
                    c2313a6 = this;
                    break;
                case 12:
                    if (c2313a6.m11606o(obj, i11, i13, i12, i10)) {
                        long j14 = unsafe.getInt(obj, j10);
                        iM11552v2 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11553w = AbstractC2311a4.m11553w(j14);
                        iM11552v4 = iM11552v2 + iM11553w;
                        iM11552v18 += iM11552v4;
                    }
                    c2313a6 = this;
                    break;
                case 13:
                    if (c2313a6.m11606o(obj, i11, i13, i12, i10)) {
                        iM11552v = AbstractC2311a4.m11552v(i15 << 3);
                        iM11552v4 = iM11552v + 4;
                        iM11552v18 += iM11552v4;
                    }
                    c2313a6 = this;
                    break;
                case 14:
                    if (c2313a6.m11606o(obj, i11, i13, i12, i10)) {
                        iM11552v3 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11552v4 = iM11552v3 + 8;
                        iM11552v18 += iM11552v4;
                    }
                    c2313a6 = this;
                    break;
                case 15:
                    if (c2313a6.m11606o(obj, i11, i13, i12, i10)) {
                        int i23 = unsafe.getInt(obj, j10);
                        iM11552v2 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11553w = AbstractC2311a4.m11552v((i23 >> 31) ^ (i23 + i23));
                        iM11552v4 = iM11552v2 + iM11553w;
                        iM11552v18 += iM11552v4;
                    }
                    c2313a6 = this;
                    break;
                case 16:
                    if (c2313a6.m11606o(obj, i11, i13, i12, i10)) {
                        long j15 = unsafe.getLong(obj, j10);
                        iM11552v2 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11553w = AbstractC2311a4.m11553w((j15 >> 63) ^ (j15 + j15));
                        iM11552v4 = iM11552v2 + iM11553w;
                        iM11552v18 += iM11552v4;
                    }
                    c2313a6 = this;
                    break;
                case 17:
                    if (c2313a6.m11606o(obj, i11, i13, i12, i10)) {
                        iM11860f = C2401i6.m11860f(i15, (InterfaceC2565x5) unsafe.getObject(obj, j10), c2313a6.m11587F(i11));
                        iM11552v18 += iM11860f;
                    }
                    break;
                case MlKitException.UNSUPPORTED /* 18 */:
                    iM11860f = C2401i6.m11864j(i15, (List) unsafe.getObject(obj, j10), false);
                    iM11552v18 += iM11860f;
                    break;
                case 19:
                    iM11860f = C2401i6.m11862h(i15, (List) unsafe.getObject(obj, j10), false);
                    iM11552v18 += iM11860f;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j10);
                    AbstractC2522t6 abstractC2522t7 = C2401i6.f9218a;
                    if (list.size() == 0) {
                        iM11867m = 0;
                    } else {
                        iM11867m = C2401i6.m11867m(list) + (list.size() * AbstractC2311a4.m11552v(i15 << 3));
                    }
                    iM11552v18 += iM11867m;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j10);
                    AbstractC2522t6 abstractC2522t8 = C2401i6.f9218a;
                    size = list2.size();
                    if (size == 0) {
                        iM11860f = 0;
                    } else {
                        iM11871q = C2401i6.m11871q(list2);
                        iM11552v9 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11553w2 = size * iM11552v9;
                        iM11860f = iM11871q + iM11553w2;
                    }
                    iM11552v18 += iM11860f;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j10);
                    AbstractC2522t6 abstractC2522t9 = C2401i6.f9218a;
                    size = list3.size();
                    if (size == 0) {
                        iM11860f = 0;
                    } else {
                        iM11871q = C2401i6.m11866l(list3);
                        iM11552v9 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11553w2 = size * iM11552v9;
                        iM11860f = iM11871q + iM11553w2;
                    }
                    iM11552v18 += iM11860f;
                    break;
                case 23:
                    iM11860f = C2401i6.m11864j(i15, (List) unsafe.getObject(obj, j10), false);
                    iM11552v18 += iM11860f;
                    break;
                case 24:
                    iM11860f = C2401i6.m11862h(i15, (List) unsafe.getObject(obj, j10), false);
                    iM11552v18 += iM11860f;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j10);
                    AbstractC2522t6 abstractC2522t10 = C2401i6.f9218a;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        iM11860f = 0;
                    } else {
                        iM11860f = size2 * (AbstractC2311a4.m11552v(i15 << 3) + 1);
                    }
                    iM11552v18 += iM11860f;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(obj, j10);
                    AbstractC2522t6 abstractC2522t11 = C2401i6.f9218a;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iM11867m = 0;
                    } else {
                        iM11867m = AbstractC2311a4.m11552v(i15 << 3) * size3;
                        if (list5 instanceof InterfaceC2389h5) {
                            InterfaceC2389h5 interfaceC2389h5 = (InterfaceC2389h5) list5;
                            for (int i24 = 0; i24 < size3; i24++) {
                                Object objZza = interfaceC2389h5.zza();
                                if (objZza instanceof AbstractC2508s3) {
                                    iM11721b3 = ((AbstractC2508s3) objZza).mo11966d();
                                    iM11552v11 = AbstractC2311a4.m11552v(iM11721b3);
                                } else {
                                    int i25 = C2358e7.f9132a;
                                    iM11721b3 = C2336c7.m11721b((String) objZza);
                                    iM11552v11 = AbstractC2311a4.m11552v(iM11721b3);
                                }
                                iM11867m += iM11552v11 + iM11721b3;
                            }
                        } else {
                            for (int i26 = 0; i26 < size3; i26++) {
                                Object obj2 = list5.get(i26);
                                if (obj2 instanceof AbstractC2508s3) {
                                    iM11721b2 = ((AbstractC2508s3) obj2).mo11966d();
                                    iM11552v10 = AbstractC2311a4.m11552v(iM11721b2);
                                } else {
                                    int i27 = C2358e7.f9132a;
                                    iM11721b2 = C2336c7.m11721b((String) obj2);
                                    iM11552v10 = AbstractC2311a4.m11552v(iM11721b2);
                                }
                                iM11867m += iM11552v10 + iM11721b2;
                            }
                        }
                    }
                    iM11552v18 += iM11867m;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(obj, j10);
                    InterfaceC2390h6 interfaceC2390h6M11587F2 = c2313a6.m11587F(i11);
                    AbstractC2522t6 abstractC2522t12 = C2401i6.f9218a;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iM11552v12 = 0;
                    } else {
                        iM11552v12 = AbstractC2311a4.m11552v(i15 << 3) * size4;
                        for (int i28 = 0; i28 < size4; i28++) {
                            int iMo11711c2 = ((AbstractC2332c3) list6.get(i28)).mo11711c(interfaceC2390h6M11587F2);
                            iM11552v12 += AbstractC2311a4.m11552v(iMo11711c2) + iMo11711c2;
                        }
                    }
                    iM11552v18 += iM11552v12;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(obj, j10);
                    AbstractC2522t6 abstractC2522t13 = C2401i6.f9218a;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iM11552v13 = 0;
                    } else {
                        iM11552v13 = size5 * AbstractC2311a4.m11552v(i15 << 3);
                        for (int i29 = 0; i29 < list7.size(); i29++) {
                            int iMo11966d = ((AbstractC2508s3) list7.get(i29)).mo11966d();
                            iM11552v13 += AbstractC2311a4.m11552v(iMo11966d) + iMo11966d;
                        }
                    }
                    iM11552v18 += iM11552v13;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(obj, j10);
                    AbstractC2522t6 abstractC2522t14 = C2401i6.f9218a;
                    size = list8.size();
                    if (size == 0) {
                        iM11860f = 0;
                    } else {
                        iM11871q = C2401i6.m11870p(list8);
                        iM11552v9 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11553w2 = size * iM11552v9;
                        iM11860f = iM11871q + iM11553w2;
                    }
                    iM11552v18 += iM11860f;
                    break;
                case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
                    List list9 = (List) unsafe.getObject(obj, j10);
                    AbstractC2522t6 abstractC2522t15 = C2401i6.f9218a;
                    size = list9.size();
                    if (size == 0) {
                        iM11860f = 0;
                    } else {
                        iM11871q = C2401i6.m11861g(list9);
                        iM11552v9 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11553w2 = size * iM11552v9;
                        iM11860f = iM11871q + iM11553w2;
                    }
                    iM11552v18 += iM11860f;
                    break;
                case 31:
                    iM11860f = C2401i6.m11862h(i15, (List) unsafe.getObject(obj, j10), false);
                    iM11552v18 += iM11860f;
                    break;
                case Barcode.FORMAT_EAN_13 /* 32 */:
                    iM11860f = C2401i6.m11864j(i15, (List) unsafe.getObject(obj, j10), false);
                    iM11552v18 += iM11860f;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj, j10);
                    AbstractC2522t6 abstractC2522t16 = C2401i6.f9218a;
                    size = list10.size();
                    if (size == 0) {
                        iM11860f = 0;
                    } else {
                        iM11871q = C2401i6.m11868n(list10);
                        iM11552v9 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11553w2 = size * iM11552v9;
                        iM11860f = iM11871q + iM11553w2;
                    }
                    iM11552v18 += iM11860f;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(obj, j10);
                    AbstractC2522t6 abstractC2522t17 = C2401i6.f9218a;
                    size = list11.size();
                    if (size == 0) {
                        iM11860f = 0;
                    } else {
                        iM11871q = C2401i6.m11869o(list11);
                        iM11552v9 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11553w2 = size * iM11552v9;
                        iM11860f = iM11871q + iM11553w2;
                    }
                    iM11552v18 += iM11860f;
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    iM11865k = C2401i6.m11865k((List) unsafe.getObject(obj, j10));
                    if (iM11865k > 0) {
                        iM11552v14 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11552v15 = AbstractC2311a4.m11552v(iM11865k);
                        iM11552v13 = iM11552v14 + iM11552v15 + iM11865k;
                        iM11552v18 += iM11552v13;
                    }
                    break;
                case 36:
                    iM11865k = C2401i6.m11863i((List) unsafe.getObject(obj, j10));
                    if (iM11865k > 0) {
                        iM11552v14 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11552v15 = AbstractC2311a4.m11552v(iM11865k);
                        iM11552v13 = iM11552v14 + iM11552v15 + iM11865k;
                        iM11552v18 += iM11552v13;
                    }
                    break;
                case 37:
                    iM11865k = C2401i6.m11867m((List) unsafe.getObject(obj, j10));
                    if (iM11865k > 0) {
                        iM11552v14 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11552v15 = AbstractC2311a4.m11552v(iM11865k);
                        iM11552v13 = iM11552v14 + iM11552v15 + iM11865k;
                        iM11552v18 += iM11552v13;
                    }
                    break;
                case 38:
                    iM11865k = C2401i6.m11871q((List) unsafe.getObject(obj, j10));
                    if (iM11865k > 0) {
                        iM11552v14 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11552v15 = AbstractC2311a4.m11552v(iM11865k);
                        iM11552v13 = iM11552v14 + iM11552v15 + iM11865k;
                        iM11552v18 += iM11552v13;
                    }
                    break;
                case 39:
                    iM11865k = C2401i6.m11866l((List) unsafe.getObject(obj, j10));
                    if (iM11865k > 0) {
                        iM11552v14 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11552v15 = AbstractC2311a4.m11552v(iM11865k);
                        iM11552v13 = iM11552v14 + iM11552v15 + iM11865k;
                        iM11552v18 += iM11552v13;
                    }
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    iM11865k = C2401i6.m11865k((List) unsafe.getObject(obj, j10));
                    if (iM11865k > 0) {
                        iM11552v14 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11552v15 = AbstractC2311a4.m11552v(iM11865k);
                        iM11552v13 = iM11552v14 + iM11552v15 + iM11865k;
                        iM11552v18 += iM11552v13;
                    }
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    iM11865k = C2401i6.m11863i((List) unsafe.getObject(obj, j10));
                    if (iM11865k > 0) {
                        iM11552v14 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11552v15 = AbstractC2311a4.m11552v(iM11865k);
                        iM11552v13 = iM11552v14 + iM11552v15 + iM11865k;
                        iM11552v18 += iM11552v13;
                    }
                    break;
                case 42:
                    List list12 = (List) unsafe.getObject(obj, j10);
                    AbstractC2522t6 abstractC2522t18 = C2401i6.f9218a;
                    iM11865k = list12.size();
                    if (iM11865k > 0) {
                        iM11552v14 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11552v15 = AbstractC2311a4.m11552v(iM11865k);
                        iM11552v13 = iM11552v14 + iM11552v15 + iM11865k;
                        iM11552v18 += iM11552v13;
                    }
                    break;
                case 43:
                    iM11865k = C2401i6.m11870p((List) unsafe.getObject(obj, j10));
                    if (iM11865k > 0) {
                        iM11552v14 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11552v15 = AbstractC2311a4.m11552v(iM11865k);
                        iM11552v13 = iM11552v14 + iM11552v15 + iM11865k;
                        iM11552v18 += iM11552v13;
                    }
                    break;
                case 44:
                    iM11865k = C2401i6.m11861g((List) unsafe.getObject(obj, j10));
                    if (iM11865k > 0) {
                        iM11552v14 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11552v15 = AbstractC2311a4.m11552v(iM11865k);
                        iM11552v13 = iM11552v14 + iM11552v15 + iM11865k;
                        iM11552v18 += iM11552v13;
                    }
                    break;
                case 45:
                    iM11865k = C2401i6.m11863i((List) unsafe.getObject(obj, j10));
                    if (iM11865k > 0) {
                        iM11552v14 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11552v15 = AbstractC2311a4.m11552v(iM11865k);
                        iM11552v13 = iM11552v14 + iM11552v15 + iM11865k;
                        iM11552v18 += iM11552v13;
                    }
                    break;
                case 46:
                    iM11865k = C2401i6.m11865k((List) unsafe.getObject(obj, j10));
                    if (iM11865k > 0) {
                        iM11552v14 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11552v15 = AbstractC2311a4.m11552v(iM11865k);
                        iM11552v13 = iM11552v14 + iM11552v15 + iM11865k;
                        iM11552v18 += iM11552v13;
                    }
                    break;
                case 47:
                    iM11865k = C2401i6.m11868n((List) unsafe.getObject(obj, j10));
                    if (iM11865k > 0) {
                        iM11552v14 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11552v15 = AbstractC2311a4.m11552v(iM11865k);
                        iM11552v13 = iM11552v14 + iM11552v15 + iM11865k;
                        iM11552v18 += iM11552v13;
                    }
                    break;
                case 48:
                    iM11865k = C2401i6.m11869o((List) unsafe.getObject(obj, j10));
                    if (iM11865k > 0) {
                        iM11552v14 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11552v15 = AbstractC2311a4.m11552v(iM11865k);
                        iM11552v13 = iM11552v14 + iM11552v15 + iM11865k;
                        iM11552v18 += iM11552v13;
                    }
                    break;
                case 49:
                    List list13 = (List) unsafe.getObject(obj, j10);
                    InterfaceC2390h6 interfaceC2390h6M11587F3 = c2313a6.m11587F(i11);
                    AbstractC2522t6 abstractC2522t19 = C2401i6.f9218a;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        iM11860f2 = 0;
                    } else {
                        iM11860f2 = 0;
                        for (int i30 = 0; i30 < size6; i30++) {
                            iM11860f2 += C2401i6.m11860f(i15, (InterfaceC2565x5) list13.get(i30), interfaceC2390h6M11587F3);
                        }
                    }
                    iM11552v18 += iM11860f2;
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    C2499r5 c2499r5 = (C2499r5) unsafe.getObject(obj, j10);
                    C2488q5 c2488q5 = (C2488q5) c2313a6.m11589H(i11);
                    if (c2499r5.isEmpty()) {
                        iM11867m = 0;
                    } else {
                        iM11867m = 0;
                        for (Map.Entry entry2 : c2499r5.entrySet()) {
                            iM11867m += c2488q5.m12065a(i15, entry2.getKey(), entry2.getValue());
                        }
                    }
                    iM11552v18 += iM11867m;
                    break;
                case 51:
                    if (c2313a6.m11608s(obj, i15, i11)) {
                        iM11552v16 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11860f = iM11552v16 + 8;
                        iM11552v18 += iM11860f;
                    }
                    break;
                case 52:
                    if (c2313a6.m11608s(obj, i15, i11)) {
                        iM11552v17 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11860f = iM11552v17 + 4;
                        iM11552v18 += iM11860f;
                    }
                    break;
                case 53:
                    if (c2313a6.m11608s(obj, i15, i11)) {
                        long jM11575D = m11575D(obj, j10);
                        iM11871q = AbstractC2311a4.m11552v(i15 << 3);
                        iM11553w2 = AbstractC2311a4.m11553w(jM11575D);
                        iM11860f = iM11871q + iM11553w2;
                        iM11552v18 += iM11860f;
                    }
                    break;
                case 54:
                    if (c2313a6.m11608s(obj, i15, i11)) {
                        long jM11575D2 = m11575D(obj, j10);
                        iM11871q = AbstractC2311a4.m11552v(i15 << 3);
                        iM11553w2 = AbstractC2311a4.m11553w(jM11575D2);
                        iM11860f = iM11871q + iM11553w2;
                        iM11552v18 += iM11860f;
                    }
                    break;
                case 55:
                    if (c2313a6.m11608s(obj, i15, i11)) {
                        long jM11583y = m11583y(obj, j10);
                        iM11871q = AbstractC2311a4.m11552v(i15 << 3);
                        iM11553w2 = AbstractC2311a4.m11553w(jM11583y);
                        iM11860f = iM11871q + iM11553w2;
                        iM11552v18 += iM11860f;
                    }
                    break;
                case 56:
                    if (c2313a6.m11608s(obj, i15, i11)) {
                        iM11552v16 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11860f = iM11552v16 + 8;
                        iM11552v18 += iM11860f;
                    }
                    break;
                case 57:
                    if (c2313a6.m11608s(obj, i15, i11)) {
                        iM11552v17 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11860f = iM11552v17 + 4;
                        iM11552v18 += iM11860f;
                    }
                    break;
                case 58:
                    if (c2313a6.m11608s(obj, i15, i11)) {
                        iM11860f = AbstractC2311a4.m11552v(i15 << 3) + 1;
                        iM11552v18 += iM11860f;
                    }
                    break;
                case 59:
                    if (c2313a6.m11608s(obj, i15, i11)) {
                        int i31 = i15 << 3;
                        Object object3 = unsafe.getObject(obj, j10);
                        if (object3 instanceof AbstractC2508s3) {
                            iM11552v7 = AbstractC2311a4.m11552v(i31);
                            iMo11711c = ((AbstractC2508s3) object3).mo11966d();
                            iM11552v8 = AbstractC2311a4.m11552v(iMo11711c);
                        } else {
                            iM11552v7 = AbstractC2311a4.m11552v(i31);
                            int i32 = C2358e7.f9132a;
                            iMo11711c = C2336c7.m11721b((String) object3);
                            iM11552v8 = AbstractC2311a4.m11552v(iMo11711c);
                        }
                        iM11860f = iM11552v7 + iM11552v8 + iMo11711c;
                        iM11552v18 += iM11860f;
                    }
                    break;
                case 60:
                    if (c2313a6.m11608s(obj, i15, i11)) {
                        int i33 = i15 << 3;
                        Object object4 = unsafe.getObject(obj, j10);
                        InterfaceC2390h6 interfaceC2390h6M11587F4 = c2313a6.m11587F(i11);
                        AbstractC2522t6 abstractC2522t20 = C2401i6.f9218a;
                        iM11552v7 = AbstractC2311a4.m11552v(i33);
                        iMo11711c = ((AbstractC2332c3) object4).mo11711c(interfaceC2390h6M11587F4);
                        iM11552v8 = AbstractC2311a4.m11552v(iMo11711c);
                        iM11860f = iM11552v7 + iM11552v8 + iMo11711c;
                        iM11552v18 += iM11860f;
                    }
                    break;
                case 61:
                    if (c2313a6.m11608s(obj, i15, i11)) {
                        AbstractC2508s3 abstractC2508s4 = (AbstractC2508s3) unsafe.getObject(obj, j10);
                        iM11552v7 = AbstractC2311a4.m11552v(i15 << 3);
                        iMo11711c = abstractC2508s4.mo11966d();
                        iM11552v8 = AbstractC2311a4.m11552v(iMo11711c);
                        iM11860f = iM11552v7 + iM11552v8 + iMo11711c;
                        iM11552v18 += iM11860f;
                    }
                    break;
                case 62:
                    if (c2313a6.m11608s(obj, i15, i11)) {
                        int iM11583y = m11583y(obj, j10);
                        iM11871q = AbstractC2311a4.m11552v(i15 << 3);
                        iM11553w2 = AbstractC2311a4.m11552v(iM11583y);
                        iM11860f = iM11871q + iM11553w2;
                        iM11552v18 += iM11860f;
                    }
                    break;
                case 63:
                    if (c2313a6.m11608s(obj, i15, i11)) {
                        long jM11583y2 = m11583y(obj, j10);
                        iM11871q = AbstractC2311a4.m11552v(i15 << 3);
                        iM11553w2 = AbstractC2311a4.m11553w(jM11583y2);
                        iM11860f = iM11871q + iM11553w2;
                        iM11552v18 += iM11860f;
                    }
                    break;
                case Barcode.FORMAT_EAN_8 /* 64 */:
                    if (c2313a6.m11608s(obj, i15, i11)) {
                        iM11552v17 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11860f = iM11552v17 + 4;
                        iM11552v18 += iM11860f;
                    }
                    break;
                case 65:
                    if (c2313a6.m11608s(obj, i15, i11)) {
                        iM11552v16 = AbstractC2311a4.m11552v(i15 << 3);
                        iM11860f = iM11552v16 + 8;
                        iM11552v18 += iM11860f;
                    }
                    break;
                case 66:
                    if (c2313a6.m11608s(obj, i15, i11)) {
                        int iM11583y2 = m11583y(obj, j10);
                        iM11871q = AbstractC2311a4.m11552v(i15 << 3);
                        iM11553w2 = AbstractC2311a4.m11552v((iM11583y2 >> 31) ^ (iM11583y2 + iM11583y2));
                        iM11860f = iM11871q + iM11553w2;
                        iM11552v18 += iM11860f;
                    }
                    break;
                case 67:
                    if (c2313a6.m11608s(obj, i15, i11)) {
                        long jM11575D3 = m11575D(obj, j10);
                        iM11871q = AbstractC2311a4.m11552v(i15 << 3);
                        iM11553w2 = AbstractC2311a4.m11553w((jM11575D3 >> 63) ^ (jM11575D3 + jM11575D3));
                        iM11860f = iM11871q + iM11553w2;
                        iM11552v18 += iM11860f;
                    }
                    break;
                case 68:
                    if (c2313a6.m11608s(obj, i15, i11)) {
                        iM11860f = C2401i6.m11860f(i15, (InterfaceC2565x5) unsafe.getObject(obj, j10), c2313a6.m11587F(i11));
                        iM11552v18 += iM11860f;
                    }
                    break;
            }
            i11 += 3;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2390h6
    public final int zzb(Object obj) {
        int i10;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i11;
        int iHashCode = 0;
        for (int i12 = 0; i12 < this.f9074a.length; i12 += 3) {
            int iM11585C = m11585C(i12);
            int iM11574B = m11574B(iM11585C);
            if (iM11574B <= 50 || iM11574B >= 69) {
                long j10 = iM11585C & 1048575;
                int iHashCode2 = 37;
                switch (iM11574B) {
                    case 0:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(C2314a7.m11620e(obj, j10));
                        byte[] bArr = C2586z4.f9602a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 1:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = Float.floatToIntBits(C2314a7.m11621f(obj, j10));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 2:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = C2314a7.m11623h(obj, j10);
                        byte[] bArr2 = C2586z4.f9602a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 3:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = C2314a7.m11623h(obj, j10);
                        byte[] bArr3 = C2586z4.f9602a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 4:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = C2314a7.m11622g(obj, j10);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 5:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = C2314a7.m11623h(obj, j10);
                        byte[] bArr4 = C2586z4.f9602a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 6:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = C2314a7.m11622g(obj, j10);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 7:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = C2586z4.m12236a(C2314a7.m11612A(obj, j10));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 8:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = ((String) C2314a7.m11625j(obj, j10)).hashCode();
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 9:
                        i11 = iHashCode * 53;
                        Object objM11625j = C2314a7.m11625j(obj, j10);
                        if (objM11625j != null) {
                            iHashCode2 = objM11625j.hashCode();
                        }
                        iHashCode = i11 + iHashCode2;
                        break;
                    case 10:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = C2314a7.m11625j(obj, j10).hashCode();
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 11:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = C2314a7.m11622g(obj, j10);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 12:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = C2314a7.m11622g(obj, j10);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 13:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = C2314a7.m11622g(obj, j10);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 14:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = C2314a7.m11623h(obj, j10);
                        byte[] bArr5 = C2586z4.f9602a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 15:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = C2314a7.m11622g(obj, j10);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 16:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = C2314a7.m11623h(obj, j10);
                        byte[] bArr6 = C2586z4.f9602a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 17:
                        i11 = iHashCode * 53;
                        Object objM11625j2 = C2314a7.m11625j(obj, j10);
                        if (objM11625j2 != null) {
                            iHashCode2 = objM11625j2.hashCode();
                        }
                        iHashCode = i11 + iHashCode2;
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
                        i10 = iHashCode * 53;
                        iFloatToIntBits = C2314a7.m11625j(obj, j10).hashCode();
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = C2314a7.m11625j(obj, j10).hashCode();
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                }
            }
        }
        int i13 = this.f9082i;
        while (true) {
            int[] iArr = this.f9080g;
            if (i13 >= iArr.length) {
                int iHashCode3 = (iHashCode * 53) + ((AbstractC2520t4) obj).zzc.hashCode();
                return this.f9079f ? (iHashCode3 * 53) + ((AbstractC2487q4) obj).zzb.f9233a.hashCode() : iHashCode3;
            }
            int i14 = iArr[i13];
            if (!m11608s(obj, 0, i14)) {
                iHashCode = (iHashCode * 53) + C2314a7.m11625j(obj, m11585C(i14) & 1048575).hashCode();
            }
            i13++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2390h6
    public final Object zze() {
        return ((AbstractC2520t4) this.f9078e).m12137u();
    }
}
