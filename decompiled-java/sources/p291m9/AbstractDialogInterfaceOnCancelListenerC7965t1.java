package p291m9;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicReference;
import p046cb.HandlerC1530j;
import p242k9.C7038b;
import p242k9.C7044e;
import p354p1.C9880t;

/* JADX INFO: renamed from: m9.t1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractDialogInterfaceOnCancelListenerC7965t1 extends C7930i implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: b */
    public volatile boolean f30013b;

    /* JADX INFO: renamed from: c */
    public final AtomicReference f30014c;

    /* JADX INFO: renamed from: d */
    public final Handler f30015d;

    /* JADX INFO: renamed from: e */
    public final C7044e f30016e;

    public AbstractDialogInterfaceOnCancelListenerC7965t1(InterfaceC7933j interfaceC7933j, C7044e c7044e) {
        super(interfaceC7933j);
        this.f30014c = new AtomicReference(null);
        this.f30015d = new HandlerC1530j(Looper.getMainLooper());
        this.f30016e = c7044e;
    }

    /* JADX INFO: renamed from: p */
    public static final int m32586p(C7956q1 c7956q1) {
        if (c7956q1 == null) {
            return -1;
        }
        return c7956q1.m32582a();
    }

    @Override // p291m9.C7930i
    /* JADX INFO: renamed from: e */
    public final void mo32491e(int i10, int i11, Intent intent) {
        C7956q1 c7956q1 = (C7956q1) this.f30014c.get();
        if (i10 != 1) {
            if (i10 == 2) {
                int iMo29540g = this.f30016e.mo29540g(m32490b());
                if (iMo29540g == 0) {
                    m32590o();
                    return;
                } else {
                    if (c7956q1 == null) {
                        return;
                    }
                    if (c7956q1.m32583b().m29526B3() == 18 && iMo29540g == 18) {
                        return;
                    }
                }
            }
        } else if (i11 == -1) {
            m32590o();
            return;
        } else if (i11 == 0) {
            if (c7956q1 != null) {
                m32589l(new C7038b(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, c7956q1.m32583b().toString()), m32586p(c7956q1));
                return;
            }
            return;
        }
        if (c7956q1 != null) {
            m32589l(c7956q1.m32583b(), c7956q1.m32582a());
        }
    }

    @Override // p291m9.C7930i
    /* JADX INFO: renamed from: f */
    public final void mo32492f(Bundle bundle) {
        super.mo32492f(bundle);
        if (bundle != null) {
            this.f30014c.set(bundle.getBoolean("resolving_error", false) ? new C7956q1(new C7038b(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // p291m9.C7930i
    /* JADX INFO: renamed from: i */
    public final void mo32494i(Bundle bundle) {
        super.mo32494i(bundle);
        C7956q1 c7956q1 = (C7956q1) this.f30014c.get();
        if (c7956q1 == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", c7956q1.m32582a());
        bundle.putInt("failed_status", c7956q1.m32583b().m29526B3());
        bundle.putParcelable("failed_resolution", c7956q1.m32583b().m29528D3());
    }

    @Override // p291m9.C7930i
    /* JADX INFO: renamed from: j */
    public void mo32417j() {
        super.mo32417j();
        this.f30013b = true;
    }

    @Override // p291m9.C7930i
    /* JADX INFO: renamed from: k */
    public void mo32418k() {
        super.mo32418k();
        this.f30013b = false;
    }

    /* JADX INFO: renamed from: l */
    public final void m32589l(C7038b c7038b, int i10) {
        this.f30014c.set(null);
        mo32419m(c7038b, i10);
    }

    /* JADX INFO: renamed from: m */
    public abstract void mo32419m(C7038b c7038b, int i10);

    /* JADX INFO: renamed from: n */
    public abstract void mo32420n();

    /* JADX INFO: renamed from: o */
    public final void m32590o() {
        this.f30014c.set(null);
        mo32420n();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        m32589l(new C7038b(13, null), m32586p((C7956q1) this.f30014c.get()));
    }

    /* JADX INFO: renamed from: s */
    public final void m32591s(C7038b c7038b, int i10) {
        AtomicReference atomicReference;
        C7956q1 c7956q1 = new C7956q1(c7038b, i10);
        do {
            atomicReference = this.f30014c;
            if (C9880t.m39450a(atomicReference, null, c7956q1)) {
                this.f30015d.post(new RunnableC7962s1(this, c7956q1));
                return;
            }
        } while (atomicReference.get() == null);
    }
}
