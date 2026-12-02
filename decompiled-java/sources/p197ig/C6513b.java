package p197ig;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: ig.b */
/* JADX INFO: loaded from: classes2.dex */
public class C6513b {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC6512a f25269a;

    /* JADX INFO: renamed from: b */
    public static volatile InterfaceC6512a f25270b;

    /* JADX INFO: renamed from: ig.b$b */
    public static class b implements InterfaceC6512a {
        public b() {
        }

        @Override // p197ig.InterfaceC6512a
        @NonNull
        /* JADX INFO: renamed from: a */
        public ExecutorService mo27857a(ThreadFactory threadFactory, EnumC6514c enumC6514c) {
            return m27859b(1, threadFactory, enumC6514c);
        }

        @NonNull
        @SuppressLint({"ThreadPoolCreation"})
        /* JADX INFO: renamed from: b */
        public ExecutorService m27859b(int i10, ThreadFactory threadFactory, EnumC6514c enumC6514c) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i10, i10, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            return Executors.unconfigurableExecutorService(threadPoolExecutor);
        }
    }

    static {
        b bVar = new b();
        f25269a = bVar;
        f25270b = bVar;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC6512a m27858a() {
        return f25270b;
    }
}
