package p291m9;

import android.os.DeadObjectException;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractC1806a;
import p329o9.C9177s;

/* JADX INFO: renamed from: m9.k1 */
/* JADX INFO: loaded from: classes.dex */
public final class C7938k1 extends AbstractC7950o1 {

    /* JADX INFO: renamed from: b */
    public final AbstractC1806a f29961b;

    public C7938k1(int i10, AbstractC1806a abstractC1806a) {
        super(i10);
        this.f29961b = (AbstractC1806a) C9177s.m37508m(abstractC1806a, "Null methods are not runnable.");
    }

    @Override // p291m9.AbstractC7950o1
    /* JADX INFO: renamed from: a */
    public final void mo32496a(@NonNull Status status) {
        try {
            this.f29961b.mo9764b(status);
        } catch (IllegalStateException e10) {
            Log.w("ApiCallRunner", "Exception reporting failure", e10);
        }
    }

    @Override // p291m9.AbstractC7950o1
    /* JADX INFO: renamed from: b */
    public final void mo32497b(@NonNull Exception exc) {
        try {
            this.f29961b.mo9764b(new Status(10, exc.getClass().getSimpleName() + ": " + exc.getLocalizedMessage()));
        } catch (IllegalStateException e10) {
            Log.w("ApiCallRunner", "Exception reporting failure", e10);
        }
    }

    @Override // p291m9.AbstractC7950o1
    /* JADX INFO: renamed from: c */
    public final void mo32498c(C7934j0 c7934j0) throws DeadObjectException {
        try {
            this.f29961b.m9767p(c7934j0.m32538t());
        } catch (RuntimeException e10) {
            mo32497b(e10);
        }
    }

    @Override // p291m9.AbstractC7950o1
    /* JADX INFO: renamed from: d */
    public final void mo32544d(@NonNull C7981z c7981z, boolean z10) {
        c7981z.m32610c(this.f29961b, z10);
    }
}
