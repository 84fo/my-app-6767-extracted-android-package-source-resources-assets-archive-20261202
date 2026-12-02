package mn;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p277ln.AbstractC7629k;
import p277ln.AbstractC7636r;
import p277ln.InterfaceC7635q;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.C7260h0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mn.i */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u0003*\u0004\b\u0003\u0010\u0004*\u0004\b\u0004\u0010\u00052\u001c\u0012\u0018\u0012\u0016\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00000\u0006B_\u0012\u0014\u0010\b\u001a\u0010\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0012\u0002\b\u00030\u0007\u0012$\u0010\u000b\u001a \u0012\u0004\u0012\u00028\u0001\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\n0\t\u0012\u001a\u0010\r\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0012\u0002\b\u00030\f¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0010\u001a\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00072\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015JK\u0010\u001c\u001a\u00020\u001b\"\u0004\b\u0005\u0010\u0016\"\u0004\b\u0006\u0010\u0017\"\u0004\b\u0007\u0010\u0018\"\u0004\b\b\u0010\u00192$\u0010\u001a\u001a \u0012\u0004\u0012\u00028\u0005\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0006\u0012\u0004\u0012\u00028\u0007\u0012\u0004\u0012\u00028\b0\n0\t¢\u0006\u0004\b\u001c\u0010\u001dJ5\u0010\"\u001a\u00028\u0005\"\u0004\b\u0005\u0010\u001e2\u0016\u0010\b\u001a\u0012\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001f2\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J)\u0010%\u001a\u0014\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\n2\b\u0010$\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b%\u0010&R%\u0010\b\u001a\u0010\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0012\u0002\b\u00030\u00078\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R4\u0010\u000b\u001a \u0012\u0004\u0012\u00028\u0001\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\n0\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R+\u0010\r\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0012\u0002\b\u00030\f8\u0006¢\u0006\f\n\u0004\b%\u0010-\u001a\u0004\b.\u0010/R8\u00106\u001a\u0018\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00008\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0011\u00109\u001a\u0002078F¢\u0006\u0006\u001a\u0004\b0\u00108¨\u0006:"}, m29992d2 = {"Lmn/i;", "ChildPropsT", "ChildOutputT", "ParentPropsT", "ParentStateT", "ParentOutputT", "Lmn/e$a;", "Lln/q;", "workflow", "Lkotlin/Function1;", "Lln/r;", "handler", "Lmn/j;", "workflowNode", "<init>", "(Lln/q;Lkotlin/jvm/functions/Function1;Lmn/j;)V", "otherWorkflow", BuildConfig.FLAVOR, "key", BuildConfig.FLAVOR, "h", "(Lln/q;Ljava/lang/String;)Z", "CO", "CP", "S", "O", "newHandler", BuildConfig.FLAVOR, "j", "(Lkotlin/jvm/functions/Function1;)V", "R", "Lln/k;", BuildConfig.FLAVOR, "props", "i", "(Lln/k;Ljava/lang/Object;)Ljava/lang/Object;", "output", "c", "(Ljava/lang/Object;)Lln/r;", "a", "Lln/q;", "f", "()Lln/q;", "b", "Lkotlin/jvm/functions/Function1;", "Lmn/j;", "g", "()Lmn/j;", "d", "Lmn/i;", "e", "()Lmn/i;", "k", "(Lmn/i;)V", "nextListNode", "Lmn/k;", "()Lmn/k;", "id", "wf1-workflow-runtime"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C8122i<ChildPropsT, ChildOutputT, ParentPropsT, ParentStateT, ParentOutputT> implements C8118e.a<C8122i<?, ?, ?, ?, ?>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7635q<?, ChildOutputT, ?> workflow;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public Function1<? super ChildOutputT, ? extends AbstractC7636r<? super ParentPropsT, ParentStateT, ? extends ParentOutputT>> handler;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C8123j<ChildPropsT, ?, ChildOutputT, ?> workflowNode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public C8122i<?, ?, ?, ?, ?> nextListNode;

    /* JADX WARN: Multi-variable type inference failed */
    public C8122i(@NotNull InterfaceC7635q<?, ? extends ChildOutputT, ?> workflow, @NotNull Function1<? super ChildOutputT, ? extends AbstractC7636r<? super ParentPropsT, ParentStateT, ? extends ParentOutputT>> handler, @NotNull C8123j<ChildPropsT, ?, ChildOutputT, ?> workflowNode) {
        Intrinsics.checkNotNullParameter(workflow, "workflow");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(workflowNode, "workflowNode");
        this.workflow = workflow;
        this.handler = handler;
        this.workflowNode = workflowNode;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final AbstractC7636r<ParentPropsT, ParentStateT, ParentOutputT> m32999c(@Nullable Object output) {
        return this.handler.invoke(output);
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final WorkflowNodeId m33000d() {
        return this.workflowNode.getId();
    }

    @Override // mn.C8118e.a
    @Nullable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public C8122i<?, ?, ?, ?, ?> getNextListNode() {
        return this.nextListNode;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final InterfaceC7635q<?, ChildOutputT, ?> m33002f() {
        return this.workflow;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final C8123j<ChildPropsT, ?, ChildOutputT, ?> m33003g() {
        return this.workflowNode;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m33004h(@NotNull InterfaceC7635q<?, ?, ?> otherWorkflow, @NotNull String key) {
        Intrinsics.checkNotNullParameter(otherWorkflow, "otherWorkflow");
        Intrinsics.checkNotNullParameter(key, "key");
        return m33000d().m33029c(otherWorkflow, key);
    }

    /* JADX INFO: renamed from: i */
    public final <R> R m33005i(@NotNull AbstractC7629k<?, ?, ?, ?> workflow, @Nullable Object props) {
        Intrinsics.checkNotNullParameter(workflow, "workflow");
        return (R) this.workflowNode.m33018m(workflow, props);
    }

    /* JADX INFO: renamed from: j */
    public final <CO, CP, S, O> void m33006j(@NotNull Function1<? super CO, ? extends AbstractC7636r<? super CP, S, ? extends O>> newHandler) {
        Intrinsics.checkNotNullParameter(newHandler, "newHandler");
        this.handler = (Function1) C7260h0.m30364e(newHandler, 1);
    }

    @Override // mn.C8118e.a
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void mo32983b(@Nullable C8122i<?, ?, ?, ?, ?> c8122i) {
        this.nextListNode = c8122i;
    }
}
