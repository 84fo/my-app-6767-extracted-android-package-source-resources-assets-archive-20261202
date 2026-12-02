package de;

import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;

/* JADX INFO: renamed from: de.w0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3775w0 implements InterfaceC3774w {

    /* JADX INFO: renamed from: a */
    public final FileChannel f15887a;

    /* JADX INFO: renamed from: b */
    public final long f15888b;

    /* JADX INFO: renamed from: c */
    public final long f15889c;

    public C3775w0(FileChannel fileChannel, long j10, long j11) {
        this.f15887a = fileChannel;
        this.f15888b = j10;
        this.f15889c = j11;
    }

    @Override // de.InterfaceC3774w
    /* JADX INFO: renamed from: a */
    public final void mo19259a(MessageDigest[] messageDigestArr, long j10, int i10) throws IOException {
        MappedByteBuffer map = this.f15887a.map(FileChannel.MapMode.READ_ONLY, this.f15888b + j10, i10);
        map.load();
        for (MessageDigest messageDigest : messageDigestArr) {
            map.position(0);
            messageDigest.update(map);
        }
    }

    @Override // de.InterfaceC3774w
    public final long zza() {
        return this.f15889c;
    }
}
