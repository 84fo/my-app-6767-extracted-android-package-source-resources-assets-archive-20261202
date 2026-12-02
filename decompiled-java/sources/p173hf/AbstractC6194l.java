package p173hf;

import android.os.SystemClock;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: hf.l */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6194l {
    @NonNull
    /* JADX INFO: renamed from: a */
    public static AbstractC6194l m26843a(long j10, long j11, long j12) {
        return new C6183a(j10, j11, j12);
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public static AbstractC6194l m26844e() {
        return m26843a(System.currentTimeMillis(), SystemClock.elapsedRealtime(), SystemClock.uptimeMillis());
    }

    /* JADX INFO: renamed from: b */
    public abstract long mo26804b();

    /* JADX INFO: renamed from: c */
    public abstract long mo26805c();

    /* JADX INFO: renamed from: d */
    public abstract long mo26806d();
}
