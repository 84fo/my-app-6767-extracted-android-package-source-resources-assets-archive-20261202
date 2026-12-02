package p440s7;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import p115ew.C4722e;
import p115ew.C4728h;
import p115ew.C4755z;
import p115ew.InterfaceC4724f;
import p115ew.InterfaceC4726g;

/* JADX INFO: renamed from: s7.c */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC10890c implements Closeable {

    /* JADX INFO: renamed from: g */
    public static final String[] f40346g = new String[Barcode.FORMAT_ITF];

    /* JADX INFO: renamed from: a */
    public int f40347a;

    /* JADX INFO: renamed from: b */
    public int[] f40348b = new int[32];

    /* JADX INFO: renamed from: c */
    public String[] f40349c = new String[32];

    /* JADX INFO: renamed from: d */
    public int[] f40350d = new int[32];

    /* JADX INFO: renamed from: e */
    public boolean f40351e;

    /* JADX INFO: renamed from: f */
    public boolean f40352f;

    /* JADX INFO: renamed from: s7.c$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String[] f40353a;

        /* JADX INFO: renamed from: b */
        public final C4755z f40354b;

        public a(String[] strArr, C4755z c4755z) {
            this.f40353a = strArr;
            this.f40354b = c4755z;
        }

        /* JADX INFO: renamed from: a */
        public static a m43028a(String... strArr) {
            try {
                C4728h[] c4728hArr = new C4728h[strArr.length];
                C4722e c4722e = new C4722e();
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    AbstractC10890c.m43010y(c4722e, strArr[i10]);
                    c4722e.readByte();
                    c4728hArr[i10] = c4722e.mo22371J2();
                }
                return new a((String[]) strArr.clone(), C4755z.m22574j(c4728hArr));
            } catch (IOException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    /* JADX INFO: renamed from: s7.c$b */
    public enum b {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f40346g[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f40346g;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    /* JADX INFO: renamed from: o */
    public static AbstractC10890c m43009o(InterfaceC4726g interfaceC4726g) {
        return new C10892e(interfaceC4726g);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    /* JADX INFO: renamed from: y */
    public static void m43010y(InterfaceC4724f interfaceC4724f, String str) {
        String str2;
        String[] strArr = f40346g;
        interfaceC4724f.writeByte(34);
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i10 < i11) {
                        interfaceC4724f.mo22374L0(str, i10, i11);
                    }
                    interfaceC4724f.mo22363D0(str2);
                    i10 = i11 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i10 < i11) {
                    interfaceC4724f.mo22374L0(str, i10, i11);
                }
                interfaceC4724f.mo22363D0(str2);
                i10 = i11 + 1;
            }
        }
        if (i10 < length) {
            interfaceC4724f.mo22374L0(str, i10, length);
        }
        interfaceC4724f.writeByte(34);
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo43011b();

    /* JADX INFO: renamed from: c */
    public abstract void mo43012c();

    /* JADX INFO: renamed from: d */
    public abstract void mo43013d();

    /* JADX INFO: renamed from: e */
    public abstract void mo43014e();

    /* JADX INFO: renamed from: f */
    public abstract boolean mo43015f();

    /* JADX INFO: renamed from: g */
    public abstract boolean mo43016g();

    /* JADX INFO: renamed from: h */
    public abstract double mo43017h();

    /* JADX INFO: renamed from: k */
    public abstract int mo43018k();

    /* JADX INFO: renamed from: m */
    public abstract String mo43019m();

    /* JADX INFO: renamed from: n */
    public abstract String mo43020n();

    /* JADX INFO: renamed from: p */
    public abstract b mo43021p();

    /* JADX INFO: renamed from: r */
    public final void m43022r(int i10) {
        int i11 = this.f40347a;
        int[] iArr = this.f40348b;
        if (i11 == iArr.length) {
            if (i11 == 256) {
                throw new C10888a("Nesting too deep at " + m43026x());
            }
            this.f40348b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f40349c;
            this.f40349c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f40350d;
            this.f40350d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f40348b;
        int i12 = this.f40347a;
        this.f40347a = i12 + 1;
        iArr3[i12] = i10;
    }

    /* JADX INFO: renamed from: s */
    public abstract int mo43023s(a aVar);

    /* JADX INFO: renamed from: u */
    public abstract void mo43024u();

    /* JADX INFO: renamed from: w */
    public abstract void mo43025w();

    /* JADX INFO: renamed from: x */
    public final String m43026x() {
        return C10891d.m43030a(this.f40347a, this.f40348b, this.f40349c, this.f40350d);
    }

    /* JADX INFO: renamed from: z */
    public final C10889b m43027z(String str) throws C10889b {
        throw new C10889b(str + " at path " + m43026x());
    }
}
