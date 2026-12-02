package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6011h;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5446b;
import p140fu.C5447c;
import p634zt.C13933d;
import p634zt.C13944l;
import p634zt.C13947o;
import p635zu.EnumC13960b;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.coroutines.InterfaceC7241d;
import p638kotlin.time.C7321a;
import p638kotlin.time.C7322b;

/* JADX INFO: renamed from: av.z0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0010\u0010\u0001\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\n\u0010\u0007\u001a\u0013\u0010\u000b\u001a\u00020\u0003*\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u0018\u0010\u0011\u001a\u00020\u000e*\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m29992d2 = {BuildConfig.FLAVOR, "a", "(Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "timeMillis", BuildConfig.FLAVOR, "b", "(JLeu/b;)Ljava/lang/Object;", "Lkotlin/time/a;", "duration", "c", "e", "(J)J", "Lkotlin/coroutines/CoroutineContext;", "Lav/y0;", "d", "(Lkotlin/coroutines/CoroutineContext;)Lav/y0;", "delay", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C1061z0 {

    /* JADX INFO: renamed from: av.z0$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.DelayKt", m26366f = "Delay.kt", m26367l = {160}, m26368m = "awaitCancellation")
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public /* synthetic */ Object f4447t;

        /* JADX INFO: renamed from: u */
        public int f4448u;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f4447t = obj;
            this.f4448u |= Integer.MIN_VALUE;
            return C1061z0.m5963a(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final Object m5963a(@NotNull InterfaceC4681b<?> interfaceC4681b) {
        a aVar;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f4448u;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f4448u = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC4681b);
            }
        } else {
            aVar = new a(interfaceC4681b);
        }
        Object obj = aVar.f4447t;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f4448u;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            aVar.f4448u = 1;
            C1020p c1020p = new C1020p(C5446b.m24841c(aVar), 1);
            c1020p.m5884G();
            Object objM5908y = c1020p.m5908y();
            if (objM5908y == C5447c.m24843e()) {
                C6011h.m26375c(aVar);
            }
            if (objM5908y == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
        }
        throw new C13933d();
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static final Object m5964b(long j10, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        if (j10 <= 0) {
            return Unit.f28062a;
        }
        C1020p c1020p = new C1020p(C5446b.m24841c(interfaceC4681b), 1);
        c1020p.m5884G();
        if (j10 < Long.MAX_VALUE) {
            m5966d(c1020p.getContext()).mo5853A(j10, c1020p);
        }
        Object objM5908y = c1020p.m5908y();
        if (objM5908y == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM5908y == C5447c.m24843e() ? objM5908y : Unit.f28062a;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public static final Object m5965c(long j10, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM5964b = m5964b(m5967e(j10), interfaceC4681b);
        return objM5964b == C5447c.m24843e() ? objM5964b : Unit.f28062a;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final InterfaceC1057y0 m5966d(@NotNull CoroutineContext coroutineContext) {
        CoroutineContext.Element element = coroutineContext.get(InterfaceC7241d.INSTANCE);
        InterfaceC1057y0 interfaceC1057y0 = element instanceof InterfaceC1057y0 ? (InterfaceC1057y0) element : null;
        return interfaceC1057y0 == null ? C1045v0.m5948a() : interfaceC1057y0;
    }

    /* JADX INFO: renamed from: e */
    public static final long m5967e(long j10) {
        boolean zM30653K = C7321a.m30653K(j10);
        if (zM30653K) {
            return C7321a.m30676w(C7321a.m30655M(j10, C7322b.m30700q(999999L, EnumC13960b.NANOSECONDS)));
        }
        if (zM30653K) {
            throw new C13944l();
        }
        return 0L;
    }
}
