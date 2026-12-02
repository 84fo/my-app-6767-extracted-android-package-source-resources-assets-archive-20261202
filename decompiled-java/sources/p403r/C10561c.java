package p403r;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: r.c */
/* JADX INFO: loaded from: classes.dex */
public class C10561c extends AbstractC10563e {

    /* JADX INFO: renamed from: c */
    public static volatile C10561c f39473c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public static final Executor f39474d = new Executor() { // from class: r.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            C10561c.m41816g().mo41819c(runnable);
        }
    };

    /* JADX INFO: renamed from: e */
    @NonNull
    public static final Executor f39475e = new Executor() { // from class: r.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            C10561c.m41816g().mo41817a(runnable);
        }
    };

    /* JADX INFO: renamed from: a */
    @NonNull
    public AbstractC10563e f39476a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final AbstractC10563e f39477b;

    public C10561c() {
        C10562d c10562d = new C10562d();
        this.f39477b = c10562d;
        this.f39476a = c10562d;
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public static Executor m41815f() {
        return f39475e;
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public static C10561c m41816g() {
        if (f39473c != null) {
            return f39473c;
        }
        synchronized (C10561c.class) {
            try {
                if (f39473c == null) {
                    f39473c = new C10561c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f39473c;
    }

    @Override // p403r.AbstractC10563e
    /* JADX INFO: renamed from: a */
    public void mo41817a(@NonNull Runnable runnable) {
        this.f39476a.mo41817a(runnable);
    }

    @Override // p403r.AbstractC10563e
    /* JADX INFO: renamed from: b */
    public boolean mo41818b() {
        return this.f39476a.mo41818b();
    }

    @Override // p403r.AbstractC10563e
    /* JADX INFO: renamed from: c */
    public void mo41819c(@NonNull Runnable runnable) {
        this.f39476a.mo41819c(runnable);
    }
}
