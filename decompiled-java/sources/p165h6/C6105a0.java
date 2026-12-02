package p165h6;

import android.content.Context;
import android.os.PowerManager;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p583y5.AbstractC13134w;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h6.a0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a#\u0010\u0006\u001a\u00060\u0004R\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\"\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\b¨\u0006\n"}, m29992d2 = {"Landroid/content/Context;", "context", BuildConfig.FLAVOR, "tag", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/os/PowerManager$WakeLock;", "Ljava/lang/String;", "TAG", "work-runtime_release"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6105a0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final String f23426a;

    static {
        String strM50185i = AbstractC13134w.m50185i("WakeLocks");
        Intrinsics.checkNotNullExpressionValue(strM50185i, "tagWithPrefix(...)");
        f23426a = strM50185i;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final PowerManager.WakeLock m26637a(@NotNull Context context, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Object systemService = context.getApplicationContext().getSystemService("power");
        Intrinsics.m30302d(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        String str = "WorkManager: " + tag;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemService).newWakeLock(1, str);
        C6107b0 c6107b0 = C6107b0.f23429a;
        synchronized (c6107b0) {
            c6107b0.m26638a().put(wakeLockNewWakeLock, str);
        }
        Intrinsics.checkNotNull(wakeLockNewWakeLock);
        return wakeLockNewWakeLock;
    }
}
