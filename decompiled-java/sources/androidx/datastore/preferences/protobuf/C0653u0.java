package androidx.datastore.preferences.protobuf;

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

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0653u0<T> implements InterfaceC0612g1<T> {

    /* JADX INFO: renamed from: r */
    public static final int[] f2798r = new int[0];

    /* JADX INFO: renamed from: s */
    public static final Unsafe f2799s = C0642q1.m3199A();

    /* JADX INFO: renamed from: a */
    public final int[] f2800a;

    /* JADX INFO: renamed from: b */
    public final Object[] f2801b;

    /* JADX INFO: renamed from: c */
    public final int f2802c;

    /* JADX INFO: renamed from: d */
    public final int f2803d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC0644r0 f2804e;

    /* JADX INFO: renamed from: f */
    public final boolean f2805f;

    /* JADX INFO: renamed from: g */
    public final boolean f2806g;

    /* JADX INFO: renamed from: h */
    public final EnumC0597b1 f2807h;

    /* JADX INFO: renamed from: i */
    public final boolean f2808i;

    /* JADX INFO: renamed from: j */
    public final int[] f2809j;

    /* JADX INFO: renamed from: k */
    public final int f2810k;

    /* JADX INFO: renamed from: l */
    public final int f2811l;

    /* JADX INFO: renamed from: m */
    public final InterfaceC0657w0 f2812m;

    /* JADX INFO: renamed from: n */
    public final InterfaceC0608f0 f2813n;

    /* JADX INFO: renamed from: o */
    public final AbstractC0633n1<?, ?> f2814o;

    /* JADX INFO: renamed from: p */
    public final AbstractC0637p<?> f2815p;

    /* JADX INFO: renamed from: q */
    public final InterfaceC0629m0 f2816q;

    public C0653u0(int[] iArr, Object[] objArr, int i10, int i11, InterfaceC0644r0 interfaceC0644r0, EnumC0597b1 enumC0597b1, boolean z10, int[] iArr2, int i12, int i13, InterfaceC0657w0 interfaceC0657w0, InterfaceC0608f0 interfaceC0608f0, AbstractC0633n1<?, ?> abstractC0633n1, AbstractC0637p<?> abstractC0637p, InterfaceC0629m0 interfaceC0629m0) {
        this.f2800a = iArr;
        this.f2801b = objArr;
        this.f2802c = i10;
        this.f2803d = i11;
        this.f2806g = interfaceC0644r0 instanceof AbstractC0658x;
        this.f2807h = enumC0597b1;
        this.f2805f = abstractC0637p != null && abstractC0637p.mo3177e(interfaceC0644r0);
        this.f2808i = z10;
        this.f2809j = iArr2;
        this.f2810k = i12;
        this.f2811l = i13;
        this.f2812m = interfaceC0657w0;
        this.f2813n = interfaceC0608f0;
        this.f2814o = abstractC0633n1;
        this.f2815p = abstractC0637p;
        this.f2804e = interfaceC0644r0;
        this.f2816q = interfaceC0629m0;
    }

    /* JADX INFO: renamed from: C */
    public static boolean m3342C(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC0658x) {
            return ((AbstractC0658x) obj).m3424I();
        }
        return true;
    }

    /* JADX INFO: renamed from: F */
    public static boolean m3343F(int i10) {
        return (i10 & 268435456) != 0;
    }

    /* JADX INFO: renamed from: G */
    public static <T> long m3344G(T t8, long j10) {
        return C0642q1.m3239x(t8, j10);
    }

    /* JADX INFO: renamed from: O */
    public static <T> C0653u0<T> m3345O(Class<T> cls, InterfaceC0638p0 interfaceC0638p0, InterfaceC0657w0 interfaceC0657w0, InterfaceC0608f0 interfaceC0608f0, AbstractC0633n1<?, ?> abstractC0633n1, AbstractC0637p<?> abstractC0637p, InterfaceC0629m0 interfaceC0629m0) {
        return interfaceC0638p0 instanceof C0606e1 ? m3347Q((C0606e1) interfaceC0638p0, interfaceC0657w0, interfaceC0608f0, abstractC0633n1, abstractC0637p, interfaceC0629m0) : m3346P((C0624k1) interfaceC0638p0, interfaceC0657w0, interfaceC0608f0, abstractC0633n1, abstractC0637p, interfaceC0629m0);
    }

    /* JADX INFO: renamed from: P */
    public static <T> C0653u0<T> m3346P(C0624k1 c0624k1, InterfaceC0657w0 interfaceC0657w0, InterfaceC0608f0 interfaceC0608f0, AbstractC0633n1<?, ?> abstractC0633n1, AbstractC0637p<?> abstractC0637p, InterfaceC0629m0 interfaceC0629m0) {
        C0646s[] c0646sArrM3098e = c0624k1.m3098e();
        if (c0646sArrM3098e.length != 0) {
            C0646s c0646s = c0646sArrM3098e[0];
            throw null;
        }
        int length = c0646sArrM3098e.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        if (c0646sArrM3098e.length > 0) {
            C0646s c0646s2 = c0646sArrM3098e[0];
            throw null;
        }
        int[] iArrM3097d = c0624k1.m3097d();
        if (iArrM3097d == null) {
            iArrM3097d = f2798r;
        }
        if (c0646sArrM3098e.length > 0) {
            C0646s c0646s3 = c0646sArrM3098e[0];
            throw null;
        }
        int[] iArr2 = f2798r;
        int[] iArr3 = f2798r;
        int[] iArr4 = new int[iArrM3097d.length + iArr2.length + iArr3.length];
        System.arraycopy(iArrM3097d, 0, iArr4, 0, iArrM3097d.length);
        System.arraycopy(iArr2, 0, iArr4, iArrM3097d.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, iArrM3097d.length + iArr2.length, iArr3.length);
        return new C0653u0<>(iArr, objArr, 0, 0, c0624k1.mo2627b(), c0624k1.mo2628c(), true, iArr4, iArrM3097d.length, iArrM3097d.length + iArr2.length, interfaceC0657w0, interfaceC0608f0, abstractC0633n1, abstractC0637p, interfaceC0629m0);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0251  */
    /* JADX WARN: Code duplicated, block: B:122:0x0254  */
    /* JADX WARN: Code duplicated, block: B:125:0x026b  */
    /* JADX WARN: Code duplicated, block: B:126:0x026e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0326  */
    /* JADX WARN: Code duplicated, block: B:180:0x0375  */
    /* JADX WARN: Code duplicated, block: B:183:0x0383  */
    /* JADX INFO: renamed from: Q */
    public static <T> C0653u0<T> m3347Q(C0606e1 c0606e1, InterfaceC0657w0 interfaceC0657w0, InterfaceC0608f0 interfaceC0608f0, AbstractC0633n1<?, ?> abstractC0633n1, AbstractC0637p<?> abstractC0637p, InterfaceC0629m0 interfaceC0629m0) {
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
        Field fieldM3354e0;
        char cCharAt9;
        int i32;
        int i33;
        int i34;
        Object obj;
        Field fieldM3354e1;
        int i35;
        Object obj2;
        Field fieldM3354e2;
        int i36;
        char cCharAt10;
        int i37;
        char cCharAt11;
        int i38;
        char cCharAt12;
        int i39;
        char cCharAt13;
        String strM2630e = c0606e1.m2630e();
        int length = strM2630e.length();
        char c10 = 55296;
        if (strM2630e.charAt(0) >= 55296) {
            int i40 = 1;
            while (true) {
                i10 = i40 + 1;
                if (strM2630e.charAt(i40) < 55296) {
                    break;
                }
                i40 = i10;
            }
        } else {
            i10 = 1;
        }
        int i41 = i10 + 1;
        int iCharAt2 = strM2630e.charAt(i10);
        if (iCharAt2 >= 55296) {
            int i42 = iCharAt2 & 8191;
            int i43 = 13;
            while (true) {
                i39 = i41 + 1;
                cCharAt13 = strM2630e.charAt(i41);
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
            iArr = f2798r;
            i14 = 0;
        } else {
            int i44 = i41 + 1;
            int iCharAt3 = strM2630e.charAt(i41);
            if (iCharAt3 >= 55296) {
                int i45 = iCharAt3 & 8191;
                int i46 = 13;
                while (true) {
                    i24 = i44 + 1;
                    cCharAt8 = strM2630e.charAt(i44);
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
            int iCharAt4 = strM2630e.charAt(i44);
            if (iCharAt4 >= 55296) {
                int i48 = iCharAt4 & 8191;
                int i49 = 13;
                while (true) {
                    i23 = i47 + 1;
                    cCharAt7 = strM2630e.charAt(i47);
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
            int iCharAt5 = strM2630e.charAt(i47);
            if (iCharAt5 >= 55296) {
                int i51 = iCharAt5 & 8191;
                int i52 = 13;
                while (true) {
                    i22 = i50 + 1;
                    cCharAt6 = strM2630e.charAt(i50);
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
            int iCharAt6 = strM2630e.charAt(i50);
            if (iCharAt6 >= 55296) {
                int i54 = iCharAt6 & 8191;
                int i55 = 13;
                while (true) {
                    i21 = i53 + 1;
                    cCharAt5 = strM2630e.charAt(i53);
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
            iCharAt = strM2630e.charAt(i53);
            if (iCharAt >= 55296) {
                int i57 = iCharAt & 8191;
                int i58 = 13;
                while (true) {
                    i20 = i56 + 1;
                    cCharAt4 = strM2630e.charAt(i56);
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
            int iCharAt7 = strM2630e.charAt(i56);
            if (iCharAt7 >= 55296) {
                int i60 = iCharAt7 & 8191;
                int i61 = 13;
                while (true) {
                    i19 = i59 + 1;
                    cCharAt3 = strM2630e.charAt(i59);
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
            int iCharAt8 = strM2630e.charAt(i59);
            if (iCharAt8 >= 55296) {
                int i63 = iCharAt8 & 8191;
                int i64 = 13;
                while (true) {
                    i18 = i62 + 1;
                    cCharAt2 = strM2630e.charAt(i62);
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
            int iCharAt9 = strM2630e.charAt(i62);
            if (iCharAt9 >= 55296) {
                int i66 = iCharAt9 & 8191;
                int i67 = 13;
                while (true) {
                    i17 = i65 + 1;
                    cCharAt = strM2630e.charAt(i65);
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
        Unsafe unsafe = f2799s;
        Object[] objArrM2629d = c0606e1.m2629d();
        Class<?> cls = c0606e1.mo2627b().getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[iCharAt * 2];
        int i69 = i15 + i13;
        int i70 = i69;
        int i71 = i15;
        int i72 = 0;
        int i73 = 0;
        while (i41 < length) {
            int i74 = i41 + 1;
            int iCharAt10 = strM2630e.charAt(i41);
            if (iCharAt10 >= c10) {
                int i75 = iCharAt10 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i38 = i76 + 1;
                    cCharAt12 = strM2630e.charAt(i76);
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
            int iCharAt11 = strM2630e.charAt(i25);
            if (iCharAt11 >= c10) {
                int i79 = iCharAt11 & 8191;
                int i80 = i78;
                int i81 = 13;
                while (true) {
                    i37 = i80 + 1;
                    cCharAt11 = strM2630e.charAt(i80);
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
                int iCharAt12 = strM2630e.charAt(i26);
                char c11 = 55296;
                if (iCharAt12 >= 55296) {
                    int i85 = iCharAt12 & 8191;
                    int i86 = 13;
                    while (true) {
                        i36 = i84 + 1;
                        cCharAt10 = strM2630e.charAt(i84);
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
                    objArr[((i73 / 3) * 2) + 1] = objArrM2629d[i11];
                } else {
                    if (i87 == 12 && (c0606e1.mo2628c().equals(EnumC0597b1.PROTO2) || (iCharAt11 & Barcode.FORMAT_PDF417) != 0)) {
                        i33 = i11 + 1;
                        objArr[((i73 / 3) * 2) + 1] = objArrM2629d[i11];
                    }
                    i34 = iCharAt12 * 2;
                    obj = objArrM2629d[i34];
                    if (obj instanceof Field) {
                        fieldM3354e1 = (Field) obj;
                    } else {
                        fieldM3354e1 = m3354e0(cls, (String) obj);
                        objArrM2629d[i34] = fieldM3354e1;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM3354e1);
                    i35 = i34 + 1;
                    obj2 = objArrM2629d[i35];
                    if (obj2 instanceof Field) {
                        fieldM3354e2 = (Field) obj2;
                    } else {
                        fieldM3354e2 = m3354e0(cls, (String) obj2);
                        objArrM2629d[i35] = fieldM3354e2;
                    }
                    strM2630e = strM2630e;
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM3354e2);
                    i31 = iObjectFieldOffset4;
                    i30 = 0;
                    i27 = iCharAt10;
                    i41 = i88;
                }
                i11 = i33;
                i34 = iCharAt12 * 2;
                obj = objArrM2629d[i34];
                if (obj instanceof Field) {
                    fieldM3354e1 = (Field) obj;
                } else {
                    fieldM3354e1 = m3354e0(cls, (String) obj);
                    objArrM2629d[i34] = fieldM3354e1;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldM3354e1);
                i35 = i34 + 1;
                obj2 = objArrM2629d[i35];
                if (obj2 instanceof Field) {
                    fieldM3354e2 = (Field) obj2;
                } else {
                    fieldM3354e2 = m3354e0(cls, (String) obj2);
                    objArrM2629d[i35] = fieldM3354e2;
                }
                strM2630e = strM2630e;
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM3354e2);
                i31 = iObjectFieldOffset5;
                i30 = 0;
                i27 = iCharAt10;
                i41 = i88;
            } else {
                int i89 = i11 + 1;
                Field fieldM3354e3 = m3354e0(cls, (String) objArrM2629d[i11]);
                if (i82 == 9 || i82 == 17) {
                    i27 = iCharAt10;
                    objArr[((i73 / 3) * 2) + 1] = fieldM3354e3.getType();
                } else {
                    if (i82 == 27 || i82 == 49) {
                        i27 = iCharAt10;
                        i32 = i11 + 2;
                        objArr[((i73 / 3) * 2) + 1] = objArrM2629d[i89];
                    } else if (i82 == 12 || i82 == 30 || i82 == 44) {
                        i27 = iCharAt10;
                        if (c0606e1.mo2628c() == EnumC0597b1.PROTO2 || (iCharAt11 & Barcode.FORMAT_PDF417) != 0) {
                            i32 = i11 + 2;
                            objArr[((i73 / 3) * 2) + 1] = objArrM2629d[i89];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM3354e3);
                        if ((iCharAt11 & Barcode.FORMAT_AZTEC) != 0 || i82 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i29 = i26;
                            i30 = 0;
                        } else {
                            int i90 = i26 + 1;
                            int iCharAt13 = strM2630e.charAt(i26);
                            if (iCharAt13 >= 55296) {
                                int i91 = iCharAt13 & 8191;
                                int i92 = 13;
                                while (true) {
                                    i29 = i90 + 1;
                                    cCharAt9 = strM2630e.charAt(i90);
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
                            Object obj3 = objArrM2629d[i93];
                            if (obj3 instanceof Field) {
                                fieldM3354e0 = (Field) obj3;
                            } else {
                                fieldM3354e0 = m3354e0(cls, (String) obj3);
                                objArrM2629d[i93] = fieldM3354e0;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM3354e0);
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
                            objArr[i96] = objArrM2629d[i89];
                            if ((iCharAt11 & Barcode.FORMAT_PDF417) != 0) {
                                i28 = i11 + 3;
                                objArr[i96 + 1] = objArrM2629d[i97];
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
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM3354e3);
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
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM3354e3);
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
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM3354e3);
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
            strM2630e = strM2630e;
            c10 = 55296;
        }
        return new C0653u0<>(iArr3, objArr, i12, i16, c0606e1.mo2627b(), c0606e1.mo2628c(), false, iArr, i15, i69, interfaceC0657w0, interfaceC0608f0, abstractC0633n1, abstractC0637p, interfaceC0629m0);
    }

    /* JADX INFO: renamed from: S */
    public static long m3348S(int i10) {
        return i10 & 1048575;
    }

    /* JADX INFO: renamed from: T */
    public static <T> boolean m3349T(T t8, long j10) {
        return ((Boolean) C0642q1.m3241z(t8, j10)).booleanValue();
    }

    /* JADX INFO: renamed from: U */
    public static <T> double m3350U(T t8, long j10) {
        return ((Double) C0642q1.m3241z(t8, j10)).doubleValue();
    }

    /* JADX INFO: renamed from: V */
    public static <T> float m3351V(T t8, long j10) {
        return ((Float) C0642q1.m3241z(t8, j10)).floatValue();
    }

    /* JADX INFO: renamed from: W */
    public static <T> int m3352W(T t8, long j10) {
        return ((Integer) C0642q1.m3241z(t8, j10)).intValue();
    }

    /* JADX INFO: renamed from: X */
    public static <T> long m3353X(T t8, long j10) {
        return ((Long) C0642q1.m3241z(t8, j10)).longValue();
    }

    /* JADX INFO: renamed from: e0 */
    public static Field m3354e0(Class<?> cls, String str) {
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

    /* JADX INFO: renamed from: k */
    public static <T> boolean m3355k(T t8, long j10) {
        return C0642q1.m3231p(t8, j10);
    }

    /* JADX INFO: renamed from: k0 */
    public static int m3356k0(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    /* JADX INFO: renamed from: l */
    public static void m3357l(Object obj) {
        if (m3342C(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    /* JADX INFO: renamed from: m */
    public static <T> double m3358m(T t8, long j10) {
        return C0642q1.m3236u(t8, j10);
    }

    /* JADX INFO: renamed from: q */
    public static <T> float m3359q(T t8, long j10) {
        return C0642q1.m3237v(t8, j10);
    }

    /* JADX INFO: renamed from: v */
    public static <T> int m3360v(T t8, long j10) {
        return C0642q1.m3238w(t8, j10);
    }

    /* JADX INFO: renamed from: w */
    public static boolean m3361w(int i10) {
        return (i10 & 536870912) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: z */
    public static boolean m3362z(Object obj, int i10, InterfaceC0612g1 interfaceC0612g1) {
        return interfaceC0612g1.mo2709c(C0642q1.m3241z(obj, m3348S(i10)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: A */
    public final <N> boolean m3363A(Object obj, int i10, int i11) {
        List list = (List) C0642q1.m3241z(obj, m3348S(i10));
        if (list.isEmpty()) {
            return true;
        }
        InterfaceC0612g1 interfaceC0612g1M3398t = m3398t(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (!interfaceC0612g1M3398t.mo2709c(list.get(i12))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [androidx.datastore.preferences.protobuf.g1] */
    /* JADX INFO: renamed from: B */
    public final boolean m3364B(T t8, int i10, int i11) {
        Map<?, ?> mapMo3120e = this.f2816q.mo3120e(C0642q1.m3241z(t8, m3348S(i10)));
        if (mapMo3120e.isEmpty()) {
            return true;
        }
        if (this.f2816q.mo3117b(m3397s(i11)).f2631c.m3300a() != C0648s1.c.MESSAGE) {
            return true;
        }
        ?? M2605c = 0;
        for (Object obj : mapMo3120e.values()) {
            M2605c = M2605c;
            if (M2605c == 0) {
                M2605c = C0600c1.m2603a().m2605c(obj.getClass());
            }
            if (!M2605c.mo2709c(obj)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m3365D(T t8, T t10, int i10) {
        long jM3376Z = m3376Z(i10) & 1048575;
        return C0642q1.m3238w(t8, jM3376Z) == C0642q1.m3238w(t10, jM3376Z);
    }

    /* JADX INFO: renamed from: E */
    public final boolean m3366E(T t8, int i10, int i11) {
        return C0642q1.m3238w(t8, (long) (m3376Z(i11) & 1048575)) == i10;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 20401. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: H */
    public final <UT, UB, ET extends androidx.datastore.preferences.protobuf.C0649t.b<ET>> void m3367H(androidx.datastore.preferences.protobuf.AbstractC0633n1<UT, UB> r18, androidx.datastore.preferences.protobuf.AbstractC0637p<ET> r19, T r20, androidx.datastore.preferences.protobuf.InterfaceC0609f1 r21, androidx.datastore.preferences.protobuf.C0634o r22) {
        /*
            Method dump skipped, instruction units count: 2040
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C0653u0.m3367H(androidx.datastore.preferences.protobuf.n1, androidx.datastore.preferences.protobuf.p, java.lang.Object, androidx.datastore.preferences.protobuf.f1, androidx.datastore.preferences.protobuf.o):void");
    }

    /* JADX INFO: renamed from: I */
    public final <K, V> void m3368I(Object obj, int i10, Object obj2, C0634o c0634o, InterfaceC0609f1 interfaceC0609f1) {
        long jM3348S = m3348S(m3387l0(i10));
        Object objM3241z = C0642q1.m3241z(obj, jM3348S);
        if (objM3241z == null) {
            objM3241z = this.f2816q.mo3119d(obj2);
            C0642q1.m3213O(obj, jM3348S, objM3241z);
        } else if (this.f2816q.mo3123h(objM3241z)) {
            Object objMo3119d = this.f2816q.mo3119d(obj2);
            this.f2816q.mo3116a(objMo3119d, objM3241z);
            C0642q1.m3213O(obj, jM3348S, objMo3119d);
            objM3241z = objMo3119d;
        }
        interfaceC0609f1.mo2648N(this.f2816q.mo3118c(objM3241z), this.f2816q.mo3117b(obj2), c0634o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: J */
    public final void m3369J(T t8, T t10, int i10) {
        if (m3400x(t10, i10)) {
            long jM3348S = m3348S(m3387l0(i10));
            Unsafe unsafe = f2799s;
            Object object = unsafe.getObject(t10, jM3348S);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + m3374R(i10) + " is present but null: " + t10);
            }
            InterfaceC0612g1 interfaceC0612g1M3398t = m3398t(i10);
            if (!m3400x(t8, i10)) {
                if (m3342C(object)) {
                    Object objMo2711e = interfaceC0612g1M3398t.mo2711e();
                    interfaceC0612g1M3398t.mo2707a(objMo2711e, object);
                    unsafe.putObject(t8, jM3348S, objMo2711e);
                } else {
                    unsafe.putObject(t8, jM3348S, object);
                }
                m3381f0(t8, i10);
                return;
            }
            Object object2 = unsafe.getObject(t8, jM3348S);
            if (!m3342C(object2)) {
                Object objMo2711e2 = interfaceC0612g1M3398t.mo2711e();
                interfaceC0612g1M3398t.mo2707a(objMo2711e2, object2);
                unsafe.putObject(t8, jM3348S, objMo2711e2);
                object2 = objMo2711e2;
            }
            interfaceC0612g1M3398t.mo2707a(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: K */
    public final void m3370K(T t8, T t10, int i10) {
        int iM3374R = m3374R(i10);
        if (m3366E(t10, iM3374R, i10)) {
            long jM3348S = m3348S(m3387l0(i10));
            Unsafe unsafe = f2799s;
            Object object = unsafe.getObject(t10, jM3348S);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + m3374R(i10) + " is present but null: " + t10);
            }
            InterfaceC0612g1 interfaceC0612g1M3398t = m3398t(i10);
            if (!m3366E(t8, iM3374R, i10)) {
                if (m3342C(object)) {
                    Object objMo2711e = interfaceC0612g1M3398t.mo2711e();
                    interfaceC0612g1M3398t.mo2707a(objMo2711e, object);
                    unsafe.putObject(t8, jM3348S, objMo2711e);
                } else {
                    unsafe.putObject(t8, jM3348S, object);
                }
                m3382g0(t8, iM3374R, i10);
                return;
            }
            Object object2 = unsafe.getObject(t8, jM3348S);
            if (!m3342C(object2)) {
                Object objMo2711e2 = interfaceC0612g1M3398t.mo2711e();
                interfaceC0612g1M3398t.mo2707a(objMo2711e2, object2);
                unsafe.putObject(t8, jM3348S, objMo2711e2);
                object2 = objMo2711e2;
            }
            interfaceC0612g1M3398t.mo2707a(object2, object);
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m3371L(T t8, T t10, int i10) {
        int iM3387l0 = m3387l0(i10);
        long jM3348S = m3348S(iM3387l0);
        int iM3374R = m3374R(i10);
        switch (m3356k0(iM3387l0)) {
            case 0:
                if (m3400x(t10, i10)) {
                    C0642q1.m3209K(t8, jM3348S, C0642q1.m3236u(t10, jM3348S));
                    m3381f0(t8, i10);
                }
                break;
            case 1:
                if (m3400x(t10, i10)) {
                    C0642q1.m3210L(t8, jM3348S, C0642q1.m3237v(t10, jM3348S));
                    m3381f0(t8, i10);
                }
                break;
            case 2:
                if (m3400x(t10, i10)) {
                    C0642q1.m3212N(t8, jM3348S, C0642q1.m3239x(t10, jM3348S));
                    m3381f0(t8, i10);
                }
                break;
            case 3:
                if (m3400x(t10, i10)) {
                    C0642q1.m3212N(t8, jM3348S, C0642q1.m3239x(t10, jM3348S));
                    m3381f0(t8, i10);
                }
                break;
            case 4:
                if (m3400x(t10, i10)) {
                    C0642q1.m3211M(t8, jM3348S, C0642q1.m3238w(t10, jM3348S));
                    m3381f0(t8, i10);
                }
                break;
            case 5:
                if (m3400x(t10, i10)) {
                    C0642q1.m3212N(t8, jM3348S, C0642q1.m3239x(t10, jM3348S));
                    m3381f0(t8, i10);
                }
                break;
            case 6:
                if (m3400x(t10, i10)) {
                    C0642q1.m3211M(t8, jM3348S, C0642q1.m3238w(t10, jM3348S));
                    m3381f0(t8, i10);
                }
                break;
            case 7:
                if (m3400x(t10, i10)) {
                    C0642q1.m3203E(t8, jM3348S, C0642q1.m3231p(t10, jM3348S));
                    m3381f0(t8, i10);
                }
                break;
            case 8:
                if (m3400x(t10, i10)) {
                    C0642q1.m3213O(t8, jM3348S, C0642q1.m3241z(t10, jM3348S));
                    m3381f0(t8, i10);
                }
                break;
            case 9:
                m3369J(t8, t10, i10);
                break;
            case 10:
                if (m3400x(t10, i10)) {
                    C0642q1.m3213O(t8, jM3348S, C0642q1.m3241z(t10, jM3348S));
                    m3381f0(t8, i10);
                }
                break;
            case 11:
                if (m3400x(t10, i10)) {
                    C0642q1.m3211M(t8, jM3348S, C0642q1.m3238w(t10, jM3348S));
                    m3381f0(t8, i10);
                }
                break;
            case 12:
                if (m3400x(t10, i10)) {
                    C0642q1.m3211M(t8, jM3348S, C0642q1.m3238w(t10, jM3348S));
                    m3381f0(t8, i10);
                }
                break;
            case 13:
                if (m3400x(t10, i10)) {
                    C0642q1.m3211M(t8, jM3348S, C0642q1.m3238w(t10, jM3348S));
                    m3381f0(t8, i10);
                }
                break;
            case 14:
                if (m3400x(t10, i10)) {
                    C0642q1.m3212N(t8, jM3348S, C0642q1.m3239x(t10, jM3348S));
                    m3381f0(t8, i10);
                }
                break;
            case 15:
                if (m3400x(t10, i10)) {
                    C0642q1.m3211M(t8, jM3348S, C0642q1.m3238w(t10, jM3348S));
                    m3381f0(t8, i10);
                }
                break;
            case 16:
                if (m3400x(t10, i10)) {
                    C0642q1.m3212N(t8, jM3348S, C0642q1.m3239x(t10, jM3348S));
                    m3381f0(t8, i10);
                }
                break;
            case 17:
                m3369J(t8, t10, i10);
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
                this.f2813n.mo2633b(t8, t10, jM3348S);
                break;
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                C0618i1.m2814F(this.f2816q, t8, t10, jM3348S);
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
                if (m3366E(t10, iM3374R, i10)) {
                    C0642q1.m3213O(t8, jM3348S, C0642q1.m3241z(t10, jM3348S));
                    m3382g0(t8, iM3374R, i10);
                }
                break;
            case 60:
                m3370K(t8, t10, i10);
                break;
            case 61:
            case 62:
            case 63:
            case Barcode.FORMAT_EAN_8 /* 64 */:
            case 65:
            case 66:
            case 67:
                if (m3366E(t10, iM3374R, i10)) {
                    C0642q1.m3213O(t8, jM3348S, C0642q1.m3241z(t10, jM3348S));
                    m3382g0(t8, iM3374R, i10);
                }
                break;
            case 68:
                m3370K(t8, t10, i10);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: M */
    public final Object m3372M(T t8, int i10) {
        InterfaceC0612g1 interfaceC0612g1M3398t = m3398t(i10);
        long jM3348S = m3348S(m3387l0(i10));
        if (!m3400x(t8, i10)) {
            return interfaceC0612g1M3398t.mo2711e();
        }
        Object object = f2799s.getObject(t8, jM3348S);
        if (m3342C(object)) {
            return object;
        }
        Object objMo2711e = interfaceC0612g1M3398t.mo2711e();
        if (object != null) {
            interfaceC0612g1M3398t.mo2707a(objMo2711e, object);
        }
        return objMo2711e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: N */
    public final Object m3373N(T t8, int i10, int i11) {
        InterfaceC0612g1 interfaceC0612g1M3398t = m3398t(i11);
        if (!m3366E(t8, i10, i11)) {
            return interfaceC0612g1M3398t.mo2711e();
        }
        Object object = f2799s.getObject(t8, m3348S(m3387l0(i11)));
        if (m3342C(object)) {
            return object;
        }
        Object objMo2711e = interfaceC0612g1M3398t.mo2711e();
        if (object != null) {
            interfaceC0612g1M3398t.mo2707a(objMo2711e, object);
        }
        return objMo2711e;
    }

    /* JADX INFO: renamed from: R */
    public final int m3374R(int i10) {
        return this.f2800a[i10];
    }

    /* JADX INFO: renamed from: Y */
    public final int m3375Y(int i10) {
        if (i10 < this.f2802c || i10 > this.f2803d) {
            return -1;
        }
        return m3383h0(i10, 0);
    }

    /* JADX INFO: renamed from: Z */
    public final int m3376Z(int i10) {
        return this.f2800a[i10 + 2];
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0612g1
    /* JADX INFO: renamed from: a */
    public void mo2707a(T t8, T t10) {
        m3357l(t8);
        t10.getClass();
        for (int i10 = 0; i10 < this.f2800a.length; i10 += 3) {
            m3371L(t8, t10, i10);
        }
        C0618i1.m2815G(this.f2814o, t8, t10);
        if (this.f2805f) {
            C0618i1.m2813E(this.f2815p, t8, t10);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final <E> void m3377a0(Object obj, long j10, InterfaceC0609f1 interfaceC0609f1, InterfaceC0612g1<E> interfaceC0612g1, C0634o c0634o) {
        interfaceC0609f1.mo2650P(this.f2813n.mo2634c(obj, j10), interfaceC0612g1, c0634o);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC0612g1
    /* JADX INFO: renamed from: b */
    public void mo2708b(T t8) {
        if (m3342C(t8)) {
            if (t8 instanceof AbstractC0658x) {
                AbstractC0658x abstractC0658x = (AbstractC0658x) t8;
                abstractC0658x.m3433t();
                abstractC0658x.m3432s();
                abstractC0658x.m3426K();
            }
            int length = this.f2800a.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iM3387l0 = m3387l0(i10);
                long jM3348S = m3348S(iM3387l0);
                int iM3356k0 = m3356k0(iM3387l0);
                if (iM3356k0 != 9) {
                    if (iM3356k0 != 60 && iM3356k0 != 68) {
                        switch (iM3356k0) {
                            case 17:
                                if (m3400x(t8, i10)) {
                                    m3398t(i10).mo2708b(f2799s.getObject(t8, jM3348S));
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
                                this.f2813n.mo2632a(t8, jM3348S);
                                break;
                            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                                Unsafe unsafe = f2799s;
                                Object object = unsafe.getObject(t8, jM3348S);
                                if (object != null) {
                                    unsafe.putObject(t8, jM3348S, this.f2816q.mo3121f(object));
                                }
                                break;
                        }
                    } else if (m3366E(t8, m3374R(i10), i10)) {
                        m3398t(i10).mo2708b(f2799s.getObject(t8, jM3348S));
                    }
                } else if (m3400x(t8, i10)) {
                    m3398t(i10).mo2708b(f2799s.getObject(t8, jM3348S));
                }
            }
            this.f2814o.mo3139j(t8);
            if (this.f2805f) {
                this.f2815p.mo3178f(t8);
            }
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final <E> void m3378b0(Object obj, int i10, InterfaceC0609f1 interfaceC0609f1, InterfaceC0612g1<E> interfaceC0612g1, C0634o c0634o) {
        interfaceC0609f1.mo2645K(this.f2813n.mo2634c(obj, m3348S(i10)), interfaceC0612g1, c0634o);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0094 A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC0612g1
    /* JADX INFO: renamed from: c */
    public final boolean mo2709c(T t8) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i13 < this.f2810k) {
            int i15 = this.f2809j[i13];
            int iM3374R = m3374R(i15);
            int iM3387l0 = m3387l0(i15);
            int i16 = this.f2800a[i15 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i12) {
                if (i17 != 1048575) {
                    i14 = f2799s.getInt(t8, i17);
                }
                i11 = i14;
                i10 = i17;
            } else {
                i10 = i12;
                i11 = i14;
            }
            T t10 = t8;
            if (m3343F(iM3387l0) && !m3401y(t10, i15, i10, i11, i18)) {
                return false;
            }
            int iM3356k0 = m3356k0(iM3387l0);
            if (iM3356k0 == 9 || iM3356k0 == 17) {
                if (m3401y(t10, i15, i10, i11, i18) && !m3362z(t10, iM3387l0, m3398t(i15))) {
                    return false;
                }
            } else if (iM3356k0 == 27) {
                if (!m3363A(t10, iM3387l0, i15)) {
                    return false;
                }
            } else if (iM3356k0 == 60 || iM3356k0 == 68) {
                if (m3366E(t10, iM3374R, i15) && !m3362z(t10, iM3387l0, m3398t(i15))) {
                    return false;
                }
            } else if (iM3356k0 != 49) {
                if (iM3356k0 == 50 && !m3364B(t10, iM3387l0, i15)) {
                    return false;
                }
            } else if (!m3363A(t10, iM3387l0, i15)) {
                return false;
            }
            i13++;
            t8 = t10;
            i12 = i10;
            i14 = i11;
        }
        return !this.f2805f || this.f2815p.mo3175c(t8).m3323p();
    }

    /* JADX INFO: renamed from: c0 */
    public final void m3379c0(Object obj, int i10, InterfaceC0609f1 interfaceC0609f1) {
        if (m3361w(i10)) {
            C0642q1.m3213O(obj, m3348S(i10), interfaceC0609f1.mo2643I());
        } else if (this.f2806g) {
            C0642q1.m3213O(obj, m3348S(i10), interfaceC0609f1.mo2676z());
        } else {
            C0642q1.m3213O(obj, m3348S(i10), interfaceC0609f1.mo2665o());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:247:0x0552 A[PHI: r0 r1
      0x0552: PHI (r0v2 androidx.datastore.preferences.protobuf.u0<T>) = 
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v24 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v30 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
      (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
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
    @Override // androidx.datastore.preferences.protobuf.InterfaceC0612g1
    /* JADX INFO: renamed from: d */
    public int mo2710d(T t8) {
        int i10;
        int iM2901i;
        int iM2909q;
        int iM2916x;
        int iM2847i;
        int iM2885U;
        int iM2887W;
        C0653u0<T> c0653u0 = this;
        T t10 = t8;
        Unsafe unsafe = f2799s;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 1048575;
        while (i12 < c0653u0.f2800a.length) {
            int iM3387l0 = c0653u0.m3387l0(i12);
            int iM3356k0 = m3356k0(iM3387l0);
            int iM3374R = c0653u0.m3374R(i12);
            int i16 = c0653u0.f2800a[i12 + 2];
            int i17 = i16 & i11;
            if (iM3356k0 <= 17) {
                if (i17 != i15) {
                    i13 = i17 == i11 ? 0 : unsafe.getInt(t10, i17);
                    i15 = i17;
                }
                i10 = 1 << (i16 >>> 20);
            } else {
                i10 = 0;
            }
            int i18 = i14;
            long jM3348S = m3348S(iM3387l0);
            if (iM3356k0 < EnumC0652u.f2745O.m3341a() || iM3356k0 > EnumC0652u.f2758b0.m3341a()) {
                i17 = 0;
            }
            switch (iM3356k0) {
                case 0:
                    if (!c0653u0.m3401y(t10, i12, i15, i13, i10)) {
                        i14 = i18;
                    } else {
                        iM2901i = AbstractC0619j.m2901i(iM3374R, 0.0d);
                        i14 = i18 + iM2901i;
                    }
                    break;
                case 1:
                    if (c0653u0.m3401y(t10, i12, i15, i13, i10)) {
                        iM2909q = AbstractC0619j.m2909q(iM3374R, 0.0f);
                        i14 = i18 + iM2909q;
                        c0653u0 = this;
                        t10 = t8;
                    }
                    c0653u0 = this;
                    t10 = t8;
                    i14 = i18;
                    break;
                case 2:
                    if (c0653u0.m3401y(t10, i12, i15, i13, i10)) {
                        iM2916x = AbstractC0619j.m2916x(iM3374R, unsafe.getLong(t10, jM3348S));
                        i14 = i18 + iM2916x;
                        c0653u0 = this;
                    }
                    c0653u0 = this;
                    i14 = i18;
                    break;
                case 3:
                    if (c0653u0.m3401y(t10, i12, i15, i13, i10)) {
                        iM2916x = AbstractC0619j.m2888X(iM3374R, unsafe.getLong(t10, jM3348S));
                        i14 = i18 + iM2916x;
                        c0653u0 = this;
                    }
                    c0653u0 = this;
                    i14 = i18;
                    break;
                case 4:
                    if (c0653u0.m3401y(t10, i12, i15, i13, i10)) {
                        iM2916x = AbstractC0619j.m2914v(iM3374R, unsafe.getInt(t10, jM3348S));
                        i14 = i18 + iM2916x;
                        c0653u0 = this;
                    }
                    c0653u0 = this;
                    i14 = i18;
                    break;
                case 5:
                    if (c0653u0.m3401y(t10, i12, i15, i13, i10)) {
                        iM2909q = AbstractC0619j.m2907o(iM3374R, 0L);
                        i14 = i18 + iM2909q;
                        c0653u0 = this;
                        t10 = t8;
                    }
                    c0653u0 = this;
                    t10 = t8;
                    i14 = i18;
                    break;
                case 6:
                    if (c0653u0.m3401y(t10, i12, i15, i13, i10)) {
                        iM2909q = AbstractC0619j.m2905m(iM3374R, 0);
                        i14 = i18 + iM2909q;
                        c0653u0 = this;
                        t10 = t8;
                    }
                    c0653u0 = this;
                    t10 = t8;
                    i14 = i18;
                    break;
                case 7:
                    if (c0653u0.m3401y(t10, i12, i15, i13, i10)) {
                        iM2909q = AbstractC0619j.m2893d(iM3374R, true);
                        i14 = i18 + iM2909q;
                        c0653u0 = this;
                        t10 = t8;
                    }
                    c0653u0 = this;
                    t10 = t8;
                    i14 = i18;
                    break;
                case 8:
                    if (c0653u0.m3401y(t10, i12, i15, i13, i10)) {
                        Object object = unsafe.getObject(t10, jM3348S);
                        iM2916x = object instanceof AbstractC0610g ? AbstractC0619j.m2898g(iM3374R, (AbstractC0610g) object) : AbstractC0619j.m2883S(iM3374R, (String) object);
                        i14 = i18 + iM2916x;
                        c0653u0 = this;
                    }
                    c0653u0 = this;
                    i14 = i18;
                    break;
                case 9:
                    if (!c0653u0.m3401y(t10, i12, i15, i13, i10)) {
                        i14 = i18;
                    } else {
                        iM2901i = C0618i1.m2853o(iM3374R, unsafe.getObject(t10, jM3348S), c0653u0.m3398t(i12));
                        i14 = i18 + iM2901i;
                    }
                    break;
                case 10:
                    if (c0653u0.m3401y(t10, i12, i15, i13, i10)) {
                        iM2916x = AbstractC0619j.m2898g(iM3374R, (AbstractC0610g) unsafe.getObject(t10, jM3348S));
                        i14 = i18 + iM2916x;
                        c0653u0 = this;
                    }
                    c0653u0 = this;
                    i14 = i18;
                    break;
                case 11:
                    if (c0653u0.m3401y(t10, i12, i15, i13, i10)) {
                        iM2916x = AbstractC0619j.m2886V(iM3374R, unsafe.getInt(t10, jM3348S));
                        i14 = i18 + iM2916x;
                        c0653u0 = this;
                    }
                    c0653u0 = this;
                    i14 = i18;
                    break;
                case 12:
                    if (c0653u0.m3401y(t10, i12, i15, i13, i10)) {
                        iM2916x = AbstractC0619j.m2903k(iM3374R, unsafe.getInt(t10, jM3348S));
                        i14 = i18 + iM2916x;
                        c0653u0 = this;
                    }
                    c0653u0 = this;
                    i14 = i18;
                    break;
                case 13:
                    if (c0653u0.m3401y(t10, i12, i15, i13, i10)) {
                        iM2909q = AbstractC0619j.m2875K(iM3374R, 0);
                        i14 = i18 + iM2909q;
                        c0653u0 = this;
                        t10 = t8;
                    }
                    c0653u0 = this;
                    t10 = t8;
                    i14 = i18;
                    break;
                case 14:
                    if (c0653u0.m3401y(t10, i12, i15, i13, i10)) {
                        iM2909q = AbstractC0619j.m2877M(iM3374R, 0L);
                        i14 = i18 + iM2909q;
                        c0653u0 = this;
                        t10 = t8;
                    }
                    c0653u0 = this;
                    t10 = t8;
                    i14 = i18;
                    break;
                case 15:
                    if (c0653u0.m3401y(t10, i12, i15, i13, i10)) {
                        iM2916x = AbstractC0619j.m2879O(iM3374R, unsafe.getInt(t10, jM3348S));
                        i14 = i18 + iM2916x;
                        c0653u0 = this;
                    }
                    c0653u0 = this;
                    i14 = i18;
                    break;
                case 16:
                    if (c0653u0.m3401y(t10, i12, i15, i13, i10)) {
                        iM2916x = AbstractC0619j.m2881Q(iM3374R, unsafe.getLong(t10, jM3348S));
                        i14 = i18 + iM2916x;
                        c0653u0 = this;
                    }
                    c0653u0 = this;
                    i14 = i18;
                    break;
                case 17:
                    if (!c0653u0.m3401y(t10, i12, i15, i13, i10)) {
                        i14 = i18;
                    } else {
                        iM2901i = AbstractC0619j.m2911s(iM3374R, (InterfaceC0644r0) unsafe.getObject(t10, jM3348S), c0653u0.m3398t(i12));
                        i14 = i18 + iM2901i;
                    }
                    break;
                case MlKitException.UNSUPPORTED /* 18 */:
                    iM2901i = C0618i1.m2846h(iM3374R, (List) unsafe.getObject(t10, jM3348S), false);
                    i14 = i18 + iM2901i;
                    break;
                case 19:
                    iM2901i = C0618i1.m2844f(iM3374R, (List) unsafe.getObject(t10, jM3348S), false);
                    i14 = i18 + iM2901i;
                    break;
                case 20:
                    iM2901i = C0618i1.m2851m(iM3374R, (List) unsafe.getObject(t10, jM3348S), false);
                    i14 = i18 + iM2901i;
                    break;
                case 21:
                    iM2901i = C0618i1.m2862x(iM3374R, (List) unsafe.getObject(t10, jM3348S), false);
                    i14 = i18 + iM2901i;
                    break;
                case 22:
                    iM2901i = C0618i1.m2849k(iM3374R, (List) unsafe.getObject(t10, jM3348S), false);
                    i14 = i18 + iM2901i;
                    break;
                case 23:
                    iM2901i = C0618i1.m2846h(iM3374R, (List) unsafe.getObject(t10, jM3348S), false);
                    i14 = i18 + iM2901i;
                    break;
                case 24:
                    iM2901i = C0618i1.m2844f(iM3374R, (List) unsafe.getObject(t10, jM3348S), false);
                    i14 = i18 + iM2901i;
                    break;
                case 25:
                    iM2901i = C0618i1.m2835a(iM3374R, (List) unsafe.getObject(t10, jM3348S), false);
                    i14 = i18 + iM2901i;
                    break;
                case 26:
                    iM2901i = C0618i1.m2859u(iM3374R, (List) unsafe.getObject(t10, jM3348S));
                    i14 = i18 + iM2901i;
                    break;
                case 27:
                    iM2901i = C0618i1.m2854p(iM3374R, (List) unsafe.getObject(t10, jM3348S), c0653u0.m3398t(i12));
                    i14 = i18 + iM2901i;
                    break;
                case 28:
                    iM2901i = C0618i1.m2839c(iM3374R, (List) unsafe.getObject(t10, jM3348S));
                    i14 = i18 + iM2901i;
                    break;
                case 29:
                    iM2901i = C0618i1.m2860v(iM3374R, (List) unsafe.getObject(t10, jM3348S), false);
                    i14 = i18 + iM2901i;
                    break;
                case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
                    iM2901i = C0618i1.m2841d(iM3374R, (List) unsafe.getObject(t10, jM3348S), false);
                    i14 = i18 + iM2901i;
                    break;
                case 31:
                    iM2901i = C0618i1.m2844f(iM3374R, (List) unsafe.getObject(t10, jM3348S), false);
                    i14 = i18 + iM2901i;
                    break;
                case Barcode.FORMAT_EAN_13 /* 32 */:
                    iM2901i = C0618i1.m2846h(iM3374R, (List) unsafe.getObject(t10, jM3348S), false);
                    i14 = i18 + iM2901i;
                    break;
                case 33:
                    iM2901i = C0618i1.m2855q(iM3374R, (List) unsafe.getObject(t10, jM3348S), false);
                    i14 = i18 + iM2901i;
                    break;
                case 34:
                    iM2901i = C0618i1.m2857s(iM3374R, (List) unsafe.getObject(t10, jM3348S), false);
                    i14 = i18 + iM2901i;
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    iM2847i = C0618i1.m2847i((List) unsafe.getObject(t10, jM3348S));
                    if (iM2847i <= 0) {
                        i14 = i18;
                    } else {
                        if (c0653u0.f2808i) {
                            unsafe.putInt(t10, i17, iM2847i);
                        }
                        iM2885U = AbstractC0619j.m2885U(iM3374R);
                        iM2887W = AbstractC0619j.m2887W(iM2847i);
                        i14 = i18 + iM2885U + iM2887W + iM2847i;
                    }
                    break;
                case 36:
                    iM2847i = C0618i1.m2845g((List) unsafe.getObject(t10, jM3348S));
                    if (iM2847i <= 0) {
                        i14 = i18;
                    } else {
                        if (c0653u0.f2808i) {
                            unsafe.putInt(t10, i17, iM2847i);
                        }
                        iM2885U = AbstractC0619j.m2885U(iM3374R);
                        iM2887W = AbstractC0619j.m2887W(iM2847i);
                        i14 = i18 + iM2885U + iM2887W + iM2847i;
                    }
                    break;
                case 37:
                    iM2847i = C0618i1.m2852n((List) unsafe.getObject(t10, jM3348S));
                    if (iM2847i <= 0) {
                        i14 = i18;
                    } else {
                        if (c0653u0.f2808i) {
                            unsafe.putInt(t10, i17, iM2847i);
                        }
                        iM2885U = AbstractC0619j.m2885U(iM3374R);
                        iM2887W = AbstractC0619j.m2887W(iM2847i);
                        i14 = i18 + iM2885U + iM2887W + iM2847i;
                    }
                    break;
                case 38:
                    iM2847i = C0618i1.m2863y((List) unsafe.getObject(t10, jM3348S));
                    if (iM2847i <= 0) {
                        i14 = i18;
                    } else {
                        if (c0653u0.f2808i) {
                            unsafe.putInt(t10, i17, iM2847i);
                        }
                        iM2885U = AbstractC0619j.m2885U(iM3374R);
                        iM2887W = AbstractC0619j.m2887W(iM2847i);
                        i14 = i18 + iM2885U + iM2887W + iM2847i;
                    }
                    break;
                case 39:
                    iM2847i = C0618i1.m2850l((List) unsafe.getObject(t10, jM3348S));
                    if (iM2847i <= 0) {
                        i14 = i18;
                    } else {
                        if (c0653u0.f2808i) {
                            unsafe.putInt(t10, i17, iM2847i);
                        }
                        iM2885U = AbstractC0619j.m2885U(iM3374R);
                        iM2887W = AbstractC0619j.m2887W(iM2847i);
                        i14 = i18 + iM2885U + iM2887W + iM2847i;
                    }
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    iM2847i = C0618i1.m2847i((List) unsafe.getObject(t10, jM3348S));
                    if (iM2847i <= 0) {
                        i14 = i18;
                    } else {
                        if (c0653u0.f2808i) {
                            unsafe.putInt(t10, i17, iM2847i);
                        }
                        iM2885U = AbstractC0619j.m2885U(iM3374R);
                        iM2887W = AbstractC0619j.m2887W(iM2847i);
                        i14 = i18 + iM2885U + iM2887W + iM2847i;
                    }
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    iM2847i = C0618i1.m2845g((List) unsafe.getObject(t10, jM3348S));
                    if (iM2847i <= 0) {
                        i14 = i18;
                    } else {
                        if (c0653u0.f2808i) {
                            unsafe.putInt(t10, i17, iM2847i);
                        }
                        iM2885U = AbstractC0619j.m2885U(iM3374R);
                        iM2887W = AbstractC0619j.m2887W(iM2847i);
                        i14 = i18 + iM2885U + iM2887W + iM2847i;
                    }
                    break;
                case 42:
                    iM2847i = C0618i1.m2837b((List) unsafe.getObject(t10, jM3348S));
                    if (iM2847i <= 0) {
                        i14 = i18;
                    } else {
                        if (c0653u0.f2808i) {
                            unsafe.putInt(t10, i17, iM2847i);
                        }
                        iM2885U = AbstractC0619j.m2885U(iM3374R);
                        iM2887W = AbstractC0619j.m2887W(iM2847i);
                        i14 = i18 + iM2885U + iM2887W + iM2847i;
                    }
                    break;
                case 43:
                    iM2847i = C0618i1.m2861w((List) unsafe.getObject(t10, jM3348S));
                    if (iM2847i <= 0) {
                        i14 = i18;
                    } else {
                        if (c0653u0.f2808i) {
                            unsafe.putInt(t10, i17, iM2847i);
                        }
                        iM2885U = AbstractC0619j.m2885U(iM3374R);
                        iM2887W = AbstractC0619j.m2887W(iM2847i);
                        i14 = i18 + iM2885U + iM2887W + iM2847i;
                    }
                    break;
                case 44:
                    iM2847i = C0618i1.m2843e((List) unsafe.getObject(t10, jM3348S));
                    if (iM2847i <= 0) {
                        i14 = i18;
                    } else {
                        if (c0653u0.f2808i) {
                            unsafe.putInt(t10, i17, iM2847i);
                        }
                        iM2885U = AbstractC0619j.m2885U(iM3374R);
                        iM2887W = AbstractC0619j.m2887W(iM2847i);
                        i14 = i18 + iM2885U + iM2887W + iM2847i;
                    }
                    break;
                case 45:
                    iM2847i = C0618i1.m2845g((List) unsafe.getObject(t10, jM3348S));
                    if (iM2847i <= 0) {
                        i14 = i18;
                    } else {
                        if (c0653u0.f2808i) {
                            unsafe.putInt(t10, i17, iM2847i);
                        }
                        iM2885U = AbstractC0619j.m2885U(iM3374R);
                        iM2887W = AbstractC0619j.m2887W(iM2847i);
                        i14 = i18 + iM2885U + iM2887W + iM2847i;
                    }
                    break;
                case 46:
                    iM2847i = C0618i1.m2847i((List) unsafe.getObject(t10, jM3348S));
                    if (iM2847i <= 0) {
                        i14 = i18;
                    } else {
                        if (c0653u0.f2808i) {
                            unsafe.putInt(t10, i17, iM2847i);
                        }
                        iM2885U = AbstractC0619j.m2885U(iM3374R);
                        iM2887W = AbstractC0619j.m2887W(iM2847i);
                        i14 = i18 + iM2885U + iM2887W + iM2847i;
                    }
                    break;
                case 47:
                    iM2847i = C0618i1.m2856r((List) unsafe.getObject(t10, jM3348S));
                    if (iM2847i <= 0) {
                        i14 = i18;
                    } else {
                        if (c0653u0.f2808i) {
                            unsafe.putInt(t10, i17, iM2847i);
                        }
                        iM2885U = AbstractC0619j.m2885U(iM3374R);
                        iM2887W = AbstractC0619j.m2887W(iM2847i);
                        i14 = i18 + iM2885U + iM2887W + iM2847i;
                    }
                    break;
                case 48:
                    iM2847i = C0618i1.m2858t((List) unsafe.getObject(t10, jM3348S));
                    if (iM2847i <= 0) {
                        i14 = i18;
                    } else {
                        if (c0653u0.f2808i) {
                            unsafe.putInt(t10, i17, iM2847i);
                        }
                        iM2885U = AbstractC0619j.m2885U(iM3374R);
                        iM2887W = AbstractC0619j.m2887W(iM2847i);
                        i14 = i18 + iM2885U + iM2887W + iM2847i;
                    }
                    break;
                case 49:
                    iM2901i = C0618i1.m2848j(iM3374R, (List) unsafe.getObject(t10, jM3348S), c0653u0.m3398t(i12));
                    i14 = i18 + iM2901i;
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    iM2901i = c0653u0.f2816q.mo3122g(iM3374R, unsafe.getObject(t10, jM3348S), c0653u0.m3397s(i12));
                    i14 = i18 + iM2901i;
                    break;
                case 51:
                    if (!c0653u0.m3366E(t10, iM3374R, i12)) {
                        i14 = i18;
                    } else {
                        iM2901i = AbstractC0619j.m2901i(iM3374R, 0.0d);
                        i14 = i18 + iM2901i;
                    }
                    break;
                case 52:
                    if (!c0653u0.m3366E(t10, iM3374R, i12)) {
                        i14 = i18;
                    } else {
                        iM2901i = AbstractC0619j.m2909q(iM3374R, 0.0f);
                        i14 = i18 + iM2901i;
                    }
                    break;
                case 53:
                    if (!c0653u0.m3366E(t10, iM3374R, i12)) {
                        i14 = i18;
                    } else {
                        iM2901i = AbstractC0619j.m2916x(iM3374R, m3353X(t10, jM3348S));
                        i14 = i18 + iM2901i;
                    }
                    break;
                case 54:
                    if (!c0653u0.m3366E(t10, iM3374R, i12)) {
                        i14 = i18;
                    } else {
                        iM2901i = AbstractC0619j.m2888X(iM3374R, m3353X(t10, jM3348S));
                        i14 = i18 + iM2901i;
                    }
                    break;
                case 55:
                    if (!c0653u0.m3366E(t10, iM3374R, i12)) {
                        i14 = i18;
                    } else {
                        iM2901i = AbstractC0619j.m2914v(iM3374R, m3352W(t10, jM3348S));
                        i14 = i18 + iM2901i;
                    }
                    break;
                case 56:
                    if (!c0653u0.m3366E(t10, iM3374R, i12)) {
                        i14 = i18;
                    } else {
                        iM2901i = AbstractC0619j.m2907o(iM3374R, 0L);
                        i14 = i18 + iM2901i;
                    }
                    break;
                case 57:
                    if (!c0653u0.m3366E(t10, iM3374R, i12)) {
                        i14 = i18;
                    } else {
                        iM2901i = AbstractC0619j.m2905m(iM3374R, 0);
                        i14 = i18 + iM2901i;
                    }
                    break;
                case 58:
                    if (!c0653u0.m3366E(t10, iM3374R, i12)) {
                        i14 = i18;
                    } else {
                        iM2901i = AbstractC0619j.m2893d(iM3374R, true);
                        i14 = i18 + iM2901i;
                    }
                    break;
                case 59:
                    if (!c0653u0.m3366E(t10, iM3374R, i12)) {
                        i14 = i18;
                    } else {
                        Object object2 = unsafe.getObject(t10, jM3348S);
                        iM2901i = object2 instanceof AbstractC0610g ? AbstractC0619j.m2898g(iM3374R, (AbstractC0610g) object2) : AbstractC0619j.m2883S(iM3374R, (String) object2);
                        i14 = i18 + iM2901i;
                    }
                    break;
                case 60:
                    if (!c0653u0.m3366E(t10, iM3374R, i12)) {
                        i14 = i18;
                    } else {
                        iM2901i = C0618i1.m2853o(iM3374R, unsafe.getObject(t10, jM3348S), c0653u0.m3398t(i12));
                        i14 = i18 + iM2901i;
                    }
                    break;
                case 61:
                    if (!c0653u0.m3366E(t10, iM3374R, i12)) {
                        i14 = i18;
                    } else {
                        iM2901i = AbstractC0619j.m2898g(iM3374R, (AbstractC0610g) unsafe.getObject(t10, jM3348S));
                        i14 = i18 + iM2901i;
                    }
                    break;
                case 62:
                    if (!c0653u0.m3366E(t10, iM3374R, i12)) {
                        i14 = i18;
                    } else {
                        iM2901i = AbstractC0619j.m2886V(iM3374R, m3352W(t10, jM3348S));
                        i14 = i18 + iM2901i;
                    }
                    break;
                case 63:
                    if (!c0653u0.m3366E(t10, iM3374R, i12)) {
                        i14 = i18;
                    } else {
                        iM2901i = AbstractC0619j.m2903k(iM3374R, m3352W(t10, jM3348S));
                        i14 = i18 + iM2901i;
                    }
                    break;
                case Barcode.FORMAT_EAN_8 /* 64 */:
                    if (!c0653u0.m3366E(t10, iM3374R, i12)) {
                        i14 = i18;
                    } else {
                        iM2901i = AbstractC0619j.m2875K(iM3374R, 0);
                        i14 = i18 + iM2901i;
                    }
                    break;
                case 65:
                    if (!c0653u0.m3366E(t10, iM3374R, i12)) {
                        i14 = i18;
                    } else {
                        iM2901i = AbstractC0619j.m2877M(iM3374R, 0L);
                        i14 = i18 + iM2901i;
                    }
                    break;
                case 66:
                    if (!c0653u0.m3366E(t10, iM3374R, i12)) {
                        i14 = i18;
                    } else {
                        iM2901i = AbstractC0619j.m2879O(iM3374R, m3352W(t10, jM3348S));
                        i14 = i18 + iM2901i;
                    }
                    break;
                case 67:
                    if (!c0653u0.m3366E(t10, iM3374R, i12)) {
                        i14 = i18;
                    } else {
                        iM2901i = AbstractC0619j.m2881Q(iM3374R, m3353X(t10, jM3348S));
                        i14 = i18 + iM2901i;
                    }
                    break;
                case 68:
                    if (!c0653u0.m3366E(t10, iM3374R, i12)) {
                        i14 = i18;
                    } else {
                        iM2901i = AbstractC0619j.m2911s(iM3374R, (InterfaceC0644r0) unsafe.getObject(t10, jM3348S), c0653u0.m3398t(i12));
                        i14 = i18 + iM2901i;
                    }
                    break;
                default:
                    i14 = i18;
                    break;
            }
            i12 += 3;
            i11 = 1048575;
        }
        int iM3399u = i14 + c0653u0.m3399u(c0653u0.f2814o, t10);
        return c0653u0.f2805f ? iM3399u + c0653u0.f2815p.mo3175c(t10).m3320l() : iM3399u;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m3380d0(Object obj, int i10, InterfaceC0609f1 interfaceC0609f1) {
        if (m3361w(i10)) {
            interfaceC0609f1.mo2664n(this.f2813n.mo2634c(obj, m3348S(i10)));
        } else {
            interfaceC0609f1.mo2636B(this.f2813n.mo2634c(obj, m3348S(i10)));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0612g1
    /* JADX INFO: renamed from: e */
    public T mo2711e() {
        return (T) this.f2812m.mo3410a(this.f2804e);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0612g1
    /* JADX INFO: renamed from: f */
    public int mo2712f(T t8) {
        int i10;
        int iM3480f;
        int length = this.f2800a.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iM3387l0 = m3387l0(i12);
            int iM3374R = m3374R(i12);
            long jM3348S = m3348S(iM3387l0);
            int iHashCode = 37;
            switch (m3356k0(iM3387l0)) {
                case 0:
                    i10 = i11 * 53;
                    iM3480f = C0662z.m3480f(Double.doubleToLongBits(C0642q1.m3236u(t8, jM3348S)));
                    i11 = i10 + iM3480f;
                    break;
                case 1:
                    i10 = i11 * 53;
                    iM3480f = Float.floatToIntBits(C0642q1.m3237v(t8, jM3348S));
                    i11 = i10 + iM3480f;
                    break;
                case 2:
                    i10 = i11 * 53;
                    iM3480f = C0662z.m3480f(C0642q1.m3239x(t8, jM3348S));
                    i11 = i10 + iM3480f;
                    break;
                case 3:
                    i10 = i11 * 53;
                    iM3480f = C0662z.m3480f(C0642q1.m3239x(t8, jM3348S));
                    i11 = i10 + iM3480f;
                    break;
                case 4:
                    i10 = i11 * 53;
                    iM3480f = C0642q1.m3238w(t8, jM3348S);
                    i11 = i10 + iM3480f;
                    break;
                case 5:
                    i10 = i11 * 53;
                    iM3480f = C0662z.m3480f(C0642q1.m3239x(t8, jM3348S));
                    i11 = i10 + iM3480f;
                    break;
                case 6:
                    i10 = i11 * 53;
                    iM3480f = C0642q1.m3238w(t8, jM3348S);
                    i11 = i10 + iM3480f;
                    break;
                case 7:
                    i10 = i11 * 53;
                    iM3480f = C0662z.m3477c(C0642q1.m3231p(t8, jM3348S));
                    i11 = i10 + iM3480f;
                    break;
                case 8:
                    i10 = i11 * 53;
                    iM3480f = ((String) C0642q1.m3241z(t8, jM3348S)).hashCode();
                    i11 = i10 + iM3480f;
                    break;
                case 9:
                    Object objM3241z = C0642q1.m3241z(t8, jM3348S);
                    if (objM3241z != null) {
                        iHashCode = objM3241z.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i11 * 53;
                    iM3480f = C0642q1.m3241z(t8, jM3348S).hashCode();
                    i11 = i10 + iM3480f;
                    break;
                case 11:
                    i10 = i11 * 53;
                    iM3480f = C0642q1.m3238w(t8, jM3348S);
                    i11 = i10 + iM3480f;
                    break;
                case 12:
                    i10 = i11 * 53;
                    iM3480f = C0642q1.m3238w(t8, jM3348S);
                    i11 = i10 + iM3480f;
                    break;
                case 13:
                    i10 = i11 * 53;
                    iM3480f = C0642q1.m3238w(t8, jM3348S);
                    i11 = i10 + iM3480f;
                    break;
                case 14:
                    i10 = i11 * 53;
                    iM3480f = C0662z.m3480f(C0642q1.m3239x(t8, jM3348S));
                    i11 = i10 + iM3480f;
                    break;
                case 15:
                    i10 = i11 * 53;
                    iM3480f = C0642q1.m3238w(t8, jM3348S);
                    i11 = i10 + iM3480f;
                    break;
                case 16:
                    i10 = i11 * 53;
                    iM3480f = C0662z.m3480f(C0642q1.m3239x(t8, jM3348S));
                    i11 = i10 + iM3480f;
                    break;
                case 17:
                    Object objM3241z2 = C0642q1.m3241z(t8, jM3348S);
                    if (objM3241z2 != null) {
                        iHashCode = objM3241z2.hashCode();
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
                    iM3480f = C0642q1.m3241z(t8, jM3348S).hashCode();
                    i11 = i10 + iM3480f;
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    i10 = i11 * 53;
                    iM3480f = C0642q1.m3241z(t8, jM3348S).hashCode();
                    i11 = i10 + iM3480f;
                    break;
                case 51:
                    if (m3366E(t8, iM3374R, i12)) {
                        i10 = i11 * 53;
                        iM3480f = C0662z.m3480f(Double.doubleToLongBits(m3350U(t8, jM3348S)));
                        i11 = i10 + iM3480f;
                    }
                    break;
                case 52:
                    if (m3366E(t8, iM3374R, i12)) {
                        i10 = i11 * 53;
                        iM3480f = Float.floatToIntBits(m3351V(t8, jM3348S));
                        i11 = i10 + iM3480f;
                    }
                    break;
                case 53:
                    if (m3366E(t8, iM3374R, i12)) {
                        i10 = i11 * 53;
                        iM3480f = C0662z.m3480f(m3353X(t8, jM3348S));
                        i11 = i10 + iM3480f;
                    }
                    break;
                case 54:
                    if (m3366E(t8, iM3374R, i12)) {
                        i10 = i11 * 53;
                        iM3480f = C0662z.m3480f(m3353X(t8, jM3348S));
                        i11 = i10 + iM3480f;
                    }
                    break;
                case 55:
                    if (m3366E(t8, iM3374R, i12)) {
                        i10 = i11 * 53;
                        iM3480f = m3352W(t8, jM3348S);
                        i11 = i10 + iM3480f;
                    }
                    break;
                case 56:
                    if (m3366E(t8, iM3374R, i12)) {
                        i10 = i11 * 53;
                        iM3480f = C0662z.m3480f(m3353X(t8, jM3348S));
                        i11 = i10 + iM3480f;
                    }
                    break;
                case 57:
                    if (m3366E(t8, iM3374R, i12)) {
                        i10 = i11 * 53;
                        iM3480f = m3352W(t8, jM3348S);
                        i11 = i10 + iM3480f;
                    }
                    break;
                case 58:
                    if (m3366E(t8, iM3374R, i12)) {
                        i10 = i11 * 53;
                        iM3480f = C0662z.m3477c(m3349T(t8, jM3348S));
                        i11 = i10 + iM3480f;
                    }
                    break;
                case 59:
                    if (m3366E(t8, iM3374R, i12)) {
                        i10 = i11 * 53;
                        iM3480f = ((String) C0642q1.m3241z(t8, jM3348S)).hashCode();
                        i11 = i10 + iM3480f;
                    }
                    break;
                case 60:
                    if (m3366E(t8, iM3374R, i12)) {
                        i10 = i11 * 53;
                        iM3480f = C0642q1.m3241z(t8, jM3348S).hashCode();
                        i11 = i10 + iM3480f;
                    }
                    break;
                case 61:
                    if (m3366E(t8, iM3374R, i12)) {
                        i10 = i11 * 53;
                        iM3480f = C0642q1.m3241z(t8, jM3348S).hashCode();
                        i11 = i10 + iM3480f;
                    }
                    break;
                case 62:
                    if (m3366E(t8, iM3374R, i12)) {
                        i10 = i11 * 53;
                        iM3480f = m3352W(t8, jM3348S);
                        i11 = i10 + iM3480f;
                    }
                    break;
                case 63:
                    if (m3366E(t8, iM3374R, i12)) {
                        i10 = i11 * 53;
                        iM3480f = m3352W(t8, jM3348S);
                        i11 = i10 + iM3480f;
                    }
                    break;
                case Barcode.FORMAT_EAN_8 /* 64 */:
                    if (m3366E(t8, iM3374R, i12)) {
                        i10 = i11 * 53;
                        iM3480f = m3352W(t8, jM3348S);
                        i11 = i10 + iM3480f;
                    }
                    break;
                case 65:
                    if (m3366E(t8, iM3374R, i12)) {
                        i10 = i11 * 53;
                        iM3480f = C0662z.m3480f(m3353X(t8, jM3348S));
                        i11 = i10 + iM3480f;
                    }
                    break;
                case 66:
                    if (m3366E(t8, iM3374R, i12)) {
                        i10 = i11 * 53;
                        iM3480f = m3352W(t8, jM3348S);
                        i11 = i10 + iM3480f;
                    }
                    break;
                case 67:
                    if (m3366E(t8, iM3374R, i12)) {
                        i10 = i11 * 53;
                        iM3480f = C0662z.m3480f(m3353X(t8, jM3348S));
                        i11 = i10 + iM3480f;
                    }
                    break;
                case 68:
                    if (m3366E(t8, iM3374R, i12)) {
                        i10 = i11 * 53;
                        iM3480f = C0642q1.m3241z(t8, jM3348S).hashCode();
                        i11 = i10 + iM3480f;
                    }
                    break;
            }
        }
        int iHashCode2 = (i11 * 53) + this.f2814o.mo3136g(t8).hashCode();
        return this.f2805f ? (iHashCode2 * 53) + this.f2815p.mo3175c(t8).hashCode() : iHashCode2;
    }

    /* JADX INFO: renamed from: f0 */
    public final void m3381f0(T t8, int i10) {
        int iM3376Z = m3376Z(i10);
        long j10 = 1048575 & iM3376Z;
        if (j10 == 1048575) {
            return;
        }
        C0642q1.m3211M(t8, j10, (1 << (iM3376Z >>> 20)) | C0642q1.m3238w(t8, j10));
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0612g1
    /* JADX INFO: renamed from: g */
    public boolean mo2713g(T t8, T t10) {
        int length = this.f2800a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            if (!m3389n(t8, t10, i10)) {
                return false;
            }
        }
        if (!this.f2814o.mo3136g(t8).equals(this.f2814o.mo3136g(t10))) {
            return false;
        }
        if (this.f2805f) {
            return this.f2815p.mo3175c(t8).equals(this.f2815p.mo3175c(t10));
        }
        return true;
    }

    /* JADX INFO: renamed from: g0 */
    public final void m3382g0(T t8, int i10, int i11) {
        C0642q1.m3211M(t8, m3376Z(i11) & 1048575, i10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0612g1
    /* JADX INFO: renamed from: h */
    public void mo2714h(T t8, InterfaceC0609f1 interfaceC0609f1, C0634o c0634o) {
        c0634o.getClass();
        m3357l(t8);
        m3367H(this.f2814o, this.f2815p, t8, interfaceC0609f1, c0634o);
    }

    /* JADX INFO: renamed from: h0 */
    public final int m3383h0(int i10, int i11) {
        int length = (this.f2800a.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int iM3374R = m3374R(i13);
            if (i10 == iM3374R) {
                return i13;
            }
            if (i10 < iM3374R) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0612g1
    /* JADX INFO: renamed from: i */
    public void mo2715i(T t8, InterfaceC0651t1 interfaceC0651t1) {
        if (interfaceC0651t1.mo3080t() == InterfaceC0651t1.a.DESCENDING) {
            m3390n0(t8, interfaceC0651t1);
        } else {
            m3388m0(t8, interfaceC0651t1);
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final void m3384i0(T t8, int i10, Object obj) {
        f2799s.putObject(t8, m3348S(m3387l0(i10)), obj);
        m3381f0(t8, i10);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m3385j(T t8, T t10, int i10) {
        return m3400x(t8, i10) == m3400x(t10, i10);
    }

    /* JADX INFO: renamed from: j0 */
    public final void m3386j0(T t8, int i10, int i11, Object obj) {
        f2799s.putObject(t8, m3348S(m3387l0(i11)), obj);
        m3382g0(t8, i10, i11);
    }

    /* JADX INFO: renamed from: l0 */
    public final int m3387l0(int i10) {
        return this.f2800a[i10 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    /* JADX INFO: renamed from: m0 */
    public final void m3388m0(T t8, InterfaceC0651t1 interfaceC0651t1) {
        Map.Entry<?, ?> entry;
        Iterator it;
        boolean z10;
        int i10;
        int i11;
        int i12;
        boolean z11;
        C0653u0<T> c0653u0 = this;
        if (c0653u0.f2805f) {
            C0649t<T> c0649tMo3175c = c0653u0.f2815p.mo3175c(t8);
            if (c0649tMo3175c.m3321n()) {
                entry = null;
                it = null;
            } else {
                Iterator itM3324t = c0649tMo3175c.m3324t();
                entry = (Map.Entry) itM3324t.next();
                it = itM3324t;
            }
        } else {
            entry = null;
            it = null;
        }
        int length = c0653u0.f2800a.length;
        Unsafe unsafe = f2799s;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        while (i14 < length) {
            int iM3387l0 = c0653u0.m3387l0(i14);
            int iM3374R = c0653u0.m3374R(i14);
            int iM3356k0 = m3356k0(iM3387l0);
            if (iM3356k0 <= 17) {
                int i16 = c0653u0.f2800a[i14 + 2];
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
            while (entry != null && c0653u0.f2815p.mo3173a(entry) <= iM3374R) {
                c0653u0.f2815p.mo3182j(interfaceC0651t1, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long jM3348S = m3348S(iM3387l0);
            switch (iM3356k0) {
                case 0:
                    if (c0653u0.m3401y(t8, i14, i10, i11, i12)) {
                        interfaceC0651t1.mo3072p(iM3374R, m3358m(t8, jM3348S));
                    }
                    break;
                case 1:
                    if (c0653u0.m3401y(t8, i14, i10, i11, i12)) {
                        interfaceC0651t1.mo3018B(iM3374R, m3359q(t8, jM3348S));
                    }
                    c0653u0 = this;
                    break;
                case 2:
                    if (c0653u0.m3401y(t8, i14, i10, i11, i12)) {
                        interfaceC0651t1.mo3082u(iM3374R, unsafe.getLong(t8, jM3348S));
                    }
                    c0653u0 = this;
                    break;
                case 3:
                    if (c0653u0.m3401y(t8, i14, i10, i11, i12)) {
                        interfaceC0651t1.mo3052f(iM3374R, unsafe.getLong(t8, jM3348S));
                    }
                    c0653u0 = this;
                    break;
                case 4:
                    if (c0653u0.m3401y(t8, i14, i10, i11, i12)) {
                        interfaceC0651t1.mo3056h(iM3374R, unsafe.getInt(t8, jM3348S));
                    }
                    c0653u0 = this;
                    break;
                case 5:
                    if (c0653u0.m3401y(t8, i14, i10, i11, i12)) {
                        interfaceC0651t1.mo3078s(iM3374R, unsafe.getLong(t8, jM3348S));
                    }
                    c0653u0 = this;
                    break;
                case 6:
                    if (c0653u0.m3401y(t8, i14, i10, i11, i12)) {
                        interfaceC0651t1.mo3046c(iM3374R, unsafe.getInt(t8, jM3348S));
                    }
                    c0653u0 = this;
                    break;
                case 7:
                    if (c0653u0.m3401y(t8, i14, i10, i11, i12)) {
                        interfaceC0651t1.mo3084v(iM3374R, m3355k(t8, jM3348S));
                    }
                    c0653u0 = this;
                    break;
                case 8:
                    if (c0653u0.m3401y(t8, i14, i10, i11, i12)) {
                        c0653u0.m3394p0(iM3374R, unsafe.getObject(t8, jM3348S), interfaceC0651t1);
                    }
                    break;
                case 9:
                    if (c0653u0.m3401y(t8, i14, i10, i11, i12)) {
                        interfaceC0651t1.mo3028L(iM3374R, unsafe.getObject(t8, jM3348S), c0653u0.m3398t(i14));
                    }
                    break;
                case 10:
                    if (c0653u0.m3401y(t8, i14, i10, i11, i12)) {
                        interfaceC0651t1.mo3027K(iM3374R, (AbstractC0610g) unsafe.getObject(t8, jM3348S));
                    }
                    c0653u0 = this;
                    break;
                case 11:
                    if (c0653u0.m3401y(t8, i14, i10, i11, i12)) {
                        interfaceC0651t1.mo3070o(iM3374R, unsafe.getInt(t8, jM3348S));
                    }
                    c0653u0 = this;
                    break;
                case 12:
                    if (c0653u0.m3401y(t8, i14, i10, i11, i12)) {
                        interfaceC0651t1.mo3021E(iM3374R, unsafe.getInt(t8, jM3348S));
                    }
                    c0653u0 = this;
                    break;
                case 13:
                    if (c0653u0.m3401y(t8, i14, i10, i11, i12)) {
                        interfaceC0651t1.mo3086w(iM3374R, unsafe.getInt(t8, jM3348S));
                    }
                    c0653u0 = this;
                    break;
                case 14:
                    if (c0653u0.m3401y(t8, i14, i10, i11, i12)) {
                        interfaceC0651t1.mo3058i(iM3374R, unsafe.getLong(t8, jM3348S));
                    }
                    c0653u0 = this;
                    break;
                case 15:
                    if (c0653u0.m3401y(t8, i14, i10, i11, i12)) {
                        interfaceC0651t1.mo3024H(iM3374R, unsafe.getInt(t8, jM3348S));
                    }
                    c0653u0 = this;
                    break;
                case 16:
                    if (c0653u0.m3401y(t8, i14, i10, i11, i12)) {
                        interfaceC0651t1.mo3066m(iM3374R, unsafe.getLong(t8, jM3348S));
                    }
                    c0653u0 = this;
                    break;
                case 17:
                    if (c0653u0.m3401y(t8, i14, i10, i11, i12)) {
                        interfaceC0651t1.mo3030N(iM3374R, unsafe.getObject(t8, jM3348S), c0653u0.m3398t(i14));
                    }
                    break;
                case MlKitException.UNSUPPORTED /* 18 */:
                    C0618i1.m2823O(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, false);
                    break;
                case 19:
                    C0618i1.m2827S(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, false);
                    break;
                case 20:
                    C0618i1.m2830V(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, false);
                    break;
                case 21:
                    C0618i1.m2842d0(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, false);
                    break;
                case 22:
                    C0618i1.m2829U(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, false);
                    break;
                case 23:
                    C0618i1.m2826R(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, false);
                    break;
                case 24:
                    C0618i1.m2825Q(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, false);
                    break;
                case 25:
                    C0618i1.m2821M(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, false);
                    break;
                case 26:
                    C0618i1.m2838b0(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1);
                    break;
                case 27:
                    C0618i1.m2831W(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, c0653u0.m3398t(i14));
                    break;
                case 28:
                    C0618i1.m2822N(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1);
                    break;
                case 29:
                    z11 = false;
                    C0618i1.m2840c0(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, false);
                    break;
                case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
                    z11 = false;
                    C0618i1.m2824P(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, false);
                    break;
                case 31:
                    z11 = false;
                    C0618i1.m2832X(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, false);
                    break;
                case Barcode.FORMAT_EAN_13 /* 32 */:
                    z11 = false;
                    C0618i1.m2833Y(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, false);
                    break;
                case 33:
                    z11 = false;
                    C0618i1.m2834Z(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, false);
                    break;
                case 34:
                    z11 = false;
                    C0618i1.m2836a0(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, false);
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    C0618i1.m2823O(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, z10);
                    break;
                case 36:
                    C0618i1.m2827S(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, z10);
                    break;
                case 37:
                    C0618i1.m2830V(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, z10);
                    break;
                case 38:
                    C0618i1.m2842d0(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, z10);
                    break;
                case 39:
                    C0618i1.m2829U(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, z10);
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    C0618i1.m2826R(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, z10);
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    C0618i1.m2825Q(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, z10);
                    break;
                case 42:
                    C0618i1.m2821M(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, z10);
                    break;
                case 43:
                    C0618i1.m2840c0(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, z10);
                    break;
                case 44:
                    C0618i1.m2824P(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, z10);
                    break;
                case 45:
                    C0618i1.m2832X(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, z10);
                    break;
                case 46:
                    C0618i1.m2833Y(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, z10);
                    break;
                case 47:
                    C0618i1.m2834Z(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, z10);
                    break;
                case 48:
                    C0618i1.m2836a0(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, z10);
                    break;
                case 49:
                    C0618i1.m2828T(c0653u0.m3374R(i14), (List) unsafe.getObject(t8, jM3348S), interfaceC0651t1, c0653u0.m3398t(i14));
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    c0653u0.m3392o0(interfaceC0651t1, iM3374R, unsafe.getObject(t8, jM3348S), i14);
                    break;
                case 51:
                    if (c0653u0.m3366E(t8, iM3374R, i14)) {
                        interfaceC0651t1.mo3072p(iM3374R, m3350U(t8, jM3348S));
                    }
                    break;
                case 52:
                    if (c0653u0.m3366E(t8, iM3374R, i14)) {
                        interfaceC0651t1.mo3018B(iM3374R, m3351V(t8, jM3348S));
                    }
                    break;
                case 53:
                    if (c0653u0.m3366E(t8, iM3374R, i14)) {
                        interfaceC0651t1.mo3082u(iM3374R, m3353X(t8, jM3348S));
                    }
                    break;
                case 54:
                    if (c0653u0.m3366E(t8, iM3374R, i14)) {
                        interfaceC0651t1.mo3052f(iM3374R, m3353X(t8, jM3348S));
                    }
                    break;
                case 55:
                    if (c0653u0.m3366E(t8, iM3374R, i14)) {
                        interfaceC0651t1.mo3056h(iM3374R, m3352W(t8, jM3348S));
                    }
                    break;
                case 56:
                    if (c0653u0.m3366E(t8, iM3374R, i14)) {
                        interfaceC0651t1.mo3078s(iM3374R, m3353X(t8, jM3348S));
                    }
                    break;
                case 57:
                    if (c0653u0.m3366E(t8, iM3374R, i14)) {
                        interfaceC0651t1.mo3046c(iM3374R, m3352W(t8, jM3348S));
                    }
                    break;
                case 58:
                    if (c0653u0.m3366E(t8, iM3374R, i14)) {
                        interfaceC0651t1.mo3084v(iM3374R, m3349T(t8, jM3348S));
                    }
                    break;
                case 59:
                    if (c0653u0.m3366E(t8, iM3374R, i14)) {
                        c0653u0.m3394p0(iM3374R, unsafe.getObject(t8, jM3348S), interfaceC0651t1);
                    }
                    break;
                case 60:
                    if (c0653u0.m3366E(t8, iM3374R, i14)) {
                        interfaceC0651t1.mo3028L(iM3374R, unsafe.getObject(t8, jM3348S), c0653u0.m3398t(i14));
                    }
                    break;
                case 61:
                    if (c0653u0.m3366E(t8, iM3374R, i14)) {
                        interfaceC0651t1.mo3027K(iM3374R, (AbstractC0610g) unsafe.getObject(t8, jM3348S));
                    }
                    break;
                case 62:
                    if (c0653u0.m3366E(t8, iM3374R, i14)) {
                        interfaceC0651t1.mo3070o(iM3374R, m3352W(t8, jM3348S));
                    }
                    break;
                case 63:
                    if (c0653u0.m3366E(t8, iM3374R, i14)) {
                        interfaceC0651t1.mo3021E(iM3374R, m3352W(t8, jM3348S));
                    }
                    break;
                case Barcode.FORMAT_EAN_8 /* 64 */:
                    if (c0653u0.m3366E(t8, iM3374R, i14)) {
                        interfaceC0651t1.mo3086w(iM3374R, m3352W(t8, jM3348S));
                    }
                    break;
                case 65:
                    if (c0653u0.m3366E(t8, iM3374R, i14)) {
                        interfaceC0651t1.mo3058i(iM3374R, m3353X(t8, jM3348S));
                    }
                    break;
                case 66:
                    if (c0653u0.m3366E(t8, iM3374R, i14)) {
                        interfaceC0651t1.mo3024H(iM3374R, m3352W(t8, jM3348S));
                    }
                    break;
                case 67:
                    if (c0653u0.m3366E(t8, iM3374R, i14)) {
                        interfaceC0651t1.mo3066m(iM3374R, m3353X(t8, jM3348S));
                    }
                    break;
                case 68:
                    if (c0653u0.m3366E(t8, iM3374R, i14)) {
                        interfaceC0651t1.mo3030N(iM3374R, unsafe.getObject(t8, jM3348S), c0653u0.m3398t(i14));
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
            c0653u0.f2815p.mo3182j(interfaceC0651t1, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        c0653u0.m3395q0(c0653u0.f2814o, t8, interfaceC0651t1);
    }

    /* JADX INFO: renamed from: n */
    public final boolean m3389n(T t8, T t10, int i10) {
        int iM3387l0 = m3387l0(i10);
        long jM3348S = m3348S(iM3387l0);
        switch (m3356k0(iM3387l0)) {
            case 0:
                return m3385j(t8, t10, i10) && Double.doubleToLongBits(C0642q1.m3236u(t8, jM3348S)) == Double.doubleToLongBits(C0642q1.m3236u(t10, jM3348S));
            case 1:
                return m3385j(t8, t10, i10) && Float.floatToIntBits(C0642q1.m3237v(t8, jM3348S)) == Float.floatToIntBits(C0642q1.m3237v(t10, jM3348S));
            case 2:
                return m3385j(t8, t10, i10) && C0642q1.m3239x(t8, jM3348S) == C0642q1.m3239x(t10, jM3348S);
            case 3:
                return m3385j(t8, t10, i10) && C0642q1.m3239x(t8, jM3348S) == C0642q1.m3239x(t10, jM3348S);
            case 4:
                return m3385j(t8, t10, i10) && C0642q1.m3238w(t8, jM3348S) == C0642q1.m3238w(t10, jM3348S);
            case 5:
                return m3385j(t8, t10, i10) && C0642q1.m3239x(t8, jM3348S) == C0642q1.m3239x(t10, jM3348S);
            case 6:
                return m3385j(t8, t10, i10) && C0642q1.m3238w(t8, jM3348S) == C0642q1.m3238w(t10, jM3348S);
            case 7:
                return m3385j(t8, t10, i10) && C0642q1.m3231p(t8, jM3348S) == C0642q1.m3231p(t10, jM3348S);
            case 8:
                return m3385j(t8, t10, i10) && C0618i1.m2817I(C0642q1.m3241z(t8, jM3348S), C0642q1.m3241z(t10, jM3348S));
            case 9:
                return m3385j(t8, t10, i10) && C0618i1.m2817I(C0642q1.m3241z(t8, jM3348S), C0642q1.m3241z(t10, jM3348S));
            case 10:
                return m3385j(t8, t10, i10) && C0618i1.m2817I(C0642q1.m3241z(t8, jM3348S), C0642q1.m3241z(t10, jM3348S));
            case 11:
                return m3385j(t8, t10, i10) && C0642q1.m3238w(t8, jM3348S) == C0642q1.m3238w(t10, jM3348S);
            case 12:
                return m3385j(t8, t10, i10) && C0642q1.m3238w(t8, jM3348S) == C0642q1.m3238w(t10, jM3348S);
            case 13:
                return m3385j(t8, t10, i10) && C0642q1.m3238w(t8, jM3348S) == C0642q1.m3238w(t10, jM3348S);
            case 14:
                return m3385j(t8, t10, i10) && C0642q1.m3239x(t8, jM3348S) == C0642q1.m3239x(t10, jM3348S);
            case 15:
                return m3385j(t8, t10, i10) && C0642q1.m3238w(t8, jM3348S) == C0642q1.m3238w(t10, jM3348S);
            case 16:
                return m3385j(t8, t10, i10) && C0642q1.m3239x(t8, jM3348S) == C0642q1.m3239x(t10, jM3348S);
            case 17:
                return m3385j(t8, t10, i10) && C0618i1.m2817I(C0642q1.m3241z(t8, jM3348S), C0642q1.m3241z(t10, jM3348S));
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
                return C0618i1.m2817I(C0642q1.m3241z(t8, jM3348S), C0642q1.m3241z(t10, jM3348S));
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                return C0618i1.m2817I(C0642q1.m3241z(t8, jM3348S), C0642q1.m3241z(t10, jM3348S));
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
                return m3365D(t8, t10, i10) && C0618i1.m2817I(C0642q1.m3241z(t8, jM3348S), C0642q1.m3241z(t10, jM3348S));
            default:
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX INFO: renamed from: n0 */
    public final void m3390n0(T t8, InterfaceC0651t1 interfaceC0651t1) {
        Iterator itM3316g;
        Map.Entry<?, ?> entry;
        m3395q0(this.f2814o, t8, interfaceC0651t1);
        if (this.f2805f) {
            C0649t<T> c0649tMo3175c = this.f2815p.mo3175c(t8);
            if (c0649tMo3175c.m3321n()) {
                itM3316g = null;
                entry = null;
            } else {
                itM3316g = c0649tMo3175c.m3316g();
                entry = (Map.Entry) itM3316g.next();
            }
        } else {
            itM3316g = null;
            entry = null;
        }
        for (int length = this.f2800a.length - 3; length >= 0; length -= 3) {
            int iM3387l0 = m3387l0(length);
            int iM3374R = m3374R(length);
            while (entry != null && this.f2815p.mo3173a(entry) > iM3374R) {
                this.f2815p.mo3182j(interfaceC0651t1, entry);
                entry = itM3316g.hasNext() ? (Map.Entry) itM3316g.next() : null;
            }
            switch (m3356k0(iM3387l0)) {
                case 0:
                    if (m3400x(t8, length)) {
                        interfaceC0651t1.mo3072p(iM3374R, m3358m(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 1:
                    if (m3400x(t8, length)) {
                        interfaceC0651t1.mo3018B(iM3374R, m3359q(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 2:
                    if (m3400x(t8, length)) {
                        interfaceC0651t1.mo3082u(iM3374R, m3344G(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 3:
                    if (m3400x(t8, length)) {
                        interfaceC0651t1.mo3052f(iM3374R, m3344G(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 4:
                    if (m3400x(t8, length)) {
                        interfaceC0651t1.mo3056h(iM3374R, m3360v(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 5:
                    if (m3400x(t8, length)) {
                        interfaceC0651t1.mo3078s(iM3374R, m3344G(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 6:
                    if (m3400x(t8, length)) {
                        interfaceC0651t1.mo3046c(iM3374R, m3360v(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 7:
                    if (m3400x(t8, length)) {
                        interfaceC0651t1.mo3084v(iM3374R, m3355k(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 8:
                    if (m3400x(t8, length)) {
                        m3394p0(iM3374R, C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1);
                    }
                    break;
                case 9:
                    if (m3400x(t8, length)) {
                        interfaceC0651t1.mo3028L(iM3374R, C0642q1.m3241z(t8, m3348S(iM3387l0)), m3398t(length));
                    }
                    break;
                case 10:
                    if (m3400x(t8, length)) {
                        interfaceC0651t1.mo3027K(iM3374R, (AbstractC0610g) C0642q1.m3241z(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 11:
                    if (m3400x(t8, length)) {
                        interfaceC0651t1.mo3070o(iM3374R, m3360v(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 12:
                    if (m3400x(t8, length)) {
                        interfaceC0651t1.mo3021E(iM3374R, m3360v(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 13:
                    if (m3400x(t8, length)) {
                        interfaceC0651t1.mo3086w(iM3374R, m3360v(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 14:
                    if (m3400x(t8, length)) {
                        interfaceC0651t1.mo3058i(iM3374R, m3344G(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 15:
                    if (m3400x(t8, length)) {
                        interfaceC0651t1.mo3024H(iM3374R, m3360v(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 16:
                    if (m3400x(t8, length)) {
                        interfaceC0651t1.mo3066m(iM3374R, m3344G(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 17:
                    if (m3400x(t8, length)) {
                        interfaceC0651t1.mo3030N(iM3374R, C0642q1.m3241z(t8, m3348S(iM3387l0)), m3398t(length));
                    }
                    break;
                case MlKitException.UNSUPPORTED /* 18 */:
                    C0618i1.m2823O(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, false);
                    break;
                case 19:
                    C0618i1.m2827S(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, false);
                    break;
                case 20:
                    C0618i1.m2830V(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, false);
                    break;
                case 21:
                    C0618i1.m2842d0(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, false);
                    break;
                case 22:
                    C0618i1.m2829U(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, false);
                    break;
                case 23:
                    C0618i1.m2826R(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, false);
                    break;
                case 24:
                    C0618i1.m2825Q(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, false);
                    break;
                case 25:
                    C0618i1.m2821M(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, false);
                    break;
                case 26:
                    C0618i1.m2838b0(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1);
                    break;
                case 27:
                    C0618i1.m2831W(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, m3398t(length));
                    break;
                case 28:
                    C0618i1.m2822N(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1);
                    break;
                case 29:
                    C0618i1.m2840c0(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, false);
                    break;
                case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
                    C0618i1.m2824P(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, false);
                    break;
                case 31:
                    C0618i1.m2832X(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, false);
                    break;
                case Barcode.FORMAT_EAN_13 /* 32 */:
                    C0618i1.m2833Y(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, false);
                    break;
                case 33:
                    C0618i1.m2834Z(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, false);
                    break;
                case 34:
                    C0618i1.m2836a0(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, false);
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    C0618i1.m2823O(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, true);
                    break;
                case 36:
                    C0618i1.m2827S(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, true);
                    break;
                case 37:
                    C0618i1.m2830V(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, true);
                    break;
                case 38:
                    C0618i1.m2842d0(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, true);
                    break;
                case 39:
                    C0618i1.m2829U(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, true);
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    C0618i1.m2826R(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, true);
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    C0618i1.m2825Q(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, true);
                    break;
                case 42:
                    C0618i1.m2821M(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, true);
                    break;
                case 43:
                    C0618i1.m2840c0(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, true);
                    break;
                case 44:
                    C0618i1.m2824P(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, true);
                    break;
                case 45:
                    C0618i1.m2832X(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, true);
                    break;
                case 46:
                    C0618i1.m2833Y(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, true);
                    break;
                case 47:
                    C0618i1.m2834Z(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, true);
                    break;
                case 48:
                    C0618i1.m2836a0(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, true);
                    break;
                case 49:
                    C0618i1.m2828T(m3374R(length), (List) C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1, m3398t(length));
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    m3392o0(interfaceC0651t1, iM3374R, C0642q1.m3241z(t8, m3348S(iM3387l0)), length);
                    break;
                case 51:
                    if (m3366E(t8, iM3374R, length)) {
                        interfaceC0651t1.mo3072p(iM3374R, m3350U(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 52:
                    if (m3366E(t8, iM3374R, length)) {
                        interfaceC0651t1.mo3018B(iM3374R, m3351V(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 53:
                    if (m3366E(t8, iM3374R, length)) {
                        interfaceC0651t1.mo3082u(iM3374R, m3353X(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 54:
                    if (m3366E(t8, iM3374R, length)) {
                        interfaceC0651t1.mo3052f(iM3374R, m3353X(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 55:
                    if (m3366E(t8, iM3374R, length)) {
                        interfaceC0651t1.mo3056h(iM3374R, m3352W(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 56:
                    if (m3366E(t8, iM3374R, length)) {
                        interfaceC0651t1.mo3078s(iM3374R, m3353X(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 57:
                    if (m3366E(t8, iM3374R, length)) {
                        interfaceC0651t1.mo3046c(iM3374R, m3352W(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 58:
                    if (m3366E(t8, iM3374R, length)) {
                        interfaceC0651t1.mo3084v(iM3374R, m3349T(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 59:
                    if (m3366E(t8, iM3374R, length)) {
                        m3394p0(iM3374R, C0642q1.m3241z(t8, m3348S(iM3387l0)), interfaceC0651t1);
                    }
                    break;
                case 60:
                    if (m3366E(t8, iM3374R, length)) {
                        interfaceC0651t1.mo3028L(iM3374R, C0642q1.m3241z(t8, m3348S(iM3387l0)), m3398t(length));
                    }
                    break;
                case 61:
                    if (m3366E(t8, iM3374R, length)) {
                        interfaceC0651t1.mo3027K(iM3374R, (AbstractC0610g) C0642q1.m3241z(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 62:
                    if (m3366E(t8, iM3374R, length)) {
                        interfaceC0651t1.mo3070o(iM3374R, m3352W(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 63:
                    if (m3366E(t8, iM3374R, length)) {
                        interfaceC0651t1.mo3021E(iM3374R, m3352W(t8, m3348S(iM3387l0)));
                    }
                    break;
                case Barcode.FORMAT_EAN_8 /* 64 */:
                    if (m3366E(t8, iM3374R, length)) {
                        interfaceC0651t1.mo3086w(iM3374R, m3352W(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 65:
                    if (m3366E(t8, iM3374R, length)) {
                        interfaceC0651t1.mo3058i(iM3374R, m3353X(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 66:
                    if (m3366E(t8, iM3374R, length)) {
                        interfaceC0651t1.mo3024H(iM3374R, m3352W(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 67:
                    if (m3366E(t8, iM3374R, length)) {
                        interfaceC0651t1.mo3066m(iM3374R, m3353X(t8, m3348S(iM3387l0)));
                    }
                    break;
                case 68:
                    if (m3366E(t8, iM3374R, length)) {
                        interfaceC0651t1.mo3030N(iM3374R, C0642q1.m3241z(t8, m3348S(iM3387l0)), m3398t(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f2815p.mo3182j(interfaceC0651t1, entry);
            entry = itM3316g.hasNext() ? (Map.Entry) itM3316g.next() : null;
        }
    }

    /* JADX INFO: renamed from: o */
    public final <UT, UB> UB m3391o(Object obj, int i10, UB ub, AbstractC0633n1<UT, UB> abstractC0633n1, Object obj2) {
        C0662z.c cVarM3396r;
        int iM3374R = m3374R(i10);
        Object objM3241z = C0642q1.m3241z(obj, m3348S(m3387l0(i10)));
        return (objM3241z == null || (cVarM3396r = m3396r(i10)) == null) ? ub : (UB) m3393p(i10, iM3374R, this.f2816q.mo3118c(objM3241z), cVarM3396r, ub, abstractC0633n1, obj2);
    }

    /* JADX INFO: renamed from: o0 */
    public final <K, V> void m3392o0(InterfaceC0651t1 interfaceC0651t1, int i10, Object obj, int i11) {
        if (obj != null) {
            interfaceC0651t1.mo3029M(i10, this.f2816q.mo3117b(m3397s(i11)), this.f2816q.mo3120e(obj));
        }
    }

    /* JADX INFO: renamed from: p */
    public final <K, V, UT, UB> UB m3393p(int i10, int i11, Map<K, V> map, C0662z.c cVar, UB ub, AbstractC0633n1<UT, UB> abstractC0633n1, Object obj) {
        C0623k0.a<?, ?> aVarMo3117b = this.f2816q.mo3117b(m3397s(i10));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!cVar.m3484a(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = abstractC0633n1.mo3135f(obj);
                }
                AbstractC0610g.h hVarM2685l = AbstractC0610g.m2685l(C0623k0.m3092b(aVarMo3117b, next.getKey(), next.getValue()));
                try {
                    C0623k0.m3094e(hVarM2685l.m2704b(), aVarMo3117b, next.getKey(), next.getValue());
                    abstractC0633n1.mo3133d(ub, i11, hVarM2685l.m2703a());
                    it.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return ub;
    }

    /* JADX INFO: renamed from: p0 */
    public final void m3394p0(int i10, Object obj, InterfaceC0651t1 interfaceC0651t1) {
        if (obj instanceof String) {
            interfaceC0651t1.mo3050e(i10, (String) obj);
        } else {
            interfaceC0651t1.mo3027K(i10, (AbstractC0610g) obj);
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final <UT, UB> void m3395q0(AbstractC0633n1<UT, UB> abstractC0633n1, T t8, InterfaceC0651t1 interfaceC0651t1) {
        abstractC0633n1.mo3149t(abstractC0633n1.mo3136g(t8), interfaceC0651t1);
    }

    /* JADX INFO: renamed from: r */
    public final C0662z.c m3396r(int i10) {
        return (C0662z.c) this.f2801b[((i10 / 3) * 2) + 1];
    }

    /* JADX INFO: renamed from: s */
    public final Object m3397s(int i10) {
        return this.f2801b[(i10 / 3) * 2];
    }

    /* JADX INFO: renamed from: t */
    public final InterfaceC0612g1 m3398t(int i10) {
        int i11 = (i10 / 3) * 2;
        InterfaceC0612g1 interfaceC0612g1 = (InterfaceC0612g1) this.f2801b[i11];
        if (interfaceC0612g1 != null) {
            return interfaceC0612g1;
        }
        InterfaceC0612g1<T> interfaceC0612g1M2605c = C0600c1.m2603a().m2605c((Class) this.f2801b[i11 + 1]);
        this.f2801b[i11] = interfaceC0612g1M2605c;
        return interfaceC0612g1M2605c;
    }

    /* JADX INFO: renamed from: u */
    public final <UT, UB> int m3399u(AbstractC0633n1<UT, UB> abstractC0633n1, T t8) {
        return abstractC0633n1.mo3137h(abstractC0633n1.mo3136g(t8));
    }

    /* JADX INFO: renamed from: x */
    public final boolean m3400x(T t8, int i10) {
        boolean zEquals;
        int iM3376Z = m3376Z(i10);
        long j10 = 1048575 & iM3376Z;
        if (j10 != 1048575) {
            return (C0642q1.m3238w(t8, j10) & (1 << (iM3376Z >>> 20))) != 0;
        }
        int iM3387l0 = m3387l0(i10);
        long jM3348S = m3348S(iM3387l0);
        switch (m3356k0(iM3387l0)) {
            case 0:
                return Double.doubleToRawLongBits(C0642q1.m3236u(t8, jM3348S)) != 0;
            case 1:
                return Float.floatToRawIntBits(C0642q1.m3237v(t8, jM3348S)) != 0;
            case 2:
                return C0642q1.m3239x(t8, jM3348S) != 0;
            case 3:
                return C0642q1.m3239x(t8, jM3348S) != 0;
            case 4:
                return C0642q1.m3238w(t8, jM3348S) != 0;
            case 5:
                return C0642q1.m3239x(t8, jM3348S) != 0;
            case 6:
                return C0642q1.m3238w(t8, jM3348S) != 0;
            case 7:
                return C0642q1.m3231p(t8, jM3348S);
            case 8:
                Object objM3241z = C0642q1.m3241z(t8, jM3348S);
                if (objM3241z instanceof String) {
                    zEquals = ((String) objM3241z).isEmpty();
                } else {
                    if (!(objM3241z instanceof AbstractC0610g)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = AbstractC0610g.f2541b.equals(objM3241z);
                }
                break;
            case 9:
                return C0642q1.m3241z(t8, jM3348S) != null;
            case 10:
                zEquals = AbstractC0610g.f2541b.equals(C0642q1.m3241z(t8, jM3348S));
                break;
            case 11:
                return C0642q1.m3238w(t8, jM3348S) != 0;
            case 12:
                return C0642q1.m3238w(t8, jM3348S) != 0;
            case 13:
                return C0642q1.m3238w(t8, jM3348S) != 0;
            case 14:
                return C0642q1.m3239x(t8, jM3348S) != 0;
            case 15:
                return C0642q1.m3238w(t8, jM3348S) != 0;
            case 16:
                return C0642q1.m3239x(t8, jM3348S) != 0;
            case 17:
                return C0642q1.m3241z(t8, jM3348S) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m3401y(T t8, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return m3400x(t8, i10);
        }
        return (i12 & i13) != 0;
    }
}
