package p331ob;

import android.content.SharedPreferences;
import java.util.Objects;

/* JADX INFO: renamed from: ob.da */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9265da implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9204a0 f35127a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9566va f35128b;

    public RunnableC9265da(C9566va c9566va, C9204a0 c9204a0) {
        this.f35127a = c9204a0;
        Objects.requireNonNull(c9566va);
        this.f35128b = c9566va;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9566va c9566va = this.f35128b;
        C9397l7 c9397l7 = c9566va.f35744a;
        C9464p6 c9464p6M38019x = c9397l7.m38019x();
        C9397l7 c9397l8 = c9464p6M38019x.f35744a;
        c9464p6M38019x.mo37719h();
        C9204a0 c9204a0M38136u = c9464p6M38019x.m38136u();
        C9204a0 c9204a0 = this.f35127a;
        if (!C9564v8.m38226u(c9204a0.m37554b(), c9204a0M38136u.m37554b())) {
            c9397l7.mo38001a().m37627u().m38562b("Lower precedence consent source ignored, proposed source", Integer.valueOf(c9204a0.m37554b()));
            return;
        }
        SharedPreferences.Editor editorEdit = c9464p6M38019x.m38131p().edit();
        editorEdit.putString("dma_consent_settings", c9204a0.m37557e());
        editorEdit.apply();
        c9397l7.mo38001a().m37629w().m38562b("Setting DMA consent(FE)", c9204a0);
        C9397l7 c9397l9 = c9566va.f35744a;
        if (c9397l9.m37995J().m38495D()) {
            c9397l9.m37995J().m38517a0();
        } else {
            c9397l9.m37995J().m38515Y(false);
        }
    }
}
