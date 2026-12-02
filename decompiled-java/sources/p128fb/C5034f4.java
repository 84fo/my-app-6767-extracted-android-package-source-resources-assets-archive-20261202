package p128fb;

import java.io.IOException;
import java.io.InputStream;
import java.util.TreeMap;

/* JADX INFO: renamed from: fb.f4 */
/* JADX INFO: loaded from: classes.dex */
public final class C5034f4 {
    /* JADX INFO: renamed from: a */
    public static final AbstractC5028e4 m23912a(InputStream inputStream, C5046h4 c5046h4) {
        try {
            return m23913b(inputStream, c5046h4);
        } finally {
            try {
                c5046h4.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC5028e4 m23913b(InputStream inputStream, C5046h4 c5046h4) throws C5147y3 {
        try {
            C5040g4 c5040g4M23940d = c5046h4.m23940d();
            if (c5040g4M23940d == null) {
                throw new C5147y3("Parser being asked to parse an empty input stream");
            }
            try {
                byte bM23922a = c5040g4M23940d.m23922a();
                byte bM23923b = c5040g4M23940d.m23923b();
                int i10 = 0;
                if (bM23923b == -128) {
                    long jM23937a = c5046h4.m23937a();
                    if (jM23937a > 1000) {
                        throw new C5147y3("Parser being asked to read a large CBOR array");
                    }
                    m23914c(bM23922a, jM23937a, inputStream, c5046h4);
                    AbstractC5028e4[] abstractC5028e4Arr = new AbstractC5028e4[(int) jM23937a];
                    while (i10 < jM23937a) {
                        abstractC5028e4Arr[i10] = m23913b(inputStream, c5046h4);
                        i10++;
                    }
                    return new C5129v3(AbstractC5025e1.m23891i(abstractC5028e4Arr));
                }
                if (bM23923b != -96) {
                    if (bM23923b == -64) {
                        throw new C5147y3("Tags are currently unsupported");
                    }
                    if (bM23923b == -32) {
                        return new C5135w3(c5046h4.m23942f());
                    }
                    if (bM23923b == 0 || bM23923b == 32) {
                        long jM23938b = c5046h4.m23938b();
                        m23914c(bM23922a, jM23938b > 0 ? jM23938b : ~jM23938b, inputStream, c5046h4);
                        return new C5152z3(jM23938b);
                    }
                    if (bM23923b == 64) {
                        byte[] bArrM23943g = c5046h4.m23943g();
                        int length = bArrM23943g.length;
                        m23914c(bM23922a, length, inputStream, c5046h4);
                        return new C5141x3(AbstractC5075m3.m23992m(bArrM23943g, 0, length));
                    }
                    if (bM23923b == 96) {
                        String strM23941e = c5046h4.m23941e();
                        m23914c(bM23922a, strM23941e.length(), inputStream, c5046h4);
                        return new C5016c4(strM23941e);
                    }
                    throw new C5147y3("Unidentifiable major type: " + c5040g4M23940d.m23924c());
                }
                long jM23939c = c5046h4.m23939c();
                if (jM23939c > 1000) {
                    throw new C5147y3("Parser being asked to read a large CBOR map");
                }
                m23914c(bM23922a, jM23939c, inputStream, c5046h4);
                int i11 = (int) jM23939c;
                C5004a4[] c5004a4Arr = new C5004a4[i11];
                AbstractC5028e4 abstractC5028e4 = null;
                int i12 = 0;
                while (i12 < jM23939c) {
                    AbstractC5028e4 abstractC5028e4M23913b = m23913b(inputStream, c5046h4);
                    if (abstractC5028e4 != null && abstractC5028e4M23913b.compareTo(abstractC5028e4) <= 0) {
                        throw new C5123u3(String.format("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: %s\nCurrent key: %s", abstractC5028e4.toString(), abstractC5028e4M23913b.toString()));
                    }
                    c5004a4Arr[i12] = new C5004a4(abstractC5028e4M23913b, m23913b(inputStream, c5046h4));
                    i12++;
                    abstractC5028e4 = abstractC5028e4M23913b;
                }
                TreeMap treeMap = new TreeMap();
                while (i10 < i11) {
                    C5004a4 c5004a4 = c5004a4Arr[i10];
                    if (treeMap.containsKey(c5004a4.m23868a())) {
                        throw new C5123u3("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put(c5004a4.m23868a(), c5004a4.m23869b());
                    i10++;
                }
                return new C5010b4(C5067l1.m23972e(treeMap));
            } catch (IOException e10) {
                e = e10;
                throw new C5147y3("Error in decoding CborValue from bytes", e);
            } catch (RuntimeException e11) {
                e = e11;
                throw new C5147y3("Error in decoding CborValue from bytes", e);
            }
        } catch (IOException e12) {
            throw new C5147y3("Error in decoding CborValue from bytes", e12);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m23914c(byte b, long j10, InputStream inputStream, C5046h4 c5046h4) throws C5123u3 {
        switch (b) {
            case 24:
                if (j10 >= 24) {
                    return;
                }
                throw new C5123u3("Integer value " + j10 + " after add info could have been represented in 0 additional bytes, but used 1");
            case 25:
                if (j10 >= 256) {
                    return;
                }
                throw new C5123u3("Integer value " + j10 + " after add info could have been represented in 0-1 additional bytes, but used 2");
            case 26:
                if (j10 >= 65536) {
                    return;
                }
                throw new C5123u3("Integer value " + j10 + " after add info could have been represented in 0-2 additional bytes, but used 4");
            case 27:
                if (j10 >= 4294967296L) {
                    return;
                }
                throw new C5123u3("Integer value " + j10 + " after add info could have been represented in 0-4 additional bytes, but used 8");
            default:
                return;
        }
    }
}
