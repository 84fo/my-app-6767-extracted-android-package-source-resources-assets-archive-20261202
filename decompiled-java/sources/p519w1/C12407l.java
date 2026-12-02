package p519w1;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p548x1.C12768a;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w1.l */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a)\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0002¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, m29992d2 = {"E", "Lw1/k;", BuildConfig.FLAVOR, "key", "c", "(Lw1/k;I)Ljava/lang/Object;", BuildConfig.FLAVOR, "d", "(Lw1/k;)V", BuildConfig.FLAVOR, "a", "Ljava/lang/Object;", "DELETED", "collection"}, m29993k = 2, m29994mv = {1, 9, 0}, m29996xi = 48)
public final class C12407l {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final Object f45626a = new Object();

    @Nullable
    /* JADX INFO: renamed from: c */
    public static final <E> E m47920c(@NotNull C12406k<E> c12406k, int i10) {
        E e10;
        Intrinsics.checkNotNullParameter(c12406k, "<this>");
        int iM48559a = C12768a.m48559a(c12406k.f45623b, c12406k.f45625d, i10);
        if (iM48559a < 0 || (e10 = (E) c12406k.f45624c[iM48559a]) == f45626a) {
            return null;
        }
        return e10;
    }

    /* JADX INFO: renamed from: d */
    public static final <E> void m47921d(C12406k<E> c12406k) {
        int i10 = c12406k.f45625d;
        int[] iArr = c12406k.f45623b;
        Object[] objArr = c12406k.f45624c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f45626a) {
                if (i12 != i11) {
                    iArr[i11] = iArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        c12406k.f45622a = false;
        c12406k.f45625d = i11;
    }
}
