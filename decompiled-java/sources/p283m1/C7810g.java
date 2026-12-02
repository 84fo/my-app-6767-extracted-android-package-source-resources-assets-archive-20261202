package p283m1;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;
import p549x2.C12778g;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: m1.g */
/* JADX INFO: loaded from: classes.dex */
public class C7810g implements InterfaceC7816i {

    /* JADX INFO: renamed from: a */
    public final ByteBuffer f29608a;

    /* JADX INFO: renamed from: b */
    public final MediaCodec.BufferInfo f29609b;

    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC10017x<Void> f29610c;

    /* JADX INFO: renamed from: d */
    public final C13018c.a<Void> f29611d;

    public C7810g(InterfaceC7816i interfaceC7816i) {
        this.f29609b = m32168c(interfaceC7816i);
        this.f29608a = m32167b(interfaceC7816i);
        final AtomicReference atomicReference = new AtomicReference();
        this.f29610c = C13018c.m49677a(new C13018c.c() { // from class: m1.f
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C7810g.m32166a(atomicReference, aVar);
            }
        });
        this.f29611d = (C13018c.a) C12778g.m48587g((C13018c.a) atomicReference.get());
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m32166a(AtomicReference atomicReference, C13018c.a aVar) {
        atomicReference.set(aVar);
        return "Data closed";
    }

    /* JADX INFO: renamed from: b */
    public final ByteBuffer m32167b(InterfaceC7816i interfaceC7816i) {
        ByteBuffer byteBufferMo32171v = interfaceC7816i.mo32171v();
        MediaCodec.BufferInfo bufferInfoMo32170o0 = interfaceC7816i.mo32170o0();
        byteBufferMo32171v.position(bufferInfoMo32170o0.offset);
        byteBufferMo32171v.limit(bufferInfoMo32170o0.offset + bufferInfoMo32170o0.size);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bufferInfoMo32170o0.size);
        byteBufferAllocate.order(byteBufferMo32171v.order());
        byteBufferAllocate.put(byteBufferMo32171v);
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    /* JADX INFO: renamed from: c */
    public final MediaCodec.BufferInfo m32168c(InterfaceC7816i interfaceC7816i) {
        MediaCodec.BufferInfo bufferInfoMo32170o0 = interfaceC7816i.mo32170o0();
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        bufferInfo.set(0, bufferInfoMo32170o0.size, bufferInfoMo32170o0.presentationTimeUs, bufferInfoMo32170o0.flags);
        return bufferInfo;
    }

    @Override // p283m1.InterfaceC7816i, java.lang.AutoCloseable
    public void close() {
        this.f29611d.m49680c(null);
    }

    @Override // p283m1.InterfaceC7816i
    /* JADX INFO: renamed from: d1 */
    public long mo32169d1() {
        return this.f29609b.presentationTimeUs;
    }

    @Override // p283m1.InterfaceC7816i
    /* JADX INFO: renamed from: o0 */
    public MediaCodec.BufferInfo mo32170o0() {
        return this.f29609b;
    }

    @Override // p283m1.InterfaceC7816i
    public long size() {
        return this.f29609b.size;
    }

    @Override // p283m1.InterfaceC7816i
    /* JADX INFO: renamed from: v */
    public ByteBuffer mo32171v() {
        return this.f29608a;
    }

    @Override // p283m1.InterfaceC7816i
    /* JADX INFO: renamed from: v0 */
    public boolean mo32172v0() {
        return (this.f29609b.flags & 1) != 0;
    }
}
