package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.C6011h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5446b;
import p140fu.C5447c;
import p157gv.C6033i;
import p157gv.C6035j;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: av.m3 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0010\u0010\u0001\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m29992d2 = {BuildConfig.FLAVOR, "a", "(Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C1011m3 {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final Object m5834a(@NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM24843e;
        CoroutineContext context = interfaceC4681b.getContext();
        C0980g2.m5673i(context);
        InterfaceC4681b interfaceC4681bM24841c = C5446b.m24841c(interfaceC4681b);
        C6033i c6033i = interfaceC4681bM24841c instanceof C6033i ? (C6033i) interfaceC4681bM24841c : null;
        if (c6033i == null) {
            objM24843e = Unit.f28062a;
        } else {
            if (C6035j.m26438d(c6033i.dispatcher, context)) {
                c6033i.m26429o(context, Unit.f28062a);
            } else {
                C1006l3 c1006l3 = new C1006l3();
                CoroutineContext coroutineContextPlus = context.plus(c1006l3);
                Unit unit = Unit.f28062a;
                c6033i.m26429o(coroutineContextPlus, unit);
                objM24843e = (!c1006l3.dispatcherWasUnconfined || C6035j.m26439e(c6033i)) ? C5447c.m24843e() : unit;
            }
            objM24843e = C5447c.m24843e();
        }
        if (objM24843e == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM24843e == C5447c.m24843e() ? objM24843e : Unit.f28062a;
    }
}
