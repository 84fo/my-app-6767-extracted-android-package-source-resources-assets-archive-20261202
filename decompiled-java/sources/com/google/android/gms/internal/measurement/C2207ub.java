package com.google.android.gms.internal.measurement;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ub */
/* JADX INFO: loaded from: classes.dex */
public final class C2207ub {

    /* JADX INFO: renamed from: a */
    public static final Charset f8933a;

    /* JADX INFO: renamed from: b */
    public static final byte[] f8934b;

    static {
        Charset.forName("US-ASCII");
        f8933a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f8934b = bArr;
        ByteBuffer.wrap(bArr);
        int i10 = C2080na.f8759a;
        try {
            new C2062ma(bArr, 0, 0, false, null).m10996c(0);
        } catch (C2243wb e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m11251a(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("messageType");
    }

    /* JADX INFO: renamed from: b */
    public static int m11252b(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    /* JADX INFO: renamed from: c */
    public static int m11253c(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m11254d(InterfaceC2172sc interfaceC2172sc) {
        if (interfaceC2172sc instanceof AbstractC2241w9) {
            throw null;
        }
        return false;
    }
}
