package p519w1;

import com.github.luben.zstd.BuildConfig;
import java.util.ConcurrentModificationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p548x1.C12768a;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w1.d */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0004\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a1\u0010\b\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\n\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u000e\u001a\u00020\r\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\f\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"E", "Lw1/b;", BuildConfig.FLAVOR, "hash", "b", "(Lw1/b;I)I", BuildConfig.FLAVOR, "key", "c", "(Lw1/b;Ljava/lang/Object;I)I", "d", "(Lw1/b;)I", "size", BuildConfig.FLAVOR, "a", "(Lw1/b;I)V", "collection"}, m29993k = 2, m29994mv = {1, 9, 0}, m29996xi = 48)
public final class C12399d {
    /* JADX INFO: renamed from: a */
    public static final <E> void m47874a(@NotNull C12397b<E> c12397b, int i10) {
        Intrinsics.checkNotNullParameter(c12397b, "<this>");
        c12397b.m47870i(new int[i10]);
        c12397b.m47869h(new Object[i10]);
    }

    /* JADX INFO: renamed from: b */
    public static final <E> int m47875b(@NotNull C12397b<E> c12397b, int i10) {
        Intrinsics.checkNotNullParameter(c12397b, "<this>");
        try {
            return C12768a.m48559a(c12397b.getHashes(), c12397b.m47867f(), i10);
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: c */
    public static final <E> int m47876c(@NotNull C12397b<E> c12397b, @Nullable Object obj, int i10) {
        Intrinsics.checkNotNullParameter(c12397b, "<this>");
        int iM47867f = c12397b.m47867f();
        if (iM47867f == 0) {
            return -1;
        }
        int iM47875b = m47875b(c12397b, i10);
        if (iM47875b < 0 || Intrinsics.m30301c(obj, c12397b.getArray()[iM47875b])) {
            return iM47875b;
        }
        int i11 = iM47875b + 1;
        while (i11 < iM47867f && c12397b.getHashes()[i11] == i10) {
            if (Intrinsics.m30301c(obj, c12397b.getArray()[i11])) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iM47875b - 1; i12 >= 0 && c12397b.getHashes()[i12] == i10; i12--) {
            if (Intrinsics.m30301c(obj, c12397b.getArray()[i12])) {
                return i12;
            }
        }
        return ~i11;
    }

    /* JADX INFO: renamed from: d */
    public static final <E> int m47877d(@NotNull C12397b<E> c12397b) {
        Intrinsics.checkNotNullParameter(c12397b, "<this>");
        return m47876c(c12397b, null, 0);
    }
}
