package p605yu;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.C6011h;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p400qu.InterfaceC10549a;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.C7242e;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: yu.g */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00020\u00050\u0004B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0011\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\fJ\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\u00060\u001bj\u0002`\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R*\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, m29992d2 = {"Lyu/g;", "T", "Lyu/h;", BuildConfig.FLAVOR, "Leu/b;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "hasNext", "()Z", "next", "()Ljava/lang/Object;", "value", "a", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "iterator", "e", "(Ljava/util/Iterator;Leu/b;)Ljava/lang/Object;", "Lzt/n;", "result", "resumeWith", "(Ljava/lang/Object;)V", "h", BuildConfig.FLAVOR, "g", "()Ljava/lang/Throwable;", BuildConfig.FLAVOR, "Lkotlin/sequences/State;", "I", "state", "b", "Ljava/lang/Object;", "nextValue", "c", "Ljava/util/Iterator;", "nextIterator", "d", "Leu/b;", "getNextStep", "()Leu/b;", "k", "(Leu/b;)V", "nextStep", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "context", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13413g<T> extends AbstractC13414h<T> implements Iterator<T>, InterfaceC4681b<Unit>, InterfaceC10549a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int state;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public T nextValue;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Iterator<? extends T> nextIterator;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public InterfaceC4681b<? super Unit> nextStep;

    @Override // p605yu.AbstractC13414h
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo51100a(T t8, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        this.nextValue = t8;
        this.state = 3;
        this.nextStep = interfaceC4681b;
        Object objM24843e = C5447c.m24843e();
        if (objM24843e == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM24843e == C5447c.m24843e() ? objM24843e : Unit.f28062a;
    }

    @Override // p605yu.AbstractC13414h
    @Nullable
    /* JADX INFO: renamed from: e */
    public Object mo51101e(@NotNull Iterator<? extends T> it, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        if (!it.hasNext()) {
            return Unit.f28062a;
        }
        this.nextIterator = it;
        this.state = 2;
        this.nextStep = interfaceC4681b;
        Object objM24843e = C5447c.m24843e();
        if (objM24843e == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM24843e == C5447c.m24843e() ? objM24843e : Unit.f28062a;
    }

    /* JADX INFO: renamed from: g */
    public final Throwable m51102g() {
        int i10 = this.state;
        if (i10 == 4) {
            return new NoSuchElementException();
        }
        if (i10 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.state);
    }

    @Override // eu.InterfaceC4681b
    @NotNull
    public CoroutineContext getContext() {
        return C7242e.f28124a;
    }

    /* JADX INFO: renamed from: h */
    public final T m51103h() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i10 = this.state;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2 || i10 == 3) {
                        return true;
                    }
                    if (i10 == 4) {
                        return false;
                    }
                    throw m51102g();
                }
                Iterator<? extends T> it = this.nextIterator;
                Intrinsics.checkNotNull(it);
                if (it.hasNext()) {
                    this.state = 2;
                    return true;
                }
                this.nextIterator = null;
            }
            this.state = 5;
            InterfaceC4681b<? super Unit> interfaceC4681b = this.nextStep;
            Intrinsics.checkNotNull(interfaceC4681b);
            this.nextStep = null;
            interfaceC4681b.resumeWith(C13946n.m52691b(Unit.f28062a));
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m51104k(@Nullable InterfaceC4681b<? super Unit> interfaceC4681b) {
        this.nextStep = interfaceC4681b;
    }

    @Override // java.util.Iterator
    public T next() throws Throwable {
        int i10 = this.state;
        if (i10 == 0 || i10 == 1) {
            return m51103h();
        }
        if (i10 == 2) {
            this.state = 1;
            Iterator<? extends T> it = this.nextIterator;
            Intrinsics.checkNotNull(it);
            return it.next();
        }
        if (i10 != 3) {
            throw m51102g();
        }
        this.state = 0;
        T t8 = this.nextValue;
        this.nextValue = null;
        return t8;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // eu.InterfaceC4681b
    public void resumeWith(@NotNull Object result) {
        C13947o.m52701b(result);
        this.state = 4;
    }
}
