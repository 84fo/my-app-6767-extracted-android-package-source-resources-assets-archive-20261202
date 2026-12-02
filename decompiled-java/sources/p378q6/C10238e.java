package p378q6;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p265l6.AbstractC7458j;
import p584y6.C13154m;
import p584y6.ImageRequest;
import p584y6.InterfaceC13152k;
import p614z6.Size;
import p634zt.C13947o;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: q6.e */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0019\b\u0000\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b\u001b\u0010\u001eR\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b&\u0010,R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0013\u0010-\u001a\u0004\b*\u0010.¨\u0006/"}, m29992d2 = {"Lq6/e;", "Lq6/d$a;", "Ly6/g;", "initialRequest", BuildConfig.FLAVOR, "Lq6/d;", "interceptors", BuildConfig.FLAVOR, "index", "request", "Lz6/g;", "size", "Ll6/j;", "eventListener", BuildConfig.FLAVOR, "isPlaceholderCached", "<init>", "(Ly6/g;Ljava/util/List;ILy6/g;Lz6/g;Ll6/j;Z)V", "Ly6/k;", "g", "(Leu/b;)Ljava/lang/Object;", "interceptor", BuildConfig.FLAVOR, "b", "(Ly6/g;Lq6/d;)V", "c", "(ILy6/g;Lz6/g;)Lq6/e;", "a", "Ly6/g;", "getInitialRequest", "()Ly6/g;", "Ljava/util/List;", "getInterceptors", "()Ljava/util/List;", "I", "getIndex", "()I", "d", "e", "Lz6/g;", "i", "()Lz6/g;", "f", "Ll6/j;", "()Ll6/j;", "Z", "()Z", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10238e implements InterfaceC10237d.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ImageRequest initialRequest;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC10237d> interceptors;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int index;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ImageRequest request;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Size size;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AbstractC7458j eventListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final boolean isPlaceholderCached;

    /* JADX INFO: renamed from: q6.e$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "coil3.intercept.RealInterceptorChain", m26366f = "RealInterceptorChain.kt", m26367l = {31}, m26368m = "proceed")
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f38753t;

        /* JADX INFO: renamed from: u */
        public Object f38754u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f38755v;

        /* JADX INFO: renamed from: x */
        public int f38757x;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f38755v = obj;
            this.f38757x |= Integer.MIN_VALUE;
            return C10238e.this.m41053g(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C10238e(@NotNull ImageRequest imageRequest, @NotNull List<? extends InterfaceC10237d> list, int i10, @NotNull ImageRequest imageRequest2, @NotNull Size size, @NotNull AbstractC7458j abstractC7458j, boolean z10) {
        this.initialRequest = imageRequest;
        this.interceptors = list;
        this.index = i10;
        this.request = imageRequest2;
        this.size = size;
        this.eventListener = abstractC7458j;
        this.isPlaceholderCached = z10;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ C10238e m41048d(C10238e c10238e, int i10, ImageRequest imageRequest, Size size, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = c10238e.index;
        }
        if ((i11 & 2) != 0) {
            imageRequest = c10238e.getRequest();
        }
        if ((i11 & 4) != 0) {
            size = c10238e.getSize();
        }
        return c10238e.m41050c(i10, imageRequest, size);
    }

    @Override // p378q6.InterfaceC10237d.a
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public ImageRequest getRequest() {
        return this.request;
    }

    /* JADX INFO: renamed from: b */
    public final void m41049b(ImageRequest request, InterfaceC10237d interceptor) {
        if (request.getContext() != this.initialRequest.getContext()) {
            throw new IllegalStateException(("Interceptor '" + interceptor + "' cannot modify the request's context.").toString());
        }
        if (request.getData() == C13154m.f48293a) {
            throw new IllegalStateException(("Interceptor '" + interceptor + "' cannot set the request's data to null.").toString());
        }
        if (request.getTarget() != this.initialRequest.getTarget()) {
            throw new IllegalStateException(("Interceptor '" + interceptor + "' cannot modify the request's target.").toString());
        }
        if (request.getSizeResolver() == this.initialRequest.getSizeResolver()) {
            return;
        }
        throw new IllegalStateException(("Interceptor '" + interceptor + "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.").toString());
    }

    /* JADX INFO: renamed from: c */
    public final C10238e m41050c(int index, ImageRequest request, Size size) {
        return new C10238e(this.initialRequest, this.interceptors, index, request, size, this.eventListener, this.isPlaceholderCached);
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final AbstractC7458j getEventListener() {
        return this.eventListener;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsPlaceholderCached() {
        return this.isPlaceholderCached;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: g */
    public Object m41053g(@NotNull InterfaceC4681b<? super InterfaceC13152k> interfaceC4681b) {
        a aVar;
        InterfaceC10237d interfaceC10237d;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f38757x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f38757x = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC4681b);
            }
        } else {
            aVar = new a(interfaceC4681b);
        }
        Object obj = aVar.f38755v;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f38757x;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            InterfaceC10237d interfaceC10237d2 = this.interceptors.get(this.index);
            InterfaceC10237d.a aVarM41048d = m41048d(this, this.index + 1, null, null, 6, null);
            aVar.f38753t = interfaceC10237d2;
            aVar.f38754u = C6015l.m26378a(aVarM41048d);
            aVar.f38757x = 1;
            Object objMo41034a = interfaceC10237d2.mo41034a(aVarM41048d, aVar);
            if (objMo41034a == objM24843e) {
                return objM24843e;
            }
            interfaceC10237d = interfaceC10237d2;
            obj = objMo41034a;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC10237d = (InterfaceC10237d) aVar.f38753t;
            C13947o.m52701b(obj);
        }
        InterfaceC13152k interfaceC13152k = (InterfaceC13152k) obj;
        m41049b(interfaceC13152k.getRequest(), interfaceC10237d);
        return interfaceC13152k;
    }

    @Override // p378q6.InterfaceC10237d.a
    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public Size getSize() {
        return this.size;
    }
}
