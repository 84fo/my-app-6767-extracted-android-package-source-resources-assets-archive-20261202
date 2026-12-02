package mn;

import com.github.luben.zstd.BuildConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p231jv.InterfaceC6924d;
import p277ln.AbstractC7636r;
import p277ln.C7631m;
import p277ln.C7641w;
import p277ln.InterfaceC7635q;
import p277ln.InterfaceC7638t;
import p277ln.WorkflowOutput;
import p638kotlin.Metadata;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mn.h */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0004Bo\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u0012&\u0010\u000e\u001a\"\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019Jq\u0010#\u001a\u00028\u0005\"\u0004\b\u0003\u0010\u001a\"\u0004\b\u0004\u0010\u001b\"\u0004\b\u0005\u0010\u001c2\u0018\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u001d2\u0006\u0010\u001f\u001a\u00028\u00032\u0006\u0010!\u001a\u00020 2$\u0010\"\u001a \u0012\u0004\u0012\u00028\u0004\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\f0\u000bH\u0016¢\u0006\u0004\b#\u0010$J)\u0010)\u001a\u00020\u0017\"\u0004\b\u0003\u0010%2\u0014\u0010(\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0003\u0018\u00010'0&¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b+\u0010,J\u008f\u0001\u0010/\u001a \u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020.\"\u0004\b\u0003\u0010\u001a\"\u0004\b\u0004\u0010\u001b\"\u0004\b\u0005\u0010\u001c2\u0018\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u001d2\u0006\u0010-\u001a\u00028\u00032\u0006\u0010!\u001a\u00020 2$\u0010\"\u001a \u0012\u0004\u0012\u00028\u0004\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\f0\u000bH\u0002¢\u0006\u0004\b/\u00100R$\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u00101R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R4\u0010\u000e\u001a\"\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00104R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00105R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u00108R0\u0010;\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030.098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010:¨\u0006<"}, m29992d2 = {"Lmn/h;", "PropsT", "StateT", "OutputT", "Lmn/f$a;", BuildConfig.FLAVOR, "Lmn/k;", "Lln/m;", "snapshotCache", "Lkotlin/coroutines/CoroutineContext;", "contextForChildren", "Lkotlin/Function1;", "Lln/r;", BuildConfig.FLAVOR, "emitActionToParent", "Lln/t$c;", "workflowSession", "Lln/t;", "interceptor", "Lmn/d;", "idCounter", "<init>", "(Ljava/util/Map;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function1;Lln/t$c;Lln/t;Lmn/d;)V", BuildConfig.FLAVOR, "c", "()V", "ChildPropsT", "ChildOutputT", "ChildRenderingT", "Lln/q;", "child", "props", BuildConfig.FLAVOR, "key", "handler", "a", "(Lln/q;Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "T", "Ljv/d;", "Lln/v;", "selector", "g", "(Ljv/d;)V", "f", "()Ljava/util/Map;", "initialProps", "Lmn/i;", "d", "(Lln/q;Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lmn/i;", "Ljava/util/Map;", "b", "Lkotlin/coroutines/CoroutineContext;", "Lkotlin/jvm/functions/Function1;", "Lln/t$c;", "e", "Lln/t;", "Lmn/d;", "Lmn/a;", "Lmn/a;", "children", "wf1-workflow-runtime"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C8121h<PropsT, StateT, OutputT> implements C8119f.a<PropsT, StateT, OutputT> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public Map<WorkflowNodeId, C7631m> snapshotCache;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext contextForChildren;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function1<AbstractC7636r<? super PropsT, StateT, ? extends OutputT>, Object> emitActionToParent;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final InterfaceC7638t.c workflowSession;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7638t interceptor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public final C8117d idCounter;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public C8114a<C8122i<?, ?, ?, ?, ?>> children;

    /* JADX INFO: Add missing generic type declarations: [ChildOutputT] */
    /* JADX INFO: renamed from: mn.h$a */
    @Metadata(m29993k = 3, m29994mv = {1, 6, 0}, m29996xi = 48)
    public /* synthetic */ class a<ChildOutputT> extends C7265k implements Function1<ChildOutputT, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C7250c0<C8122i<ChildPropsT, ChildOutputT, PropsT, StateT, OutputT>> f30363a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C8121h<PropsT, StateT, OutputT> f30364b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C7250c0<C8122i<ChildPropsT, ChildOutputT, PropsT, StateT, OutputT>> c7250c0, C8121h<PropsT, StateT, OutputT> c8121h) {
            super(1, Intrinsics.C7244a.class, "acceptChildOutput", "createChildNode$acceptChildOutput(Lkotlin/jvm/internal/Ref$ObjectRef;Lcom/squareup/workflow1/internal/SubtreeManager;Ljava/lang/Object;)Ljava/lang/Object;", 0);
            this.f30363a = c7250c0;
            this.f30364b = c8121h;
        }

        @Override // p638kotlin.jvm.functions.Function1
        @Nullable
        public final Object invoke(ChildOutputT childoutputt) {
            return C8121h.m32994e(this.f30363a, this.f30364b, childoutputt);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C8121h(@Nullable Map<WorkflowNodeId, C7631m> map, @NotNull CoroutineContext contextForChildren, @NotNull Function1<? super AbstractC7636r<? super PropsT, StateT, ? extends OutputT>, ? extends Object> emitActionToParent, @Nullable InterfaceC7638t.c cVar, @NotNull InterfaceC7638t interceptor, @Nullable C8117d c8117d) {
        Intrinsics.checkNotNullParameter(contextForChildren, "contextForChildren");
        Intrinsics.checkNotNullParameter(emitActionToParent, "emitActionToParent");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.snapshotCache = map;
        this.contextForChildren = contextForChildren;
        this.emitActionToParent = emitActionToParent;
        this.workflowSession = cVar;
        this.interceptor = interceptor;
        this.idCounter = c8117d;
        this.children = new C8114a<>();
    }

    /* JADX INFO: renamed from: e */
    public static final <ChildOutputT, PropsT, StateT, OutputT, ChildPropsT> Object m32994e(C7250c0<C8122i<ChildPropsT, ChildOutputT, PropsT, StateT, OutputT>> c7250c0, C8121h<PropsT, StateT, OutputT> c8121h, ChildOutputT childoutputt) {
        C8122i<ChildPropsT, ChildOutputT, PropsT, StateT, OutputT> c8122i;
        C8122i<ChildPropsT, ChildOutputT, PropsT, StateT, OutputT> c8122i2 = c7250c0.f28156a;
        if (c8122i2 == null) {
            Intrinsics.m30319u("node");
            c8122i = null;
        } else {
            c8122i = c8122i2;
        }
        return c8121h.emitActionToParent.invoke(c8122i.m32999c(childoutputt));
    }

    @Override // mn.C8119f.a
    /* JADX INFO: renamed from: a */
    public <ChildPropsT, ChildOutputT, ChildRenderingT> ChildRenderingT mo32987a(@NotNull InterfaceC7635q<? super ChildPropsT, ? extends ChildOutputT, ? extends ChildRenderingT> child, ChildPropsT props, @NotNull String key, @NotNull Function1<? super ChildOutputT, ? extends AbstractC7636r<? super PropsT, StateT, ? extends OutputT>> handler) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(handler, "handler");
        for (C8118e.a aVarM32977b = this.children.staging.m32977b(); aVarM32977b != null; aVarM32977b = aVarM32977b.getNextListNode()) {
            if (((C8122i) aVarM32977b).m33004h(child, key)) {
                throw new IllegalArgumentException(("Expected keys to be unique for " + C7641w.m31621j(child) + ": key=\"" + key + '\"').toString());
            }
        }
        C8114a<C8122i<?, ?, ?, ?, ?>> c8114a = this.children;
        C8118e c8118e = c8114a.active;
        C8118e.a aVarM32996d = null;
        C8118e.a aVar = null;
        for (C8118e.a aVarM32977b2 = c8118e.m32977b(); aVarM32977b2 != null; aVarM32977b2 = aVarM32977b2.getNextListNode()) {
            if (((C8122i) aVarM32977b2).m33004h(child, key)) {
                if (aVar == null) {
                    c8118e.m32980e(aVarM32977b2.getNextListNode());
                } else {
                    aVar.mo32983b(aVarM32977b2.getNextListNode());
                }
                if (Intrinsics.m30301c(c8118e.m32978c(), aVarM32977b2)) {
                    c8118e.m32981f(aVar);
                }
                aVarM32977b2.mo32983b(null);
                aVarM32996d = aVarM32977b2;
                break;
            }
            aVar = aVarM32977b2;
        }
        if (aVarM32996d == null) {
            aVarM32996d = m32996d(child, props, key, handler);
        }
        c8114a.staging.m32979d(aVarM32996d);
        C8122i c8122i = (C8122i) aVarM32996d;
        c8122i.m33006j(handler);
        return (ChildRenderingT) c8122i.m33005i(child.mo31567b(), props);
    }

    /* JADX INFO: renamed from: c */
    public final void m32995c() {
        C8114a<C8122i<?, ?, ?, ?, ?>> c8114a = this.children;
        for (C8118e.a aVarM32977b = c8114a.active.m32977b(); aVarM32977b != null; aVarM32977b = aVarM32977b.getNextListNode()) {
            C8123j.m33009f(((C8122i) aVarM32977b).m33003g(), null, 1, null);
        }
        C8118e c8118e = c8114a.active;
        c8114a.active = c8114a.staging;
        c8114a.staging = c8118e;
        c8114a.staging.m32976a();
        this.snapshotCache = null;
    }

    /* JADX WARN: Type inference failed for: r12v1, types: [T, mn.i, mn.i<ChildPropsT, ChildOutputT, PropsT, StateT, OutputT>] */
    /* JADX INFO: renamed from: d */
    public final <ChildPropsT, ChildOutputT, ChildRenderingT> C8122i<ChildPropsT, ChildOutputT, PropsT, StateT, OutputT> m32996d(InterfaceC7635q<? super ChildPropsT, ? extends ChildOutputT, ? extends ChildRenderingT> child, ChildPropsT initialProps, String key, Function1<? super ChildOutputT, ? extends AbstractC7636r<? super PropsT, StateT, ? extends OutputT>> handler) {
        WorkflowNodeId workflowNodeIdM33032a = C8125l.m33032a(child, key);
        C7250c0 c7250c0 = new C7250c0();
        Map<WorkflowNodeId, C7631m> map = this.snapshotCache;
        ?? r12 = (C8122i<ChildPropsT, ChildOutputT, PropsT, StateT, OutputT>) new C8122i(child, handler, new C8123j(workflowNodeIdM33032a, child.mo31567b(), initialProps, map == null ? null : map.get(workflowNodeIdM33032a), this.contextForChildren, new a(c7250c0, this), this.workflowSession, this.interceptor, this.idCounter));
        c7250c0.f28156a = r12;
        return r12;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final Map<WorkflowNodeId, C7631m> m32997f() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C8118e.a aVarM32977b = this.children.active.m32977b(); aVarM32977b != null; aVarM32977b = aVarM32977b.getNextListNode()) {
            C8122i c8122i = (C8122i) aVarM32977b;
            linkedHashMap.put(c8122i.m33000d(), c8122i.m33003g().m33020o(c8122i.m33002f().mo31567b()));
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: g */
    public final <T> void m32998g(@NotNull InterfaceC6924d<? super WorkflowOutput<? extends T>> selector) {
        Intrinsics.checkNotNullParameter(selector, "selector");
        for (C8118e.a aVarM32977b = this.children.active.m32977b(); aVarM32977b != null; aVarM32977b = aVarM32977b.getNextListNode()) {
            ((C8122i) aVarM32977b).m33003g().m33021p(selector);
        }
    }
}
