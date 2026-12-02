package p619zd;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;

/* JADX INFO: renamed from: zd.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C13809i {

    /* JADX INFO: renamed from: a */
    public final String f50219a;

    public C13809i(String str) {
        this.f50219a = ("UID: [" + Process.myUid() + "]  PID: [" + Process.myPid() + "] ").concat(str);
    }

    /* JADX INFO: renamed from: e */
    public static String m52326e(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e10) {
                Log.e("PlayCore", "Unable to format ".concat(String.valueOf(str2)), e10);
                str2 = str2 + " [" + TextUtils.join(", ", objArr) + "]";
            }
        }
        return str + " : " + str2;
    }

    /* JADX INFO: renamed from: a */
    public final int m52327a(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            return Log.e("PlayCore", m52326e(this.f50219a, "Play Store app is either not installed or not the official version", objArr));
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public final int m52328b(Throwable th2, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            return Log.e("PlayCore", m52326e(this.f50219a, str, objArr), th2);
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public final int m52329c(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            return Log.i("PlayCore", m52326e(this.f50219a, str, objArr));
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public final int m52330d(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            return Log.w("PlayCore", m52326e(this.f50219a, str, objArr));
        }
        return 0;
    }
}
