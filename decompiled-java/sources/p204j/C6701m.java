package p204j;

import android.app.Dialog;
import android.os.Bundle;
import androidx.annotation.NonNull;
import p121f4.DialogInterfaceOnCancelListenerC4915o;

/* JADX INFO: renamed from: j.m */
/* JADX INFO: loaded from: classes.dex */
public class C6701m extends DialogInterfaceOnCancelListenerC4915o {
    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o
    @NonNull
    /* JADX INFO: renamed from: k2 */
    public Dialog mo6837k2(Bundle bundle) {
        return new DialogC6700l(mo17065v(), m23415j2());
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o
    /* JADX INFO: renamed from: s2 */
    public void mo23425s2(@NonNull Dialog dialog, int i10) {
        if (!(dialog instanceof DialogC6700l)) {
            super.mo23425s2(dialog, i10);
            return;
        }
        DialogC6700l dialogC6700l = (DialogC6700l) dialog;
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        dialogC6700l.m28458o(1);
    }
}
