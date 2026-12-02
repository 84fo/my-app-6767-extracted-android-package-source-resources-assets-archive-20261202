package p277ln;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.util.List;
import java.util.concurrent.CancellationException;
import mn.C8116c;
import mn.C8126m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0997k;
import p019av.C1030r1;
import p019av.InterfaceC1021p0;
import p087dv.C3941r0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3937p0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ln.f */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u009e\u0001\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00130\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000eø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, m29992d2 = {"PropsT", "OutputT", "RenderingT", "Lln/q;", "workflow", "Lav/p0;", "scope", "Ldv/p0;", "props", "Lln/m;", "initialSnapshot", BuildConfig.FLAVOR, "Lln/t;", "interceptors", "Lkotlin/Function2;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "onOutput", "Lln/g;", "a", "(Lln/q;Lav/p0;Ldv/p0;Lln/m;Ljava/util/List;Lkotlin/jvm/functions/Function2;)Ldv/p0;", "wf1-workflow-runtime"}, m29993k = 2, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C7624f {

    /* JADX INFO: renamed from: ln.f$a */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m29992d2 = {"PropsT", "OutputT", "RenderingT", "Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {1, 6, 0})
    @InterfaceC6009f(m26365c = "com.squareup.workflow1.RenderWorkflowKt$renderWorkflowIn$1", m26366f = "RenderWorkflow.kt", m26367l = {136, 145}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f29068t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f29069u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C8126m<PropsT, OutputT, RenderingT> f29070v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ InterfaceC3911c0<C7625g<RenderingT>> f29071w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ Function2<OutputT, InterfaceC4681b<? super Unit>, Object> f29072x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C8126m<PropsT, OutputT, RenderingT> c8126m, InterfaceC3911c0<C7625g<RenderingT>> interfaceC3911c0, Function2<? super OutputT, ? super InterfaceC4681b<? super Unit>, ? extends Object> function2, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f29070v = c8126m;
            this.f29071w = interfaceC3911c0;
            this.f29072x = function2;
        }

        @Override // gu.AbstractC6004a
        @NotNull
        public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
            a aVar = new a(this.f29070v, this.f29071w, this.f29072x, interfaceC4681b);
            aVar.f29069u = obj;
            return aVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull InterfaceC1021p0 interfaceC1021p0, @Nullable InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0059 -> B:23:0x005b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x006b -> B:23:0x005b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type eu.b to ln.f$a for r7v2 'this'  eu.b
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // gu.AbstractC6004a
        @org.jetbrains.annotations.Nullable
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = p140fu.C5447c.m24843e()
                int r1 = r7.f29068t
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                java.lang.Object r1 = r7.f29069u
                av.p0 r1 = (p019av.InterfaceC1021p0) r1
                p634zt.C13947o.m52701b(r8)
                goto L5b
            L16:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1e:
                java.lang.Object r1 = r7.f29069u
                av.p0 r1 = (p019av.InterfaceC1021p0) r1
                p634zt.C13947o.m52701b(r8)
                goto L43
            L26:
                p634zt.C13947o.m52701b(r8)
                java.lang.Object r8 = r7.f29069u
                av.p0 r8 = (p019av.InterfaceC1021p0) r8
            L2d:
                boolean r1 = p019av.C1025q0.m5919i(r8)
                if (r1 == 0) goto L6e
                mn.m<PropsT, OutputT, RenderingT> r1 = r7.f29070v
                r7.f29069u = r8
                r7.f29068t = r3
                java.lang.Object r1 = r1.m33039f(r7)
                if (r1 != r0) goto L40
                goto L6d
            L40:
                r6 = r1
                r1 = r8
                r8 = r6
            L43:
                ln.v r8 = (p277ln.WorkflowOutput) r8
                boolean r4 = p019av.C1025q0.m5919i(r1)
                if (r4 != 0) goto L4e
                kotlin.Unit r8 = p638kotlin.Unit.f28062a
                return r8
            L4e:
                dv.c0<ln.g<RenderingT>> r4 = r7.f29071w
                mn.m<PropsT, OutputT, RenderingT> r5 = r7.f29070v
                ln.g r5 = r5.m33040g()
                r4.setValue(r5)
                if (r8 != 0) goto L5d
            L5b:
                r8 = r1
                goto L2d
            L5d:
                kotlin.jvm.functions.Function2<OutputT, eu.b<? super kotlin.Unit>, java.lang.Object> r4 = r7.f29072x
                java.lang.Object r8 = r8.m31611a()
                r7.f29069u = r1
                r7.f29068t = r2
                java.lang.Object r8 = r4.invoke(r8, r7)
                if (r8 != r0) goto L5b
            L6d:
                return r0
            L6e:
                kotlin.Unit r8 = p638kotlin.Unit.f28062a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: p277ln.C7624f.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <PropsT, OutputT, RenderingT> InterfaceC3937p0<C7625g<RenderingT>> m31552a(@NotNull InterfaceC7635q<? super PropsT, ? extends OutputT, ? extends RenderingT> workflow, @NotNull InterfaceC1021p0 scope, @NotNull InterfaceC3937p0<? extends PropsT> props, @Nullable C7631m c7631m, @NotNull List<? extends InterfaceC7638t> interceptors, @NotNull Function2<? super OutputT, ? super InterfaceC4681b<? super Unit>, ? extends Object> onOutput) {
        Intrinsics.checkNotNullParameter(workflow, "workflow");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(onOutput, "onOutput");
        C8126m c8126m = new C8126m(scope, workflow, props, c7631m, C8116c.m32974a(interceptors));
        try {
            InterfaceC3911c0 interfaceC3911c0M20075a = C3941r0.m20075a(c8126m.m33040g());
            C0997k.m5804d(scope, null, null, new a(c8126m, interfaceC3911c0M20075a, onOutput, null), 3, null);
            return interfaceC3911c0M20075a;
        } catch (Throwable th2) {
            CancellationException cancellationExceptionM5931a = th2 instanceof CancellationException ? th2 : null;
            if (cancellationExceptionM5931a == null) {
                cancellationExceptionM5931a = C1030r1.m5931a("Workflow runtime failed", th2);
            }
            c8126m.m33038e(cancellationExceptionM5931a);
            throw th2;
        }
    }
}
