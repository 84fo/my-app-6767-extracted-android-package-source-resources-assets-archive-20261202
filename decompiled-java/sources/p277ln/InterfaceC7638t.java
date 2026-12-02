package p277ln;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC1021p0;
import p369pu.InterfaceC10125n;
import p369pu.InterfaceC10126o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ln.t */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u001f\u0007J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJQ\u0010\u0010\u001a\u00028\u0001\"\u0004\b\u0000\u0010\t\"\u0004\b\u0001\u0010\n2\u0006\u0010\u000b\u001a\u00028\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f2\u001a\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00028\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J[\u0010\u0016\u001a\u00028\u0001\"\u0004\b\u0000\u0010\t\"\u0004\b\u0001\u0010\n2\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u00012\u001e\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00010\u00152\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u008d\u0001\u0010\u001f\u001a\u00028\u0003\"\u0004\b\u0000\u0010\t\"\u0004\b\u0001\u0010\n\"\u0004\b\u0002\u0010\u0018\"\u0004\b\u0003\u0010\u00192\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u00012\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u001c22\u0010\u000f\u001a.\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u001e\u0012\u0004\u0012\u00028\u00030\u00152\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010 J=\u0010\"\u001a\u0004\u0018\u00010\f\"\u0004\b\u0000\u0010\n2\u0006\u0010\u0014\u001a\u00028\u00002\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\f0!2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m29992d2 = {"Lln/t;", BuildConfig.FLAVOR, "Lav/p0;", "workflowScope", "Lln/t$c;", "session", BuildConfig.FLAVOR, "c", "(Lav/p0;Lln/t$c;)V", "P", "S", "props", "Lln/i;", "snapshot", "Lkotlin/Function2;", "proceed", "a", "(Ljava/lang/Object;Lln/i;Lkotlin/jvm/functions/Function2;Lln/t$c;)Ljava/lang/Object;", "old", "new", "state", "Lkotlin/Function3;", "d", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lpu/n;Lln/t$c;)Ljava/lang/Object;", "O", "R", "renderProps", "renderState", "Lln/a;", "context", "Lln/t$b;", "b", "(Ljava/lang/Object;Ljava/lang/Object;Lln/a;Lpu/n;Lln/t$c;)Ljava/lang/Object;", "Lkotlin/Function1;", "e", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lln/t$c;)Lln/i;", "wf1-workflow-runtime"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public interface InterfaceC7638t {

    /* JADX INFO: renamed from: ln.t$a */
    @Metadata(m29993k = 3, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static <P, S> S m31599a(@NotNull InterfaceC7638t interfaceC7638t, P p8, @Nullable Snapshot snapshot, @NotNull Function2<? super P, ? super Snapshot, ? extends S> proceed, @NotNull c session) {
            Intrinsics.checkNotNullParameter(interfaceC7638t, "this");
            Intrinsics.checkNotNullParameter(proceed, "proceed");
            Intrinsics.checkNotNullParameter(session, "session");
            return proceed.invoke(p8, snapshot);
        }

        /* JADX INFO: renamed from: b */
        public static <P, S> S m31600b(@NotNull InterfaceC7638t interfaceC7638t, P p8, P p10, S s8, @NotNull InterfaceC10125n<? super P, ? super P, ? super S, ? extends S> proceed, @NotNull c session) {
            Intrinsics.checkNotNullParameter(interfaceC7638t, "this");
            Intrinsics.checkNotNullParameter(proceed, "proceed");
            Intrinsics.checkNotNullParameter(session, "session");
            return proceed.invoke(p8, p10, s8);
        }

        /* JADX INFO: renamed from: c */
        public static <P, S, O, R> R m31601c(@NotNull InterfaceC7638t interfaceC7638t, P p8, S s8, @NotNull InterfaceC7616a<? extends P, S, ? super O> context, @NotNull InterfaceC10125n<? super P, ? super S, ? super b<P, S, O>, ? extends R> proceed, @NotNull c session) {
            Intrinsics.checkNotNullParameter(interfaceC7638t, "this");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(proceed, "proceed");
            Intrinsics.checkNotNullParameter(session, "session");
            return proceed.invoke(p8, s8, null);
        }

        /* JADX INFO: renamed from: d */
        public static void m31602d(@NotNull InterfaceC7638t interfaceC7638t, @NotNull InterfaceC1021p0 workflowScope, @NotNull c session) {
            Intrinsics.checkNotNullParameter(interfaceC7638t, "this");
            Intrinsics.checkNotNullParameter(workflowScope, "workflowScope");
            Intrinsics.checkNotNullParameter(session, "session");
        }

        @Nullable
        /* JADX INFO: renamed from: e */
        public static <S> Snapshot m31603e(@NotNull InterfaceC7638t interfaceC7638t, S s8, @NotNull Function1<? super S, Snapshot> proceed, @NotNull c session) {
            Intrinsics.checkNotNullParameter(interfaceC7638t, "this");
            Intrinsics.checkNotNullParameter(proceed, "proceed");
            Intrinsics.checkNotNullParameter(session, "session");
            return proceed.invoke(s8);
        }
    }

    /* JADX INFO: renamed from: ln.t$b */
    @Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u00020\u0004JO\u0010\n\u001a\u00020\b2\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00052$\u0010\t\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJh\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u001c\u0010\u000f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00072.\u0010\t\u001a*\u0012\u0004\u0012\u00020\f\u0012\u001a\u0012\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0007\u0012\u0004\u0012\u00020\b0\u0010H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012JÇ\u0001\u0010\u001b\u001a\u00028\u0005\"\u0004\b\u0003\u0010\u0013\"\u0004\b\u0004\u0010\u0014\"\u0004\b\u0005\u0010\u00152\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u00162\u0006\u0010\u0018\u001a\u00028\u00032\u0006\u0010\r\u001a\u00020\f2$\u0010\u0019\u001a \u0012\u0004\u0012\u00028\u0004\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00050\u00072T\u0010\t\u001aP\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u0016\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00020\f\u0012\"\u0012 \u0012\u0004\u0012\u00028\u0004\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00050\u0007\u0012\u0004\u0012\u00028\u00050\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, m29992d2 = {"Lln/t$b;", "P", "S", "O", BuildConfig.FLAVOR, "Lln/r;", "action", "Lkotlin/Function1;", BuildConfig.FLAVOR, "proceed", "a", "(Lln/r;Lkotlin/jvm/functions/Function1;)V", BuildConfig.FLAVOR, "key", "Leu/b;", "sideEffect", "Lkotlin/Function2;", "c", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "CP", "CO", "CR", "Lln/q;", "child", "childProps", "handler", "Lkotlin/Function4;", "b", "(Lln/q;Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lpu/o;)Ljava/lang/Object;", "wf1-workflow-runtime"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public interface b<P, S, O> {
        /* JADX INFO: renamed from: a */
        void mo31604a(@NotNull AbstractC7636r<? super P, S, ? extends O> action, @NotNull Function1<? super AbstractC7636r<? super P, S, ? extends O>, Unit> proceed);

        /* JADX INFO: renamed from: b */
        <CP, CO, CR> CR mo31605b(@NotNull InterfaceC7635q<? super CP, ? extends CO, ? extends CR> child, CP childProps, @NotNull String key, @NotNull Function1<? super CO, ? extends AbstractC7636r<? super P, S, ? extends O>> handler, @NotNull InterfaceC10126o<? super InterfaceC7635q<? super CP, ? extends CO, ? extends CR>, ? super CP, ? super String, ? super Function1<? super CO, ? extends AbstractC7636r<? super P, S, ? extends O>>, ? extends CR> proceed);

        /* JADX INFO: renamed from: c */
        void mo31606c(@NotNull String key, @NotNull Function1<? super InterfaceC4681b<? super Unit>, ? extends Object> sideEffect, @NotNull Function2<? super String, ? super Function1<? super InterfaceC4681b<? super Unit>, ? extends Object>, Unit> proceed);
    }

    /* JADX INFO: renamed from: ln.t$c */
    @Metadata(m29991d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m29992d2 = {"Lln/t$c;", BuildConfig.FLAVOR, "wf1-workflow-runtime"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public interface c {
    }

    /* JADX INFO: renamed from: a */
    <P, S> S mo31547a(P props, @Nullable Snapshot snapshot, @NotNull Function2<? super P, ? super Snapshot, ? extends S> proceed, @NotNull c session);

    /* JADX INFO: renamed from: b */
    <P, S, O, R> R mo31548b(P renderProps, S renderState, @NotNull InterfaceC7616a<? extends P, S, ? super O> context, @NotNull InterfaceC10125n<? super P, ? super S, ? super b<P, S, O>, ? extends R> proceed, @NotNull c session);

    /* JADX INFO: renamed from: c */
    void mo31549c(@NotNull InterfaceC1021p0 workflowScope, @NotNull c session);

    /* JADX INFO: renamed from: d */
    <P, S> S mo31550d(P old, P p8, S state, @NotNull InterfaceC10125n<? super P, ? super P, ? super S, ? extends S> proceed, @NotNull c session);

    @Nullable
    /* JADX INFO: renamed from: e */
    <S> Snapshot mo31551e(S state, @NotNull Function1<? super S, Snapshot> proceed, @NotNull c session);
}
