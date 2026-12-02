package nr;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import ls.InterfaceC7689j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C0981g3;
import p019av.InterfaceC1021p0;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p277ln.InterfaceC7633o;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nr.b */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\fB\u001b\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00020\u000b2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m29992d2 = {"Lnr/b;", "Lln/o;", "Lnr/d$b;", "Lls/j;", "Lnr/d;", "snaClient", BuildConfig.FLAVOR, "timeoutSeconds", "<init>", "(Lnr/d;I)V", "otherWorker", BuildConfig.FLAVOR, "a", "(Lln/o;)Z", "Ldv/h;", "run", "()Ldv/h;", "b", "Lnr/d;", "c", "I", "sna_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9019b implements InterfaceC7633o<InterfaceC9021d.b>, InterfaceC7689j<InterfaceC9021d.b> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final InterfaceC9021d snaClient;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int timeoutSeconds;

    /* JADX INFO: renamed from: nr.b$a */
    @Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"Lnr/b$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "applicationContext", "Lnr/a;", "config", BuildConfig.FLAVOR, "timeoutSeconds", "Lnr/b;", "a", "(Landroid/content/Context;Lnr/a;I)Lnr/b;", "sna_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a {
        @NotNull
        /* JADX INFO: renamed from: a */
        public final C9019b m36904a(@NotNull Context applicationContext, @NotNull SilentNetworkAuthConfig config, int timeoutSeconds) {
            Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
            Intrinsics.checkNotNullParameter(config, "config");
            return new C9019b(C9023f.f34445a.m36917a(applicationContext, config), timeoutSeconds);
        }
    }

    /* JADX INFO: renamed from: nr.b$b */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ldv/i;", "Lnr/d$b;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.sna.SilentNetworkAuthWorker$run$1", m26366f = "SilentNetworkAuthWorker.kt", m26367l = {24, 33, 39}, m26368m = "invokeSuspend")
    public static final class b extends AbstractC6016m implements Function2<InterfaceC3922i<? super InterfaceC9021d.b>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f34426t;

        /* JADX INFO: renamed from: u */
        public Object f34427u;

        /* JADX INFO: renamed from: v */
        public int f34428v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f34429w;

        /* JADX INFO: renamed from: nr.b$b$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", "Lnr/d$b;", "<anonymous>", "(Lav/p0;)Lnr/d$b;"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.sna.SilentNetworkAuthWorker$run$1$response$1", m26366f = "SilentNetworkAuthWorker.kt", m26367l = {}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super InterfaceC9021d.b>, Object> {

            /* JADX INFO: renamed from: t */
            public int f34431t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ InterfaceC9021d f34432u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC9021d interfaceC9021d, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f34432u = interfaceC9021d;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f34432u, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super InterfaceC9021d.b> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C5447c.m24843e();
                if (this.f34431t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return this.f34432u.m36909a();
            }
        }

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            b bVar = C9019b.this.new b(interfaceC4681b);
            bVar.f34429w = obj;
            return bVar;
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0091  */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0066, code lost:
        
            if (r0.emit(r10, r9) == r1) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x00d0, code lost:
        
            if (r0.emit(r10, r9) == r1) goto L27;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:24:0x0091, please report this as an issue */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            InterfaceC9021d interfaceC9021d;
            Object error;
            InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f34429w;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f34428v;
            if (i10 != 0) {
                if (i10 == 1) {
                    C13947o.m52701b(obj);
                    return Unit.f28062a;
                }
                if (i10 == 2) {
                    interfaceC9021d = (InterfaceC9021d) this.f34426t;
                    C13947o.m52701b(obj);
                    error = (InterfaceC9021d.b) obj;
                    if (error == null) {
                        error = new InterfaceC9021d.b.Error(EnumC9022e.TimeoutError.getKey(), "SNA timed out after " + C9019b.this.timeoutSeconds + "s");
                    }
                    this.f34429w = C6015l.m26378a(interfaceC3922i);
                    this.f34426t = C6015l.m26378a(interfaceC9021d);
                    this.f34427u = C6015l.m26378a(error);
                    this.f34428v = 3;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                return Unit.f28062a;
            }
            C13947o.m52701b(obj);
            interfaceC9021d = C9019b.this.snaClient;
            if (interfaceC9021d == null) {
                EnumC9022e enumC9022e = EnumC9022e.IntegrationError;
                InterfaceC9021d.b.Error error2 = new InterfaceC9021d.b.Error(enumC9022e.getKey(), enumC9022e.getMessage());
                this.f34429w = C6015l.m26378a(interfaceC3922i);
                this.f34426t = C6015l.m26378a(interfaceC9021d);
                this.f34428v = 1;
            } else {
                long j10 = ((long) C9019b.this.timeoutSeconds) * 1000;
                a aVar = new a(interfaceC9021d, null);
                this.f34429w = interfaceC3922i;
                this.f34426t = C6015l.m26378a(interfaceC9021d);
                this.f34428v = 2;
                obj = C0981g3.m5682e(j10, aVar, this);
                if (obj != objM24843e) {
                    error = (InterfaceC9021d.b) obj;
                    if (error == null) {
                        error = new InterfaceC9021d.b.Error(EnumC9022e.TimeoutError.getKey(), "SNA timed out after " + C9019b.this.timeoutSeconds + "s");
                    }
                    this.f34429w = C6015l.m26378a(interfaceC3922i);
                    this.f34426t = C6015l.m26378a(interfaceC9021d);
                    this.f34427u = C6015l.m26378a(error);
                    this.f34428v = 3;
                }
            }
            return objM24843e;
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super InterfaceC9021d.b> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public C9019b(@Nullable InterfaceC9021d interfaceC9021d, int i10) {
        this.snaClient = interfaceC9021d;
        this.timeoutSeconds = i10;
    }

    @Override // p277ln.InterfaceC7633o
    /* JADX INFO: renamed from: a */
    public boolean mo16662a(@NotNull InterfaceC7633o<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        return otherWorker instanceof C9019b;
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: b */
    public boolean mo16663b(@NotNull InterfaceC7689j<?> interfaceC7689j) {
        return super.mo16663b(interfaceC7689j);
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: c */
    public boolean mo16664c(@NotNull InterfaceC7689j<?> interfaceC7689j) {
        return super.mo16664c(interfaceC7689j);
    }

    @Override // p277ln.InterfaceC7633o, ls.InterfaceC7689j
    @NotNull
    public InterfaceC3920h<InterfaceC9021d.b> run() {
        return C3924j.m20024y(C3924j.m20022w(new b(null)), C0979g1.m5661a());
    }
}
