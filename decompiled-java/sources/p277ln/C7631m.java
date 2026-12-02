package p277ln;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Map;
import mn.WorkflowNodeId;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.C4722e;
import p115ew.C4728h;
import p115ew.InterfaceC4726g;
import p634zt.C13941i;
import p634zt.EnumC13943k;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.collections.C7209j0;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ln.m */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \u000b2\u00020\u0001:\u0001\u0014B-\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00000\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u00028@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R'\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00000\u00058@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0014\u0010\u0018¨\u0006\u0019"}, m29992d2 = {"Lln/m;", BuildConfig.FLAVOR, "Lln/i;", "workflowSnapshot", "Lkotlin/Function0;", BuildConfig.FLAVOR, "Lmn/k;", "childTreeSnapshots", "<init>", "(Lln/i;Lkotlin/jvm/functions/Function0;)V", "Lew/h;", "c", "()Lew/h;", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", BuildConfig.FLAVOR, "hashCode", "()I", "a", "Lzt/h;", "b", "()Lln/i;", "()Ljava/util/Map;", "wf1-workflow-runtime"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C7631m {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h workflowSnapshot;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h childTreeSnapshots;

    /* JADX INFO: renamed from: ln.m$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lln/m$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lew/h;", "bytes", "Lln/m;", "a", "(Lew/h;)Lln/m;", "wf1-workflow-runtime"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: ln.m$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {BuildConfig.FLAVOR, "Lmn/k;", "Lln/m;", "b", "()Ljava/util/Map;"}, m29993k = 3, m29994mv = {1, 6, 0})
        public static final class C14135a extends AbstractC7267m implements Function0<Map<WorkflowNodeId, ? extends C7631m>> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC4726g f29091i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C14135a(InterfaceC4726g interfaceC4726g) {
                super(0);
                this.f29091i = interfaceC4726g;
            }

            @Override // p638kotlin.jvm.functions.Function0
            @NotNull
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Map<WorkflowNodeId, C7631m> invoke() {
                int i10 = this.f29091i.readInt();
                InterfaceC4726g interfaceC4726g = this.f29091i;
                Map mapM30111e = C7209j0.m30111e(i10);
                int i11 = 0;
                while (i11 < i10) {
                    i11++;
                    mapM30111e.put(WorkflowNodeId.INSTANCE.m33031a(C7628j.m31563a(interfaceC4726g)), C7631m.INSTANCE.m31574a(C7628j.m31563a(interfaceC4726g)));
                }
                return C7209j0.m30109c(mapM30111e);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C7631m m31574a(@NotNull C4728h bytes) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            C4722e c4722eMo22425z1 = new C4722e().mo22425z1(bytes);
            return new C7631m(Snapshot.INSTANCE.m31557a(C7628j.m31563a(c4722eMo22425z1)), new C14135a(c4722eMo22425z1));
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: ln.m$b */
    @Metadata(m29991d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m29992d2 = {"Lln/i;", "b", "()Lln/i;"}, m29993k = 3, m29994mv = {1, 6, 0})
    public static final class b extends AbstractC7267m implements Function0<Snapshot> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Snapshot f29092i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Snapshot snapshot) {
            super(0);
            this.f29092i = snapshot;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @Nullable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Snapshot invoke() {
            Snapshot snapshot = this.f29092i;
            if (snapshot == null || snapshot.m31556b().m22450I() == 0) {
                return null;
            }
            return snapshot;
        }
    }

    public C7631m(@Nullable Snapshot snapshot, @NotNull Function0<? extends Map<WorkflowNodeId, C7631m>> childTreeSnapshots) {
        Intrinsics.checkNotNullParameter(childTreeSnapshots, "childTreeSnapshots");
        EnumC13943k enumC13943k = EnumC13943k.NONE;
        this.workflowSnapshot = C13941i.m52687b(enumC13943k, new b(snapshot));
        this.childTreeSnapshots = C13941i.m52687b(enumC13943k, childTreeSnapshots);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<WorkflowNodeId, C7631m> m31571a() {
        return (Map) this.childTreeSnapshots.getValue();
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final Snapshot m31572b() {
        return (Snapshot) this.workflowSnapshot.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0048  */
    @NotNull
    /* JADX INFO: renamed from: c */
    public final C4728h m31573c() {
        Pair pair;
        C4722e c4722e = new C4722e();
        Snapshot snapshotM31572b = m31572b();
        C4728h c4728hM31556b = snapshotM31572b == null ? null : snapshotM31572b.m31556b();
        if (c4728hM31556b == null) {
            c4728hM31556b = C4728h.f19031e;
        }
        C7628j.m31565c(c4722e, c4728hM31556b);
        Map<WorkflowNodeId, C7631m> mapM31571a = m31571a();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<WorkflowNodeId, C7631m> entry : mapM31571a.entrySet()) {
            WorkflowNodeId key = entry.getKey();
            C7631m value = entry.getValue();
            C4728h c4728hM33030d = key.m33030d();
            if (c4728hM33030d == null) {
                pair = null;
            } else {
                C4728h c4728hM31573c = value.m31573c();
                if (c4728hM31573c.m22450I() == 0) {
                    c4728hM31573c = null;
                }
                if (c4728hM31573c == null) {
                    pair = null;
                } else {
                    pair = new Pair(c4728hM33030d, c4728hM31573c);
                }
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        c4722e.writeInt(arrayList.size());
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            Pair pair2 = (Pair) obj;
            C4728h c4728h = (C4728h) pair2.m29998a();
            C4728h c4728h2 = (C4728h) pair2.m29999b();
            C7628j.m31565c(c4722e, c4728h);
            C7628j.m31565c(c4722e, c4728h2);
        }
        return c4722e.mo22371J2();
    }

    public boolean equals(@Nullable Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof C7631m)) {
            return false;
        }
        C7631m c7631m = (C7631m) other;
        return Intrinsics.m30301c(c7631m.m31572b(), m31572b()) && Intrinsics.m30301c(c7631m.m31571a(), m31571a());
    }

    public int hashCode() {
        Snapshot snapshotM31572b = m31572b();
        return ((snapshotM31572b == null ? 0 : snapshotM31572b.hashCode()) * 31) + m31571a().hashCode();
    }
}
