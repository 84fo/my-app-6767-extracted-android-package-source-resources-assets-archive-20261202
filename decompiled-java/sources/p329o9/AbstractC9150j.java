package p329o9;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import p242k9.C7038b;

/* JADX INFO: renamed from: o9.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9150j {

    /* JADX INFO: renamed from: a */
    public static final Object f34886a = new Object();

    /* JADX INFO: renamed from: b */
    public static int f34887b = 9;

    /* JADX INFO: renamed from: c */
    public static C9179s1 f34888c = null;

    /* JADX INFO: renamed from: d */
    public static HandlerThread f34889d = null;

    /* JADX INFO: renamed from: e */
    public static Executor f34890e = null;

    /* JADX INFO: renamed from: f */
    public static boolean f34891f = false;

    @NonNull
    /* JADX INFO: renamed from: a */
    public static AbstractC9150j m37452a(@NonNull Context context) {
        synchronized (f34886a) {
            try {
                if (f34888c == null) {
                    f34888c = new C9179s1(context.getApplicationContext(), f34891f ? m37453b().getLooper() : context.getMainLooper(), f34890e);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f34888c;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static HandlerThread m37453b() {
        synchronized (f34886a) {
            try {
                HandlerThread handlerThread = f34889d;
                if (handlerThread != null) {
                    return handlerThread;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", f34887b);
                f34889d = handlerThread2;
                handlerThread2.start();
                return f34889d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract C7038b mo37454c(C9170p1 c9170p1, ServiceConnection serviceConnection, String str, Executor executor);

    /* JADX INFO: renamed from: d */
    public final void m37455d(@NonNull String str, @NonNull String str2, int i10, @NonNull ServiceConnection serviceConnection, @NonNull String str3, boolean z10) {
        mo37456e(new C9170p1(str, str2, 4225, z10), serviceConnection, str3);
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo37456e(C9170p1 c9170p1, ServiceConnection serviceConnection, String str);
}
