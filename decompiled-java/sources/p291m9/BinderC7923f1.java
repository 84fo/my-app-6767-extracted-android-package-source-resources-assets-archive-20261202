package p291m9;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.Set;
import p242k9.C7038b;
import p268l9.AbstractC7487h;
import p268l9.C7480a;
import p329o9.C9138f;
import p329o9.C9177s;
import p329o9.C9181t0;
import p381qb.C10263e;
import p381qb.InterfaceC10264f;
import p415rb.BinderC10644d;
import p415rb.C10652l;

/* JADX INFO: renamed from: m9.f1 */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC7923f1 extends BinderC10644d implements AbstractC7487h.a, AbstractC7487h.b {

    /* JADX INFO: renamed from: h */
    public static final C7480a.a f29927h = C10263e.f38785c;

    /* JADX INFO: renamed from: a */
    public final Context f29928a;

    /* JADX INFO: renamed from: b */
    public final Handler f29929b;

    /* JADX INFO: renamed from: c */
    public final C7480a.a f29930c;

    /* JADX INFO: renamed from: d */
    public final Set f29931d;

    /* JADX INFO: renamed from: e */
    public final C9138f f29932e;

    /* JADX INFO: renamed from: f */
    public InterfaceC10264f f29933f;

    /* JADX INFO: renamed from: g */
    public InterfaceC7920e1 f29934g;

    public BinderC7923f1(Context context, Handler handler, @NonNull C9138f c9138f) {
        C7480a.a aVar = f29927h;
        this.f29928a = context;
        this.f29929b = handler;
        this.f29932e = (C9138f) C9177s.m37508m(c9138f, "ClientSettings must not be null");
        this.f29931d = c9138f.m37411h();
        this.f29930c = aVar;
    }

    /* JADX INFO: renamed from: t2 */
    public static /* bridge */ /* synthetic */ void m32477t2(BinderC7923f1 binderC7923f1, C10652l c10652l) {
        C7038b c7038bM42026A3 = c10652l.m42026A3();
        if (c7038bM42026A3.m29530F3()) {
            C9181t0 c9181t0 = (C9181t0) C9177s.m37507l(c10652l.m42027B3());
            C7038b c7038bM37522A3 = c9181t0.m37522A3();
            if (!c7038bM37522A3.m29530F3()) {
                String strValueOf = String.valueOf(c7038bM37522A3);
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(strValueOf), new Exception());
                binderC7923f1.f29934g.mo32437a(c7038bM37522A3);
                binderC7923f1.f29933f.disconnect();
                return;
            }
            binderC7923f1.f29934g.mo32438b(c9181t0.m37523B3(), binderC7923f1.f29931d);
        } else {
            binderC7923f1.f29934g.mo32437a(c7038bM42026A3);
        }
        binderC7923f1.f29933f.disconnect();
    }

    @Override // p415rb.InterfaceC10646f
    /* JADX INFO: renamed from: o0 */
    public final void mo32478o0(C10652l c10652l) {
        this.f29929b.post(new RunnableC7917d1(this, c10652l));
    }

    @Override // p291m9.InterfaceC7918e
    public final void onConnected(Bundle bundle) {
        this.f29933f.mo41076a(this);
    }

    @Override // p291m9.InterfaceC7945n
    public final void onConnectionFailed(@NonNull C7038b c7038b) {
        this.f29934g.mo32437a(c7038b);
    }

    @Override // p291m9.InterfaceC7918e
    public final void onConnectionSuspended(int i10) {
        this.f29934g.mo32439d(i10);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [l9.a$f, qb.f] */
    /* JADX INFO: renamed from: u2 */
    public final void m32479u2(InterfaceC7920e1 interfaceC7920e1) {
        InterfaceC10264f interfaceC10264f = this.f29933f;
        if (interfaceC10264f != null) {
            interfaceC10264f.disconnect();
        }
        this.f29932e.m37416m(Integer.valueOf(System.identityHashCode(this)));
        C7480a.a aVar = this.f29930c;
        Context context = this.f29928a;
        Handler handler = this.f29929b;
        C9138f c9138f = this.f29932e;
        this.f29933f = aVar.mo23878a(context, handler.getLooper(), c9138f, c9138f.m37413j(), this, this);
        this.f29934g = interfaceC7920e1;
        Set set = this.f29931d;
        if (set == null || set.isEmpty()) {
            this.f29929b.post(new RunnableC7914c1(this));
        } else {
            this.f29933f.mo41077b();
        }
    }

    /* JADX INFO: renamed from: v2 */
    public final void m32480v2() {
        InterfaceC10264f interfaceC10264f = this.f29933f;
        if (interfaceC10264f != null) {
            interfaceC10264f.disconnect();
        }
    }
}
