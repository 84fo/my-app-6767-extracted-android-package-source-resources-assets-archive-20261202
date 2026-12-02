package p038c2;

import java.util.ArrayList;
import p609z1.C13640b;
import p609z1.C13642d;
import p609z1.C13647i;

/* JADX INFO: renamed from: c2.b */
/* JADX INFO: loaded from: classes.dex */
public class C1443b {
    /* JADX WARN: Code duplicated, block: B:100:0x016d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0173  */
    /* JADX WARN: Code duplicated, block: B:104:0x0194  */
    /* JADX WARN: Code duplicated, block: B:16:0x0033 A[PHI: r15 r16
      0x0033: PHI (r15v26 boolean) = (r15v1 boolean), (r15v28 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0033: PHI (r16v5 boolean) = (r16v1 boolean), (r16v7 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[PHI: r15 r16
      0x0035: PHI (r15v3 boolean) = (r15v1 boolean), (r15v28 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0035: PHI (r16v3 boolean) = (r16v1 boolean), (r16v7 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:218:0x038a  */
    /* JADX WARN: Code duplicated, block: B:289:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:292:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:293:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:296:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:297:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:299:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:301:0x04da  */
    /* JADX WARN: Code duplicated, block: B:304:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:317:0x038b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x016a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [z1.d] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [z1.d] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [c2.e] */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r5v17, types: [z1.i] */
    /* JADX INFO: renamed from: a */
    public static void m7734a(C1447f c1447f, C13642d c13642d, int i10, int i11, C1444c c1444c) {
        boolean z10;
        boolean z11;
        boolean z12;
        float f10;
        ?? r10;
        C1445d c1445d;
        C13647i c13647i;
        C13647i c13647i2;
        int i12;
        C1445d c1445d2;
        C13647i c13647i3;
        int i13;
        C1445d[] c1445dArr;
        int i14;
        C1445d c1445d3;
        C1445d c1445d4;
        C13647i c13647i4;
        C1445d c1445d5;
        Object obj;
        int size;
        C1445d c1445d6;
        int i15;
        int i16 = i10;
        C1446e c1446e = c1444c.f5950a;
        C1446e c1446e2 = c1444c.f5952c;
        C1446e c1446e3 = c1444c.f5951b;
        C1446e c1446e4 = c1444c.f5953d;
        C1446e c1446e5 = c1444c.f5954e;
        float f11 = c1444c.f5960k;
        boolean z13 = c1447f.f6027Z[i16] == C1446e.b.WRAP_CONTENT;
        if (i16 == 0) {
            int i17 = c1446e5.f6079z0;
            z10 = i17 == 0;
            z11 = i17 == 1;
            if (i17 == 2) {
                z12 = true;
            } else {
                z12 = false;
            }
        } else {
            int i18 = c1446e5.f5993A0;
            z10 = i18 == 0;
            z11 = i18 == 1;
            if (i18 == 2) {
                z12 = true;
            } else {
                z12 = false;
            }
        }
        ?? r14 = c1446e;
        boolean z14 = false;
        while (true) {
            f10 = f11;
            Object obj2 = null;
            if (z14) {
                break;
            }
            C1445d c1445d7 = r14.f6024W[i11];
            int i19 = z12 ? 1 : 4;
            int iM7744f = c1445d7.m7744f();
            C1446e.b bVar = r14.f6027Z[i16];
            boolean z15 = z13;
            C1446e.b bVar2 = C1446e.b.MATCH_CONSTRAINT;
            boolean z16 = bVar == bVar2 && r14.f6076y[i16] == 0;
            boolean z17 = z12;
            C1445d c1445d8 = c1445d7.f5977f;
            if (c1445d8 != null && r14 != c1446e) {
                iM7744f += c1445d8.m7744f();
            }
            int i20 = iM7744f;
            if (z17 && r14 != c1446e && r14 != c1446e3) {
                i19 = 8;
            }
            boolean z18 = z16;
            C1445d c1445d9 = c1445d7.f5977f;
            if (c1445d9 != null) {
                if (r14 == c1446e3) {
                    c13642d.m51967h(c1445d7.f5980i, c1445d9.f5980i, i20, 6);
                } else {
                    c13642d.m51967h(c1445d7.f5980i, c1445d9.f5980i, i20, 8);
                }
                if (z18 && !z17) {
                    i19 = 5;
                }
                c13642d.m51964e(c1445d7.f5980i, c1445d7.f5977f.f5980i, i20, (r14 == c1446e3 && z17 && r14.m7830h0(i16)) ? 5 : i19);
            } else {
                z14 = z14;
                z10 = z10;
            }
            if (z15) {
                if (r14.m7803V() == 8 || r14.f6027Z[i16] != bVar2) {
                    i15 = 0;
                } else {
                    C1445d[] c1445dArr2 = r14.f6024W;
                    i15 = 0;
                    c13642d.m51967h(c1445dArr2[i11 + 1].f5980i, c1445dArr2[i11].f5980i, 0, 5);
                }
                c13642d.m51967h(r14.f6024W[i11].f5980i, c1447f.f6024W[i11].f5980i, i15, 8);
            }
            C1445d c1445d10 = r14.f6024W[i11 + 1].f5977f;
            if (c1445d10 != null) {
                C1446e c1446e6 = c1445d10.f5975d;
                C1445d c1445d11 = c1446e6.f6024W[i11].f5977f;
                if (c1445d11 != null && c1445d11.f5975d == r14) {
                    obj2 = c1446e6;
                }
            }
            if (obj2 != null) {
                r14 = obj2;
                z14 = z14;
            } else {
                z14 = true;
            }
            f11 = f10;
            z13 = z15;
            z12 = z17;
            z10 = z10;
            r14 = r14;
        }
        boolean z19 = z13;
        boolean z20 = z12;
        boolean z21 = z10;
        if (c1446e4 != null) {
            int i21 = i11 + 1;
            if (c1446e2.f6024W[i21].f5977f != null) {
                C1445d c1445d12 = c1446e4.f6024W[i21];
                if (c1446e4.f6027Z[i16] == C1446e.b.MATCH_CONSTRAINT && c1446e4.f6076y[i16] == 0 && !z20) {
                    C1445d c1445d13 = c1445d12.f5977f;
                    if (c1445d13.f5975d == c1447f) {
                        c13642d.m51964e(c1445d12.f5980i, c1445d13.f5980i, -c1445d12.m7744f(), 5);
                    } else if (z20) {
                        c1445d6 = c1445d12.f5977f;
                        if (c1445d6.f5975d == c1447f) {
                            c13642d.m51964e(c1445d12.f5980i, c1445d6.f5980i, -c1445d12.m7744f(), 4);
                        }
                    }
                } else if (z20) {
                    c1445d6 = c1445d12.f5977f;
                    if (c1445d6.f5975d == c1447f) {
                        c13642d.m51964e(c1445d12.f5980i, c1445d6.f5980i, -c1445d12.m7744f(), 4);
                    }
                }
                c13642d.m51969j(c1445d12.f5980i, c1446e2.f6024W[i21].f5977f.f5980i, -c1445d12.m7744f(), 6);
            }
        }
        if (z19) {
            int i22 = i11 + 1;
            C13647i c13647i5 = c1447f.f6024W[i22].f5980i;
            C1445d c1445d14 = c1446e2.f6024W[i22];
            c13642d.m51967h(c13647i5, c1445d14.f5980i, c1445d14.m7744f(), 8);
        }
        ArrayList<C1446e> arrayList = c1444c.f5957h;
        if (arrayList != null && (size = arrayList.size()) > 1) {
            float f12 = (!c1444c.f5967r || c1444c.f5969t) ? f10 : c1444c.f5959j;
            float f13 = 0.0f;
            float f14 = 0.0f;
            C1446e c1446e7 = null;
            int i23 = 0;
            while (i23 < size) {
                C1446e c1446e8 = arrayList.get(i23);
                float f15 = c1446e8.f5999D0[i16];
                if (f15 < f13) {
                    if (c1444c.f5969t) {
                        C1445d[] c1445dArr3 = c1446e8.f6024W;
                        f13 = f13;
                        c13642d.m51964e(c1445dArr3[i11 + 1].f5980i, c1445dArr3[i11].f5980i, 0, 4);
                    } else {
                        f15 = 1.0f;
                    }
                    arrayList = arrayList;
                    i23++;
                    f13 = f13;
                    arrayList = arrayList;
                }
                float f16 = f15;
                if (f16 == f13) {
                    C1445d[] c1445dArr4 = c1446e8.f6024W;
                    c13642d.m51964e(c1445dArr4[i11 + 1].f5980i, c1445dArr4[i11].f5980i, 0, 8);
                    arrayList = arrayList;
                } else {
                    if (c1446e7 != null) {
                        C1445d[] c1445dArr5 = c1446e7.f6024W;
                        C13647i c13647i6 = c1445dArr5[i11].f5980i;
                        int i24 = i11 + 1;
                        C13647i c13647i7 = c1445dArr5[i24].f5980i;
                        C1445d[] c1445dArr6 = c1446e8.f6024W;
                        C13647i c13647i8 = c1445dArr6[i11].f5980i;
                        C13647i c13647i9 = c1445dArr6[i24].f5980i;
                        C13640b c13640bM51977r = c13642d.m51977r();
                        c13640bM51977r.m51938l(f14, f12, f16, c13647i6, c13647i7, c13647i8, c13647i9);
                        c13642d.m51963d(c13640bM51977r);
                    }
                    c1446e7 = c1446e8;
                    f14 = f16;
                }
                i23++;
                f13 = f13;
                arrayList = arrayList;
            }
        }
        if (c1446e3 != null && (c1446e3 == c1446e4 || z20)) {
            C1445d c1445d15 = c1446e.f6024W[i11];
            int i25 = i11 + 1;
            C1445d c1445d16 = c1446e2.f6024W[i25];
            C1445d c1445d17 = c1445d15.f5977f;
            C13647i c13647i10 = c1445d17 != null ? c1445d17.f5980i : null;
            C1445d c1445d18 = c1445d16.f5977f;
            C13647i c13647i11 = c1445d18 != null ? c1445d18.f5980i : null;
            C1445d c1445d19 = c1446e3.f6024W[i11];
            if (c1446e4 != null) {
                c1445d16 = c1446e4.f6024W[i25];
            }
            if (c13647i10 != null && c13647i11 != null) {
                c13642d.m51962c(c1445d19.f5980i, c13647i10, c1445d19.m7744f(), i16 == 0 ? c1446e5.f6057o0 : c1446e5.f6059p0, c13647i11, c1445d16.f5980i, c1445d16.m7744f(), 7);
            }
        } else {
            if (!z21 || c1446e3 == null) {
                if (z11 && c1446e3 != null) {
                    int i26 = c1444c.f5959j;
                    boolean z22 = i26 > 0 && c1444c.f5958i == i26;
                    C1446e c1446e9 = c1446e3;
                    C1446e c1446e10 = c1446e9;
                    while (c1446e9 != null) {
                        C1446e c1446e11 = c1446e9.f6003F0[i10];
                        while (c1446e11 != null && c1446e11.m7803V() == 8) {
                            c1446e11 = c1446e11.f6003F0[i10];
                        }
                        if (c1446e9 != c1446e3 && c1446e9 != c1446e4 && c1446e11 != null) {
                            if (c1446e11 == c1446e4) {
                                c1446e11 = null;
                            }
                            C1445d c1445d20 = c1446e9.f6024W[i11];
                            C13647i c13647i12 = c1445d20.f5980i;
                            C1445d c1445d21 = c1445d20.f5977f;
                            if (c1445d21 != null) {
                                C13647i c13647i13 = c1445d21.f5980i;
                            }
                            int i27 = i11 + 1;
                            C13647i c13647i14 = c1446e10.f6024W[i27].f5980i;
                            int iM7744f2 = c1445d20.m7744f();
                            int iM7744f3 = c1446e9.f6024W[i27].m7744f();
                            if (c1446e11 != null) {
                                c1445d = c1446e11.f6024W[i11];
                                c13647i = c1445d.f5980i;
                                C1445d c1445d22 = c1445d.f5977f;
                                c13647i2 = c1445d22 != null ? c1445d22.f5980i : null;
                            } else {
                                c1445d = c1446e4.f6024W[i11];
                                c13647i = c1445d != null ? c1445d.f5980i : null;
                                c13647i2 = c1446e9.f6024W[i27].f5980i;
                            }
                            if (c1445d != null) {
                                iM7744f3 += c1445d.m7744f();
                            }
                            int iM7744f4 = iM7744f2 + c1446e10.f6024W[i27].m7744f();
                            int i28 = z22 ? 8 : 4;
                            if (c13647i12 != null && c13647i14 != null && c13647i != null && c13647i2 != null) {
                                c13642d.m51962c(c13647i12, c13647i14, iM7744f4, 0.5f, c13647i, c13647i2, iM7744f3, i28);
                            }
                            c1446e11 = c1446e11;
                        }
                        if (c1446e9.m7803V() != 8) {
                            c1446e10 = c1446e9;
                        }
                        c1446e9 = c1446e11;
                    }
                    C1445d c1445d23 = c1446e3.f6024W[i11];
                    C1445d c1445d24 = c1446e.f6024W[i11].f5977f;
                    int i29 = i11 + 1;
                    C1445d c1445d25 = c1446e4.f6024W[i29];
                    C1445d c1445d26 = c1446e2.f6024W[i29].f5977f;
                    if (c1445d24 == null) {
                        r10 = c13642d;
                    } else {
                        if (c1446e3 != c1446e4) {
                            c13642d.m51964e(c1445d23.f5980i, c1445d24.f5980i, c1445d23.m7744f(), 5);
                        } else if (c1445d26 != null) {
                            C13642d c13642d2 = c13642d;
                            c13642d2.m51962c(c1445d23.f5980i, c1445d24.f5980i, c1445d23.m7744f(), 0.5f, c1445d25.f5980i, c1445d26.f5980i, c1445d25.m7744f(), 5);
                            r10 = c13642d2;
                        }
                        r10 = c13642d;
                    }
                    if (c1445d26 != null && c1446e3 != c1446e4) {
                        r10.m51964e(c1445d25.f5980i, c1445d26.f5980i, -c1445d25.m7744f(), 5);
                    }
                }
                if ((z21 && !z11) || c1446e3 == null || c1446e3 == c1446e4) {
                    return;
                }
                c1445dArr = c1446e3.f6024W;
                C1445d c1445d27 = c1445dArr[i11];
                if (c1446e4 == null) {
                    c1446e4 = c1446e3;
                }
                i14 = i11 + 1;
                c1445d3 = c1446e4.f6024W[i14];
                c1445d4 = c1445d27.f5977f;
                if (c1445d4 != null) {
                    c13647i4 = c1445d4.f5980i;
                } else {
                    c13647i4 = null;
                }
                c1445d5 = c1445d3.f5977f;
                if (c1445d5 != null) {
                    obj = c1445d5.f5980i;
                } else {
                    obj = null;
                }
                if (c1446e2 != c1446e4) {
                    C1445d c1445d28 = c1446e2.f6024W[i14].f5977f;
                    obj = c1445d28 != null ? c1445d28.f5980i : null;
                }
                if (c1446e3 == c1446e4) {
                    c1445d3 = c1445dArr[i14];
                }
                if (c13647i4 != null || obj == null) {
                }
                r10.m51962c(c1445d27.f5980i, c13647i4, c1445d27.m7744f(), 0.5f, obj, c1445d3.f5980i, c1446e4.f6024W[i14].m7744f(), 5);
                return;
            }
            int i30 = c1444c.f5959j;
            boolean z23 = i30 > 0 && c1444c.f5958i == i30;
            C1446e c1446e12 = c1446e3;
            C1446e c1446e13 = c1446e12;
            while (c1446e12 != null) {
                C1446e c1446e14 = c1446e12.f6003F0[i16];
                while (true) {
                    if (c1446e14 == null) {
                        i12 = 8;
                        break;
                    }
                    i12 = 8;
                    if (c1446e14.m7803V() != 8) {
                        break;
                    } else {
                        c1446e14 = c1446e14.f6003F0[i16];
                    }
                }
                if (c1446e14 != null || c1446e12 == c1446e4) {
                    C1445d c1445d29 = c1446e12.f6024W[i11];
                    C13647i c13647i15 = c1445d29.f5980i;
                    C1445d c1445d30 = c1445d29.f5977f;
                    C13647i c13647i16 = c1445d30 != null ? c1445d30.f5980i : null;
                    if (c1446e13 != c1446e12) {
                        c13647i16 = c1446e13.f6024W[i11 + 1].f5980i;
                    } else if (c1446e12 == c1446e3) {
                        C1445d c1445d31 = c1446e.f6024W[i11].f5977f;
                        c13647i16 = c1445d31 != null ? c1445d31.f5980i : null;
                    }
                    int iM7744f5 = c1445d29.m7744f();
                    int i31 = i11 + 1;
                    int iM7744f6 = c1446e12.f6024W[i31].m7744f();
                    if (c1446e14 != null) {
                        c1445d2 = c1446e14.f6024W[i11];
                        c13647i3 = c1445d2.f5980i;
                    } else {
                        c1445d2 = c1446e2.f6024W[i31].f5977f;
                        c13647i3 = c1445d2 != null ? c1445d2.f5980i : null;
                    }
                    C13647i c13647i17 = c1446e12.f6024W[i31].f5980i;
                    if (c1445d2 != null) {
                        iM7744f6 += c1445d2.m7744f();
                    }
                    int iM7744f7 = iM7744f5 + c1446e13.f6024W[i31].m7744f();
                    if (c13647i15 == null || c13647i16 == null || c13647i3 == null || c13647i17 == null) {
                        i13 = 8;
                    } else {
                        if (c1446e12 == c1446e3) {
                            iM7744f7 = c1446e3.f6024W[i11].m7744f();
                        }
                        if (c1446e12 == c1446e4) {
                            iM7744f6 = c1446e4.f6024W[i31].m7744f();
                        }
                        c1446e14 = c1446e14;
                        i13 = 8;
                        c13642d.m51962c(c13647i15, c13647i16, iM7744f7, 0.5f, c13647i3, c13647i17, iM7744f6, z23 ? 8 : 5);
                    }
                    if (c1446e12.m7803V() != i13) {
                        c1446e13 = c1446e12;
                    }
                    i16 = i10;
                    c1446e12 = c1446e14;
                } else {
                    i13 = i12;
                }
                if (c1446e12.m7803V() != i13) {
                    c1446e13 = c1446e12;
                }
                i16 = i10;
                c1446e12 = c1446e14;
            }
        }
        r10 = c13642d;
        if (z21) {
        }
        c1445dArr = c1446e3.f6024W;
        C1445d c1445d210 = c1445dArr[i11];
        if (c1446e4 == null) {
            c1446e4 = c1446e3;
        }
        i14 = i11 + 1;
        c1445d3 = c1446e4.f6024W[i14];
        c1445d4 = c1445d210.f5977f;
        if (c1445d4 != null) {
            c13647i4 = c1445d4.f5980i;
        } else {
            c13647i4 = null;
        }
        c1445d5 = c1445d3.f5977f;
        if (c1445d5 != null) {
            obj = c1445d5.f5980i;
        } else {
            obj = null;
        }
        if (c1446e2 != c1446e4) {
            C1445d c1445d211 = c1446e2.f6024W[i14].f5977f;
            obj = c1445d211 != null ? c1445d211.f5980i : null;
        }
        if (c1446e3 == c1446e4) {
            c1445d3 = c1445dArr[i14];
        }
        if (c13647i4 != null) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m7735b(C1447f c1447f, C13642d c13642d, ArrayList<C1446e> arrayList, int i10) {
        int i11;
        C1444c[] c1444cArr;
        int i12;
        if (i10 == 0) {
            i11 = c1447f.f6096W0;
            c1444cArr = c1447f.f6099Z0;
            i12 = 0;
        } else {
            i11 = c1447f.f6097X0;
            c1444cArr = c1447f.f6098Y0;
            i12 = 2;
        }
        for (int i13 = 0; i13 < i11; i13++) {
            C1444c c1444c = c1444cArr[i13];
            c1444c.m7737a();
            if (arrayList == null || arrayList.contains(c1444c.f5950a)) {
                m7734a(c1447f, c13642d, i10, i12, c1444c);
            }
        }
    }
}
