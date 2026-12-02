package ls;

import androidx.p637lifecycle.C0703l0;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.lang.reflect.GenericDeclaration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ls.InterfaceC7687h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C0980g2;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.C1063z2;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p087dv.InterfaceC3937p0;
import p140fu.C5447c;
import p257kv.C7389g;
import p257kv.InterfaceC7383a;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7260h0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ls.g */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 >*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\u00020\u0003:\u0002 \"B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ5\u0010\u0010\u001a\u00020\u000e\"\u0004\b\u0001\u0010\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u001c\u0010\u0015\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00030\r¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00028\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001c\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010#R.\u00104\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030/\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u000301000.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R \u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u0002050.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00103RF\u0010=\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u000e0\r2\u0014\u00107\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u000e0\r8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b8\u0010:\"\u0004\b;\u0010<R\u0013\u0010@\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006A"}, m29992d2 = {"Lls/g;", "Lls/h;", "State", BuildConfig.FLAVOR, "Landroidx/lifecycle/l0;", "savedStateHandle", "Lav/p0;", "baseScope", "<init>", "(Landroidx/lifecycle/l0;Lav/p0;)V", "T", "Lls/j;", "worker", "Lkotlin/Function1;", BuildConfig.FLAVOR, "handler", "n", "(Lls/j;Lkotlin/jvm/functions/Function1;)V", BuildConfig.FLAVOR, "tag", "Leu/b;", "function", "m", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "newState", "p", "(Lls/h;)V", "k", "g", "()V", "j", "()Lav/p0;", "a", "Landroidx/lifecycle/l0;", "b", "Lav/p0;", "Ldv/p0;", "c", "Ldv/p0;", "stateFlow", "Lkv/a;", "d", "Lkv/a;", "mutex", "e", "coroutineScope", BuildConfig.FLAVOR, "Ljava/lang/Class;", BuildConfig.FLAVOR, "Lls/g$b;", "f", "Ljava/util/Map;", "workers", "Lav/d2;", "sideEffects", "value", "h", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "o", "(Lkotlin/jvm/functions/Function1;)V", "onStateChangeListener", "i", "()Lls/h;", "state", "workflows_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7686g<State extends InterfaceC7687h> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C0703l0 savedStateHandle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 baseScope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3937p0<State> stateFlow;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7383a mutex;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public InterfaceC1021p0 coroutineScope;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Map<Class<?>, List<b<?>>> workers;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Map<String, InterfaceC0965d2> sideEffects;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public Function1<? super State, Unit> onStateChangeListener;

    /* JADX INFO: renamed from: ls.g$b */
    @Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00038\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR.\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0014\u001a\u0004\b\n\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m29992d2 = {"Lls/g$b;", "T", BuildConfig.FLAVOR, "Lls/j;", "worker", "Lkotlin/Function1;", BuildConfig.FLAVOR, "handler", "<init>", "(Lls/j;Lkotlin/jvm/functions/Function1;)V", "a", "Lls/j;", "c", "()Lls/j;", "b", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "e", "(Lkotlin/jvm/functions/Function1;)V", "Lav/d2;", "Lav/d2;", "()Lav/d2;", "d", "(Lav/d2;)V", "currentJob", "workflows_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b<T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC7689j<T> worker;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public Function1<? super T, Unit> handler;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        public InterfaceC0965d2 currentJob;

        /* JADX WARN: Multi-variable type inference failed */
        public b(@NotNull InterfaceC7689j<? extends T> worker, @NotNull Function1<? super T, Unit> handler) {
            Intrinsics.checkNotNullParameter(worker, "worker");
            Intrinsics.checkNotNullParameter(handler, "handler");
            this.worker = worker;
            this.handler = handler;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final InterfaceC0965d2 getCurrentJob() {
            return this.currentJob;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final Function1<T, Unit> m31764b() {
            return this.handler;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final InterfaceC7689j<T> m31765c() {
            return this.worker;
        }

        /* JADX INFO: renamed from: d */
        public final void m31766d(@Nullable InterfaceC0965d2 interfaceC0965d2) {
            this.currentJob = interfaceC0965d2;
        }

        /* JADX INFO: renamed from: e */
        public final void m31767e(@NotNull Function1<? super T, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "<set-?>");
            this.handler = function1;
        }
    }

    /* JADX INFO: renamed from: ls.g$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.workflows.WorkflowContextAdapter$runningSideEffect$1", m26366f = "WorkflowContextAdapter.kt", m26367l = {127}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f29274t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Function1<InterfaceC4681b<? super Unit>, Object> f29275u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super InterfaceC4681b<? super Unit>, ? extends Object> function1, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f29275u = function1;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new c(this.f29275u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f29274t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                Function1<InterfaceC4681b<? super Unit>, Object> function1 = this.f29275u;
                this.f29274t = 1;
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

    /* JADX WARN: Unknown type variable: T in type: kotlin.jvm.functions.Function1<T, kotlin.Unit> */
    /* JADX WARN: Unknown type variable: T in type: ls.j<T> */
    /* JADX INFO: renamed from: ls.g$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.workflows.WorkflowContextAdapter$runningWorker$1", m26366f = "WorkflowContextAdapter.kt", m26367l = {163}, m26368m = "invokeSuspend")
    public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: A */
        public final /* synthetic */ InterfaceC7689j<T> f29276A;

        /* JADX INFO: renamed from: B */
        public final /* synthetic */ Function1<T, Unit> f29277B;

        /* JADX INFO: renamed from: t */
        public Object f29278t;

        /* JADX INFO: renamed from: u */
        public Object f29279u;

        /* JADX INFO: renamed from: v */
        public Object f29280v;

        /* JADX INFO: renamed from: w */
        public Object f29281w;

        /* JADX INFO: renamed from: x */
        public int f29282x;

        /* JADX INFO: renamed from: y */
        public int f29283y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ C7686g<State> f29284z;

        /* JADX WARN: Unknown type variable: T in type: java.lang.Class<ls.j<T>> */
        /* JADX WARN: Unknown type variable: T in type: ls.g$b<T> */
        /* JADX WARN: Unknown type variable: T in type: ls.j<T> */
        /* JADX INFO: renamed from: ls.g$d$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.workflows.WorkflowContextAdapter$runningWorker$1$1$2", m26366f = "WorkflowContextAdapter.kt", m26367l = {MlKitException.MODEL_HASH_MISMATCH}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f29285t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ InterfaceC7689j<T> f29286u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ C7686g<State> f29287v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ Class<InterfaceC7689j<T>> f29288w;

            /* JADX INFO: renamed from: x */
            public final /* synthetic */ b<T> f29289x;

            /* JADX INFO: renamed from: ls.g$d$a$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final class C14142a<T> implements InterfaceC3922i {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ C7686g<State> f29290a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ b<T> f29291b;

                /* JADX INFO: renamed from: ls.g$d$a$a$a, reason: collision with other inner class name */
                @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
                @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.workflows.WorkflowContextAdapter$runningWorker$1$1$2$1$1", m26366f = "WorkflowContextAdapter.kt", m26367l = {}, m26368m = "invokeSuspend")
                public static final class C14143a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

                    /* JADX INFO: renamed from: t */
                    public int f29292t;

                    /* JADX INFO: renamed from: u */
                    public final /* synthetic */ b<T> f29293u;

                    /* JADX INFO: renamed from: v */
                    public final /* synthetic */ T f29294v;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C14143a(b<T> bVar, T t8, InterfaceC4681b<? super C14143a> interfaceC4681b) {
                        super(2, interfaceC4681b);
                        this.f29293u = bVar;
                        this.f29294v = t8;
                    }

                    @Override // gu.AbstractC6004a
                    public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                        return new C14143a(this.f29293u, this.f29294v, interfaceC4681b);
                    }

                    @Override // p638kotlin.jvm.functions.Function2
                    public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                        return ((C14143a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
                    }

                    @Override // gu.AbstractC6004a
                    public final Object invokeSuspend(Object obj) {
                        C5447c.m24843e();
                        if (this.f29292t != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C13947o.m52701b(obj);
                        this.f29293u.m31764b().invoke(this.f29294v);
                        return Unit.f28062a;
                    }
                }

                public C14142a(C7686g<State> c7686g, b<T> bVar) {
                    this.f29290a = c7686g;
                    this.f29291b = bVar;
                }

                @Override // p087dv.InterfaceC3922i
                public final Object emit(T t8, InterfaceC4681b<? super Unit> interfaceC4681b) {
                    C0997k.m5804d(this.f29290a.coroutineScope, null, null, new C14143a(this.f29291b, t8, null), 3, null);
                    return Unit.f28062a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Unknown type variable: T in type: java.lang.Class<ls.j<T>> */
            /* JADX WARN: Unknown type variable: T in type: ls.g$b<T> */
            /* JADX WARN: Unknown type variable: T in type: ls.j<? extends T> */
            public a(InterfaceC7689j<? extends T> interfaceC7689j, C7686g<State> c7686g, Class<InterfaceC7689j<T>> cls, b<T> bVar, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f29286u = interfaceC7689j;
                this.f29287v = c7686g;
                this.f29288w = cls;
                this.f29289x = bVar;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f29286u, this.f29287v, this.f29288w, this.f29289x, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f29285t;
                try {
                    if (i10 == 0) {
                        C13947o.m52701b(obj);
                        InterfaceC3920h interfaceC3920hRun = this.f29286u.run();
                        C14142a c14142a = new C14142a(this.f29287v, this.f29289x);
                        this.f29285t = 1;
                        if (interfaceC3920hRun.collect(c14142a, this) == objM24843e) {
                            return objM24843e;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C13947o.m52701b(obj);
                    }
                } catch (Exception unused) {
                }
                Map map = this.f29287v.workers;
                GenericDeclaration genericDeclaration = this.f29288w;
                Object arrayList = this.f29287v.workers.get(this.f29288w);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                map.put(genericDeclaration, CollectionsKt.m30051v0((Iterable) arrayList, this.f29289x));
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unknown type variable: T in type: kotlin.jvm.functions.Function1<? super T, kotlin.Unit> */
        /* JADX WARN: Unknown type variable: T in type: ls.j<? extends T> */
        public d(C7686g<State> c7686g, InterfaceC7689j<? extends T> interfaceC7689j, Function1<? super T, Unit> function1, InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f29284z = c7686g;
            this.f29276A = interfaceC7689j;
            this.f29277B = function1;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new d(this.f29284z, this.f29276A, this.f29277B, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            InterfaceC7383a interfaceC7383a;
            InterfaceC7689j interfaceC7689j;
            C7686g<State> c7686g;
            Function1 function1;
            Object next;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f29283y;
            int i11 = 0;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                interfaceC7383a = this.f29284z.mutex;
                interfaceC7689j = this.f29276A;
                c7686g = this.f29284z;
                Function1 function2 = this.f29277B;
                this.f29278t = interfaceC7383a;
                this.f29279u = interfaceC7689j;
                this.f29280v = c7686g;
                this.f29281w = function2;
                this.f29282x = 0;
                this.f29283y = 1;
                if (interfaceC7383a.mo221d(null, this) == objM24843e) {
                    return objM24843e;
                }
                function1 = function2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function1 = (Function1) this.f29281w;
                c7686g = (C7686g) this.f29280v;
                interfaceC7689j = (InterfaceC7689j) this.f29279u;
                interfaceC7383a = (InterfaceC7383a) this.f29278t;
                C13947o.m52701b(obj);
            }
            C7686g<State> c7686g2 = c7686g;
            InterfaceC7383a interfaceC7383a2 = interfaceC7383a;
            InterfaceC7689j interfaceC7689j2 = interfaceC7689j;
            try {
                Class<?> cls = interfaceC7689j2.getClass();
                Object arrayList = c7686g2.workers.get(cls);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                List list = (List) arrayList;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    if (((b) obj2).m31765c().mo16663b(interfaceC7689j2)) {
                        arrayList2.add(obj2);
                    }
                }
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((b) next).m31765c().mo16664c(interfaceC7689j2));
                b bVar = (b) next;
                if (bVar != null) {
                    Intrinsics.m30302d(function1, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any?, kotlin.Unit>");
                    bVar.m31767e((Function1) C7260h0.m30364e(function1, 1));
                    Unit unit = Unit.f28062a;
                    interfaceC7383a2.mo223f(null);
                    return unit;
                }
                if (!arrayList2.isEmpty()) {
                    int size = arrayList2.size();
                    while (i11 < size) {
                        Object obj3 = arrayList2.get(i11);
                        i11++;
                        InterfaceC0965d2 currentJob = ((b) obj3).getCurrentJob();
                        if (currentJob != null) {
                            InterfaceC0965d2.a.m5621a(currentJob, null, 1, null);
                        }
                    }
                }
                b bVar2 = new b(interfaceC7689j2, function1);
                c7686g2.workers.put(cls, CollectionsKt.m30053x0(list, bVar2));
                bVar2.m31766d(C0997k.m5804d(c7686g2.coroutineScope, null, null, new a(interfaceC7689j2, c7686g2, cls, bVar2, null), 3, null));
                Unit unit2 = Unit.f28062a;
                interfaceC7383a2.mo223f(null);
                return Unit.f28062a;
            } catch (Throwable th2) {
                interfaceC7383a2.mo223f(null);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: ls.g$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.workflows.WorkflowContextAdapter$updateState$1", m26366f = "WorkflowContextAdapter.kt", m26367l = {163}, m26368m = "invokeSuspend")
    public static final class e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f29295t;

        /* JADX INFO: renamed from: u */
        public Object f29296u;

        /* JADX INFO: renamed from: v */
        public Object f29297v;

        /* JADX INFO: renamed from: w */
        public int f29298w;

        /* JADX INFO: renamed from: x */
        public int f29299x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ C7686g<State> f29300y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ State f29301z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C7686g<State> c7686g, State state, InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f29300y = c7686g;
            this.f29301z = state;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new e(this.f29300y, this.f29301z, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C7686g<State> c7686g;
            InterfaceC7383a interfaceC7383a;
            InterfaceC7687h interfaceC7687h;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f29299x;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC7383a interfaceC7383a2 = this.f29300y.mutex;
                c7686g = this.f29300y;
                State state = this.f29301z;
                this.f29295t = interfaceC7383a2;
                this.f29296u = c7686g;
                this.f29297v = state;
                this.f29298w = 0;
                this.f29299x = 1;
                if (interfaceC7383a2.mo221d(null, this) == objM24843e) {
                    return objM24843e;
                }
                interfaceC7383a = interfaceC7383a2;
                interfaceC7687h = state;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC7687h = (InterfaceC7687h) this.f29297v;
                c7686g = (C7686g) this.f29296u;
                interfaceC7383a = (InterfaceC7383a) this.f29295t;
                C13947o.m52701b(obj);
            }
            try {
                c7686g.m31758k(interfaceC7687h);
                c7686g.savedStateHandle.m3697i("WorkflowContextAdapter.state", interfaceC7687h);
                c7686g.m31755h().invoke(interfaceC7687h);
                Unit unit = Unit.f28062a;
                return Unit.f28062a;
            } finally {
                interfaceC7383a.mo223f(null);
            }
        }
    }

    public C7686g(@NotNull C0703l0 savedStateHandle, @NotNull InterfaceC1021p0 baseScope) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(baseScope, "baseScope");
        this.savedStateHandle = savedStateHandle;
        this.baseScope = baseScope;
        this.stateFlow = savedStateHandle.m3694f("WorkflowContextAdapter.state", null);
        this.mutex = C7389g.m30891b(false, 1, null);
        this.coroutineScope = m31757j();
        this.workers = new LinkedHashMap();
        this.sideEffects = new LinkedHashMap();
        this.onStateChangeListener = new Function1() { // from class: ls.f
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C7686g.m31753l((InterfaceC7687h) obj);
            }
        };
    }

    /* JADX INFO: renamed from: l */
    public static final Unit m31753l(InterfaceC7687h interfaceC7687h) {
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: g */
    public final void m31754g() {
        C1025q0.m5916f(this.coroutineScope, null, 1, null);
        this.coroutineScope = m31757j();
        this.workers.clear();
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final Function1<State, Unit> m31755h() {
        return this.onStateChangeListener;
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public final State m31756i() {
        return this.stateFlow.getValue();
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceC1021p0 m31757j() {
        return C1025q0.m5911a(C0979g1.m5663c().plus(C1063z2.m5968a(C0980g2.m5674j(this.baseScope.getCoroutineContext()))));
    }

    /* JADX INFO: renamed from: k */
    public final void m31758k(State newState) {
        InterfaceC7687h interfaceC7687hM31756i = m31756i();
        if (newState == null || !(interfaceC7687hM31756i == null || interfaceC7687hM31756i.mo17078N2(newState))) {
            m31754g();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m31759m(@NotNull String tag, @NotNull Function1<? super InterfaceC4681b<? super Unit>, ? extends Object> function) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(function, "function");
        InterfaceC0965d2 interfaceC0965d2 = this.sideEffects.get(tag);
        if (interfaceC0965d2 == null || !interfaceC0965d2.mo5574b()) {
            this.sideEffects.put(tag, C0997k.m5804d(this.coroutineScope, null, null, new c(function, null), 3, null));
        }
    }

    /* JADX INFO: renamed from: n */
    public final <T> void m31760n(@NotNull InterfaceC7689j<? extends T> worker, @NotNull Function1<? super T, Unit> handler) {
        Intrinsics.checkNotNullParameter(worker, "worker");
        Intrinsics.checkNotNullParameter(handler, "handler");
        C0997k.m5804d(this.coroutineScope, C0979g1.m5664d(), null, new d(this, worker, handler, null), 2, null);
    }

    /* JADX INFO: renamed from: o */
    public final void m31761o(@NotNull Function1<? super State, Unit> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.onStateChangeListener = value;
        value.invoke(m31756i());
    }

    /* JADX INFO: renamed from: p */
    public final void m31762p(State newState) {
        C0997k.m5804d(this.coroutineScope, C0979g1.m5664d(), null, new e(this, newState, null), 2, null);
    }
}
