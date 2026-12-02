package p468u3;

import com.github.luben.zstd.BuildConfig;
import cv.C3470j;
import cv.C3471k;
import cv.C3478r;
import cv.InterfaceC3467g;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u3.b0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002Be\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\t\u0012\"\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R0\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m29992d2 = {"Lu3/b0;", "T", BuildConfig.FLAVOR, "Lav/p0;", "scope", "Lkotlin/Function1;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "onComplete", "Lkotlin/Function2;", "onUndeliveredElement", "Leu/b;", "consumeMessage", "<init>", "(Lav/p0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "msg", "e", "(Ljava/lang/Object;)V", "a", "Lav/p0;", "b", "Lkotlin/jvm/functions/Function2;", "Lcv/g;", "c", "Lcv/g;", "messageQueue", "Lu3/b;", "d", "Lu3/b;", "remainingMessages", "datastore-core_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C11597b0<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 scope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function2<T, InterfaceC4681b<? super Unit>, Object> consumeMessage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3467g<T> messageQueue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C11596b remainingMessages;

    /* JADX INFO: renamed from: u3.b0$a */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"T", BuildConfig.FLAVOR, "ex", BuildConfig.FLAVOR, "a", "(Ljava/lang/Throwable;)V"}, m29993k = 3, m29994mv = {1, 8, 0})
    public static final class a extends AbstractC7267m implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<Throwable, Unit> f42417i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C11597b0<T> f42418j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Function2<T, Throwable, Unit> f42419k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super Throwable, Unit> function1, C11597b0<T> c11597b0, Function2<? super T, ? super Throwable, Unit> function2) {
            super(1);
            this.f42417i = function1;
            this.f42418j = c11597b0;
            this.f42419k = function2;
        }

        /* JADX INFO: renamed from: a */
        public final void m45018a(@Nullable Throwable th2) {
            Unit unit;
            this.f42417i.invoke(th2);
            this.f42418j.messageQueue.mo18375G(th2);
            do {
                Object objM18506f = C3471k.m18506f(this.f42418j.messageQueue.mo18373F());
                if (objM18506f != null) {
                    this.f42419k.invoke((T) objM18506f, th2);
                    unit = Unit.f28062a;
                } else {
                    unit = null;
                }
            } while (unit != null);
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
            m45018a(th2);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: u3.b0$b */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"T", "Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {1, 8, 0})
    @InterfaceC6009f(m26365c = "androidx.datastore.core.SimpleActor$offer$2", m26366f = "SimpleActor.kt", m26367l = {121, 121}, m26368m = "invokeSuspend")
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f42420t;

        /* JADX INFO: renamed from: u */
        public int f42421u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C11597b0<T> f42422v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C11597b0<T> c11597b0, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f42422v = c11597b0;
        }

        @Override // gu.AbstractC6004a
        @NotNull
        public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
            return new b(this.f42422v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull InterfaceC1021p0 interfaceC1021p0, @Nullable InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0051 A[PHI: r1 r6
          0x0051: PHI (r1v1 kotlin.jvm.functions.Function2) = (r1v2 kotlin.jvm.functions.Function2), (r1v4 kotlin.jvm.functions.Function2) binds: [B:13:0x004e, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]
          0x0051: PHI (r6v5 java.lang.Object) = (r6v12 java.lang.Object), (r6v0 java.lang.Object) binds: [B:13:0x004e, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
        
            if (r1.invoke(r6, r5) == r0) goto L17;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005a -> B:18:0x005d). Please report as a decompilation issue!!! */
        @Override // gu.AbstractC6004a
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            Function2 function2;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42421u;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                if (this.f42422v.remainingMessages.m45010b() <= 0) {
                    throw new IllegalStateException("Check failed.");
                }
                C1025q0.m5918h(this.f42422v.scope);
                function2 = this.f42422v.consumeMessage;
                InterfaceC3467g interfaceC3467g = this.f42422v.messageQueue;
                this.f42420t = function2;
                this.f42421u = 1;
                obj = interfaceC3467g.mo18445x(this);
                if (obj != objM24843e) {
                    this.f42420t = null;
                    this.f42421u = 2;
                }
                return objM24843e;
            }
            if (i10 == 1) {
                function2 = (Function2) this.f42420t;
                C13947o.m52701b(obj);
                this.f42420t = null;
                this.f42421u = 2;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            if (this.f42422v.remainingMessages.m45009a() == 0) {
                return Unit.f28062a;
            }
            C1025q0.m5918h(this.f42422v.scope);
            function2 = this.f42422v.consumeMessage;
            InterfaceC3467g interfaceC3467g2 = this.f42422v.messageQueue;
            this.f42420t = function2;
            this.f42421u = 1;
            obj = interfaceC3467g2.mo18445x(this);
            if (obj != objM24843e) {
                this.f42420t = null;
                this.f42421u = 2;
            }
            return objM24843e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C11597b0(@NotNull InterfaceC1021p0 scope, @NotNull Function1<? super Throwable, Unit> onComplete, @NotNull Function2<? super T, ? super Throwable, Unit> onUndeliveredElement, @NotNull Function2<? super T, ? super InterfaceC4681b<? super Unit>, ? extends Object> consumeMessage) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        Intrinsics.checkNotNullParameter(onUndeliveredElement, "onUndeliveredElement");
        Intrinsics.checkNotNullParameter(consumeMessage, "consumeMessage");
        this.scope = scope;
        this.consumeMessage = consumeMessage;
        this.messageQueue = C3470j.m18500b(Integer.MAX_VALUE, null, null, 6, null);
        this.remainingMessages = new C11596b(0);
        InterfaceC0965d2 interfaceC0965d2 = (InterfaceC0965d2) scope.getCoroutineContext().get(InterfaceC0965d2.INSTANCE);
        if (interfaceC0965d2 != null) {
            interfaceC0965d2.mo5619o(new a(onComplete, this, onUndeliveredElement));
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m45017e(T msg) throws Throwable {
        Object objMo18441v = this.messageQueue.mo18441v(msg);
        if (objMo18441v instanceof C3471k.Closed) {
            Throwable thM18505e = C3471k.m18505e(objMo18441v);
            if (thM18505e != null) {
                throw thM18505e;
            }
            throw new C3478r("Channel was closed normally");
        }
        if (!C3471k.m18509i(objMo18441v)) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.remainingMessages.m45011c() == 0) {
            C0997k.m5804d(this.scope, null, null, new b(this, null), 3, null);
        }
    }
}
