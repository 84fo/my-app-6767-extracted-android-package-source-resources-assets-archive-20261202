package p216jb;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;

/* JADX INFO: renamed from: jb.d */
/* JADX INFO: loaded from: classes.dex */
public final class C6817d {

    /* JADX INFO: renamed from: a */
    public final String f26243a;

    public C6817d(String str) {
        this.f26243a = ("UID: [" + Process.myUid() + "]  PID: [" + Process.myPid() + "] ").concat(str);
    }

    /* JADX INFO: renamed from: e */
    public static String m28765e(String str, String str2, Object... objArr) {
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
    public final int m28766a(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            return Log.e("PlayCore", m28765e(this.f26243a, "onError(%d)", objArr));
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public final int m28767b(Throwable th2, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            return Log.e("PlayCore", m28765e(this.f26243a, str, objArr), th2);
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public final int m28768c(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            return Log.i("PlayCore", m28765e(this.f26243a, str, objArr));
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public final int m28769d(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            return Log.w("PlayCore", m28765e(this.f26243a, str, objArr));
        }
        return 0;
    }
}
