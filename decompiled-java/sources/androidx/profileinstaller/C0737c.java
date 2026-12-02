package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.util.Log;
import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.Executor;
import p093e3.ExecutorC4037n;

/* JADX INFO: renamed from: androidx.profileinstaller.c */
/* JADX INFO: loaded from: classes.dex */
public class C0737c {

    /* JADX INFO: renamed from: a */
    public static final c f3119a = new a();

    /* JADX INFO: renamed from: b */
    @NonNull
    public static final c f3120b = new b();

    /* JADX INFO: renamed from: androidx.profileinstaller.c$a */
    public class a implements c {
        @Override // androidx.profileinstaller.C0737c.c
        /* JADX INFO: renamed from: a */
        public void mo3767a(int i10, Object obj) {
        }

        @Override // androidx.profileinstaller.C0737c.c
        /* JADX INFO: renamed from: b */
        public void mo3768b(int i10, Object obj) {
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.c$b */
    public class b implements c {
        @Override // androidx.profileinstaller.C0737c.c
        /* JADX INFO: renamed from: a */
        public void mo3767a(int i10, Object obj) {
            String str;
            switch (i10) {
                case 1:
                    str = "RESULT_INSTALL_SUCCESS";
                    break;
                case 2:
                    str = "RESULT_ALREADY_INSTALLED";
                    break;
                case 3:
                    str = "RESULT_UNSUPPORTED_ART_VERSION";
                    break;
                case 4:
                    str = "RESULT_NOT_WRITABLE";
                    break;
                case 5:
                    str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                    break;
                case 6:
                    str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                    break;
                case 7:
                    str = "RESULT_IO_EXCEPTION";
                    break;
                case 8:
                    str = "RESULT_PARSE_EXCEPTION";
                    break;
                case 9:
                default:
                    str = BuildConfig.FLAVOR;
                    break;
                case 10:
                    str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                    break;
                case 11:
                    str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                    break;
            }
            if (i10 == 6 || i10 == 7 || i10 == 8) {
                Log.e("ProfileInstaller", str, (Throwable) obj);
            } else {
                Log.d("ProfileInstaller", str);
            }
        }

        @Override // androidx.profileinstaller.C0737c.c
        /* JADX INFO: renamed from: b */
        public void mo3768b(int i10, Object obj) {
            String str;
            if (i10 == 1) {
                str = "DIAGNOSTIC_CURRENT_PROFILE_EXISTS";
            } else if (i10 == 2) {
                str = "DIAGNOSTIC_CURRENT_PROFILE_DOES_NOT_EXIST";
            } else if (i10 == 3) {
                str = "DIAGNOSTIC_REF_PROFILE_EXISTS";
            } else if (i10 != 4) {
                str = i10 != 5 ? BuildConfig.FLAVOR : "DIAGNOSTIC_PROFILE_IS_COMPRESSED";
            } else {
                str = "DIAGNOSTIC_REF_PROFILE_DOES_NOT_EXIST";
            }
            Log.d("ProfileInstaller", str);
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.c$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo3767a(int i10, Object obj);

        /* JADX INFO: renamed from: b */
        void mo3768b(int i10, Object obj);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m3794b(@NonNull File file) {
        return new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
    }

    /* JADX INFO: renamed from: c */
    public static void m3795c(@NonNull Context context, @NonNull Executor executor, @NonNull c cVar) {
        m3794b(context.getFilesDir());
        m3798f(executor, cVar, 11, null);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m3796d(PackageInfo packageInfo, File file, c cVar) {
        File file2 = new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
        if (!file2.exists()) {
            return false;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file2));
            try {
                long j10 = dataInputStream.readLong();
                dataInputStream.close();
                boolean z10 = j10 == packageInfo.lastUpdateTime;
                if (z10) {
                    cVar.mo3767a(2, null);
                }
                return z10;
            } catch (Throwable th2) {
                try {
                    dataInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m3797e(@NonNull PackageInfo packageInfo, @NonNull File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th2) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m3798f(@NonNull Executor executor, @NonNull final c cVar, final int i10, final Object obj) {
        executor.execute(new Runnable() { // from class: v4.e
            @Override // java.lang.Runnable
            public final void run() {
                cVar.mo3767a(i10, obj);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public static boolean m3799g(@NonNull AssetManager assetManager, @NonNull String str, @NonNull PackageInfo packageInfo, @NonNull File file, @NonNull String str2, @NonNull Executor executor, @NonNull c cVar) {
        C0736b c0736b = new C0736b(assetManager, executor, cVar, str2, "dexopt/baseline.prof", "dexopt/baseline.profm", new File(new File("/data/misc/profiles/cur/0", str), "primary.prof"));
        if (!c0736b.m3785e()) {
            return false;
        }
        boolean zM3792m = c0736b.m3788h().m3791l().m3792m();
        if (zM3792m) {
            m3797e(packageInfo, file);
        }
        return zM3792m;
    }

    /* JADX INFO: renamed from: h */
    public static void m3800h(@NonNull Context context) {
        m3801i(context, new ExecutorC4037n(), f3119a);
    }

    /* JADX INFO: renamed from: i */
    public static void m3801i(@NonNull Context context, @NonNull Executor executor, @NonNull c cVar) {
        m3802j(context, executor, cVar, false);
    }

    /* JADX INFO: renamed from: j */
    public static void m3802j(@NonNull Context context, @NonNull Executor executor, @NonNull c cVar, boolean z10) {
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        boolean z11 = false;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z10 && m3796d(packageInfo, filesDir, cVar)) {
                Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                C0738d.m3807d(context, false);
                return;
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            if (m3799g(assets, packageName, packageInfo, filesDir, name, executor, cVar) && z10) {
                z11 = true;
            }
            C0738d.m3807d(context, z11);
        } catch (PackageManager.NameNotFoundException e10) {
            cVar.mo3767a(7, e10);
            C0738d.m3807d(context, false);
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m3803k(@NonNull Context context, @NonNull Executor executor, @NonNull c cVar) {
        try {
            m3797e(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
            m3798f(executor, cVar, 10, null);
        } catch (PackageManager.NameNotFoundException e10) {
            m3798f(executor, cVar, 7, e10);
        }
    }
}
