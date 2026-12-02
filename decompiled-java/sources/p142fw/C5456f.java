package p142fw;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p115ew.C4716b;
import p115ew.C4722e;
import p115ew.C4728h;
import p115ew.buffer;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: fw.f */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001aA\u0010\t\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a;\u0010\r\u001a\u00020\f*\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lew/f0;", "Lew/h;", "bytes", BuildConfig.FLAVOR, "bytesOffset", "byteCount", BuildConfig.FLAVOR, "fromIndex", "toIndex", "a", "(Lew/f0;Lew/h;IIJJ)J", "Lew/e;", BuildConfig.FLAVOR, "c", "(Lew/e;Lew/h;IIJJ)Z", "okio"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5456f {
    /* JADX INFO: renamed from: a */
    public static final long m24888a(@NotNull buffer c4725f0, @NotNull C4728h c4728h, int i10, int i11, long j10, long j11) {
        Intrinsics.checkNotNullParameter(c4725f0, "<this>");
        C4728h bytes = c4728h;
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        int i12 = i10;
        long j12 = i11;
        C4716b.m22297b(bytes.m22450I(), i12, j12);
        if (c4725f0.closed) {
            throw new IllegalStateException("closed");
        }
        long jMax = j10;
        while (true) {
            long jM24852b = C5451a.m24852b(c4725f0.bufferField, bytes, jMax, j11, i12, i11);
            if (jM24852b != -1) {
                return jM24852b;
            }
            long size = (c4725f0.bufferField.getSize() - j12) + 1;
            if (size >= j11) {
                return -1L;
            }
            long j13 = jMax;
            if (!m24890c(c4725f0.bufferField, c4728h, i10, i11, j13, j11) || c4725f0.com.appsflyer.sdk_base.referrer.Payload.SOURCE java.lang.String.mo22351f3(c4725f0.bufferField, 8192L) == -1) {
                return -1L;
            }
            jMax = Math.max(j13, size);
            bytes = c4728h;
            i12 = i10;
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ long m24889b(buffer c4725f0, C4728h c4728h, int i10, int i11, long j10, long j11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        int i13 = i10;
        if ((i12 & 4) != 0) {
            i11 = c4728h.m22450I();
        }
        return m24888a(c4725f0, c4728h, i13, i11, j10, (i12 & 16) != 0 ? Long.MAX_VALUE : j11);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m24890c(C4722e c4722e, C4728h c4728h, int i10, int i11, long j10, long j11) {
        if (c4722e.getSize() < j11) {
            return true;
        }
        int iMax = (int) Math.max(1L, (c4722e.getSize() - j11) + 1);
        int iMin = ((int) Math.min(i11, (c4722e.getSize() - j10) + 1)) - 1;
        if (iMax > iMin) {
            return false;
        }
        int i12 = iMin;
        while (true) {
            C4722e c4722e2 = c4722e;
            C4728h c4728h2 = c4728h;
            int i13 = i10;
            if (c4722e2.m22417u(c4722e.getSize() - ((long) i12), c4728h2, i13, i12)) {
                return true;
            }
            if (i12 == iMax) {
                return false;
            }
            i12--;
            c4722e = c4722e2;
            c4728h = c4728h2;
            i10 = i13;
        }
    }
}
