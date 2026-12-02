package kotlin;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p157gv.C6040l0;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: ev.c0 */
/* JADX INFO: loaded from: classes2.dex */
@p638kotlin.Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R0\u0010\u0016\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m29992d2 = {"Lev/c0;", "T", "Ldv/i;", "downstream", "Lkotlin/coroutines/CoroutineContext;", "emitContext", "<init>", "(Ldv/i;Lkotlin/coroutines/CoroutineContext;)V", "value", BuildConfig.FLAVOR, "emit", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "a", "Lkotlin/coroutines/CoroutineContext;", BuildConfig.FLAVOR, "b", "Ljava/lang/Object;", "countOrElement", "Lkotlin/Function2;", "Leu/b;", "c", "Lkotlin/jvm/functions/Function2;", "emitRef", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C4690c0<T> implements InterfaceC3922i<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext emitContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Object countOrElement;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function2<T, InterfaceC4681b<? super p638kotlin.Unit>, Object> emitRef;

    /* JADX INFO: renamed from: ev.c0$a */
    @p638kotlin.Metadata(m29991d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR, "T", "it"}, m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.internal.UndispatchedContextCollector$emitRef$1", m26366f = "ChannelFlow.kt", m26367l = {208}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<T, InterfaceC4681b<? super p638kotlin.Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f18895t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f18896u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ InterfaceC3922i<T> f18897v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC3922i<? super T> interfaceC3922i, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f18897v = interfaceC3922i;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<p638kotlin.Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            a aVar = new a(this.f18897v, interfaceC4681b);
            aVar.f18896u = obj;
            return aVar;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type eu.b to ev.c0$a for r3v1 'this'  eu.b
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // gu.AbstractC6004a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            /*
                r3 = this;
                java.lang.Object r0 = p140fu.C5447c.m24843e()
                int r1 = r3.f18895t
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                p634zt.C13947o.m52701b(r4)
                goto L27
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r0)
                throw r4
            L17:
                p634zt.C13947o.m52701b(r4)
                java.lang.Object r4 = r3.f18896u
                dv.i<T> r1 = r3.f18897v
                r3.f18895t = r2
                java.lang.Object r4 = r1.emit(r4, r3)
                if (r4 != r0) goto L27
                return r0
            L27:
                kotlin.Unit r4 = p638kotlin.Unit.f28062a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C4690c0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(T t8, InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
            return ((a) create(t8, interfaceC4681b)).invokeSuspend(p638kotlin.Unit.f28062a);
        }
    }

    public C4690c0(@NotNull InterfaceC3922i<? super T> interfaceC3922i, @NotNull CoroutineContext coroutineContext) {
        this.emitContext = coroutineContext;
        this.countOrElement = C6040l0.m26456g(coroutineContext);
        this.emitRef = new a(interfaceC3922i, null);
    }

    @Override // p087dv.InterfaceC3922i
    @Nullable
    public Object emit(T t8, @NotNull InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
        Object objM22266c = C4693f.m22266c(this.emitContext, t8, this.countOrElement, this.emitRef, interfaceC4681b);
        return objM22266c == C5447c.m24843e() ? objM22266c : p638kotlin.Unit.f28062a;
    }
}
