package p329o9;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: renamed from: o9.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9142g0 extends AbstractDialogInterfaceOnClickListenerC9148i0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Intent f34856a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Activity f34857b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f34858c;

    public C9142g0(Intent intent, Activity activity, int i10) {
        this.f34856a = intent;
        this.f34857b = activity;
        this.f34858c = i10;
    }

    @Override // p329o9.AbstractDialogInterfaceOnClickListenerC9148i0
    /* JADX INFO: renamed from: a */
    public final void mo37440a() {
        Intent intent = this.f34856a;
        if (intent != null) {
            this.f34857b.startActivityForResult(intent, this.f34858c);
        }
    }
}
