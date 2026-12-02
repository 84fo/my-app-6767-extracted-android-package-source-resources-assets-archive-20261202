package ye;

import java.lang.reflect.Array;
import java.math.BigInteger;

/* JADX INFO: renamed from: ye.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C13209f {

    /* JADX INFO: renamed from: a */
    public static final long[] f48386a;

    /* JADX INFO: renamed from: b */
    public static final long[] f48387b;

    /* JADX INFO: renamed from: c */
    public static final long[] f48388c;

    /* JADX INFO: renamed from: d */
    public static final C13207e.a[][] f48389d;

    /* JADX INFO: renamed from: e */
    public static final C13207e.a[] f48390e;

    /* JADX INFO: renamed from: f */
    public static final BigInteger f48391f;

    /* JADX INFO: renamed from: g */
    public static final BigInteger f48392g;

    /* JADX INFO: renamed from: h */
    public static final BigInteger f48393h;

    /* JADX INFO: renamed from: i */
    public static final BigInteger f48394i;

    /* JADX INFO: renamed from: ye.f$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public BigInteger f48395a;

        /* JADX INFO: renamed from: b */
        public BigInteger f48396b;

        public b() {
        }
    }

    static {
        BigInteger bigIntegerSubtract = BigInteger.valueOf(2L).pow(255).subtract(BigInteger.valueOf(19L));
        f48391f = bigIntegerSubtract;
        BigInteger bigIntegerMod = BigInteger.valueOf(-121665L).multiply(BigInteger.valueOf(121666L).modInverse(bigIntegerSubtract)).mod(bigIntegerSubtract);
        f48392g = bigIntegerMod;
        BigInteger bigIntegerMod2 = BigInteger.valueOf(2L).multiply(bigIntegerMod).mod(bigIntegerSubtract);
        f48393h = bigIntegerMod2;
        BigInteger bigIntegerModPow = BigInteger.valueOf(2L).modPow(bigIntegerSubtract.subtract(BigInteger.ONE).divide(BigInteger.valueOf(4L)), bigIntegerSubtract);
        f48394i = bigIntegerModPow;
        b bVar = new b();
        bVar.f48396b = BigInteger.valueOf(4L).multiply(BigInteger.valueOf(5L).modInverse(bigIntegerSubtract)).mod(bigIntegerSubtract);
        bVar.f48395a = m50465c(bVar.f48396b);
        f48386a = C13215i.m50504c(m50466d(bigIntegerMod));
        f48387b = C13215i.m50504c(m50466d(bigIntegerMod2));
        f48388c = C13215i.m50504c(m50466d(bigIntegerModPow));
        f48389d = (C13207e.a[][]) Array.newInstance((Class<?>) C13207e.a.class, 32, 8);
        b bVarM50463a = bVar;
        for (int i10 = 0; i10 < 32; i10++) {
            b bVarM50463a2 = bVarM50463a;
            for (int i11 = 0; i11 < 8; i11++) {
                f48389d[i10][i11] = m50464b(bVarM50463a2);
                bVarM50463a2 = m50463a(bVarM50463a2, bVarM50463a);
            }
            for (int i12 = 0; i12 < 8; i12++) {
                bVarM50463a = m50463a(bVarM50463a, bVarM50463a);
            }
        }
        b bVarM50463a3 = m50463a(bVar, bVar);
        f48390e = new C13207e.a[8];
        for (int i13 = 0; i13 < 8; i13++) {
            f48390e[i13] = m50464b(bVar);
            bVar = m50463a(bVar, bVarM50463a3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m50463a(b bVar, b bVar2) {
        b bVar3 = new b();
        BigInteger bigIntegerMultiply = f48392g.multiply(bVar.f48395a.multiply(bVar2.f48395a).multiply(bVar.f48396b).multiply(bVar2.f48396b));
        BigInteger bigInteger = f48391f;
        BigInteger bigIntegerMod = bigIntegerMultiply.mod(bigInteger);
        BigInteger bigIntegerAdd = bVar.f48395a.multiply(bVar2.f48396b).add(bVar2.f48395a.multiply(bVar.f48396b));
        BigInteger bigInteger2 = BigInteger.ONE;
        bVar3.f48395a = bigIntegerAdd.multiply(bigInteger2.add(bigIntegerMod).modInverse(bigInteger)).mod(bigInteger);
        bVar3.f48396b = bVar.f48396b.multiply(bVar2.f48396b).add(bVar.f48395a.multiply(bVar2.f48395a)).multiply(bigInteger2.subtract(bigIntegerMod).modInverse(bigInteger)).mod(bigInteger);
        return bVar3;
    }

    /* JADX INFO: renamed from: b */
    public static C13207e.a m50464b(b bVar) {
        BigInteger bigIntegerAdd = bVar.f48396b.add(bVar.f48395a);
        BigInteger bigInteger = f48391f;
        return new C13207e.a(C13215i.m50504c(m50466d(bigIntegerAdd.mod(bigInteger))), C13215i.m50504c(m50466d(bVar.f48396b.subtract(bVar.f48395a).mod(bigInteger))), C13215i.m50504c(m50466d(f48393h.multiply(bVar.f48395a).multiply(bVar.f48396b).mod(bigInteger))));
    }

    /* JADX INFO: renamed from: c */
    public static BigInteger m50465c(BigInteger bigInteger) {
        BigInteger bigIntegerPow = bigInteger.pow(2);
        BigInteger bigInteger2 = BigInteger.ONE;
        BigInteger bigIntegerSubtract = bigIntegerPow.subtract(bigInteger2);
        BigInteger bigIntegerAdd = f48392g.multiply(bigInteger.pow(2)).add(bigInteger2);
        BigInteger bigInteger3 = f48391f;
        BigInteger bigIntegerMultiply = bigIntegerSubtract.multiply(bigIntegerAdd.modInverse(bigInteger3));
        BigInteger bigIntegerModPow = bigIntegerMultiply.modPow(bigInteger3.add(BigInteger.valueOf(3L)).divide(BigInteger.valueOf(8L)), bigInteger3);
        if (!bigIntegerModPow.pow(2).subtract(bigIntegerMultiply).mod(bigInteger3).equals(BigInteger.ZERO)) {
            bigIntegerModPow = bigIntegerModPow.multiply(f48394i).mod(bigInteger3);
        }
        return bigIntegerModPow.testBit(0) ? bigInteger3.subtract(bigIntegerModPow) : bigIntegerModPow;
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m50466d(BigInteger bigInteger) {
        byte[] bArr = new byte[32];
        byte[] byteArray = bigInteger.toByteArray();
        System.arraycopy(byteArray, 0, bArr, 32 - byteArray.length, byteArray.length);
        for (int i10 = 0; i10 < 16; i10++) {
            byte b10 = bArr[i10];
            int i11 = 31 - i10;
            bArr[i10] = bArr[i11];
            bArr[i11] = b10;
        }
        return bArr;
    }
}
