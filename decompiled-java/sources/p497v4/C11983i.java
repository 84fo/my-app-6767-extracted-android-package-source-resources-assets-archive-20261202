package p497v4;

import androidx.annotation.NonNull;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: v4.i */
/* JADX INFO: loaded from: classes.dex */
public class C11983i {

    /* JADX INFO: renamed from: a */
    public static final byte[] f43978a = {112, 114, 111, 0};

    /* JADX INFO: renamed from: b */
    public static final byte[] f43979b = {112, 114, 109, 0};

    /* JADX INFO: renamed from: A */
    public static void m46466A(@NonNull byte[] bArr, int i10, int i11, @NonNull C11976b c11976b) {
        int iM46495m = m46495m(i10, i11, c11976b.f43961g);
        int i12 = iM46495m / 8;
        bArr[i12] = (byte) ((1 << (iM46495m % 8)) | bArr[i12]);
    }

    /* JADX INFO: renamed from: B */
    public static void m46467B(@NonNull InputStream inputStream) {
        C11977c.m46453h(inputStream);
        int iM46455j = C11977c.m46455j(inputStream);
        if (iM46455j == 6 || iM46455j == 7) {
            return;
        }
        while (iM46455j > 0) {
            C11977c.m46455j(inputStream);
            for (int iM46455j2 = C11977c.m46455j(inputStream); iM46455j2 > 0; iM46455j2--) {
                C11977c.m46453h(inputStream);
            }
            iM46455j--;
        }
    }

    /* JADX INFO: renamed from: C */
    public static boolean m46468C(@NonNull OutputStream outputStream, @NonNull byte[] bArr, @NonNull C11976b[] c11976bArr) throws IOException {
        if (Arrays.equals(bArr, C11984j.f43980a)) {
            m46481P(outputStream, c11976bArr);
            return true;
        }
        if (Arrays.equals(bArr, C11984j.f43981b)) {
            m46480O(outputStream, c11976bArr);
            return true;
        }
        if (Arrays.equals(bArr, C11984j.f43983d)) {
            m46478M(outputStream, c11976bArr);
            return true;
        }
        if (Arrays.equals(bArr, C11984j.f43982c)) {
            m46479N(outputStream, c11976bArr);
            return true;
        }
        if (!Arrays.equals(bArr, C11984j.f43984e)) {
            return false;
        }
        m46477L(outputStream, c11976bArr);
        return true;
    }

