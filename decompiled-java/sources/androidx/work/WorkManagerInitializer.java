package androidx.work;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import p264l5.InterfaceC7437b;
import p583y5.AbstractC13121p0;
import p583y5.AbstractC13134w;

/* JADX INFO: loaded from: classes.dex */
public final class WorkManagerInitializer implements InterfaceC7437b<AbstractC13121p0> {

    /* JADX INFO: renamed from: a */
    public static final String f3815a = AbstractC13134w.m50185i("WrkMgrInitializer");

    @Override // p264l5.InterfaceC7437b
    /* JADX INFO: renamed from: a */
    public List<Class<? extends InterfaceC7437b<?>>> mo3485a() {
        return Collections.EMPTY_LIST;
    }

    @Override // p264l5.InterfaceC7437b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC13121p0 create(Context context) {
        AbstractC13134w.m50183e().mo50186a(f3815a, "Initializing WorkManager with default configuration.");
        AbstractC13121p0.m50135i(context, new C0837a.a().m5005a());
        return AbstractC13121p0.m50134h(context);
    }
}
