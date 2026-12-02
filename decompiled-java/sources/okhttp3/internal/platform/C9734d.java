package okhttp3.internal.platform;

import android.content.Context;
import android.os.Build;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p576xv.InterfaceC12984c;
import p606yv.C13426c;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: okhttp3.internal.platform.d */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR(\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m29992d2 = {"Lokhttp3/internal/platform/d;", BuildConfig.FLAVOR, "<init>", "()V", "Lokhttp3/internal/platform/c;", "a", "()Lokhttp3/internal/platform/c;", BuildConfig.FLAVOR, "c", "()Z", "isAndroid", "Landroid/content/Context;", "value", "b", "()Landroid/content/Context;", "d", "(Landroid/content/Context;)V", "applicationContext", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9734d {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C9734d f36545a = new C9734d();

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C9733c m39029a() {
        C13426c.f48979a.m51143b();
        C9733c c9733cM39010a = C9731a.INSTANCE.m39010a();
        if (c9733cM39010a == null) {
            c9733cM39010a = C9732b.INSTANCE.m39015a();
        }
        if (c9733cM39010a != null) {
            return c9733cM39010a;
        }
        throw new IllegalStateException("Expected Android API level 21+ but was " + Build.VERSION.SDK_INT);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final Context m39030b() {
        Object objM39027e = C9733c.INSTANCE.m39027e();
        InterfaceC12984c interfaceC12984c = objM39027e instanceof InterfaceC12984c ? (InterfaceC12984c) objM39027e : null;
        if (interfaceC12984c != null) {
            return interfaceC12984c.getApplicationContext();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m39031c() {
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final void m39032d(@Nullable Context context) {
        Object objM39027e = C9733c.INSTANCE.m39027e();
        InterfaceC12984c interfaceC12984c = objM39027e instanceof InterfaceC12984c ? (InterfaceC12984c) objM39027e : null;
        if (interfaceC12984c != null) {
            interfaceC12984c.mo38999a(context);
        }
    }
}
