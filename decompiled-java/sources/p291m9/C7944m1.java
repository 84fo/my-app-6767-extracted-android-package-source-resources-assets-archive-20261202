package p291m9;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import p242k9.C7042d;
import p457tb.C11292k;

/* JADX INFO: renamed from: m9.m1 */
/* JADX INFO: loaded from: classes.dex */
public final class C7944m1 extends AbstractC7958r0 {

    /* JADX INFO: renamed from: b */
    public final AbstractC7966u f29967b;

    /* JADX INFO: renamed from: c */
    public final C11292k f29968c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC7960s f29969d;

    public C7944m1(int i10, AbstractC7966u abstractC7966u, C11292k c11292k, InterfaceC7960s interfaceC7960s) {
        super(i10);
        this.f29968c = c11292k;
        this.f29967b = abstractC7966u;
        this.f29969d = interfaceC7960s;
        if (i10 == 2 && abstractC7966u.m32593e()) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // p291m9.AbstractC7950o1
    /* JADX INFO: renamed from: a */
    public final void mo32496a(@NonNull Status status) {
        this.f29968c.m44265d(this.f29969d.mo32414a(status));
    }

    @Override // p291m9.AbstractC7950o1
    /* JADX INFO: renamed from: b */
    public final void mo32497b(@NonNull Exception exc) {
        this.f29968c.m44265d(exc);
    }

    @Override // p291m9.AbstractC7950o1
    /* JADX INFO: renamed from: c */
    public final void mo32498c(C7934j0 c7934j0) throws DeadObjectException {
        try {
            this.f29967b.mo32482d(c7934j0.m32538t(), this.f29968c);
        } catch (DeadObjectException e10) {
            throw e10;
        } catch (RemoteException e11) {
            mo32496a(AbstractC7950o1.m32565e(e11));
        } catch (RuntimeException e12) {
            this.f29968c.m44265d(e12);
        }
    }

    @Override // p291m9.AbstractC7950o1
    /* JADX INFO: renamed from: d */
    public final void mo32544d(@NonNull C7981z c7981z, boolean z10) {
        c7981z.m32611d(this.f29968c, z10);
    }

    @Override // p291m9.AbstractC7958r0
    /* JADX INFO: renamed from: f */
    public final boolean mo32550f(C7934j0 c7934j0) {
        return this.f29967b.m32593e();
    }

    @Override // p291m9.AbstractC7958r0
    /* JADX INFO: renamed from: g */
    public final C7042d[] mo32551g(C7934j0 c7934j0) {
        return this.f29967b.m32595g();
    }
}
