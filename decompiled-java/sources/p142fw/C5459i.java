package p142fw;

import com.github.luben.zstd.BuildConfig;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: fw.i */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\t\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"Lfw/i;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "entryCount", "centralDirectoryOffset", BuildConfig.FLAVOR, "commentByteCount", "<init>", "(JJI)V", "a", "J", "c", "()J", "b", "I", "()I", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5459i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long entryCount;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long centralDirectoryOffset;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int commentByteCount;

    public C5459i(long j10, long j11, int i10) {
        this.entryCount = j10;
        this.centralDirectoryOffset = j11;
        this.commentByteCount = i10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getCentralDirectoryOffset() {
        return this.centralDirectoryOffset;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getCommentByteCount() {
        return this.commentByteCount;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getEntryCount() {
        return this.entryCount;
    }
}
