package mn;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.C4722e;
import p115ew.C4728h;
import p277ln.C7628j;
import p277ln.C7637s;
import p277ln.C7641w;
import p277ln.InterfaceC7635q;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mn.k, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\b\u0080\b\u0018\u0000 \u000e2\u00020\u0001:\u0001\u001bB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B'\b\u0016\u0012\u0012\u0010\t\u001a\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\nJ)\u0010\u000e\u001a\u00020\r2\u0012\u0010\u000b\u001a\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010\u0014¨\u0006 "}, m29992d2 = {"Lmn/k;", BuildConfig.FLAVOR, "Lln/s;", "identifier", BuildConfig.FLAVOR, "name", "<init>", "(Lln/s;Ljava/lang/String;)V", "Lln/q;", "workflow", "(Lln/q;Ljava/lang/String;)V", "otherWorkflow", "otherName", BuildConfig.FLAVOR, "c", "(Lln/q;Ljava/lang/String;)Z", "Lew/h;", "d", "()Lew/h;", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lln/s;", "()Lln/s;", "b", "Ljava/lang/String;", "wf1-workflow-runtime"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public final /* data */ class WorkflowNodeId {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final C7637s identifier;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String name;

    /* JADX INFO: renamed from: mn.k$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lmn/k$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lew/h;", "bytes", "Lmn/k;", "a", "(Lew/h;)Lmn/k;", "wf1-workflow-runtime"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final WorkflowNodeId m33031a(@NotNull C4728h bytes) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            C4722e c4722e = new C4722e();
            c4722e.mo22425z1(bytes);
            return new WorkflowNodeId(C7637s.INSTANCE.m31595a(C7628j.m31563a(c4722e)), C7628j.m31564b(c4722e));
        }

        public Companion() {
        }
    }

    public WorkflowNodeId(@NotNull C7637s identifier, @NotNull String name) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(name, "name");
        this.identifier = identifier;
        this.name = name;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final C7637s getIdentifier() {
        return this.identifier;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m33029c(@NotNull InterfaceC7635q<?, ?, ?> otherWorkflow, @NotNull String otherName) {
        Intrinsics.checkNotNullParameter(otherWorkflow, "otherWorkflow");
        Intrinsics.checkNotNullParameter(otherName, "otherName");
        return Intrinsics.m30301c(this.identifier, C7641w.m31621j(otherWorkflow)) && Intrinsics.m30301c(this.name, otherName);
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final C4728h m33030d() {
        C4728h c4728hM31594e = this.identifier.m31594e();
        if (c4728hM31594e == null) {
            return null;
        }
        C4722e c4722e = new C4722e();
        C7628j.m31565c(c4722e, c4728hM31594e);
        C7628j.m31566d(c4722e, getName());
        return c4722e.mo22371J2();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkflowNodeId)) {
            return false;
        }
        WorkflowNodeId workflowNodeId = (WorkflowNodeId) other;
        return Intrinsics.m30301c(this.identifier, workflowNodeId.identifier) && Intrinsics.m30301c(this.name, workflowNodeId.name);
    }

    public int hashCode() {
        return (this.identifier.hashCode() * 31) + this.name.hashCode();
    }

    @NotNull
    public String toString() {
        return "WorkflowNodeId(identifier=" + this.identifier + ", name=" + this.name + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WorkflowNodeId(@NotNull InterfaceC7635q<?, ?, ?> workflow, @NotNull String name) {
        this(C7641w.m31621j(workflow), name);
        Intrinsics.checkNotNullParameter(workflow, "workflow");
        Intrinsics.checkNotNullParameter(name, "name");
    }
}
