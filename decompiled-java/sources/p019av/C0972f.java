package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.InterfaceC6009f;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;

/* JADX INFO: renamed from: av.f */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a,\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\u0086@¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001a\u0010\b\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00060\u0001H\u0086@¢\u0006\u0004\b\b\u0010\u0005¨\u0006\t"}, m29992d2 = {"T", BuildConfig.FLAVOR, "Lav/w0;", BuildConfig.FLAVOR, "a", "(Ljava/util/Collection;Leu/b;)Ljava/lang/Object;", "Lav/d2;", BuildConfig.FLAVOR, "b", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C0972f {

    /* JADX INFO: renamed from: av.f$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.AwaitKt", m26366f = "Await.kt", m26367l = {58}, m26368m = "joinAll")
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f4341t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f4342u;

        /* JADX INFO: renamed from: v */
        public int f4343v;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f4342u = obj;
            this.f4343v |= Integer.MIN_VALUE;
            return C0972f.m5651b(null, this);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static final <T> Object m5650a(@NotNull Collection<? extends InterfaceC1049w0<? extends T>> collection, @NotNull InterfaceC4681b<? super List<? extends T>> interfaceC4681b) {
        return collection.isEmpty() ? C7220p.m30215k() : new C0967e((InterfaceC1049w0[]) collection.toArray(new InterfaceC1049w0[0])).m5633c(interfaceC4681b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: b */
    public static final Object m5651b(@NotNull Collection<? extends InterfaceC0965d2> collection, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        a aVar;
        Iterator it;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f4343v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f4343v = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC4681b);
            }
        } else {
            aVar = new a(interfaceC4681b);
        }
        Object obj = aVar.f4342u;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f4343v;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            it = collection.iterator();
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) aVar.f4341t;
            C13947o.m52701b(obj);
        }
        while (it.hasNext()) {
            InterfaceC0965d2 interfaceC0965d2 = (InterfaceC0965d2) it.next();
            aVar.f4341t = it;
            aVar.f4343v = 1;
            if (interfaceC0965d2.mo5620z(aVar) == objM24843e) {
                return objM24843e;
            }
        }
        return Unit.f28062a;
    }
}
