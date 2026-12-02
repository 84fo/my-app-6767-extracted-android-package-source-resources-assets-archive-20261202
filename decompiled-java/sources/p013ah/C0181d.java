package p013ah;

/* JADX INFO: renamed from: ah.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C0181d {
    /* JADX INFO: renamed from: a */
    public static int m537a(C0179b c0179b) {
        return m538b(c0179b, true) + m538b(c0179b, false);
    }

    /* JADX INFO: renamed from: b */
    public static int m538b(C0179b c0179b, boolean z10) {
        int iM511d = z10 ? c0179b.m511d() : c0179b.m512e();
        int iM512e = z10 ? c0179b.m512e() : c0179b.m511d();
        byte[][] bArrM510c = c0179b.m510c();
        int i10 = 0;
        for (int i11 = 0; i11 < iM511d; i11++) {
            byte b = -1;
            int i12 = 0;
            for (int i13 = 0; i13 < iM512e; i13++) {
                byte b10 = z10 ? bArrM510c[i11][i13] : bArrM510c[i13][i11];
                if (b10 == b) {
                    i12++;
                } else {
                    if (i12 >= 5) {
                        i10 += i12 - 2;
                    }
                    i12 = 1;
                    b = b10;
                }
            }
            if (i12 >= 5) {
                i10 += i12 - 2;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public static int m539c(C0179b c0179b) {
        byte[][] bArrM510c = c0179b.m510c();
        int iM512e = c0179b.m512e();
        int iM511d = c0179b.m511d();
        int i10 = 0;
        for (int i11 = 0; i11 < iM511d - 1; i11++) {
            byte[] bArr = bArrM510c[i11];
            int i12 = 0;
            while (i12 < iM512e - 1) {
                byte b = bArr[i12];
                int i13 = i12 + 1;
                if (b == bArr[i13]) {
                    byte[] bArr2 = bArrM510c[i11 + 1];
                    if (b == bArr2[i12] && b == bArr2[i13]) {
                        i10++;
                    }
                }
                i12 = i13;
            }
        }
        return i10 * 3;
    }

    /* JADX INFO: renamed from: d */
    public static int m540d(C0179b c0179b) {
        byte[][] bArrM510c = c0179b.m510c();
        int iM512e = c0179b.m512e();
        int iM511d = c0179b.m511d();
        int i10 = 0;
        for (int i11 = 0; i11 < iM511d; i11++) {
            for (int i12 = 0; i12 < iM512e; i12++) {
                byte[] bArr = bArrM510c[i11];
                int i13 = i12 + 6;
                if (i13 < iM512e && bArr[i12] == 1 && bArr[i12 + 1] == 0 && bArr[i12 + 2] == 1 && bArr[i12 + 3] == 1 && bArr[i12 + 4] == 1 && bArr[i12 + 5] == 0 && bArr[i13] == 1 && (m543g(bArr, i12 - 4, i12) || m543g(bArr, i12 + 7, i12 + 11))) {
                    i10++;
                }
                int i14 = i11 + 6;
                if (i14 < iM511d && bArrM510c[i11][i12] == 1 && bArrM510c[i11 + 1][i12] == 0 && bArrM510c[i11 + 2][i12] == 1 && bArrM510c[i11 + 3][i12] == 1 && bArrM510c[i11 + 4][i12] == 1 && bArrM510c[i11 + 5][i12] == 0 && bArrM510c[i14][i12] == 1 && (m544h(bArrM510c, i12, i11 - 4, i11) || m544h(bArrM510c, i12, i11 + 7, i11 + 11))) {
                    i10++;
                }
            }
        }
        return i10 * 40;
    }

    /* JADX INFO: renamed from: e */
    public static int m541e(C0179b c0179b) {
        byte[][] bArrM510c = c0179b.m510c();
        int iM512e = c0179b.m512e();
        int iM511d = c0179b.m511d();
        int i10 = 0;
        for (int i11 = 0; i11 < iM511d; i11++) {
            byte[] bArr = bArrM510c[i11];
            for (int i12 = 0; i12 < iM512e; i12++) {
                if (bArr[i12] == 1) {
                    i10++;
                }
            }
        }
        int iM511d2 = c0179b.m511d() * c0179b.m512e();
        return ((Math.abs((i10 * 2) - iM511d2) * 10) / iM511d2) * 10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[RETURN] */
    /* JADX INFO: renamed from: f */
    public static boolean m542f(int i10, int i11, int i12) {
        int i13;
        int i14;
        switch (i10) {
            case 0:
                i12 += i11;
                i13 = i12 & 1;
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 1:
                i13 = i12 & 1;
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 2:
                i13 = i11 % 3;
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 3:
                i13 = (i12 + i11) % 3;
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 4:
                i12 /= 2;
                i11 /= 3;
                i12 += i11;
                i13 = i12 & 1;
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 5:
                int i15 = i12 * i11;
                i13 = (i15 & 1) + (i15 % 3);
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 6:
                int i16 = i12 * i11;
                i14 = (i16 & 1) + (i16 % 3);
                i13 = i14 & 1;
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 7:
                i14 = ((i12 * i11) % 3) + ((i12 + i11) & 1);
                i13 = i14 & 1;
                if (i13 == 0) {
                    return true;
                }
                return false;
            default:
                throw new IllegalArgumentException("Invalid mask pattern: " + i10);
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m543g(byte[] bArr, int i10, int i11) {
        if (i10 < 0 || bArr.length < i11) {
            return false;
        }
        while (i10 < i11) {
            if (bArr[i10] == 1) {
                return false;
            }
            i10++;
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m544h(byte[][] bArr, int i10, int i11, int i12) {
        if (i11 < 0 || bArr.length < i12) {
            return false;
        }
        while (i11 < i12) {
            if (bArr[i11][i10] == 1) {
                return false;
            }
            i11++;
        }
        return true;
    }
}
