package p283m1;

import android.media.MediaCodec;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: m1.i */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC7816i extends AutoCloseable {
    @Override // java.lang.AutoCloseable
    void close();

    /* JADX INFO: renamed from: d1 */
    long mo32169d1();

    /* JADX INFO: renamed from: o0 */
    MediaCodec.BufferInfo mo32170o0();

    long size();

    /* JADX INFO: renamed from: v */
    ByteBuffer mo32171v();

    /* JADX INFO: renamed from: v0 */
    boolean mo32172v0();
}
