package p087dv;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.InterfaceC6009f;
import kotlin.C4709v;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;

/* JADX INFO: renamed from: dv.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000b\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H¦@¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, m29992d2 = {"Ldv/a;", "T", "Ldv/h;", "Ldv/c;", "<init>", "()V", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "b", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public abstract class AbstractC3906a<T> implements InterfaceC3920h<T>, InterfaceC3910c<T> {

    /* JADX INFO: renamed from: dv.a$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.AbstractFlow", m26366f = "Flow.kt", m26367l = {226}, m26368m = "collect")
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f16473t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f16474u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ AbstractC3906a<T> f16475v;

        /* JADX INFO: renamed from: w */
        public int f16476w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC3906a<T> abstractC3906a, InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
            this.f16475v = abstractC3906a;
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f16474u = obj;
            this.f16476w |= Integer.MIN_VALUE;
            return this.f16475v.collect(null, this);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public abstract Object mo19916b(@NotNull InterfaceC3922i<? super T> interfaceC3922i, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p087dv.InterfaceC3920h
    @Nullable
    public final Object collect(@NotNull InterfaceC3922i<? super T> interfaceC3922i, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) throws Throwable {
        a aVar;
        Throwable th2;
        C4709v c4709v;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f16476w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16476w = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, interfaceC4681b);
            }
        } else {
            aVar = new a(this, interfaceC4681b);
        }
        Object obj = aVar.f16474u;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f16476w;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4709v = (C4709v) aVar.f16473t;
            try {
                C13947o.m52701b(obj);
                c4709v.releaseIntercepted();
                return Unit.f28062a;
            } catch (Throwable th3) {
                th2 = th3;
                c4709v.releaseIntercepted();
                throw th2;
            }
        }
        C13947o.m52701b(obj);
        C4709v c4709v2 = new C4709v(interfaceC3922i, aVar.getContext());
        try {
            aVar.f16473t = c4709v2;
            aVar.f16476w = 1;
            if (mo19916b(c4709v2, aVar) == objM24843e) {
                return objM24843e;
            }
            c4709v = c4709v2;
            c4709v.releaseIntercepted();
            return Unit.f28062a;
        } catch (Throwable th4) {
            th2 = th4;
            c4709v = c4709v2;
            c4709v.releaseIntercepted();
            throw th2;
        }
    }
}
