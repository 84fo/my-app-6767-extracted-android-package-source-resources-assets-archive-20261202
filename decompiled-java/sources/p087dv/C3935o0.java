package p087dv;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import p140fu.C5447c;
import p634zt.C13933d;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7279y;

/* JADX INFO: renamed from: dv.o0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Ldv/o0;", "Ldv/m0;", "<init>", "()V", "Ldv/p0;", BuildConfig.FLAVOR, "subscriptionCount", "Ldv/h;", "Ldv/k0;", "a", "(Ldv/p0;)Ldv/h;", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C3935o0 implements InterfaceC3931m0 {

    /* JADX INFO: renamed from: dv.o0$a */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ldv/i;", "Ldv/k0;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.StartedLazily$command$1", m26366f = "SharingStarted.kt", m26367l = {151}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC3922i<? super EnumC3927k0>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f16585t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f16586u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ InterfaceC3937p0<Integer> f16587v;

        /* JADX INFO: renamed from: dv.o0$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
        public static final class C14045a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C7279y f16588a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC3922i<EnumC3927k0> f16589b;

            /* JADX INFO: renamed from: dv.o0$a$a$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.StartedLazily$command$1$1", m26366f = "SharingStarted.kt", m26367l = {154}, m26368m = "emit")
            public static final class C14046a extends AbstractC6007d {

                /* JADX INFO: renamed from: t */
                public /* synthetic */ Object f16590t;

                /* JADX INFO: renamed from: u */
                public final /* synthetic */ C14045a<T> f16591u;

                /* JADX INFO: renamed from: v */
                public int f16592v;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C14046a(C14045a<? super T> c14045a, InterfaceC4681b<? super C14046a> interfaceC4681b) {
                    super(interfaceC4681b);
                    this.f16591u = c14045a;
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    this.f16590t = obj;
                    this.f16592v |= Integer.MIN_VALUE;
                    return this.f16591u.m20057b(0, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C14045a(C7279y c7279y, InterfaceC3922i<? super EnumC3927k0> interfaceC3922i) {
                this.f16588a = c7279y;
                this.f16589b = interfaceC3922i;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX INFO: renamed from: b */
            public final Object m20057b(int i10, InterfaceC4681b<? super Unit> interfaceC4681b) {
                C14046a c14046a;
                if (interfaceC4681b instanceof C14046a) {
                    c14046a = (C14046a) interfaceC4681b;
                    int i11 = c14046a.f16592v;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c14046a.f16592v = i11 - Integer.MIN_VALUE;
                    } else {
                        c14046a = new C14046a(this, interfaceC4681b);
                    }
                } else {
                    c14046a = new C14046a(this, interfaceC4681b);
                }
                Object obj = c14046a.f16590t;
                Object objM24843e = C5447c.m24843e();
                int i12 = c14046a.f16592v;
                if (i12 == 0) {
                    C13947o.m52701b(obj);
                    if (i10 > 0) {
                        C7279y c7279y = this.f16588a;
                        if (!c7279y.f28176a) {
                            c7279y.f28176a = true;
                            InterfaceC3922i<EnumC3927k0> interfaceC3922i = this.f16589b;
                            EnumC3927k0 enumC3927k0 = EnumC3927k0.START;
                            c14046a.f16592v = 1;
                            if (interfaceC3922i.emit(enumC3927k0, c14046a) == objM24843e) {
                                return objM24843e;
                            }
                        }
                    }
                    return Unit.f28062a;
                }
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return Unit.f28062a;
            }

            @Override // p087dv.InterfaceC3922i
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC4681b interfaceC4681b) {
                return m20057b(((Number) obj).intValue(), interfaceC4681b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC3937p0<Integer> interfaceC3937p0, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f16587v = interfaceC3937p0;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            a aVar = new a(this.f16587v, interfaceC4681b);
            aVar.f16586u = obj;
            return aVar;
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f16585t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f16586u;
                C7279y c7279y = new C7279y();
                InterfaceC3937p0<Integer> interfaceC3937p0 = this.f16587v;
                C14045a c14045a = new C14045a(c7279y, interfaceC3922i);
                this.f16585t = 1;
                if (interfaceC3937p0.collect(c14045a, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            throw new C13933d();
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super EnumC3927k0> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    @Override // p087dv.InterfaceC3931m0
    @NotNull
    /* JADX INFO: renamed from: a */
    public InterfaceC3920h<EnumC3927k0> mo20044a(@NotNull InterfaceC3937p0<Integer> subscriptionCount) {
        return C3924j.m20022w(new a(subscriptionCount, null));
    }

    @NotNull
    public String toString() {
        return "SharingStarted.Lazily";
    }
}
