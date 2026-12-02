package gb;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import java.util.concurrent.atomic.AtomicReference;
import la.C7510e;
import p169ha.C6163o;
import p329o9.C9177s;

/* JADX INFO: renamed from: gb.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5814i0 {

    /* JADX INFO: renamed from: e */
    public static final AtomicReference f22872e = new AtomicReference();

    /* JADX INFO: renamed from: f */
    public static boolean f22873f = false;

    /* JADX INFO: renamed from: a */
    public final Application f22874a;

    /* JADX INFO: renamed from: b */
    public final C5821k f22875b;

    /* JADX INFO: renamed from: c */
    public final C6163o f22876c;

    /* JADX INFO: renamed from: d */
    public final C7510e f22877d;

    public C5814i0(Application application, C5821k c5821k, C6163o c6163o, C7510e c7510e) {
        this.f22874a = application;
        this.f22875b = c5821k;
        this.f22876c = c6163o;
        this.f22877d = c7510e;
    }

    /* JADX INFO: renamed from: a */
    public static void m26018a(@NonNull Context context) {
        C9177s.m37496a(context != null);
        AtomicReference atomicReference = f22872e;
        if (atomicReference.get() == null) {
            synchronized (atomicReference) {
                try {
                    if (atomicReference.get() == null) {
                        Context applicationContext = context.getApplicationContext();
                        Application application = applicationContext != null ? (Application) applicationContext : (Application) context;
                        C5814i0 c5814i0 = new C5814i0(application, C5821k.m26029a(application), C6163o.m26765a(application), C7510e.m31244b(context));
                        atomicReference.set(c5814i0);
                        c5814i0.f22877d.mo31242a();
                        c5814i0.f22875b.m26030b();
                        c5814i0.f22876c.m26766b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        f22873f = true;
    }

    /* JADX INFO: renamed from: b */
    public static void m26019b() {
        C9177s.m37512q(f22873f, "PlayGamesSdk has not been initialized. Ensure that PlayGamesSdk.initialize() has been called.");
    }

    /* JADX INFO: renamed from: c */
    public static Application m26020c() {
        m26019b();
        return ((C5814i0) f22872e.get()).f22874a;
    }
}
