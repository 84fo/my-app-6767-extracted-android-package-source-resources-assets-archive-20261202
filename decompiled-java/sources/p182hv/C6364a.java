package p182hv;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import p019av.C0954b1;
import p140fu.C5446b;
import p157gv.C6035j;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: hv.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0004\u001aQ\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00022\u0006\u0010\u0005\u001a\u00028\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0000¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u000b\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00070\u00032\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u000f\u001a\u00020\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m29992d2 = {"R", "T", "Lkotlin/Function2;", "Leu/b;", BuildConfig.FLAVOR, "receiver", "completion", BuildConfig.FLAVOR, "c", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Leu/b;)V", "fatalCompletion", "b", "(Leu/b;Leu/b;)V", BuildConfig.FLAVOR, "e", "a", "(Leu/b;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6364a {
    /* JADX INFO: renamed from: a */
    public static final void m27380a(InterfaceC4681b<?> interfaceC4681b, Throwable th2) throws Throwable {
        if (th2 instanceof C0954b1) {
            th2 = ((C0954b1) th2).getCause();
        }
        C13946n.Companion companion = C13946n.INSTANCE;
        interfaceC4681b.resumeWith(C13946n.m52691b(C13947o.m52700a(th2)));
        throw th2;
    }

    /* JADX INFO: renamed from: b */
    public static final void m27381b(@NotNull InterfaceC4681b<? super Unit> interfaceC4681b, @NotNull InterfaceC4681b<?> interfaceC4681b2) throws Throwable {
        try {
            InterfaceC4681b interfaceC4681bM24841c = C5446b.m24841c(interfaceC4681b);
            C13946n.Companion companion = C13946n.INSTANCE;
            C6035j.m26436b(interfaceC4681bM24841c, C13946n.m52691b(Unit.f28062a));
        } catch (Throwable th2) {
            m27380a(interfaceC4681b2, th2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final <R, T> void m27382c(@NotNull Function2<? super R, ? super InterfaceC4681b<? super T>, ? extends Object> function2, R r10, @NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        try {
            InterfaceC4681b interfaceC4681bM24841c = C5446b.m24841c(C5446b.m24839a(function2, r10, interfaceC4681b));
            C13946n.Companion companion = C13946n.INSTANCE;
            C6035j.m26436b(interfaceC4681bM24841c, C13946n.m52691b(Unit.f28062a));
        } catch (Throwable th2) {
            m27380a(interfaceC4681b, th2);
        }
    }
}
