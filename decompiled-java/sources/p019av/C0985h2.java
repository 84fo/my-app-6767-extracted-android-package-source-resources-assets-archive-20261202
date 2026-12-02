package p019av;

import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.sequences.Sequence;

/* JADX INFO: renamed from: av.h2 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\r\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\f\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a#\u0010\u0014\u001a\u00020\u0013*\u00020\u000f2\u0010\b\u0002\u0010\u0012\u001a\n\u0018\u00010\u0010j\u0004\u0018\u0001`\u0011¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0011\u0010\u0016\u001a\u00020\u0013*\u00020\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0011\u0010\u0018\u001a\u00020\u0013*\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0019\u001a#\u0010\u001a\u001a\u00020\u0013*\u00020\u000f2\u0010\b\u0002\u0010\u0012\u001a\n\u0018\u00010\u0010j\u0004\u0018\u0001`\u0011¢\u0006\u0004\b\u001a\u0010\u0015\"\u0015\u0010\u001d\u001a\u00020\u0001*\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\"\u0015\u0010 \u001a\u00020\u0000*\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m29992d2 = {"Lav/d2;", BuildConfig.FLAVOR, "invokeImmediately", "Lav/i2;", "handler", "Lav/i1;", "k", "(Lav/d2;ZLav/i2;)Lav/i1;", "parent", "Lav/a0;", "a", "(Lav/d2;)Lav/a0;", "handle", "g", "(Lav/d2;Lav/i1;)Lav/i1;", "Lkotlin/coroutines/CoroutineContext;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", BuildConfig.FLAVOR, "c", "(Lkotlin/coroutines/CoroutineContext;Ljava/util/concurrent/CancellationException;)V", "h", "(Lav/d2;)V", "i", "(Lkotlin/coroutines/CoroutineContext;)V", "e", "m", "(Lkotlin/coroutines/CoroutineContext;)Z", "isActive", "j", "(Lkotlin/coroutines/CoroutineContext;)Lav/d2;", "job", "kotlinx-coroutines-core"}, m29993k = 5, m29994mv = {2, 1, 0}, m29996xi = 48, m29997xs = "kotlinx/coroutines/JobKt")
public final /* synthetic */ class C0985h2 {

    /* JADX INFO: renamed from: av.h2$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public /* synthetic */ class a extends C7265k implements Function1<Throwable, Unit> {
        public a(Object obj) {
            super(1, obj, AbstractC0990i2.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m5699d(Throwable th2) {
            ((AbstractC0990i2) this.receiver).mo5593x(th2);
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
            m5699d(th2);
            return Unit.f28062a;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final InterfaceC0948a0 m5686a(@Nullable InterfaceC0965d2 interfaceC0965d2) {
        return new C0975f2(interfaceC0965d2);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC0948a0 m5687b(InterfaceC0965d2 interfaceC0965d2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC0965d2 = null;
        }
        return C0980g2.m5665a(interfaceC0965d2);
    }

    /* JADX INFO: renamed from: c */
    public static final void m5688c(@NotNull CoroutineContext coroutineContext, @Nullable CancellationException cancellationException) {
        InterfaceC0965d2 interfaceC0965d2 = (InterfaceC0965d2) coroutineContext.get(InterfaceC0965d2.INSTANCE);
        if (interfaceC0965d2 != null) {
            interfaceC0965d2.mo5615c(cancellationException);
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m5689d(CoroutineContext coroutineContext, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        C0980g2.m5667c(coroutineContext, cancellationException);
    }

    /* JADX INFO: renamed from: e */
    public static final void m5690e(@NotNull CoroutineContext coroutineContext, @Nullable CancellationException cancellationException) {
        Sequence<InterfaceC0965d2> children;
        InterfaceC0965d2 interfaceC0965d2 = (InterfaceC0965d2) coroutineContext.get(InterfaceC0965d2.INSTANCE);
        if (interfaceC0965d2 == null || (children = interfaceC0965d2.getChildren()) == null) {
            return;
        }
        Iterator<InterfaceC0965d2> it = children.iterator();
        while (it.hasNext()) {
            it.next().mo5615c(cancellationException);
        }
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m5691f(CoroutineContext coroutineContext, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        C0980g2.m5669e(coroutineContext, cancellationException);
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public static final InterfaceC0989i1 m5692g(@NotNull InterfaceC0965d2 interfaceC0965d2, @NotNull InterfaceC0989i1 interfaceC0989i1) {
        return m5697l(interfaceC0965d2, false, new C0999k1(interfaceC0989i1), 1, null);
    }

    /* JADX INFO: renamed from: h */
    public static final void m5693h(@NotNull InterfaceC0965d2 interfaceC0965d2) {
        if (!interfaceC0965d2.mo5574b()) {
            throw interfaceC0965d2.mo5618k();
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m5694i(@NotNull CoroutineContext coroutineContext) {
        InterfaceC0965d2 interfaceC0965d2 = (InterfaceC0965d2) coroutineContext.get(InterfaceC0965d2.INSTANCE);
        if (interfaceC0965d2 != null) {
            C0980g2.m5672h(interfaceC0965d2);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public static final InterfaceC0965d2 m5695j(@NotNull CoroutineContext coroutineContext) {
        InterfaceC0965d2 interfaceC0965d2 = (InterfaceC0965d2) coroutineContext.get(InterfaceC0965d2.INSTANCE);
        if (interfaceC0965d2 != null) {
            return interfaceC0965d2;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + coroutineContext).toString());
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public static final InterfaceC0989i1 m5696k(@NotNull InterfaceC0965d2 interfaceC0965d2, boolean z10, @NotNull AbstractC0990i2 abstractC0990i2) {
        return interfaceC0965d2 instanceof C0995j2 ? ((C0995j2) interfaceC0965d2).m5775r0(z10, abstractC0990i2) : interfaceC0965d2.mo5617h(abstractC0990i2.mo5592w(), z10, new a(abstractC0990i2));
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ InterfaceC0989i1 m5697l(InterfaceC0965d2 interfaceC0965d2, boolean z10, AbstractC0990i2 abstractC0990i2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return C0980g2.m5675k(interfaceC0965d2, z10, abstractC0990i2);
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m5698m(@NotNull CoroutineContext coroutineContext) {
        InterfaceC0965d2 interfaceC0965d2 = (InterfaceC0965d2) coroutineContext.get(InterfaceC0965d2.INSTANCE);
        if (interfaceC0965d2 != null) {
            return interfaceC0965d2.mo5574b();
        }
        return true;
    }
}
