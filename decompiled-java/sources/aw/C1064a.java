package aw;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build;
import com.github.luben.zstd.BuildConfig;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.internal.platform.C9734d;
import org.jetbrains.annotations.NotNull;
import p115ew.C4751v;
import p115ew.InterfaceC4737l0;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: aw.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, m29992d2 = {"Law/a;", "Law/b;", BuildConfig.FLAVOR, "path", "<init>", "(Ljava/lang/String;)V", "Lew/l0;", "e", "()Lew/l0;", "g", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "h", "a", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C1064a extends AbstractC1065b {

    /* JADX INFO: renamed from: i */
    @NotNull
    public static final String f4451i = "PublicSuffixDatabase.list";

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final String path;

    public C1064a(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
    }

    @Override // aw.AbstractC1065b
    @NotNull
    /* JADX INFO: renamed from: e */
    public InterfaceC4737l0 mo5972e() throws IOException {
        Context contextM39030b = C9734d.f36545a.m39030b();
        AssetManager assets = contextM39030b != null ? contextM39030b.getAssets() : null;
        if (assets == null) {
            if (Build.FINGERPRINT == null) {
                throw new IOException("Platform applicationContext not initialized. Possibly running Android unit test without Robolectric. Android tests should run with Robolectric and call OkHttp.initialize before test");
            }
            throw new IOException("Platform applicationContext not initialized. Startup Initializer possibly disabled, call OkHttp.initialize before test.");
        }
        InputStream inputStreamOpen = assets.open(mo5971d());
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
        return C4751v.m22563j(inputStreamOpen);
    }

    @Override // aw.AbstractC1065b
    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter and merged with bridge method [inline-methods] */
    public String mo5971d() {
        return this.path;
    }

    public /* synthetic */ C1064a(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? f4451i : str);
    }
}
