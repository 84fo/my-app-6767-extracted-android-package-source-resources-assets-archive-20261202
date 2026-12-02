package sv;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sv.f */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\bJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\b¨\u0006\u000f"}, m29992d2 = {"Lsv/f;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "method", BuildConfig.FLAVOR, "a", "(Ljava/lang/String;)Z", "f", "c", "e", "d", "requestMethod", "b", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11125f {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C11125f f41188a = new C11125f();

    /* JADX INFO: renamed from: a */
    public static final boolean m43787a(@NotNull String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        return Intrinsics.m30301c(method, "POST") || Intrinsics.m30301c(method, "PATCH") || Intrinsics.m30301c(method, "PUT") || Intrinsics.m30301c(method, "DELETE") || Intrinsics.m30301c(method, "MOVE");
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m43788c(@NotNull String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        return (Intrinsics.m30301c(method, "GET") || Intrinsics.m30301c(method, "HEAD")) ? false : true;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m43789f(@NotNull String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        return Intrinsics.m30301c(method, "POST") || Intrinsics.m30301c(method, "PUT") || Intrinsics.m30301c(method, "PATCH") || Intrinsics.m30301c(method, "PROPPATCH") || Intrinsics.m30301c(method, "QUERY") || Intrinsics.m30301c(method, "REPORT");
    }

    /* JADX INFO: renamed from: b */
    public final boolean m43790b(@NotNull String requestMethod) {
        Intrinsics.checkNotNullParameter(requestMethod, "requestMethod");
        return Intrinsics.m30301c(requestMethod, "GET") || Intrinsics.m30301c(requestMethod, "QUERY");
    }

    /* JADX INFO: renamed from: d */
    public final boolean m43791d(@NotNull String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        return !Intrinsics.m30301c(method, "PROPFIND");
    }

    /* JADX INFO: renamed from: e */
    public final boolean m43792e(@NotNull String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        return Intrinsics.m30301c(method, "PROPFIND");
    }
}
