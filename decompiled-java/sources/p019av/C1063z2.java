package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.C6011h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p182hv.C6365b;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: av.z2 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001aG\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00052\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006H\u0086@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"Lav/d2;", "parent", "Lav/a0;", "a", "(Lav/d2;)Lav/a0;", "R", "Lkotlin/Function2;", "Lav/p0;", "Leu/b;", BuildConfig.FLAVOR, "block", "c", "(Lkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C1063z2 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final InterfaceC0948a0 m5968a(@Nullable InterfaceC0965d2 interfaceC0965d2) {
        return new C1059y2(interfaceC0965d2);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC0948a0 m5969b(InterfaceC0965d2 interfaceC0965d2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC0965d2 = null;
        }
        return m5968a(interfaceC0965d2);
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public static final <R> Object m5970c(@NotNull Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super R>, ? extends Object> function2, @NotNull InterfaceC4681b<? super R> interfaceC4681b) {
        C1055x2 c1055x2 = new C1055x2(interfaceC4681b.getContext(), interfaceC4681b);
        Object objM27386d = C6365b.m27386d(c1055x2, c1055x2, function2);
        if (objM27386d == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM27386d;
    }
}
