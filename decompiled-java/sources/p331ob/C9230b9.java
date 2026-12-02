package p331ob;

import android.util.Log;
import java.util.Objects;

/* JADX INFO: renamed from: ob.b9 */
/* JADX INFO: loaded from: classes.dex */
public final class C9230b9 implements InterfaceC9529t5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9397l7 f35042a;

    public C9230b9(C9247c9 c9247c9, C9397l7 c9397l7) {
        this.f35042a = c9397l7;
        Objects.requireNonNull(c9247c9);
    }

    @Override // p331ob.InterfaceC9529t5
    public final boolean zza() {
        return Log.isLoggable(this.f35042a.mo38001a().m37631z(), 3);
    }
}
