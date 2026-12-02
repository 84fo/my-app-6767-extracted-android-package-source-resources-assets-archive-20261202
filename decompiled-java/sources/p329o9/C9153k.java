package p329o9;

import android.util.Log;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: o9.k */
/* JADX INFO: loaded from: classes.dex */
public final class C9153k {

    /* JADX INFO: renamed from: a */
    public final String f34894a;

    /* JADX INFO: renamed from: b */
    public final String f34895b;

    public C9153k(@NonNull String str) {
        this(str, null);
    }

    /* JADX INFO: renamed from: a */
    public boolean m37457a(int i10) {
        return Log.isLoggable(this.f34894a, i10);
    }

    /* JADX INFO: renamed from: b */
    public void m37458b(@NonNull String str, @NonNull String str2) {
        if (m37457a(3)) {
            Log.d(str, m37466j(str2));
        }
    }

    /* JADX INFO: renamed from: c */
    public void m37459c(@NonNull String str, @NonNull String str2, @NonNull Throwable th2) {
        if (m37457a(3)) {
            Log.d(str, m37466j(str2), th2);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m37460d(@NonNull String str, @NonNull String str2) {
        if (m37457a(6)) {
            Log.e(str, m37466j(str2));
        }
    }

    /* JADX INFO: renamed from: e */
    public void m37461e(@NonNull String str, @NonNull String str2, @NonNull Throwable th2) {
        if (m37457a(6)) {
            Log.e(str, m37466j(str2), th2);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m37462f(@NonNull String str, @NonNull String str2) {
        if (m37457a(4)) {
            Log.i(str, m37466j(str2));
        }
    }

    /* JADX INFO: renamed from: g */
    public void m37463g(@NonNull String str, @NonNull String str2) {
        if (m37457a(2)) {
            Log.v(str, m37466j(str2));
        }
    }

    /* JADX INFO: renamed from: h */
    public void m37464h(@NonNull String str, @NonNull String str2) {
        if (m37457a(5)) {
            Log.w(str, m37466j(str2));
        }
    }

    /* JADX INFO: renamed from: i */
    public void m37465i(@NonNull String str, @NonNull String str2, @NonNull Throwable th2) {
        if (m37457a(5)) {
            Log.w(str, m37466j(str2), th2);
        }
    }

    /* JADX INFO: renamed from: j */
    public final String m37466j(String str) {
        String str2 = this.f34895b;
        return str2 == null ? str : str2.concat(str);
    }

    public C9153k(@NonNull String str, String str2) {
        C9177s.m37508m(str, "log tag cannot be null");
        C9177s.m37498c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.f34894a = str;
        this.f34895b = (str2 == null || str2.length() <= 0) ? null : str2;
    }
}
