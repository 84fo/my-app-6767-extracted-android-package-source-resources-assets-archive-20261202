package p313nn;

import androidx.p637lifecycle.C0703l0;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC1021p0;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p087dv.InterfaceC3931m0;
import p087dv.InterfaceC3937p0;
import p140fu.C5447c;
import p277ln.C7624f;
import p277ln.C7625g;
import p277ln.InterfaceC7635q;
import p277ln.InterfaceC7638t;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nn.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000:\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a\u009c\u0001\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2$\b\u0002\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, m29992d2 = {"PropsT", "OutputT", "RenderingT", "Lln/q;", "workflow", "Lav/p0;", "scope", "Ldv/p0;", "props", "Landroidx/lifecycle/l0;", "savedStateHandle", BuildConfig.FLAVOR, "Lln/t;", "interceptors", "Lkotlin/Function2;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "onOutput", "a", "(Lln/q;Lav/p0;Ldv/p0;Landroidx/lifecycle/l0;Ljava/util/List;Lkotlin/jvm/functions/Function2;)Ldv/p0;", "wf1-core-android"}, m29993k = 2, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C8781a {

    /* JADX INFO: Add missing generic type declarations: [RenderingT] */
    /* JADX INFO: renamed from: nn.a$a */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m29992d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class a<RenderingT> implements InterfaceC3920h<RenderingT> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC3920h f33492a;

        /* JADX INFO: renamed from: nn.a$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, m29992d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Ldv/i;", "value", BuildConfig.FLAVOR, "emit", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
        public static final class C14173a implements InterfaceC3922i<C7625g<? extends RenderingT>> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3922i f33493a;

            /* JADX INFO: renamed from: nn.a$a$a$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {1, 6, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "com.squareup.workflow1.ui.AndroidRenderWorkflowKt$renderWorkflowIn$$inlined$map$1$2", m26366f = "AndroidRenderWorkflow.kt", m26367l = {137}, m26368m = "emit")
            public static final class C14174a extends AbstractC6007d {

                /* JADX INFO: renamed from: t */
                public /* synthetic */ Object f33494t;

                /* JADX INFO: renamed from: u */
                public int f33495u;

                public C14174a(InterfaceC4681b interfaceC4681b) {
                    super(interfaceC4681b);
                }

                @Override // gu.AbstractC6004a
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f33494t = obj;
                    this.f33495u |= Integer.MIN_VALUE;
                    return C14173a.this.emit(null, this);
                }
            }

            public C14173a(InterfaceC3922i interfaceC3922i) {
                this.f33493a = interfaceC3922i;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p087dv.InterfaceC3922i
            @Nullable
            public Object emit(Object obj, @NotNull InterfaceC4681b interfaceC4681b) {
                C14174a c14174a;
                if (interfaceC4681b instanceof C14174a) {
                    c14174a = (C14174a) interfaceC4681b;
                    int i10 = c14174a.f33495u;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c14174a.f33495u = i10 - Integer.MIN_VALUE;
                    } else {
                        c14174a = new C14174a(interfaceC4681b);
                    }
                } else {
                    c14174a = new C14174a(interfaceC4681b);
                }
                Object obj2 = c14174a.f33494t;
                Object objM24843e = C5447c.m24843e();
                int i11 = c14174a.f33495u;
                if (i11 == 0) {
                    C13947o.m52701b(obj2);
                    InterfaceC3922i interfaceC3922i = this.f33493a;
                    Object objM31553a = ((C7625g) obj).m31553a();
                    c14174a.f33495u = 1;
                    if (interfaceC3922i.emit(objM31553a, c14174a) == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj2);
                }
                return Unit.f28062a;
            }
        }

        public a(InterfaceC3920h interfaceC3920h) {
            this.f33492a = interfaceC3920h;
        }

        @Override // p087dv.InterfaceC3920h
        @Nullable
        public Object collect(@NotNull InterfaceC3922i interfaceC3922i, @NotNull InterfaceC4681b interfaceC4681b) {
            Object objCollect = this.f33492a.collect(new C14173a(interfaceC3922i), interfaceC4681b);
            return objCollect == C5447c.m24843e() ? objCollect : Unit.f28062a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [RenderingT] */
    /* JADX INFO: renamed from: nn.a$b */
    @Metadata(m29991d1 = {"\u0000\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00020\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m29992d2 = {"PropsT", "OutputT", "RenderingT", "Lln/g;", "it", BuildConfig.FLAVOR, "<anonymous>", "(Lln/g;)V"}, m29993k = 3, m29994mv = {1, 6, 0})
    @InterfaceC6009f(m26365c = "com.squareup.workflow1.ui.AndroidRenderWorkflowKt$renderWorkflowIn$4", m26366f = "AndroidRenderWorkflow.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class b<RenderingT> extends AbstractC6016m implements Function2<C7625g<? extends RenderingT>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f33497t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f33498u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C0703l0 f33499v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C0703l0 c0703l0, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f33499v = c0703l0;
        }

        @Override // gu.AbstractC6004a
        @NotNull
        public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
            b bVar = new b(this.f33499v, interfaceC4681b);
            bVar.f33498u = obj;
            return bVar;
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            C5447c.m24843e();
            if (this.f33497t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C7625g c7625g = (C7625g) this.f33498u;
            C0703l0 c0703l0 = this.f33499v;
            if (c0703l0 != null) {
                c0703l0.m3697i("com.squareup.workflow1.ui.renderWorkflowIn-snapshot", new C8806o(c7625g.getSnapshot()));
            }
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull C7625g<? extends RenderingT> c7625g, @Nullable InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(c7625g, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <PropsT, OutputT, RenderingT> InterfaceC3937p0<RenderingT> m36119a(@NotNull InterfaceC7635q<? super PropsT, ? extends OutputT, ? extends RenderingT> workflow, @NotNull InterfaceC1021p0 scope, @NotNull InterfaceC3937p0<? extends PropsT> props, @Nullable C0703l0 c0703l0, @NotNull List<? extends InterfaceC7638t> interceptors, @NotNull Function2<? super OutputT, ? super InterfaceC4681b<? super Unit>, ? extends Object> onOutput) {
        C8806o c8806o;
        Intrinsics.checkNotNullParameter(workflow, "workflow");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(onOutput, "onOutput");
        InterfaceC3937p0 interfaceC3937p0M31552a = C7624f.m31552a(workflow, scope, props, (c0703l0 == null || (c8806o = (C8806o) c0703l0.m3690b("com.squareup.workflow1.ui.renderWorkflowIn-snapshot")) == null) ? null : c8806o.getSnapshot(), interceptors, onOutput);
        return C3924j.m19991M(new a(C3924j.m19983E(interfaceC3937p0M31552a, new b(c0703l0, null))), scope, InterfaceC3931m0.INSTANCE.m20045a(), ((C7625g) interfaceC3937p0M31552a.getValue()).m31553a());
    }
}
