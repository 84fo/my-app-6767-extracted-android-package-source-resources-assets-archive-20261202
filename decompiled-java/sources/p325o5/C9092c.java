package p325o5;

import android.os.Trace;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: o5.c */
/* JADX INFO: loaded from: classes.dex */
public final class C9092c {
    /* JADX INFO: renamed from: a */
    public static void m37201a(@NonNull String str, int i10) {
        Trace.beginAsyncSection(str, i10);
    }

    /* JADX INFO: renamed from: b */
    public static void m37202b(@NonNull String str, int i10) {
        Trace.endAsyncSection(str, i10);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m37203c() {
        return Trace.isEnabled();
    }

    /* JADX INFO: renamed from: d */
    public static void m37204d(@NonNull String str, int i10) {
        Trace.setCounter(str, i10);
    }
}
