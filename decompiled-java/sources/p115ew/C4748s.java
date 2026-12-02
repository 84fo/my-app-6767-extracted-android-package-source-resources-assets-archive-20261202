package p115ew;

import com.github.luben.zstd.BuildConfig;
import java.io.RandomAccessFile;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ew.s */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m29992d2 = {"Lew/s;", "Lew/i;", BuildConfig.FLAVOR, "readWrite", "Ljava/io/RandomAccessFile;", "randomAccessFile", "<init>", "(ZLjava/io/RandomAccessFile;)V", BuildConfig.FLAVOR, "h", "()J", "fileOffset", BuildConfig.FLAVOR, "array", BuildConfig.FLAVOR, "arrayOffset", "byteCount", "g", "(J[BII)I", BuildConfig.FLAVOR, "f", "()V", "e", "Ljava/io/RandomAccessFile;", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4748s extends AbstractC4730i {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final RandomAccessFile randomAccessFile;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4748s(boolean z10, @NotNull RandomAccessFile randomAccessFile) {
        super(z10);
        Intrinsics.checkNotNullParameter(randomAccessFile, "randomAccessFile");
        this.randomAccessFile = randomAccessFile;
    }

    @Override // p115ew.AbstractC4730i
    /* JADX INFO: renamed from: f */
    public synchronized void mo22489f() {
        this.randomAccessFile.close();
    }

    @Override // p115ew.AbstractC4730i
    /* JADX INFO: renamed from: g */
    public synchronized int mo22490g(long fileOffset, @NotNull byte[] array, int arrayOffset, int byteCount) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.randomAccessFile.seek(fileOffset);
        int i10 = 0;
        while (i10 < byteCount) {
            int i11 = this.randomAccessFile.read(array, arrayOffset, byteCount - i10);
            if (i11 == -1) {
                if (i10 != 0) {
                    break;
                }
                return -1;
            }
            i10 += i11;
        }
        return i10;
    }

    @Override // p115ew.AbstractC4730i
    /* JADX INFO: renamed from: h */
    public synchronized long mo22491h() {
        return this.randomAccessFile.length();
    }
}
