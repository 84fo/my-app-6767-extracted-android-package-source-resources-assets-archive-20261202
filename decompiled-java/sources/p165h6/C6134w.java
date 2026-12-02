package p165h6;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.impl.WorkDatabase;
import p150g6.Preference;
import p164h5.InterfaceC6099c;

/* JADX INFO: renamed from: h6.w */
/* JADX INFO: loaded from: classes.dex */
public class C6134w {

    /* JADX INFO: renamed from: a */
    public final WorkDatabase f23476a;

    public C6134w(WorkDatabase workDatabase) {
        this.f23476a = workDatabase;
    }

    /* JADX INFO: renamed from: c */
    public static void m26701c(Context context, InterfaceC6099c interfaceC6099c) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
        if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
            long j10 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
            long j11 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
            interfaceC6099c.mo8077J();
            try {
                interfaceC6099c.mo8086t0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", Long.valueOf(j10)});
                interfaceC6099c.mo8086t0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", Long.valueOf(j11)});
                sharedPreferences.edit().clear().apply();
                interfaceC6099c.mo8085r0();
            } finally {
                interfaceC6099c.mo8076H0();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public long m26702a() {
        Long lMo25567b = this.f23476a.mo5064Y().mo25567b("last_force_stop_ms");
        if (lMo25567b != null) {
            return lMo25567b.longValue();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: b */
    public boolean m26703b() {
        Long lMo25567b = this.f23476a.mo5064Y().mo25567b("reschedule_needed");
        return lMo25567b != null && lMo25567b.longValue() == 1;
    }

    /* JADX INFO: renamed from: d */
    public void m26704d(long j10) {
        this.f23476a.mo5064Y().mo25566a(new Preference("last_force_stop_ms", Long.valueOf(j10)));
    }

    /* JADX INFO: renamed from: e */
    public void m26705e(boolean z10) {
        this.f23476a.mo5064Y().mo25566a(new Preference("reschedule_needed", z10));
    }
}
