package mn;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import cv.C3470j;
import cv.InterfaceC3467g;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.util.Map;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0980g2;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.CoroutineName;
import p019av.EnumC1029r0;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p231jv.InterfaceC6924d;
import p277ln.AbstractC7629k;
import p277ln.AbstractC7636r;
import p277ln.C7623e;
import p277ln.C7631m;
import p277ln.C7637s;
import p277ln.C7639u;
import p277ln.C7641w;
import p277ln.InterfaceC7638t;
import p277ln.WorkflowOutput;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mn.j */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u0003*\u0004\b\u0003\u0010\u00042\u00020\u00052\u00020\u00062\u00020\u0007B\u0083\u0001\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\n\u0012\u0006\u0010\f\u001a\u00028\u0000\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ3\u0010\u001f\u001a\u00028\u00032\u001c\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\n2\u0006\u0010\u001e\u001a\u00028\u0000¢\u0006\u0004\b\u001f\u0010 J%\u0010!\u001a\u00020\r2\u0016\u0010\u000b\u001a\u0012\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\n¢\u0006\u0004\b!\u0010\"J>\u0010(\u001a\u00020&2\u0006\u0010#\u001a\u00020\u001b2\"\u0010'\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%\u0012\u0006\u0012\u0004\u0018\u00010\u00120$H\u0016ø\u0001\u0000¢\u0006\u0004\b(\u0010)J)\u0010.\u001a\u00020&\"\u0004\b\u0004\u0010*2\u0014\u0010-\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0004\u0018\u00010,0+¢\u0006\u0004\b.\u0010/J\u001f\u00103\u001a\u00020&2\u0010\b\u0002\u00102\u001a\n\u0018\u000100j\u0004\u0018\u0001`1¢\u0006\u0004\b3\u00104J7\u00106\u001a\u00028\u00032\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\n2\u0006\u00105\u001a\u00028\u0000H\u0002¢\u0006\u0004\b6\u0010 J7\u00108\u001a\u00020&2\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\n2\u0006\u00107\u001a\u00028\u0000H\u0002¢\u0006\u0004\b8\u00109J5\u0010<\u001a\u0004\u0018\u00018\u0004\"\b\b\u0004\u0010**\u00020\u00122\u0018\u0010;\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020:H\u0002¢\u0006\u0004\b<\u0010=J>\u0010?\u001a\u00020>2\u0006\u0010#\u001a\u00020\u001b2\"\u0010'\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%\u0012\u0006\u0012\u0004\u0018\u00010\u00120$H\u0002ø\u0001\u0000¢\u0006\u0004\b?\u0010@R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\"\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010ER\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010JR\u001a\u0010N\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u0010K\u001a\u0004\bL\u0010MR\u001a\u0010T\u001a\u00020O8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR&\u0010W\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010VR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020>0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010YR\u0016\u0010]\u001a\u00028\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R,\u0010`\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020:0^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010_R\u0016\u0010b\u001a\u00028\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010\\R\u0014\u0010e\u001a\u00020c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b[\u0010dR\u0014\u0010f\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\ba\u0010\u001d\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006g"}, m29992d2 = {"Lmn/j;", "PropsT", "StateT", "OutputT", "RenderingT", "Lav/p0;", "Lmn/f$b;", "Lln/t$c;", "Lmn/k;", "id", "Lln/k;", "workflow", "initialProps", "Lln/m;", "snapshot", "Lkotlin/coroutines/CoroutineContext;", "baseContext", "Lkotlin/Function1;", BuildConfig.FLAVOR, "emitOutputToParent", "parent", "Lln/t;", "interceptor", "Lmn/d;", "idCounter", "<init>", "(Lmn/k;Lln/k;Ljava/lang/Object;Lln/m;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function1;Lln/t$c;Lln/t;Lmn/d;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "input", "m", "(Lln/k;Ljava/lang/Object;)Ljava/lang/Object;", "o", "(Lln/k;)Lln/m;", "key", "Lkotlin/Function2;", "Leu/b;", BuildConfig.FLAVOR, "sideEffect", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "T", "Ljv/d;", "Lln/v;", "selector", "p", "(Ljv/d;)V", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", "e", "(Ljava/util/concurrent/CancellationException;)V", "props", "n", "newProps", "q", "(Lln/k;Ljava/lang/Object;)V", "Lln/r;", "action", "d", "(Lln/r;)Ljava/lang/Object;", "Lmn/g;", "g", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Lmn/g;", "a", "Lmn/k;", "h", "()Lmn/k;", "Lkotlin/jvm/functions/Function1;", "c", "Lln/t$c;", "j", "()Lln/t$c;", "Lln/t;", "Lkotlin/coroutines/CoroutineContext;", "I", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", BuildConfig.FLAVOR, "f", "J", "l", "()J", "sessionId", "Lmn/h;", "Lmn/h;", "subtreeManager", "Lmn/a;", "Lmn/a;", "sideEffects", "i", "Ljava/lang/Object;", "lastProps", "Lcv/g;", "Lcv/g;", "eventActionsChannel", "k", "state", "Lln/s;", "()Lln/s;", "identifier", "renderKey", "wf1-workflow-runtime"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C8123j<PropsT, StateT, OutputT, RenderingT> implements InterfaceC1021p0, C8119f.b, InterfaceC7638t.c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final WorkflowNodeId id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<OutputT, Object> emitOutputToParent;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final InterfaceC7638t.c parent;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7638t interceptor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext coroutineContext;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final long sessionId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C8121h<PropsT, StateT, OutputT> subtreeManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C8114a<C8120g> sideEffects;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public PropsT lastProps;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3467g<AbstractC7636r<PropsT, StateT, OutputT>> eventActionsChannel;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public StateT state;

    /* JADX INFO: renamed from: mn.j$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002\"\u0004\b\u0003\u0010\u00032\u0006\u0010\u0004\u001a\u00028\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m29992d2 = {"PropsT", "StateT", "OutputT", "RenderingT", "it", "Lln/v;", "a", "(Ljava/lang/Object;)Lln/v;"}, m29993k = 3, m29994mv = {1, 6, 0})
    public static final class a extends AbstractC7267m implements Function1<OutputT, WorkflowOutput<? extends OutputT>> {

        /* JADX INFO: renamed from: i */
        public static final a f30380i = new a();

        public a() {
            super(1);
        }

        @Override // p638kotlin.jvm.functions.Function1
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final WorkflowOutput<OutputT> invoke(OutputT outputt) {
            return new WorkflowOutput<>(outputt);
        }
    }

    /* JADX INFO: renamed from: mn.j$b */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002\"\u0004\b\u0003\u0010\u0003H\n¢\u0006\u0004\b\u0007\u0010\b"}, m29992d2 = {"PropsT", "StateT", "OutputT", "RenderingT", BuildConfig.FLAVOR, "Lmn/k;", "Lln/m;", "b", "()Ljava/util/Map;"}, m29993k = 3, m29994mv = {1, 6, 0})
    public static final class b extends AbstractC7267m implements Function0<Map<WorkflowNodeId, ? extends C7631m>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Map<WorkflowNodeId, C7631m> f30381i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Map<WorkflowNodeId, C7631m> map) {
            super(0);
            this.f30381i = map;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Map<WorkflowNodeId, C7631m> invoke() {
            return this.f30381i;
        }
    }

    /* JADX INFO: renamed from: mn.j$c */
    @Metadata(m29993k = 3, m29994mv = {1, 6, 0}, m29996xi = 48)
    public /* synthetic */ class c extends C7265k implements Function1<AbstractC7636r<? super PropsT, StateT, ? extends OutputT>, Object> {
        public c(Object obj) {
            super(1, obj, C8123j.class, "applyAction", "applyAction(Lcom/squareup/workflow1/WorkflowAction;)Ljava/lang/Object;", 0);
        }

        @Override // p638kotlin.jvm.functions.Function1
        @Nullable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull AbstractC7636r<? super PropsT, StateT, ? extends OutputT> p8) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            return ((C8123j) this.receiver).m33010d(p8);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: mn.j$d */
    @Metadata(m29991d1 = {"\u0000\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002\"\u0004\b\u0003\u0010\u0003\"\u0004\b\u0004\u0010\u00042\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005H\u008a@¢\u0006\u0004\b\b\u0010\t"}, m29992d2 = {"T", "PropsT", "StateT", "OutputT", "RenderingT", "Lln/r;", "action", "Lln/v;", "<anonymous>", "(Lln/r;)Lln/v;"}, m29993k = 3, m29994mv = {1, 6, 0})
    @InterfaceC6009f(m26365c = "com.squareup.workflow1.internal.WorkflowNode$tick$1$1", m26366f = "WorkflowNode.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class d<T> extends AbstractC6016m implements Function2<AbstractC7636r<? super PropsT, StateT, ? extends OutputT>, InterfaceC4681b<? super WorkflowOutput<? extends T>>, Object> {

        /* JADX INFO: renamed from: t */
        public int f30382t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f30383u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C8123j<PropsT, StateT, OutputT, RenderingT> f30384v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C8123j<PropsT, StateT, OutputT, RenderingT> c8123j, InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f30384v = c8123j;
        }

        @Override // gu.AbstractC6004a
        @NotNull
        public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
            d dVar = new d(this.f30384v, interfaceC4681b);
            dVar.f30383u = obj;
            return dVar;
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            C5447c.m24843e();
            if (this.f30382t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            return this.f30384v.m33010d((AbstractC7636r) this.f30383u);
        }

        @Override // p638kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull AbstractC7636r<? super PropsT, StateT, ? extends OutputT> abstractC7636r, @Nullable InterfaceC4681b<? super WorkflowOutput<? extends T>> interfaceC4681b) {
            return ((d) create(abstractC7636r, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C8123j(@NotNull WorkflowNodeId id2, @NotNull AbstractC7629k<? super PropsT, StateT, ? extends OutputT, ? extends RenderingT> workflow, PropsT propst, @Nullable C7631m c7631m, @NotNull CoroutineContext baseContext, @NotNull Function1<? super OutputT, ? extends Object> emitOutputToParent, @Nullable InterfaceC7638t.c cVar, @NotNull InterfaceC7638t interceptor, @Nullable C8117d c8117d) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(workflow, "workflow");
        Intrinsics.checkNotNullParameter(baseContext, "baseContext");
        Intrinsics.checkNotNullParameter(emitOutputToParent, "emitOutputToParent");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.id = id2;
        this.emitOutputToParent = emitOutputToParent;
        this.parent = cVar;
        this.interceptor = interceptor;
        this.coroutineContext = baseContext.plus(C0980g2.m5665a((InterfaceC0965d2) baseContext.get(InterfaceC0965d2.INSTANCE))).plus(new CoroutineName(id2.toString()));
        this.sessionId = c8117d == null ? 0L : c8117d.m32975a();
        this.subtreeManager = new C8121h<>(c7631m == null ? null : c7631m.m31571a(), getCoroutineContext(), new c(this), this, interceptor, c8117d);
        this.sideEffects = new C8114a<>();
        this.lastProps = propst;
        this.eventActionsChannel = C3470j.m18500b(Integer.MAX_VALUE, null, null, 6, null);
        interceptor.mo31549c(this, this);
        this.state = (StateT) C7639u.m31607a(interceptor, workflow, this).mo22135d(propst, c7631m != null ? c7631m.m31572b() : null);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m33009f(C8123j c8123j, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        c8123j.m33011e(cancellationException);
    }

    @Override // p019av.InterfaceC1021p0
    @NotNull
    /* JADX INFO: renamed from: I, reason: from getter */
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // mn.C8119f.b
    /* JADX INFO: renamed from: b */
    public void mo32988b(@NotNull String key, @NotNull Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super Unit>, ? extends Object> sideEffect) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(sideEffect, "sideEffect");
        for (C8118e.a aVarM32977b = this.sideEffects.staging.m32977b(); aVarM32977b != null; aVarM32977b = aVarM32977b.getNextListNode()) {
            if (Intrinsics.m30301c(key, ((C8120g) aVarM32977b).getKey())) {
                throw new IllegalArgumentException(("Expected side effect keys to be unique: \"" + key + '\"').toString());
            }
        }
        C8114a<C8120g> c8114a = this.sideEffects;
        C8118e c8118e = c8114a.active;
        C8118e.a aVarM33012g = null;
        C8118e.a aVar = null;
        for (C8118e.a aVarM32977b2 = c8118e.m32977b(); aVarM32977b2 != null; aVarM32977b2 = aVarM32977b2.getNextListNode()) {
            if (Intrinsics.m30301c(key, ((C8120g) aVarM32977b2).getKey())) {
                if (aVar == null) {
                    c8118e.m32980e(aVarM32977b2.getNextListNode());
                } else {
                    aVar.mo32983b(aVarM32977b2.getNextListNode());
                }
                if (Intrinsics.m30301c(c8118e.m32978c(), aVarM32977b2)) {
                    c8118e.m32981f(aVar);
                }
                aVarM32977b2.mo32983b(null);
                aVarM33012g = aVarM32977b2;
                break;
            }
            aVar = aVarM32977b2;
        }
        if (aVarM33012g == null) {
            aVarM33012g = m33012g(key, sideEffect);
        }
        c8114a.staging.m32979d(aVarM33012g);
    }

    /* JADX INFO: renamed from: d */
    public final <T> T m33010d(AbstractC7636r<? super PropsT, StateT, ? extends OutputT> action) {
        Pair pairM31619h = C7641w.m31619h(action, this.lastProps, this.state);
        StateT statet = (StateT) pairM31619h.m29998a();
        WorkflowOutput workflowOutput = (WorkflowOutput) pairM31619h.m29999b();
        this.state = statet;
        if (workflowOutput == null) {
            return null;
        }
        return (T) this.emitOutputToParent.invoke((OutputT) workflowOutput.m31611a());
    }

    /* JADX INFO: renamed from: e */
    public final void m33011e(@Nullable CancellationException cause) {
        C0980g2.m5667c(getCoroutineContext(), cause);
    }

    /* JADX INFO: renamed from: g */
    public final C8120g m33012g(String key, Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super Unit>, ? extends Object> sideEffect) {
        return new C8120g(key, C0997k.m5804d(C1025q0.m5920j(this, new CoroutineName("sideEffect[" + key + "] for " + this.id)), null, EnumC1029r0.LAZY, sideEffect, 1, null));
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final WorkflowNodeId getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public C7637s m33014i() {
        return this.id.getIdentifier();
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public InterfaceC7638t.c getParent() {
        return this.parent;
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public String m33016k() {
        return this.id.getName();
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public long getSessionId() {
        return this.sessionId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    public final RenderingT m33018m(@NotNull AbstractC7629k<? super PropsT, ?, ? extends OutputT, ? extends RenderingT> workflow, PropsT input) {
        Intrinsics.checkNotNullParameter(workflow, "workflow");
        return m33019n(workflow, input);
    }

    /* JADX INFO: renamed from: n */
    public final RenderingT m33019n(AbstractC7629k<? super PropsT, StateT, ? extends OutputT, ? extends RenderingT> workflow, PropsT props) {
        m33022q(workflow, props);
        C8119f c8119f = new C8119f(this.subtreeManager, this, this.eventActionsChannel);
        RenderingT renderingt = (RenderingT) C7639u.m31607a(this.interceptor, workflow, this).mo22136f(props, this.state, C7641w.m31612a(c8119f, workflow));
        c8119f.m32985f();
        this.subtreeManager.m32995c();
        for (C8118e.a aVarM32977b = this.sideEffects.staging.m32977b(); aVarM32977b != null; aVarM32977b = aVarM32977b.getNextListNode()) {
            ((C8120g) aVarM32977b).getJob().start();
        }
        C8114a<C8120g> c8114a = this.sideEffects;
        for (C8118e.a aVarM32977b2 = c8114a.active.m32977b(); aVarM32977b2 != null; aVarM32977b2 = aVarM32977b2.getNextListNode()) {
            InterfaceC0965d2.a.m5621a(((C8120g) aVarM32977b2).getJob(), null, 1, null);
        }
        C8118e c8118e = c8114a.active;
        c8114a.active = c8114a.staging;
        c8114a.staging = c8118e;
        c8114a.staging.m32976a();
        return renderingt;
    }

    @NotNull
    /* JADX INFO: renamed from: o */
    public final C7631m m33020o(@NotNull AbstractC7629k<?, ?, ?, ?> workflow) {
        Intrinsics.checkNotNullParameter(workflow, "workflow");
        return new C7631m(C7639u.m31607a(this.interceptor, workflow, this).mo22137g(this.state), new b(this.subtreeManager.m32997f()));
    }

    /* JADX INFO: renamed from: p */
    public final <T> void m33021p(@NotNull InterfaceC6924d<? super WorkflowOutput<? extends T>> selector) {
        Intrinsics.checkNotNullParameter(selector, "selector");
        this.subtreeManager.m32998g(selector);
        selector.mo29043b(this.eventActionsChannel.mo18366A(), new d(this, null));
    }

    /* JADX INFO: renamed from: q */
    public final void m33022q(AbstractC7629k<? super PropsT, StateT, ? extends OutputT, ? extends RenderingT> workflow, PropsT newProps) {
        if (!Intrinsics.m30301c(newProps, this.lastProps)) {
            this.state = (StateT) C7639u.m31607a(this.interceptor, workflow, this).mo31568e(this.lastProps, newProps, this.state);
        }
        this.lastProps = newProps;
    }

    @NotNull
    public String toString() {
        return "WorkflowInstance(identifier=" + m33014i() + ", renderKey=" + m33016k() + ", instanceId=" + getSessionId() + ", parent=" + ((Object) (getParent() == null ? null : "WorkflowInstance(…)")) + ')';
    }

    public /* synthetic */ C8123j(WorkflowNodeId workflowNodeId, AbstractC7629k abstractC7629k, Object obj, C7631m c7631m, CoroutineContext coroutineContext, Function1 function1, InterfaceC7638t.c cVar, InterfaceC7638t interfaceC7638t, C8117d c8117d, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(workflowNodeId, abstractC7629k, obj, c7631m, coroutineContext, (i10 & 32) != 0 ? a.f30380i : function1, (i10 & 64) != 0 ? null : cVar, (i10 & Barcode.FORMAT_ITF) != 0 ? C7623e.f29067a : interfaceC7638t, (i10 & Barcode.FORMAT_QR_CODE) != 0 ? null : c8117d);
    }
}
