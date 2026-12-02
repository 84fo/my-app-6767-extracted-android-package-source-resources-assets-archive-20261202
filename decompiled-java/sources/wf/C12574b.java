package wf;

import androidx.annotation.NonNull;
import java.io.OutputStream;

/* JADX INFO: renamed from: wf.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C12574b extends OutputStream {

    /* JADX INFO: renamed from: a */
    public long f45927a = 0;

    /* JADX INFO: renamed from: a */
    public long m48130a() {
        return this.f45927a;
    }

    @Override // java.io.OutputStream
    public void write(int i10) {
        this.f45927a++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.f45927a += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr, int i10, int i11) {
        int i12;
        if (i10 >= 0 && i10 <= bArr.length && i11 >= 0 && (i12 = i10 + i11) <= bArr.length && i12 >= 0) {
            this.f45927a += (long) i11;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
