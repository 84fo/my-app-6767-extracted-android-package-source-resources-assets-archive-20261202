package p291m9;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import p268l9.C7481b;
import p457tb.C11292k;

/* JADX INFO: renamed from: m9.i1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7932i1 extends AbstractC7958r0 {

    /* JADX INFO: renamed from: b */
    public final C11292k f29942b;

    public AbstractC7932i1(int i10, C11292k c11292k) {
        super(i10);
        this.f29942b = c11292k;
    }

    @Override // p291m9.AbstractC7950o1
    /* JADX INFO: renamed from: a */
    public final void mo32496a(@NonNull Status status) {
        this.f29942b.m44265d(new C7481b(status));
    }

    @Override // p291m9.AbstractC7950o1
    /* JADX INFO: renamed from: b */
    public final void mo32497b(@NonNull Exception exc) {
        this.f29942b.m44265d(exc);
    }

    @Override // p291m9.AbstractC7950o1
    /* JADX INFO: renamed from: c */
    public final void mo32498c(C7934j0 c7934j0) throws DeadObjectException {
        try {
            mo32499h(c7934j0);
        } catch (DeadObjectException e10) {
            mo32496a(AbstractC7950o1.m32565e(e10));
            throw e10;
        } catch (RemoteException e11) {
            mo32496a(AbstractC7950o1.m32565e(e11));
        } catch (RuntimeException e12) {
            this.f29942b.m44265d(e12);
        }
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo32499h(C7934j0 c7934j0);
}
