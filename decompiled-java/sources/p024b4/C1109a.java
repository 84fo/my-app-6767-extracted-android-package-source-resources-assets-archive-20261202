package p024b4;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: b4.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1109a extends C1111c {
    /* JADX INFO: renamed from: f */
    public C1109a m6283f(int i10, ByteBuffer byteBuffer) {
        m6284g(i10, byteBuffer);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public void m6284g(int i10, ByteBuffer byteBuffer) {
        m6301c(i10, byteBuffer);
    }

    /* JADX INFO: renamed from: h */
    public int m6285h(int i10) {
        int iM6300b = m6300b(16);
        if (iM6300b != 0) {
            return this.f4628b.getInt(m6302d(iM6300b) + (i10 * 4));
        }
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public int m6286i() {
        int iM6300b = m6300b(16);
        if (iM6300b != 0) {
            return m6303e(iM6300b);
        }
        return 0;
    }

    /* JADX INFO: renamed from: j */
    public boolean m6287j() {
        int iM6300b = m6300b(6);
        return (iM6300b == 0 || this.f4628b.get(iM6300b + this.f4627a) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: k */
    public short m6288k() {
        int iM6300b = m6300b(14);
        if (iM6300b != 0) {
            return this.f4628b.getShort(iM6300b + this.f4627a);
        }
        return (short) 0;
    }

    /* JADX INFO: renamed from: l */
    public int m6289l() {
        int iM6300b = m6300b(4);
        if (iM6300b != 0) {
            return this.f4628b.getInt(iM6300b + this.f4627a);
        }
        return 0;
    }

    /* JADX INFO: renamed from: m */
    public short m6290m() {
        int iM6300b = m6300b(8);
        if (iM6300b != 0) {
            return this.f4628b.getShort(iM6300b + this.f4627a);
        }
        return (short) 0;
    }

    /* JADX INFO: renamed from: n */
    public short m6291n() {
        int iM6300b = m6300b(12);
        if (iM6300b != 0) {
            return this.f4628b.getShort(iM6300b + this.f4627a);
        }
        return (short) 0;
    }
}
