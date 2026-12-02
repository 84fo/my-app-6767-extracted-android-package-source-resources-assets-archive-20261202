package p277ln;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p575xu.InterfaceC12979m;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ln.p */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012 \u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u00022\u00020\u0006B\u0017\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0017\u001a\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018JO\u0010\u001d\u001a\u00020\u00052\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u001a\u001a\u00020\u00042(\u0010\u001c\u001a$0\u001bR \u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010*\u001a\u00020&8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)¨\u0006+"}, m29992d2 = {"Lln/p;", "OutputT", "Lln/k;", "Lln/o;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lln/c;", "Lxu/m;", "workerType", BuildConfig.FLAVOR, "key", "<init>", "(Lxu/m;Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "props", "Lln/i;", "snapshot", "i", "(Lln/o;Lln/i;)Ljava/lang/Integer;", "old", "new", "state", "j", "(Lln/o;Lln/o;I)Ljava/lang/Integer;", "renderProps", "renderState", "Lln/k$a;", "context", "k", "(Lln/o;ILln/k$a;)V", "l", "(I)Lln/i;", "Lxu/m;", "getWorkerType", "()Lxu/m;", "b", "Ljava/lang/String;", "Lln/s;", "c", "Lln/s;", "()Lln/s;", "realIdentifier", "wf1-workflow-core"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C7634p<OutputT> extends AbstractC7629k<InterfaceC7633o<? extends OutputT>, Integer, OutputT, Unit> implements InterfaceC7620c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC12979m workerType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String key;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C7637s realIdentifier;

    /* JADX INFO: renamed from: ln.p$a */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"OutputT", "Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {1, 6, 0})
    @InterfaceC6009f(m26365c = "com.squareup.workflow1.WorkerWorkflow$render$1", m26366f = "WorkerWorkflow.kt", m26367l = {57}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f29101t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ InterfaceC7633o<OutputT> f29102u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C7634p<OutputT> f29103v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ AbstractC7629k<InterfaceC7633o<? extends OutputT>, Integer, OutputT, Unit>.a f29104w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC7633o<? extends OutputT> interfaceC7633o, C7634p<OutputT> c7634p, AbstractC7629k<? super InterfaceC7633o<? extends OutputT>, Integer, ? extends OutputT, Unit>.a aVar, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f29102u = interfaceC7633o;
            this.f29103v = c7634p;
            this.f29104w = aVar;
        }

        @Override // gu.AbstractC6004a
        @NotNull
        public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
            return new a(this.f29102u, this.f29103v, this.f29104w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull InterfaceC1021p0 interfaceC1021p0, @Nullable InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f29101t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC7633o<OutputT> interfaceC7633o = this.f29102u;
                String str = this.f29103v.key;
                InterfaceC7626h<AbstractC7636r<? super InterfaceC7633o<? extends OutputT>, Integer, ? extends OutputT>> interfaceC7626hMo31523d = this.f29104w.mo31523d();
                this.f29101t = 1;
                if (C7641w.m31622k(interfaceC7633o, str, interfaceC7626hMo31523d, this) == objM24843e) {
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

    public C7634p(@NotNull InterfaceC12979m workerType, @NotNull String key) {
        Intrinsics.checkNotNullParameter(workerType, "workerType");
        Intrinsics.checkNotNullParameter(key, "key");
        this.workerType = workerType;
        this.key = key;
        this.realIdentifier = C7641w.m31625n(workerType);
    }

    @Override // p277ln.InterfaceC7620c
    @NotNull
    /* JADX INFO: renamed from: a */
    public String mo31536a() {
        return Intrinsics.m30310l("worker ", this.workerType);
    }

    @Override // p277ln.InterfaceC7620c
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public C7637s getRealIdentifier() {
        return this.realIdentifier;
    }

    @Override // p277ln.AbstractC7629k
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ Integer mo31568e(Object obj, Object obj2, Integer num) {
        return m31582j((InterfaceC7633o) obj, (InterfaceC7633o) obj2, num.intValue());
    }

    @Override // p277ln.AbstractC7629k
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ Unit mo22136f(Object obj, Integer num, AbstractC7629k.a aVar) {
        m31583k((InterfaceC7633o) obj, num.intValue(), aVar);
        return Unit.f28062a;
    }

    @Override // p277ln.AbstractC7629k
    /* JADX INFO: renamed from: g */
    public /* bridge */ /* synthetic */ Snapshot mo22137g(Integer num) {
        return m31584l(num.intValue());
    }

    @Override // p277ln.AbstractC7629k
    @NotNull
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Integer mo22135d(@NotNull InterfaceC7633o<? extends OutputT> props, @Nullable Snapshot snapshot) {
        Intrinsics.checkNotNullParameter(props, "props");
        return 0;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public Integer m31582j(@NotNull InterfaceC7633o<? extends OutputT> old, @NotNull InterfaceC7633o<? extends OutputT> interfaceC7633o, int state) {
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(interfaceC7633o, "new");
        if (!old.mo16662a(interfaceC7633o)) {
            state++;
        }
        return Integer.valueOf(state);
    }

    /* JADX INFO: renamed from: k */
    public void m31583k(@NotNull InterfaceC7633o<? extends OutputT> renderProps, int renderState, @NotNull AbstractC7629k<? super InterfaceC7633o<? extends OutputT>, Integer, ? extends OutputT, Unit>.a context) {
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(context, "context");
        context.mo31521b(String.valueOf(renderState), new a(renderProps, this, context, null));
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    public Snapshot m31584l(int state) {
        return null;
    }
}
