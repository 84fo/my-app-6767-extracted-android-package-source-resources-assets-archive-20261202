package p242k9;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.NonNull;
import p121f4.AbstractC4908k0;
import p121f4.DialogInterfaceOnCancelListenerC4915o;
import p329o9.C9177s;

/* JADX INFO: renamed from: k9.m */
/* JADX INFO: loaded from: classes.dex */
public class C7060m extends DialogInterfaceOnCancelListenerC4915o {

    /* JADX INFO: renamed from: v0 */
    public Dialog f27766v0;

    /* JADX INFO: renamed from: w0 */
    public DialogInterface.OnCancelListener f27767w0;

    /* JADX INFO: renamed from: x0 */
    public Dialog f27768x0;

    @NonNull
    /* JADX INFO: renamed from: u2 */
    public static C7060m m29589u2(@NonNull Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        C7060m c7060m = new C7060m();
        Dialog dialog2 = (Dialog) C9177s.m37508m(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        c7060m.f27766v0 = dialog2;
        if (onCancelListener != null) {
            c7060m.f27767w0 = onCancelListener;
        }
        return c7060m;
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o
    @NonNull
    /* JADX INFO: renamed from: k2 */
    public Dialog mo6837k2(Bundle bundle) {
        Dialog dialog = this.f27766v0;
        if (dialog != null) {
            return dialog;
        }
        m23423q2(false);
        if (this.f27768x0 == null) {
            this.f27768x0 = new AlertDialog.Builder((Context) C9177s.m37507l(mo17065v())).create();
        }
        return this.f27768x0;
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o, android.content.DialogInterface.OnCancelListener
    public void onCancel(@NonNull DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f27767w0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o
    /* JADX INFO: renamed from: t2 */
    public void mo23426t2(@NonNull AbstractC4908k0 abstractC4908k0, String str) {
        super.mo23426t2(abstractC4908k0, str);
    }
}
