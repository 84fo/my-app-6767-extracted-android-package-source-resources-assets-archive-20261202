package bh;

import android.os.AsyncTask;
import android.os.Build;
import com.roblox.engine.jni.NativeSettingsInterface;
import java.io.File;

/* JADX INFO: renamed from: bh.v */
/* JADX INFO: loaded from: classes2.dex */
public class C1314v {

    /* JADX INFO: renamed from: b */
    public static C1314v f5643b;

    /* JADX INFO: renamed from: a */
    public boolean f5644a = false;

    /* JADX INFO: renamed from: bh.v$a */
    public class a extends AsyncTask<Void, Void, Boolean> {
        public a(c cVar) {
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean doInBackground(Void... voidArr) {
            return Boolean.valueOf(C1314v.this.m6919e() || C1314v.this.m6920f());
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Boolean bool) {
            C1314v.this.f5644a = bool.booleanValue();
        }
    }

    /* JADX INFO: renamed from: bh.v$b */
    public enum b {
        UNKNOWN,
        ARM32,
        ARM64,
        X86_64;

        /* JADX INFO: renamed from: b */
        public static b m6926b(int i10) {
            if (i10 == 1) {
                return ARM32;
            }
            if (i10 != 2) {
                return i10 != 3 ? UNKNOWN : X86_64;
            }
            return ARM64;
        }
    }

    /* JADX INFO: renamed from: bh.v$c */
    public interface c {
    }

    /* JADX INFO: renamed from: g */
    public static C1314v m6917g() {
        C1314v c1314v = f5643b;
        if (c1314v != null) {
            return c1314v;
        }
        synchronized (C1314v.class) {
            try {
                if (f5643b == null) {
                    f5643b = new C1314v();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f5643b;
    }

    /* JADX INFO: renamed from: d */
    public void m6918d(c cVar) {
        new a(cVar).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m6919e() {
        String str = Build.TAGS;
        return str != null && str.contains("test-keys");
    }

    /* JADX INFO: renamed from: f */
    public final boolean m6920f() {
        String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"};
        for (int i10 = 0; i10 < 10; i10++) {
            try {
                if (new File(strArr[i10]).exists()) {
                    return true;
                }
            } catch (SecurityException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public boolean m6921h() {
        return this.f5644a;
    }

    /* JADX INFO: renamed from: i */
    public b m6922i() {
        return b.m6926b(NativeSettingsInterface.getRunningArchitecture());
    }
}
