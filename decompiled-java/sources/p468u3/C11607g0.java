package p468u3;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p369pu.InterfaceC10125n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;

/* JADX INFO: renamed from: u3.g0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a \u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"T", "Lu3/f0;", "a", "(Lu3/f0;Leu/b;)Ljava/lang/Object;", "datastore-core_release"}, m29993k = 2, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C11607g0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: u3.g0$a */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@"}, m29992d2 = {"T", "Lu3/y;", BuildConfig.FLAVOR, "it", "<anonymous>"}, m29993k = 3, m29994mv = {1, 8, 0})
    @InterfaceC6009f(m26365c = "androidx.datastore.core.StorageConnectionKt$readData$2", m26366f = "StorageConnection.kt", m26367l = {74}, m26368m = "invokeSuspend")
    public static final class a<T> extends AbstractC6016m implements InterfaceC10125n<InterfaceC11629y<T>, Boolean, InterfaceC4681b<? super T>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42441t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f42442u;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(3, interfaceC4681b);
        }

        @Override // p369pu.InterfaceC10125n
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Boolean bool, Object obj2) {
            return m45037m((InterfaceC11629y) obj, bool.booleanValue(), (InterfaceC4681b) obj2);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42441t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            InterfaceC11629y interfaceC11629y = (InterfaceC11629y) this.f42442u;
            this.f42441t = 1;
            Object objMo45105a = interfaceC11629y.mo45105a(this);
            return objMo45105a == objM24843e ? objM24843e : objMo45105a;
        }

        @Nullable
        /* JADX INFO: renamed from: m */
        public final Object m45037m(@NotNull InterfaceC11629y<T> interfaceC11629y, boolean z10, @Nullable InterfaceC4681b<? super T> interfaceC4681b) {
            a aVar = new a(interfaceC4681b);
            aVar.f42442u = interfaceC11629y;
            return aVar.invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final <T> Object m45036a(@NotNull InterfaceC11605f0<T> interfaceC11605f0, @NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        return interfaceC11605f0.mo45032d(new a(null), interfaceC4681b);
    }
}
