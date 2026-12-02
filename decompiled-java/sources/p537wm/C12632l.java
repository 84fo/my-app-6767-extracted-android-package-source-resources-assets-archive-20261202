package p537wm;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import p010a9.C0116d;
import p010a9.C0118f;
import p143g.AbstractC5477d;
import p143g.C5482i;
import p242k9.C7044e;
import p268l9.InterfaceC7488i;
import p457tb.InterfaceC11282f;
import p457tb.InterfaceC11284g;

/* JADX INFO: renamed from: wm.l */
/* JADX INFO: loaded from: classes2.dex */
public class C12632l {

    /* JADX INFO: renamed from: a */
    public static String f46137a = "l";

    /* JADX INFO: renamed from: wm.l$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C12632l f46138a = new C12632l();
    }

    /* JADX INFO: renamed from: wm.l$b */
    public interface b {
        void onFailure(String str);

        void onSuccess();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m48288a(b bVar, Exception exc) {
        Log.i(f46137a, "SignInClient not available: " + exc.toString());
        bVar.onFailure("google_auth_api_not_available");
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m48289b(AbstractC5477d abstractC5477d, b bVar, PendingIntent pendingIntent) {
        try {
            abstractC5477d.m24957b(new C5482i.a(pendingIntent.getIntentSender()).m24983a());
        } catch (Exception e10) {
            Log.e(f46137a, "Error occurred in launching Activity result", e10);
            bVar.onFailure("google_auth_api_error");
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m48291d(b bVar, Exception exc) {
        Log.e("Failure occurred", "Failure getting phone number");
        bVar.onFailure("google_auth_api_error");
    }

    /* JADX INFO: renamed from: f */
    public static C12632l m48292f() {
        return a.f46138a;
    }

    /* JADX INFO: renamed from: e */
    public String m48293e(@NonNull Context context, @NonNull Intent intent) {
        try {
            return C0118f.m403b(context.getApplicationContext()).mo415p(intent);
        } catch (Exception e10) {
            Log.e(f46137a, "Phone Number Hint failed", e10);
            return BuildConfig.FLAVOR;
        }
    }

    /* JADX INFO: renamed from: g */
    public void m48294g(@NonNull Context context, b bVar) {
        m48295h(context, C7044e.m29535o(), bVar);
    }

    /* JADX INFO: renamed from: h */
    public void m48295h(@NonNull Context context, C7044e c7044e, final b bVar) {
        if (!context.getPackageManager().hasSystemFeature("android.hardware.telephony")) {
            Log.i(f46137a, "Telephony is not available!");
            bVar.onFailure("telephony_not_available");
            return;
        }
        if (c7044e.mo29540g(context) != 0) {
            Log.i(f46137a, "GooglePlayServices is not available!");
            bVar.onFailure("google_play_services_not_available");
            return;
        }
        try {
            c7044e.m29543l(C0118f.m403b(context.getApplicationContext()), new InterfaceC7488i[0]).mo12263g(new InterfaceC11284g() { // from class: wm.j
                @Override // p457tb.InterfaceC11284g
                public final void onSuccess(Object obj) {
                    bVar.onSuccess();
                }
            }).mo12261e(new InterfaceC11282f() { // from class: wm.k
                @Override // p457tb.InterfaceC11282f
                public final void onFailure(Exception exc) {
                    C12632l.m48288a(bVar, exc);
                }
            });
        } catch (Exception e10) {
            Log.i(f46137a, "Error checking api availability: " + e10.toString());
            bVar.onFailure("google_auth_api_error");
        }
    }

    /* JADX INFO: renamed from: i */
    public void m48296i(@NonNull Context context, @NonNull final AbstractC5477d<C5482i> abstractC5477d, final b bVar) {
        Log.d(f46137a, "Requesting phone number hint");
        C0118f.m403b(context.getApplicationContext()).mo413d(C0116d.m387A3().m388a()).mo12263g(new InterfaceC11284g() { // from class: wm.h
            @Override // p457tb.InterfaceC11284g
            public final void onSuccess(Object obj) {
                C12632l.m48289b(abstractC5477d, bVar, (PendingIntent) obj);
            }
        }).mo12261e(new InterfaceC11282f() { // from class: wm.i
            @Override // p457tb.InterfaceC11282f
            public final void onFailure(Exception exc) {
                C12632l.m48291d(bVar, exc);
            }
        });
    }
}