    /* JADX INFO: renamed from: D */
    public static void m46469D(@NonNull OutputStream outputStream, @NonNull C11976b c11976b) throws IOException {
        int[] iArr = c11976b.f43962h;
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = iArr[i10];
            C11977c.m46461p(outputStream, i12 - i11);
            i10++;
            i11 = i12;
        }
    }

    /* JADX INFO: renamed from: E */
    public static C11985k m46470E(@NonNull C11976b[] c11976bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            C11977c.m46461p(byteArrayOutputStream, c11976bArr.length);
            int i10 = 2;
            for (C11976b c11976b : c11976bArr) {
                C11977c.m46462q(byteArrayOutputStream, c11976b.f43957c);
                C11977c.m46462q(byteArrayOutputStream, c11976b.f43958d);
                C11977c.m46462q(byteArrayOutputStream, c11976b.f43961g);
                String strM46492j = m46492j(c11976b.f43955a, c11976b.f43956b, C11984j.f43980a);
                int iM46456k = C11977c.m46456k(strM46492j);
                C11977c.m46461p(byteArrayOutputStream, iM46456k);
                i10 = i10 + 14 + iM46456k;
                C11977c.m46459n(byteArrayOutputStream, strM46492j);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (i10 == byteArray.length) {
                C11985k c11985k = new C11985k(EnumC11978d.DEX_FILES, i10, byteArray, false);
                byteArrayOutputStream.close();
                return c11985k;
            }
            throw C11977c.m46448c("Expected size " + i10 + ", does not match actual size " + byteArray.length);
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: F */
    public static void m46471F(@NonNull OutputStream outputStream, byte[] bArr) throws IOException {
        outputStream.write(f43978a);
        outputStream.write(bArr);
    }

    /* JADX INFO: renamed from: G */
    public static void m46472G(@NonNull OutputStream outputStream, @NonNull C11976b c11976b) throws IOException {
        m46476K(outputStream, c11976b);
        m46469D(outputStream, c11976b);
        m46474I(outputStream, c11976b);
    }

    /* JADX INFO: renamed from: H */
    public static void m46473H(@NonNull OutputStream outputStream, @NonNull C11976b c11976b, @NonNull String str) throws IOException {
        C11977c.m46461p(outputStream, C11977c.m46456k(str));
        C11977c.m46461p(outputStream, c11976b.f43959e);
        C11977c.m46462q(outputStream, c11976b.f43960f);
        C11977c.m46462q(outputStream, c11976b.f43957c);
        C11977c.m46462q(outputStream, c11976b.f43961g);
        C11977c.m46459n(outputStream, str);
    }

    /* JADX INFO: renamed from: I */
    public static void m46474I(@NonNull OutputStream outputStream, @NonNull C11976b c11976b) throws IOException {
        byte[] bArr = new byte[m46493k(c11976b.f43961g)];
        for (Map.Entry<Integer, Integer> entry : c11976b.f43963i.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            if ((iIntValue2 & 2) != 0) {
                m46466A(bArr, 2, iIntValue, c11976b);
            }
            if ((iIntValue2 & 4) != 0) {
                m46466A(bArr, 4, iIntValue, c11976b);
            }
        }
        outputStream.write(bArr);
    }

    /* JADX INFO: renamed from: J */
    public static void m46475J(@NonNull OutputStream outputStream, int i10, @NonNull C11976b c11976b) throws IOException {
        byte[] bArr = new byte[m46494l(i10, c11976b.f43961g)];
        for (Map.Entry<Integer, Integer> entry : c11976b.f43963i.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            int i11 = 0;
            for (int i12 = 1; i12 <= 4; i12 <<= 1) {
                if (i12 != 1 && (i12 & i10) != 0) {
                    if ((i12 & iIntValue2) == i12) {
                        int i13 = (c11976b.f43961g * i11) + iIntValue;
                        int i14 = i13 / 8;
                        bArr[i14] = (byte) ((1 << (i13 % 8)) | bArr[i14]);
                    }
                    i11++;
                }
            }
        }
        outputStream.write(bArr);
    }

    /* JADX INFO: renamed from: K */
    public static void m46476K(@NonNull OutputStream outputStream, @NonNull C11976b c11976b) throws IOException {
        int i10 = 0;
        for (Map.Entry<Integer, Integer> entry : c11976b.f43963i.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            if ((entry.getValue().intValue() & 1) != 0) {
                C11977c.m46461p(outputStream, iIntValue - i10);
                C11977c.m46461p(outputStream, 0);
                i10 = iIntValue;
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public static void m46477L(@NonNull OutputStream outputStream, @NonNull C11976b[] c11976bArr) throws IOException {
        C11977c.m46461p(outputStream, c11976bArr.length);
        for (C11976b c11976b : c11976bArr) {
            String strM46492j = m46492j(c11976b.f43955a, c11976b.f43956b, C11984j.f43984e);
            C11977c.m46461p(outputStream, C11977c.m46456k(strM46492j));
            C11977c.m46461p(outputStream, c11976b.f43963i.size());
            C11977c.m46461p(outputStream, c11976b.f43962h.length);
            C11977c.m46462q(outputStream, c11976b.f43957c);
            C11977c.m46459n(outputStream, strM46492j);
            Iterator<Integer> it = c11976b.f43963i.keySet().iterator();
            while (it.hasNext()) {
                C11977c.m46461p(outputStream, it.next().intValue());
            }
            for (int i10 : c11976b.f43962h) {
                C11977c.m46461p(outputStream, i10);
            }
        }
    }

    /* JADX INFO: renamed from: M */
    public static void m46478M(@NonNull OutputStream outputStream, @NonNull C11976b[] c11976bArr) throws IOException {
        C11977c.m46463r(outputStream, c11976bArr.length);
        for (C11976b c11976b : c11976bArr) {
            int size = c11976b.f43963i.size() * 4;
            String strM46492j = m46492j(c11976b.f43955a, c11976b.f43956b, C11984j.f43983d);
            C11977c.m46461p(outputStream, C11977c.m46456k(strM46492j));
            C11977c.m46461p(outputStream, c11976b.f43962h.length);
            C11977c.m46462q(outputStream, size);
            C11977c.m46462q(outputStream, c11976b.f43957c);
            C11977c.m46459n(outputStream, strM46492j);
            Iterator<Integer> it = c11976b.f43963i.keySet().iterator();
            while (it.hasNext()) {
                C11977c.m46461p(outputStream, it.next().intValue());
                C11977c.m46461p(outputStream, 0);
            }
            for (int i10 : c11976b.f43962h) {
                C11977c.m46461p(outputStream, i10);
            }
        }
    }

    /* JADX INFO: renamed from: N */
    public static void m46479N(@NonNull OutputStream outputStream, @NonNull C11976b[] c11976bArr) throws IOException {
        byte[] bArrM46484b = m46484b(c11976bArr, C11984j.f43982c);
        C11977c.m46463r(outputStream, c11976bArr.length);
        C11977c.m46458m(outputStream, bArrM46484b);
    }

    /* JADX INFO: renamed from: O */
    public static void m46480O(@NonNull OutputStream outputStream, @NonNull C11976b[] c11976bArr) throws IOException {
        byte[] bArrM46484b = m46484b(c11976bArr, C11984j.f43981b);
        C11977c.m46463r(outputStream, c11976bArr.length);
        C11977c.m46458m(outputStream, bArrM46484b);
    }

    /* JADX INFO: renamed from: P */
    public static void m46481P(@NonNull OutputStream outputStream, @NonNull C11976b[] c11976bArr) throws IOException {
        m46482Q(outputStream, c11976bArr);
    }

    /* JADX INFO: renamed from: Q */
    public static void m46482Q(@NonNull OutputStream outputStream, @NonNull C11976b[] c11976bArr) throws IOException {
        int length;
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        arrayList.add(m46470E(c11976bArr));
        arrayList.add(m46485c(c11976bArr));
        arrayList.add(m46486d(c11976bArr));
        long length2 = ((long) C11984j.f43980a.length) + ((long) f43978a.length) + 4 + ((long) (arrayList.size() * 16));
        C11977c.m46462q(outputStream, arrayList.size());
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            C11985k c11985k = (C11985k) arrayList.get(i10);
            C11977c.m46462q(outputStream, c11985k.f43987a.m46465b());
            C11977c.m46462q(outputStream, length2);
            if (c11985k.f43990d) {
                byte[] bArr = c11985k.f43989c;
                long length3 = bArr.length;
                byte[] bArrM46447b = C11977c.m46447b(bArr);
                arrayList2.add(bArrM46447b);
                C11977c.m46462q(outputStream, bArrM46447b.length);
                C11977c.m46462q(outputStream, length3);
                length = bArrM46447b.length;
            } else {
                arrayList2.add(c11985k.f43989c);
                C11977c.m46462q(outputStream, c11985k.f43989c.length);
                C11977c.m46462q(outputStream, 0L);
                length = c11985k.f43989c.length;
            }
            length2 += (long) length;
        }
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            outputStream.write((byte[]) arrayList2.get(i11));
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m46483a(@NonNull C11976b c11976b) {
        Iterator<Map.Entry<Integer, Integer>> it = c11976b.f43963i.entrySet().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue |= it.next().getValue().intValue();
        }
        return iIntValue;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static byte[] m46484b(@NonNull C11976b[] c11976bArr, @NonNull byte[] bArr) throws IOException {
        int i10 = 0;
        int iM46456k = 0;
        for (C11976b c11976b : c11976bArr) {
            iM46456k += C11977c.m46456k(m46492j(c11976b.f43955a, c11976b.f43956b, bArr)) + 16 + (c11976b.f43959e * 2) + c11976b.f43960f + m46493k(c11976b.f43961g);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(iM46456k);
        if (Arrays.equals(bArr, C11984j.f43982c)) {
            int length = c11976bArr.length;
            while (i10 < length) {
                C11976b c11976b2 = c11976bArr[i10];
                m46473H(byteArrayOutputStream, c11976b2, m46492j(c11976b2.f43955a, c11976b2.f43956b, bArr));
                m46472G(byteArrayOutputStream, c11976b2);
                i10++;
            }
        } else {
            for (C11976b c11976b3 : c11976bArr) {
                m46473H(byteArrayOutputStream, c11976b3, m46492j(c11976b3.f43955a, c11976b3.f43956b, bArr));
            }
            int length2 = c11976bArr.length;
            while (i10 < length2) {
                m46472G(byteArrayOutputStream, c11976bArr[i10]);
                i10++;
            }
        }
        if (byteArrayOutputStream.size() == iM46456k) {
            return byteArrayOutputStream.toByteArray();
        }
        throw C11977c.m46448c("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + iM46456k);
    }

    /* JADX INFO: renamed from: c */
    public static C11985k m46485c(@NonNull C11976b[] c11976bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i10 = 0;
        for (int i11 = 0; i11 < c11976bArr.length; i11++) {
            try {
                C11976b c11976b = c11976bArr[i11];
                C11977c.m46461p(byteArrayOutputStream, i11);
                C11977c.m46461p(byteArrayOutputStream, c11976b.f43959e);
                i10 = i10 + 4 + (c11976b.f43959e * 2);
                m46469D(byteArrayOutputStream, c11976b);
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i10 == byteArray.length) {
            C11985k c11985k = new C11985k(EnumC11978d.CLASSES, i10, byteArray, true);
            byteArrayOutputStream.close();
            return c11985k;
        }
        throw C11977c.m46448c("Expected size " + i10 + ", does not match actual size " + byteArray.length);
    }

    /* JADX INFO: renamed from: d */
    public static C11985k m46486d(@NonNull C11976b[] c11976bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i10 = 0;
        for (int i11 = 0; i11 < c11976bArr.length; i11++) {
            try {
                C11976b c11976b = c11976bArr[i11];
                int iM46483a = m46483a(c11976b);
                byte[] bArrM46487e = m46487e(iM46483a, c11976b);
                byte[] bArrM46488f = m46488f(c11976b);
                C11977c.m46461p(byteArrayOutputStream, i11);
                int length = bArrM46487e.length + 2 + bArrM46488f.length;
                C11977c.m46462q(byteArrayOutputStream, length);
                C11977c.m46461p(byteArrayOutputStream, iM46483a);
                byteArrayOutputStream.write(bArrM46487e);
                byteArrayOutputStream.write(bArrM46488f);
                i10 = i10 + 6 + length;
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i10 == byteArray.length) {
            C11985k c11985k = new C11985k(EnumC11978d.METHODS, i10, byteArray, true);
            byteArrayOutputStream.close();
            return c11985k;
        }
        throw C11977c.m46448c("Expected size " + i10 + ", does not match actual size " + byteArray.length);
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m46487e(int i10, @NonNull C11976b c11976b) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m46475J(byteArrayOutputStream, i10, c11976b);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f */
    public static byte[] m46488f(@NonNull C11976b c11976b) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m46476K(byteArrayOutputStream, c11976b);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public static String m46489g(@NonNull String str, @NonNull String str2) {
        if ("!".equals(str2)) {
            return str.replace(":", "!");
        }
        return ":".equals(str2) ? str.replace("!", ":") : str;
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public static String m46490h(@NonNull String str) {
        int iIndexOf = str.indexOf("!");
        if (iIndexOf < 0) {
            iIndexOf = str.indexOf(":");
        }
        return iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
    }

    /* JADX INFO: renamed from: i */
    public static C11976b m46491i(@NonNull C11976b[] c11976bArr, @NonNull String str) {
        if (c11976bArr.length <= 0) {
            return null;
        }
        String strM46490h = m46490h(str);
        for (int i10 = 0; i10 < c11976bArr.length; i10++) {
            if (c11976bArr[i10].f43956b.equals(strM46490h)) {
                return c11976bArr[i10];
            }
        }
        return null;
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public static String m46492j(@NonNull String str, @NonNull String str2, @NonNull byte[] bArr) {
        String strM46509a = C11984j.m46509a(bArr);
        if (str.length() <= 0) {
            return m46489g(str2, strM46509a);
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            return m46489g(str2, strM46509a);
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        return str + C11984j.m46509a(bArr) + str2;
    }

    /* JADX INFO: renamed from: k */
    public static int m46493k(int i10) {
        return m46508z(i10 * 2) / 8;
    }

    /* JADX INFO: renamed from: l */
    public static int m46494l(int i10, int i11) {
        return m46508z(Integer.bitCount(i10 & (-2)) * i11) / 8;
    }

    /* JADX INFO: renamed from: m */
    public static int m46495m(int i10, int i11, int i12) {
        if (i10 == 1) {
            throw C11977c.m46448c("HOT methods are not stored in the bitmap");
        }
        if (i10 == 2) {
            return i11;
        }
        if (i10 == 4) {
            return i11 + i12;
        }
        throw C11977c.m46448c("Unexpected flag: " + i10);
    }

    /* JADX INFO: renamed from: n */
    public static int[] m46496n(@NonNull InputStream inputStream, int i10) {
        int[] iArr = new int[i10];
        int iM46453h = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iM46453h += C11977c.m46453h(inputStream);
            iArr[i11] = iM46453h;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: o */
    public static int m46497o(@NonNull BitSet bitSet, int i10, int i11) {
        int i12 = bitSet.get(m46495m(2, i10, i11)) ? 2 : 0;
        return bitSet.get(m46495m(4, i10, i11)) ? i12 | 4 : i12;
    }

    /* JADX INFO: renamed from: p */
    public static byte[] m46498p(@NonNull InputStream inputStream, @NonNull byte[] bArr) {
        if (Arrays.equals(bArr, C11977c.m46449d(inputStream, bArr.length))) {
            return C11977c.m46449d(inputStream, C11984j.f43981b.length);
        }
        throw C11977c.m46448c("Invalid magic");
    }

    /* JADX INFO: renamed from: q */
    public static void m46499q(@NonNull InputStream inputStream, @NonNull C11976b c11976b) {
        int iAvailable = inputStream.available() - c11976b.f43960f;
        int iM46453h = 0;
        while (inputStream.available() > iAvailable) {
            iM46453h += C11977c.m46453h(inputStream);
            c11976b.f43963i.put(Integer.valueOf(iM46453h), 1);
            for (int iM46453h2 = C11977c.m46453h(inputStream); iM46453h2 > 0; iM46453h2--) {
                m46467B(inputStream);
            }
        }
        if (inputStream.available() != iAvailable) {
            throw C11977c.m46448c("Read too much data during profile line parse");
        }
    }

    @NonNull
    /* JADX INFO: renamed from: r */
    public static C11976b[] m46500r(@NonNull InputStream inputStream, @NonNull byte[] bArr, @NonNull byte[] bArr2, C11976b[] c11976bArr) {
        if (Arrays.equals(bArr, C11984j.f43985f)) {
            if (Arrays.equals(C11984j.f43980a, bArr2)) {
                throw C11977c.m46448c("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            }
            return m46501s(inputStream, bArr, c11976bArr);
        }
        if (Arrays.equals(bArr, C11984j.f43986g)) {
            return m46503u(inputStream, bArr2, c11976bArr);
        }
        throw C11977c.m46448c("Unsupported meta version");
    }

    @NonNull
    /* JADX INFO: renamed from: s */
    public static C11976b[] m46501s(@NonNull InputStream inputStream, @NonNull byte[] bArr, C11976b[] c11976bArr) throws IOException {
        if (!Arrays.equals(bArr, C11984j.f43985f)) {
            throw C11977c.m46448c("Unsupported meta version");
        }
        int iM46455j = C11977c.m46455j(inputStream);
        byte[] bArrM46450e = C11977c.m46450e(inputStream, (int) C11977c.m46454i(inputStream), (int) C11977c.m46454i(inputStream));
        if (inputStream.read() > 0) {
            throw C11977c.m46448c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM46450e);
        try {
            C11976b[] c11976bArrM46502t = m46502t(byteArrayInputStream, iM46455j, c11976bArr);
            byteArrayInputStream.close();
            return c11976bArrM46502t;
        } catch (Throwable th2) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: t */
    public static C11976b[] m46502t(@NonNull InputStream inputStream, int i10, C11976b[] c11976bArr) {
        if (inputStream.available() == 0) {
            return new C11976b[0];
        }
        if (i10 != c11976bArr.length) {
            throw C11977c.m46448c("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i10];
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int iM46453h = C11977c.m46453h(inputStream);
            iArr[i11] = C11977c.m46453h(inputStream);
            strArr[i11] = C11977c.m46451f(inputStream, iM46453h);
        }
        for (int i12 = 0; i12 < i10; i12++) {
            C11976b c11976b = c11976bArr[i12];
            if (!c11976b.f43956b.equals(strArr[i12])) {
                throw C11977c.m46448c("Order of dexfiles in metadata did not match baseline");
            }
            int i13 = iArr[i12];
            c11976b.f43959e = i13;
            c11976b.f43962h = m46496n(inputStream, i13);
        }
        return c11976bArr;
    }

    @NonNull
    /* JADX INFO: renamed from: u */
    public static C11976b[] m46503u(@NonNull InputStream inputStream, @NonNull byte[] bArr, C11976b[] c11976bArr) throws IOException {
        int iM46453h = C11977c.m46453h(inputStream);
        byte[] bArrM46450e = C11977c.m46450e(inputStream, (int) C11977c.m46454i(inputStream), (int) C11977c.m46454i(inputStream));
        if (inputStream.read() > 0) {
            throw C11977c.m46448c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM46450e);
        try {
            C11976b[] c11976bArrM46504v = m46504v(byteArrayInputStream, bArr, iM46453h, c11976bArr);
            byteArrayInputStream.close();
            return c11976bArrM46504v;
        } catch (Throwable th2) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: v */
    public static C11976b[] m46504v(@NonNull InputStream inputStream, @NonNull byte[] bArr, int i10, C11976b[] c11976bArr) {
        if (inputStream.available() == 0) {
            return new C11976b[0];
        }
        if (i10 != c11976bArr.length) {
            throw C11977c.m46448c("Mismatched number of dex files found in metadata");
        }
        for (int i11 = 0; i11 < i10; i11++) {
            C11977c.m46453h(inputStream);
            String strM46451f = C11977c.m46451f(inputStream, C11977c.m46453h(inputStream));
            long jM46454i = C11977c.m46454i(inputStream);
            int iM46453h = C11977c.m46453h(inputStream);
            C11976b c11976bM46491i = m46491i(c11976bArr, strM46451f);
            if (c11976bM46491i == null) {
                throw C11977c.m46448c("Missing profile key: " + strM46451f);
            }
            c11976bM46491i.f43958d = jM46454i;
            int[] iArrM46496n = m46496n(inputStream, iM46453h);
            if (Arrays.equals(bArr, C11984j.f43984e)) {
                c11976bM46491i.f43959e = iM46453h;
                c11976bM46491i.f43962h = iArrM46496n;
            }
        }
        return c11976bArr;
    }

    /* JADX INFO: renamed from: w */
    public static void m46505w(@NonNull InputStream inputStream, @NonNull C11976b c11976b) {
        BitSet bitSetValueOf = BitSet.valueOf(C11977c.m46449d(inputStream, C11977c.m46446a(c11976b.f43961g * 2)));
        int i10 = 0;
        while (true) {
            int i11 = c11976b.f43961g;
            if (i10 >= i11) {
                return;
            }
            int iM46497o = m46497o(bitSetValueOf, i10, i11);
            if (iM46497o != 0) {
                Integer num = c11976b.f43963i.get(Integer.valueOf(i10));
                if (num == null) {
                    num = 0;
                }
                c11976b.f43963i.put(Integer.valueOf(i10), Integer.valueOf(iM46497o | num.intValue()));
            }
            i10++;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: x */
    public static C11976b[] m46506x(@NonNull InputStream inputStream, @NonNull byte[] bArr, @NonNull String str) throws IOException {
        if (!Arrays.equals(bArr, C11984j.f43981b)) {
            throw C11977c.m46448c("Unsupported version");
        }
        int iM46455j = C11977c.m46455j(inputStream);
        byte[] bArrM46450e = C11977c.m46450e(inputStream, (int) C11977c.m46454i(inputStream), (int) C11977c.m46454i(inputStream));
        if (inputStream.read() > 0) {
            throw C11977c.m46448c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM46450e);
        try {
            C11976b[] c11976bArrM46507y = m46507y(byteArrayInputStream, str, iM46455j);
            byteArrayInputStream.close();
            return c11976bArrM46507y;
        } catch (Throwable th2) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: y */
    public static C11976b[] m46507y(@NonNull InputStream inputStream, @NonNull String str, int i10) {
        if (inputStream.available() == 0) {
            return new C11976b[0];
        }
        C11976b[] c11976bArr = new C11976b[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int iM46453h = C11977c.m46453h(inputStream);
            int iM46453h2 = C11977c.m46453h(inputStream);
            c11976bArr[i11] = new C11976b(str, C11977c.m46451f(inputStream, iM46453h), C11977c.m46454i(inputStream), 0L, iM46453h2, (int) C11977c.m46454i(inputStream), (int) C11977c.m46454i(inputStream), new int[iM46453h2], new TreeMap());
        }
        for (int i12 = 0; i12 < i10; i12++) {
            C11976b c11976b = c11976bArr[i12];
            m46499q(inputStream, c11976b);
            c11976b.f43962h = m46496n(inputStream, c11976b.f43959e);
            m46505w(inputStream, c11976b);
        }
        return c11976bArr;
    }

    /* JADX INFO: renamed from: z */
    public static int m46508z(int i10) {
        return (i10 + 7) & (-8);
    }
}
