package com.roblox.universalapp.achievement;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import gm.InterfaceC5943b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p582y4.AbstractC13084u;
import p582y4.C13077n;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00072\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m29992d2 = {"Lcom/roblox/universalapp/achievement/AchievementDatabase;", "Ly4/u;", "<init>", "()V", "Lgm/b;", "Z", "()Lgm/b;", "o", "a", "database_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public abstract class AchievementDatabase extends AbstractC13084u {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p */
    @Nullable
    public static volatile AchievementDatabase f12821p;

    /* JADX INFO: renamed from: com.roblox.universalapp.achievement.AchievementDatabase$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"Lcom/roblox/universalapp/achievement/AchievementDatabase$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/roblox/universalapp/achievement/AchievementDatabase;", "a", "(Landroid/content/Context;)Lcom/roblox/universalapp/achievement/AchievementDatabase;", "INSTANCE", "Lcom/roblox/universalapp/achievement/AchievementDatabase;", "database_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final AchievementDatabase m16445a(@NotNull Context context) {
            AchievementDatabase achievementDatabase;
            Intrinsics.checkNotNullParameter(context, "context");
            AchievementDatabase achievementDatabase2 = AchievementDatabase.f12821p;
            if (achievementDatabase2 != null) {
                return achievementDatabase2;
            }
            synchronized (this) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                AbstractC13084u abstractC13084uM50029d = C13077n.m49970a(applicationContext, AchievementDatabase.class, "achievement_db").m50029d();
                AchievementDatabase.f12821p = (AchievementDatabase) abstractC13084uM50029d;
                achievementDatabase = (AchievementDatabase) abstractC13084uM50029d;
            }
            return achievementDatabase;
        }

        public Companion() {
        }
    }

    @NotNull
    /* JADX INFO: renamed from: Z */
    public abstract InterfaceC5943b mo16444Z();
}
