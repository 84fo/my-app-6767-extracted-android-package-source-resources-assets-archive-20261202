package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import java.io.File;

/* JADX INFO: renamed from: androidx.profileinstaller.a */
/* JADX INFO: loaded from: classes.dex */
public class C0735a {

    /* JADX INFO: renamed from: androidx.profileinstaller.a$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static File m3778a(Context context) {
            return context.getCodeCacheDir();
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.a$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static Context m3779a(Context context) {
            return context.createDeviceProtectedStorageContext();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3776a(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z10 = true;
        for (File file2 : fileArrListFiles) {
            z10 = m3776a(file2) && z10;
        }
        return z10;
    }

    /* JADX INFO: renamed from: b */
    public static void m3777b(@NonNull Context context, @NonNull ProfileInstallReceiver.C0732a c0732a) {
        if (m3776a(Build.VERSION.SDK_INT >= 34 ? b.m3779a(context).getCacheDir() : a.m3778a(b.m3779a(context)))) {
            c0732a.mo3767a(14, null);
        } else {
            c0732a.mo3767a(15, null);
        }
    }
}
