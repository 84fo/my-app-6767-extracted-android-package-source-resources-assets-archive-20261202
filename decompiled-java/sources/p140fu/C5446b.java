package p140fu;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6004a;
import gu.AbstractC6007d;
import gu.AbstractC6013j;
import gu.C6011h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.C7242e;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7260h0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: fu.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\u001aS\u0010\u0007\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00022\u0006\u0010\u0005\u001a\u00028\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001aW\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00022\u0006\u0010\u0005\u001a\u00028\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0007¢\u0006\u0004\b\f\u0010\r\u001a)\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u000f"}, m29992d2 = {"R", "T", "Lkotlin/Function2;", "Leu/b;", BuildConfig.FLAVOR, "receiver", "completion", "d", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "a", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Leu/b;)Leu/b;", "c", "(Leu/b;)Leu/b;", "b", "kotlin-stdlib"}, m29993k = 5, m29994mv = {2, 2, 0}, m29996xi = 49, m29997xs = "kotlin/coroutines/intrinsics/IntrinsicsKt")
public class C5446b {

    /* JADX INFO: renamed from: fu.b$a */
    @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, m29992d2 = {"fu/b$a", "Lgu/j;", "Lzt/n;", BuildConfig.FLAVOR, "result", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", BuildConfig.FLAVOR, "t", "I", "label", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a extends AbstractC6013j {

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        public int label;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Function2 f21352u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Object f21353v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC4681b interfaceC4681b, Function2 function2, Object obj) {
            super(interfaceC4681b);
            this.f21352u = function2;
            this.f21353v = obj;
            Intrinsics.m30302d(interfaceC4681b, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // gu.AbstractC6004a
        public Object invokeSuspend(Object result) {
            int i10 = this.label;
            if (i10 == 0) {
                this.label = 1;
                C13947o.m52701b(result);
                Intrinsics.m30302d(this.f21352u, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                return ((Function2) C7260h0.m30364e(this.f21352u, 2)).invoke(this.f21353v, this);
            }
            if (i10 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.label = 2;
            C13947o.m52701b(result);
            return result;
        }
    }

    /* JADX INFO: renamed from: fu.b$b */
    @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, m29992d2 = {"fu/b$b", "Lgu/d;", "Lzt/n;", BuildConfig.FLAVOR, "result", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", BuildConfig.FLAVOR, "t", "I", "label", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b extends AbstractC6007d {

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        public int label;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Function2 f21355u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Object f21356v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC4681b interfaceC4681b, CoroutineContext coroutineContext, Function2 function2, Object obj) {
            super(interfaceC4681b, coroutineContext);
            this.f21355u = function2;
            this.f21356v = obj;
            Intrinsics.m30302d(interfaceC4681b, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // gu.AbstractC6004a
        public Object invokeSuspend(Object result) {
            int i10 = this.label;
            if (i10 == 0) {
                this.label = 1;
                C13947o.m52701b(result);
                Intrinsics.m30302d(this.f21355u, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                return ((Function2) C7260h0.m30364e(this.f21355u, 2)).invoke(this.f21356v, this);
            }
            if (i10 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.label = 2;
            C13947o.m52701b(result);
            return result;
        }
    }

    /* JADX INFO: renamed from: fu.b$c */
    @Metadata(m29991d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"fu/b$c", "Lgu/j;", "Lzt/n;", BuildConfig.FLAVOR, "result", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c extends AbstractC6013j {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC4681b<? super T> interfaceC4681b) {
            super(interfaceC4681b);
            Intrinsics.m30302d(interfaceC4681b, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // gu.AbstractC6004a
        public Object invokeSuspend(Object result) {
            C13947o.m52701b(result);
            return result;
        }
    }

    /* JADX INFO: renamed from: fu.b$d */
    @Metadata(m29991d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"fu/b$d", "Lgu/d;", "Lzt/n;", BuildConfig.FLAVOR, "result", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class d extends AbstractC6007d {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC4681b<? super T> interfaceC4681b, CoroutineContext coroutineContext) {
            super(interfaceC4681b, coroutineContext);
            Intrinsics.m30302d(interfaceC4681b, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // gu.AbstractC6004a
        public Object invokeSuspend(Object result) {
            C13947o.m52701b(result);
            return result;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* JADX INFO: renamed from: a */
    public static <R, T> InterfaceC4681b<Unit> m24839a(@NotNull Function2<? super R, ? super InterfaceC4681b<? super T>, ? extends Object> function2, R r10, @NotNull InterfaceC4681b<? super T> completion) {
        Intrinsics.checkNotNullParameter(function2, "<this>");
        Intrinsics.checkNotNullParameter(completion, "completion");
        InterfaceC4681b<?> interfaceC4681bM26373a = C6011h.m26373a(completion);
        if (function2 instanceof AbstractC6004a) {
            return ((AbstractC6004a) function2).create(r10, interfaceC4681bM26373a);
        }
        CoroutineContext context = interfaceC4681bM26373a.getContext();
        return context == C7242e.f28124a ? new a(interfaceC4681bM26373a, function2, r10) : new b(interfaceC4681bM26373a, context, function2, r10);
    }

    /* JADX INFO: renamed from: b */
    public static final <T> InterfaceC4681b<T> m24840b(InterfaceC4681b<? super T> interfaceC4681b) {
        CoroutineContext context = interfaceC4681b.getContext();
        return context == C7242e.f28124a ? new c(interfaceC4681b) : new d(interfaceC4681b, context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* JADX INFO: renamed from: c */
    public static <T> InterfaceC4681b<T> m24841c(@NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        InterfaceC4681b<T> interfaceC4681b2;
        Intrinsics.checkNotNullParameter(interfaceC4681b, "<this>");
        AbstractC6007d abstractC6007d = interfaceC4681b instanceof AbstractC6007d ? (AbstractC6007d) interfaceC4681b : null;
        return (abstractC6007d == null || (interfaceC4681b2 = (InterfaceC4681b<T>) abstractC6007d.intercepted()) == null) ? interfaceC4681b : interfaceC4681b2;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public static <R, T> Object m24842d(@NotNull Function2<? super R, ? super InterfaceC4681b<? super T>, ? extends Object> function2, R r10, @NotNull InterfaceC4681b<? super T> completion) {
        Intrinsics.checkNotNullParameter(function2, "<this>");
        Intrinsics.checkNotNullParameter(completion, "completion");
        return ((Function2) C7260h0.m30364e(function2, 2)).invoke(r10, m24840b(C6011h.m26373a(completion)));
    }
}
