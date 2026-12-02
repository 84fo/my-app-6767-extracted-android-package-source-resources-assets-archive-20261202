package p185i1;

import java.nio.ByteBuffer;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: i1.p */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC6398p {

    /* JADX INFO: renamed from: i1.p$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        default void mo27469a(boolean z10) {
        }
    }

    /* JADX INFO: renamed from: i1.p$b */
    public static class b extends Exception {
        public b(String str) {
            super(str);
        }

        public b(Throwable th2) {
            super(th2);
        }
    }

    /* JADX INFO: renamed from: i1.p$c */
    public static abstract class c {
        /* JADX INFO: renamed from: c */
        public static c m27471c(int i10, long j10) {
            return new C6404v(i10, j10);
        }

        /* JADX INFO: renamed from: a */
        public abstract int mo27472a();

        /* JADX INFO: renamed from: b */
        public abstract long mo27473b();
    }

    /* JADX INFO: renamed from: a */
    void mo27416a();

    /* JADX INFO: renamed from: b */
    void mo27417b(a aVar, Executor executor);

    c read(ByteBuffer byteBuffer);

    void start();

    void stop();
}
