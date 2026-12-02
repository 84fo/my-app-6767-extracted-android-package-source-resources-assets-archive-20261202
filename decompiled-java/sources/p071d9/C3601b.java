package p071d9;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.tasks.Task;
import p099e9.C4114o;
import p242k9.C7044e;
import p268l9.AbstractC7486g;
import p291m9.C7905a;
import p329o9.C9174r;
import p616z8.C13753a;

/* JADX INFO: renamed from: d9.b */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class C3601b extends AbstractC7486g<GoogleSignInOptions> {

    /* JADX INFO: renamed from: k */
    public static final C3609j f15592k = new C3609j(null);

    /* JADX INFO: renamed from: l */
    public static int f15593l = 1;

    public C3601b(@NonNull Context context, GoogleSignInOptions googleSignInOptions) {
        super(context, C13753a.f50153b, googleSignInOptions, new AbstractC7486g.a.C14130a().m31224b(new C7905a()).m31223a());
    }

    @NonNull
    /* JADX INFO: renamed from: P */
    public Task<Void> m19102P() {
        return C9174r.m37495b(C4114o.m20485a(m31220w(), m31210G(), m19103Q() == 3));
    }

    /* JADX INFO: renamed from: Q */
    public final synchronized int m19103Q() {
        int i10;
        try {
            i10 = f15593l;
            if (i10 == 1) {
                Context contextM31210G = m31210G();
                C7044e c7044eM29535o = C7044e.m29535o();
                int iMo29541h = c7044eM29535o.mo29541h(contextM31210G, 12451000);
                if (iMo29541h == 0) {
                    i10 = 4;
                    f15593l = 4;
                } else if (c7044eM29535o.mo29537b(contextM31210G, iMo29541h, null) != null || DynamiteModule.m9785a(contextM31210G, "com.google.android.gms.auth.api.fallback") == 0) {
                    i10 = 2;
                    f15593l = 2;
                } else {
                    i10 = 3;
                    f15593l = 3;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return i10;
    }

    @NonNull
    /* JADX INFO: renamed from: s */
    public Task<Void> m19104s() {
        return C9174r.m37495b(C4114o.m20486b(m31220w(), m31210G(), m19103Q() == 3));
    }
}
