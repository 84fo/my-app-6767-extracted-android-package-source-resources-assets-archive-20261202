package p128fb;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: renamed from: fb.e4 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5028e4 implements Comparable {
    /* JADX INFO: renamed from: c */
    public static int m23898c(byte b) {
        return (b >> 5) & 7;
    }

    /* JADX INFO: renamed from: h */
    public static C5152z3 m23899h(long j10) {
        return new C5152z3(j10);
    }

    /* JADX INFO: renamed from: m */
    public static C5016c4 m23900m(String str) {
        return new C5016c4(str);
    }

    /* JADX INFO: renamed from: o */
    public static AbstractC5028e4 m23901o(byte... bArr) {
        bArr.getClass();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length));
        return C5034f4.m23912a(byteArrayInputStream, new C5046h4(byteArrayInputStream));
    }

    /* JADX INFO: renamed from: p */
    public static AbstractC5028e4 m23902p(InputStream inputStream) {
        return C5034f4.m23912a(inputStream, new C5046h4(inputStream));
    }

    /* JADX INFO: renamed from: a */
    public int mo23876a() {
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC5028e4 m23903b(Class cls) throws C5022d4 {
        if (cls.isInstance(this)) {
            return (AbstractC5028e4) cls.cast(this);
        }
        throw new C5022d4("Expected a " + cls.getName() + " value, but got " + getClass().getName());
    }

    /* JADX INFO: renamed from: d */
    public final C5141x3 m23904d() {
        return (C5141x3) m23903b(C5141x3.class);
    }

    /* JADX INFO: renamed from: e */
    public final C5152z3 m23905e() {
        return (C5152z3) m23903b(C5152z3.class);
    }

    /* JADX INFO: renamed from: k */
    public final C5010b4 m23906k() {
        return (C5010b4) m23903b(C5010b4.class);
    }

    public abstract int zza();
}
