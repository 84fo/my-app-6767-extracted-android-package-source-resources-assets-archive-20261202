package p329o9;

import android.content.Intent;
import p291m9.InterfaceC7933j;

/* JADX INFO: renamed from: o9.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9145h0 extends AbstractDialogInterfaceOnClickListenerC9148i0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Intent f34877a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC7933j f34878b;

    public C9145h0(Intent intent, InterfaceC7933j interfaceC7933j, int i10) {
        this.f34877a = intent;
        this.f34878b = interfaceC7933j;
    }

    @Override // p329o9.AbstractDialogInterfaceOnClickListenerC9148i0
    /* JADX INFO: renamed from: a */
    public final void mo37440a() {
        Intent intent = this.f34877a;
        if (intent != null) {
            this.f34878b.startActivityForResult(intent, 2);
        }
    }
}
