package p457tb;

import androidx.annotation.NonNull;
import java.util.concurrent.ExecutionException;

/* JADX INFO: renamed from: tb.r */
/* JADX INFO: loaded from: classes.dex */
public final class C11304r<T> implements InterfaceC11303q<T> {

    /* JADX INFO: renamed from: a */
    public final Object f41666a = new Object();

    /* JADX INFO: renamed from: b */
    public final int f41667b;

    /* JADX INFO: renamed from: c */
    public final C11299n0 f41668c;

    /* JADX INFO: renamed from: d */
    public int f41669d;

    /* JADX INFO: renamed from: e */
    public int f41670e;

    /* JADX INFO: renamed from: f */
    public int f41671f;

    /* JADX INFO: renamed from: g */
    public Exception f41672g;

    /* JADX INFO: renamed from: h */
    public boolean f41673h;

    public C11304r(int i10, C11299n0 c11299n0) {
        this.f41667b = i10;
        this.f41668c = c11299n0;
    }

    /* JADX INFO: renamed from: b */
    private final void m44290b() {
        if (this.f41669d + this.f41670e + this.f41671f == this.f41667b) {
            if (this.f41672g == null) {
                if (this.f41673h) {
                    this.f41668c.m44281r();
                    return;
                } else {
                    this.f41668c.m44280q(null);
                    return;
                }
            }
            this.f41668c.m44279p(new ExecutionException(this.f41670e + " out of " + this.f41667b + " underlying tasks failed", this.f41672g));
        }
    }

    @Override // p457tb.InterfaceC11280e
    /* JADX INFO: renamed from: a */
    public final void mo44254a() {
        synchronized (this.f41666a) {
            this.f41671f++;
            this.f41673h = true;
            m44290b();
        }
    }

    @Override // p457tb.InterfaceC11282f
    public final void onFailure(@NonNull Exception exc) {
        synchronized (this.f41666a) {
            this.f41670e++;
            this.f41672g = exc;
            m44290b();
        }
    }

    @Override // p457tb.InterfaceC11284g
    public final void onSuccess(T t8) {
        synchronized (this.f41666a) {
            this.f41669d++;
            m44290b();
        }
    }
}
