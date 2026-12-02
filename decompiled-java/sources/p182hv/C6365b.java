package p182hv;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6004a;
import gu.C6011h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0954b1;
import p019av.C0958c0;
import p019av.C0971e3;
import p019av.C1000k2;
import p140fu.C5446b;
import p140fu.C5447c;
import p157gv.C6018a0;
import p157gv.C6040l0;
import p634zt.C13933d;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7260h0;

/* JADX INFO: renamed from: hv.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u001aQ\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00022\u0006\u0010\u0005\u001a\u00028\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0000¢\u0006\u0004\b\b\u0010\t\u001aS\u0010\f\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0005\u001a\u00028\u00012\"\u0010\u000b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0000¢\u0006\u0004\b\f\u0010\r\u001aS\u0010\u000e\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0005\u001a\u00028\u00012\"\u0010\u000b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\r\u001a[\u0010\u0011\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00028\u00012\"\u0010\u000b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0015\u001a\u00020\u000f*\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001f\u0010\u0019\u001a\u00020\u0018*\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\u000e\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m29992d2 = {"R", "T", "Lkotlin/Function2;", "Leu/b;", BuildConfig.FLAVOR, "receiver", "completion", BuildConfig.FLAVOR, "c", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Leu/b;)V", "Lgv/a0;", "block", "d", "(Lgv/a0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "e", BuildConfig.FLAVOR, "alwaysRethrow", "f", "(Lgv/a0;ZLjava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", BuildConfig.FLAVOR, "cause", "b", "(Lgv/a0;Ljava/lang/Throwable;)Z", "Lav/b1;", BuildConfig.FLAVOR, "a", "(Lgv/a0;Lav/b1;)Ljava/lang/Void;", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6365b {
    /* JADX INFO: renamed from: a */
    public static final Void m27383a(C6018a0<?> c6018a0, C0954b1 c0954b1) throws Throwable {
        c6018a0.m5781w0(new C0958c0(c0954b1.getCause(), false, 2, null));
        throw c0954b1.getCause();
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m27384b(C6018a0<?> c6018a0, Throwable th2) {
        return ((th2 instanceof C0971e3) && ((C0971e3) th2).coroutine == c6018a0) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public static final <R, T> void m27385c(@NotNull Function2<? super R, ? super InterfaceC4681b<? super T>, ? extends Object> function2, R r10, @NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        InterfaceC4681b interfaceC4681bM26373a = C6011h.m26373a(interfaceC4681b);
        try {
            CoroutineContext context = interfaceC4681bM26373a.getContext();
            Object objM26458i = C6040l0.m26458i(context, null);
            try {
                C6011h.m26374b(interfaceC4681bM26373a);
                Object objM24842d = !(function2 instanceof AbstractC6004a) ? C5446b.m24842d(function2, r10, interfaceC4681bM26373a) : ((Function2) C7260h0.m30364e(function2, 2)).invoke(r10, interfaceC4681bM26373a);
                C6040l0.m26455f(context, objM26458i);
                if (objM24842d != C5447c.m24843e()) {
                    interfaceC4681bM26373a.resumeWith(C13946n.m52691b(objM24842d));
                }
            } catch (Throwable th2) {
                C6040l0.m26455f(context, objM26458i);
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            if (th instanceof C0954b1) {
                th = ((C0954b1) th).getCause();
            }
            C13946n.Companion companion = C13946n.INSTANCE;
            interfaceC4681bM26373a.resumeWith(C13946n.m52691b(C13947o.m52700a(th)));
        }
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public static final <T, R> Object m27386d(@NotNull C6018a0<? super T> c6018a0, R r10, @NotNull Function2<? super R, ? super InterfaceC4681b<? super T>, ? extends Object> function2) {
        return m27388f(c6018a0, true, r10, function2);
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public static final <T, R> Object m27387e(@NotNull C6018a0<? super T> c6018a0, R r10, @NotNull Function2<? super R, ? super InterfaceC4681b<? super T>, ? extends Object> function2) {
        return m27388f(c6018a0, false, r10, function2);
    }

    /* JADX INFO: renamed from: f */
    public static final <T, R> Object m27388f(C6018a0<? super T> c6018a0, boolean z10, R r10, Function2<? super R, ? super InterfaceC4681b<? super T>, ? extends Object> function2) throws Throwable {
        Object c0958c0;
        Object objM5782x0;
        try {
            c0958c0 = !(function2 instanceof AbstractC6004a) ? C5446b.m24842d(function2, r10, c6018a0) : ((Function2) C7260h0.m30364e(function2, 2)).invoke(r10, c6018a0);
        } catch (C0954b1 e10) {
            m27383a(c6018a0, e10);
            throw new C13933d();
        } catch (Throwable th2) {
            c0958c0 = new C0958c0(th2, false, 2, null);
        }
        if (c0958c0 != C5447c.m24843e() && (objM5782x0 = c6018a0.m5782x0(c0958c0)) != C1000k2.f4384b) {
            c6018a0.mo5712X0();
            if (!(objM5782x0 instanceof C0958c0)) {
                return C1000k2.m5813h(objM5782x0);
            }
            if (z10 || m27384b(c6018a0, ((C0958c0) objM5782x0).cause)) {
                throw ((C0958c0) objM5782x0).cause;
            }
            if (c0958c0 instanceof C0958c0) {
                throw ((C0958c0) c0958c0).cause;
            }
            return c0958c0;
        }
        return C5447c.m24843e();
    }
}
