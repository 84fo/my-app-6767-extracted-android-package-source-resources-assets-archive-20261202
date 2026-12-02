package p634zt;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: zt.b0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0013\u0010\u0014\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0015"}, m29992d2 = {"Lzt/b0;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "data", "b", "(S)S", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", BuildConfig.FLAVOR, "e", "(S)Ljava/lang/String;", "a", "S", "getData$annotations", "()V", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13930b0 implements Comparable<C13930b0> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final short data;

    public /* synthetic */ C13930b0(short s8) {
        this.data = s8;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C13930b0 m52662a(short s8) {
        return new C13930b0(s8);
    }

    /* JADX INFO: renamed from: b */
    public static short m52663b(short s8) {
        return s8;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m52664c(short s8, Object obj) {
        return (obj instanceof C13930b0) && s8 == ((C13930b0) obj).getData();
    }

    /* JADX INFO: renamed from: d */
    public static int m52665d(short s8) {
        return Short.hashCode(s8);
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static String m52666e(short s8) {
        return String.valueOf(s8 & 65535);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(C13930b0 c13930b0) {
        return Intrinsics.m30304f(getData() & 65535, c13930b0.getData() & 65535);
    }

    public boolean equals(Object other) {
        return m52664c(this.data, other);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final /* synthetic */ short getData() {
        return this.data;
    }

    public int hashCode() {
        return m52665d(this.data);
    }

    @NotNull
    public String toString() {
        return m52666e(this.data);
    }
}
