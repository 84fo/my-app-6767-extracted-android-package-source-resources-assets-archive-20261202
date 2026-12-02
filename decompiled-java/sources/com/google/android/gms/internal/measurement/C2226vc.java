package com.google.android.gms.internal.measurement;

import backtraceio.library.services.BacktraceMetrics;
import com.appsflyer.share.attribution.RequestError;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.vc */
/* JADX INFO: loaded from: classes.dex */
public final class C2226vc<T> implements InterfaceC1895dd<T> {

    /* JADX INFO: renamed from: l */
    public static final int[] f8947l = new int[0];

    /* JADX INFO: renamed from: m */
    public static final Unsafe f8948m = C2245wd.m11408v();

    /* JADX INFO: renamed from: a */
    public final int[] f8949a;

    /* JADX INFO: renamed from: b */
    public final Object[] f8950b;

    /* JADX INFO: renamed from: c */
    public final int f8951c;

    /* JADX INFO: renamed from: d */
    public final int f8952d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC2172sc f8953e;

    /* JADX INFO: renamed from: f */
    public final boolean f8954f;

    /* JADX INFO: renamed from: g */
    public final int[] f8955g;

    /* JADX INFO: renamed from: h */
    public final int f8956h;

    /* JADX INFO: renamed from: i */
    public final int f8957i;

    /* JADX INFO: renamed from: j */
    public final AbstractC2119pd f8958j;

    /* JADX INFO: renamed from: k */
    public final AbstractC2242wa f8959k;

    public C2226vc(int[] iArr, Object[] objArr, int i10, int i11, InterfaceC2172sc interfaceC2172sc, boolean z10, int[] iArr2, int i12, int i13, C2262xc c2262xc, C1894dc c1894dc, AbstractC2119pd abstractC2119pd, AbstractC2242wa abstractC2242wa, C2082nc c2082nc) {
        this.f8949a = iArr;
        this.f8950b = objArr;
        this.f8951c = i10;
        this.f8952d = i11;
        boolean z11 = false;
        if (abstractC2242wa != null && (interfaceC2172sc instanceof AbstractC1969hb)) {
            z11 = true;
        }
        this.f8954f = z11;
        this.f8955g = iArr2;
        this.f8956h = i12;
        this.f8957i = i13;
        this.f8958j = abstractC2119pd;
        this.f8959k = abstractC2242wa;
        this.f8953e = interfaceC2172sc;
    }

    /* JADX INFO: renamed from: J */
    public static boolean m11298J(Object obj, int i10, InterfaceC1895dd interfaceC1895dd) {
        return interfaceC1895dd.mo10307a(C2245wd.m11405s(obj, i10 & 1048575));
    }

