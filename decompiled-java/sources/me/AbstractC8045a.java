package me;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;
import je.C6855c;
import je.C6862j;
import je.C6866n;
import ne.C8667a;

/* JADX INFO: renamed from: me.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8045a {

    /* JADX INFO: renamed from: a */
    public static final AbstractC8045a f30181a = new c("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');

    /* JADX INFO: renamed from: b */
    public static final AbstractC8045a f30182b = new c("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');

    /* JADX INFO: renamed from: c */
    public static final AbstractC8045a f30183c = new e("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');

    /* JADX INFO: renamed from: d */
    public static final AbstractC8045a f30184d = new e("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');

    /* JADX INFO: renamed from: e */
    public static final AbstractC8045a f30185e = new b("base16()", "0123456789ABCDEF");

    /* JADX INFO: renamed from: me.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f30186a;

        /* JADX INFO: renamed from: b */
        public final char[] f30187b;

        /* JADX INFO: renamed from: c */
        public final int f30188c;

        /* JADX INFO: renamed from: d */
        public final int f30189d;

        /* JADX INFO: renamed from: e */
        public final int f30190e;

        /* JADX INFO: renamed from: f */
        public final int f30191f;

        /* JADX INFO: renamed from: g */
        public final byte[] f30192g;

        /* JADX INFO: renamed from: h */
        public final boolean[] f30193h;

        public a(String str, char[] cArr) {
            this.f30186a = (String) C6866n.m28866l(str);
            this.f30187b = (char[]) C6866n.m28866l(cArr);
            try {
                int iM35604d = C8667a.m35604d(cArr.length, RoundingMode.UNNECESSARY);
                this.f30189d = iM35604d;
                int iMin = Math.min(8, Integer.lowestOneBit(iM35604d));
                try {
                    this.f30190e = 8 / iMin;
                    this.f30191f = iM35604d / iMin;
                    this.f30188c = cArr.length - 1;
                    byte[] bArr = new byte[Barcode.FORMAT_ITF];
                    Arrays.fill(bArr, (byte) -1);
                    for (int i10 = 0; i10 < cArr.length; i10++) {
                        char c10 = cArr[i10];
                        C6866n.m28860f(c10 < 128, "Non-ASCII character: %s", c10);
                        C6866n.m28860f(bArr[c10] == -1, "Duplicate character: %s", c10);
                        bArr[c10] = (byte) i10;
                    }
                    this.f30192g = bArr;
                    boolean[] zArr = new boolean[this.f30190e];
                    for (int i11 = 0; i11 < this.f30191f; i11++) {
                        zArr[C8667a.m35601a(i11 * 8, this.f30189d, RoundingMode.CEILING)] = true;
                    }
                    this.f30193h = zArr;
                } catch (ArithmeticException e10) {
                    String str2 = new String(cArr);
                    throw new IllegalArgumentException(str2.length() != 0 ? "Illegal alphabet ".concat(str2) : new String("Illegal alphabet "), e10);
                }
            } catch (ArithmeticException e11) {
                int length = cArr.length;
                StringBuilder sb2 = new StringBuilder(35);
                sb2.append("Illegal alphabet length ");
                sb2.append(length);
                throw new IllegalArgumentException(sb2.toString(), e11);
            }
        }

        /* JADX INFO: renamed from: b */
        public int m32812b(char c10) throws d {
            if (c10 > 127) {
                String strValueOf = String.valueOf(Integer.toHexString(c10));
                throw new d(strValueOf.length() != 0 ? "Unrecognized character: 0x".concat(strValueOf) : new String("Unrecognized character: 0x"));
            }
            byte b = this.f30192g[c10];
            if (b != -1) {
                return b;
            }
            if (c10 <= ' ' || c10 == 127) {
                String strValueOf2 = String.valueOf(Integer.toHexString(c10));
                throw new d(strValueOf2.length() != 0 ? "Unrecognized character: 0x".concat(strValueOf2) : new String("Unrecognized character: 0x"));
            }
            StringBuilder sb2 = new StringBuilder(25);
            sb2.append("Unrecognized character: ");
            sb2.append(c10);
            throw new d(sb2.toString());
        }

        /* JADX INFO: renamed from: c */
        public char m32813c(int i10) {
            return this.f30187b[i10];
        }

        /* JADX INFO: renamed from: d */
        public final boolean m32814d() {
            for (char c10 : this.f30187b) {
                if (C6855c.m28827a(c10)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m32815e() {
            for (char c10 : this.f30187b) {
                if (C6855c.m28828b(c10)) {
                    return true;
                }
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return Arrays.equals(this.f30187b, ((a) obj).f30187b);
            }
            return false;
        }

        /* JADX INFO: renamed from: f */
        public boolean m32816f(int i10) {
            return this.f30193h[i10 % this.f30190e];
        }

        /* JADX INFO: renamed from: g */
        public a m32817g() {
            if (!m32815e()) {
                return this;
            }
            C6866n.m28873s(!m32814d(), "Cannot call lowerCase() on a mixed-case alphabet");
            char[] cArr = new char[this.f30187b.length];
            int i10 = 0;
            while (true) {
                char[] cArr2 = this.f30187b;
                if (i10 >= cArr2.length) {
                    return new a(String.valueOf(this.f30186a).concat(".lowerCase()"), cArr);
                }
                cArr[i10] = C6855c.m28829c(cArr2[i10]);
                i10++;
            }
        }

        /* JADX INFO: renamed from: h */
        public boolean m32818h(char c10) {
            byte[] bArr = this.f30192g;
            return c10 < bArr.length && bArr[c10] != -1;
        }

        public int hashCode() {
            return Arrays.hashCode(this.f30187b);
        }

        public String toString() {
            return this.f30186a;
        }
    }

    /* JADX INFO: renamed from: me.a$b */
    public static final class b extends e {

        /* JADX INFO: renamed from: i */
        public final char[] f30194i;

        public b(String str, String str2) {
            this(new a(str, str2.toCharArray()));
        }

        @Override // me.AbstractC8045a.e, me.AbstractC8045a
        /* JADX INFO: renamed from: f */
        public int mo32802f(byte[] bArr, CharSequence charSequence) throws d {
            C6866n.m28866l(bArr);
            if (charSequence.length() % 2 == 1) {
                int length = charSequence.length();
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append("Invalid input length ");
                sb2.append(length);
                throw new d(sb2.toString());
            }
            int i10 = 0;
            int i11 = 0;
            while (i10 < charSequence.length()) {
                bArr[i11] = (byte) ((this.f30195f.m32812b(charSequence.charAt(i10)) << 4) | this.f30195f.m32812b(charSequence.charAt(i10 + 1)));
                i10 += 2;
                i11++;
            }
            return i11;
        }

        @Override // me.AbstractC8045a.e, me.AbstractC8045a
        /* JADX INFO: renamed from: i */
        public void mo32805i(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
            C6866n.m28866l(appendable);
            C6866n.m28871q(i10, i10 + i11, bArr.length);
            for (int i12 = 0; i12 < i11; i12++) {
                int i13 = bArr[i10 + i12] & 255;
                appendable.append(this.f30194i[i13]);
                appendable.append(this.f30194i[i13 | Barcode.FORMAT_QR_CODE]);
            }
        }

        @Override // me.AbstractC8045a.e
        /* JADX INFO: renamed from: q */
        public AbstractC8045a mo32819q(a aVar, Character ch2) {
            return new b(aVar);
        }

        public b(a aVar) {
            super(aVar, null);
            this.f30194i = new char[Barcode.FORMAT_UPC_A];
            C6866n.m28858d(aVar.f30187b.length == 16);
            for (int i10 = 0; i10 < 256; i10++) {
                this.f30194i[i10] = aVar.m32813c(i10 >>> 4);
                this.f30194i[i10 | Barcode.FORMAT_QR_CODE] = aVar.m32813c(i10 & 15);
            }
        }
    }

    /* JADX INFO: renamed from: me.a$c */
    public static final class c extends e {
        public c(String str, String str2, Character ch2) {
            this(new a(str, str2.toCharArray()), ch2);
        }

        @Override // me.AbstractC8045a.e, me.AbstractC8045a
        /* JADX INFO: renamed from: f */
        public int mo32802f(byte[] bArr, CharSequence charSequence) throws d {
            C6866n.m28866l(bArr);
            CharSequence charSequenceMo32810o = mo32810o(charSequence);
            if (!this.f30195f.m32816f(charSequenceMo32810o.length())) {
                int length = charSequenceMo32810o.length();
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append("Invalid input length ");
                sb2.append(length);
                throw new d(sb2.toString());
            }
            int i10 = 0;
            int i11 = 0;
            while (i10 < charSequenceMo32810o.length()) {
                int i12 = i10 + 2;
                int iM32812b = (this.f30195f.m32812b(charSequenceMo32810o.charAt(i10)) << 18) | (this.f30195f.m32812b(charSequenceMo32810o.charAt(i10 + 1)) << 12);
                int i13 = i11 + 1;
                bArr[i11] = (byte) (iM32812b >>> 16);
                if (i12 < charSequenceMo32810o.length()) {
                    int i14 = i10 + 3;
                    int iM32812b2 = iM32812b | (this.f30195f.m32812b(charSequenceMo32810o.charAt(i12)) << 6);
                    int i15 = i11 + 2;
                    bArr[i13] = (byte) ((iM32812b2 >>> 8) & 255);
                    if (i14 < charSequenceMo32810o.length()) {
                        i10 += 4;
                        i11 += 3;
                        bArr[i15] = (byte) ((iM32812b2 | this.f30195f.m32812b(charSequenceMo32810o.charAt(i14))) & 255);
                    } else {
                        i11 = i15;
                        i10 = i14;
                    }
                } else {
                    i11 = i13;
                    i10 = i12;
                }
            }
            return i11;
        }

        @Override // me.AbstractC8045a.e, me.AbstractC8045a
        /* JADX INFO: renamed from: i */
        public void mo32805i(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
            C6866n.m28866l(appendable);
            int i12 = i10 + i11;
            C6866n.m28871q(i10, i12, bArr.length);
            while (i11 >= 3) {
                int i13 = i10 + 2;
                int i14 = ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10] & 255) << 16);
                i10 += 3;
                int i15 = i14 | (bArr[i13] & 255);
                appendable.append(this.f30195f.m32813c(i15 >>> 18));
                appendable.append(this.f30195f.m32813c((i15 >>> 12) & 63));
                appendable.append(this.f30195f.m32813c((i15 >>> 6) & 63));
                appendable.append(this.f30195f.m32813c(i15 & 63));
                i11 -= 3;
            }
            if (i10 < i12) {
                m32820p(appendable, bArr, i10, i12 - i10);
            }
        }

        @Override // me.AbstractC8045a.e
        /* JADX INFO: renamed from: q */
        public AbstractC8045a mo32819q(a aVar, Character ch2) {
            return new c(aVar, ch2);
        }

        public c(a aVar, Character ch2) {
            super(aVar, ch2);
            C6866n.m28858d(aVar.f30187b.length == 64);
        }
    }

    /* JADX INFO: renamed from: me.a$d */
    public static final class d extends IOException {
        public d(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: me.a$e */
    public static class e extends AbstractC8045a {

        /* JADX INFO: renamed from: f */
        public final a f30195f;

        /* JADX INFO: renamed from: g */
        public final Character f30196g;

        /* JADX INFO: renamed from: h */
        public transient AbstractC8045a f30197h;

        public e(String str, String str2, Character ch2) {
            this(new a(str, str2.toCharArray()), ch2);
        }

        public boolean equals(Object obj) {
            if (obj instanceof e) {
                e eVar = (e) obj;
                if (this.f30195f.equals(eVar.f30195f) && C6862j.m28848a(this.f30196g, eVar.f30196g)) {
                    return true;
                }
            }
            return false;
        }

        @Override // me.AbstractC8045a
        /* JADX INFO: renamed from: f */
        public int mo32802f(byte[] bArr, CharSequence charSequence) throws d {
            a aVar;
            C6866n.m28866l(bArr);
            CharSequence charSequenceMo32810o = mo32810o(charSequence);
            if (!this.f30195f.m32816f(charSequenceMo32810o.length())) {
                int length = charSequenceMo32810o.length();
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append("Invalid input length ");
                sb2.append(length);
                throw new d(sb2.toString());
            }
            int i10 = 0;
            int i11 = 0;
            while (i10 < charSequenceMo32810o.length()) {
                long jM32812b = 0;
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    aVar = this.f30195f;
                    if (i12 >= aVar.f30190e) {
                        break;
                    }
                    jM32812b <<= aVar.f30189d;
                    if (i10 + i12 < charSequenceMo32810o.length()) {
                        jM32812b |= (long) this.f30195f.m32812b(charSequenceMo32810o.charAt(i13 + i10));
                        i13++;
                    }
                    i12++;
                }
                int i14 = aVar.f30191f;
                int i15 = (i14 * 8) - (i13 * aVar.f30189d);
                int i16 = (i14 - 1) * 8;
                while (i16 >= i15) {
                    bArr[i11] = (byte) ((jM32812b >>> i16) & 255);
                    i16 -= 8;
                    i11++;
                }
                i10 += this.f30195f.f30190e;
            }
            return i11;
        }

        public int hashCode() {
            return this.f30195f.hashCode() ^ C6862j.m28849b(this.f30196g);
        }

        @Override // me.AbstractC8045a
        /* JADX INFO: renamed from: i */
        public void mo32805i(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
            C6866n.m28866l(appendable);
            C6866n.m28871q(i10, i10 + i11, bArr.length);
            int i12 = 0;
            while (i12 < i11) {
                m32820p(appendable, bArr, i10 + i12, Math.min(this.f30195f.f30191f, i11 - i12));
                i12 += this.f30195f.f30191f;
            }
        }

        @Override // me.AbstractC8045a
        /* JADX INFO: renamed from: k */
        public AbstractC8045a mo32806k() {
            AbstractC8045a abstractC8045aMo32819q = this.f30197h;
            if (abstractC8045aMo32819q == null) {
                a aVarM32817g = this.f30195f.m32817g();
                abstractC8045aMo32819q = aVarM32817g == this.f30195f ? this : mo32819q(aVarM32817g, this.f30196g);
                this.f30197h = abstractC8045aMo32819q;
            }
            return abstractC8045aMo32819q;
        }

        @Override // me.AbstractC8045a
        /* JADX INFO: renamed from: l */
        public int mo32807l(int i10) {
            return (int) (((((long) this.f30195f.f30189d) * ((long) i10)) + 7) / 8);
        }

        @Override // me.AbstractC8045a
        /* JADX INFO: renamed from: m */
        public int mo32808m(int i10) {
            a aVar = this.f30195f;
            return aVar.f30190e * C8667a.m35601a(i10, aVar.f30191f, RoundingMode.CEILING);
        }

        @Override // me.AbstractC8045a
        /* JADX INFO: renamed from: n */
        public AbstractC8045a mo32809n() {
            return this.f30196g == null ? this : mo32819q(this.f30195f, null);
        }

        @Override // me.AbstractC8045a
        /* JADX INFO: renamed from: o */
        public CharSequence mo32810o(CharSequence charSequence) {
            C6866n.m28866l(charSequence);
            Character ch2 = this.f30196g;
            if (ch2 == null) {
                return charSequence;
            }
            char cCharValue = ch2.charValue();
            int length = charSequence.length() - 1;
            while (length >= 0 && charSequence.charAt(length) == cCharValue) {
                length--;
            }
            return charSequence.subSequence(0, length + 1);
        }

        /* JADX INFO: renamed from: p */
        public void m32820p(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
            C6866n.m28866l(appendable);
            C6866n.m28871q(i10, i10 + i11, bArr.length);
            int i12 = 0;
            C6866n.m28858d(i11 <= this.f30195f.f30191f);
            long j10 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                j10 = (j10 | ((long) (bArr[i10 + i13] & 255))) << 8;
            }
            int i14 = ((i11 + 1) * 8) - this.f30195f.f30189d;
            while (i12 < i11 * 8) {
                a aVar = this.f30195f;
                appendable.append(aVar.m32813c(((int) (j10 >>> (i14 - i12))) & aVar.f30188c));
                i12 += this.f30195f.f30189d;
            }
            if (this.f30196g != null) {
                while (i12 < this.f30195f.f30191f * 8) {
                    appendable.append(this.f30196g.charValue());
                    i12 += this.f30195f.f30189d;
                }
            }
        }

        /* JADX INFO: renamed from: q */
        public AbstractC8045a mo32819q(a aVar, Character ch2) {
            return new e(aVar, ch2);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("BaseEncoding.");
            sb2.append(this.f30195f.toString());
            if (8 % this.f30195f.f30189d != 0) {
                if (this.f30196g == null) {
                    sb2.append(".omitPadding()");
                } else {
                    sb2.append(".withPadChar('");
                    sb2.append(this.f30196g);
                    sb2.append("')");
                }
            }
            return sb2.toString();
        }

        public e(a aVar, Character ch2) {
            this.f30195f = (a) C6866n.m28866l(aVar);
            C6866n.m28862h(ch2 == null || !aVar.m32818h(ch2.charValue()), "Padding character %s was already in alphabet", ch2);
            this.f30196g = ch2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC8045a m32796a() {
        return f30185e;
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC8045a m32797b() {
        return f30181a;
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC8045a m32798c() {
        return f30182b;
    }

    /* JADX INFO: renamed from: j */
    public static byte[] m32799j(byte[] bArr, int i10) {
        if (i10 == bArr.length) {
            return bArr;
        }
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        return bArr2;
    }

    /* JADX INFO: renamed from: d */
    public final byte[] m32800d(CharSequence charSequence) {
        try {
            return m32801e(charSequence);
        } catch (d e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public final byte[] m32801e(CharSequence charSequence) {
        CharSequence charSequenceMo32810o = mo32810o(charSequence);
        byte[] bArr = new byte[mo32807l(charSequenceMo32810o.length())];
        return m32799j(bArr, mo32802f(bArr, charSequenceMo32810o));
    }

    /* JADX INFO: renamed from: f */
    public abstract int mo32802f(byte[] bArr, CharSequence charSequence);

    /* JADX INFO: renamed from: g */
    public String m32803g(byte[] bArr) {
        return m32804h(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: h */
    public final String m32804h(byte[] bArr, int i10, int i11) {
        C6866n.m28871q(i10, i10 + i11, bArr.length);
        StringBuilder sb2 = new StringBuilder(mo32808m(i11));
        try {
            mo32805i(sb2, bArr, i10, i11);
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo32805i(Appendable appendable, byte[] bArr, int i10, int i11);

    /* JADX INFO: renamed from: k */
    public abstract AbstractC8045a mo32806k();

    /* JADX INFO: renamed from: l */
    public abstract int mo32807l(int i10);

    /* JADX INFO: renamed from: m */
    public abstract int mo32808m(int i10);

    /* JADX INFO: renamed from: n */
    public abstract AbstractC8045a mo32809n();

    /* JADX INFO: renamed from: o */
    public abstract CharSequence mo32810o(CharSequence charSequence);
}
