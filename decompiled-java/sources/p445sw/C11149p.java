package p445sw;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6011h;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C1020p;
import p019av.InterfaceC1012n;
import p140fu.C5446b;
import p140fu.C5447c;
import p634zt.C13933d;
import p634zt.C13935e;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sw.p */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a$\u0010\u0003\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0003\u0010\u0004\u001a(\u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002H\u0087@¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001a\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00060\u0002H\u0087@¢\u0006\u0004\b\u0007\u0010\u0004\u001a&\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\t\u0010\u0004\u001a\u0014\u0010\f\u001a\u00020\u000b*\u00020\nH\u0080@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {BuildConfig.FLAVOR, "T", "Lsw/d;", "a", "(Lsw/d;Leu/b;)Ljava/lang/Object;", "b", BuildConfig.FLAVOR, "d", "Lsw/x;", "c", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "e", "(Ljava/lang/Throwable;Leu/b;)Ljava/lang/Object;", "retrofit"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C11149p {

    /* JADX INFO: renamed from: sw.p$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC11137d<T> f41261a;

        public a(InterfaceC11137d<T> interfaceC11137d) {
            this.f41261a = interfaceC11137d;
        }

        /* JADX INFO: renamed from: a */
        public final void m43871a(Throwable th2) {
            this.f41261a.cancel();
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
            m43871a(th2);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: sw.p$b */
    @Metadata(m29991d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000b\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"sw/p$b", "Lsw/f;", "Lsw/d;", "call", "Lsw/x;", Payload.RESPONSE, BuildConfig.FLAVOR, "b", "(Lsw/d;Lsw/x;)V", BuildConfig.FLAVOR, "t", "a", "(Lsw/d;Ljava/lang/Throwable;)V", "retrofit"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class b<T> implements InterfaceC11139f<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC1012n<T> f41262a;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC1012n<? super T> interfaceC1012n) {
            this.f41262a = interfaceC1012n;
        }

        @Override // p445sw.InterfaceC11139f
        /* JADX INFO: renamed from: a */
        public void mo654a(InterfaceC11137d<T> call, Throwable t8) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(t8, "t");
            InterfaceC1012n<T> interfaceC1012n = this.f41262a;
            C13946n.Companion companion = C13946n.INSTANCE;
            interfaceC1012n.resumeWith(C13946n.m52691b(C13947o.m52700a(t8)));
        }

        @Override // p445sw.InterfaceC11139f
        /* JADX INFO: renamed from: b */
        public void mo655b(InterfaceC11137d<T> call, C11157x<T> response) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            if (!response.m43927g()) {
                InterfaceC1012n<T> interfaceC1012n = this.f41262a;
                C13946n.Companion companion = C13946n.INSTANCE;
                interfaceC1012n.resumeWith(C13946n.m52691b(C13947o.m52700a(new C11146m(response))));
                return;
            }
            T tM43923a = response.m43923a();
            if (tM43923a != null) {
                this.f41262a.resumeWith(C13946n.m52691b(tM43923a));
                return;
            }
            Object objM34380k = call.mo21262h().m34380k(C11148o.class);
            Intrinsics.checkNotNull(objM34380k);
            C11148o c11148o = (C11148o) objM34380k;
            C13935e c13935e = new C13935e("Response from " + c11148o.m43865b().getName() + '.' + c11148o.m43864a().getName() + " was null but response body type was declared as non-null");
            InterfaceC1012n<T> interfaceC1012n2 = this.f41262a;
            C13946n.Companion companion2 = C13946n.INSTANCE;
            interfaceC1012n2.resumeWith(C13946n.m52691b(C13947o.m52700a(c13935e)));
        }
    }

    /* JADX INFO: renamed from: sw.p$c */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class c implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC11137d<T> f41263a;

        public c(InterfaceC11137d<T> interfaceC11137d) {
            this.f41263a = interfaceC11137d;
        }

        /* JADX INFO: renamed from: a */
        public final void m43872a(Throwable th2) {
            this.f41263a.cancel();
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
            m43872a(th2);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: sw.p$d */
    @Metadata(m29991d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001J/\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00022\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000b\u001a\u00020\u00062\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"sw/p$d", "Lsw/f;", "Lsw/d;", "call", "Lsw/x;", Payload.RESPONSE, BuildConfig.FLAVOR, "b", "(Lsw/d;Lsw/x;)V", BuildConfig.FLAVOR, "t", "a", "(Lsw/d;Ljava/lang/Throwable;)V", "retrofit"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class d<T> implements InterfaceC11139f<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC1012n<T> f41264a;

        /* JADX WARN: Multi-variable type inference failed */
        public d(InterfaceC1012n<? super T> interfaceC1012n) {
            this.f41264a = interfaceC1012n;
        }

        @Override // p445sw.InterfaceC11139f
        /* JADX INFO: renamed from: a */
        public void mo654a(InterfaceC11137d<T> call, Throwable t8) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(t8, "t");
            InterfaceC1012n<T> interfaceC1012n = this.f41264a;
            C13946n.Companion companion = C13946n.INSTANCE;
            interfaceC1012n.resumeWith(C13946n.m52691b(C13947o.m52700a(t8)));
        }

        @Override // p445sw.InterfaceC11139f
        /* JADX INFO: renamed from: b */
        public void mo655b(InterfaceC11137d<T> call, C11157x<T> response) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            if (response.m43927g()) {
                InterfaceC1012n<T> interfaceC1012n = this.f41264a;
                C13946n.Companion companion = C13946n.INSTANCE;
                interfaceC1012n.resumeWith(C13946n.m52691b(response.m43923a()));
            } else {
                InterfaceC1012n<T> interfaceC1012n2 = this.f41264a;
                C13946n.Companion companion2 = C13946n.INSTANCE;
                interfaceC1012n2.resumeWith(C13946n.m52691b(C13947o.m52700a(new C11146m(response))));
            }
        }
    }

    /* JADX INFO: renamed from: sw.p$e */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class e implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC11137d<T> f41265a;

        public e(InterfaceC11137d<T> interfaceC11137d) {
            this.f41265a = interfaceC11137d;
        }

        /* JADX INFO: renamed from: a */
        public final void m43873a(Throwable th2) {
            this.f41265a.cancel();
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
            m43873a(th2);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: sw.p$f */
    @Metadata(m29991d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000b\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"sw/p$f", "Lsw/f;", "Lsw/d;", "call", "Lsw/x;", Payload.RESPONSE, BuildConfig.FLAVOR, "b", "(Lsw/d;Lsw/x;)V", BuildConfig.FLAVOR, "t", "a", "(Lsw/d;Ljava/lang/Throwable;)V", "retrofit"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class f<T> implements InterfaceC11139f<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC1012n<C11157x<T>> f41266a;

        /* JADX WARN: Multi-variable type inference failed */
        public f(InterfaceC1012n<? super C11157x<T>> interfaceC1012n) {
            this.f41266a = interfaceC1012n;
        }

        @Override // p445sw.InterfaceC11139f
        /* JADX INFO: renamed from: a */
        public void mo654a(InterfaceC11137d<T> call, Throwable t8) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(t8, "t");
            InterfaceC1012n<C11157x<T>> interfaceC1012n = this.f41266a;
            C13946n.Companion companion = C13946n.INSTANCE;
            interfaceC1012n.resumeWith(C13946n.m52691b(C13947o.m52700a(t8)));
        }

        @Override // p445sw.InterfaceC11139f
        /* JADX INFO: renamed from: b */
        public void mo655b(InterfaceC11137d<T> call, C11157x<T> response) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            this.f41266a.resumeWith(C13946n.m52691b(response));
        }
    }

    /* JADX INFO: renamed from: sw.p$g */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "retrofit2.KotlinExtensions", m26366f = "KotlinExtensions.kt", m26367l = {119}, m26368m = "suspendAndThrow")
    public static final class g extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f41267t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f41268u;

        /* JADX INFO: renamed from: v */
        public int f41269v;

        public g(InterfaceC4681b<? super g> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f41268u = obj;
            this.f41269v |= Integer.MIN_VALUE;
            return C11149p.m43870e(null, this);
        }
    }

    /* JADX INFO: renamed from: sw.p$h */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class h implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4681b<?> f41270a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Throwable f41271b;

        public h(InterfaceC4681b<?> interfaceC4681b, Throwable th2) {
            this.f41270a = interfaceC4681b;
            this.f41271b = th2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            InterfaceC4681b interfaceC4681bM24841c = C5446b.m24841c(this.f41270a);
            C13946n.Companion companion = C13946n.INSTANCE;
            interfaceC4681bM24841c.resumeWith(C13946n.m52691b(C13947o.m52700a(this.f41271b)));
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static final <T> Object m43866a(@NotNull InterfaceC11137d<T> interfaceC11137d, @NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        C1020p c1020p = new C1020p(C5446b.m24841c(interfaceC4681b), 1);
        c1020p.m5884G();
        c1020p.mo5842j(new a(interfaceC11137d));
        interfaceC11137d.mo21261L(new b(c1020p));
        Object objM5908y = c1020p.m5908y();
        if (objM5908y == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM5908y;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static final <T> Object m43867b(@NotNull InterfaceC11137d<T> interfaceC11137d, @NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        C1020p c1020p = new C1020p(C5446b.m24841c(interfaceC4681b), 1);
        c1020p.m5884G();
        c1020p.mo5842j(new c(interfaceC11137d));
        interfaceC11137d.mo21261L(new d(c1020p));
        Object objM5908y = c1020p.m5908y();
        if (objM5908y == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM5908y;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public static final <T> Object m43868c(@NotNull InterfaceC11137d<T> interfaceC11137d, @NotNull InterfaceC4681b<? super C11157x<T>> interfaceC4681b) {
        C1020p c1020p = new C1020p(C5446b.m24841c(interfaceC4681b), 1);
        c1020p.m5884G();
        c1020p.mo5842j(new e(interfaceC11137d));
        interfaceC11137d.mo21261L(new f(c1020p));
        Object objM5908y = c1020p.m5908y();
        if (objM5908y == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM5908y;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public static final Object m43869d(@NotNull InterfaceC11137d<Unit> interfaceC11137d, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Intrinsics.m30302d(interfaceC11137d, "null cannot be cast to non-null type retrofit2.Call<kotlin.Unit?>");
        return m43867b(interfaceC11137d, interfaceC4681b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: e */
    public static final Object m43870e(@NotNull Throwable th2, @NotNull InterfaceC4681b<?> interfaceC4681b) {
        g gVar;
        if (interfaceC4681b instanceof g) {
            gVar = (g) interfaceC4681b;
            int i10 = gVar.f41269v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f41269v = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(interfaceC4681b);
            }
        } else {
            gVar = new g(interfaceC4681b);
        }
        Object obj = gVar.f41268u;
        Object objM24843e = C5447c.m24843e();
        int i11 = gVar.f41269v;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            gVar.f41267t = th2;
            gVar.f41269v = 1;
            C0979g1.m5661a().mo4963I(gVar.getContext(), new h(gVar, th2));
            Object objM24843e2 = C5447c.m24843e();
            if (objM24843e2 == C5447c.m24843e()) {
                C6011h.m26375c(gVar);
            }
            if (objM24843e2 == objM24843e) {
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
}
