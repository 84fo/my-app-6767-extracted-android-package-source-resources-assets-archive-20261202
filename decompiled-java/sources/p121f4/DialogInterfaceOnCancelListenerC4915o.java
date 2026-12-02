package p121f4;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.p637lifecycle.C14285e1;
import androidx.p637lifecycle.InterfaceC0688e0;
import androidx.p637lifecycle.InterfaceC0716s;
import p089e.DialogC3998w;
import p095e5.C4076m;

/* JADX INFO: renamed from: f4.o */
/* JADX INFO: loaded from: classes.dex */
public class DialogInterfaceOnCancelListenerC4915o extends ComponentCallbacksC4919q implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: f0 */
    public Handler f19877f0;

    /* JADX INFO: renamed from: o0 */
    public boolean f19886o0;

    /* JADX INFO: renamed from: q0 */
    public Dialog f19888q0;

    /* JADX INFO: renamed from: r0 */
    public boolean f19889r0;

    /* JADX INFO: renamed from: s0 */
    public boolean f19890s0;

    /* JADX INFO: renamed from: t0 */
    public boolean f19891t0;

    /* JADX INFO: renamed from: g0 */
    public Runnable f19878g0 = new a();

    /* JADX INFO: renamed from: h0 */
    public DialogInterface.OnCancelListener f19879h0 = new b();

    /* JADX INFO: renamed from: i0 */
    public DialogInterface.OnDismissListener f19880i0 = new c();

    /* JADX INFO: renamed from: j0 */
    public int f19881j0 = 0;

    /* JADX INFO: renamed from: k0 */
    public int f19882k0 = 0;

    /* JADX INFO: renamed from: l0 */
    public boolean f19883l0 = true;

    /* JADX INFO: renamed from: m0 */
    public boolean f19884m0 = true;

    /* JADX INFO: renamed from: n0 */
    public int f19885n0 = -1;

    /* JADX INFO: renamed from: p0 */
    public InterfaceC0688e0<InterfaceC0716s> f19887p0 = new d();

    /* JADX INFO: renamed from: u0 */
    public boolean f19892u0 = false;

    /* JADX INFO: renamed from: f4.o$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DialogInterfaceOnCancelListenerC4915o.this.f19880i0.onDismiss(DialogInterfaceOnCancelListenerC4915o.this.f19888q0);
        }
    }

    /* JADX INFO: renamed from: f4.o$b */
    public class b implements DialogInterface.OnCancelListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            if (DialogInterfaceOnCancelListenerC4915o.this.f19888q0 != null) {
                DialogInterfaceOnCancelListenerC4915o dialogInterfaceOnCancelListenerC4915o = DialogInterfaceOnCancelListenerC4915o.this;
                dialogInterfaceOnCancelListenerC4915o.onCancel(dialogInterfaceOnCancelListenerC4915o.f19888q0);
            }
        }
    }

    /* JADX INFO: renamed from: f4.o$c */
    public class c implements DialogInterface.OnDismissListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (DialogInterfaceOnCancelListenerC4915o.this.f19888q0 != null) {
                DialogInterfaceOnCancelListenerC4915o dialogInterfaceOnCancelListenerC4915o = DialogInterfaceOnCancelListenerC4915o.this;
                dialogInterfaceOnCancelListenerC4915o.onDismiss(dialogInterfaceOnCancelListenerC4915o.f19888q0);
            }
        }
    }

    /* JADX INFO: renamed from: f4.o$d */
    public class d implements InterfaceC0688e0<InterfaceC0716s> {
        public d() {
        }

        @Override // androidx.p637lifecycle.InterfaceC0688e0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo3623a(InterfaceC0716s interfaceC0716s) {
            if (interfaceC0716s == null || !DialogInterfaceOnCancelListenerC4915o.this.f19884m0) {
                return;
            }
            View viewM23453J1 = DialogInterfaceOnCancelListenerC4915o.this.m23453J1();
            if (viewM23453J1.getParent() != null) {
                throw new IllegalStateException("DialogFragment can not be attached to a container view");
            }
            if (DialogInterfaceOnCancelListenerC4915o.this.f19888q0 != null) {
                if (AbstractC4908k0.m23245N0(3)) {
                    Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + DialogInterfaceOnCancelListenerC4915o.this.f19888q0);
                }
                DialogInterfaceOnCancelListenerC4915o.this.f19888q0.setContentView(viewM23453J1);
            }
        }
    }

    /* JADX INFO: renamed from: f4.o$e */
    public class e extends AbstractC4933x {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC4933x f19897a;

        public e(AbstractC4933x abstractC4933x) {
            this.f19897a = abstractC4933x;
        }

        @Override // p121f4.AbstractC4933x
        /* JADX INFO: renamed from: d */
        public View mo23092d(int i10) {
            return this.f19897a.mo23093e() ? this.f19897a.mo23092d(i10) : DialogInterfaceOnCancelListenerC4915o.this.m23417l2(i10);
        }

        @Override // p121f4.AbstractC4933x
        /* JADX INFO: renamed from: e */
        public boolean mo23093e() {
            return this.f19897a.mo23093e() || DialogInterfaceOnCancelListenerC4915o.this.m23419m2();
        }
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: C0 */
    public void mo6963C0(@NonNull Context context) {
        super.mo6963C0(context);
        m23507l0().m3596j(this.f19887p0);
        if (this.f19891t0) {
            return;
        }
        this.f19890s0 = false;
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: F0 */
    public void mo6933F0(Bundle bundle) {
        super.mo6933F0(bundle);
        this.f19877f0 = new Handler();
        this.f19884m0 = this.f19901A == 0;
        if (bundle != null) {
            this.f19881j0 = bundle.getInt("android:style", 0);
            this.f19882k0 = bundle.getInt("android:theme", 0);
            this.f19883l0 = bundle.getBoolean("android:cancelable", true);
            this.f19884m0 = bundle.getBoolean("android:showsDialog", this.f19884m0);
            this.f19885n0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: M0 */
    public void mo7016M0() {
        super.mo7016M0();
        Dialog dialog = this.f19888q0;
        if (dialog != null) {
            this.f19889r0 = true;
            dialog.setOnDismissListener(null);
            this.f19888q0.dismiss();
            if (!this.f19890s0) {
                onDismiss(this.f19888q0);
            }
            this.f19888q0 = null;
            this.f19892u0 = false;
        }
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: N0 */
    public void mo6967N0() {
        super.mo6967N0();
        if (!this.f19891t0 && !this.f19890s0) {
            this.f19890s0 = true;
        }
        m23507l0().mo3600n(this.f19887p0);
    }

    @Override // p121f4.ComponentCallbacksC4919q
    @NonNull
    /* JADX INFO: renamed from: O0 */
    public LayoutInflater mo23409O0(Bundle bundle) {
        LayoutInflater layoutInflaterMo23409O0 = super.mo23409O0(bundle);
        if (this.f19884m0 && !this.f19886o0) {
            m23420n2(bundle);
            if (AbstractC4908k0.m23245N0(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.f19888q0;
            if (dialog != null) {
                return layoutInflaterMo23409O0.cloneInContext(dialog.getContext());
            }
        } else if (AbstractC4908k0.m23245N0(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.f19884m0) {
                Log.d("FragmentManager", "mShowsDialog = false: " + str);
                return layoutInflaterMo23409O0;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: " + str);
        }
        return layoutInflaterMo23409O0;
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: b1 */
    public void mo12997b1(@NonNull Bundle bundle) {
        super.mo12997b1(bundle);
        Dialog dialog = this.f19888q0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i10 = this.f19881j0;
        if (i10 != 0) {
            bundle.putInt("android:style", i10);
        }
        int i11 = this.f19882k0;
        if (i11 != 0) {
            bundle.putInt("android:theme", i11);
        }
        boolean z10 = this.f19883l0;
        if (!z10) {
            bundle.putBoolean("android:cancelable", z10);
        }
        boolean z11 = this.f19884m0;
        if (!z11) {
            bundle.putBoolean("android:showsDialog", z11);
        }
        int i12 = this.f19885n0;
        if (i12 != -1) {
            bundle.putInt("android:backStackId", i12);
        }
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: c1 */
    public void mo6835c1() {
        super.mo6835c1();
        Dialog dialog = this.f19888q0;
        if (dialog != null) {
            this.f19889r0 = false;
            dialog.show();
            View decorView = this.f19888q0.getWindow().getDecorView();
            androidx.p637lifecycle.View.m3642b(decorView, this);
            C14285e1.m3643a(decorView, this);
            C4076m.m20419b(decorView, this);
        }
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: d1 */
    public void mo6836d1() {
        super.mo6836d1();
        Dialog dialog = this.f19888q0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    /* JADX INFO: renamed from: e2 */
    public void mo12564e2() {
        m23412g2(false, false, false);
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: f1 */
    public void mo23410f1(Bundle bundle) {
        Bundle bundle2;
        super.mo23410f1(bundle);
        if (this.f19888q0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f19888q0.onRestoreInstanceState(bundle2);
    }

    /* JADX INFO: renamed from: f2 */
    public void m23411f2() {
        m23412g2(true, false, false);
    }

    /* JADX INFO: renamed from: g2 */
    public final void m23412g2(boolean z10, boolean z11, boolean z12) {
        if (this.f19890s0) {
            return;
        }
        this.f19890s0 = true;
        this.f19891t0 = false;
        Dialog dialog = this.f19888q0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f19888q0.dismiss();
            if (!z11) {
                if (Looper.myLooper() == this.f19877f0.getLooper()) {
                    onDismiss(this.f19888q0);
                } else {
                    this.f19877f0.post(this.f19878g0);
                }
            }
        }
        this.f19889r0 = true;
        if (this.f19885n0 >= 0) {
            if (z12) {
                m23455L().m23320e1(this.f19885n0, 1);
            } else {
                m23455L().m23314b1(this.f19885n0, 1, z10);
            }
            this.f19885n0 = -1;
            return;
        }
        AbstractC4926t0 abstractC4926t0M23348r = m23455L().m23348r();
        abstractC4926t0M23348r.m23610s(true);
        abstractC4926t0M23348r.mo23084m(this);
        if (z12) {
            abstractC4926t0M23348r.mo23081i();
        } else if (z10) {
            abstractC4926t0M23348r.mo23080h();
        } else {
            abstractC4926t0M23348r.mo23079g();
        }
    }

    /* JADX INFO: renamed from: h2 */
    public Dialog m23413h2() {
        return this.f19888q0;
    }

    /* JADX INFO: renamed from: i2 */
    public boolean m23414i2() {
        return this.f19884m0;
    }

    /* JADX INFO: renamed from: j2 */
    public int m23415j2() {
        return this.f19882k0;
    }

    @Override // p121f4.ComponentCallbacksC4919q
    @NonNull
    /* JADX INFO: renamed from: k */
    public AbstractC4933x mo23416k() {
        return new e(super.mo23416k());
    }

    @NonNull
    /* JADX INFO: renamed from: k2 */
    public Dialog mo6837k2(Bundle bundle) {
        if (AbstractC4908k0.m23245N0(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new DialogC3998w(m23451I1(), m23415j2());
    }

    /* JADX INFO: renamed from: l2 */
    public View m23417l2(int i10) {
        Dialog dialog = this.f19888q0;
        if (dialog != null) {
            return dialog.findViewById(i10);
        }
        return null;
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: m1 */
    public void mo23418m1(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.mo23418m1(layoutInflater, viewGroup, bundle);
        if (this.f19911K != null || this.f19888q0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f19888q0.onRestoreInstanceState(bundle2);
    }

    /* JADX INFO: renamed from: m2 */
    public boolean m23419m2() {
        return this.f19892u0;
    }

    /* JADX INFO: renamed from: n2 */
    public final void m23420n2(Bundle bundle) {
        if (this.f19884m0 && !this.f19892u0) {
            try {
                this.f19886o0 = true;
                Dialog dialogMo6837k2 = mo6837k2(bundle);
                this.f19888q0 = dialogMo6837k2;
                if (this.f19884m0) {
                    mo23425s2(dialogMo6837k2, this.f19881j0);
                    Context contextMo17065v = mo17065v();
                    if (contextMo17065v instanceof Activity) {
                        this.f19888q0.setOwnerActivity((Activity) contextMo17065v);
                    }
                    this.f19888q0.setCancelable(this.f19883l0);
                    this.f19888q0.setOnCancelListener(this.f19879h0);
                    this.f19888q0.setOnDismissListener(this.f19880i0);
                    this.f19892u0 = true;
                } else {
                    this.f19888q0 = null;
                }
            } finally {
                this.f19886o0 = false;
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: o2 */
    public final Dialog m23421o2() {
        Dialog dialogM23413h2 = m23413h2();
        if (dialogM23413h2 != null) {
            return dialogM23413h2;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    public void onCancel(@NonNull DialogInterface dialogInterface) {
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        if (this.f19889r0) {
            return;
        }
        if (AbstractC4908k0.m23245N0(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        m23412g2(true, true, false);
    }

    /* JADX INFO: renamed from: p2 */
    public void m23422p2(boolean z10) {
        this.f19883l0 = z10;
        Dialog dialog = this.f19888q0;
        if (dialog != null) {
            dialog.setCancelable(z10);
        }
    }

    /* JADX INFO: renamed from: q2 */
    public void m23423q2(boolean z10) {
        this.f19884m0 = z10;
    }

    /* JADX INFO: renamed from: r2 */
    public void m23424r2(int i10, int i11) {
        if (AbstractC4908k0.m23245N0(2)) {
            Log.d("FragmentManager", "Setting style and theme for DialogFragment " + this + " to " + i10 + ", " + i11);
        }
        this.f19881j0 = i10;
        if (i10 == 2 || i10 == 3) {
            this.f19882k0 = R.style.Theme.Panel;
        }
        if (i11 != 0) {
            this.f19882k0 = i11;
        }
    }

    /* JADX INFO: renamed from: s2 */
    public void mo23425s2(@NonNull Dialog dialog, int i10) {
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    /* JADX INFO: renamed from: t2 */
    public void mo23426t2(@NonNull AbstractC4908k0 abstractC4908k0, String str) {
        this.f19890s0 = false;
        this.f19891t0 = true;
        AbstractC4926t0 abstractC4926t0M23348r = abstractC4908k0.m23348r();
        abstractC4926t0M23348r.m23610s(true);
        abstractC4926t0M23348r.m23601d(this, str);
        abstractC4926t0M23348r.mo23079g();
    }

    @Override // p121f4.ComponentCallbacksC4919q
    @Deprecated
    /* JADX INFO: renamed from: z0 */
    public void mo6943z0(Bundle bundle) {
        super.mo6943z0(bundle);
    }
}
