package com.roblox.client.startup;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.DialogInterfaceC0220a;
import bh.C1303r0;
import p121f4.ComponentCallbacksC4919q;
import p121f4.DialogInterfaceOnCancelListenerC4915o;
import p204j.ActivityC6690b;
import p340ok.C9721q;

/* JADX INFO: renamed from: com.roblox.client.startup.c */
/* JADX INFO: loaded from: classes2.dex */
public class C3056c extends DialogInterfaceOnCancelListenerC4915o {

    /* JADX INFO: renamed from: v0 */
    public b f12340v0;

    /* JADX INFO: renamed from: com.roblox.client.startup.c$a */
    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            C9721q.m38948h("FragmentRetry", "... Dialog::onClick:");
            if (C3056c.this.f12340v0 != null) {
                C3056c.this.f12340v0.mo15088M();
            }
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.startup.c$b */
    public interface b {
        /* JADX INFO: renamed from: M */
        void mo15088M();

        /* JADX INFO: renamed from: i */
        void mo15118i();
    }

    /* JADX INFO: renamed from: v2 */
    public static void m16132v2(@NonNull ActivityC6690b activityC6690b) {
        C3056c c3056cM16133w2 = m16133w2(activityC6690b);
        if (c3056cM16133w2 != null) {
            C9721q.m38948h("FragmentRetry", "Dismiss the existing Retry UI...");
            c3056cM16133w2.m23411f2();
        }
    }

    /* JADX INFO: renamed from: w2 */
    public static C3056c m16133w2(@NonNull ActivityC6690b activityC6690b) {
        ComponentCallbacksC4919q componentCallbacksC4919qM23340n0 = activityC6690b.m23624l1().m23340n0("FragmentRetry");
        if (componentCallbacksC4919qM23340n0 instanceof C3056c) {
            return (C3056c) componentCallbacksC4919qM23340n0;
        }
        return null;
    }

    /* JADX INFO: renamed from: y2 */
    public static void m16134y2(@NonNull ActivityC6690b activityC6690b, int i10) {
        C9721q.m38948h("FragmentRetry", "showRetryFragment: ");
        FlagCacheUtils.recordRetryDialogShown();
        C3056c c3056cM16133w2 = m16133w2(activityC6690b);
        if (c3056cM16133w2 != null) {
            C9721q.m38948h("FragmentRetry", "showRetryFragment: Found an existing Retry fragment.");
            c3056cM16133w2.m16135x2(activityC6690b.getString(i10));
            return;
        }
        C9721q.m38948h("FragmentRetry", "showRetryFragment: Create a new FragmentRetry...");
        C3056c c3056c = new C3056c();
        Bundle bundle = new Bundle();
        bundle.putInt("message", i10);
        c3056c.m23463O1(bundle);
        c3056c.mo23426t2(activityC6690b.m23624l1(), "FragmentRetry");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: C0 */
    public void mo6963C0(Context context) {
        super.mo6963C0(context);
        if (context instanceof b) {
            this.f12340v0 = (b) context;
            return;
        }
        throw new RuntimeException(context.toString() + " must implement OnFragmentInteractionListener.");
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: N0 */
    public void mo6967N0() {
        super.mo6967N0();
        this.f12340v0 = null;
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o
    @NonNull
    /* JADX INFO: renamed from: k2 */
    public Dialog mo6837k2(Bundle bundle) {
        C9721q.m38948h("FragmentRetry", "onCreateDialog:");
        DialogInterfaceC0220a.a aVarM796m = new DialogInterfaceC0220a.a(m23516p()).m799p(C1303r0.f5373B).m790g(m23527t().getInt("message")).m796m(C1303r0.f5494t, new a());
        aVarM796m.m787d(true);
        return aVarM796m.m784a();
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        C9721q.m38948h("FragmentRetry", "onCancel:");
        b bVar = this.f12340v0;
        if (bVar != null) {
            bVar.mo15118i();
        }
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        C9721q.m38948h("FragmentRetry", "onDismiss: Do nothing.");
    }

    /* JADX INFO: renamed from: x2 */
    public void m16135x2(CharSequence charSequence) {
        Dialog dialogM23413h2 = m23413h2();
        if (dialogM23413h2 instanceof DialogInterfaceC0220a) {
            ((DialogInterfaceC0220a) dialogM23413h2).m781u(charSequence);
        }
    }
}
