package com.google.android.gms.internal.play_billing;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.s3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2508s3 implements Iterable, Serializable {

    /* JADX INFO: renamed from: b */
    public static final AbstractC2508s3 f9397b = new C2486q3(C2586z4.f9602a);

    /* JADX INFO: renamed from: a */
    public int f9398a = 0;

    static {
        int i10 = C2354e3.f9126a;
    }

    /* JADX INFO: renamed from: i */
    public static int m12097i(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i10 + " < 0");
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i10 + ", " + i11);
        }
        throw new IndexOutOfBoundsException("End index: " + i11 + " >= " + i12);
    }

    /* JADX INFO: renamed from: j */
    public static AbstractC2508s3 m12098j(byte[] bArr, int i10, int i11) {
        try {
            m12097i(i10, i10 + i11, bArr.length);
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return new C2486q3(bArr2);
        } catch (C2367f5 e10) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e10);
        }
    }

    /* JADX INFO: renamed from: l */
    public static /* bridge */ /* synthetic */ boolean m12099l(byte[] bArr, int i10, byte[] bArr2, int i11, int i12) {
        int i13 = i10 + i12;
        m12097i(i10, i13, bArr.length);
        m12097i(i11, i12 + i11, bArr2.length);
        while (i10 < i13) {
            if (bArr[i10] != bArr2[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public abstract byte mo11964b(int i10);

    /* JADX INFO: renamed from: c */
    public abstract int mo11965c(int i10, int i11, int i12);

    /* JADX INFO: renamed from: d */
    public abstract int mo11966d();

    /* JADX INFO: renamed from: e */
    public abstract AbstractC2508s3 mo11967e(int i10, int i11);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC2508s3)) {
            return false;
        }
        AbstractC2508s3 abstractC2508s3 = (AbstractC2508s3) obj;
        int iMo11966d = mo11966d();
        if (iMo11966d != abstractC2508s3.mo11966d()) {
            return false;
        }
        if (iMo11966d == 0) {
            return true;
        }
        int i10 = this.f9398a;
        int i11 = abstractC2508s3.f9398a;
        if (i10 == 0 || i11 == 0 || i10 == i11) {
            return mo11970h(abstractC2508s3);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo11968f(byte[] bArr, int i10, int i11, int i12);

    /* JADX INFO: renamed from: g */
    public abstract void mo11969g(C2398i3 c2398i3);

    /* JADX INFO: renamed from: h */
    public abstract boolean mo11970h(AbstractC2508s3 abstractC2508s3);

    public final int hashCode() {
        int iMo11965c = this.f9398a;
        if (iMo11965c == 0) {
            int iMo11966d = mo11966d();
            iMo11965c = mo11965c(iMo11966d, 0, iMo11966d);
            if (iMo11965c == 0) {
                iMo11965c = 1;
            }
            this.f9398a = iMo11965c;
        }
        return iMo11965c;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C2409j3(this);
    }

    /* JADX INFO: renamed from: m */
    public final byte[] m12100m() {
        int iMo11966d = mo11966d();
        if (iMo11966d == 0) {
            return C2586z4.f9602a;
        }
        byte[] bArr = new byte[iMo11966d];
        mo11968f(bArr, 0, 0, iMo11966d);
        return bArr;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(mo11966d()), mo11966d() <= 50 ? C2500r6.m12083a(m12100m()) : C2500r6.m12083a(mo11967e(0, 47).m12100m()).concat("..."));
    }
}
