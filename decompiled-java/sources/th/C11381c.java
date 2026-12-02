package th;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.p050db.RobloxDatabase;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p582y4.C13077n;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: th.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\nR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000f¨\u0006\u0011"}, m29992d2 = {"Lth/c;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "userId", "Lcom/roblox/client/db/RobloxDatabase;", "c", "(Landroid/content/Context;Ljava/lang/String;)Lcom/roblox/client/db/RobloxDatabase;", "b", "(Landroid/content/Context;)Lcom/roblox/client/db/RobloxDatabase;", "a", BuildConfig.FLAVOR, "Ljava/util/Map;", "databaseMap", "database_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11381c {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C11381c f41815a = new C11381c();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Map<String, RobloxDatabase> databaseMap = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final RobloxDatabase m44496a(Context context, String userId) {
        return (RobloxDatabase) C13077n.m49970a(context, RobloxDatabase.class, "roblox-database-" + userId).m50030e(true).m50029d();
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final RobloxDatabase m44497b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return m44498c(context, "default");
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final synchronized RobloxDatabase m44498c(@NotNull Context context, @NotNull String userId) {
        RobloxDatabase robloxDatabase;
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(userId, "userId");
            Map<String, RobloxDatabase> map = databaseMap;
            robloxDatabase = map.get(userId);
            if (robloxDatabase == null) {
                synchronized (this) {
                    robloxDatabase = map.get(userId);
                    if (robloxDatabase == null) {
                        RobloxDatabase robloxDatabaseM44496a = f41815a.m44496a(context, userId);
                        map.put(userId, robloxDatabaseM44496a);
                        robloxDatabase = robloxDatabaseM44496a;
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return robloxDatabase;
    }
}
