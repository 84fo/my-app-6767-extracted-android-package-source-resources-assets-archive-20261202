package bh;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.NonNull;
import mw.C8426c;
import mw.InterfaceC8433j;
import org.greenrobot.eventbus.ThreadMode;
import p593yh.C13268g;

/* JADX INFO: renamed from: bh.e0 */
/* JADX INFO: loaded from: classes2.dex */
public class C1261e0 extends C1324y0 {

    /* JADX INFO: renamed from: H0 */
    public d f5150H0;

    /* JADX INFO: renamed from: bh.e0$a */
    public class a implements DialogInterface.OnCancelListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            C1312u0.m6891d("logout", "no");
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: renamed from: bh.e0$b */
    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            C1312u0.m6891d("logout", "no");
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: renamed from: bh.e0$c */
    public class c implements DialogInterface.OnClickListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            C1312u0.m6891d("logout", "yes");
            dialogInterface.dismiss();
            C1261e0.this.f5150H0.mo6838a();
        }
    }

    /* JADX INFO: renamed from: bh.e0$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo6838a();
    }

    /* JADX INFO: renamed from: B2 */
    public void m6834B2(d dVar) {
        this.f5150H0 = dVar;
    }

    @Override // bh.C1324y0, p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: c1 */
    public void mo6835c1() {
        super.mo6835c1();
        C8426c.m34652d().m34663n(this);
    }

    @Override // bh.C1324y0, p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: d1 */
    public void mo6836d1() {
        C8426c.m34652d().m34665p(this);
        super.mo6836d1();
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o
    @NonNull
    /* JADX INFO: renamed from: k2 */
    public Dialog mo6837k2(Bundle bundle) {
        return new AlertDialog.Builder(m23516p()).setMessage(C1303r0.f5455g).setPositiveButton(C1303r0.f5452f, new c()).setNegativeButton(C1303r0.f5488r, new b()).setOnCancelListener(new a()).create();
    }

    @InterfaceC8433j(threadMode = ThreadMode.MAIN)
    public void onNavigatToFeatureEvent(C13268g c13268g) {
        if (m23414i2()) {
            m23413h2().dismiss();
        }
    }
}
