package p047ce;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: ce.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1543e {
    /* JADX INFO: renamed from: b */
    public static AbstractC1543e m8289b(int i10, int i11, int i12, long j10, long j11, List<String> list, List<String> list2) {
        if (i11 != 8) {
            return new C1547g(i10, i11, i12, j10, j11, list, list2, null, null);
        }
        throw new IllegalArgumentException("REQUIRES_USER_CONFIRMATION state not supported.");
    }

    /* JADX INFO: renamed from: n */
    public static AbstractC1543e m8290n(Bundle bundle) {
        return new C1547g(bundle.getInt("session_id"), bundle.getInt("status"), bundle.getInt("error_code"), bundle.getLong("bytes_downloaded"), bundle.getLong("total_bytes_to_download"), bundle.getStringArrayList("module_names"), bundle.getStringArrayList("languages"), (PendingIntent) bundle.getParcelable("user_confirmation_intent"), bundle.getParcelableArrayList("split_file_intents"));
    }

    /* JADX INFO: renamed from: a */
    public abstract long mo8291a();

    /* JADX INFO: renamed from: c */
    public abstract int mo8292c();

    /* JADX INFO: renamed from: d */
    public boolean m8293d() {
        int iMo8298i = mo8298i();
        return iMo8298i == 0 || iMo8298i == 5 || iMo8298i == 6 || iMo8298i == 7;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public List<String> m8294e() {
        return mo8300k() != null ? new ArrayList(mo8300k()) : new ArrayList();
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public List<String> m8295f() {
        return mo8301l() != null ? new ArrayList(mo8301l()) : new ArrayList();
    }

    @Deprecated
    /* JADX INFO: renamed from: g */
    public abstract PendingIntent mo8296g();

    /* JADX INFO: renamed from: h */
    public abstract int mo8297h();

    /* JADX INFO: renamed from: i */
    public abstract int mo8298i();

    /* JADX INFO: renamed from: j */
    public abstract long mo8299j();

    /* JADX INFO: renamed from: k */
    public abstract List mo8300k();

    /* JADX INFO: renamed from: l */
    public abstract List mo8301l();

    /* JADX INFO: renamed from: m */
    public abstract List mo8302m();
}
