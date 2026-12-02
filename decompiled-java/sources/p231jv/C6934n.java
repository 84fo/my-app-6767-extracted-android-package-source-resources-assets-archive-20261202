package p231jv;

import com.github.luben.zstd.BuildConfig;
import p019av.AbstractC1003l0;
import p019av.InterfaceC1012n;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: jv.n */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\u001a'\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\b\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"T", "Lav/n;", "result", BuildConfig.FLAVOR, "c", "(Lav/n;Ljava/lang/Object;)V", BuildConfig.FLAVOR, "exception", "d", "(Lav/n;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6934n {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static final <T> void m29091c(InterfaceC1012n<? super T> interfaceC1012n, T t8) {
        AbstractC1003l0 abstractC1003l0 = (AbstractC1003l0) interfaceC1012n.getContext().get(AbstractC1003l0.INSTANCE);
        if (abstractC1003l0 != null) {
            interfaceC1012n.mo5836D(abstractC1003l0, t8);
        } else {
            interfaceC1012n.resumeWith(C13946n.m52691b(t8));
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m29092d(InterfaceC1012n<?> interfaceC1012n, Throwable th2) {
        AbstractC1003l0 abstractC1003l0 = (AbstractC1003l0) interfaceC1012n.getContext().get(AbstractC1003l0.INSTANCE);
        if (abstractC1003l0 != null) {
            interfaceC1012n.mo5841i(abstractC1003l0, th2);
        } else {
            C13946n.Companion companion = C13946n.INSTANCE;
            interfaceC1012n.resumeWith(C13946n.m52691b(C13947o.m52700a(th2)));
        }
    }
}
