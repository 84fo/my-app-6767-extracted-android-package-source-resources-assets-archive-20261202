package p634zt;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: zt.w */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0012\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0014"}, m29992d2 = {"Lzt/w;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "data", "b", "(I)I", "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", BuildConfig.FLAVOR, "e", "(I)Ljava/lang/String;", "a", "I", "getData$annotations", "()V", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13955w implements Comparable<C13955w> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int data;

    public /* synthetic */ C13955w(int i10) {
        this.data = i10;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C13955w m52727a(int i10) {
        return new C13955w(i10);
    }

    /* JADX INFO: renamed from: b */
    public static int m52728b(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m52729c(int i10, Object obj) {
        return (obj instanceof C13955w) && i10 == ((C13955w) obj).getData();
    }

    /* JADX INFO: renamed from: d */
    public static int m52730d(int i10) {
        return Integer.hashCode(i10);
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static String m52731e(int i10) {
        return String.valueOf(((long) i10) & 4294967295L);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(C13955w c13955w) {
        return C13938f0.m52682a(getData(), c13955w.getData());
    }

    public boolean equals(Object other) {
        return m52729c(this.data, other);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final /* synthetic */ int getData() {
        return this.data;
    }

    public int hashCode() {
        return m52730d(this.data);
    }

    @NotNull
    public String toString() {
        return m52731e(this.data);
    }
}
