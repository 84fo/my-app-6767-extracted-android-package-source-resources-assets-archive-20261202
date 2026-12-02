package p242k9;

import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.NonNull;
import p329o9.C9177s;

/* JADX INFO: renamed from: k9.c */
/* JADX INFO: loaded from: classes.dex */
public class DialogFragmentC7040c extends DialogFragment {

    /* JADX INFO: renamed from: a */
    public Dialog f27708a;

    /* JADX INFO: renamed from: b */
    public DialogInterface.OnCancelListener f27709b;

    /* JADX INFO: renamed from: c */
    public Dialog f27710c;

    @NonNull
    /* JADX INFO: renamed from: a */
    public static DialogFragmentC7040c m29531a(@NonNull Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        DialogFragmentC7040c dialogFragmentC7040c = new DialogFragmentC7040c();
        Dialog dialog2 = (Dialog) C9177s.m37508m(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        dialogFragmentC7040c.f27708a = dialog2;
        if (onCancelListener != null) {
            dialogFragmentC7040c.f27709b = onCancelListener;
        }
        return dialogFragmentC7040c;
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(@NonNull DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f27709b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f27708a;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.f27710c == null) {
            this.f27710c = new AlertDialog.Builder((Context) C9177s.m37507l(getActivity())).create();
        }
        return this.f27710c;
    }

    @Override // android.app.DialogFragment
    public void show(@NonNull FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}
