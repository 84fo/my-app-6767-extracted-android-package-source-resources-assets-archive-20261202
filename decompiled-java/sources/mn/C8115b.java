package mn;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC1021p0;
import p277ln.AbstractC7636r;
import p277ln.InterfaceC7616a;
import p277ln.InterfaceC7635q;
import p277ln.InterfaceC7638t;
import p277ln.Snapshot;
import p369pu.InterfaceC10125n;
import p369pu.InterfaceC10126o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mn.b */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJQ\u0010\u0014\u001a\u00028\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e2\u0006\u0010\u000f\u001a\u00028\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u001a\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00028\u00010\u00122\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J[\u0010\u001a\u001a\u00028\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e2\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00028\u00012\u001e\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00010\u00192\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u008d\u0001\u0010#\u001a\u00028\u0003\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u001c\"\u0004\b\u0003\u0010\u001d2\u0006\u0010\u001e\u001a\u00028\u00002\u0006\u0010\u001f\u001a\u00028\u00012\u0018\u0010!\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020 22\u0010\u0013\u001a.\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010\"\u0012\u0004\u0012\u00028\u00030\u00192\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010$J=\u0010&\u001a\u0004\u0018\u00010\u0010\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u0018\u001a\u00028\u00002\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00100%2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010'Ji\u0010)\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010\"\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u001c*\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010\"2\u001a\u0010(\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010\"H\u0002¢\u0006\u0004\b)\u0010*R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010+¨\u0006,"}, m29992d2 = {"Lmn/b;", "Lln/t;", BuildConfig.FLAVOR, "interceptors", "<init>", "(Ljava/util/List;)V", "Lav/p0;", "workflowScope", "Lln/t$c;", "session", BuildConfig.FLAVOR, "c", "(Lav/p0;Lln/t$c;)V", "P", "S", "props", "Lln/i;", "snapshot", "Lkotlin/Function2;", "proceed", "a", "(Ljava/lang/Object;Lln/i;Lkotlin/jvm/functions/Function2;Lln/t$c;)Ljava/lang/Object;", "old", "new", "state", "Lkotlin/Function3;", "d", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lpu/n;Lln/t$c;)Ljava/lang/Object;", "O", "R", "renderProps", "renderState", "Lln/a;", "context", "Lln/t$b;", "b", "(Ljava/lang/Object;Ljava/lang/Object;Lln/a;Lpu/n;Lln/t$c;)Ljava/lang/Object;", "Lkotlin/Function1;", "e", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lln/t$c;)Lln/i;", "inner", "g", "(Lln/t$b;Lln/t$b;)Lln/t$b;", "Ljava/util/List;", "wf1-workflow-runtime"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C8115b implements InterfaceC7638t {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC7638t> interceptors;

    /* JADX INFO: Add missing generic type declarations: [P, S] */
    /* JADX INFO: renamed from: mn.b$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m29992d2 = {"P", "S", "props", "Lln/i;", "snapshot", "a", "(Ljava/lang/Object;Lln/i;)Ljava/lang/Object;"}, m29993k = 3, m29994mv = {1, 6, 0})
    public static final class a<P, S> extends AbstractC7267m implements Function2<P, Snapshot, S> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC7638t f30320i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function2<P, Snapshot, S> f30321j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC7638t.c f30322k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC7638t interfaceC7638t, Function2<? super P, ? super Snapshot, ? extends S> function2, InterfaceC7638t.c cVar) {
            super(2);
            this.f30320i = interfaceC7638t;
            this.f30321j = function2;
            this.f30322k = cVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final S invoke(P p8, @Nullable Snapshot snapshot) {
            return (S) this.f30320i.mo31547a(p8, snapshot, this.f30321j, this.f30322k);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [P, S] */
    /* JADX INFO: renamed from: mn.b$b */
    @Metadata(m29991d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0003\u001a\u0002H\u00022\u0006\u0010\u0004\u001a\u0002H\u00022\u0006\u0010\u0005\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m29992d2 = {"<anonymous>", "S", "P", "old", "new", "state", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m29993k = 3, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class b<P, S> extends AbstractC7267m implements InterfaceC10125n<P, P, S, S> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC7638t f30323i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC10125n<P, P, S, S> f30324j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC7638t.c f30325k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC7638t interfaceC7638t, InterfaceC10125n<? super P, ? super P, ? super S, ? extends S> interfaceC10125n, InterfaceC7638t.c cVar) {
            super(3);
            this.f30323i = interfaceC7638t;
            this.f30324j = interfaceC10125n;
            this.f30325k = cVar;
        }

        @Override // p369pu.InterfaceC10125n
        public final S invoke(P p8, P p10, S s8) {
            return (S) this.f30323i.mo31550d(p8, p10, s8, this.f30324j, this.f30325k);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [P, R, S, O] */
    /* JADX INFO: renamed from: mn.b$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00028\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002\"\u0004\b\u0003\u0010\u00032\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u00012\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u0006H\n¢\u0006\u0004\b\b\u0010\t"}, m29992d2 = {"P", "S", "O", "R", "props", "state", "Lln/t$b;", "outerContextInterceptor", "a", "(Ljava/lang/Object;Ljava/lang/Object;Lln/t$b;)Ljava/lang/Object;"}, m29993k = 3, m29994mv = {1, 6, 0})
    public static final class c<O, P, R, S> extends AbstractC7267m implements InterfaceC10125n<P, S, InterfaceC7638t.b<P, S, O>, R> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC7638t f30326i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC7616a<P, S, O> f30327j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC7638t.c f30328k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C8115b f30329l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ InterfaceC10125n<P, S, InterfaceC7638t.b<P, S, O>, R> f30330m;

        /* JADX INFO: renamed from: mn.b$c$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00028\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002\"\u0004\b\u0003\u0010\u00032\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u00012\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u0006H\n¢\u0006\u0004\b\b\u0010\t"}, m29992d2 = {"P", "S", "O", "R", "p", "s", "Lln/t$b;", "innerContextInterceptor", "a", "(Ljava/lang/Object;Ljava/lang/Object;Lln/t$b;)Ljava/lang/Object;"}, m29993k = 3, m29994mv = {1, 6, 0})
        public static final class a extends AbstractC7267m implements InterfaceC10125n<P, S, InterfaceC7638t.b<P, S, O>, R> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C8115b f30331i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC7638t.b<P, S, O> f30332j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ InterfaceC10125n<P, S, InterfaceC7638t.b<P, S, O>, R> f30333k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(C8115b c8115b, InterfaceC7638t.b<P, S, O> bVar, InterfaceC10125n<? super P, ? super S, ? super InterfaceC7638t.b<P, S, O>, ? extends R> interfaceC10125n) {
                super(3);
                this.f30331i = c8115b;
                this.f30332j = bVar;
                this.f30333k = interfaceC10125n;
            }

            @Override // p369pu.InterfaceC10125n
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final R invoke(P p8, S s8, @Nullable InterfaceC7638t.b<P, S, O> bVar) {
                return this.f30333k.invoke(p8, s8, this.f30331i.m32966g(this.f30332j, bVar));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC7638t interfaceC7638t, InterfaceC7616a<? extends P, S, ? super O> interfaceC7616a, InterfaceC7638t.c cVar, C8115b c8115b, InterfaceC10125n<? super P, ? super S, ? super InterfaceC7638t.b<P, S, O>, ? extends R> interfaceC10125n) {
            super(3);
            this.f30326i = interfaceC7638t;
            this.f30327j = interfaceC7616a;
            this.f30328k = cVar;
            this.f30329l = c8115b;
            this.f30330m = interfaceC10125n;
        }

        @Override // p369pu.InterfaceC10125n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final R invoke(P p8, S s8, @Nullable InterfaceC7638t.b<P, S, O> bVar) {
            return (R) this.f30326i.mo31548b(p8, s8, this.f30327j, new a(this.f30329l, bVar, this.f30330m), this.f30328k);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: renamed from: mn.b$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"S", "state", "Lln/i;", "a", "(Ljava/lang/Object;)Lln/i;"}, m29993k = 3, m29994mv = {1, 6, 0})
    public static final class d<S> extends AbstractC7267m implements Function1<S, Snapshot> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC7638t f30334i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function1<S, Snapshot> f30335j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC7638t.c f30336k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(InterfaceC7638t interfaceC7638t, Function1<? super S, Snapshot> function1, InterfaceC7638t.c cVar) {
            super(1);
            this.f30334i = interfaceC7638t;
            this.f30335j = function1;
            this.f30336k = cVar;
        }

        @Override // p638kotlin.jvm.functions.Function1
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Snapshot invoke(S s8) {
            return this.f30334i.mo31551e(s8, this.f30335j, this.f30336k);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [P, S, O] */
    /* JADX INFO: renamed from: mn.b$e */
    @Metadata(m29991d1 = {"\u0000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0001JO\u0010\u0007\u001a\u00020\u00052\u0018\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00022$\u0010\u0006\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJÇ\u0001\u0010\u0013\u001a\u00028\u0005\"\u0004\b\u0003\u0010\t\"\u0004\b\u0004\u0010\n\"\u0004\b\u0005\u0010\u000b2\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\f2\u0006\u0010\u000e\u001a\u00028\u00032\u0006\u0010\u0010\u001a\u00020\u000f2$\u0010\u0011\u001a \u0012\u0004\u0012\u00028\u0004\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00020\u00042T\u0010\u0006\u001aP\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\f\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00020\u000f\u0012\"\u0012 \u0012\u0004\u0012\u00028\u0004\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00020\u0004\u0012\u0004\u0012\u00028\u00050\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014Jh\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u001c\u0010\u0017\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00042.\u0010\u0006\u001a*\u0012\u0004\u0012\u00020\u000f\u0012\u001a\u0012\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0004\u0012\u0004\u0012\u00020\u00050\u0018H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aR/\u0010 \u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00018\u0006¢\u0006\u0012\n\u0004\b\u0007\u0010\u001b\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001d\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006!"}, m29992d2 = {"mn/b$e", "Lln/t$b;", "Lln/r;", "action", "Lkotlin/Function1;", BuildConfig.FLAVOR, "proceed", "a", "(Lln/r;Lkotlin/jvm/functions/Function1;)V", "CP", "CO", "CR", "Lln/q;", "child", "childProps", BuildConfig.FLAVOR, "key", "handler", "Lkotlin/Function4;", "b", "(Lln/q;Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lpu/o;)Ljava/lang/Object;", "Leu/b;", BuildConfig.FLAVOR, "sideEffect", "Lkotlin/Function2;", "c", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "Lln/t$b;", "getOuter", "()Lln/t$b;", "getOuter$annotations", "()V", "outer", "wf1-workflow-runtime"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class e<O, P, S> implements InterfaceC7638t.b<P, S, O> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC7638t.b<P, S, O> outer;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC7638t.b<P, S, O> f30338b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC7638t.b<P, S, O> f30339c;

        /* JADX INFO: renamed from: mn.b$e$a */
        @Metadata(m29991d1 = {"\u0000\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m29992d2 = {"P", "S", "O", "Lln/r;", "interceptedAction", BuildConfig.FLAVOR, "a", "(Lln/r;)V"}, m29993k = 3, m29994mv = {1, 6, 0})
        public static final class a extends AbstractC7267m implements Function1<AbstractC7636r<? super P, S, ? extends O>, Unit> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC7638t.b<P, S, O> f30340i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Function1<AbstractC7636r<? super P, S, ? extends O>, Unit> f30341j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC7638t.b<P, S, O> bVar, Function1<? super AbstractC7636r<? super P, S, ? extends O>, Unit> function1) {
                super(1);
                this.f30340i = bVar;
                this.f30341j = function1;
            }

            /* JADX INFO: renamed from: a */
            public final void m32971a(@NotNull AbstractC7636r<? super P, S, ? extends O> interceptedAction) {
                Intrinsics.checkNotNullParameter(interceptedAction, "interceptedAction");
                this.f30340i.mo31604a(interceptedAction, this.f30341j);
            }

            @Override // p638kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                m32971a((AbstractC7636r) obj);
                return Unit.f28062a;
            }
        }

        /* JADX INFO: Add missing generic type declarations: [CO, CP, CR] */
        /* JADX INFO: renamed from: mn.b$e$b */
        @Metadata(m29991d1 = {"\u0000\u001e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u000e\u001a\u00028\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002\"\u0004\b\u0003\u0010\u0003\"\u0004\b\u0004\u0010\u0004\"\u0004\b\u0005\u0010\u00052\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00062\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\t2$\u0010\r\u001a \u0012\u0004\u0012\u00028\u0001\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\f0\u000bH\n¢\u0006\u0004\b\u000e\u0010\u000f"}, m29992d2 = {"CP", "CO", "CR", "P", "S", "O", "Lln/q;", "c", "p", BuildConfig.FLAVOR, "k", "Lkotlin/Function1;", "Lln/r;", "h", "a", "(Lln/q;Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;"}, m29993k = 3, m29994mv = {1, 6, 0})
        public static final class b<CO, CP, CR> extends AbstractC7267m implements InterfaceC10126o<InterfaceC7635q<? super CP, ? extends CO, ? extends CR>, CP, String, Function1<? super CO, ? extends AbstractC7636r<? super P, S, ? extends O>>, CR> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC7638t.b<P, S, O> f30342i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC10126o<InterfaceC7635q<? super CP, ? extends CO, ? extends CR>, CP, String, Function1<? super CO, ? extends AbstractC7636r<? super P, S, ? extends O>>, CR> f30343j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(InterfaceC7638t.b<P, S, O> bVar, InterfaceC10126o<? super InterfaceC7635q<? super CP, ? extends CO, ? extends CR>, ? super CP, ? super String, ? super Function1<? super CO, ? extends AbstractC7636r<? super P, S, ? extends O>>, ? extends CR> interfaceC10126o) {
                super(4);
                this.f30342i = bVar;
                this.f30343j = interfaceC10126o;
            }

            @Override // p369pu.InterfaceC10126o
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CR mo16603e(@NotNull InterfaceC7635q<? super CP, ? extends CO, ? extends CR> c10, CP cp2, @NotNull String k10, @NotNull Function1<? super CO, ? extends AbstractC7636r<? super P, S, ? extends O>> h10) {
                Intrinsics.checkNotNullParameter(c10, "c");
                Intrinsics.checkNotNullParameter(k10, "k");
                Intrinsics.checkNotNullParameter(h10, "h");
                return (CR) this.f30342i.mo31605b(c10, cp2, k10, h10, this.f30343j);
            }
        }

        /* JADX INFO: renamed from: mn.b$e$c */
        @Metadata(m29991d1 = {"\u0000\u001e\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\n\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u001c\u0010\t\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\n¢\u0006\u0004\b\n\u0010\u000b"}, m29992d2 = {"P", "S", "O", BuildConfig.FLAVOR, "iKey", "Lkotlin/Function1;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "iSideEffect", "a", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V"}, m29993k = 3, m29994mv = {1, 6, 0})
        public static final class c extends AbstractC7267m implements Function2<String, Function1<? super InterfaceC4681b<? super Unit>, ? extends Object>, Unit> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC7638t.b<P, S, O> f30344i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Function2<String, Function1<? super InterfaceC4681b<? super Unit>, ? extends Object>, Unit> f30345j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(InterfaceC7638t.b<P, S, O> bVar, Function2<? super String, ? super Function1<? super InterfaceC4681b<? super Unit>, ? extends Object>, Unit> function2) {
                super(2);
                this.f30344i = bVar;
                this.f30345j = function2;
            }

            /* JADX INFO: renamed from: a */
            public final void m32973a(@NotNull String iKey, @NotNull Function1<? super InterfaceC4681b<? super Unit>, ? extends Object> iSideEffect) {
                Intrinsics.checkNotNullParameter(iKey, "iKey");
                Intrinsics.checkNotNullParameter(iSideEffect, "iSideEffect");
                this.f30344i.mo31606c(iKey, iSideEffect, this.f30345j);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, Function1<? super InterfaceC4681b<? super Unit>, ? extends Object> function1) {
                m32973a(str, function1);
                return Unit.f28062a;
            }
        }

        public e(InterfaceC7638t.b<P, S, O> bVar, InterfaceC7638t.b<P, S, O> bVar2) {
            this.f30338b = bVar;
            this.f30339c = bVar2;
            Intrinsics.checkNotNull(bVar);
            this.outer = bVar;
        }

        @Override // p277ln.InterfaceC7638t.b
        /* JADX INFO: renamed from: a */
        public void mo31604a(@NotNull AbstractC7636r<? super P, S, ? extends O> action, @NotNull Function1<? super AbstractC7636r<? super P, S, ? extends O>, Unit> proceed) {
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(proceed, "proceed");
            this.outer.mo31604a(action, new a(this.f30339c, proceed));
        }

        @Override // p277ln.InterfaceC7638t.b
        /* JADX INFO: renamed from: b */
        public <CP, CO, CR> CR mo31605b(@NotNull InterfaceC7635q<? super CP, ? extends CO, ? extends CR> child, CP childProps, @NotNull String key, @NotNull Function1<? super CO, ? extends AbstractC7636r<? super P, S, ? extends O>> handler, @NotNull InterfaceC10126o<? super InterfaceC7635q<? super CP, ? extends CO, ? extends CR>, ? super CP, ? super String, ? super Function1<? super CO, ? extends AbstractC7636r<? super P, S, ? extends O>>, ? extends CR> proceed) {
            Intrinsics.checkNotNullParameter(child, "child");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(handler, "handler");
            Intrinsics.checkNotNullParameter(proceed, "proceed");
            return (CR) this.outer.mo31605b(child, childProps, key, handler, new b(this.f30339c, proceed));
        }

        @Override // p277ln.InterfaceC7638t.b
        /* JADX INFO: renamed from: c */
        public void mo31606c(@NotNull String key, @NotNull Function1<? super InterfaceC4681b<? super Unit>, ? extends Object> sideEffect, @NotNull Function2<? super String, ? super Function1<? super InterfaceC4681b<? super Unit>, ? extends Object>, Unit> proceed) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(sideEffect, "sideEffect");
            Intrinsics.checkNotNullParameter(proceed, "proceed");
            this.outer.mo31606c(key, sideEffect, new c(this.f30339c, proceed));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C8115b(@NotNull List<? extends InterfaceC7638t> interceptors) {
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        this.interceptors = interceptors;
    }

    @Override // p277ln.InterfaceC7638t
    /* JADX INFO: renamed from: a */
    public <P, S> S mo31547a(P props, @Nullable Snapshot snapshot, @NotNull Function2<? super P, ? super Snapshot, ? extends S> proceed, @NotNull InterfaceC7638t.c session) {
        Intrinsics.checkNotNullParameter(proceed, "proceed");
        Intrinsics.checkNotNullParameter(session, "session");
        List<InterfaceC7638t> list = this.interceptors;
        if (!list.isEmpty()) {
            ListIterator<InterfaceC7638t> listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                proceed = new a(listIterator.previous(), proceed, session);
            }
        }
        return proceed.invoke(props, snapshot);
    }

    @Override // p277ln.InterfaceC7638t
    /* JADX INFO: renamed from: b */
    public <P, S, O, R> R mo31548b(P renderProps, S renderState, @NotNull InterfaceC7616a<? extends P, S, ? super O> context, @NotNull InterfaceC10125n<? super P, ? super S, ? super InterfaceC7638t.b<P, S, O>, ? extends R> proceed, @NotNull InterfaceC7638t.c session) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(proceed, "proceed");
        Intrinsics.checkNotNullParameter(session, "session");
        List<InterfaceC7638t> list = this.interceptors;
        if (!list.isEmpty()) {
            ListIterator<InterfaceC7638t> listIterator = list.listIterator(list.size());
            InterfaceC10125n<? super P, ? super S, ? super InterfaceC7638t.b<P, S, O>, ? extends R> cVar = proceed;
            while (listIterator.hasPrevious()) {
                cVar = new c(listIterator.previous(), context, session, this, cVar);
            }
            proceed = cVar;
        }
        return proceed.invoke(renderProps, renderState, null);
    }

    @Override // p277ln.InterfaceC7638t
    /* JADX INFO: renamed from: c */
    public void mo31549c(@NotNull InterfaceC1021p0 workflowScope, @NotNull InterfaceC7638t.c session) {
        Intrinsics.checkNotNullParameter(workflowScope, "workflowScope");
        Intrinsics.checkNotNullParameter(session, "session");
        Iterator<T> it = this.interceptors.iterator();
        while (it.hasNext()) {
            ((InterfaceC7638t) it.next()).mo31549c(workflowScope, session);
        }
    }

    @Override // p277ln.InterfaceC7638t
    /* JADX INFO: renamed from: d */
    public <P, S> S mo31550d(P old, P p8, S state, @NotNull InterfaceC10125n<? super P, ? super P, ? super S, ? extends S> proceed, @NotNull InterfaceC7638t.c session) {
        Intrinsics.checkNotNullParameter(proceed, "proceed");
        Intrinsics.checkNotNullParameter(session, "session");
        List<InterfaceC7638t> list = this.interceptors;
        if (!list.isEmpty()) {
            ListIterator<InterfaceC7638t> listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                proceed = new b(listIterator.previous(), proceed, session);
            }
        }
        return proceed.invoke(old, p8, state);
    }

    @Override // p277ln.InterfaceC7638t
    @Nullable
    /* JADX INFO: renamed from: e */
    public <S> Snapshot mo31551e(S state, @NotNull Function1<? super S, Snapshot> proceed, @NotNull InterfaceC7638t.c session) {
        Intrinsics.checkNotNullParameter(proceed, "proceed");
        Intrinsics.checkNotNullParameter(session, "session");
        List<InterfaceC7638t> list = this.interceptors;
        if (!list.isEmpty()) {
            ListIterator<InterfaceC7638t> listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                proceed = new d(listIterator.previous(), proceed, session);
            }
        }
        return proceed.invoke(state);
    }

    /* JADX INFO: renamed from: g */
    public final <P, S, O> InterfaceC7638t.b<P, S, O> m32966g(InterfaceC7638t.b<P, S, O> bVar, InterfaceC7638t.b<P, S, O> bVar2) {
        if (bVar == null && bVar2 == null) {
            return null;
        }
        if (bVar == null) {
            return bVar2;
        }
        return bVar2 == null ? bVar : new e(bVar, bVar2);
    }
}
