package p556xa;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p329o9.C9177s;
import p457tb.C11292k;
import p501v9.C12002h;
import p586y8.C13171c;
import p586y8.InterfaceC13170b;

/* JADX INFO: renamed from: xa.l */
/* JADX INFO: loaded from: classes.dex */
public final class C12823l implements InterfaceC13170b {

    /* JADX INFO: renamed from: e */
    public static InterfaceC13170b f47052e;

    /* JADX INFO: renamed from: a */
    public final Context f47053a;

    /* JADX INFO: renamed from: b */
    public boolean f47054b;

    /* JADX INFO: renamed from: c */
    public final ScheduledExecutorService f47055c;

    /* JADX INFO: renamed from: d */
    public final ExecutorService f47056d;

    public C12823l(Context context) {
        this.f47054b = false;
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        this.f47055c = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        this.f47056d = Executors.newSingleThreadExecutor();
        this.f47053a = context;
        if (this.f47054b) {
            return;
        }
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleAtFixedRate(new RunnableC12821j(this, null), 0L, 86400L, TimeUnit.SECONDS);
        this.f47054b = true;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static synchronized InterfaceC13170b m49102c(@NonNull Context context) {
        try {
            C9177s.m37508m(context, "Context must not be null");
            if (f47052e == null) {
                f47052e = new C12823l(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f47052e;
    }

    /* JADX INFO: renamed from: e */
    public static final void m49103e(Context context) {
        if (!m49104f(context).edit().remove("app_set_id").commit()) {
            String strValueOf = String.valueOf(context.getPackageName());
            Log.e("AppSet", strValueOf.length() != 0 ? "Failed to clear app set ID generated for App ".concat(strValueOf) : new String("Failed to clear app set ID generated for App "));
        }
        if (m49104f(context).edit().remove("app_set_id_last_used_time").commit()) {
            return;
        }
        String strValueOf2 = String.valueOf(context.getPackageName());
        Log.e("AppSet", strValueOf2.length() != 0 ? "Failed to clear app set ID last used time for App ".concat(strValueOf2) : new String("Failed to clear app set ID last used time for App "));
    }

    /* JADX INFO: renamed from: f */
    public static final SharedPreferences m49104f(Context context) {
        return context.getSharedPreferences("app_set_id_storage", 0);
    }

    /* JADX INFO: renamed from: g */
    public static final void m49105g(Context context) throws C12822k {
        if (m49104f(context).edit().putLong("app_set_id_last_used_time", C12002h.m46540d().mo46534a()).commit()) {
            return;
        }
        String strValueOf = String.valueOf(context.getPackageName());
        Log.e("AppSet", strValueOf.length() != 0 ? "Failed to store app set ID last used time for App ".concat(strValueOf) : new String("Failed to store app set ID last used time for App "));
        throw new C12822k("Failed to store the app set ID last used time.");
    }

    /* JADX INFO: renamed from: a */
    public final long m49106a() {
        long j10 = m49104f(this.f47053a).getLong("app_set_id_last_used_time", -1L);
        if (j10 != -1) {
            return j10 + 33696000000L;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m49107d(C11292k c11292k) {
        String string = m49104f(this.f47053a).getString("app_set_id", null);
        long jM49106a = m49106a();
        if (string == null || C12002h.m46540d().mo46534a() > jM49106a) {
            string = UUID.randomUUID().toString();
            try {
                Context context = this.f47053a;
                if (!m49104f(context).edit().putString("app_set_id", string).commit()) {
                    String strValueOf = String.valueOf(context.getPackageName());
                    Log.e("AppSet", strValueOf.length() != 0 ? "Failed to store app set ID generated for App ".concat(strValueOf) : new String("Failed to store app set ID generated for App "));
                    throw new C12822k("Failed to store the app set ID.");
                }
                m49105g(context);
                Context context2 = this.f47053a;
                if (!m49104f(context2).edit().putLong("app_set_id_creation_time", C12002h.m46540d().mo46534a()).commit()) {
                    String strValueOf2 = String.valueOf(context2.getPackageName());
                    Log.e("AppSet", strValueOf2.length() != 0 ? "Failed to store app set ID creation time for App ".concat(strValueOf2) : new String("Failed to store app set ID creation time for App "));
                    throw new C12822k("Failed to store the app set ID creation time.");
                }
            } catch (C12822k e10) {
                c11292k.m44263b(e10);
                return;
            }
        } else {
            try {
                m49105g(this.f47053a);
            } catch (C12822k e11) {
                c11292k.m44263b(e11);
                return;
            }
        }
        c11292k.m44264c(new C13171c(string, 1));
    }

    @Override // p586y8.InterfaceC13170b
    /* JADX INFO: renamed from: j */
    public final Task<C13171c> mo49108j() {
        final C11292k c11292k = new C11292k();
        this.f47056d.execute(new Runnable() { // from class: xa.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f47049a.m49107d(c11292k);
            }
        });
        return c11292k.m44262a();
    }
}
