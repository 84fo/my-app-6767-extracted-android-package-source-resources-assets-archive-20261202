package p638kotlin.collections;

import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;
import org.jetbrains.annotations.Nullable;
import p034bu.C1414b;
import p634zt.C13932c0;
import p634zt.C13954v;
import p634zt.C13956x;
import p634zt.C13958z;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.collections.k */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a5\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\u00012\u0010\u0010\u0002\u001a\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"T", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "d", "([Ljava/lang/Object;[Ljava/lang/Object;)Z", "kotlin-stdlib"}, m29993k = 5, m29994mv = {2, 2, 0}, m29996xi = 49, m29997xs = "kotlin/collections/ArraysKt")
public class C7210k extends C7208j {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static <T> boolean m30116d(@Nullable T[] tArr, @Nullable T[] tArr2) {
        if (tArr == tArr2) {
            return true;
        }
        if (tArr == 0 || tArr2 == 0 || tArr.length != tArr2.length) {
            return false;
        }
        int length = tArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            Object[] objArr = tArr[i10];
            Object[] objArr2 = tArr2[i10];
            if (objArr != objArr2) {
                if (objArr == 0 || objArr2 == 0) {
                    return false;
                }
                if ((objArr instanceof Object[]) && (objArr2 instanceof Object[])) {
                    if (!m30116d(objArr, objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof byte[]) && (objArr2 instanceof byte[])) {
                    if (!Arrays.equals((byte[]) objArr, (byte[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof short[]) && (objArr2 instanceof short[])) {
                    if (!Arrays.equals((short[]) objArr, (short[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof int[]) && (objArr2 instanceof int[])) {
                    if (!Arrays.equals((int[]) objArr, (int[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof long[]) && (objArr2 instanceof long[])) {
                    if (!Arrays.equals((long[]) objArr, (long[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof float[]) && (objArr2 instanceof float[])) {
                    if (!Arrays.equals((float[]) objArr, (float[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof double[]) && (objArr2 instanceof double[])) {
                    if (!Arrays.equals((double[]) objArr, (double[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof char[]) && (objArr2 instanceof char[])) {
                    if (!Arrays.equals((char[]) objArr, (char[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof boolean[]) && (objArr2 instanceof boolean[])) {
                    if (!Arrays.equals((boolean[]) objArr, (boolean[]) objArr2)) {
                        return false;
                    }
                } else if ((objArr instanceof C13954v) && (objArr2 instanceof C13954v)) {
                    if (!C1414b.m7653c(((C13954v) objArr).getStorage(), ((C13954v) objArr2).getStorage())) {
                        return false;
                    }
                } else if ((objArr instanceof C13932c0) && (objArr2 instanceof C13932c0)) {
                    if (!C1414b.m7651a(((C13932c0) objArr).getStorage(), ((C13932c0) objArr2).getStorage())) {
                        return false;
                    }
                } else if ((objArr instanceof C13956x) && (objArr2 instanceof C13956x)) {
                    if (!C1414b.m7652b(((C13956x) objArr).getStorage(), ((C13956x) objArr2).getStorage())) {
                        return false;
                    }
                } else if ((objArr instanceof C13958z) && (objArr2 instanceof C13958z)) {
                    if (!C1414b.m7654d(((C13958z) objArr).getStorage(), ((C13958z) objArr2).getStorage())) {
                        return false;
                    }
                } else if (!Intrinsics.m30301c(objArr, objArr2)) {
                    return false;
                }
            }
        }
        return true;
    }
}
