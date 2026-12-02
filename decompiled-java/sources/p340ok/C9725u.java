package p340ok;

import android.app.Activity;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: ok.u */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lok/u;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/app/Activity;", "activity", BuildConfig.FLAVOR, "a", "(Landroid/app/Activity;)Z", "utils_googleRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9725u {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C9725u f36528a = new C9725u();

    /* JADX INFO: renamed from: a */
    public static final boolean m38982a(@Nullable Activity activity) {
        boolean z10 = false;
        if (activity == null) {
            C9721q.m38942b("PasskeyCreationCheck", "Passkey unavailable: activity is null.");
            return false;
        }
        boolean zM38940a = C9720p.m38940a(activity);
        boolean zM38934b = C9716l.m38934b(activity);
        if (zM38940a && zM38934b) {
            z10 = true;
        }
        C9721q.m38942b("PasskeyCreationCheck", "Passkey availability on device: deviceSecure=" + zM38940a + ", googlePlayServicesAvailable=" + zM38934b + ", available=" + z10);
        return z10;
    }
}
