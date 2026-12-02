package p124f7;

import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0714r;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6011h;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C1020p;
import p019av.InterfaceC1012n;
import p140fu.C5446b;
import p140fu.C5447c;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f7.s */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0080@¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Landroidx/lifecycle/l;", BuildConfig.FLAVOR, "a", "(Landroidx/lifecycle/l;Leu/b;)Ljava/lang/Object;", "Landroidx/lifecycle/r;", "observer", "b", "(Landroidx/lifecycle/l;Landroidx/lifecycle/r;)V", "coil-core_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4970s {

    /* JADX INFO: renamed from: f7.s$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "coil3.util.LifecyclesKt", m26366f = "lifecycles.kt", m26367l = {42}, m26368m = "awaitStarted")
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f20144t;

        /* JADX INFO: renamed from: u */
        public Object f20145u;

        /* JADX INFO: renamed from: v */
        public int f20146v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f20147w;

        /* JADX INFO: renamed from: x */
        public int f20148x;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f20147w = obj;
            this.f20148x |= Integer.MIN_VALUE;
            return C4970s.m23784a(null, this);
        }
    }

    /* JADX INFO: renamed from: f7.s$b */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"f7/s$b", "Landroidx/lifecycle/f;", "Landroidx/lifecycle/s;", "owner", BuildConfig.FLAVOR, "onStart", "(Landroidx/lifecycle/s;)V", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b implements InterfaceC0690f {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC1012n<Unit> f20149a;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC1012n<? super Unit> interfaceC1012n) {
            this.f20149a = interfaceC1012n;
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onStart(InterfaceC0716s owner) {
            InterfaceC1012n<Unit> interfaceC1012n = this.f20149a;
            C13946n.Companion companion = C13946n.INSTANCE;
            interfaceC1012n.resumeWith(C13946n.m52691b(Unit.f28062a));
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0095  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, f7.s$b, java.lang.Object] */
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final Object m23784a(@NotNull AbstractC0702l abstractC0702l, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) throws Throwable {
        a aVar;
        AbstractC0702l abstractC0702l2;
        C7250c0 c7250c0;
        Throwable th2;
        InterfaceC0714r interfaceC0714r;
        InterfaceC0714r interfaceC0714r2;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f20148x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f20148x = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC4681b);
            }
        } else {
            aVar = new a(interfaceC4681b);
        }
        Object obj = aVar.f20147w;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f20148x;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c7250c0 = (C7250c0) aVar.f20145u;
            abstractC0702l2 = (AbstractC0702l) aVar.f20144t;
            try {
                C13947o.m52701b(obj);
                interfaceC0714r2 = (InterfaceC0714r) c7250c0.f28156a;
                if (interfaceC0714r2 != null) {
                    abstractC0702l2.mo3681d(interfaceC0714r2);
                }
                return Unit.f28062a;
            } catch (Throwable th3) {
                th2 = th3;
                interfaceC0714r = (InterfaceC0714r) c7250c0.f28156a;
                if (interfaceC0714r != null) {
                    abstractC0702l2.mo3681d(interfaceC0714r);
                }
                throw th2;
            }
        }
        C13947o.m52701b(obj);
        if (abstractC0702l.getState().m3688b(AbstractC0702l.b.STARTED)) {
            return Unit.f28062a;
        }
        C7250c0 c7250c1 = new C7250c0();
        try {
            aVar.f20144t = abstractC0702l;
            aVar.f20145u = c7250c1;
            aVar.f20146v = 0;
            aVar.f20148x = 1;
            C1020p c1020p = new C1020p(C5446b.m24841c(aVar), 1);
            c1020p.m5884G();
            ?? bVar = new b(c1020p);
            c7250c1.f28156a = bVar;
            Intrinsics.checkNotNull(bVar);
            abstractC0702l.mo3678a((InterfaceC0714r) bVar);
            Object objM5908y = c1020p.m5908y();
            if (objM5908y == C5447c.m24843e()) {
                C6011h.m26375c(aVar);
            }
            if (objM5908y == objM24843e) {
                return objM24843e;
            }
            abstractC0702l2 = abstractC0702l;
            c7250c0 = c7250c1;
            interfaceC0714r2 = (InterfaceC0714r) c7250c0.f28156a;
            if (interfaceC0714r2 != null) {
                abstractC0702l2.mo3681d(interfaceC0714r2);
            }
            return Unit.f28062a;
        } catch (Throwable th4) {
            abstractC0702l2 = abstractC0702l;
            c7250c0 = c7250c1;
            th2 = th4;
            interfaceC0714r = (InterfaceC0714r) c7250c0.f28156a;
            if (interfaceC0714r != null) {
                abstractC0702l2.mo3681d(interfaceC0714r);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m23785b(@NotNull AbstractC0702l abstractC0702l, @NotNull InterfaceC0714r interfaceC0714r) {
        abstractC0702l.mo3681d(interfaceC0714r);
        abstractC0702l.mo3678a(interfaceC0714r);
    }
}
