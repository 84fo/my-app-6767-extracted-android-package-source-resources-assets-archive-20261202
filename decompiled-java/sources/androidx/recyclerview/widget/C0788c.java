package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: androidx.recyclerview.widget.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0788c<T> {

    /* JADX INFO: renamed from: a */
    public final Executor f3479a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final Executor f3480b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final C0792g.f<T> f3481c;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.c$a */
    public static final class a<T> {

        /* JADX INFO: renamed from: d */
        public static final Object f3482d = new Object();

        /* JADX INFO: renamed from: e */
        public static Executor f3483e;

        /* JADX INFO: renamed from: a */
        public Executor f3484a;

        /* JADX INFO: renamed from: b */
        public Executor f3485b;

        /* JADX INFO: renamed from: c */
        public final C0792g.f<T> f3486c;

        public a(@NonNull C0792g.f<T> fVar) {
            this.f3486c = fVar;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public C0788c<T> m4606a() {
            if (this.f3485b == null) {
                synchronized (f3482d) {
                    try {
                        if (f3483e == null) {
                            f3483e = Executors.newFixedThreadPool(2);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                this.f3485b = f3483e;
            }
            return new C0788c<>(this.f3484a, this.f3485b, this.f3486c);
        }
    }

    public C0788c(Executor executor, @NonNull Executor executor2, @NonNull C0792g.f<T> fVar) {
        this.f3479a = executor;
        this.f3480b = executor2;
        this.f3481c = fVar;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public Executor m4603a() {
        return this.f3480b;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public C0792g.f<T> m4604b() {
        return this.f3481c;
    }

    /* JADX INFO: renamed from: c */
    public Executor m4605c() {
        return this.f3479a;
    }
}
