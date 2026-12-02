package gb;

import com.google.android.gms.common.api.Status;
import java.util.Objects;
import p268l9.C7481b;
import p457tb.C11292k;

/* JADX INFO: renamed from: gb.z1 */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC5871z1 extends BinderC5803f1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C11292k f22943a;

    public BinderC5871z1(C5788b2 c5788b2, C11292k c11292k) {
        this.f22943a = c11292k;
        Objects.requireNonNull(c5788b2);
    }

    @Override // gb.InterfaceC5816i2
    /* JADX INFO: renamed from: k1 */
    public final void mo26022k1(Status status, C5804f2 c5804f2) {
        if (c5804f2 == null) {
            this.f22943a.m44263b(new C7481b(status));
        } else {
            this.f22943a.m44264c(c5804f2);
        }
    }
}
