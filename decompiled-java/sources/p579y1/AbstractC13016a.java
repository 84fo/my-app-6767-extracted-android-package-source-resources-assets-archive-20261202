package p579y1;

import androidx.annotation.NonNull;
import java.util.Locale;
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
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: y1.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13016a<V> implements InterfaceFutureC10017x<V> {

    /* JADX INFO: renamed from: d */
    public static final boolean f47686d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e */
    public static final Logger f47687e = Logger.getLogger(AbstractC13016a.class.getName());

    /* JADX INFO: renamed from: f */
    public static final b f47688f;

    /* JADX INFO: renamed from: g */
    public static final Object f47689g;

    /* JADX INFO: renamed from: a */
    public volatile Object f47690a;

    /* JADX INFO: renamed from: b */
    public volatile e f47691b;

    /* JADX INFO: renamed from: c */
    public volatile i f47692c;

    /* JADX INFO: renamed from: y1.a$b */
    public static abstract class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public abstract boolean mo49669a(AbstractC13016a<?> abstractC13016a, e eVar, e eVar2);

        /* JADX INFO: renamed from: b */
        public abstract boolean mo49670b(AbstractC13016a<?> abstractC13016a, Object obj, Object obj2);

        /* JADX INFO: renamed from: c */
        public abstract boolean mo49671c(AbstractC13016a<?> abstractC13016a, i iVar, i iVar2);

        /* JADX INFO: renamed from: d */
        public abstract void mo49672d(i iVar, i iVar2);

        /* JADX INFO: renamed from: e */
        public abstract void mo49673e(i iVar, Thread thread);
    }

    /* JADX INFO: renamed from: y1.a$c */
    public static final class c {

        /* JADX INFO: renamed from: c */
        public static final c f47693c;

        /* JADX INFO: renamed from: d */
        public static final c f47694d;

        /* JADX INFO: renamed from: a */
        public final boolean f47695a;

        /* JADX INFO: renamed from: b */
        public final Throwable f47696b;

        static {
            if (AbstractC13016a.f47686d) {
                f47694d = null;
                f47693c = null;
            } else {
                f47694d = new c(false, null);
                f47693c = new c(true, null);
            }
        }

        public c(boolean z10, Throwable th2) {
            this.f47695a = z10;
            this.f47696b = th2;
        }
    }

    /* JADX INFO: renamed from: y1.a$d */
    public static final class d {

        /* JADX INFO: renamed from: b */
        public static final d f47697b = new d(new a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a */
        public final Throwable f47698a;

        /* JADX INFO: renamed from: y1.a$d$a */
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
            this.f47698a = (Throwable) AbstractC13016a.m49654h(th2);
        }
    }

    /* JADX INFO: renamed from: y1.a$e */
    public static final class e {

        /* JADX INFO: renamed from: d */
        public static final e f47699d = new e(null, null);

        /* JADX INFO: renamed from: a */
        public final Runnable f47700a;

        /* JADX INFO: renamed from: b */
        public final Executor f47701b;

        /* JADX INFO: renamed from: c */
        public e f47702c;

        public e(Runnable runnable, Executor executor) {
            this.f47700a = runnable;
            this.f47701b = executor;
        }
    }

    /* JADX INFO: renamed from: y1.a$f */
    public static final class f extends b {

        /* JADX INFO: renamed from: a */
        public final AtomicReferenceFieldUpdater<i, Thread> f47703a;

        /* JADX INFO: renamed from: b */
        public final AtomicReferenceFieldUpdater<i, i> f47704b;

        /* JADX INFO: renamed from: c */
        public final AtomicReferenceFieldUpdater<AbstractC13016a, i> f47705c;

        /* JADX INFO: renamed from: d */
        public final AtomicReferenceFieldUpdater<AbstractC13016a, e> f47706d;

        /* JADX INFO: renamed from: e */
        public final AtomicReferenceFieldUpdater<AbstractC13016a, Object> f47707e;

        public f(AtomicReferenceFieldUpdater<i, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<i, i> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<AbstractC13016a, i> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<AbstractC13016a, e> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<AbstractC13016a, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f47703a = atomicReferenceFieldUpdater;
            this.f47704b = atomicReferenceFieldUpdater2;
            this.f47705c = atomicReferenceFieldUpdater3;
            this.f47706d = atomicReferenceFieldUpdater4;
            this.f47707e = atomicReferenceFieldUpdater5;
        }

        @Override // p579y1.AbstractC13016a.b
        /* JADX INFO: renamed from: a */
        public boolean mo49669a(AbstractC13016a<?> abstractC13016a, e eVar, e eVar2) {
            return C13017b.m49676a(this.f47706d, abstractC13016a, eVar, eVar2);
        }

        @Override // p579y1.AbstractC13016a.b
        /* JADX INFO: renamed from: b */
        public boolean mo49670b(AbstractC13016a<?> abstractC13016a, Object obj, Object obj2) {
            return C13017b.m49676a(this.f47707e, abstractC13016a, obj, obj2);
        }

        @Override // p579y1.AbstractC13016a.b
        /* JADX INFO: renamed from: c */
        public boolean mo49671c(AbstractC13016a<?> abstractC13016a, i iVar, i iVar2) {
            return C13017b.m49676a(this.f47705c, abstractC13016a, iVar, iVar2);
        }

        @Override // p579y1.AbstractC13016a.b
        /* JADX INFO: renamed from: d */
        public void mo49672d(i iVar, i iVar2) {
            this.f47704b.lazySet(iVar, iVar2);
        }

        @Override // p579y1.AbstractC13016a.b
        /* JADX INFO: renamed from: e */
        public void mo49673e(i iVar, Thread thread) {
            this.f47703a.lazySet(iVar, thread);
        }
    }

    /* JADX INFO: renamed from: y1.a$g */
    public static final class g<V> implements Runnable {

        /* JADX INFO: renamed from: a */
        public final AbstractC13016a<V> f47708a;

        /* JADX INFO: renamed from: b */
        public final InterfaceFutureC10017x<? extends V> f47709b;
    }

    /* JADX INFO: renamed from: y1.a$h */
    public static final class h extends b {
        public h() {
            super();
        }

        @Override // p579y1.AbstractC13016a.b
        /* JADX INFO: renamed from: a */
        public boolean mo49669a(AbstractC13016a<?> abstractC13016a, e eVar, e eVar2) {
            synchronized (abstractC13016a) {
                try {
                    if (abstractC13016a.f47691b != eVar) {
                        return false;
                    }
                    abstractC13016a.f47691b = eVar2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p579y1.AbstractC13016a.b
        /* JADX INFO: renamed from: b */
        public boolean mo49670b(AbstractC13016a<?> abstractC13016a, Object obj, Object obj2) {
            synchronized (abstractC13016a) {
                try {
                    if (abstractC13016a.f47690a != obj) {
                        return false;
                    }
                    abstractC13016a.f47690a = obj2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p579y1.AbstractC13016a.b
        /* JADX INFO: renamed from: c */
        public boolean mo49671c(AbstractC13016a<?> abstractC13016a, i iVar, i iVar2) {
            synchronized (abstractC13016a) {
                try {
                    if (abstractC13016a.f47692c != iVar) {
                        return false;
                    }
                    abstractC13016a.f47692c = iVar2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p579y1.AbstractC13016a.b
        /* JADX INFO: renamed from: d */
        public void mo49672d(i iVar, i iVar2) {
            iVar.f47712b = iVar2;
        }

        @Override // p579y1.AbstractC13016a.b
        /* JADX INFO: renamed from: e */
        public void mo49673e(i iVar, Thread thread) {
            iVar.f47711a = thread;
        }
    }

    /* JADX INFO: renamed from: y1.a$i */
    public static final class i {

        /* JADX INFO: renamed from: c */
        public static final i f47710c = new i(false);

        /* JADX INFO: renamed from: a */
        public volatile Thread f47711a;

        /* JADX INFO: renamed from: b */
        public volatile i f47712b;

        public i(boolean z10) {
        }

        /* JADX INFO: renamed from: a */
        public void m49674a(i iVar) {
            AbstractC13016a.f47688f.mo49672d(this, iVar);
        }

        /* JADX INFO: renamed from: b */
        public void m49675b() {
            Thread thread = this.f47711a;
            if (thread != null) {
                this.f47711a = null;
                LockSupport.unpark(thread);
            }
        }

        public i() {
            AbstractC13016a.f47688f.mo49673e(this, Thread.currentThread());
        }
    }

    static {
        b hVar;
        try {
            hVar = new f(AtomicReferenceFieldUpdater.newUpdater(i.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(i.class, i.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC13016a.class, i.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractC13016a.class, e.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC13016a.class, Object.class, "a"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            hVar = new h();
        }
        f47688f = hVar;
        if (th != null) {
            f47687e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f47689g = new Object();
    }

    /* JADX INFO: renamed from: c */
    private void m49652c(StringBuilder sb2) {
        try {
            Object objM49659r = m49659r(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(m49668z(objM49659r));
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

    /* JADX INFO: renamed from: e */
    private static CancellationException m49653e(String str, Throwable th2) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th2);
        return cancellationException;
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public static <T> T m49654h(T t8) {
        t8.getClass();
        return t8;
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
    /* JADX INFO: renamed from: m */
    public static void m49655m(AbstractC13016a<?> abstractC13016a) {
        e eVar = null;
        while (true) {
            abstractC13016a.m49660v();
            abstractC13016a.mo40100d();
            e eVarM49662k = abstractC13016a.m49662k(eVar);
            while (eVarM49662k != null) {
                eVar = eVarM49662k.f47702c;
                Runnable runnable = eVarM49662k.f47700a;
                if (runnable instanceof g) {
                    g gVar = (g) runnable;
                    abstractC13016a = gVar.f47708a;
                    if (abstractC13016a.f47690a == gVar) {
                        if (f47688f.mo49670b(abstractC13016a, gVar, m49658q(gVar.f47709b))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    m49656o(runnable, eVarM49662k.f47701b);
                }
                eVarM49662k = eVar;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: o */
    private static void m49656o(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f47687e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    private V m49657p(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw m49653e("Task was cancelled.", ((c) obj).f47696b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f47698a);
        }
        if (obj == f47689g) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: q */
    public static Object m49658q(InterfaceFutureC10017x<?> interfaceFutureC10017x) {
        if (interfaceFutureC10017x instanceof AbstractC13016a) {
            Object obj = ((AbstractC13016a) interfaceFutureC10017x).f47690a;
            if (!(obj instanceof c)) {
                return obj;
            }
            c cVar = (c) obj;
            if (cVar.f47695a) {
                return cVar.f47696b != null ? new c(false, cVar.f47696b) : c.f47694d;
            }
            return obj;
        }
        boolean zIsCancelled = interfaceFutureC10017x.isCancelled();
        if ((!f47686d) && zIsCancelled) {
            return c.f47694d;
        }
        try {
            Object objM49659r = m49659r(interfaceFutureC10017x);
            return objM49659r == null ? f47689g : objM49659r;
        } catch (CancellationException e10) {
            if (zIsCancelled) {
                return new c(false, e10);
            }
            return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + interfaceFutureC10017x, e10));
        } catch (ExecutionException e11) {
            return new d(e11.getCause());
        } catch (Throwable th2) {
            return new d(th2);
        }
    }

    /* JADX INFO: renamed from: r */
    public static <V> V m49659r(Future<V> future) {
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

    /* JADX INFO: renamed from: v */
    private void m49660v() {
        i iVar;
        do {
            iVar = this.f47692c;
        } while (!f47688f.mo49671c(this, iVar, i.f47710c));
        while (iVar != null) {
            iVar.m49675b();
            iVar = iVar.f47712b;
        }
    }

    /* JADX INFO: renamed from: A */
    public final boolean m49661A() {
        Object obj = this.f47690a;
        return (obj instanceof c) && ((c) obj).f47695a;
    }

    @Override // pe.InterfaceFutureC10017x
    /* JADX INFO: renamed from: a */
    public final void mo39979a(Runnable runnable, Executor executor) {
        m49654h(runnable);
        m49654h(executor);
        e eVar = this.f47691b;
        if (eVar != e.f47699d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f47702c = eVar;
                if (f47688f.mo49669a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f47691b;
                }
            } while (eVar != e.f47699d);
        }
        m49656o(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        c cVar;
        Object obj = this.f47690a;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (f47686d) {
            cVar = new c(z10, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = z10 ? c.f47693c : c.f47694d;
        }
        AbstractC13016a<V> abstractC13016a = this;
        boolean z11 = false;
        while (true) {
            if (f47688f.mo49670b(abstractC13016a, obj, cVar)) {
                if (z10) {
                    abstractC13016a.m49663s();
                }
                m49655m(abstractC13016a);
                if (obj instanceof g) {
                    InterfaceFutureC10017x<? extends V> interfaceFutureC10017x = ((g) obj).f47709b;
                    if (interfaceFutureC10017x instanceof AbstractC13016a) {
                        abstractC13016a = (AbstractC13016a) interfaceFutureC10017x;
                        obj = abstractC13016a.f47690a;
                        if ((obj == null) | (obj instanceof g)) {
                            z11 = true;
                        }
                    } else {
                        interfaceFutureC10017x.cancel(z10);
                    }
                }
                return true;
            }
            obj = abstractC13016a.f47690a;
            if (!(obj instanceof g)) {
                return z11;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void mo40100d() {
    }

    @Override // java.util.concurrent.Future
    public final V get(long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f47690a;
        if ((obj != null) && (!(obj instanceof g))) {
            return m49657p(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            i iVar = this.f47692c;
            if (iVar != i.f47710c) {
                i iVar2 = new i();
                while (true) {
                    iVar2.m49674a(iVar);
                    if (f47688f.mo49671c(this, iVar, iVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m49665w(iVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f47690a;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return m49657p(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m49665w(iVar2);
                        break;
                    }
                    iVar = this.f47692c;
                    if (iVar == i.f47710c) {
                    }
                }
            }
            return m49657p(this.f47690a);
        }
        while (nanos > 0) {
            Object obj3 = this.f47690a;
            if ((obj3 != null) && (!(obj3 instanceof g))) {
                return m49657p(obj3);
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
        String str = "Waited " + j10 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j11 = -nanos;
            long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(jConvert);
            boolean z10 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z10) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z10) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f47690a instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f47690a;
        return (!(obj instanceof g)) & (obj != null);
    }

    /* JADX INFO: renamed from: k */
    public final e m49662k(e eVar) {
        e eVar2;
        do {
            eVar2 = this.f47691b;
        } while (!f47688f.mo49669a(this, eVar2, e.f47699d));
        e eVar3 = eVar;
        e eVar4 = eVar2;
        while (eVar4 != null) {
            e eVar5 = eVar4.f47702c;
            eVar4.f47702c = eVar3;
            eVar3 = eVar4;
            eVar4 = eVar5;
        }
        return eVar3;
    }

    /* JADX INFO: renamed from: s */
    public void m49663s() {
    }

    public String toString() {
        String strMo49664u;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            m49652c(sb2);
        } else {
            try {
                strMo49664u = mo49664u();
            } catch (RuntimeException e10) {
                strMo49664u = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strMo49664u != null && !strMo49664u.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(strMo49664u);
                sb2.append("]");
            } else if (isDone()) {
                m49652c(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u */
    public String mo49664u() {
        Object obj = this.f47690a;
        if (obj instanceof g) {
            return "setFuture=[" + m49668z(((g) obj).f47709b) + "]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* JADX INFO: renamed from: w */
    public final void m49665w(i iVar) {
        iVar.f47711a = null;
        while (true) {
            i iVar2 = this.f47692c;
            if (iVar2 == i.f47710c) {
                return;
            }
            i iVar3 = null;
            while (iVar2 != null) {
                i iVar4 = iVar2.f47712b;
                if (iVar2.f47711a != null) {
                    iVar3 = iVar2;
                } else if (iVar3 != null) {
                    iVar3.f47712b = iVar4;
                    if (iVar3.f47711a == null) {
                    }
                } else if (!f47688f.mo49671c(this, iVar2, iVar4)) {
                }
                iVar2 = iVar4;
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
    /* JADX INFO: renamed from: x */
    public boolean mo49666x(V v8) {
        if (v8 == null) {
            v8 = (V) f47689g;
        }
        if (!f47688f.mo49670b(this, null, v8)) {
            return false;
        }
        m49655m(this);
        return true;
    }

    /* JADX INFO: renamed from: y */
    public boolean mo49667y(Throwable th2) {
        if (!f47688f.mo49670b(this, null, new d((Throwable) m49654h(th2)))) {
            return false;
        }
        m49655m(this);
        return true;
    }

    /* JADX INFO: renamed from: z */
    public final String m49668z(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    @Override // java.util.concurrent.Future
    public final V get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f47690a;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return m49657p(obj2);
            }
            i iVar = this.f47692c;
            if (iVar != i.f47710c) {
                i iVar2 = new i();
                do {
                    iVar2.m49674a(iVar);
                    if (f47688f.mo49671c(this, iVar, iVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f47690a;
                            } else {
                                m49665w(iVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return m49657p(obj);
                    }
                    iVar = this.f47692c;
                } while (iVar != i.f47710c);
            }
            return m49657p(this.f47690a);
        }
        throw new InterruptedException();
    }
}
