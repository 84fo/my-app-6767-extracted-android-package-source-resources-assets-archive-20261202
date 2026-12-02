package p283m1;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p404r0.C10577n;
import p549x2.C12778g;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: m1.k */
/* JADX INFO: loaded from: classes.dex */
public class C7822k implements InterfaceC7816i {

    /* JADX INFO: renamed from: a */
    public final MediaCodec f29702a;

    /* JADX INFO: renamed from: b */
    public final MediaCodec.BufferInfo f29703b;

    /* JADX INFO: renamed from: c */
    public final int f29704c;

    /* JADX INFO: renamed from: d */
    public final ByteBuffer f29705d;

    /* JADX INFO: renamed from: e */
    public final InterfaceFutureC10017x<Void> f29706e;

    /* JADX INFO: renamed from: f */
    public final C13018c.a<Void> f29707f;

    /* JADX INFO: renamed from: g */
    public final AtomicBoolean f29708g = new AtomicBoolean(false);

    public C7822k(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
        this.f29702a = (MediaCodec) C12778g.m48587g(mediaCodec);
        this.f29704c = i10;
        this.f29705d = mediaCodec.getOutputBuffer(i10);
        this.f29703b = (MediaCodec.BufferInfo) C12778g.m48587g(bufferInfo);
        final AtomicReference atomicReference = new AtomicReference();
        this.f29706e = C13018c.m49677a(new C13018c.c() { // from class: m1.j
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C7822k.m32284a(atomicReference, aVar);
            }
        });
        this.f29707f = (C13018c.a) C12778g.m48587g((C13018c.a) atomicReference.get());
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m32284a(AtomicReference atomicReference, C13018c.a aVar) {
        atomicReference.set(aVar);
        return "Data closed";
    }

    /* JADX INFO: renamed from: b */
    public InterfaceFutureC10017x<Void> m32285b() {
        return C10577n.m41848s(this.f29706e);
    }

    /* JADX INFO: renamed from: c */
    public final void m32286c() {
        if (this.f29708g.get()) {
            throw new IllegalStateException("encoded data is closed.");
        }
    }

    @Override // p283m1.InterfaceC7816i, java.lang.AutoCloseable
    public void close() {
        if (this.f29708g.getAndSet(true)) {
            return;
        }
        try {
            this.f29702a.releaseOutputBuffer(this.f29704c, false);
            this.f29707f.m49680c(null);
        } catch (IllegalStateException e10) {
            this.f29707f.m49683f(e10);
        }
    }

    @Override // p283m1.InterfaceC7816i
    /* JADX INFO: renamed from: d1 */
    public long mo32169d1() {
        return this.f29703b.presentationTimeUs;
    }

    @Override // p283m1.InterfaceC7816i
    /* JADX INFO: renamed from: o0 */
    public MediaCodec.BufferInfo mo32170o0() {
        return this.f29703b;
    }

    @Override // p283m1.InterfaceC7816i
    public long size() {
        return this.f29703b.size;
    }

    @Override // p283m1.InterfaceC7816i
    /* JADX INFO: renamed from: v */
    public ByteBuffer mo32171v() {
        m32286c();
        this.f29705d.position(this.f29703b.offset);
        ByteBuffer byteBuffer = this.f29705d;
        MediaCodec.BufferInfo bufferInfo = this.f29703b;
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        return this.f29705d;
    }

    @Override // p283m1.InterfaceC7816i
    /* JADX INFO: renamed from: v0 */
    public boolean mo32172v0() {
        return (this.f29703b.flags & 1) != 0;
    }
}
