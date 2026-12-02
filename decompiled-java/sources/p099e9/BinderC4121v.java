package p099e9;

import android.content.Context;
import android.os.Binder;
import com.google.android.gms.auth.api.signin.C1804a;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import p071d9.C3601b;
import p501v9.C12010p;

/* JADX INFO: renamed from: e9.v */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC4121v extends AbstractBinderC4116q {

    /* JADX INFO: renamed from: a */
    public final Context f17125a;

    public BinderC4121v(Context context) {
        this.f17125a = context;
    }

    @Override // p099e9.InterfaceC4117r
    /* JADX INFO: renamed from: F */
    public final void mo20493F() {
        m20497s2();
        C4102c c4102cM20469b = C4102c.m20469b(this.f17125a);
        GoogleSignInAccount googleSignInAccountM20472c = c4102cM20469b.m20472c();
        GoogleSignInOptions googleSignInOptionsM20473d = GoogleSignInOptions.f7931q;
        if (googleSignInAccountM20472c != null) {
            googleSignInOptionsM20473d = c4102cM20469b.m20473d();
        }
        C3601b c3601bM9734a = C1804a.m9734a(this.f17125a, googleSignInOptionsM20473d);
        if (googleSignInAccountM20472c != null) {
            c3601bM9734a.m19102P();
        } else {
            c3601bM9734a.m19104s();
        }
    }

    /* JADX INFO: renamed from: s2 */
    public final void m20497s2() {
        if (C12010p.m46568a(this.f17125a, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException("Calling UID " + Binder.getCallingUid() + " is not Google Play services.");
    }

    @Override // p099e9.InterfaceC4117r
    /* JADX INFO: renamed from: u */
    public final void mo20494u() {
        m20497s2();
        C4115p.m20488a(this.f17125a).m20490b();
    }
}
