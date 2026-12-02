package p165h6;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.impl.WorkDatabase;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p150g6.Preference;
import p164h5.InterfaceC6099c;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h6.o */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"Landroidx/work/impl/WorkDatabase;", BuildConfig.FLAVOR, "key", BuildConfig.FLAVOR, "d", "(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;)I", "value", BuildConfig.FLAVOR, "e", "(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;I)V", "Landroid/content/Context;", "context", "Lh5/c;", "sqLiteDatabase", "c", "(Landroid/content/Context;Lh5/c;)V", "work-runtime_release"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6126o {
    /* JADX INFO: renamed from: c */
    public static final void m26681c(@NotNull Context context, @NotNull InterfaceC6099c sqLiteDatabase) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.id", 0);
        if (sharedPreferences.contains("next_job_scheduler_id") || sharedPreferences.contains("next_job_scheduler_id")) {
            int i10 = sharedPreferences.getInt("next_job_scheduler_id", 0);
            int i11 = sharedPreferences.getInt("next_alarm_manager_id", 0);
            sqLiteDatabase.mo8077J();
            try {
                sqLiteDatabase.mo8086t0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_job_scheduler_id", Integer.valueOf(i10)});
                sqLiteDatabase.mo8086t0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_alarm_manager_id", Integer.valueOf(i11)});
                sharedPreferences.edit().clear().apply();
                sqLiteDatabase.mo8085r0();
            } finally {
                sqLiteDatabase.mo8076H0();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static final int m26682d(WorkDatabase workDatabase, String str) {
        Long lMo25567b = workDatabase.mo5064Y().mo25567b(str);
        int iLongValue = lMo25567b != null ? (int) lMo25567b.longValue() : 0;
        m26683e(workDatabase, str, iLongValue != Integer.MAX_VALUE ? iLongValue + 1 : 0);
        return iLongValue;
    }

    /* JADX INFO: renamed from: e */
    public static final void m26683e(WorkDatabase workDatabase, String str, int i10) {
        workDatabase.mo5064Y().mo25566a(new Preference(str, Long.valueOf(i10)));
    }
}
