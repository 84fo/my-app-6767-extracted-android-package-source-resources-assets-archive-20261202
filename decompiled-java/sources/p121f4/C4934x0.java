package p121f4;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.C0677a1;
import androidx.p637lifecycle.C0680b1;
import androidx.p637lifecycle.C0709o0;
import androidx.p637lifecycle.C0719t0;
import androidx.p637lifecycle.C0720u;
import androidx.p637lifecycle.InterfaceC0683c1;
import androidx.p637lifecycle.InterfaceC0698j;
import p095e5.C4069f;
import p095e5.C4071h;
import p095e5.InterfaceC4072i;
import p263l4.C7434b;
import p263l4.CreationExtras;

/* JADX INFO: renamed from: f4.x0 */
/* JADX INFO: loaded from: classes.dex */
public class C4934x0 implements InterfaceC0698j, InterfaceC4072i, InterfaceC0683c1 {

    /* JADX INFO: renamed from: a */
    public final ComponentCallbacksC4919q f20092a;

    /* JADX INFO: renamed from: b */
    public final C0680b1 f20093b;

    /* JADX INFO: renamed from: c */
    public final Runnable f20094c;

    /* JADX INFO: renamed from: d */
    public C0677a1.c f20095d;

    /* JADX INFO: renamed from: e */
    public C0720u f20096e = null;

    /* JADX INFO: renamed from: f */
    public C4071h f20097f = null;

    public C4934x0(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q, @NonNull C0680b1 c0680b1, @NonNull Runnable runnable) {
        this.f20092a = componentCallbacksC4919q;
        this.f20093b = c0680b1;
        this.f20094c = runnable;
    }

    @Override // p095e5.InterfaceC4072i
    @NonNull
    /* JADX INFO: renamed from: A */
    public C4069f mo20176A() {
        m23667c();
        return this.f20097f.getSavedStateRegistry();
    }

    @Override // androidx.p637lifecycle.InterfaceC0698j
    @NonNull
    /* JADX INFO: renamed from: W */
    public C0677a1.c mo3661W() {
        Application application;
        C0677a1.c cVarMo3661W = this.f20092a.mo3661W();
        if (!cVarMo3661W.equals(this.f20092a.f19925Y)) {
            this.f20095d = cVarMo3661W;
            return cVarMo3661W;
        }
        if (this.f20095d == null) {
            Context applicationContext = this.f20092a.m23451I1().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            ComponentCallbacksC4919q componentCallbacksC4919q = this.f20092a;
            this.f20095d = new C0719t0(application, componentCallbacksC4919q, componentCallbacksC4919q.m23527t());
        }
        return this.f20095d;
    }

    @Override // androidx.p637lifecycle.InterfaceC0698j
    @NonNull
    /* JADX INFO: renamed from: Y */
    public CreationExtras mo3662Y() {
        Application application;
        Context applicationContext = this.f20092a.m23451I1().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        C7434b c7434b = new C7434b();
        if (application != null) {
            c7434b.m31020c(C0677a1.a.f2958h, application);
        }
        c7434b.m31020c(C0709o0.f3061a, this.f20092a);
        c7434b.m31020c(C0709o0.f3062b, this);
        if (this.f20092a.m23527t() != null) {
            c7434b.m31020c(C0709o0.f3063c, this.f20092a.m23527t());
        }
        return c7434b;
    }

    @Override // androidx.p637lifecycle.InterfaceC0716s
    @NonNull
    /* JADX INFO: renamed from: a */
    public AbstractC0702l mo3649a() {
        m23667c();
        return this.f20096e;
    }

    /* JADX INFO: renamed from: b */
    public void m23666b(@NonNull AbstractC0702l.a aVar) {
        this.f20096e.m3729j(aVar);
    }

    /* JADX INFO: renamed from: c */
    public void m23667c() {
        if (this.f20096e == null) {
            this.f20096e = new C0720u(this);
            C4071h c4071hM20403a = C4071h.m20403a(this);
            this.f20097f = c4071hM20403a;
            c4071hM20403a.m20405c();
            this.f20094c.run();
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m23668d() {
        return this.f20096e != null;
    }

    /* JADX INFO: renamed from: e */
    public void m23669e(Bundle bundle) {
        this.f20097f.m20406d(bundle);
    }

    /* JADX INFO: renamed from: f */
    public void m23670f(@NonNull Bundle bundle) {
        this.f20097f.m20407e(bundle);
    }

    /* JADX INFO: renamed from: g */
    public void m23671g(@NonNull AbstractC0702l.b bVar) {
        this.f20096e.m3734o(bVar);
    }

    @Override // androidx.p637lifecycle.InterfaceC0683c1
    @NonNull
    /* JADX INFO: renamed from: w */
    public C0680b1 mo3632w() {
        m23667c();
        return this.f20093b;
    }
}
