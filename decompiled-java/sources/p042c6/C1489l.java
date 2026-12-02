package p042c6;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.util.ArrayList;
import java.util.List;
import kotlin.C4699l;
import org.jetbrains.annotations.NotNull;
import p068d6.InterfaceC3577e;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p096e6.C4090n;
import p140fu.C5447c;
import p150g6.C5670j0;
import p369pu.InterfaceC10125n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c6.l */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u001b\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, m29992d2 = {"Lc6/l;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Ld6/e;", "controllers", "<init>", "(Ljava/util/List;)V", "Le6/n;", "trackers", "(Le6/n;)V", "Lg6/j0;", "spec", "Ldv/h;", "Lc6/b;", "a", "(Lg6/j0;)Ldv/h;", "Ljava/util/List;", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C1489l {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC3577e> controllers;

    /* JADX INFO: renamed from: c6.l$a */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a implements InterfaceC3920h<AbstractC1479b> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC3920h[] f6304a;

        /* JADX INFO: renamed from: c6.l$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
        public static final class C14000a implements Function0<AbstractC1479b[]> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3920h[] f6305a;

            public C14000a(InterfaceC3920h[] interfaceC3920hArr) {
                this.f6305a = interfaceC3920hArr;
            }

            @Override // p638kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC1479b[] invoke() {
                return new AbstractC1479b[this.f6305a.length];
            }
        }

        /* JADX INFO: renamed from: c6.l$a$b */
        @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m29992d2 = {"R", "T", "Ldv/i;", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;Lkotlin/Array;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
        @InterfaceC6009f(m26365c = "androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3", m26366f = "WorkConstraintsTracker.kt", m26367l = {288}, m26368m = "invokeSuspend")
        public static final class b extends AbstractC6016m implements InterfaceC10125n<InterfaceC3922i<? super AbstractC1479b>, AbstractC1479b[], InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f6306t;

            /* JADX INFO: renamed from: u */
            public /* synthetic */ Object f6307u;

            /* JADX INFO: renamed from: v */
            public /* synthetic */ Object f6308v;

            public b(InterfaceC4681b interfaceC4681b) {
                super(3, interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                AbstractC1479b abstractC1479b;
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f6306t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f6307u;
                    AbstractC1479b[] abstractC1479bArr = (AbstractC1479b[]) ((Object[]) this.f6308v);
                    int length = abstractC1479bArr.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length) {
                            abstractC1479b = null;
                            break;
                        }
                        abstractC1479b = abstractC1479bArr[i11];
                        if (!Intrinsics.m30301c(abstractC1479b, AbstractC1479b.a.f6271a)) {
                            break;
                        }
                        i11++;
                    }
                    if (abstractC1479b == null) {
                        abstractC1479b = AbstractC1479b.a.f6271a;
                    }
                    this.f6306t = 1;
                    if (interfaceC3922i.emit(abstractC1479b, this) == objM24843e) {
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

            @Override // p369pu.InterfaceC10125n
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC3922i<? super AbstractC1479b> interfaceC3922i, AbstractC1479b[] abstractC1479bArr, InterfaceC4681b<? super Unit> interfaceC4681b) {
                b bVar = new b(interfaceC4681b);
                bVar.f6307u = interfaceC3922i;
                bVar.f6308v = abstractC1479bArr;
                return bVar.invokeSuspend(Unit.f28062a);
            }
        }

        public a(InterfaceC3920h[] interfaceC3920hArr) {
            this.f6304a = interfaceC3920hArr;
        }

        @Override // p087dv.InterfaceC3920h
        public Object collect(InterfaceC3922i<? super AbstractC1479b> interfaceC3922i, InterfaceC4681b interfaceC4681b) {
            InterfaceC3920h[] interfaceC3920hArr = this.f6304a;
            Object objM22275a = C4699l.m22275a(interfaceC3922i, interfaceC3920hArr, new C14000a(interfaceC3920hArr), new b(null), interfaceC4681b);
            return objM22275a == C5447c.m24843e() ? objM22275a : Unit.f28062a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1489l(@NotNull List<? extends InterfaceC3577e> controllers) {
        Intrinsics.checkNotNullParameter(controllers, "controllers");
        this.controllers = controllers;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC3920h<AbstractC1479b> m8140a(@NotNull C5670j0 spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        List<InterfaceC3577e> list = this.controllers;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((InterfaceC3577e) obj).mo8122b(spec)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C7222q.m30228u(arrayList, 10));
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            arrayList2.add(((InterfaceC3577e) obj2).mo8121a(spec.constraints));
        }
        return C3924j.m20012m(new a((InterfaceC3920h[]) CollectionsKt.m30014M0(arrayList2).toArray(new InterfaceC3920h[0])));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1489l(@NotNull C4090n trackers) {
        this((List<? extends InterfaceC3577e>) C1490m.m8146d(trackers));
        Intrinsics.checkNotNullParameter(trackers, "trackers");
    }
}
