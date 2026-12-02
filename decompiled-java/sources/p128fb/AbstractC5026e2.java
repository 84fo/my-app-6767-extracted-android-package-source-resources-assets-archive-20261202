package p128fb;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: fb.e2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5026e2 extends AbstractC5038g2 {

    /* JADX INFO: renamed from: a */
    public final ByteBuffer f20246a = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);

    @Override // p128fb.InterfaceC5062k2
    /* JADX INFO: renamed from: a */
    public final InterfaceC5062k2 mo23896a(byte[] bArr) {
        bArr.getClass();
        mo23897b(bArr, 0, bArr.length);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo23897b(byte[] bArr, int i10, int i11);
}
