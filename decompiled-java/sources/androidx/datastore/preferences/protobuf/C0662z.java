package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.z */
/* JADX INFO: loaded from: classes.dex */
public final class C0662z {

    /* JADX INFO: renamed from: a */
    public static final Charset f2844a = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: b */
    public static final Charset f2845b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: c */
    public static final Charset f2846c = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: d */
    public static final byte[] f2847d;

    /* JADX INFO: renamed from: e */
    public static final ByteBuffer f2848e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC0613h f2849f;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.z$a */
    public interface a {
        int getNumber();
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.z$b */
    public interface b<T extends a> {
        /* JADX INFO: renamed from: a */
        T m3483a(int i10);
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.z$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        boolean m3484a(int i10);
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.z$d */
    public interface d extends f<Integer> {
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.z$e */
    public interface e extends f<Long> {
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.z$f */
    public interface f<E> extends List<E>, RandomAccess {
        /* JADX INFO: renamed from: k */
        void mo2598k();

        /* JADX INFO: renamed from: o */
        boolean mo2599o();

        /* JADX INFO: renamed from: p */
        f<E> mo2620p(int i10);
    }

    static {
        byte[] bArr = new byte[0];
        f2847d = bArr;
        f2848e = ByteBuffer.wrap(bArr);
        f2849f = AbstractC0613h.m2720i(bArr);
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m3475a(T t8) {
        t8.getClass();
        return t8;
    }

    /* JADX INFO: renamed from: b */
    public static <T> T m3476b(T t8, String str) {
        if (t8 != null) {
            return t8;
        }
        throw new NullPointerException(str);
    }

    /* JADX INFO: renamed from: c */
    public static int m3477c(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    /* JADX INFO: renamed from: d */
    public static int m3478d(byte[] bArr) {
        return m3479e(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: e */
    public static int m3479e(byte[] bArr, int i10, int i11) {
        int iM3482h = m3482h(i11, bArr, i10, i11);
        if (iM3482h == 0) {
            return 1;
        }
        return iM3482h;
    }

    /* JADX INFO: renamed from: f */
    public static int m3480f(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    /* JADX INFO: renamed from: g */
    public static Object m3481g(Object obj, Object obj2) {
        return ((InterfaceC0644r0) obj).mo3264a().mo2575n((InterfaceC0644r0) obj2).mo3270d();
    }

    /* JADX INFO: renamed from: h */
    public static int m3482h(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }
}
