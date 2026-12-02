package de;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;

/* JADX INFO: renamed from: de.q1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3758q1 {

    /* JADX INFO: renamed from: a */
    public final String f15875a;

    public C3758q1(String str) {
        this.f15875a = ("UID: [" + Process.myUid() + "]  PID: [" + Process.myPid() + "] ").concat(str);
    }

    /* JADX INFO: renamed from: f */
    public static String m19365f(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e10) {
                Log.e("PlayCore", "Unable to format ".concat(str2), e10);
                str2 = str2 + " [" + TextUtils.join(", ", objArr) + "]";
            }
        }
        return str + " : " + str2;
    }

    /* JADX INFO: renamed from: a */
    public final int m19366a(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 3)) {
            return Log.d("PlayCore", m19365f(this.f15875a, str, objArr));
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public final int m19367b(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            return Log.e("PlayCore", m19365f(this.f15875a, str, objArr));
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public final int m19368c(Throwable th2, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            return Log.e("PlayCore", m19365f(this.f15875a, str, objArr), th2);
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public final int m19369d(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            return Log.i("PlayCore", m19365f(this.f15875a, str, objArr));
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final int m19370e(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            return Log.w("PlayCore", m19365f(this.f15875a, str, objArr));
        }
        return 0;
    }
}
