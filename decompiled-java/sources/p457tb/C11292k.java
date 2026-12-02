package p457tb;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;

/* JADX INFO: renamed from: tb.k */
/* JADX INFO: loaded from: classes.dex */
public class C11292k<TResult> {

    /* JADX INFO: renamed from: a */
    public final C11299n0 f41651a = new C11299n0();

    public C11292k() {
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public Task<TResult> m44262a() {
        return this.f41651a;
    }

    /* JADX INFO: renamed from: b */
    public void m44263b(@NonNull Exception exc) {
        this.f41651a.m44279p(exc);
    }

    /* JADX INFO: renamed from: c */
    public void m44264c(TResult tresult) {
        this.f41651a.m44280q(tresult);
    }

    /* JADX INFO: renamed from: d */
    public boolean m44265d(@NonNull Exception exc) {
        return this.f41651a.m44282s(exc);
    }

    /* JADX INFO: renamed from: e */
    public boolean m44266e(TResult tresult) {
        return this.f41651a.m44283t(tresult);
    }

    public C11292k(@NonNull AbstractC11272a abstractC11272a) {
        abstractC11272a.mo44245b(new C11291j0(this));
    }
}
