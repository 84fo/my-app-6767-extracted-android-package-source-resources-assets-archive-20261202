package pe;

import com.google.android.gms.internal.mlkit_vision_barcode.C2303a;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import je.C6866n;
import je.C6870r;
import je.C6873u;
import p384qe.AbstractC10269a;
import p384qe.C10270b;
import p579y1.C13017b;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: pe.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9988b<V> extends AbstractC10269a implements InterfaceFutureC10017x<V> {

    /* JADX INFO: renamed from: d */
    public static final boolean f37633d;

    /* JADX INFO: renamed from: e */
    public static final Logger f37634e;

    /* JADX INFO: renamed from: f */
    public static final b f37635f;

    /* JADX INFO: renamed from: g */
    public static final Object f37636g;

    /* JADX INFO: renamed from: a */
    public volatile Object f37637a;

    /* JADX INFO: renamed from: b */
    public volatile e f37638b;

    /* JADX INFO: renamed from: c */
    public volatile l f37639c;

    /* JADX INFO: renamed from: pe.b$b */
    public static abstract class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public abstract boolean mo39989a(AbstractC9988b<?> abstractC9988b, e eVar, e eVar2);

        /* JADX INFO: renamed from: b */
        public abstract boolean mo39990b(AbstractC9988b<?> abstractC9988b, Object obj, Object obj2);

        /* JADX INFO: renamed from: c */
        public abstract boolean mo39991c(AbstractC9988b<?> abstractC9988b, l lVar, l lVar2);

        /* JADX INFO: renamed from: d */
        public abstract e mo39992d(AbstractC9988b<?> abstractC9988b, e eVar);

        /* JADX INFO: renamed from: e */
        public abstract l mo39993e(AbstractC9988b<?> abstractC9988b, l lVar);

        /* JADX INFO: renamed from: f */
        public abstract void mo39994f(l lVar, l lVar2);

        /* JADX INFO: renamed from: g */
        public abstract void mo39995g(l lVar, Thread thread);
    }

    /* JADX INFO: renamed from: pe.b$c */
    public static final class c {

        /* JADX INFO: renamed from: c */
        public static final c f37640c;

        /* JADX INFO: renamed from: d */
        public static final c f37641d;

        /* JADX INFO: renamed from: a */
        public final boolean f37642a;

        /* JADX INFO: renamed from: b */
        public final Throwable f37643b;

        static {
            if (AbstractC9988b.f37633d) {
                f37641d = null;
                f37640c = null;
            } else {
                f37641d = new c(false, null);
                f37640c = new c(true, null);
            }
        }

        public c(boolean z10, Throwable th2) {
            this.f37642a = z10;
            this.f37643b = th2;
        }
    }

    /* JADX INFO: renamed from: pe.b$d */
    public static final class d {

        /* JADX INFO: renamed from: b */
        public static final d f37644b = new d(new a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a */
        public final Throwable f37645a;

        /* JADX INFO: renamed from: pe.b$d$a */
        public class a extends Throwable {
            public a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        public d(Throwable th2) {
            this.f37645a = (Throwable) C6866n.m28866l(th2);
        }
    }

    /* JADX INFO: renamed from: pe.b$f */
    public static final class f extends b {

        /* JADX INFO: renamed from: a */
        public final AtomicReferenceFieldUpdater<l, Thread> f37650a;

        /* JADX INFO: renamed from: b */
        public final AtomicReferenceFieldUpdater<l, l> f37651b;

        /* JADX INFO: renamed from: c */
        public final AtomicReferenceFieldUpdater<AbstractC9988b, l> f37652c;

        /* JADX INFO: renamed from: d */
        public final AtomicReferenceFieldUpdater<AbstractC9988b, e> f37653d;

        /* JADX INFO: renamed from: e */
        public final AtomicReferenceFieldUpdater<AbstractC9988b, Object> f37654e;

        public f(AtomicReferenceFieldUpdater<l, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<l, l> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<AbstractC9988b, l> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<AbstractC9988b, e> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<AbstractC9988b, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f37650a = atomicReferenceFieldUpdater;
            this.f37651b = atomicReferenceFieldUpdater2;
            this.f37652c = atomicReferenceFieldUpdater3;
            this.f37653d = atomicReferenceFieldUpdater4;
            this.f37654e = atomicReferenceFieldUpdater5;
        }

        @Override // pe.AbstractC9988b.b
        /* JADX INFO: renamed from: a */
        public boolean mo39989a(AbstractC9988b<?> abstractC9988b, e eVar, e eVar2) {
            return C13017b.m49676a(this.f37653d, abstractC9988b, eVar, eVar2);
        }

        @Override // pe.AbstractC9988b.b
        /* JADX INFO: renamed from: b */
        public boolean mo39990b(AbstractC9988b<?> abstractC9988b, Object obj, Object obj2) {
            return C13017b.m49676a(this.f37654e, abstractC9988b, obj, obj2);
        }

        @Override // pe.AbstractC9988b.b
        /* JADX INFO: renamed from: c */
        public boolean mo39991c(AbstractC9988b<?> abstractC9988b, l lVar, l lVar2) {
            return C13017b.m49676a(this.f37652c, abstractC9988b, lVar, lVar2);
        }

        @Override // pe.AbstractC9988b.b
        /* JADX INFO: renamed from: d */
        public e mo39992d(AbstractC9988b<?> abstractC9988b, e eVar) {
            return this.f37653d.getAndSet(abstractC9988b, eVar);
        }

        @Override // pe.AbstractC9988b.b
        /* JADX INFO: renamed from: e */
        public l mo39993e(AbstractC9988b<?> abstractC9988b, l lVar) {
            return this.f37652c.getAndSet(abstractC9988b, lVar);
        }

        @Override // pe.AbstractC9988b.b
        /* JADX INFO: renamed from: f */
        public void mo39994f(l lVar, l lVar2) {
            this.f37651b.lazySet(lVar, lVar2);
        }

        @Override // pe.AbstractC9988b.b
        /* JADX INFO: renamed from: g */
        public void mo39995g(l lVar, Thread thread) {
            this.f37650a.lazySet(lVar, thread);
        }
    }

    /* JADX INFO: renamed from: pe.b$g */
    public static final class g<V> implements Runnable {

        /* JADX INFO: renamed from: a */
        public final AbstractC9988b<V> f37655a;

        /* JADX INFO: renamed from: b */
        public final InterfaceFutureC10017x<? extends V> f37656b;

        public g(AbstractC9988b<V> abstractC9988b, InterfaceFutureC10017x<? extends V> interfaceFutureC10017x) {
            this.f37655a = abstractC9988b;
            this.f37656b = interfaceFutureC10017x;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f37655a.f37637a != this) {
                return;
            }
            if (AbstractC9988b.f37635f.mo39990b(this.f37655a, this, AbstractC9988b.m39971w(this.f37656b))) {
                AbstractC9988b.m39969t(this.f37655a);
            }
        }
    }

    /* JADX INFO: renamed from: pe.b$h */
    public static final class h extends b {
        public h() {
            super();
        }

        @Override // pe.AbstractC9988b.b
        /* JADX INFO: renamed from: a */
        public boolean mo39989a(AbstractC9988b<?> abstractC9988b, e eVar, e eVar2) {
            synchronized (abstractC9988b) {
                try {
                    if (abstractC9988b.f37638b != eVar) {
                        return false;
                    }
                    abstractC9988b.f37638b = eVar2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // pe.AbstractC9988b.b
        /* JADX INFO: renamed from: b */
        public boolean mo39990b(AbstractC9988b<?> abstractC9988b, Object obj, Object obj2) {
            synchronized (abstractC9988b) {
                try {
                    if (abstractC9988b.f37637a != obj) {
                        return false;
                    }
                    abstractC9988b.f37637a = obj2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // pe.AbstractC9988b.b
        /* JADX INFO: renamed from: c */
        public boolean mo39991c(AbstractC9988b<?> abstractC9988b, l lVar, l lVar2) {
            synchronized (abstractC9988b) {
                try {
                    if (abstractC9988b.f37639c != lVar) {
                        return false;
                    }
                    abstractC9988b.f37639c = lVar2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // pe.AbstractC9988b.b
        /* JADX INFO: renamed from: d */
        public e mo39992d(AbstractC9988b<?> abstractC9988b, e eVar) {
            e eVar2;
            synchronized (abstractC9988b) {
                try {
                    eVar2 = abstractC9988b.f37638b;
                    if (eVar2 != eVar) {
                        abstractC9988b.f37638b = eVar;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return eVar2;
        }

        @Override // pe.AbstractC9988b.b
        /* JADX INFO: renamed from: e */
        public l mo39993e(AbstractC9988b<?> abstractC9988b, l lVar) {
            l lVar2;
            synchronized (abstractC9988b) {
                try {
                    lVar2 = abstractC9988b.f37639c;
                    if (lVar2 != lVar) {
                        abstractC9988b.f37639c = lVar;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return lVar2;
        }

        @Override // pe.AbstractC9988b.b
        /* JADX INFO: renamed from: f */
        public void mo39994f(l lVar, l lVar2) {
            lVar.f37665b = lVar2;
        }

        @Override // pe.AbstractC9988b.b
        /* JADX INFO: renamed from: g */
        public void mo39995g(l lVar, Thread thread) {
            lVar.f37664a = thread;
        }
    }

    /* JADX INFO: renamed from: pe.b$i */
    public interface i<V> extends InterfaceFutureC10017x<V> {
    }

    /* JADX INFO: renamed from: pe.b$j */
    public static abstract class j<V> extends AbstractC9988b<V> implements i<V> {
        @Override // pe.AbstractC9988b, pe.InterfaceFutureC10017x
        /* JADX INFO: renamed from: a */
        public void mo39979a(Runnable runnable, Executor executor) {
            super.mo39979a(runnable, executor);
        }

        @Override // pe.AbstractC9988b, java.util.concurrent.Future
        public final boolean cancel(boolean z10) {
            return super.cancel(z10);
        }

        @Override // pe.AbstractC9988b, java.util.concurrent.Future
        public V get() {
            return (V) super.get();
        }

        @Override // pe.AbstractC9988b, java.util.concurrent.Future
        public final boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // pe.AbstractC9988b, java.util.concurrent.Future
        public boolean isDone() {
            return super.isDone();
        }

        @Override // pe.AbstractC9988b, java.util.concurrent.Future
        public V get(long j10, TimeUnit timeUnit) {
            return (V) super.get(j10, timeUnit);
        }
    }

    /* JADX INFO: renamed from: pe.b$k */
    public static final class k extends b {

        /* JADX INFO: renamed from: a */
        public static final Unsafe f37657a;

        /* JADX INFO: renamed from: b */
        public static final long f37658b;

        /* JADX INFO: renamed from: c */
        public static final long f37659c;

        /* JADX INFO: renamed from: d */
        public static final long f37660d;

        /* JADX INFO: renamed from: e */
        public static final long f37661e;

        /* JADX INFO: renamed from: f */
        public static final long f37662f;

        /* JADX INFO: renamed from: pe.b$k$a */
        public class a implements PrivilegedExceptionAction<Unsafe> {
            @Override // java.security.PrivilegedExceptionAction
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Unsafe run() throws IllegalAccessException {
                for (Field field : Unsafe.class.getDeclaredFields()) {
                    field.setAccessible(true);
                    Object obj = field.get(null);
                    if (Unsafe.class.isInstance(obj)) {
                        return (Unsafe) Unsafe.class.cast(obj);
                    }
                }
                throw new NoSuchFieldError("the Unsafe");
            }
        }

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (PrivilegedActionException e10) {
                    throw new RuntimeException("Could not initialize intrinsics", e10.getCause());
                }
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new a());
            }
            try {
                f37659c = unsafe.objectFieldOffset(AbstractC9988b.class.getDeclaredField("c"));
                f37658b = unsafe.objectFieldOffset(AbstractC9988b.class.getDeclaredField("b"));
                f37660d = unsafe.objectFieldOffset(AbstractC9988b.class.getDeclaredField("a"));
                f37661e = unsafe.objectFieldOffset(l.class.getDeclaredField("a"));
                f37662f = unsafe.objectFieldOffset(l.class.getDeclaredField("b"));
                f37657a = unsafe;
            } catch (Exception e11) {
                C6873u.m28908j(e11);
                throw new RuntimeException(e11);
            }
        }

        public k() {
            super();
        }

        @Override // pe.AbstractC9988b.b
        /* JADX INFO: renamed from: a */
        public boolean mo39989a(AbstractC9988b<?> abstractC9988b, e eVar, e eVar2) {
            return C2303a.m11541a(f37657a, abstractC9988b, f37658b, eVar, eVar2);
        }

        @Override // pe.AbstractC9988b.b
        /* JADX INFO: renamed from: b */
        public boolean mo39990b(AbstractC9988b<?> abstractC9988b, Object obj, Object obj2) {
            return C2303a.m11541a(f37657a, abstractC9988b, f37660d, obj, obj2);
        }

        @Override // pe.AbstractC9988b.b
        /* JADX INFO: renamed from: c */
        public boolean mo39991c(AbstractC9988b<?> abstractC9988b, l lVar, l lVar2) {
            return C2303a.m11541a(f37657a, abstractC9988b, f37659c, lVar, lVar2);
        }

        @Override // pe.AbstractC9988b.b
        /* JADX INFO: renamed from: d */
        public e mo39992d(AbstractC9988b<?> abstractC9988b, e eVar) {
            e eVar2;
            do {
                eVar2 = abstractC9988b.f37638b;
                if (eVar == eVar2) {
                    break;
                }
            } while (!mo39989a(abstractC9988b, eVar2, eVar));
            return eVar2;
        }

        @Override // pe.AbstractC9988b.b
        /* JADX INFO: renamed from: e */
        public l mo39993e(AbstractC9988b<?> abstractC9988b, l lVar) {
            l lVar2;
            do {
                lVar2 = abstractC9988b.f37639c;
                if (lVar == lVar2) {
                    break;
                }
            } while (!mo39991c(abstractC9988b, lVar2, lVar));
            return lVar2;
        }

        @Override // pe.AbstractC9988b.b
        /* JADX INFO: renamed from: f */
        public void mo39994f(l lVar, l lVar2) {
            f37657a.putObject(lVar, f37662f, lVar2);
        }

        @Override // pe.AbstractC9988b.b
        /* JADX INFO: renamed from: g */
        public void mo39995g(l lVar, Thread thread) {
            f37657a.putObject(lVar, f37661e, thread);
        }
    }

    /* JADX INFO: renamed from: pe.b$l */
    public static final class l {

        /* JADX INFO: renamed from: c */
        public static final l f37663c = new l(false);

        /* JADX INFO: renamed from: a */
        public volatile Thread f37664a;

        /* JADX INFO: renamed from: b */
        public volatile l f37665b;

        public l(boolean z10) {
        }

        /* JADX INFO: renamed from: a */
        public void m39997a(l lVar) {
            AbstractC9988b.f37635f.mo39994f(this, lVar);
        }

        /* JADX INFO: renamed from: b */
        public void m39998b() {
            Thread thread = this.f37664a;
            if (thread != null) {
                this.f37664a = null;
                LockSupport.unpark(thread);
            }
        }

        public l() {
            AbstractC9988b.f37635f.mo39995g(this, Thread.currentThread());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.util.logging.Logger] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v0, types: [pe.b$a] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v3 */
    static {
        boolean z10;
        Throwable th2;
        b fVar;
        try {
            z10 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z10 = false;
        }
        f37633d = z10;
        f37634e = Logger.getLogger(AbstractC9988b.class.getName());
        ?? r10 = 0;
        r10 = 0;
        try {
            fVar = new k();
            th2 = null;
        } catch (Throwable th3) {
            th2 = th3;
            try {
                fVar = new f(AtomicReferenceFieldUpdater.newUpdater(l.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(l.class, l.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC9988b.class, l.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractC9988b.class, e.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC9988b.class, Object.class, "a"));
            } catch (Throwable th4) {
                h hVar = new h();
                r10 = th4;
                fVar = hVar;
            }
        }
        f37635f = fVar;
        if (r10 != 0) {
            ?? r11 = f37634e;
            Level level = Level.SEVERE;
            r11.log(level, "UnsafeAtomicHelper is broken!", th2);
            r11.log(level, "SafeAtomicHelper is broken!", r10);
        }
        f37636g = new Object();
    }

    /* JADX INFO: renamed from: r */
    public static CancellationException m39968r(String str, Throwable th2) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th2);
        return cancellationException;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: t */
    public static void m39969t(AbstractC9988b<?> abstractC9988b) {
        e eVar = null;
        while (true) {
            abstractC9988b.m39973B();
            abstractC9988b.mo39947o();
            e eVarM39985s = abstractC9988b.m39985s(eVar);
            while (eVarM39985s != null) {
                eVar = eVarM39985s.f37649c;
                Runnable runnable = eVarM39985s.f37647a;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof g) {
                    g gVar = (g) runnable2;
                    abstractC9988b = gVar.f37655a;
                    if (abstractC9988b.f37637a == gVar) {
                        if (f37635f.mo39990b(abstractC9988b, gVar, m39971w(gVar.f37656b))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = eVarM39985s.f37648b;
                    Objects.requireNonNull(executor);
                    m39970u(runnable2, executor);
                }
                eVarM39985s = eVar;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m39970u(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            Logger logger = f37634e;
            Level level = Level.SEVERE;
            String strValueOf = String.valueOf(runnable);
            String strValueOf2 = String.valueOf(executor);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 57 + strValueOf2.length());
            sb2.append("RuntimeException while executing runnable ");
            sb2.append(strValueOf);
            sb2.append(" with executor ");
            sb2.append(strValueOf2);
            logger.log(level, sb2.toString(), (Throwable) e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w */
    public static Object m39971w(InterfaceFutureC10017x<?> interfaceFutureC10017x) {
        Throwable thM41142a;
        if (interfaceFutureC10017x instanceof i) {
            Object cVar = ((AbstractC9988b) interfaceFutureC10017x).f37637a;
            if (cVar instanceof c) {
                c cVar2 = (c) cVar;
                if (cVar2.f37642a) {
                    cVar = cVar2.f37643b != null ? new c(false, cVar2.f37643b) : c.f37641d;
                }
            }
            Objects.requireNonNull(cVar);
            return cVar;
        }
        if ((interfaceFutureC10017x instanceof AbstractC10269a) && (thM41142a = C10270b.m41142a((AbstractC10269a) interfaceFutureC10017x)) != null) {
            return new d(thM41142a);
        }
        boolean zIsCancelled = interfaceFutureC10017x.isCancelled();
        if ((!f37633d) && zIsCancelled) {
            c cVar3 = c.f37641d;
            Objects.requireNonNull(cVar3);
            return cVar3;
        }
        try {
            Object objM39972x = m39972x(interfaceFutureC10017x);
            if (!zIsCancelled) {
                return objM39972x == null ? f37636g : objM39972x;
            }
            String strValueOf = String.valueOf(interfaceFutureC10017x);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 84);
            sb2.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");
            sb2.append(strValueOf);
            return new c(false, new IllegalArgumentException(sb2.toString()));
        } catch (CancellationException e10) {
            if (zIsCancelled) {
                return new c(false, e10);
            }
            String strValueOf2 = String.valueOf(interfaceFutureC10017x);
            StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 77);
            sb3.append("get() threw CancellationException, despite reporting isCancelled() == false: ");
            sb3.append(strValueOf2);
            return new d(new IllegalArgumentException(sb3.toString(), e10));
        } catch (ExecutionException e11) {
            if (!zIsCancelled) {
                return new d(e11.getCause());
            }
            String strValueOf3 = String.valueOf(interfaceFutureC10017x);
            StringBuilder sb4 = new StringBuilder(strValueOf3.length() + 84);
            sb4.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");
            sb4.append(strValueOf3);
            return new c(false, new IllegalArgumentException(sb4.toString(), e11));
        } catch (Throwable th2) {
            return new d(th2);
        }
    }

    /* JADX INFO: renamed from: x */
    private static <V> V m39972x(Future<V> future) {
        V v8;
        boolean z10 = false;
        while (true) {
            try {
                v8 = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return v8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: A */
    public String mo39944A() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        long delay = ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS);
        StringBuilder sb2 = new StringBuilder(41);
        sb2.append("remaining delay=[");
        sb2.append(delay);
        sb2.append(" ms]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: B */
    public final void m39973B() {
        for (l lVarMo39993e = f37635f.mo39993e(this, l.f37663c); lVarMo39993e != null; lVarMo39993e = lVarMo39993e.f37665b) {
            lVarMo39993e.m39998b();
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m39974C(l lVar) {
        lVar.f37664a = null;
        while (true) {
            l lVar2 = this.f37639c;
            if (lVar2 == l.f37663c) {
                return;
            }
            l lVar3 = null;
            while (lVar2 != null) {
                l lVar4 = lVar2.f37665b;
                if (lVar2.f37664a != null) {
                    lVar3 = lVar2;
                } else if (lVar3 != null) {
                    lVar3.f37665b = lVar4;
                    if (lVar3.f37664a == null) {
                    }
                } else if (!f37635f.mo39991c(this, lVar2, lVar4)) {
                }
                lVar2 = lVar4;
            }
            return;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: D */
    public boolean mo39975D(V v8) {
        if (v8 == null) {
            v8 = (V) f37636g;
        }
        if (!f37635f.mo39990b(this, null, v8)) {
            return false;
        }
        m39969t(this);
        return true;
    }

    /* JADX INFO: renamed from: E */
    public boolean mo39976E(Throwable th2) {
        if (!f37635f.mo39990b(this, null, new d((Throwable) C6866n.m28866l(th2)))) {
            return false;
        }
        m39969t(this);
        return true;
    }

    /* JADX INFO: renamed from: F */
    public boolean m39977F(InterfaceFutureC10017x<? extends V> interfaceFutureC10017x) {
        d dVar;
        C6866n.m28866l(interfaceFutureC10017x);
        Object obj = this.f37637a;
        if (obj == null) {
            if (interfaceFutureC10017x.isDone()) {
                if (!f37635f.mo39990b(this, null, m39971w(interfaceFutureC10017x))) {
                    return false;
                }
                m39969t(this);
                return true;
            }
            g gVar = new g(this, interfaceFutureC10017x);
            if (f37635f.mo39990b(this, null, gVar)) {
                try {
                    interfaceFutureC10017x.mo39979a(gVar, EnumC10005l.INSTANCE);
                } catch (Throwable th2) {
                    try {
                        dVar = new d(th2);
                    } catch (Throwable unused) {
                        dVar = d.f37644b;
                    }
                    f37635f.mo39990b(this, gVar, dVar);
                }
                return true;
            }
            obj = this.f37637a;
        }
        if (obj instanceof c) {
            interfaceFutureC10017x.cancel(((c) obj).f37642a);
        }
        return false;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m39978G() {
        Object obj = this.f37637a;
        return (obj instanceof c) && ((c) obj).f37642a;
    }

    @Override // pe.InterfaceFutureC10017x
    /* JADX INFO: renamed from: a */
    public void mo39979a(Runnable runnable, Executor executor) {
        e eVar;
        C6866n.m28867m(runnable, "Runnable was null.");
        C6866n.m28867m(executor, "Executor was null.");
        if (!isDone() && (eVar = this.f37638b) != e.f37646d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f37649c = eVar;
                if (f37635f.mo39989a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f37638b;
                }
            } while (eVar != e.f37646d);
        }
        m39970u(runnable, executor);
    }

    @Override // p384qe.AbstractC10269a
    /* JADX INFO: renamed from: c */
    public final Throwable mo39980c() {
        if (!(this instanceof i)) {
            return null;
        }
        Object obj = this.f37637a;
        if (obj instanceof d) {
            return ((d) obj).f37645a;
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        c cVar;
        Object obj = this.f37637a;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (f37633d) {
            cVar = new c(z10, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = z10 ? c.f37640c : c.f37641d;
            Objects.requireNonNull(cVar);
        }
        AbstractC9988b<V> abstractC9988b = this;
        boolean z11 = false;
        while (true) {
            if (f37635f.mo39990b(abstractC9988b, obj, cVar)) {
                if (z10) {
                    abstractC9988b.mo39987y();
                }
                m39969t(abstractC9988b);
                if (obj instanceof g) {
                    InterfaceFutureC10017x<? extends V> interfaceFutureC10017x = ((g) obj).f37656b;
                    if (interfaceFutureC10017x instanceof i) {
                        abstractC9988b = (AbstractC9988b) interfaceFutureC10017x;
                        obj = abstractC9988b.f37637a;
                        if ((obj == null) | (obj instanceof g)) {
                            z11 = true;
                        }
                    } else {
                        interfaceFutureC10017x.cancel(z10);
                    }
                }
                return true;
            }
            obj = abstractC9988b.f37637a;
            if (!(obj instanceof g)) {
                return z11;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public V get(long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f37637a;
        if ((obj != null) && (!(obj instanceof g))) {
            return m39986v(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            l lVar = this.f37639c;
            if (lVar != l.f37663c) {
                l lVar2 = new l();
                while (true) {
                    lVar2.m39997a(lVar);
                    if (f37635f.mo39991c(this, lVar, lVar2)) {
                        do {
                            C9991c0.m40001a(this, nanos);
                            if (Thread.interrupted()) {
                                m39974C(lVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f37637a;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return m39986v(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m39974C(lVar2);
                        break;
                    }
                    lVar = this.f37639c;
                    if (lVar == l.f37663c) {
                    }
                }
            }
            Object obj3 = this.f37637a;
            Objects.requireNonNull(obj3);
            return m39986v(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.f37637a;
            if ((obj4 != null) && (!(obj4 instanceof g))) {
                return m39986v(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String lowerCase2 = timeUnit.toString().toLowerCase(locale);
        StringBuilder sb2 = new StringBuilder(String.valueOf(lowerCase2).length() + 28);
        sb2.append("Waited ");
        sb2.append(j10);
        sb2.append(" ");
        sb2.append(lowerCase2);
        String string3 = sb2.toString();
        if (nanos + 1000 < 0) {
            String strConcat = String.valueOf(string3).concat(" (plus ");
            long j11 = -nanos;
            long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(jConvert);
            boolean z10 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strValueOf = String.valueOf(strConcat);
                StringBuilder sb3 = new StringBuilder(strValueOf.length() + 21 + String.valueOf(lowerCase).length());
                sb3.append(strValueOf);
                sb3.append(jConvert);
                sb3.append(" ");
                sb3.append(lowerCase);
                String string4 = sb3.toString();
                if (z10) {
                    string4 = String.valueOf(string4).concat(",");
                }
                strConcat = String.valueOf(string4).concat(" ");
            }
            if (z10) {
                String strValueOf2 = String.valueOf(strConcat);
                StringBuilder sb4 = new StringBuilder(strValueOf2.length() + 33);
                sb4.append(strValueOf2);
                sb4.append(nanos2);
                sb4.append(" nanoseconds ");
                strConcat = sb4.toString();
            }
            string3 = String.valueOf(strConcat).concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(String.valueOf(string3).concat(" but future completed as timeout expired"));
        }
        StringBuilder sb5 = new StringBuilder(String.valueOf(string3).length() + 5 + String.valueOf(string).length());
        sb5.append(string3);
        sb5.append(" for ");
        sb5.append(string);
        throw new TimeoutException(sb5.toString());
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f37637a instanceof c;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.f37637a;
        return (!(obj instanceof g)) & (obj != null);
    }

    /* JADX INFO: renamed from: m */
    public final void m39981m(StringBuilder sb2) {
        try {
            Object objM39972x = m39972x(this);
            sb2.append("SUCCESS, result=[");
            m39983p(sb2, objM39972x);
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (RuntimeException e10) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e10.getClass());
            sb2.append(" thrown from get()]");
        } catch (ExecutionException e11) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e11.getCause());
            sb2.append("]");
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m39982n(StringBuilder sb2) {
        String string;
        int length = sb2.length();
        sb2.append("PENDING");
        Object obj = this.f37637a;
        if (obj instanceof g) {
            sb2.append(", setFuture=[");
            m39984q(sb2, ((g) obj).f37656b);
            sb2.append("]");
        } else {
            try {
                string = C6870r.m28893a(mo39944A());
            } catch (RuntimeException | StackOverflowError e10) {
                String strValueOf = String.valueOf(e10.getClass());
                StringBuilder sb3 = new StringBuilder(strValueOf.length() + 38);
                sb3.append("Exception thrown from implementation: ");
                sb3.append(strValueOf);
                string = sb3.toString();
            }
            if (string != null) {
                sb2.append(", info=[");
                sb2.append(string);
                sb2.append("]");
            }
        }
        if (isDone()) {
            sb2.delete(length, sb2.length());
            m39981m(sb2);
        }
    }

    /* JADX INFO: renamed from: o */
    public void mo39947o() {
    }

    /* JADX INFO: renamed from: p */
    public final void m39983p(StringBuilder sb2, Object obj) {
        if (obj == null) {
            sb2.append("null");
        } else {
            if (obj == this) {
                sb2.append("this future");
                return;
            }
            sb2.append(obj.getClass().getName());
            sb2.append("@");
            sb2.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m39984q(StringBuilder sb2, Object obj) {
        try {
            if (obj == this) {
                sb2.append("this future");
            } else {
                sb2.append(obj);
            }
        } catch (RuntimeException e10) {
            e = e10;
            sb2.append("Exception thrown from implementation: ");
            sb2.append(e.getClass());
        } catch (StackOverflowError e11) {
            e = e11;
            sb2.append("Exception thrown from implementation: ");
            sb2.append(e.getClass());
        }
    }

    /* JADX INFO: renamed from: s */
    public final e m39985s(e eVar) {
        e eVar2 = eVar;
        e eVarMo39992d = f37635f.mo39992d(this, e.f37646d);
        while (eVarMo39992d != null) {
            e eVar3 = eVarMo39992d.f37649c;
            eVarMo39992d.f37649c = eVar2;
            eVar2 = eVarMo39992d;
            eVarMo39992d = eVar3;
        }
        return eVar2;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb2.append(getClass().getSimpleName());
        } else {
            sb2.append(getClass().getName());
        }
        sb2.append('@');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            m39981m(sb2);
        } else {
            m39982n(sb2);
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v */
    public final V m39986v(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw m39968r("Task was cancelled.", ((c) obj).f37643b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f37645a);
        }
        return obj == f37636g ? (V) C9989b0.m40000b() : obj;
    }

    /* JADX INFO: renamed from: y */
    public void mo39987y() {
    }

    /* JADX INFO: renamed from: z */
    public final void m39988z(Future<?> future) {
        if ((future != null) && isCancelled()) {
            future.cancel(m39978G());
        }
    }

    /* JADX INFO: renamed from: pe.b$e */
    public static final class e {

        /* JADX INFO: renamed from: d */
        public static final e f37646d = new e();

        /* JADX INFO: renamed from: a */
        public final Runnable f37647a;

        /* JADX INFO: renamed from: b */
        public final Executor f37648b;

        /* JADX INFO: renamed from: c */
        public e f37649c;

        public e(Runnable runnable, Executor executor) {
            this.f37647a = runnable;
            this.f37648b = executor;
        }

        public e() {
            this.f37647a = null;
            this.f37648b = null;
        }
    }

    @Override // java.util.concurrent.Future
    public V get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f37637a;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return m39986v(obj2);
            }
            l lVar = this.f37639c;
            if (lVar != l.f37663c) {
                l lVar2 = new l();
                do {
                    lVar2.m39997a(lVar);
                    if (f37635f.mo39991c(this, lVar, lVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f37637a;
                            } else {
                                m39974C(lVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return m39986v(obj);
                    }
                    lVar = this.f37639c;
                } while (lVar != l.f37663c);
            }
            Object obj3 = this.f37637a;
            Objects.requireNonNull(obj3);
            return m39986v(obj3);
        }
        throw new InterruptedException();
    }
}
