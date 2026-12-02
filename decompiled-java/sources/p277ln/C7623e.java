package p277ln;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC1021p0;
import p369pu.InterfaceC10125n;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: ln.e */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Lln/e;", "Lln/t;", "<init>", "()V", "wf1-workflow-runtime"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C7623e implements InterfaceC7638t {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C7623e f29067a = new C7623e();

    @Override // p277ln.InterfaceC7638t
    /* JADX INFO: renamed from: a */
    public <P, S> S mo31547a(P p8, @Nullable Snapshot snapshot, @NotNull Function2<? super P, ? super Snapshot, ? extends S> function2, @NotNull InterfaceC7638t.c cVar) {
        return (S) InterfaceC7638t.a.m31599a(this, p8, snapshot, function2, cVar);
    }

    @Override // p277ln.InterfaceC7638t
    /* JADX INFO: renamed from: b */
    public <P, S, O, R> R mo31548b(P p8, S s8, @NotNull InterfaceC7616a<? extends P, S, ? super O> interfaceC7616a, @NotNull InterfaceC10125n<? super P, ? super S, ? super InterfaceC7638t.b<P, S, O>, ? extends R> interfaceC10125n, @NotNull InterfaceC7638t.c cVar) {
        return (R) InterfaceC7638t.a.m31601c(this, p8, s8, interfaceC7616a, interfaceC10125n, cVar);
    }

    @Override // p277ln.InterfaceC7638t
    /* JADX INFO: renamed from: c */
    public void mo31549c(@NotNull InterfaceC1021p0 interfaceC1021p0, @NotNull InterfaceC7638t.c cVar) {
        InterfaceC7638t.a.m31602d(this, interfaceC1021p0, cVar);
    }

    @Override // p277ln.InterfaceC7638t
    /* JADX INFO: renamed from: d */
    public <P, S> S mo31550d(P p8, P p10, S s8, @NotNull InterfaceC10125n<? super P, ? super P, ? super S, ? extends S> interfaceC10125n, @NotNull InterfaceC7638t.c cVar) {
        return (S) InterfaceC7638t.a.m31600b(this, p8, p10, s8, interfaceC10125n, cVar);
    }

    @Override // p277ln.InterfaceC7638t
    @Nullable
    /* JADX INFO: renamed from: e */
    public <S> Snapshot mo31551e(S s8, @NotNull Function1<? super S, Snapshot> function1, @NotNull InterfaceC7638t.c cVar) {
        return InterfaceC7638t.a.m31603e(this, s8, function1, cVar);
    }
}
