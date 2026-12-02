package mn;

import com.github.luben.zstd.BuildConfig;
import cv.C3471k;
import cv.InterfaceC3484x;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6011h;
import gu.InterfaceC6009f;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC1021p0;
import p087dv.C3924j;
import p087dv.InterfaceC3937p0;
import p140fu.C5447c;
import p231jv.C6925e;
import p277ln.AbstractC7629k;
import p277ln.C7625g;
import p277ln.C7631m;
import p277ln.InterfaceC7635q;
import p277ln.InterfaceC7638t;
import p277ln.WorkflowOutput;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mn.m */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u00020\u0004BI\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0014H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\u001a2\u0010\b\u0002\u0010\u0019\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u0018¢\u0006\u0004\b\u001b\u0010\u001cR*\u0010 \u001a\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00028\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R \u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000(8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b)\u0010*\u0012\u0004\b+\u0010,R0\u00100\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010/\u0082\u0002\u0004\n\u0002\b\u0019¨\u00061"}, m29992d2 = {"Lmn/m;", "PropsT", "OutputT", "RenderingT", BuildConfig.FLAVOR, "Lav/p0;", "scope", "Lln/q;", "protoWorkflow", "Ldv/p0;", "props", "Lln/m;", "snapshot", "Lln/t;", "interceptor", "<init>", "(Lav/p0;Lln/q;Ldv/p0;Lln/m;Lln/t;)V", "Lln/g;", "g", "()Lln/g;", "Lln/v;", "f", "(Leu/b;)Ljava/lang/Object;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", BuildConfig.FLAVOR, "e", "(Ljava/util/concurrent/CancellationException;)V", "Lln/k;", "a", "Lln/k;", "workflow", "Lmn/d;", "b", "Lmn/d;", "idCounter", "c", "Ljava/lang/Object;", "currentProps", "Lcv/x;", "d", "Lcv/x;", "getPropsChannel$annotations", "()V", "propsChannel", "Lmn/j;", "Lmn/j;", "rootNode", "wf1-workflow-runtime"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C8126m<PropsT, OutputT, RenderingT> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC7629k<PropsT, ?, OutputT, RenderingT> workflow;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C8117d idCounter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public PropsT currentProps;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3484x<PropsT> propsChannel;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C8123j<PropsT, ? extends Object, OutputT, RenderingT> rootNode;

    /* JADX INFO: renamed from: mn.m$a */
    @Metadata(m29991d1 = {"\u0000\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0005\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m29992d2 = {"PropsT", "OutputT", "RenderingT", "Lcv/k;", "channelResult", "Lln/v;", "<anonymous>", "(Lcv/k;)Lln/v;"}, m29993k = 3, m29994mv = {1, 6, 0})
    @InterfaceC6009f(m26365c = "com.squareup.workflow1.internal.WorkflowRunner$nextOutput$2$1", m26366f = "WorkflowRunner.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<C3471k<? extends PropsT>, InterfaceC4681b<? super WorkflowOutput<? extends OutputT>>, Object> {

        /* JADX INFO: renamed from: t */
        public int f30393t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f30394u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C8126m<PropsT, OutputT, RenderingT> f30395v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C8126m<PropsT, OutputT, RenderingT> c8126m, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f30395v = c8126m;
        }

        @Override // gu.AbstractC6004a
        @NotNull
        public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
            a aVar = new a(this.f30395v, interfaceC4681b);
            aVar.f30394u = obj;
            return aVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m33041m(((C3471k) obj).getHolder(), (InterfaceC4681b) obj2);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            C5447c.m24843e();
            if (this.f30393t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            Object holder = ((C3471k) this.f30394u).getHolder();
            Throwable thM18505e = C3471k.m18505e(holder);
            if (thM18505e != null) {
                throw thM18505e;
            }
            Object objM18506f = C3471k.m18506f(holder);
            if (objM18506f == null) {
                return null;
            }
            C8126m<PropsT, OutputT, RenderingT> c8126m = this.f30395v;
            if (Intrinsics.m30301c(c8126m.currentProps, objM18506f)) {
                return null;
            }
            c8126m.currentProps = objM18506f;
            return null;
        }

        @Nullable
        /* JADX INFO: renamed from: m */
        public final Object m33041m(@NotNull Object obj, @Nullable InterfaceC4681b<? super WorkflowOutput<? extends OutputT>> interfaceC4681b) {
            return ((a) create(C3471k.m18502b(obj), interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: mn.m$b */
    @Metadata(m29991d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u00042\u0006\u0010\u0005\u001a\u0002H\u0002H\u008a@"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR, "PropsT", "OutputT", "RenderingT", "it"}, m29993k = 3, m29994mv = {1, 6, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.squareup.workflow1.internal.WorkflowRunner$propsChannel$1", m26366f = "WorkflowRunner.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class b extends AbstractC6016m implements Function2<PropsT, InterfaceC4681b<? super Boolean>, Object> {

        /* JADX INFO: renamed from: t */
        public int f30396t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f30397u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C8126m<PropsT, OutputT, RenderingT> f30398v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C8126m<PropsT, OutputT, RenderingT> c8126m, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f30398v = c8126m;
        }

        @Override // gu.AbstractC6004a
        @NotNull
        public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
            b bVar = new b(this.f30398v, interfaceC4681b);
            bVar.f30397u = obj;
            return bVar;
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            C5447c.m24843e();
            if (this.f30396t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            return C6005b.m26361a(Intrinsics.m30301c(this.f30397u, this.f30398v.currentProps));
        }

        @Override // p638kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(PropsT propst, @Nullable InterfaceC4681b<? super Boolean> interfaceC4681b) {
            return ((b) create(propst, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public C8126m(@NotNull InterfaceC1021p0 scope, @NotNull InterfaceC7635q<? super PropsT, ? extends OutputT, ? extends RenderingT> protoWorkflow, @NotNull InterfaceC3937p0<? extends PropsT> props, @Nullable C7631m c7631m, @NotNull InterfaceC7638t interceptor) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(protoWorkflow, "protoWorkflow");
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        AbstractC7629k<? super PropsT, ?, ? extends OutputT, ? extends RenderingT> abstractC7629kMo31567b = protoWorkflow.mo31567b();
        this.workflow = abstractC7629kMo31567b;
        C8117d c8117d = new C8117d();
        this.idCounter = c8117d;
        this.currentProps = props.getValue();
        this.propsChannel = C3924j.m19985G(C3924j.m20014o(props, new b(this, null)), scope);
        this.rootNode = new C8123j<>(C8125l.m33033b(abstractC7629kMo31567b, null, 1, null), abstractC7629kMo31567b, this.currentProps, c7631m, scope.getCoroutineContext(), null, null, interceptor, c8117d, 96, null);
    }

    /* JADX INFO: renamed from: e */
    public final void m33038e(@Nullable CancellationException cause) {
        this.rootNode.m33011e(cause);
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final Object m33039f(@NotNull InterfaceC4681b<? super WorkflowOutput<? extends OutputT>> interfaceC4681b) {
        C6925e c6925e = new C6925e(interfaceC4681b);
        try {
            if (!this.propsChannel.mo18416g()) {
                c6925e.mo29043b(this.propsChannel.mo18368B(), new a(this, null));
            }
            this.rootNode.m33021p(c6925e);
        } catch (Throwable th2) {
            c6925e.m29046C(th2);
        }
        Object objM29045B = c6925e.m29045B();
        if (objM29045B == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM29045B;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @NotNull
    /* JADX INFO: renamed from: g */
    public final C7625g<RenderingT> m33040g() {
        return new C7625g<>(this.rootNode.m33018m((AbstractC7629k<? super PropsT, ?, ? extends OutputT, ? extends RenderingT>) this.workflow, this.currentProps), this.rootNode.m33020o((AbstractC7629k<?, ?, ?, ?>) this.workflow));
    }
}
