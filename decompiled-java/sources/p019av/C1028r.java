package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import p157gv.C6033i;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: av.r */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u000e\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"T", "Lav/n;", "Lav/m;", "handler", BuildConfig.FLAVOR, "c", "(Lav/n;Lav/m;)V", "Leu/b;", "delegate", "Lav/p;", "b", "(Leu/b;)Lav/p;", "Lav/i1;", "handle", "a", "(Lav/n;Lav/i1;)V", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C1028r {
    /* JADX INFO: renamed from: a */
    public static final void m5925a(@NotNull InterfaceC1012n<?> interfaceC1012n, @NotNull InterfaceC0989i1 interfaceC0989i1) {
        m5927c(interfaceC1012n, new C0994j1(interfaceC0989i1));
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final <T> C1020p<T> m5926b(@NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        if (!(interfaceC4681b instanceof C6033i)) {
            return new C1020p<>(interfaceC4681b, 1);
        }
        C1020p<T> c1020pM26428n = ((C6033i) interfaceC4681b).m26428n();
        if (c1020pM26428n != null) {
            if (!c1020pM26428n.m5892R()) {
                c1020pM26428n = null;
            }
            if (c1020pM26428n != null) {
                return c1020pM26428n;
            }
        }
        return new C1020p<>(interfaceC4681b, 2);
    }

    /* JADX INFO: renamed from: c */
    public static final <T> void m5927c(@NotNull InterfaceC1012n<? super T> interfaceC1012n, @NotNull InterfaceC1007m interfaceC1007m) {
        if (!(interfaceC1012n instanceof C1020p)) {
            throw new UnsupportedOperationException("third-party implementation of CancellableContinuation is not supported");
        }
        ((C1020p) interfaceC1012n).m5887K(interfaceC1007m);
    }
}
