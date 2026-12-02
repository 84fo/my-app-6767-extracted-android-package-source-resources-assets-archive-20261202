package p231jv;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0997k;
import p019av.C1020p;
import p019av.C1025q0;
import p019av.EnumC1029r0;
import p019av.InterfaceC1021p0;
import p140fu.C5446b;
import p140fu.C5447c;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: jv.e */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0001¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Ljv/e;", "R", "Ljv/k;", "Leu/b;", "uCont", "<init>", "(Leu/b;)V", BuildConfig.FLAVOR, "B", "()Ljava/lang/Object;", BuildConfig.FLAVOR, "e", BuildConfig.FLAVOR, "C", "(Ljava/lang/Throwable;)V", "Lav/p;", "g", "Lav/p;", "cont", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6925e<R> extends C6931k<R> {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C1020p<R> cont;

    /* JADX INFO: renamed from: jv.e$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.selects.SelectBuilderImpl$getResult$1", m26366f = "SelectOld.kt", m26367l = {39}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f27322t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ C6925e<R> f27323u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C6925e<R> c6925e, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f27323u = c6925e;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new a(this.f27323u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f27322t;
            try {
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    C6925e<R> c6925e = this.f27323u;
                    this.f27322t = 1;
                    obj = c6925e.m29065o(this);
                    if (obj == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                C6934n.m29091c(this.f27323u.cont, obj);
                return Unit.f28062a;
            } catch (Throwable th2) {
                C6934n.m29092d(this.f27323u.cont, th2);
                return Unit.f28062a;
            }
        }
    }

    public C6925e(@NotNull InterfaceC4681b<? super R> interfaceC4681b) {
        super(interfaceC4681b.getContext());
        this.cont = new C1020p<>(C5446b.m24841c(interfaceC4681b), 1);
    }

    @Nullable
    /* JADX INFO: renamed from: B */
    public final Object m29045B() {
        if (this.cont.mo5840d()) {
            return this.cont.m5908y();
        }
        C0997k.m5804d(C1025q0.m5911a(getContext()), null, EnumC1029r0.UNDISPATCHED, new a(this, null), 1, null);
        return this.cont.m5908y();
    }

    /* JADX INFO: renamed from: C */
    public final void m29046C(@NotNull Throwable e10) {
        C1020p<R> c1020p = this.cont;
        C13946n.Companion companion = C13946n.INSTANCE;
        c1020p.resumeWith(C13946n.m52691b(C13947o.m52700a(e10)));
    }
}
