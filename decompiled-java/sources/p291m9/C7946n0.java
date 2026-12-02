package p291m9;

import android.util.Log;
import androidx.annotation.NonNull;
import java.util.Set;
import p242k9.C7038b;
import p268l9.C7480a;
import p329o9.AbstractC9132d;
import p329o9.InterfaceC9156l;

/* JADX INFO: renamed from: m9.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7946n0 implements AbstractC9132d.c, InterfaceC7920e1 {

    /* JADX INFO: renamed from: a */
    public final C7480a.f f29970a;

    /* JADX INFO: renamed from: b */
    public final C7909b f29971b;

    /* JADX INFO: renamed from: c */
    public InterfaceC9156l f29972c = null;

    /* JADX INFO: renamed from: d */
    public Set f29973d = null;

    /* JADX INFO: renamed from: e */
    public boolean f29974e = false;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C7921f f29975f;

    public C7946n0(C7921f c7921f, C7480a.f fVar, C7909b c7909b) {
        this.f29975f = c7921f;
        this.f29970a = fVar;
        this.f29971b = c7909b;
    }

    @Override // p291m9.InterfaceC7920e1
    /* JADX INFO: renamed from: a */
    public final void mo32437a(C7038b c7038b) {
        C7934j0 c7934j0 = (C7934j0) this.f29975f.f29920o.get(this.f29971b);
        if (c7934j0 != null) {
            c7934j0.m32514G(c7038b);
        }
    }

    @Override // p291m9.InterfaceC7920e1
    /* JADX INFO: renamed from: b */
    public final void mo32438b(InterfaceC9156l interfaceC9156l, Set set) {
        if (interfaceC9156l == null || set == null) {
            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
            mo32437a(new C7038b(4));
        } else {
            this.f29972c = interfaceC9156l;
            this.f29973d = set;
            m32558i();
        }
    }

    @Override // p329o9.AbstractC9132d.c
    /* JADX INFO: renamed from: c */
    public final void mo32557c(@NonNull C7038b c7038b) {
        this.f29975f.f29924s.post(new RunnableC7943m0(this, c7038b));
    }

    @Override // p291m9.InterfaceC7920e1
    /* JADX INFO: renamed from: d */
    public final void mo32439d(int i10) {
        C7934j0 c7934j0 = (C7934j0) this.f29975f.f29920o.get(this.f29971b);
        if (c7934j0 != null) {
            if (c7934j0.f29951i) {
                c7934j0.m32514G(new C7038b(17));
            } else {
                c7934j0.onConnectionSuspended(i10);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m32558i() {
        InterfaceC9156l interfaceC9156l;
        if (!this.f29974e || (interfaceC9156l = this.f29972c) == null) {
            return;
        }
        this.f29970a.getRemoteService(interfaceC9156l, this.f29973d);
    }
}
