package me;

import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.logging.Level;
import java.util.logging.Logger;
import je.C6866n;
import je.C6873u;

/* JADX INFO: renamed from: me.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C8050f implements Closeable {

    /* JADX INFO: renamed from: d */
    public static final c f30200d;

    /* JADX INFO: renamed from: a */
    public final c f30201a;

    /* JADX INFO: renamed from: b */
    public final Deque<Closeable> f30202b = new ArrayDeque(4);

    /* JADX INFO: renamed from: c */
    public Throwable f30203c;

    /* JADX INFO: renamed from: me.f$a */
    public static final class a implements c {

        /* JADX INFO: renamed from: a */
        public static final a f30204a = new a();

        @Override // me.C8050f.c
        /* JADX INFO: renamed from: a */
        public void mo32833a(Closeable closeable, Throwable th2, Throwable th3) {
            Logger logger = C8049e.f30199a;
            Level level = Level.WARNING;
            String strValueOf = String.valueOf(closeable);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 42);
            sb2.append("Suppressing exception thrown when closing ");
            sb2.append(strValueOf);
            logger.log(level, sb2.toString(), th3);
        }
    }

    /* JADX INFO: renamed from: me.f$b */
    public static final class b implements c {

        /* JADX INFO: renamed from: a */
        public final Method f30205a;

        public b(Method method) {
            this.f30205a = method;
        }

        /* JADX INFO: renamed from: b */
        public static b m32834b() {
            try {
                return new b(Throwable.class.getMethod("addSuppressed", Throwable.class));
            } catch (Throwable unused) {
                return null;
            }
        }

        @Override // me.C8050f.c
        /* JADX INFO: renamed from: a */
        public void mo32833a(Closeable closeable, Throwable th2, Throwable th3) {
            if (th2 == th3) {
                return;
            }
            try {
                this.f30205a.invoke(th2, th3);
            } catch (Throwable unused) {
                a.f30204a.mo32833a(closeable, th2, th3);
            }
        }
    }

    /* JADX INFO: renamed from: me.f$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo32833a(Closeable closeable, Throwable th2, Throwable th3);
    }

    static {
        c cVarM32834b = b.m32834b();
        if (cVarM32834b == null) {
            cVarM32834b = a.f30204a;
        }
        f30200d = cVarM32834b;
    }

    public C8050f(c cVar) {
        this.f30201a = (c) C6866n.m28866l(cVar);
    }

    /* JADX INFO: renamed from: a */
    public static C8050f m32830a() {
        return new C8050f(f30200d);
    }

    /* JADX INFO: renamed from: b */
    public <C extends Closeable> C m32831b(C c10) {
        if (c10 != null) {
            this.f30202b.addFirst(c10);
        }
        return c10;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X */
    /* JADX INFO: renamed from: c */
    public RuntimeException m32832c(Throwable th2) throws X {
        C6866n.m28866l(th2);
        this.f30203c = th2;
        C6873u.m28906h(th2, IOException.class);
        throw new RuntimeException(th2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws X {
        Throwable th2 = this.f30203c;
        while (!this.f30202b.isEmpty()) {
            Closeable closeableRemoveFirst = this.f30202b.removeFirst();
            try {
                closeableRemoveFirst.close();
            } catch (Throwable th3) {
                if (th2 == null) {
                    th2 = th3;
                } else {
                    this.f30201a.mo32833a(closeableRemoveFirst, th2, th3);
                }
            }
        }
        if (this.f30203c != null || th2 == null) {
            return;
        }
        C6873u.m28906h(th2, IOException.class);
        throw new AssertionError(th2);
    }
}
