package de;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: renamed from: de.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C3708a implements InterfaceC3774w {

    /* JADX INFO: renamed from: a */
    public final ByteBuffer f15814a;

    public C3708a(ByteBuffer byteBuffer) {
        this.f15814a = byteBuffer.slice();
    }

    @Override // de.InterfaceC3774w
    /* JADX INFO: renamed from: a */
    public final void mo19259a(MessageDigest[] messageDigestArr, long j10, int i10) {
        ByteBuffer byteBufferSlice;
        synchronized (this.f15814a) {
            int i11 = (int) j10;
            this.f15814a.position(i11);
            this.f15814a.limit(i11 + i10);
            byteBufferSlice = this.f15814a.slice();
        }
        for (MessageDigest messageDigest : messageDigestArr) {
            byteBufferSlice.position(0);
            messageDigest.update(byteBufferSlice);
        }
    }

    @Override // de.InterfaceC3774w
    public final long zza() {
        return this.f15814a.capacity();
    }
}
