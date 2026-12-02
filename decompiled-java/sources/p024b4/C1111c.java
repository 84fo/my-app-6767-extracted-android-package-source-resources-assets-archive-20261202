package p024b4;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: b4.c */
/* JADX INFO: loaded from: classes.dex */
public class C1111c {

    /* JADX INFO: renamed from: a */
    public int f4627a;

    /* JADX INFO: renamed from: b */
    public ByteBuffer f4628b;

    /* JADX INFO: renamed from: c */
    public int f4629c;

    /* JADX INFO: renamed from: d */
    public int f4630d;

    /* JADX INFO: renamed from: e */
    public AbstractC1112d f4631e = AbstractC1112d.m6304a();

    /* JADX INFO: renamed from: a */
    public int m6299a(int i10) {
        return i10 + this.f4628b.getInt(i10);
    }

    /* JADX INFO: renamed from: b */
    public int m6300b(int i10) {
        if (i10 < this.f4630d) {
            return this.f4628b.getShort(this.f4629c + i10);
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public void m6301c(int i10, ByteBuffer byteBuffer) {
        this.f4628b = byteBuffer;
        if (byteBuffer == null) {
            this.f4627a = 0;
            this.f4629c = 0;
            this.f4630d = 0;
        } else {
            this.f4627a = i10;
            int i11 = i10 - byteBuffer.getInt(i10);
            this.f4629c = i11;
            this.f4630d = this.f4628b.getShort(i11);
        }
    }

    /* JADX INFO: renamed from: d */
    public int m6302d(int i10) {
        int i11 = i10 + this.f4627a;
        return i11 + this.f4628b.getInt(i11) + 4;
    }

    /* JADX INFO: renamed from: e */
    public int m6303e(int i10) {
        int i11 = i10 + this.f4627a;
        return this.f4628b.getInt(i11 + this.f4628b.getInt(i11));
    }
}
