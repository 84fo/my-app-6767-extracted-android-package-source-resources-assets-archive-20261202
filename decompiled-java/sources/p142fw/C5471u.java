package p142fw;

import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.atomic.AtomicInteger;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: fw.u */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"Ljava/util/concurrent/atomic/AtomicInteger;", BuildConfig.FLAVOR, "bits", "a", "(Ljava/util/concurrent/atomic/AtomicInteger;I)I", "okio"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5471u {
    /* JADX INFO: renamed from: a */
    public static final int m24948a(@NotNull AtomicInteger atomicInteger, int i10) {
        int i11;
        int i12;
        Intrinsics.checkNotNullParameter(atomicInteger, "<this>");
        do {
            i11 = atomicInteger.get();
            if ((i11 & i10) != 0) {
                return 0;
            }
            i12 = i11 | i10;
        } while (!atomicInteger.compareAndSet(i11, i12));
        return i12;
    }
}
