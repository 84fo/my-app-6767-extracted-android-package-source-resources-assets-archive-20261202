package p277ln;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C1025q0;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p369pu.InterfaceC10126o;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ln.d */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00042\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00060\u0005B;\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0004\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u000e\u001a\u00020\r2\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJq\u0010\u001a\u001a\u00028\u0005\"\u0004\b\u0003\u0010\u0010\"\u0004\b\u0004\u0010\u0011\"\u0004\b\u0005\u0010\u00122\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u00132\u0006\u0010\u0015\u001a\u00028\u00032\u0006\u0010\u0017\u001a\u00020\u00162$\u0010\u0019\u001a \u0012\u0004\u0012\u00028\u0004\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00060\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ>\u0010!\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\"\u0010 \u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001cH\u0016ø\u0001\u0000¢\u0006\u0004\b!\u0010\"R&\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R&\u0010\t\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010%R,\u0010(\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00060\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006)"}, m29992d2 = {"Lln/d;", "P", "S", "O", "Lln/a;", "Lln/h;", "Lln/r;", "baseRenderContext", "Lln/t$b;", "interceptor", "<init>", "(Lln/a;Lln/t$b;)V", "value", BuildConfig.FLAVOR, "f", "(Lln/r;)V", "ChildPropsT", "ChildOutputT", "ChildRenderingT", "Lln/q;", "child", "props", BuildConfig.FLAVOR, "key", "Lkotlin/Function1;", "handler", "c", "(Lln/q;Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lav/p0;", "Leu/b;", BuildConfig.FLAVOR, "sideEffect", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "a", "Lln/a;", "Lln/t$b;", "d", "()Lln/h;", "actionSink", "wf1-workflow-runtime"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C7622d<P, S, O> implements InterfaceC7616a<P, S, O>, InterfaceC7626h<AbstractC7636r<? super P, S, ? extends O>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7616a<P, S, O> baseRenderContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7638t.b<P, S, O> interceptor;

    /* JADX INFO: Add missing generic type declarations: [ChildOutputT, ChildRenderingT, ChildPropsT] */
    /* JADX INFO: renamed from: ln.d$a */
    @Metadata(m29991d1 = {"\u0000\u001e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u000e\u001a\u00028\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002\"\u0004\b\u0003\u0010\u0003\"\u0004\b\u0004\u0010\u0004\"\u0004\b\u0005\u0010\u00052\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00062\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\t2$\u0010\r\u001a \u0012\u0004\u0012\u00028\u0001\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\f0\u000bH\n¢\u0006\u0004\b\u000e\u0010\u000f"}, m29992d2 = {"ChildPropsT", "ChildOutputT", "ChildRenderingT", "P", "S", "O", "Lln/q;", "iChild", "iProps", BuildConfig.FLAVOR, "iKey", "Lkotlin/Function1;", "Lln/r;", "iHandler", "a", "(Lln/q;Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;"}, m29993k = 3, m29994mv = {1, 6, 0})
    public static final class a<ChildOutputT, ChildPropsT, ChildRenderingT> extends AbstractC7267m implements InterfaceC10126o<InterfaceC7635q<? super ChildPropsT, ? extends ChildOutputT, ? extends ChildRenderingT>, ChildPropsT, String, Function1<? super ChildOutputT, ? extends AbstractC7636r<? super P, S, ? extends O>>, ChildRenderingT> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C7622d<P, S, O> f29059i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C7622d<P, S, O> c7622d) {
            super(4);
            this.f29059i = c7622d;
        }

        @Override // p369pu.InterfaceC10126o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ChildRenderingT mo16603e(@NotNull InterfaceC7635q<? super ChildPropsT, ? extends ChildOutputT, ? extends ChildRenderingT> iChild, ChildPropsT childpropst, @NotNull String iKey, @NotNull Function1<? super ChildOutputT, ? extends AbstractC7636r<? super P, S, ? extends O>> iHandler) {
            Intrinsics.checkNotNullParameter(iChild, "iChild");
            Intrinsics.checkNotNullParameter(iKey, "iKey");
            Intrinsics.checkNotNullParameter(iHandler, "iHandler");
            return (ChildRenderingT) this.f29059i.baseRenderContext.mo31522c(iChild, childpropst, iKey, iHandler);
        }
    }

    /* JADX INFO: renamed from: ln.d$b */
    @Metadata(m29991d1 = {"\u0000\u001e\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\n\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u001c\u0010\t\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\n¢\u0006\u0004\b\n\u0010\u000b"}, m29992d2 = {"P", "S", "O", BuildConfig.FLAVOR, "iKey", "Lkotlin/Function1;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "iSideEffect", "a", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V"}, m29993k = 3, m29994mv = {1, 6, 0})
    public static final class b extends AbstractC7267m implements Function2<String, Function1<? super InterfaceC4681b<? super Unit>, ? extends Object>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C7622d<P, S, O> f29060i;

        /* JADX INFO: renamed from: ln.d$b$a */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m29992d2 = {"P", "S", "O", "Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {1, 6, 0})
        @InterfaceC6009f(m26365c = "com.squareup.workflow1.InterceptedRenderContext$runningSideEffect$1$1", m26366f = "WorkflowInterceptor.kt", m26367l = {306}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f29061t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ Function1<InterfaceC4681b<? super Unit>, Object> f29062u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super InterfaceC4681b<? super Unit>, ? extends Object> function1, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f29062u = function1;
            }

            @Override // gu.AbstractC6004a
            @NotNull
            public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f29062u, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull InterfaceC1021p0 interfaceC1021p0, @Nullable InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f29061t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    Function1<InterfaceC4681b<? super Unit>, Object> function1 = this.f29062u;
                    this.f29061t = 1;
                    if (function1.invoke(this) == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C7622d<P, S, O> c7622d) {
            super(2);
            this.f29060i = c7622d;
        }

        /* JADX INFO: renamed from: a */
        public final void m31544a(@NotNull String iKey, @NotNull Function1<? super InterfaceC4681b<? super Unit>, ? extends Object> iSideEffect) {
            Intrinsics.checkNotNullParameter(iKey, "iKey");
            Intrinsics.checkNotNullParameter(iSideEffect, "iSideEffect");
            this.f29060i.baseRenderContext.mo31521b(iKey, new a(iSideEffect, null));
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, Function1<? super InterfaceC4681b<? super Unit>, ? extends Object> function1) {
            m31544a(str, function1);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: ln.d$c */
    @Metadata(m29991d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0004H\u008a@"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR, "P", "S", "O"}, m29993k = 3, m29994mv = {1, 6, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.squareup.workflow1.InterceptedRenderContext$runningSideEffect$withScopeReceiver$1", m26366f = "WorkflowInterceptor.kt", m26367l = {MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f29063t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> f29064u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C7622d<P, S, O> f29065v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super Unit>, ? extends Object> function2, C7622d<P, S, O> c7622d, InterfaceC4681b<? super c> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f29064u = function2;
            this.f29065v = c7622d;
        }

        @Override // gu.AbstractC6004a
        @NotNull
        public final InterfaceC4681b<Unit> create(@NotNull InterfaceC4681b<?> interfaceC4681b) {
            return new c(this.f29064u, this.f29065v, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f29063t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> function2 = this.f29064u;
                InterfaceC1021p0 interfaceC1021p0M5911a = C1025q0.m5911a(getContext());
                this.f29063t = 1;
                if (function2.invoke(interfaceC1021p0M5911a, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        @Nullable
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@Nullable InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: ln.d$d */
    @Metadata(m29991d1 = {"\u0000\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m29992d2 = {"P", "S", "O", "Lln/r;", "interceptedAction", BuildConfig.FLAVOR, "a", "(Lln/r;)V"}, m29993k = 3, m29994mv = {1, 6, 0})
    public static final class d extends AbstractC7267m implements Function1<AbstractC7636r<? super P, S, ? extends O>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C7622d<P, S, O> f29066i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C7622d<P, S, O> c7622d) {
            super(1);
            this.f29066i = c7622d;
        }

        /* JADX INFO: renamed from: a */
        public final void m31546a(@NotNull AbstractC7636r<? super P, S, ? extends O> interceptedAction) {
            Intrinsics.checkNotNullParameter(interceptedAction, "interceptedAction");
            this.f29066i.baseRenderContext.mo31523d().mo21498a(interceptedAction);
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            m31546a((AbstractC7636r) obj);
            return Unit.f28062a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7622d(@NotNull InterfaceC7616a<? extends P, S, ? super O> baseRenderContext, @NotNull InterfaceC7638t.b<P, S, O> interceptor) {
        Intrinsics.checkNotNullParameter(baseRenderContext, "baseRenderContext");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.baseRenderContext = baseRenderContext;
        this.interceptor = interceptor;
    }

    @Override // p277ln.InterfaceC7616a
    /* JADX INFO: renamed from: b */
    public void mo31521b(@NotNull String key, @NotNull Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super Unit>, ? extends Object> sideEffect) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(sideEffect, "sideEffect");
        this.interceptor.mo31606c(key, new c(sideEffect, this, null), new b(this));
    }

    @Override // p277ln.InterfaceC7616a
    /* JADX INFO: renamed from: c */
    public <ChildPropsT, ChildOutputT, ChildRenderingT> ChildRenderingT mo31522c(@NotNull InterfaceC7635q<? super ChildPropsT, ? extends ChildOutputT, ? extends ChildRenderingT> child, ChildPropsT props, @NotNull String key, @NotNull Function1<? super ChildOutputT, ? extends AbstractC7636r<? super P, S, ? extends O>> handler) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(handler, "handler");
        return (ChildRenderingT) this.interceptor.mo31605b(child, props, key, handler, new a(this));
    }

    @Override // p277ln.InterfaceC7616a
    @NotNull
    /* JADX INFO: renamed from: d */
    public InterfaceC7626h<AbstractC7636r<? super P, S, ? extends O>> mo31523d() {
        return this;
    }

    @Override // p277ln.InterfaceC7626h
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo21498a(@NotNull AbstractC7636r<? super P, S, ? extends O> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.interceptor.mo31604a(value, new d(this));
    }
}
