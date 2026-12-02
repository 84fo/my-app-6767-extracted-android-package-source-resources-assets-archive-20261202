package p291m9;

import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import p329o9.C9177s;
import p526w9.ExecutorC12518a;

/* JADX INFO: renamed from: m9.k */
/* JADX INFO: loaded from: classes.dex */
public final class C7936k<L> {

    /* JADX INFO: renamed from: a */
    public final Executor f29956a;

    /* JADX INFO: renamed from: b */
    public volatile Object f29957b;

    /* JADX INFO: renamed from: c */
    public volatile a f29958c;

    /* JADX INFO: renamed from: m9.k$a */
    public static final class a<L> {

        /* JADX INFO: renamed from: a */
        public final Object f29959a;

        /* JADX INFO: renamed from: b */
        public final String f29960b;

        public a(L l10, String str) {
            this.f29959a = l10;
            this.f29960b = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f29959a == aVar.f29959a && this.f29960b.equals(aVar.f29960b);
        }

        public int hashCode() {
            return (System.identityHashCode(this.f29959a) * 31) + this.f29960b.hashCode();
        }
    }

    /* JADX INFO: renamed from: m9.k$b */
    public interface b<L> {
        /* JADX INFO: renamed from: a */
        void mo27614a(@NonNull L l10);

        /* JADX INFO: renamed from: b */
        void mo27615b();
    }

    public C7936k(@NonNull Looper looper, @NonNull L l10, @NonNull String str) {
        this.f29956a = new ExecutorC12518a(looper);
        this.f29957b = C9177s.m37508m(l10, "Listener must not be null");
        this.f29958c = new a(l10, C9177s.m37501f(str));
    }

    /* JADX INFO: renamed from: a */
    public void m32540a() {
        this.f29957b = null;
        this.f29958c = null;
    }

    /* JADX INFO: renamed from: b */
    public a<L> m32541b() {
        return this.f29958c;
    }

    /* JADX INFO: renamed from: c */
    public void m32542c(@NonNull final b<? super L> bVar) {
        C9177s.m37508m(bVar, "Notifier must not be null");
        this.f29956a.execute(new Runnable() { // from class: m9.s0
            @Override // java.lang.Runnable
            public final void run() {
                this.f30004a.m32543d(bVar);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final void m32543d(b bVar) {
        Object obj = this.f29957b;
        if (obj == null) {
            bVar.mo27615b();
            return;
        }
        try {
            bVar.mo27614a(obj);
        } catch (RuntimeException e10) {
            bVar.mo27615b();
            throw e10;
        }
    }

    public C7936k(@NonNull Executor executor, @NonNull L l10, @NonNull String str) {
        this.f29956a = (Executor) C9177s.m37508m(executor, "Executor must not be null");
        this.f29957b = C9177s.m37508m(l10, "Listener must not be null");
        this.f29958c = new a(l10, C9177s.m37501f(str));
    }
}
