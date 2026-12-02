package p231jv;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p019av.C1061z0;
import p369pu.InterfaceC10125n;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.internal.C7260h0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: jv.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0017\u0010\u0013\u001a\u00020\u000e8F¢\u0006\f\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, m29992d2 = {"Ljv/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "timeMillis", "<init>", "(J)V", "Ljv/l;", "select", "ignoredParam", BuildConfig.FLAVOR, "d", "(Ljv/l;Ljava/lang/Object;)V", "a", "J", "Ljv/f;", "c", "()Ljv/f;", "getSelectClause$annotations", "()V", "selectClause", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6922b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long timeMillis;

    /* JADX INFO: renamed from: jv.b$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public /* synthetic */ class a extends C7265k implements InterfaceC10125n<C6922b, InterfaceC6932l<?>, Object, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f27320a = new a();

        public a() {
            super(3, C6922b.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m29039d(C6922b c6922b, InterfaceC6932l<?> interfaceC6932l, Object obj) {
            c6922b.m29038d(interfaceC6932l, obj);
        }

        @Override // p369pu.InterfaceC10125n
        public /* bridge */ /* synthetic */ Unit invoke(C6922b c6922b, InterfaceC6932l<?> interfaceC6932l, Object obj) {
            m29039d(c6922b, interfaceC6932l, obj);
            return Unit.f28062a;
        }
    }

    public C6922b(long j10) {
        this.timeMillis = j10;
    }

    /* JADX INFO: renamed from: e */
    public static final void m29036e(InterfaceC6932l interfaceC6932l, C6922b c6922b) {
        interfaceC6932l.mo29060f(c6922b, Unit.f28062a);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final InterfaceC6926f m29037c() {
        a aVar = a.f27320a;
        Intrinsics.m30302d(aVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        return new C6927g(this, (InterfaceC10125n) C7260h0.m30364e(aVar, 3), null, 4, null);
    }

    /* JADX INFO: renamed from: d */
    public final void m29038d(final InterfaceC6932l<?> select, Object ignoredParam) {
        if (this.timeMillis <= 0) {
            select.mo29059e(Unit.f28062a);
            return;
        }
        Runnable runnable = new Runnable() { // from class: jv.a
            @Override // java.lang.Runnable
            public final void run() {
                C6922b.m29036e(select, this);
            }
        };
        Intrinsics.m30302d(select, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        C6931k c6931k = (C6931k) select;
        CoroutineContext context = c6931k.getContext();
        c6931k.m29064n(C1061z0.m5966d(context).mo5867g(this.timeMillis, runnable, context));
    }
}
