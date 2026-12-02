package p099e9;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* JADX INFO: renamed from: e9.p */
/* JADX INFO: loaded from: classes.dex */
public final class C4115p {

    /* JADX INFO: renamed from: d */
    public static C4115p f17121d;

    /* JADX INFO: renamed from: a */
    public final C4102c f17122a;

    /* JADX INFO: renamed from: b */
    public GoogleSignInAccount f17123b;

    /* JADX INFO: renamed from: c */
    public GoogleSignInOptions f17124c;

    public C4115p(Context context) {
        C4102c c4102cM20469b = C4102c.m20469b(context);
        this.f17122a = c4102cM20469b;
        this.f17123b = c4102cM20469b.m20472c();
        this.f17124c = c4102cM20469b.m20473d();
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C4115p m20488a(@NonNull Context context) {
        return m20489d(context.getApplicationContext());
    }

    /* JADX INFO: renamed from: d */
    public static synchronized C4115p m20489d(Context context) {
        C4115p c4115p = f17121d;
        if (c4115p != null) {
            return c4115p;
        }
        C4115p c4115p2 = new C4115p(context);
        f17121d = c4115p2;
        return c4115p2;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m20490b() {
        this.f17122a.m20471a();
        this.f17123b = null;
        this.f17124c = null;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m20491c(GoogleSignInOptions googleSignInOptions, GoogleSignInAccount googleSignInAccount) {
        this.f17122a.m20475f(googleSignInAccount, googleSignInOptions);
        this.f17123b = googleSignInAccount;
        this.f17124c = googleSignInOptions;
    }
}
