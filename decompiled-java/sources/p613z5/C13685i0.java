package p613z5;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p583y5.AbstractC13134w;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.collections.C7209j0;
import p638kotlin.collections.C7211k0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;

/* JADX INFO: renamed from: z5.i0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, m29992d2 = {"Lz5/i0;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "c", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "Ljava/io/File;", "d", "(Landroid/content/Context;)Ljava/util/Map;", "b", "(Landroid/content/Context;)Ljava/io/File;", "a", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C13685i0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13685i0 f50000a = new C13685i0();

    /* JADX INFO: renamed from: c */
    public static final void m52150c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C13685i0 c13685i0 = f50000a;
        if (c13685i0.m52152b(context).exists()) {
            AbstractC13134w.m50183e().mo50186a(C13688j0.f50005a, "Migrating WorkDatabase to the no-backup directory");
            for (Map.Entry<File, File> entry : c13685i0.m52153d(context).entrySet()) {
                File key = entry.getKey();
                File value = entry.getValue();
                if (key.exists()) {
                    if (value.exists()) {
                        AbstractC13134w.m50183e().mo50193k(C13688j0.f50005a, "Over-writing contents of " + value);
                    }
                    AbstractC13134w.m50183e().mo50186a(C13688j0.f50005a, key.renameTo(value) ? "Migrated " + key + "to " + value : "Renaming " + key + " to " + value + " failed");
                }
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final File m52151a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File noBackupFilesDir = context.getNoBackupFilesDir();
        Intrinsics.checkNotNullExpressionValue(noBackupFilesDir, "getNoBackupFilesDir(...)");
        return noBackupFilesDir;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final File m52152b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        Intrinsics.checkNotNullExpressionValue(databasePath, "getDatabasePath(...)");
        return databasePath;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final Map<File, File> m52153d(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File fileM52152b = m52152b(context);
        File fileM52151a = m52151a(context);
        String[] strArr = C13688j0.f50006b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C7285d.m30408c(C7209j0.m30112f(strArr.length), 16));
        for (String str : strArr) {
            Pair pairM52708a = C13951s.m52708a(new File(fileM52152b.getPath() + str), new File(fileM52151a.getPath() + str));
            linkedHashMap.put(pairM52708a.m30000c(), pairM52708a.m30001d());
        }
        return C7211k0.m30125r(linkedHashMap, C13951s.m52708a(fileM52152b, fileM52151a));
    }
}
