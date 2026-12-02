package eu;

import com.github.luben.zstd.BuildConfig;
import gu.InterfaceC6008e;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p140fu.EnumC5445a;
import p579y1.C13017b;
import p634zt.C13946n;
import p638kotlin.Metadata;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: eu.e */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 \u001d*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003:\u0001\u000fB!\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0017\b\u0011\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u001d\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m29992d2 = {"Leu/e;", "T", "Leu/b;", "Lgu/e;", "delegate", BuildConfig.FLAVOR, "initialResult", "<init>", "(Leu/b;Ljava/lang/Object;)V", "(Leu/b;)V", "Lzt/n;", "result", BuildConfig.FLAVOR, "resumeWith", "(Ljava/lang/Object;)V", "a", "()Ljava/lang/Object;", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "Leu/b;", "Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "context", "getCallerFrame", "()Lgu/e;", "callerFrame", "b", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4684e<T> implements InterfaceC4681b<T>, InterfaceC6008e {

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final a f18881b = new a(null);

    /* JADX INFO: renamed from: c */
    public static final AtomicReferenceFieldUpdater<C4684e<?>, Object> f18882c = AtomicReferenceFieldUpdater.newUpdater(C4684e.class, Object.class, "result");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4681b<T> delegate;

    @Nullable
    private volatile Object result;

    /* JADX INFO: renamed from: eu.e$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Leu/e$a;", BuildConfig.FLAVOR, "<init>", "()V", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4684e(@NotNull InterfaceC4681b<? super T> delegate, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
        this.result = obj;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object m22249a() throws Throwable {
        Object obj = this.result;
        EnumC5445a enumC5445a = EnumC5445a.UNDECIDED;
        if (obj == enumC5445a) {
            if (C13017b.m49676a(f18882c, this, enumC5445a, C5447c.m24843e())) {
                return C5447c.m24843e();
            }
            obj = this.result;
        }
        if (obj == EnumC5445a.RESUMED) {
            return C5447c.m24843e();
        }
        if (obj instanceof C13946n.Failure) {
            throw ((C13946n.Failure) obj).exception;
        }
        return obj;
    }

    @Override // gu.InterfaceC6008e
    @Nullable
    public InterfaceC6008e getCallerFrame() {
        InterfaceC4681b<T> interfaceC4681b = this.delegate;
        if (interfaceC4681b instanceof InterfaceC6008e) {
            return (InterfaceC6008e) interfaceC4681b;
        }
        return null;
    }

    @Override // eu.InterfaceC4681b
    @NotNull
    public CoroutineContext getContext() {
        return this.delegate.getContext();
    }

    @Override // eu.InterfaceC4681b
    public void resumeWith(@NotNull Object result) {
        while (true) {
            Object obj = this.result;
            EnumC5445a enumC5445a = EnumC5445a.UNDECIDED;
            if (obj == enumC5445a) {
                if (C13017b.m49676a(f18882c, this, enumC5445a, result)) {
                    return;
                }
            } else {
                if (obj != C5447c.m24843e()) {
                    throw new IllegalStateException("Already resumed");
                }
                if (C13017b.m49676a(f18882c, this, C5447c.m24843e(), EnumC5445a.RESUMED)) {
                    this.delegate.resumeWith(result);
                    return;
                }
            }
        }
    }

    @NotNull
    public String toString() {
        return "SafeContinuation for " + this.delegate;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C4684e(@NotNull InterfaceC4681b<? super T> delegate) {
        this(delegate, EnumC5445a.UNDECIDED);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
    }
}
