package li;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: li.l */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0005J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, m29992d2 = {"Lli/l;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "id", "b", "(Ljava/lang/String;)Ljava/lang/String;", "f", BuildConfig.FLAVOR, "e", "(Ljava/lang/String;)I", "other", BuildConfig.FLAVOR, "c", "(Ljava/lang/String;Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7584l {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String id;

    public /* synthetic */ C7584l(String str) {
        this.id = str;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C7584l m31453a(String str) {
        return new C7584l(str);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static String m31454b(@NotNull String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return id2;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m31455c(String str, Object obj) {
        return (obj instanceof C7584l) && Intrinsics.m30301c(str, ((C7584l) obj).getId());
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m31456d(String str, String str2) {
        return Intrinsics.m30301c(str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static int m31457e(String str) {
        return str.hashCode();
    }

    /* JADX INFO: renamed from: f */
    public static String m31458f(String str) {
        return "RobloxId(id=" + str + ")";
    }

    public boolean equals(Object obj) {
        return m31455c(this.id, obj);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final /* synthetic */ String getId() {
        return this.id;
    }

    public int hashCode() {
        return m31457e(this.id);
    }

    public String toString() {
        return m31458f(this.id);
    }
}
