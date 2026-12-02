package p501v9;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import p329o9.C9177s;

/* JADX INFO: renamed from: v9.g */
/* JADX INFO: loaded from: classes.dex */
public final class C12001g {

    /* JADX INFO: renamed from: a */
    public static final String[] f44009a = {"android.", "com.android.", "dalvik.", "java.", "javax."};

    /* JADX INFO: renamed from: a */
    public static boolean m46539a(@NonNull Context context, @NonNull Throwable th2) {
        try {
            C9177s.m37507l(context);
            C9177s.m37507l(th2);
            return false;
        } catch (Exception e10) {
            Log.e("CrashUtils", "Error adding exception to DropBox!", e10);
            return false;
        }
    }
}
