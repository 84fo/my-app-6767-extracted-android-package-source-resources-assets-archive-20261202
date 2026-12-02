package p068d6;

import com.github.luben.zstd.BuildConfig;
import cv.C3480t;
import cv.InterfaceC3482v;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import p042c6.AbstractC1479b;
import p042c6.InterfaceC1478a;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p096e6.AbstractC4084h;
import p140fu.C5447c;
import p583y5.C13096d;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d6.b */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u001a\u0010\u0017\u001a\u00020\u00128$X¤\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, m29992d2 = {"Ld6/b;", "T", "Ld6/e;", "Le6/h;", "tracker", "<init>", "(Le6/h;)V", "value", BuildConfig.FLAVOR, "e", "(Ljava/lang/Object;)Z", "Ly5/d;", "constraints", "Ldv/h;", "Lc6/b;", "a", "(Ly5/d;)Ldv/h;", "Le6/h;", BuildConfig.FLAVOR, "d", "()I", "getReason$annotations", "()V", "reason", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public abstract class AbstractC3574b<T> implements InterfaceC3577e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4084h<T> tracker;

    /* JADX INFO: renamed from: d6.b$a */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lcv/v;", "Lc6/b;", BuildConfig.FLAVOR, "<anonymous>", "(Lcv/v;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.work.impl.constraints.controllers.BaseConstraintController$track$1", m26366f = "ContraintControllers.kt", m26367l = {62}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC3482v<? super AbstractC1479b>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f15542t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f15543u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ AbstractC3574b<T> f15544v;

        /* JADX INFO: renamed from: d6.b$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"d6/b$a$a", "Lc6/a;", "newValue", BuildConfig.FLAVOR, "a", "(Ljava/lang/Object;)V", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
        public static final class C14036a implements InterfaceC1478a<T> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AbstractC3574b<T> f15545a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC3482v<AbstractC1479b> f15546b;

            /* JADX WARN: Multi-variable type inference failed */
            public C14036a(AbstractC3574b<T> abstractC3574b, InterfaceC3482v<? super AbstractC1479b> interfaceC3482v) {
                this.f15545a = abstractC3574b;
                this.f15546b = interfaceC3482v;
            }

            @Override // p042c6.InterfaceC1478a
            /* JADX INFO: renamed from: a */
            public void mo8114a(T newValue) {
                this.f15546b.mo18544a().mo18441v(this.f15545a.mo19058e(newValue) ? new AbstractC1479b.ConstraintsNotMet(this.f15545a.mo19057d()) : AbstractC1479b.a.f6271a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC3574b<T> abstractC3574b, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f15544v = abstractC3574b;
        }

        /* JADX INFO: renamed from: q */
        public static final Unit m19060q(AbstractC3574b abstractC3574b, C14036a c14036a) {
            abstractC3574b.tracker.m20436g(c14036a);
            return Unit.f28062a;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            a aVar = new a(this.f15544v, interfaceC4681b);
            aVar.f15543u = obj;
            return aVar;
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f15542t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3482v interfaceC3482v = (InterfaceC3482v) this.f15543u;
                final C14036a c14036a = new C14036a(this.f15544v, interfaceC3482v);
                this.f15544v.tracker.m20433c(c14036a);
                final AbstractC3574b<T> abstractC3574b = this.f15544v;
                Function0 function0 = new Function0() { // from class: d6.a
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AbstractC3574b.a.m19060q(abstractC3574b, c14036a);
                    }
                };
                this.f15542t = 1;
                if (C3480t.m18537a(interfaceC3482v, function0, this) == objM24843e) {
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

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3482v<? super AbstractC1479b> interfaceC3482v, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC3482v, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public AbstractC3574b(@NotNull AbstractC4084h<T> tracker) {
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        this.tracker = tracker;
    }

    @Override // p068d6.InterfaceC3577e
    @NotNull
    /* JADX INFO: renamed from: a */
    public InterfaceC3920h<AbstractC1479b> mo8121a(@NotNull C13096d constraints) {
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        return C3924j.m20003d(new a(this, null));
    }

    /* JADX INFO: renamed from: d */
    public abstract int mo19057d();

    /* JADX INFO: renamed from: e */
    public abstract boolean mo19058e(T value);
}
