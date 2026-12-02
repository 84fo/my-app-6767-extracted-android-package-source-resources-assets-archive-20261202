package p584y6;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p019av.InterfaceC0965d2;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y6.b */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0081@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0013"}, m29992d2 = {"Ly6/b;", "Ly6/q;", "Lav/d2;", "job", "f", "(Lav/d2;)Lav/d2;", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Lav/d2;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13143b implements InterfaceC13158q {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0965d2 job;

    public /* synthetic */ C13143b(InterfaceC0965d2 interfaceC0965d2) {
        this.job = interfaceC0965d2;
    }

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ C13143b m50222d(InterfaceC0965d2 interfaceC0965d2) {
        return new C13143b(interfaceC0965d2);
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public static InterfaceC0965d2 m50223f(@NotNull InterfaceC0965d2 interfaceC0965d2) {
        return interfaceC0965d2;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m50224g(InterfaceC0965d2 interfaceC0965d2, Object obj) {
        return (obj instanceof C13143b) && Intrinsics.m30301c(interfaceC0965d2, ((C13143b) obj).getJob());
    }

    /* JADX INFO: renamed from: h */
    public static int m50225h(InterfaceC0965d2 interfaceC0965d2) {
        return interfaceC0965d2.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public static String m50226i(InterfaceC0965d2 interfaceC0965d2) {
        return "BaseRequestDelegate(job=" + interfaceC0965d2 + ')';
    }

    public boolean equals(Object other) {
        return m50224g(this.job, other);
    }

    public int hashCode() {
        return m50225h(this.job);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final /* synthetic */ InterfaceC0965d2 getJob() {
        return this.job;
    }

    public String toString() {
        return m50226i(this.job);
    }
}
