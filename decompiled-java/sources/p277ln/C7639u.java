package p277ln;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p369pu.InterfaceC10125n;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ln.u */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0016\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ak\u0010\t\u001a\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002\"\u0004\b\u0003\u0010\u0003*\u00020\u00042\u001e\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"P", "S", "O", "R", "Lln/t;", "Lln/k;", "workflow", "Lln/t$c;", "workflowSession", "a", "(Lln/t;Lln/k;Lln/t$c;)Lln/k;", "wf1-workflow-runtime"}, m29993k = 2, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C7639u {

    /* JADX INFO: Add missing generic type declarations: [P, R, S, O] */
    /* JADX INFO: renamed from: ln.u$a, reason: from toString */
    @Metadata(m29991d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0001J!\u0010\u0005\u001a\u00028\u00012\u0006\u0010\u0002\u001a\u00028\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\n\u001a\u00028\u00012\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJC\u0010\u0010\u001a\u00028\u00032\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u00012\"\u0010\u000f\u001a\u001e0\u000eR\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0001H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m29992d2 = {"ln/u$a", "Lln/k;", "props", "Lln/i;", "snapshot", "d", "(Ljava/lang/Object;Lln/i;)Ljava/lang/Object;", "old", "new", "state", "e", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "renderProps", "renderState", "Lln/k$a;", "context", "f", "(Ljava/lang/Object;Ljava/lang/Object;Lln/k$a;)Ljava/lang/Object;", "g", "(Ljava/lang/Object;)Lln/i;", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "wf1-workflow-runtime"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class InterceptedWorkflow<O, P, R, S> extends AbstractC7629k<P, S, O, R> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC7638t f29120a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC7629k<P, S, O, R> f29121b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC7638t.c f29122c;

        /* JADX INFO: renamed from: ln.u$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {1, 6, 0}, m29996xi = 48)
        public /* synthetic */ class C14136a extends C7265k implements Function2<P, Snapshot, S> {
            public C14136a(Object obj) {
                super(2, obj, AbstractC7629k.class, "initialState", "initialState(Ljava/lang/Object;Lcom/squareup/workflow1/Snapshot;)Ljava/lang/Object;", 0);
            }

            @Override // p638kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final S invoke(P p8, @Nullable Snapshot snapshot) {
                return (S) ((AbstractC7629k) this.receiver).mo22135d(p8, snapshot);
            }
        }

        /* JADX INFO: renamed from: ln.u$a$b */
        @Metadata(m29993k = 3, m29994mv = {1, 6, 0}, m29996xi = 48)
        public /* synthetic */ class b extends C7265k implements InterfaceC10125n<P, P, S, S> {
            public b(Object obj) {
                super(3, obj, AbstractC7629k.class, "onPropsChanged", "onPropsChanged(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
            }

            @Override // p369pu.InterfaceC10125n
            public final S invoke(P p8, P p10, S s8) {
                return (S) ((AbstractC7629k) this.receiver).mo31568e(p8, p10, s8);
            }
        }

        /* JADX INFO: renamed from: ln.u$a$c */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00028\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002\"\u0004\b\u0003\u0010\u00032\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u00012\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u0006H\n¢\u0006\u0004\b\b\u0010\t"}, m29992d2 = {"P", "S", "O", "R", "props", "state", "Lln/t$b;", "interceptor", "a", "(Ljava/lang/Object;Ljava/lang/Object;Lln/t$b;)Ljava/lang/Object;"}, m29993k = 3, m29994mv = {1, 6, 0})
        public static final class c extends AbstractC7267m implements InterfaceC10125n<P, S, InterfaceC7638t.b<P, S, O>, R> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AbstractC7629k<P, S, O, R>.a f29123i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AbstractC7629k<P, S, O, R> f29124j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ InterceptedWorkflow f29125k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(AbstractC7629k<? super P, S, ? extends O, ? extends R>.a aVar, AbstractC7629k<? super P, S, ? extends O, ? extends R> abstractC7629k, InterceptedWorkflow interceptedWorkflow) {
                super(3);
                this.f29123i = aVar;
                this.f29124j = abstractC7629k;
                this.f29125k = interceptedWorkflow;
            }

            @Override // p369pu.InterfaceC10125n
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final R invoke(P p8, S s8, @Nullable InterfaceC7638t.b<P, S, O> bVar) {
                InterfaceC7616a c7622d = bVar == null ? null : new C7622d(this.f29123i, bVar);
                if (c7622d == null) {
                    c7622d = this.f29123i;
                }
                return this.f29124j.mo22136f(p8, s8, C7641w.m31612a(c7622d, this.f29125k));
            }
        }

        /* JADX INFO: renamed from: ln.u$a$d */
        @Metadata(m29993k = 3, m29994mv = {1, 6, 0}, m29996xi = 48)
        public /* synthetic */ class d extends C7265k implements Function1<S, Snapshot> {
            public d(Object obj) {
                super(1, obj, AbstractC7629k.class, "snapshotState", "snapshotState(Ljava/lang/Object;)Lcom/squareup/workflow1/Snapshot;", 0);
            }

            @Override // p638kotlin.jvm.functions.Function1
            @Nullable
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final Snapshot invoke(S s8) {
                return ((AbstractC7629k) this.receiver).mo22137g(s8);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public InterceptedWorkflow(InterfaceC7638t interfaceC7638t, AbstractC7629k<? super P, S, ? extends O, ? extends R> abstractC7629k, InterfaceC7638t.c cVar) {
            this.f29120a = interfaceC7638t;
            this.f29121b = abstractC7629k;
            this.f29122c = cVar;
        }

        @Override // p277ln.AbstractC7629k
        /* JADX INFO: renamed from: d */
        public S mo22135d(P props, @Nullable Snapshot snapshot) {
            return (S) this.f29120a.mo31547a(props, snapshot, new C14136a(this.f29121b), this.f29122c);
        }

        @Override // p277ln.AbstractC7629k
        /* JADX INFO: renamed from: e */
        public S mo31568e(P old, P p8, S state) {
            return (S) this.f29120a.mo31550d(old, p8, state, new b(this.f29121b), this.f29122c);
        }

        @Override // p277ln.AbstractC7629k
        /* JADX INFO: renamed from: f */
        public R mo22136f(P renderProps, S renderState, @NotNull AbstractC7629k<? super P, S, ? extends O, ? extends R>.a context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return (R) this.f29120a.mo31548b(renderProps, renderState, context, new c(context, this.f29121b, this), this.f29122c);
        }

        @Override // p277ln.AbstractC7629k
        @Nullable
        /* JADX INFO: renamed from: g */
        public Snapshot mo22137g(S state) {
            return this.f29120a.mo31551e(state, new d(this.f29121b), this.f29122c);
        }

        @NotNull
        public String toString() {
            return "InterceptedWorkflow(" + this.f29121b + ", " + this + "@intercept)";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <P, S, O, R> AbstractC7629k<P, S, O, R> m31607a(@NotNull InterfaceC7638t interfaceC7638t, @NotNull AbstractC7629k<? super P, S, ? extends O, ? extends R> workflow, @NotNull InterfaceC7638t.c workflowSession) {
        Intrinsics.checkNotNullParameter(interfaceC7638t, "<this>");
        Intrinsics.checkNotNullParameter(workflow, "workflow");
        Intrinsics.checkNotNullParameter(workflowSession, "workflowSession");
        return interfaceC7638t == C7623e.f29067a ? workflow : new InterceptedWorkflow(interfaceC7638t, workflow, workflowSession);
    }
}
