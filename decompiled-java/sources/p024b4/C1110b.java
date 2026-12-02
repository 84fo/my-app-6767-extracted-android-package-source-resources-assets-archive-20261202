package p024b4;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: b4.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1110b extends C1111c {
    /* JADX INFO: renamed from: h */
    public static C1110b m6292h(ByteBuffer byteBuffer) {
        return m6293i(byteBuffer, new C1110b());
    }

    /* JADX INFO: renamed from: i */
    public static C1110b m6293i(ByteBuffer byteBuffer, C1110b c1110b) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return c1110b.m6294f(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    /* JADX INFO: renamed from: f */
    public C1110b m6294f(int i10, ByteBuffer byteBuffer) {
        m6295g(i10, byteBuffer);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public void m6295g(int i10, ByteBuffer byteBuffer) {
        m6301c(i10, byteBuffer);
    }

    /* JADX INFO: renamed from: j */
    public C1109a m6296j(C1109a c1109a, int i10) {
        int iM6300b = m6300b(6);
        if (iM6300b != 0) {
            return c1109a.m6283f(m6299a(m6302d(iM6300b) + (i10 * 4)), this.f4628b);
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public int m6297k() {
        int iM6300b = m6300b(6);
        if (iM6300b != 0) {
            return m6303e(iM6300b);
        }
        return 0;
    }

    /* JADX INFO: renamed from: l */
    public int m6298l() {
        int iM6300b = m6300b(4);
        if (iM6300b != 0) {
            return this.f4628b.getInt(iM6300b + this.f4627a);
        }
        return 0;
    }
}
