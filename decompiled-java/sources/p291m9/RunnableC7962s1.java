package p291m9;

import android.app.Dialog;
import android.app.PendingIntent;
import com.google.android.gms.common.api.GoogleApiActivity;
import p242k9.C7038b;
import p329o9.C9177s;

/* JADX INFO: renamed from: m9.s1 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC7962s1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final C7956q1 f30006a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractDialogInterfaceOnCancelListenerC7965t1 f30007b;

    public RunnableC7962s1(AbstractDialogInterfaceOnCancelListenerC7965t1 abstractDialogInterfaceOnCancelListenerC7965t1, C7956q1 c7956q1) {
        this.f30007b = abstractDialogInterfaceOnCancelListenerC7965t1;
        this.f30006a = c7956q1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f30007b.f30013b) {
            C7038b c7038bM32583b = this.f30006a.m32583b();
            if (c7038bM32583b.m29529E3()) {
                AbstractDialogInterfaceOnCancelListenerC7965t1 abstractDialogInterfaceOnCancelListenerC7965t1 = this.f30007b;
                abstractDialogInterfaceOnCancelListenerC7965t1.f29940a.startActivityForResult(GoogleApiActivity.m9741a(abstractDialogInterfaceOnCancelListenerC7965t1.m32490b(), (PendingIntent) C9177s.m37507l(c7038bM32583b.m29528D3()), this.f30006a.m32582a(), false), 1);
                return;
            }
            AbstractDialogInterfaceOnCancelListenerC7965t1 abstractDialogInterfaceOnCancelListenerC7965t2 = this.f30007b;
            if (abstractDialogInterfaceOnCancelListenerC7965t2.f30016e.mo29537b(abstractDialogInterfaceOnCancelListenerC7965t2.m32490b(), c7038bM32583b.m29526B3(), null) != null) {
                AbstractDialogInterfaceOnCancelListenerC7965t1 abstractDialogInterfaceOnCancelListenerC7965t3 = this.f30007b;
                abstractDialogInterfaceOnCancelListenerC7965t3.f30016e.m29554x(abstractDialogInterfaceOnCancelListenerC7965t3.m32490b(), abstractDialogInterfaceOnCancelListenerC7965t3.f29940a, c7038bM32583b.m29526B3(), 2, this.f30007b);
                return;
            }
            if (c7038bM32583b.m29526B3() != 18) {
                this.f30007b.m32589l(c7038bM32583b, this.f30006a.m32582a());
                return;
            }
            AbstractDialogInterfaceOnCancelListenerC7965t1 abstractDialogInterfaceOnCancelListenerC7965t4 = this.f30007b;
            Dialog dialogM29549s = abstractDialogInterfaceOnCancelListenerC7965t4.f30016e.m29549s(abstractDialogInterfaceOnCancelListenerC7965t4.m32490b(), abstractDialogInterfaceOnCancelListenerC7965t4);
            AbstractDialogInterfaceOnCancelListenerC7965t1 abstractDialogInterfaceOnCancelListenerC7965t5 = this.f30007b;
            abstractDialogInterfaceOnCancelListenerC7965t5.f30016e.m29550t(abstractDialogInterfaceOnCancelListenerC7965t5.m32490b().getApplicationContext(), new C7959r1(this, dialogM29549s));
        }
    }
}
