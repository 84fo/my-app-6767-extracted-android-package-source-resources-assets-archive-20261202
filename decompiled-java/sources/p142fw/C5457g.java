package p142fw;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p115ew.C4731i0;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: fw.g */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\u00020\u0001*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {BuildConfig.FLAVOR, BuildConfig.FLAVOR, "value", "fromIndex", "toIndex", "a", "([IIII)I", "Lew/i0;", "pos", "b", "(Lew/i0;I)I", "okio"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5457g {
    /* JADX INFO: renamed from: a */
    public static final int m24891a(@NotNull int[] iArr, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        int i13 = i12 - 1;
        while (i11 <= i13) {
            int i14 = (i11 + i13) >>> 1;
            int i15 = iArr[i14];
            if (i15 < i10) {
                i11 = i14 + 1;
            } else {
                if (i15 <= i10) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return (-i11) - 1;
    }

    /* JADX INFO: renamed from: b */
    public static final int m24892b(@NotNull C4731i0 c4731i0, int i10) {
        Intrinsics.checkNotNullParameter(c4731i0, "<this>");
        int iM24891a = m24891a(c4731i0.getDirectory(), i10 + 1, 0, c4731i0.getSegments().length);
        return iM24891a >= 0 ? iM24891a : ~iM24891a;
    }
}