    /* JADX INFO: renamed from: M */
    public static int m11299M(int i10) {
        return (i10 >>> 20) & 255;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m11300g(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC2025kb) {
            return ((AbstractC2025kb) obj).m10782k();
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static void m11301h(Object obj) {
        if (!m11300g(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    /* JADX INFO: renamed from: i */
    public static double m11302i(Object obj, long j10) {
        return ((Double) C2245wd.m11405s(obj, j10)).doubleValue();
    }

    /* JADX INFO: renamed from: j */
    public static float m11303j(Object obj, long j10) {
        return ((Float) C2245wd.m11405s(obj, j10)).floatValue();
    }

    /* JADX INFO: renamed from: k */
    public static int m11304k(Object obj, long j10) {
        return ((Integer) C2245wd.m11405s(obj, j10)).intValue();
    }

    /* JADX INFO: renamed from: l */
    public static long m11305l(Object obj, long j10) {
        return ((Long) C2245wd.m11405s(obj, j10)).longValue();
    }

    /* JADX INFO: renamed from: m */
    public static boolean m11306m(Object obj, long j10) {
        return ((Boolean) C2245wd.m11405s(obj, j10)).booleanValue();
    }

    /* JADX INFO: renamed from: u */
    public static final int m11307u(byte[] bArr, int i10, int i11, EnumC1839ae enumC1839ae, Class cls, C2295z9 c2295z9) {
        EnumC1839ae enumC1839ae2 = EnumC1839ae.f8269c;
        switch (enumC1839ae.ordinal()) {
            case 0:
                int i12 = i10 + 8;
                c2295z9.f9056c = Double.valueOf(Double.longBitsToDouble(C1835aa.m10007e(bArr, i10)));
                return i12;
            case 1:
                int i13 = i10 + 4;
                c2295z9.f9056c = Float.valueOf(Float.intBitsToFloat(C1835aa.m10006d(bArr, i10)));
                return i13;
            case 2:
            case 3:
                int iM10005c = C1835aa.m10005c(bArr, i10, c2295z9);
                c2295z9.f9056c = Long.valueOf(c2295z9.f9055b);
                return iM10005c;
            case 4:
            case 12:
            case 13:
                int iM10003a = C1835aa.m10003a(bArr, i10, c2295z9);
                c2295z9.f9056c = Integer.valueOf(c2295z9.f9054a);
                return iM10003a;
            case 5:
            case 15:
                int i14 = i10 + 8;
                c2295z9.f9056c = Long.valueOf(C1835aa.m10007e(bArr, i10));
                return i14;
            case 6:
            case 14:
                int i15 = i10 + 4;
                c2295z9.f9056c = Integer.valueOf(C1835aa.m10006d(bArr, i10));
                return i15;
            case 7:
                int iM10005c2 = C1835aa.m10005c(bArr, i10, c2295z9);
                c2295z9.f9056c = Boolean.valueOf(c2295z9.f9055b != 0);
                return iM10005c2;
            case 8:
                return C1835aa.m10008f(bArr, i10, c2295z9);
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                return C1835aa.m10010h(C1838ad.m10034a().m10035b(cls), bArr, i10, i11, c2295z9);
            case 11:
                return C1835aa.m10009g(bArr, i10, c2295z9);
            case 16:
                int iM10003a2 = C1835aa.m10003a(bArr, i10, c2295z9);
                c2295z9.f9056c = Integer.valueOf(C2080na.m11012a(c2295z9.f9054a));
                return iM10003a2;
            case 17:
                int iM10005c3 = C1835aa.m10005c(bArr, i10, c2295z9);
                c2295z9.f9056c = Long.valueOf(C2080na.m11013b(c2295z9.f9055b));
                return iM10005c3;
        }
    }

    /* JADX INFO: renamed from: v */
    public static final void m11308v(int i10, Object obj, InterfaceC1877ce interfaceC1877ce) {
        if (obj instanceof String) {
            interfaceC1877ce.mo10156p(i10, (String) obj);
        } else {
            interfaceC1877ce.mo10162v(i10, (AbstractC2043la) obj);
        }
    }

    /* JADX INFO: renamed from: w */
    public static C2137qd m11309w(Object obj) {
        AbstractC2025kb abstractC2025kb = (AbstractC2025kb) obj;
        C2137qd c2137qd = abstractC2025kb.zzc;
        if (c2137qd != C2137qd.m11107a()) {
            return c2137qd;
        }
        C2137qd c2137qdM11108b = C2137qd.m11108b();
        abstractC2025kb.zzc = c2137qdM11108b;
        return c2137qdM11108b;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x026e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0274  */
    /* JADX WARN: Code duplicated, block: B:131:0x028c  */
    /* JADX WARN: Code duplicated, block: B:132:0x028f  */
    /* JADX WARN: Code duplicated, block: B:171:0x0350  */
    /* JADX WARN: Code duplicated, block: B:187:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:190:0x03b0  */
    /* JADX INFO: renamed from: y */
    public static C2226vc m11310y(Class cls, InterfaceC2118pc interfaceC2118pc, C2262xc c2262xc, C1894dc c1894dc, AbstractC2119pd abstractC2119pd, AbstractC2242wa abstractC2242wa, C2082nc c2082nc) {
        int i10;
        int iCharAt;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int[] iArr;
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
        int iObjectFieldOffset;
        char c10;
        int iObjectFieldOffset2;
        int i28;
        int i29;
        int i30;
        Field fieldM11311z;
        char cCharAt9;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        Object obj;
        Field fieldM11311z2;
        int i36;
        Object obj2;
        Field fieldM11311z3;
        int i37;
        char cCharAt10;
        int i38;
        char cCharAt11;
        int i39;
        char cCharAt12;
        int i40;
        char cCharAt13;
        if (!(interfaceC2118pc instanceof C1876cd)) {
            throw null;
        }
        C1876cd c1876cd = (C1876cd) interfaceC2118pc;
        String strM10127a = c1876cd.m10127a();
        int length = strM10127a.length();
        char c11 = 55296;
        if (strM10127a.charAt(0) >= 55296) {
            int i41 = 1;
            while (true) {
                i10 = i41 + 1;
                if (strM10127a.charAt(i41) < 55296) {
                    break;
                }
                i41 = i10;
            }
        } else {
            i10 = 1;
        }
        int i42 = i10 + 1;
        int iCharAt2 = strM10127a.charAt(i10);
        if (iCharAt2 >= 55296) {
            int i43 = iCharAt2 & 8191;
            int i44 = 13;
            while (true) {
                i40 = i42 + 1;
                cCharAt13 = strM10127a.charAt(i42);
                if (cCharAt13 < 55296) {
                    break;
                }
                i43 |= (cCharAt13 & 8191) << i44;
                i44 += 13;
                i42 = i40;
            }
            iCharAt2 = i43 | (cCharAt13 << i44);
            i42 = i40;
        }
        if (iCharAt2 == 0) {
            i12 = 0;
            i15 = 0;
            iCharAt = 0;
            i11 = 0;
            i13 = 0;
            i14 = 0;
            iArr = f8947l;
            i16 = 0;
        } else {
            int i45 = i42 + 1;
            int iCharAt3 = strM10127a.charAt(i42);
            if (iCharAt3 >= 55296) {
                int i46 = iCharAt3 & 8191;
                int i47 = 13;
                while (true) {
                    i24 = i45 + 1;
                    cCharAt8 = strM10127a.charAt(i45);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt8 & 8191) << i47;
                    i47 += 13;
                    i45 = i24;
                }
                iCharAt3 = i46 | (cCharAt8 << i47);
                i45 = i24;
            }
            int i48 = i45 + 1;
            int iCharAt4 = strM10127a.charAt(i45);
            if (iCharAt4 >= 55296) {
                int i49 = iCharAt4 & 8191;
                int i50 = 13;
                while (true) {
                    i23 = i48 + 1;
                    cCharAt7 = strM10127a.charAt(i48);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt7 & 8191) << i50;
                    i50 += 13;
                    i48 = i23;
                }
                iCharAt4 = i49 | (cCharAt7 << i50);
                i48 = i23;
            }
            int i51 = i48 + 1;
            int iCharAt5 = strM10127a.charAt(i48);
            if (iCharAt5 >= 55296) {
                int i52 = iCharAt5 & 8191;
                int i53 = 13;
                while (true) {
                    i22 = i51 + 1;
                    cCharAt6 = strM10127a.charAt(i51);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt6 & 8191) << i53;
                    i53 += 13;
                    i51 = i22;
                }
                iCharAt5 = i52 | (cCharAt6 << i53);
                i51 = i22;
            }
            int i54 = i51 + 1;
            int iCharAt6 = strM10127a.charAt(i51);
            if (iCharAt6 >= 55296) {
                int i55 = iCharAt6 & 8191;
                int i56 = 13;
                while (true) {
                    i21 = i54 + 1;
                    cCharAt5 = strM10127a.charAt(i54);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt5 & 8191) << i56;
                    i56 += 13;
                    i54 = i21;
                }
                iCharAt6 = i55 | (cCharAt5 << i56);
                i54 = i21;
            }
            int i57 = i54 + 1;
            iCharAt = strM10127a.charAt(i54);
            if (iCharAt >= 55296) {
                int i58 = iCharAt & 8191;
                int i59 = 13;
                while (true) {
                    i20 = i57 + 1;
                    cCharAt4 = strM10127a.charAt(i57);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i58 |= (cCharAt4 & 8191) << i59;
                    i59 += 13;
                    i57 = i20;
                }
                iCharAt = i58 | (cCharAt4 << i59);
                i57 = i20;
            }
            int i60 = i57 + 1;
            int iCharAt7 = strM10127a.charAt(i57);
            if (iCharAt7 >= 55296) {
                int i61 = iCharAt7 & 8191;
                int i62 = 13;
                while (true) {
                    i19 = i60 + 1;
                    cCharAt3 = strM10127a.charAt(i60);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i61 |= (cCharAt3 & 8191) << i62;
                    i62 += 13;
                    i60 = i19;
                }
                iCharAt7 = i61 | (cCharAt3 << i62);
                i60 = i19;
            }
            int i63 = i60 + 1;
            int iCharAt8 = strM10127a.charAt(i60);
            if (iCharAt8 >= 55296) {
                int i64 = iCharAt8 & 8191;
                int i65 = 13;
                while (true) {
                    i18 = i63 + 1;
                    cCharAt2 = strM10127a.charAt(i63);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i64 |= (cCharAt2 & 8191) << i65;
                    i65 += 13;
                    i63 = i18;
                }
                iCharAt8 = i64 | (cCharAt2 << i65);
                i63 = i18;
            }
            int i66 = i63 + 1;
            int iCharAt9 = strM10127a.charAt(i63);
            if (iCharAt9 >= 55296) {
                int i67 = iCharAt9 & 8191;
                int i68 = 13;
                while (true) {
                    i17 = i66 + 1;
                    cCharAt = strM10127a.charAt(i66);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i67 |= (cCharAt & 8191) << i68;
                    i68 += 13;
                    i66 = i17;
                }
                iCharAt9 = i67 | (cCharAt << i68);
                i66 = i17;
            }
            int i69 = iCharAt3 + iCharAt3 + iCharAt4;
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i70 = iCharAt7;
            i11 = iCharAt5;
            i12 = i70;
            i13 = iCharAt6;
            i14 = iCharAt9;
            i15 = i69;
            iArr = iArr2;
            i16 = iCharAt3;
            i42 = i66;
        }
        Unsafe unsafe = f8948m;
        Object[] objArrM10128b = c1876cd.m10128b();
        Class<?> cls2 = c1876cd.zzb().getClass();
        int i71 = i14 + i12;
        int i72 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i72];
        int i73 = i14;
        int i74 = i71;
        int i75 = 0;
        int i76 = 0;
        while (i42 < length) {
            int i77 = i42 + 1;
            int iCharAt10 = strM10127a.charAt(i42);
            if (iCharAt10 >= c11) {
                int i78 = iCharAt10 & 8191;
                int i79 = i77;
                int i80 = 13;
                while (true) {
                    i39 = i79 + 1;
                    cCharAt12 = strM10127a.charAt(i79);
                    if (cCharAt12 < c11) {
                        break;
                    }
                    i78 |= (cCharAt12 & 8191) << i80;
                    i80 += 13;
                    i79 = i39;
                }
                iCharAt10 = i78 | (cCharAt12 << i80);
                i25 = i39;
            } else {
                i25 = i77;
            }
            int i81 = i25 + 1;
            int iCharAt11 = strM10127a.charAt(i25);
            if (iCharAt11 >= c11) {
                int i82 = iCharAt11 & 8191;
                int i83 = i81;
                int i84 = 13;
                while (true) {
                    i38 = i83 + 1;
                    cCharAt11 = strM10127a.charAt(i83);
                    if (cCharAt11 < c11) {
                        break;
                    }
                    i82 |= (cCharAt11 & 8191) << i84;
                    i84 += 13;
                    i83 = i38;
                }
                iCharAt11 = i82 | (cCharAt11 << i84);
                i26 = i38;
            } else {
                i26 = i81;
            }
            if ((iCharAt11 & Barcode.FORMAT_UPC_E) != 0) {
                iArr[i75] = i76;
                i75++;
            }
            int i85 = iCharAt11 & 255;
            C1876cd c1876cd2 = c1876cd;
            int i86 = iCharAt11 & Barcode.FORMAT_PDF417;
            if (i85 >= 51) {
                int i87 = i26 + 1;
                int iCharAt12 = strM10127a.charAt(i26);
                char c12 = 55296;
                if (iCharAt12 >= 55296) {
                    int i88 = iCharAt12 & 8191;
                    int i89 = i87;
                    int i90 = 13;
                    while (true) {
                        i37 = i89 + 1;
                        cCharAt10 = strM10127a.charAt(i89);
                        if (cCharAt10 < c12) {
                            break;
                        }
                        i88 |= (cCharAt10 & 8191) << i90;
                        i90 += 13;
                        i89 = i37;
                        c12 = 55296;
                    }
                    iCharAt12 = i88 | (cCharAt10 << i90);
                    i32 = i37;
                } else {
                    i32 = i87;
                }
                int i91 = i32;
                int i92 = i85 - 51;
                if (i92 == 9 || i92 == 17) {
                    i33 = i15 + 1;
                    int i93 = i76 / 3;
                    objArr[i93 + i93 + 1] = objArrM10128b[i15];
                } else {
                    if (i92 != 12) {
                        i34 = i86;
                    } else if (c1876cd2.zzc() == 1 || i86 != 0) {
                        i33 = i15 + 1;
                        int i94 = i76 / 3;
                        objArr[i94 + i94 + 1] = objArrM10128b[i15];
                    } else {
                        i34 = 0;
                    }
                    i35 = iCharAt12 + iCharAt12;
                    obj = objArrM10128b[i35];
                    int i95 = i34;
                    if (obj instanceof Field) {
                        fieldM11311z2 = (Field) obj;
                    } else {
                        fieldM11311z2 = m11311z(cls2, (String) obj);
                        objArrM10128b[i35] = fieldM11311z2;
                    }
                    int i96 = i16;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM11311z2);
                    i36 = i35 + 1;
                    obj2 = objArrM10128b[i36];
                    i27 = i96;
                    if (obj2 instanceof Field) {
                        fieldM11311z3 = (Field) obj2;
                    } else {
                        fieldM11311z3 = m11311z(cls2, (String) obj2);
                        objArrM10128b[i36] = fieldM11311z3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM11311z3);
                    strM10127a = strM10127a;
                    i29 = i95;
                    i26 = i91;
                    i28 = 0;
                    c10 = 55296;
                }
                i15 = i33;
                i34 = i86;
                i35 = iCharAt12 + iCharAt12;
                obj = objArrM10128b[i35];
                int i97 = i34;
                if (obj instanceof Field) {
                    fieldM11311z2 = (Field) obj;
                } else {
                    fieldM11311z2 = m11311z(cls2, (String) obj);
                    objArrM10128b[i35] = fieldM11311z2;
                }
                int i98 = i16;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM11311z2);
                i36 = i35 + 1;
                obj2 = objArrM10128b[i36];
                i27 = i98;
                if (obj2 instanceof Field) {
                    fieldM11311z3 = (Field) obj2;
                } else {
                    fieldM11311z3 = m11311z(cls2, (String) obj2);
                    objArrM10128b[i36] = fieldM11311z3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM11311z3);
                strM10127a = strM10127a;
                i29 = i97;
                i26 = i91;
                i28 = 0;
                c10 = 55296;
            } else {
                i27 = i16;
                int i99 = i15 + 1;
                Field fieldM11311z4 = m11311z(cls2, (String) objArrM10128b[i15]);
                if (i85 == 9 || i85 == 17) {
                    int i100 = i76 / 3;
                    objArr[i100 + i100 + 1] = fieldM11311z4.getType();
                } else {
                    if (i85 != 27) {
                        if (i85 == 49) {
                            i15 += 2;
                            i31 = 1;
                        } else if (i85 == 12 || i85 == 30 || i85 == 44) {
                            if (c1876cd2.zzc() == 1 || i86 != 0) {
                                i15 += 2;
                                int i101 = i76 / 3;
                                objArr[i101 + i101 + 1] = objArrM10128b[i99];
                            } else {
                                i15 = i99;
                                i86 = 0;
                            }
                        } else if (i85 == 50) {
                            int i102 = i15 + 2;
                            int i103 = i73 + 1;
                            iArr[i73] = i76;
                            int i104 = i76 / 3;
                            int i105 = i104 + i104;
                            objArr[i105] = objArrM10128b[i99];
                            if (i86 != 0) {
                                objArr[i105 + 1] = objArrM10128b[i102];
                                i15 += 3;
                                i73 = i103;
                            } else {
                                i15 = i102;
                                i73 = i103;
                                i86 = 0;
                            }
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM11311z4);
                        if ((iCharAt11 & Barcode.FORMAT_AZTEC) != 0 || i85 > 17) {
                            c10 = 55296;
                            iObjectFieldOffset2 = 1048575;
                            i28 = 0;
                        } else {
                            int i106 = i26 + 1;
                            int iCharAt13 = strM10127a.charAt(i26);
                            if (iCharAt13 >= 55296) {
                                int i107 = iCharAt13 & 8191;
                                int i108 = 13;
                                while (true) {
                                    i30 = i106 + 1;
                                    cCharAt9 = strM10127a.charAt(i106);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i107 |= (cCharAt9 & 8191) << i108;
                                    i108 += 13;
                                    i106 = i30;
                                }
                                iCharAt13 = i107 | (cCharAt9 << i108);
                            } else {
                                i30 = i106;
                            }
                            int i109 = i27 + i27 + (iCharAt13 / 32);
                            Object obj3 = objArrM10128b[i109];
                            if (obj3 instanceof Field) {
                                fieldM11311z = (Field) obj3;
                            } else {
                                fieldM11311z = m11311z(cls2, (String) obj3);
                                objArrM10128b[i109] = fieldM11311z;
                            }
                            int i110 = iCharAt13;
                            int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM11311z);
                            i28 = i110 % 32;
                            i26 = i30;
                            c10 = 55296;
                            iObjectFieldOffset2 = iObjectFieldOffset3;
                        }
                        if (i85 >= 18 && i85 <= 49) {
                            iArr[i74] = iObjectFieldOffset;
                            i74++;
                        }
                        i29 = i86;
                    } else {
                        i31 = 1;
                        i15 += 2;
                    }
                    int i111 = i76 / 3;
                    objArr[i111 + i111 + i31] = objArrM10128b[i99];
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM11311z4);
                    if ((iCharAt11 & Barcode.FORMAT_AZTEC) != 0) {
                        c10 = 55296;
                        iObjectFieldOffset2 = 1048575;
                        i28 = 0;
                    } else {
                        c10 = 55296;
                        iObjectFieldOffset2 = 1048575;
                        i28 = 0;
                    }
                    if (i85 >= 18) {
                        iArr[i74] = iObjectFieldOffset;
                        i74++;
                    }
                    i29 = i86;
                }
                i15 = i99;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM11311z4);
                if ((iCharAt11 & Barcode.FORMAT_AZTEC) != 0) {
                    c10 = 55296;
                    iObjectFieldOffset2 = 1048575;
                    i28 = 0;
                } else {
                    c10 = 55296;
                    iObjectFieldOffset2 = 1048575;
                    i28 = 0;
                }
                if (i85 >= 18) {
                    iArr[i74] = iObjectFieldOffset;
                    i74++;
                }
                i29 = i86;
            }
            int i112 = i76 + 1;
            iArr3[i76] = iCharAt10;
            int i113 = i76 + 2;
            iArr3[i112] = ((iCharAt11 & Barcode.FORMAT_UPC_A) != 0 ? 536870912 : 0) | ((iCharAt11 & Barcode.FORMAT_QR_CODE) != 0 ? 268435456 : 0) | (i29 != 0 ? Integer.MIN_VALUE : 0) | (i85 << 20) | iObjectFieldOffset;
            i76 += 3;
            iArr3[i113] = (i28 << 20) | iObjectFieldOffset2;
            i42 = i26;
            strM10127a = strM10127a;
            c11 = c10;
            c1876cd = c1876cd2;
            length = length;
            i16 = i27;
        }
        return new C2226vc(iArr3, objArr, i11, i13, c1876cd.zzb(), false, iArr, i14, i71, c2262xc, c1894dc, abstractC2119pd, abstractC2242wa, c2082nc);
    }

    /* JADX INFO: renamed from: z */
    public static Field m11311z(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e10) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 11 + name.length() + 29 + String.valueOf(string).length());
            sb2.append("Field ");
            sb2.append(str);
            sb2.append(" for ");
            sb2.append(name);
            sb2.append(" not found. Known fields are ");
            sb2.append(string);
            throw new RuntimeException(sb2.toString(), e10);
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m11312A(Object obj, Object obj2, int i10) {
        if (m11325p(obj2, i10)) {
            int iM11321K = m11321K(i10) & 1048575;
            Unsafe unsafe = f8948m;
            long j10 = iM11321K;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                int i11 = this.f8949a[i10];
                String string = obj2.toString();
                StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 38 + string.length());
                sb2.append("Source subfield ");
                sb2.append(i11);
                sb2.append(" is present but null: ");
                sb2.append(string);
                throw new IllegalStateException(sb2.toString());
            }
            InterfaceC1895dd interfaceC1895ddM11314C = m11314C(i10);
            if (!m11325p(obj, i10)) {
                if (m11300g(object)) {
                    Object objZza = interfaceC1895ddM11314C.zza();
                    interfaceC1895ddM11314C.mo10308b(objZza, object);
                    unsafe.putObject(obj, j10, objZza);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                m11326q(obj, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!m11300g(object2)) {
                Object objZza2 = interfaceC1895ddM11314C.zza();
                interfaceC1895ddM11314C.mo10308b(objZza2, object2);
                unsafe.putObject(obj, j10, objZza2);
                object2 = objZza2;
            }
            interfaceC1895ddM11314C.mo10308b(object2, object);
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m11313B(Object obj, Object obj2, int i10) {
        int[] iArr = this.f8949a;
        int i11 = iArr[i10];
        if (m11327r(obj2, i11, i10)) {
            int iM11321K = m11321K(i10) & 1048575;
            Unsafe unsafe = f8948m;
            long j10 = iM11321K;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                int i12 = iArr[i10];
                String string = obj2.toString();
                StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 38 + string.length());
                sb2.append("Source subfield ");
                sb2.append(i12);
                sb2.append(" is present but null: ");
                sb2.append(string);
                throw new IllegalStateException(sb2.toString());
            }
            InterfaceC1895dd interfaceC1895ddM11314C = m11314C(i10);
            if (!m11327r(obj, i11, i10)) {
                if (m11300g(object)) {
                    Object objZza = interfaceC1895ddM11314C.zza();
                    interfaceC1895ddM11314C.mo10308b(objZza, object);
                    unsafe.putObject(obj, j10, objZza);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                m11328s(obj, i11, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!m11300g(object2)) {
                Object objZza2 = interfaceC1895ddM11314C.zza();
                interfaceC1895ddM11314C.mo10308b(objZza2, object2);
                unsafe.putObject(obj, j10, objZza2);
                object2 = objZza2;
            }
            interfaceC1895ddM11314C.mo10308b(object2, object);
        }
    }

    /* JADX INFO: renamed from: C */
    public final InterfaceC1895dd m11314C(int i10) {
        Object[] objArr = this.f8950b;
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        InterfaceC1895dd interfaceC1895dd = (InterfaceC1895dd) objArr[i12];
        if (interfaceC1895dd != null) {
            return interfaceC1895dd;
        }
        InterfaceC1895dd interfaceC1895ddM10035b = C1838ad.m10034a().m10035b((Class) objArr[i12 + 1]);
        objArr[i12] = interfaceC1895ddM10035b;
        return interfaceC1895ddM10035b;
    }

    /* JADX INFO: renamed from: D */
    public final Object m11315D(int i10) {
        int i11 = i10 / 3;
        return this.f8950b[i11 + i11];
    }

    /* JADX INFO: renamed from: E */
    public final InterfaceC2117pb m11316E(int i10) {
        int i11 = i10 / 3;
        return (InterfaceC2117pb) this.f8950b[i11 + i11 + 1];
    }

    /* JADX INFO: renamed from: F */
    public final Object m11317F(Object obj, int i10) {
        InterfaceC1895dd interfaceC1895ddM11314C = m11314C(i10);
        int iM11321K = m11321K(i10) & 1048575;
        if (!m11325p(obj, i10)) {
            return interfaceC1895ddM11314C.zza();
        }
        Object object = f8948m.getObject(obj, iM11321K);
        if (m11300g(object)) {
            return object;
        }
        Object objZza = interfaceC1895ddM11314C.zza();
        if (object != null) {
            interfaceC1895ddM11314C.mo10308b(objZza, object);
        }
        return objZza;
    }

    /* JADX INFO: renamed from: G */
    public final void m11318G(Object obj, int i10, Object obj2) {
        f8948m.putObject(obj, m11321K(i10) & 1048575, obj2);
        m11326q(obj, i10);
    }

    /* JADX INFO: renamed from: H */
    public final Object m11319H(Object obj, int i10, int i11) {
        InterfaceC1895dd interfaceC1895ddM11314C = m11314C(i11);
        if (!m11327r(obj, i10, i11)) {
            return interfaceC1895ddM11314C.zza();
        }
        Object object = f8948m.getObject(obj, m11321K(i11) & 1048575);
        if (m11300g(object)) {
            return object;
        }
        Object objZza = interfaceC1895ddM11314C.zza();
        if (object != null) {
            interfaceC1895ddM11314C.mo10308b(objZza, object);
        }
        return objZza;
    }

    /* JADX INFO: renamed from: I */
    public final void m11320I(Object obj, int i10, int i11, Object obj2) {
        f8948m.putObject(obj, m11321K(i11) & 1048575, obj2);
        m11328s(obj, i10, i11);
    }

    /* JADX INFO: renamed from: K */
    public final int m11321K(int i10) {
        return this.f8949a[i10 + 1];
    }

    /* JADX INFO: renamed from: L */
    public final int m11322L(int i10) {
        return this.f8949a[i10 + 2];
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00db  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e6 A[LOOP:2: B:53:0x00d5->B:58:0x00e6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x00fc A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.InterfaceC1895dd
    /* JADX INFO: renamed from: a */
    public final boolean mo10307a(Object obj) {
        int i10;
        int i11;
        List list;
        InterfaceC1895dd interfaceC1895ddM11314C;
        int i12;
        int i13 = 0;
        int i14 = 0;
        int i15 = 1048575;
        while (i14 < this.f8956h) {
            int[] iArr = this.f8955g;
            int[] iArr2 = this.f8949a;
            int i16 = iArr[i14];
            int i17 = iArr2[i16];
            int iM11321K = m11321K(i16);
            int i18 = iArr2[i16 + 2];
            int i19 = i18 & 1048575;
            int i20 = 1 << (i18 >>> 20);
            if (i19 != i15) {
                if (i19 != 1048575) {
                    i13 = f8948m.getInt(obj, i19);
                }
                i11 = i13;
                i10 = i19;
            } else {
                int i21 = i13;
                i10 = i15;
                i11 = i21;
            }
            if ((268435456 & iM11321K) != 0 && !m11324o(obj, i16, i10, i11, i20)) {
                return false;
            }
            int iM11299M = m11299M(iM11321K);
            if (iM11299M == 9 || iM11299M == 17) {
                if (m11324o(obj, i16, i10, i11, i20) && !m11298J(obj, iM11321K, m11314C(i16))) {
                    return false;
                }
            } else if (iM11299M == 27) {
                list = (List) C2245wd.m11405s(obj, iM11321K & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    interfaceC1895ddM11314C = m11314C(i16);
                    for (i12 = 0; i12 < list.size(); i12++) {
                        if (!interfaceC1895ddM11314C.mo10307a(list.get(i12))) {
                            return false;
                        }
                    }
                }
            } else if (iM11299M == 60 || iM11299M == 68) {
                if (m11327r(obj, i17, i16) && !m11298J(obj, iM11321K, m11314C(i16))) {
                    return false;
                }
            } else if (iM11299M == 49) {
                list = (List) C2245wd.m11405s(obj, iM11321K & 1048575);
                if (list.isEmpty()) {
                    interfaceC1895ddM11314C = m11314C(i16);
                    while (i12 < list.size()) {
                        if (!interfaceC1895ddM11314C.mo10307a(list.get(i12))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iM11299M != 50) {
                continue;
            } else {
                C2064mc c2064mc = (C2064mc) C2245wd.m11405s(obj, iM11321K & 1048575);
                if (!c2064mc.isEmpty() && ((C2045lc) m11315D(i16)).m10911e().f8539c.m10036a() == EnumC1858be.MESSAGE) {
                    InterfaceC1895dd interfaceC1895ddM10035b = null;
                    for (Object obj2 : c2064mc.values()) {
                        if (interfaceC1895ddM10035b == null) {
                            interfaceC1895ddM10035b = C1838ad.m10034a().m10035b(obj2.getClass());
                        }
                        if (!interfaceC1895ddM10035b.mo10307a(obj2)) {
                            return false;
                        }
                    }
                }
            }
            i14++;
            i15 = i10;
            i13 = i11;
        }
        return !this.f8954f || ((AbstractC1969hb) obj).zzb.m10032e();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1895dd
    /* JADX INFO: renamed from: b */
    public final void mo10308b(Object obj, Object obj2) {
        m11301h(obj);
        obj2.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f8949a;
            if (i10 >= iArr.length) {
                C1933fd.m10553d(this.f8958j, obj, obj2);
                if (this.f8954f) {
                    C1933fd.m10552c(this.f8959k, obj, obj2);
                    return;
                }
                return;
            }
            int iM11321K = m11321K(i10);
            int i11 = 1048575 & iM11321K;
            int iM11299M = m11299M(iM11321K);
            int i12 = iArr[i10];
            long j10 = i11;
            switch (iM11299M) {
                case 0:
                    if (m11325p(obj2, i10)) {
                        C2245wd.m11404r(obj, j10, C2245wd.m11403q(obj2, j10));
                        m11326q(obj, i10);
                    }
                    break;
                case 1:
                    if (m11325p(obj2, i10)) {
                        C2245wd.m11402p(obj, j10, C2245wd.m11401o(obj2, j10));
                        m11326q(obj, i10);
                    }
                    break;
                case 2:
                    if (m11325p(obj2, i10)) {
                        C2245wd.m11398l(obj, j10, C2245wd.m11397k(obj2, j10));
                        m11326q(obj, i10);
                    }
                    break;
                case 3:
                    if (m11325p(obj2, i10)) {
                        C2245wd.m11398l(obj, j10, C2245wd.m11397k(obj2, j10));
                        m11326q(obj, i10);
                    }
                    break;
                case 4:
                    if (m11325p(obj2, i10)) {
                        C2245wd.m11396j(obj, j10, C2245wd.m11395i(obj2, j10));
                        m11326q(obj, i10);
                    }
                    break;
                case 5:
                    if (m11325p(obj2, i10)) {
                        C2245wd.m11398l(obj, j10, C2245wd.m11397k(obj2, j10));
                        m11326q(obj, i10);
                    }
                    break;
                case 6:
                    if (m11325p(obj2, i10)) {
                        C2245wd.m11396j(obj, j10, C2245wd.m11395i(obj2, j10));
                        m11326q(obj, i10);
                    }
                    break;
                case 7:
                    if (m11325p(obj2, i10)) {
                        C2245wd.m11400n(obj, j10, C2245wd.m11399m(obj2, j10));
                        m11326q(obj, i10);
                    }
                    break;
                case 8:
                    if (m11325p(obj2, i10)) {
                        C2245wd.m11406t(obj, j10, C2245wd.m11405s(obj2, j10));
                        m11326q(obj, i10);
                    }
                    break;
                case 9:
                    m11312A(obj, obj2, i10);
                    break;
                case 10:
                    if (m11325p(obj2, i10)) {
                        C2245wd.m11406t(obj, j10, C2245wd.m11405s(obj2, j10));
                        m11326q(obj, i10);
                    }
                    break;
                case 11:
                    if (m11325p(obj2, i10)) {
                        C2245wd.m11396j(obj, j10, C2245wd.m11395i(obj2, j10));
                        m11326q(obj, i10);
                    }
                    break;
                case 12:
                    if (m11325p(obj2, i10)) {
                        C2245wd.m11396j(obj, j10, C2245wd.m11395i(obj2, j10));
                        m11326q(obj, i10);
                    }
                    break;
                case 13:
                    if (m11325p(obj2, i10)) {
                        C2245wd.m11396j(obj, j10, C2245wd.m11395i(obj2, j10));
                        m11326q(obj, i10);
                    }
                    break;
                case 14:
                    if (m11325p(obj2, i10)) {
                        C2245wd.m11398l(obj, j10, C2245wd.m11397k(obj2, j10));
                        m11326q(obj, i10);
                    }
                    break;
                case 15:
                    if (m11325p(obj2, i10)) {
                        C2245wd.m11396j(obj, j10, C2245wd.m11395i(obj2, j10));
                        m11326q(obj, i10);
                    }
                    break;
                case 16:
                    if (m11325p(obj2, i10)) {
                        C2245wd.m11398l(obj, j10, C2245wd.m11397k(obj2, j10));
                        m11326q(obj, i10);
                    }
                    break;
                case 17:
                    m11312A(obj, obj2, i10);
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
                    InterfaceC2189tb interfaceC2189tbMo10071y = (InterfaceC2189tb) C2245wd.m11405s(obj, j10);
                    InterfaceC2189tb interfaceC2189tb = (InterfaceC2189tb) C2245wd.m11405s(obj2, j10);
                    int size = interfaceC2189tbMo10071y.size();
                    int size2 = interfaceC2189tb.size();
                    if (size > 0 && size2 > 0) {
                        if (!interfaceC2189tbMo10071y.zza()) {
                            interfaceC2189tbMo10071y = interfaceC2189tbMo10071y.mo10071y(size2 + size);
                        }
                        interfaceC2189tbMo10071y.addAll(interfaceC2189tb);
                    }
                    if (size > 0) {
                        interfaceC2189tb = interfaceC2189tbMo10071y;
                    }
                    C2245wd.m11406t(obj, j10, interfaceC2189tb);
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    AbstractC2119pd abstractC2119pd = C1933fd.f8449a;
                    C2245wd.m11406t(obj, j10, C2082nc.m11014a(C2245wd.m11405s(obj, j10), C2245wd.m11405s(obj2, j10)));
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
                    if (m11327r(obj2, i12, i10)) {
                        C2245wd.m11406t(obj, j10, C2245wd.m11405s(obj2, j10));
                        m11328s(obj, i12, i10);
                    }
                    break;
                case 60:
                    m11313B(obj, obj2, i10);
                    break;
                case 61:
                case 62:
                case 63:
                case Barcode.FORMAT_EAN_8 /* 64 */:
                case 65:
                case 66:
                case 67:
                    if (m11327r(obj2, i12, i10)) {
                        C2245wd.m11406t(obj, j10, C2245wd.m11405s(obj2, j10));
                        m11328s(obj, i12, i10);
                    }
                    break;
                case 68:
                    m11313B(obj, obj2, i10);
                    break;
            }
            i10 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.InterfaceC1895dd
    /* JADX INFO: renamed from: c */
    public final void mo10309c(Object obj) {
        if (m11300g(obj)) {
            if (obj instanceof AbstractC2025kb) {
                AbstractC2025kb abstractC2025kb = (AbstractC2025kb) obj;
                abstractC2025kb.m10789r(Integer.MAX_VALUE);
                abstractC2025kb.zza = 0;
                abstractC2025kb.m10783l();
            }
            int[] iArr = this.f8949a;
            for (int i10 = 0; i10 < iArr.length; i10 += 3) {
                int iM11321K = m11321K(i10);
                int i11 = 1048575 & iM11321K;
                int iM11299M = m11299M(iM11321K);
                long j10 = i11;
                if (iM11299M != 9) {
                    if (iM11299M != 60 && iM11299M != 68) {
                        switch (iM11299M) {
                            case 17:
                                if (m11325p(obj, i10)) {
                                    m11314C(i10).mo10309c(f8948m.getObject(obj, j10));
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
                                ((InterfaceC2189tb) C2245wd.m11405s(obj, j10)).zzb();
                                break;
                            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                                Unsafe unsafe = f8948m;
                                Object object = unsafe.getObject(obj, j10);
                                if (object != null) {
                                    ((C2064mc) object).m11001e();
                                    unsafe.putObject(obj, j10, object);
                                }
                                break;
                        }
                    } else if (m11327r(obj, iArr[i10], i10)) {
                        m11314C(i10).mo10309c(f8948m.getObject(obj, j10));
                    }
                } else if (m11325p(obj, i10)) {
                    m11314C(i10).mo10309c(f8948m.getObject(obj, j10));
                }
            }
            this.f8958j.mo11079b(obj);
            if (this.f8954f) {
                this.f8959k.mo11380a(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1895dd
    /* JADX INFO: renamed from: d */
    public final void mo10310d(Object obj, byte[] bArr, int i10, int i11, C2295z9 c2295z9) {
        m11330x(obj, bArr, i10, i11, 0, c2295z9);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    @Override // com.google.android.gms.internal.measurement.InterfaceC1895dd
    /* JADX INFO: renamed from: e */
    public final void mo10311e(Object obj, InterfaceC1877ce interfaceC1877ce) {
        Map.Entry entry;
        int i10;
        C2226vc<T> c2226vc = this;
        if (c2226vc.f8954f) {
            C1836ab c1836ab = ((AbstractC1969hb) obj).zzb;
            if (c1836ab.f8263a.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) c1836ab.m10030c().next();
            }
        } else {
            entry = null;
        }
        int[] iArr = c2226vc.f8949a;
        Unsafe unsafe = f8948m;
        int i11 = 1048575;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i13 < iArr.length) {
            int iM11321K = c2226vc.m11321K(i13);
            int iM11299M = m11299M(iM11321K);
            int i15 = iArr[i13];
            if (iM11299M <= 17) {
                int i16 = iArr[i13 + 2];
                int i17 = i16 & i11;
                if (i17 != i12) {
                    i14 = i17 == i11 ? 0 : unsafe.getInt(obj, i17);
                    i12 = i17;
                }
                i10 = 1 << (i16 >>> 20);
            } else {
                i10 = 0;
            }
            if (entry != null) {
                throw null;
            }
            long j10 = iM11321K & i11;
            switch (iM11299M) {
                case 0:
                    if (c2226vc.m11324o(obj, i13, i12, i14, i10)) {
                        interfaceC1877ce.mo10141a(i15, C2245wd.m11403q(obj, j10));
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 1:
                    if (c2226vc.m11324o(obj, i13, i12, i14, i10)) {
                        interfaceC1877ce.mo10161u(i15, C2245wd.m11401o(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 2:
                    if (c2226vc.m11324o(obj, i13, i12, i14, i10)) {
                        interfaceC1877ce.mo10151k(i15, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 3:
                    if (c2226vc.m11324o(obj, i13, i12, i14, i10)) {
                        interfaceC1877ce.mo10129A(i15, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 4:
                    if (c2226vc.m11324o(obj, i13, i12, i14, i10)) {
                        interfaceC1877ce.mo10145e(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 5:
                    if (c2226vc.m11324o(obj, i13, i12, i14, i10)) {
                        interfaceC1877ce.mo10163w(i15, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 6:
                    if (c2226vc.m11324o(obj, i13, i12, i14, i10)) {
                        interfaceC1877ce.mo10144d(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 7:
                    if (c2226vc.m11324o(obj, i13, i12, i14, i10)) {
                        interfaceC1877ce.mo10139K(i15, C2245wd.m11399m(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 8:
                    if (c2226vc.m11324o(obj, i13, i12, i14, i10)) {
                        m11308v(i15, unsafe.getObject(obj, j10), interfaceC1877ce);
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 9:
                    if (c2226vc.m11324o(obj, i13, i12, i14, i10)) {
                        interfaceC1877ce.mo10150j(i15, unsafe.getObject(obj, j10), c2226vc.m11314C(i13));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 10:
                    if (c2226vc.m11324o(obj, i13, i12, i14, i10)) {
                        interfaceC1877ce.mo10162v(i15, (AbstractC2043la) unsafe.getObject(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 11:
                    if (c2226vc.m11324o(obj, i13, i12, i14, i10)) {
                        interfaceC1877ce.mo10133E(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 12:
                    if (c2226vc.m11324o(obj, i13, i12, i14, i10)) {
                        interfaceC1877ce.mo10158r(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 13:
                    if (c2226vc.m11324o(obj, i13, i12, i14, i10)) {
                        interfaceC1877ce.mo10148h(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 14:
                    if (c2226vc.m11324o(obj, i13, i12, i14, i10)) {
                        interfaceC1877ce.mo10160t(i15, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 15:
                    if (c2226vc.m11324o(obj, i13, i12, i14, i10)) {
                        interfaceC1877ce.mo10135G(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 16:
                    if (c2226vc.m11324o(obj, i13, i12, i14, i10)) {
                        interfaceC1877ce.mo10152l(i15, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 17:
                    if (c2226vc.m11324o(obj, i13, i12, i14, i10)) {
                        interfaceC1877ce.mo10159s(i15, unsafe.getObject(obj, j10), c2226vc.m11314C(i13));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case MlKitException.UNSUPPORTED /* 18 */:
                    C1933fd.m10555f(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 19:
                    C1933fd.m10556g(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 20:
                    C1933fd.m10557h(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 21:
                    C1933fd.m10558i(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 22:
                    C1933fd.m10562m(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 23:
                    C1933fd.m10560k(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 24:
                    C1933fd.m10565p(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 25:
                    C1933fd.m10568s(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 26:
                    int i18 = iArr[i13];
                    List list = (List) unsafe.getObject(obj, j10);
                    AbstractC2119pd abstractC2119pd = C1933fd.f8449a;
                    if (list != null && !list.isEmpty()) {
                        interfaceC1877ce.mo10134F(i18, list);
                    }
                    break;
                case 27:
                    int i19 = iArr[i13];
                    List list2 = (List) unsafe.getObject(obj, j10);
                    InterfaceC1895dd interfaceC1895ddM11314C = c2226vc.m11314C(i13);
                    AbstractC2119pd abstractC2119pd2 = C1933fd.f8449a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i20 = 0; i20 < list2.size(); i20++) {
                            ((C2152ra) interfaceC1877ce).mo10150j(i19, list2.get(i20), interfaceC1895ddM11314C);
                        }
                    }
                    break;
                case 28:
                    int i21 = iArr[i13];
                    List list3 = (List) unsafe.getObject(obj, j10);
                    AbstractC2119pd abstractC2119pd3 = C1933fd.f8449a;
                    if (list3 != null && !list3.isEmpty()) {
                        interfaceC1877ce.mo10132D(i21, list3);
                    }
                    break;
                case 29:
                    C1933fd.m10563n(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
                    C1933fd.m10567r(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 31:
                    C1933fd.m10566q(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case Barcode.FORMAT_EAN_13 /* 32 */:
                    C1933fd.m10561l(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 33:
                    C1933fd.m10564o(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case 34:
                    C1933fd.m10559j(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c2226vc = this;
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    C1933fd.m10555f(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, true);
                    break;
                case 36:
                    C1933fd.m10556g(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, true);
                    break;
                case 37:
                    C1933fd.m10557h(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, true);
                    break;
                case 38:
                    C1933fd.m10558i(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, true);
                    break;
                case 39:
                    C1933fd.m10562m(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, true);
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    C1933fd.m10560k(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, true);
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    C1933fd.m10565p(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, true);
                    break;
                case 42:
                    C1933fd.m10568s(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, true);
                    break;
                case 43:
                    C1933fd.m10563n(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, true);
                    break;
                case 44:
                    C1933fd.m10567r(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, true);
                    break;
                case 45:
                    C1933fd.m10566q(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, true);
                    break;
                case 46:
                    C1933fd.m10561l(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, true);
                    break;
                case 47:
                    C1933fd.m10564o(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, true);
                    break;
                case 48:
                    C1933fd.m10559j(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC1877ce, true);
                    break;
                case 49:
                    int i22 = iArr[i13];
                    List list4 = (List) unsafe.getObject(obj, j10);
                    InterfaceC1895dd interfaceC1895ddM11314C2 = c2226vc.m11314C(i13);
                    AbstractC2119pd abstractC2119pd4 = C1933fd.f8449a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i23 = 0; i23 < list4.size(); i23++) {
                            ((C2152ra) interfaceC1877ce).mo10159s(i22, list4.get(i23), interfaceC1895ddM11314C2);
                        }
                    }
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    Object object = unsafe.getObject(obj, j10);
                    if (object != null) {
                        interfaceC1877ce.mo10149i(i15, ((C2045lc) c2226vc.m11315D(i13)).m10911e(), (C2064mc) object);
                    }
                    break;
                case 51:
                    if (c2226vc.m11327r(obj, i15, i13)) {
                        interfaceC1877ce.mo10141a(i15, m11302i(obj, j10));
                    }
                    break;
                case 52:
                    if (c2226vc.m11327r(obj, i15, i13)) {
                        interfaceC1877ce.mo10161u(i15, m11303j(obj, j10));
                    }
                    break;
                case 53:
                    if (c2226vc.m11327r(obj, i15, i13)) {
                        interfaceC1877ce.mo10151k(i15, m11305l(obj, j10));
                    }
                    break;
                case 54:
                    if (c2226vc.m11327r(obj, i15, i13)) {
                        interfaceC1877ce.mo10129A(i15, m11305l(obj, j10));
                    }
                    break;
                case 55:
                    if (c2226vc.m11327r(obj, i15, i13)) {
                        interfaceC1877ce.mo10145e(i15, m11304k(obj, j10));
                    }
                    break;
                case 56:
                    if (c2226vc.m11327r(obj, i15, i13)) {
                        interfaceC1877ce.mo10163w(i15, m11305l(obj, j10));
                    }
                    break;
                case 57:
                    if (c2226vc.m11327r(obj, i15, i13)) {
                        interfaceC1877ce.mo10144d(i15, m11304k(obj, j10));
                    }
                    break;
                case 58:
                    if (c2226vc.m11327r(obj, i15, i13)) {
                        interfaceC1877ce.mo10139K(i15, m11306m(obj, j10));
                    }
                    break;
                case 59:
                    if (c2226vc.m11327r(obj, i15, i13)) {
                        m11308v(i15, unsafe.getObject(obj, j10), interfaceC1877ce);
                    }
                    break;
                case 60:
                    if (c2226vc.m11327r(obj, i15, i13)) {
                        interfaceC1877ce.mo10150j(i15, unsafe.getObject(obj, j10), c2226vc.m11314C(i13));
                    }
                    break;
                case 61:
                    if (c2226vc.m11327r(obj, i15, i13)) {
                        interfaceC1877ce.mo10162v(i15, (AbstractC2043la) unsafe.getObject(obj, j10));
                    }
                    break;
                case 62:
                    if (c2226vc.m11327r(obj, i15, i13)) {
                        interfaceC1877ce.mo10133E(i15, m11304k(obj, j10));
                    }
                    break;
                case 63:
                    if (c2226vc.m11327r(obj, i15, i13)) {
                        interfaceC1877ce.mo10158r(i15, m11304k(obj, j10));
                    }
                    break;
                case Barcode.FORMAT_EAN_8 /* 64 */:
                    if (c2226vc.m11327r(obj, i15, i13)) {
                        interfaceC1877ce.mo10148h(i15, m11304k(obj, j10));
                    }
                    break;
                case 65:
                    if (c2226vc.m11327r(obj, i15, i13)) {
                        interfaceC1877ce.mo10160t(i15, m11305l(obj, j10));
                    }
                    break;
                case 66:
                    if (c2226vc.m11327r(obj, i15, i13)) {
                        interfaceC1877ce.mo10135G(i15, m11304k(obj, j10));
                    }
                    break;
                case 67:
                    if (c2226vc.m11327r(obj, i15, i13)) {
                        interfaceC1877ce.mo10152l(i15, m11305l(obj, j10));
                    }
                    break;
                case 68:
                    if (c2226vc.m11327r(obj, i15, i13)) {
                        interfaceC1877ce.mo10159s(i15, unsafe.getObject(obj, j10), c2226vc.m11314C(i13));
                    }
                    break;
            }
            i13 += 3;
            i11 = 1048575;
            c2226vc = this;
        }
        if (entry != null) {
            throw null;
        }
        ((AbstractC2025kb) obj).zzc.m11113g(interfaceC1877ce);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1895dd
    /* JADX INFO: renamed from: f */
    public final boolean mo10312f(Object obj, Object obj2) {
        boolean zM10551b;
        for (int i10 = 0; i10 < this.f8949a.length; i10 += 3) {
            int iM11321K = m11321K(i10);
            long j10 = iM11321K & 1048575;
            switch (m11299M(iM11321K)) {
                case 0:
                    if (!m11323n(obj, obj2, i10) || Double.doubleToLongBits(C2245wd.m11403q(obj, j10)) != Double.doubleToLongBits(C2245wd.m11403q(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!m11323n(obj, obj2, i10) || Float.floatToIntBits(C2245wd.m11401o(obj, j10)) != Float.floatToIntBits(C2245wd.m11401o(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!m11323n(obj, obj2, i10) || C2245wd.m11397k(obj, j10) != C2245wd.m11397k(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!m11323n(obj, obj2, i10) || C2245wd.m11397k(obj, j10) != C2245wd.m11397k(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!m11323n(obj, obj2, i10) || C2245wd.m11395i(obj, j10) != C2245wd.m11395i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!m11323n(obj, obj2, i10) || C2245wd.m11397k(obj, j10) != C2245wd.m11397k(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!m11323n(obj, obj2, i10) || C2245wd.m11395i(obj, j10) != C2245wd.m11395i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!m11323n(obj, obj2, i10) || C2245wd.m11399m(obj, j10) != C2245wd.m11399m(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!m11323n(obj, obj2, i10) || !C1933fd.m10551b(C2245wd.m11405s(obj, j10), C2245wd.m11405s(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!m11323n(obj, obj2, i10) || !C1933fd.m10551b(C2245wd.m11405s(obj, j10), C2245wd.m11405s(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!m11323n(obj, obj2, i10) || !C1933fd.m10551b(C2245wd.m11405s(obj, j10), C2245wd.m11405s(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!m11323n(obj, obj2, i10) || C2245wd.m11395i(obj, j10) != C2245wd.m11395i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!m11323n(obj, obj2, i10) || C2245wd.m11395i(obj, j10) != C2245wd.m11395i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!m11323n(obj, obj2, i10) || C2245wd.m11395i(obj, j10) != C2245wd.m11395i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!m11323n(obj, obj2, i10) || C2245wd.m11397k(obj, j10) != C2245wd.m11397k(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!m11323n(obj, obj2, i10) || C2245wd.m11395i(obj, j10) != C2245wd.m11395i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!m11323n(obj, obj2, i10) || C2245wd.m11397k(obj, j10) != C2245wd.m11397k(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!m11323n(obj, obj2, i10) || !C1933fd.m10551b(C2245wd.m11405s(obj, j10), C2245wd.m11405s(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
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
                    zM10551b = C1933fd.m10551b(C2245wd.m11405s(obj, j10), C2245wd.m11405s(obj2, j10));
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    zM10551b = C1933fd.m10551b(C2245wd.m11405s(obj, j10), C2245wd.m11405s(obj2, j10));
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
                    long jM11322L = m11322L(i10) & 1048575;
                    if (C2245wd.m11395i(obj, jM11322L) != C2245wd.m11395i(obj2, jM11322L) || !C1933fd.m10551b(C2245wd.m11405s(obj, j10), C2245wd.m11405s(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zM10551b) {
                return false;
            }
        }
        if (!((AbstractC2025kb) obj).zzc.equals(((AbstractC2025kb) obj2).zzc)) {
            return false;
        }
        if (this.f8954f) {
            return ((AbstractC1969hb) obj).zzb.equals(((AbstractC1969hb) obj2).zzb);
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m11323n(Object obj, Object obj2, int i10) {
        return m11325p(obj, i10) == m11325p(obj2, i10);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m11324o(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return m11325p(obj, i10);
        }
        return (i12 & i13) != 0;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m11325p(Object obj, int i10) {
        int iM11322L = m11322L(i10);
        long j10 = iM11322L & 1048575;
        if (j10 != 1048575) {
            return (C2245wd.m11395i(obj, j10) & (1 << (iM11322L >>> 20))) != 0;
        }
        int iM11321K = m11321K(i10);
        long j11 = iM11321K & 1048575;
        switch (m11299M(iM11321K)) {
            case 0:
                return Double.doubleToRawLongBits(C2245wd.m11403q(obj, j11)) != 0;
            case 1:
                return Float.floatToRawIntBits(C2245wd.m11401o(obj, j11)) != 0;
            case 2:
                return C2245wd.m11397k(obj, j11) != 0;
            case 3:
                return C2245wd.m11397k(obj, j11) != 0;
            case 4:
                return C2245wd.m11395i(obj, j11) != 0;
            case 5:
                return C2245wd.m11397k(obj, j11) != 0;
            case 6:
                return C2245wd.m11395i(obj, j11) != 0;
            case 7:
                return C2245wd.m11399m(obj, j11);
            case 8:
                Object objM11405s = C2245wd.m11405s(obj, j11);
                if (objM11405s instanceof String) {
                    return !((String) objM11405s).isEmpty();
                }
                if (objM11405s instanceof AbstractC2043la) {
                    return !AbstractC2043la.f8558b.equals(objM11405s);
                }
                throw new IllegalArgumentException();
            case 9:
                return C2245wd.m11405s(obj, j11) != null;
            case 10:
                return !AbstractC2043la.f8558b.equals(C2245wd.m11405s(obj, j11));
            case 11:
                return C2245wd.m11395i(obj, j11) != 0;
            case 12:
                return C2245wd.m11395i(obj, j11) != 0;
            case 13:
                return C2245wd.m11395i(obj, j11) != 0;
            case 14:
                return C2245wd.m11397k(obj, j11) != 0;
            case 15:
                return C2245wd.m11395i(obj, j11) != 0;
            case 16:
                return C2245wd.m11397k(obj, j11) != 0;
            case 17:
                return C2245wd.m11405s(obj, j11) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m11326q(Object obj, int i10) {
        int iM11322L = m11322L(i10);
        long j10 = 1048575 & iM11322L;
        if (j10 == 1048575) {
            return;
        }
        C2245wd.m11396j(obj, j10, (1 << (iM11322L >>> 20)) | C2245wd.m11395i(obj, j10));
    }

    /* JADX INFO: renamed from: r */
    public final boolean m11327r(Object obj, int i10, int i11) {
        return C2245wd.m11395i(obj, (long) (m11322L(i11) & 1048575)) == i10;
    }

    /* JADX INFO: renamed from: s */
    public final void m11328s(Object obj, int i10, int i11) {
        C2245wd.m11396j(obj, m11322L(i11) & 1048575, i10);
    }

    /* JADX INFO: renamed from: t */
    public final int m11329t(int i10, int i11) {
        int[] iArr = this.f8949a;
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

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 41981. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: x */
    public final int m11330x(java.lang.Object r35, byte[] r36, int r37, int r38, int r39, com.google.android.gms.internal.measurement.C2295z9 r40) {
        /*
            Method dump skipped, instruction units count: 4198
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C2226vc.m11330x(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.z9):int");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1895dd
    public final Object zza() {
        return ((AbstractC2025kb) this.f8953e).m10784m();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1895dd
    public final int zzc(Object obj) {
        int i10;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i11;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int[] iArr = this.f8949a;
            if (i12 >= iArr.length) {
                int iHashCode = (i13 * 53) + ((AbstractC2025kb) obj).zzc.hashCode();
                return this.f8954f ? (iHashCode * 53) + ((AbstractC1969hb) obj).zzb.f8263a.hashCode() : iHashCode;
            }
            int iM11321K = m11321K(i12);
            int i14 = 1048575 & iM11321K;
            int iM11299M = m11299M(iM11321K);
            int i15 = iArr[i12];
            long j10 = i14;
            int iHashCode2 = 37;
            switch (iM11299M) {
                case 0:
                    i10 = i13 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(C2245wd.m11403q(obj, j10));
                    Charset charset = C2207ub.f8933a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 1:
                    i10 = i13 * 53;
                    iFloatToIntBits = Float.floatToIntBits(C2245wd.m11401o(obj, j10));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 2:
                    i10 = i13 * 53;
                    jDoubleToLongBits = C2245wd.m11397k(obj, j10);
                    Charset charset2 = C2207ub.f8933a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 3:
                    i10 = i13 * 53;
                    jDoubleToLongBits = C2245wd.m11397k(obj, j10);
                    Charset charset3 = C2207ub.f8933a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 4:
                    i10 = i13 * 53;
                    iFloatToIntBits = C2245wd.m11395i(obj, j10);
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 5:
                    i10 = i13 * 53;
                    jDoubleToLongBits = C2245wd.m11397k(obj, j10);
                    Charset charset4 = C2207ub.f8933a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 6:
                    i10 = i13 * 53;
                    iFloatToIntBits = C2245wd.m11395i(obj, j10);
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 7:
                    i10 = i13 * 53;
                    iFloatToIntBits = C2207ub.m11252b(C2245wd.m11399m(obj, j10));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 8:
                    i10 = i13 * 53;
                    iFloatToIntBits = ((String) C2245wd.m11405s(obj, j10)).hashCode();
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 9:
                    i11 = i13 * 53;
                    Object objM11405s = C2245wd.m11405s(obj, j10);
                    if (objM11405s != null) {
                        iHashCode2 = objM11405s.hashCode();
                    }
                    i13 = i11 + iHashCode2;
                    break;
                case 10:
                    i10 = i13 * 53;
                    iFloatToIntBits = C2245wd.m11405s(obj, j10).hashCode();
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 11:
                    i10 = i13 * 53;
                    iFloatToIntBits = C2245wd.m11395i(obj, j10);
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 12:
                    i10 = i13 * 53;
                    iFloatToIntBits = C2245wd.m11395i(obj, j10);
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 13:
                    i10 = i13 * 53;
                    iFloatToIntBits = C2245wd.m11395i(obj, j10);
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 14:
                    i10 = i13 * 53;
                    jDoubleToLongBits = C2245wd.m11397k(obj, j10);
                    Charset charset5 = C2207ub.f8933a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 15:
                    i10 = i13 * 53;
                    iFloatToIntBits = C2245wd.m11395i(obj, j10);
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 16:
                    i10 = i13 * 53;
                    jDoubleToLongBits = C2245wd.m11397k(obj, j10);
                    Charset charset6 = C2207ub.f8933a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 17:
                    i11 = i13 * 53;
                    Object objM11405s2 = C2245wd.m11405s(obj, j10);
                    if (objM11405s2 != null) {
                        iHashCode2 = objM11405s2.hashCode();
                    }
                    i13 = i11 + iHashCode2;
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
                    i10 = i13 * 53;
                    iFloatToIntBits = C2245wd.m11405s(obj, j10).hashCode();
                    i13 = i10 + iFloatToIntBits;
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    i10 = i13 * 53;
                    iFloatToIntBits = C2245wd.m11405s(obj, j10).hashCode();
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 51:
                    if (m11327r(obj, i15, i12)) {
                        i10 = i13 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(m11302i(obj, j10));
                        Charset charset7 = C2207ub.f8933a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 52:
                    if (m11327r(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = Float.floatToIntBits(m11303j(obj, j10));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 53:
                    if (m11327r(obj, i15, i12)) {
                        i10 = i13 * 53;
                        jDoubleToLongBits = m11305l(obj, j10);
                        Charset charset8 = C2207ub.f8933a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 54:
                    if (m11327r(obj, i15, i12)) {
                        i10 = i13 * 53;
                        jDoubleToLongBits = m11305l(obj, j10);
                        Charset charset9 = C2207ub.f8933a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 55:
                    if (m11327r(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = m11304k(obj, j10);
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 56:
                    if (m11327r(obj, i15, i12)) {
                        i10 = i13 * 53;
                        jDoubleToLongBits = m11305l(obj, j10);
                        Charset charset10 = C2207ub.f8933a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 57:
                    if (m11327r(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = m11304k(obj, j10);
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (m11327r(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = C2207ub.m11252b(m11306m(obj, j10));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (m11327r(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = ((String) C2245wd.m11405s(obj, j10)).hashCode();
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 60:
                    if (m11327r(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = C2245wd.m11405s(obj, j10).hashCode();
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 61:
                    if (m11327r(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = C2245wd.m11405s(obj, j10).hashCode();
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 62:
                    if (m11327r(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = m11304k(obj, j10);
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (m11327r(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = m11304k(obj, j10);
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case Barcode.FORMAT_EAN_8 /* 64 */:
                    if (m11327r(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = m11304k(obj, j10);
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 65:
                    if (m11327r(obj, i15, i12)) {
                        i10 = i13 * 53;
                        jDoubleToLongBits = m11305l(obj, j10);
                        Charset charset11 = C2207ub.f8933a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 66:
                    if (m11327r(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = m11304k(obj, j10);
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (m11327r(obj, i15, i12)) {
                        i10 = i13 * 53;
                        jDoubleToLongBits = m11305l(obj, j10);
                        Charset charset12 = C2207ub.f8933a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 68:
                    if (m11327r(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = C2245wd.m11405s(obj, j10).hashCode();
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
            }
            i12 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x038e  */
    /* JADX WARN: Code duplicated, block: B:84:0x01df  */
    @Override // com.google.android.gms.internal.measurement.InterfaceC1895dd
    public final int zze(Object obj) {
        int i10;
        int iM11098G;
        int iM11098G2;
        int iM11099a;
        int iM11098G3;
        int iM11098G4;
        int iM11098G5;
        int iMo10609d;
        int iM11098G6;
        int iM10549E;
        int iM10569t;
        int size;
        int iM10570u;
        int iM11098G7;
        int iM11098G8;
        int iM11098G9;
        int iM11099a2;
        int iM10547C;
        int iM11098G10;
        int iM11098G11;
        int iM11103g;
        int iM11098G12;
        int iM11098G13;
        int iM11098G14;
        int iMo10609d2;
        int iM11098G15;
        C2226vc<T> c2226vc = this;
        Unsafe unsafe = f8948m;
        int i11 = 0;
        int i12 = 0;
        int iM11098G16 = 0;
        int i13 = 1048575;
        while (true) {
            int[] iArr = c2226vc.f8949a;
            if (i11 >= iArr.length) {
                int iM11115i = iM11098G16 + ((AbstractC2025kb) obj).zzc.m11115i();
                if (!c2226vc.f8954f) {
                    return iM11115i;
                }
                C2046ld c2046ld = ((AbstractC1969hb) obj).zzb.f8263a;
                int iM10913c = c2046ld.m10913c();
                int iM10024j = 0;
                for (int i14 = 0; i14 < iM10913c; i14++) {
                    Map.Entry entryM10914d = c2046ld.m10914d(i14);
                    iM10024j += C1836ab.m10024j((InterfaceC2296za) ((C1990id) entryM10914d).m10674a(), entryM10914d.getValue());
                }
                for (Map.Entry entry : c2046ld.m10915e()) {
                    iM10024j += C1836ab.m10024j((InterfaceC2296za) entry.getKey(), entry.getValue());
                }
                return iM11115i + iM10024j;
            }
            int iM11321K = c2226vc.m11321K(i11);
            int iM11299M = m11299M(iM11321K);
            int i15 = iArr[i11];
            int i16 = iArr[i11 + 2];
            int i17 = i16 & 1048575;
            if (iM11299M <= 17) {
                if (i17 != i13) {
                    i12 = i17 == 1048575 ? 0 : unsafe.getInt(obj, i17);
                    i13 = i17;
                }
                i10 = 1 << (i16 >>> 20);
            } else {
                i10 = 0;
            }
            int i18 = iM11321K & 1048575;
            if (iM11299M >= EnumC1855bb.f8314K.zza()) {
                EnumC1855bb.f8327X.zza();
            }
            long j10 = i18;
            switch (iM11299M) {
                case 0:
                    if (c2226vc.m11324o(obj, i11, i13, i12, i10)) {
                        iM11098G16 += AbstractC2134qa.m11098G(i15 << 3) + 8;
                    }
                    break;
                case 1:
                    if (c2226vc.m11324o(obj, i11, i13, i12, i10)) {
                        iM11098G = AbstractC2134qa.m11098G(i15 << 3);
                        iM11098G4 = iM11098G + 4;
                        iM11098G16 += iM11098G4;
                    }
                    c2226vc = this;
                    break;
                case 2:
                    if (c2226vc.m11324o(obj, i11, i13, i12, i10)) {
                        long j11 = unsafe.getLong(obj, j10);
                        iM11098G2 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11099a = AbstractC2134qa.m11099a(j11);
                        iM11098G4 = iM11098G2 + iM11099a;
                        iM11098G16 += iM11098G4;
                    }
                    c2226vc = this;
                    break;
                case 3:
                    if (c2226vc.m11324o(obj, i11, i13, i12, i10)) {
                        long j12 = unsafe.getLong(obj, j10);
                        iM11098G2 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11099a = AbstractC2134qa.m11099a(j12);
                        iM11098G4 = iM11098G2 + iM11099a;
                        iM11098G16 += iM11098G4;
                    }
                    c2226vc = this;
                    break;
                case 4:
                    if (c2226vc.m11324o(obj, i11, i13, i12, i10)) {
                        long j13 = unsafe.getInt(obj, j10);
                        iM11098G2 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11099a = AbstractC2134qa.m11099a(j13);
                        iM11098G4 = iM11098G2 + iM11099a;
                        iM11098G16 += iM11098G4;
                    }
                    c2226vc = this;
                    break;
                case 5:
                    if (c2226vc.m11324o(obj, i11, i13, i12, i10)) {
                        iM11098G3 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11098G4 = iM11098G3 + 8;
                        iM11098G16 += iM11098G4;
                    }
                    c2226vc = this;
                    break;
                case 6:
                    if (c2226vc.m11324o(obj, i11, i13, i12, i10)) {
                        iM11098G = AbstractC2134qa.m11098G(i15 << 3);
                        iM11098G4 = iM11098G + 4;
                        iM11098G16 += iM11098G4;
                    }
                    c2226vc = this;
                    break;
                case 7:
                    if (c2226vc.m11324o(obj, i11, i13, i12, i10)) {
                        iM11098G4 = AbstractC2134qa.m11098G(i15 << 3) + 1;
                        iM11098G16 += iM11098G4;
                    }
                    c2226vc = this;
                    break;
                case 8:
                    if (c2226vc.m11324o(obj, i11, i13, i12, i10)) {
                        int i19 = i15 << 3;
                        Object object = unsafe.getObject(obj, j10);
                        if (object instanceof AbstractC2043la) {
                            iM11098G5 = AbstractC2134qa.m11098G(i19);
                            iMo10609d = ((AbstractC2043la) object).mo10609d();
                            iM11098G6 = AbstractC2134qa.m11098G(iMo10609d);
                            iM11098G4 = iM11098G5 + iM11098G6 + iMo10609d;
                            iM11098G16 += iM11098G4;
                        } else {
                            iM11098G2 = AbstractC2134qa.m11098G(i19);
                            iM11099a = AbstractC2134qa.m11100b((String) object);
                            iM11098G4 = iM11098G2 + iM11099a;
                            iM11098G16 += iM11098G4;
                        }
                    }
                    c2226vc = this;
                    break;
                case 9:
                    if (c2226vc.m11324o(obj, i11, i13, i12, i10)) {
                        iM10549E = C1933fd.m10549E(i15, unsafe.getObject(obj, j10), c2226vc.m11314C(i11));
                        iM11098G16 += iM10549E;
                    }
                    break;
                case 10:
                    if (c2226vc.m11324o(obj, i11, i13, i12, i10)) {
                        AbstractC2043la abstractC2043la = (AbstractC2043la) unsafe.getObject(obj, j10);
                        iM11098G5 = AbstractC2134qa.m11098G(i15 << 3);
                        iMo10609d = abstractC2043la.mo10609d();
                        iM11098G6 = AbstractC2134qa.m11098G(iMo10609d);
                        iM11098G4 = iM11098G5 + iM11098G6 + iMo10609d;
                        iM11098G16 += iM11098G4;
                    }
                    c2226vc = this;
                    break;
                case 11:
                    if (c2226vc.m11324o(obj, i11, i13, i12, i10)) {
                        int i20 = unsafe.getInt(obj, j10);
                        iM11098G2 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11099a = AbstractC2134qa.m11098G(i20);
                        iM11098G4 = iM11098G2 + iM11099a;
                        iM11098G16 += iM11098G4;
                    }
                    c2226vc = this;
                    break;
                case 12:
                    if (c2226vc.m11324o(obj, i11, i13, i12, i10)) {
                        long j14 = unsafe.getInt(obj, j10);
                        iM11098G2 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11099a = AbstractC2134qa.m11099a(j14);
                        iM11098G4 = iM11098G2 + iM11099a;
                        iM11098G16 += iM11098G4;
                    }
                    c2226vc = this;
                    break;
                case 13:
                    if (c2226vc.m11324o(obj, i11, i13, i12, i10)) {
                        iM11098G = AbstractC2134qa.m11098G(i15 << 3);
                        iM11098G4 = iM11098G + 4;
                        iM11098G16 += iM11098G4;
                    }
                    c2226vc = this;
                    break;
                case 14:
                    if (c2226vc.m11324o(obj, i11, i13, i12, i10)) {
                        iM11098G3 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11098G4 = iM11098G3 + 8;
                        iM11098G16 += iM11098G4;
                    }
                    c2226vc = this;
                    break;
                case 15:
                    if (c2226vc.m11324o(obj, i11, i13, i12, i10)) {
                        int i21 = unsafe.getInt(obj, j10);
                        iM11098G2 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11099a = AbstractC2134qa.m11098G((i21 >> 31) ^ (i21 + i21));
                        iM11098G4 = iM11098G2 + iM11099a;
                        iM11098G16 += iM11098G4;
                    }
                    c2226vc = this;
                    break;
                case 16:
                    if (c2226vc.m11324o(obj, i11, i13, i12, i10)) {
                        long j15 = unsafe.getLong(obj, j10);
                        iM11098G2 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11099a = AbstractC2134qa.m11099a((j15 >> 63) ^ (j15 + j15));
                        iM11098G4 = iM11098G2 + iM11099a;
                        iM11098G16 += iM11098G4;
                    }
                    c2226vc = this;
                    break;
                case 17:
                    if (c2226vc.m11324o(obj, i11, i13, i12, i10)) {
                        iM10549E = AbstractC2134qa.m11103g(i15, (InterfaceC2172sc) unsafe.getObject(obj, j10), c2226vc.m11314C(i11));
                        iM11098G16 += iM10549E;
                    }
                    break;
                case MlKitException.UNSUPPORTED /* 18 */:
                    iM10549E = C1933fd.m10548D(i15, (List) unsafe.getObject(obj, j10), false);
                    iM11098G16 += iM10549E;
                    break;
                case 19:
                    iM10549E = C1933fd.m10546B(i15, (List) unsafe.getObject(obj, j10), false);
                    iM11098G16 += iM10549E;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j10);
                    AbstractC2119pd abstractC2119pd = C1933fd.f8449a;
                    if (list.size() == 0) {
                        iM10569t = 0;
                    } else {
                        iM10569t = C1933fd.m10569t(list) + (list.size() * AbstractC2134qa.m11098G(i15 << 3));
                    }
                    iM11098G16 += iM10569t;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j10);
                    AbstractC2119pd abstractC2119pd2 = C1933fd.f8449a;
                    size = list2.size();
                    if (size == 0) {
                        iM10549E = 0;
                    } else {
                        iM10570u = C1933fd.m10570u(list2);
                        iM11098G7 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11099a2 = size * iM11098G7;
                        iM10549E = iM10570u + iM11099a2;
                    }
                    iM11098G16 += iM10549E;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j10);
                    AbstractC2119pd abstractC2119pd3 = C1933fd.f8449a;
                    size = list3.size();
                    if (size == 0) {
                        iM10549E = 0;
                    } else {
                        iM10570u = C1933fd.m10573x(list3);
                        iM11098G7 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11099a2 = size * iM11098G7;
                        iM10549E = iM10570u + iM11099a2;
                    }
                    iM11098G16 += iM10549E;
                    break;
                case 23:
                    iM10549E = C1933fd.m10548D(i15, (List) unsafe.getObject(obj, j10), false);
                    iM11098G16 += iM10549E;
                    break;
                case 24:
                    iM10549E = C1933fd.m10546B(i15, (List) unsafe.getObject(obj, j10), false);
                    iM11098G16 += iM10549E;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j10);
                    AbstractC2119pd abstractC2119pd4 = C1933fd.f8449a;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        iM10549E = 0;
                    } else {
                        iM10549E = size2 * (AbstractC2134qa.m11098G(i15 << 3) + 1);
                    }
                    iM11098G16 += iM10549E;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(obj, j10);
                    AbstractC2119pd abstractC2119pd5 = C1933fd.f8449a;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iM10569t = 0;
                    } else {
                        iM10569t = AbstractC2134qa.m11098G(i15 << 3) * size3;
                        if (list5 instanceof InterfaceC1875cc) {
                            InterfaceC1875cc interfaceC1875cc = (InterfaceC1875cc) list5;
                            for (int i22 = 0; i22 < size3; i22++) {
                                Object objZzc = interfaceC1875cc.zzc();
                                if (objZzc instanceof AbstractC2043la) {
                                    int iMo10609d3 = ((AbstractC2043la) objZzc).mo10609d();
                                    iM10569t += AbstractC2134qa.m11098G(iMo10609d3) + iMo10609d3;
                                } else {
                                    iM10569t += AbstractC2134qa.m11100b((String) objZzc);
                                }
                            }
                        } else {
                            for (int i23 = 0; i23 < size3; i23++) {
                                Object obj2 = list5.get(i23);
                                if (obj2 instanceof AbstractC2043la) {
                                    int iMo10609d4 = ((AbstractC2043la) obj2).mo10609d();
                                    iM10569t += AbstractC2134qa.m11098G(iMo10609d4) + iMo10609d4;
                                } else {
                                    iM10569t += AbstractC2134qa.m11100b((String) obj2);
                                }
                            }
                        }
                    }
                    iM11098G16 += iM10569t;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(obj, j10);
                    InterfaceC1895dd interfaceC1895ddM11314C = c2226vc.m11314C(i11);
                    AbstractC2119pd abstractC2119pd6 = C1933fd.f8449a;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iM11098G8 = 0;
                    } else {
                        iM11098G8 = AbstractC2134qa.m11098G(i15 << 3) * size4;
                        for (int i24 = 0; i24 < size4; i24++) {
                            Object obj3 = list6.get(i24);
                            if (obj3 instanceof C1856bc) {
                                int iM10073b = ((C1856bc) obj3).m10073b();
                                iM11098G8 += AbstractC2134qa.m11098G(iM10073b) + iM10073b;
                            } else {
                                iM11098G8 += AbstractC2134qa.m11102d((InterfaceC2172sc) obj3, interfaceC1895ddM11314C);
                            }
                        }
                    }
                    iM11098G16 += iM11098G8;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(obj, j10);
                    AbstractC2119pd abstractC2119pd7 = C1933fd.f8449a;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iM11098G9 = 0;
                    } else {
                        iM11098G9 = size5 * AbstractC2134qa.m11098G(i15 << 3);
                        for (int i25 = 0; i25 < list7.size(); i25++) {
                            int iMo10609d5 = ((AbstractC2043la) list7.get(i25)).mo10609d();
                            iM11098G9 += AbstractC2134qa.m11098G(iMo10609d5) + iMo10609d5;
                        }
                    }
                    iM11098G16 += iM11098G9;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(obj, j10);
                    AbstractC2119pd abstractC2119pd8 = C1933fd.f8449a;
                    size = list8.size();
                    if (size == 0) {
                        iM10549E = 0;
                    } else {
                        iM10570u = C1933fd.m10574y(list8);
                        iM11098G7 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11099a2 = size * iM11098G7;
                        iM10549E = iM10570u + iM11099a2;
                    }
                    iM11098G16 += iM10549E;
                    break;
                case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
                    List list9 = (List) unsafe.getObject(obj, j10);
                    AbstractC2119pd abstractC2119pd9 = C1933fd.f8449a;
                    size = list9.size();
                    if (size == 0) {
                        iM10549E = 0;
                    } else {
                        iM10570u = C1933fd.m10572w(list9);
                        iM11098G7 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11099a2 = size * iM11098G7;
                        iM10549E = iM10570u + iM11099a2;
                    }
                    iM11098G16 += iM10549E;
                    break;
                case 31:
                    iM10549E = C1933fd.m10546B(i15, (List) unsafe.getObject(obj, j10), false);
                    iM11098G16 += iM10549E;
                    break;
                case Barcode.FORMAT_EAN_13 /* 32 */:
                    iM10549E = C1933fd.m10548D(i15, (List) unsafe.getObject(obj, j10), false);
                    iM11098G16 += iM10549E;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj, j10);
                    AbstractC2119pd abstractC2119pd10 = C1933fd.f8449a;
                    size = list10.size();
                    if (size == 0) {
                        iM10549E = 0;
                    } else {
                        iM10570u = C1933fd.m10575z(list10);
                        iM11098G7 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11099a2 = size * iM11098G7;
                        iM10549E = iM10570u + iM11099a2;
                    }
                    iM11098G16 += iM10549E;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(obj, j10);
                    AbstractC2119pd abstractC2119pd11 = C1933fd.f8449a;
                    size = list11.size();
                    if (size == 0) {
                        iM10549E = 0;
                    } else {
                        iM10570u = C1933fd.m10571v(list11);
                        iM11098G7 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11099a2 = size * iM11098G7;
                        iM10549E = iM10570u + iM11099a2;
                    }
                    iM11098G16 += iM10549E;
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    iM10547C = C1933fd.m10547C((List) unsafe.getObject(obj, j10));
                    if (iM10547C > 0) {
                        iM11098G10 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11098G11 = AbstractC2134qa.m11098G(iM10547C);
                        iM11098G9 = iM11098G10 + iM11098G11 + iM10547C;
                        iM11098G16 += iM11098G9;
                    }
                    break;
                case 36:
                    iM10547C = C1933fd.m10545A((List) unsafe.getObject(obj, j10));
                    if (iM10547C > 0) {
                        iM11098G10 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11098G11 = AbstractC2134qa.m11098G(iM10547C);
                        iM11098G9 = iM11098G10 + iM11098G11 + iM10547C;
                        iM11098G16 += iM11098G9;
                    }
                    break;
                case 37:
                    iM10547C = C1933fd.m10569t((List) unsafe.getObject(obj, j10));
                    if (iM10547C > 0) {
                        iM11098G10 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11098G11 = AbstractC2134qa.m11098G(iM10547C);
                        iM11098G9 = iM11098G10 + iM11098G11 + iM10547C;
                        iM11098G16 += iM11098G9;
                    }
                    break;
                case 38:
                    iM10547C = C1933fd.m10570u((List) unsafe.getObject(obj, j10));
                    if (iM10547C > 0) {
                        iM11098G10 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11098G11 = AbstractC2134qa.m11098G(iM10547C);
                        iM11098G9 = iM11098G10 + iM11098G11 + iM10547C;
                        iM11098G16 += iM11098G9;
                    }
                    break;
                case 39:
                    iM10547C = C1933fd.m10573x((List) unsafe.getObject(obj, j10));
                    if (iM10547C > 0) {
                        iM11098G10 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11098G11 = AbstractC2134qa.m11098G(iM10547C);
                        iM11098G9 = iM11098G10 + iM11098G11 + iM10547C;
                        iM11098G16 += iM11098G9;
                    }
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    iM10547C = C1933fd.m10547C((List) unsafe.getObject(obj, j10));
                    if (iM10547C > 0) {
                        iM11098G10 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11098G11 = AbstractC2134qa.m11098G(iM10547C);
                        iM11098G9 = iM11098G10 + iM11098G11 + iM10547C;
                        iM11098G16 += iM11098G9;
                    }
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    iM10547C = C1933fd.m10545A((List) unsafe.getObject(obj, j10));
                    if (iM10547C > 0) {
                        iM11098G10 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11098G11 = AbstractC2134qa.m11098G(iM10547C);
                        iM11098G9 = iM11098G10 + iM11098G11 + iM10547C;
                        iM11098G16 += iM11098G9;
                    }
                    break;
                case 42:
                    List list12 = (List) unsafe.getObject(obj, j10);
                    AbstractC2119pd abstractC2119pd12 = C1933fd.f8449a;
                    iM10547C = list12.size();
                    if (iM10547C > 0) {
                        iM11098G10 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11098G11 = AbstractC2134qa.m11098G(iM10547C);
                        iM11098G9 = iM11098G10 + iM11098G11 + iM10547C;
                        iM11098G16 += iM11098G9;
                    }
                    break;
                case 43:
                    iM10547C = C1933fd.m10574y((List) unsafe.getObject(obj, j10));
                    if (iM10547C > 0) {
                        iM11098G10 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11098G11 = AbstractC2134qa.m11098G(iM10547C);
                        iM11098G9 = iM11098G10 + iM11098G11 + iM10547C;
                        iM11098G16 += iM11098G9;
                    }
                    break;
                case 44:
                    iM10547C = C1933fd.m10572w((List) unsafe.getObject(obj, j10));
                    if (iM10547C > 0) {
                        iM11098G10 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11098G11 = AbstractC2134qa.m11098G(iM10547C);
                        iM11098G9 = iM11098G10 + iM11098G11 + iM10547C;
                        iM11098G16 += iM11098G9;
                    }
                    break;
                case 45:
                    iM10547C = C1933fd.m10545A((List) unsafe.getObject(obj, j10));
                    if (iM10547C > 0) {
                        iM11098G10 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11098G11 = AbstractC2134qa.m11098G(iM10547C);
                        iM11098G9 = iM11098G10 + iM11098G11 + iM10547C;
                        iM11098G16 += iM11098G9;
                    }
                    break;
                case 46:
                    iM10547C = C1933fd.m10547C((List) unsafe.getObject(obj, j10));
                    if (iM10547C > 0) {
                        iM11098G10 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11098G11 = AbstractC2134qa.m11098G(iM10547C);
                        iM11098G9 = iM11098G10 + iM11098G11 + iM10547C;
                        iM11098G16 += iM11098G9;
                    }
                    break;
                case 47:
                    iM10547C = C1933fd.m10575z((List) unsafe.getObject(obj, j10));
                    if (iM10547C > 0) {
                        iM11098G10 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11098G11 = AbstractC2134qa.m11098G(iM10547C);
                        iM11098G9 = iM11098G10 + iM11098G11 + iM10547C;
                        iM11098G16 += iM11098G9;
                    }
                    break;
                case 48:
                    iM10547C = C1933fd.m10571v((List) unsafe.getObject(obj, j10));
                    if (iM10547C > 0) {
                        iM11098G10 = AbstractC2134qa.m11098G(i15 << 3);
                        iM11098G11 = AbstractC2134qa.m11098G(iM10547C);
                        iM11098G9 = iM11098G10 + iM11098G11 + iM10547C;
                        iM11098G16 += iM11098G9;
                    }
                    break;
                case 49:
                    List list13 = (List) unsafe.getObject(obj, j10);
                    InterfaceC1895dd interfaceC1895ddM11314C2 = c2226vc.m11314C(i11);
                    AbstractC2119pd abstractC2119pd13 = C1933fd.f8449a;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        iM11103g = 0;
                    } else {
                        iM11103g = 0;
                        for (int i26 = 0; i26 < size6; i26++) {
                            iM11103g += AbstractC2134qa.m11103g(i15, (InterfaceC2172sc) list13.get(i26), interfaceC1895ddM11314C2);
                        }
                    }
                    iM11098G16 += iM11103g;
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    C2064mc c2064mc = (C2064mc) unsafe.getObject(obj, j10);
                    C2045lc c2045lc = (C2045lc) c2226vc.m11315D(i11);
                    if (c2064mc.isEmpty()) {
                        iM10569t = 0;
                    } else {
                        iM10569t = 0;
                        for (Map.Entry entry2 : c2064mc.entrySet()) {
                            iM10569t += c2045lc.m10910d(i15, entry2.getKey(), entry2.getValue());
                        }
                    }
                    iM11098G16 += iM10569t;
                    break;
                case 51:
                    if (c2226vc.m11327r(obj, i15, i11)) {
                        iM11098G12 = AbstractC2134qa.m11098G(i15 << 3);
                        iM10549E = iM11098G12 + 8;
                        iM11098G16 += iM10549E;
                    }
                    break;
                case 52:
                    if (c2226vc.m11327r(obj, i15, i11)) {
                        iM11098G13 = AbstractC2134qa.m11098G(i15 << 3);
                        iM10549E = iM11098G13 + 4;
                        iM11098G16 += iM10549E;
                    }
                    break;
                case 53:
                    if (c2226vc.m11327r(obj, i15, i11)) {
                        long jM11305l = m11305l(obj, j10);
                        iM10570u = AbstractC2134qa.m11098G(i15 << 3);
                        iM11099a2 = AbstractC2134qa.m11099a(jM11305l);
                        iM10549E = iM10570u + iM11099a2;
                        iM11098G16 += iM10549E;
                    }
                    break;
                case 54:
                    if (c2226vc.m11327r(obj, i15, i11)) {
                        long jM11305l2 = m11305l(obj, j10);
                        iM10570u = AbstractC2134qa.m11098G(i15 << 3);
                        iM11099a2 = AbstractC2134qa.m11099a(jM11305l2);
                        iM10549E = iM10570u + iM11099a2;
                        iM11098G16 += iM10549E;
                    }
                    break;
                case 55:
                    if (c2226vc.m11327r(obj, i15, i11)) {
                        long jM11304k = m11304k(obj, j10);
                        iM10570u = AbstractC2134qa.m11098G(i15 << 3);
                        iM11099a2 = AbstractC2134qa.m11099a(jM11304k);
                        iM10549E = iM10570u + iM11099a2;
                        iM11098G16 += iM10549E;
                    }
                    break;
                case 56:
                    if (c2226vc.m11327r(obj, i15, i11)) {
                        iM11098G12 = AbstractC2134qa.m11098G(i15 << 3);
                        iM10549E = iM11098G12 + 8;
                        iM11098G16 += iM10549E;
                    }
                    break;
                case 57:
                    if (c2226vc.m11327r(obj, i15, i11)) {
                        iM11098G13 = AbstractC2134qa.m11098G(i15 << 3);
                        iM10549E = iM11098G13 + 4;
                        iM11098G16 += iM10549E;
                    }
                    break;
                case 58:
                    if (c2226vc.m11327r(obj, i15, i11)) {
                        iM10549E = AbstractC2134qa.m11098G(i15 << 3) + 1;
                        iM11098G16 += iM10549E;
                    }
                    break;
                case 59:
                    if (c2226vc.m11327r(obj, i15, i11)) {
                        int i27 = i15 << 3;
                        Object object2 = unsafe.getObject(obj, j10);
                        if (object2 instanceof AbstractC2043la) {
                            iM11098G14 = AbstractC2134qa.m11098G(i27);
                            iMo10609d2 = ((AbstractC2043la) object2).mo10609d();
                            iM11098G15 = AbstractC2134qa.m11098G(iMo10609d2);
                            iM10549E = iM11098G14 + iM11098G15 + iMo10609d2;
                            iM11098G16 += iM10549E;
                        } else {
                            iM10570u = AbstractC2134qa.m11098G(i27);
                            iM11099a2 = AbstractC2134qa.m11100b((String) object2);
                            iM10549E = iM10570u + iM11099a2;
                            iM11098G16 += iM10549E;
                        }
                    }
                    break;
                case 60:
                    if (c2226vc.m11327r(obj, i15, i11)) {
                        iM10549E = C1933fd.m10549E(i15, unsafe.getObject(obj, j10), c2226vc.m11314C(i11));
                        iM11098G16 += iM10549E;
                    }
                    break;
                case 61:
                    if (c2226vc.m11327r(obj, i15, i11)) {
                        AbstractC2043la abstractC2043la2 = (AbstractC2043la) unsafe.getObject(obj, j10);
                        iM11098G14 = AbstractC2134qa.m11098G(i15 << 3);
                        iMo10609d2 = abstractC2043la2.mo10609d();
                        iM11098G15 = AbstractC2134qa.m11098G(iMo10609d2);
                        iM10549E = iM11098G14 + iM11098G15 + iMo10609d2;
                        iM11098G16 += iM10549E;
                    }
                    break;
                case 62:
                    if (c2226vc.m11327r(obj, i15, i11)) {
                        int iM11304k = m11304k(obj, j10);
                        iM10570u = AbstractC2134qa.m11098G(i15 << 3);
                        iM11099a2 = AbstractC2134qa.m11098G(iM11304k);
                        iM10549E = iM10570u + iM11099a2;
                        iM11098G16 += iM10549E;
                    }
                    break;
                case 63:
                    if (c2226vc.m11327r(obj, i15, i11)) {
                        long jM11304k2 = m11304k(obj, j10);
                        iM10570u = AbstractC2134qa.m11098G(i15 << 3);
                        iM11099a2 = AbstractC2134qa.m11099a(jM11304k2);
                        iM10549E = iM10570u + iM11099a2;
                        iM11098G16 += iM10549E;
                    }
                    break;
                case Barcode.FORMAT_EAN_8 /* 64 */:
                    if (c2226vc.m11327r(obj, i15, i11)) {
                        iM11098G13 = AbstractC2134qa.m11098G(i15 << 3);
                        iM10549E = iM11098G13 + 4;
                        iM11098G16 += iM10549E;
                    }
                    break;
                case 65:
                    if (c2226vc.m11327r(obj, i15, i11)) {
                        iM11098G12 = AbstractC2134qa.m11098G(i15 << 3);
                        iM10549E = iM11098G12 + 8;
                        iM11098G16 += iM10549E;
                    }
                    break;
                case 66:
                    if (c2226vc.m11327r(obj, i15, i11)) {
                        int iM11304k2 = m11304k(obj, j10);
                        iM10570u = AbstractC2134qa.m11098G(i15 << 3);
                        iM11099a2 = AbstractC2134qa.m11098G((iM11304k2 >> 31) ^ (iM11304k2 + iM11304k2));
                        iM10549E = iM10570u + iM11099a2;
                        iM11098G16 += iM10549E;
                    }
                    break;
                case 67:
                    if (c2226vc.m11327r(obj, i15, i11)) {
                        long jM11305l3 = m11305l(obj, j10);
                        iM10570u = AbstractC2134qa.m11098G(i15 << 3);
                        iM11099a2 = AbstractC2134qa.m11099a((jM11305l3 >> 63) ^ (jM11305l3 + jM11305l3));
                        iM10549E = iM10570u + iM11099a2;
                        iM11098G16 += iM10549E;
                    }
                    break;
                case 68:
                    if (c2226vc.m11327r(obj, i15, i11)) {
                        iM10549E = AbstractC2134qa.m11103g(i15, (InterfaceC2172sc) unsafe.getObject(obj, j10), c2226vc.m11314C(i11));
                        iM11098G16 += iM10549E;
                    }
                    break;
            }
            i11 += 3;
        }
    }
}
