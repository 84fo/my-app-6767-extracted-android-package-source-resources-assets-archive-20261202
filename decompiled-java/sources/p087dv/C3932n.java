package p087dv;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.InterfaceC6009f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;

/* JADX INFO: renamed from: dv.n */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0004\u001a6\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006\u001a:\u0010\t\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0010\b\u0001\u0010\b*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0007*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00028\u0001H\u0086@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"T", "Ldv/h;", BuildConfig.FLAVOR, "destination", BuildConfig.FLAVOR, "b", "(Ldv/h;Ljava/util/List;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "C", "a", "(Ldv/h;Ljava/util/Collection;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 5, m29994mv = {2, 1, 0}, m29996xi = 48, m29997xs = "kotlinx/coroutines/flow/FlowKt")
public final /* synthetic */ class C3932n {

    /* JADX INFO: renamed from: dv.n$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__CollectionKt", m26366f = "Collection.kt", m26367l = {22}, m26368m = "toCollection")
    public static final class a<T, C extends Collection<? super T>> extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f16581t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f16582u;

        /* JADX INFO: renamed from: v */
        public int f16583v;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f16582u = obj;
            this.f16583v |= Integer.MIN_VALUE;
            return C3924j.m19995Q(null, null, this);
        }
    }

    /* JADX INFO: renamed from: dv.n$b */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class b<T> implements InterfaceC3922i {

        /* JADX INFO: Incorrect field signature: TC; */
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Collection f16584a;

        /* JADX WARN: Incorrect types in method signature: (TC;)V */
        public b(Collection collection) {
            this.f16584a = collection;
        }

        @Override // p087dv.InterfaceC3922i
        public final Object emit(T t8, InterfaceC4681b<? super Unit> interfaceC4681b) {
            this.f16584a.add(t8);
            return Unit.f28062a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final <T, C extends Collection<? super T>> Object m20047a(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, @NotNull C c10, @NotNull InterfaceC4681b<? super C> interfaceC4681b) {
        a aVar;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f16583v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16583v = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC4681b);
            }
        } else {
            aVar = new a(interfaceC4681b);
        }
        Object obj = aVar.f16582u;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f16583v;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Collection collection = (Collection) aVar.f16581t;
            C13947o.m52701b(obj);
            return collection;
        }
        C13947o.m52701b(obj);
        InterfaceC3922i<? super Object> bVar = new b<>(c10);
        aVar.f16581t = c10;
        aVar.f16583v = 1;
        return interfaceC3920h.collect(bVar, aVar) == objM24843e ? objM24843e : c10;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static final <T> Object m20048b(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, @NotNull List<T> list, @NotNull InterfaceC4681b<? super List<? extends T>> interfaceC4681b) {
        return C3924j.m19995Q(interfaceC3920h, list, interfaceC4681b);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m20049c(InterfaceC3920h interfaceC3920h, List list, InterfaceC4681b interfaceC4681b, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = new ArrayList();
        }
        return C3924j.m19996R(interfaceC3920h, list, interfaceC4681b);
    }
}
