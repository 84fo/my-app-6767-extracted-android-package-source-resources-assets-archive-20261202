package np;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.internal.network.UpdateInquirySessionRequest;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.concurrent.CancellationException;
import nr.C9019b;
import nr.InterfaceC9021d;
import nr.SilentNetworkAuthConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p140fu.C5447c;
import p485up.InterfaceC11868w;
import p634zt.C13944l;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: np.m0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u000b\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u001fB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J&\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0017\u001a\u00020\u0016*\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\u0016*\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010#¨\u0006$"}, m29992d2 = {"Lnp/m0;", BuildConfig.FLAVOR, "Landroid/content/Context;", "applicationContext", "Lnr/b$a;", "silentNetworkAuthWorkerFactory", "Lup/w;", "service", "<init>", "(Landroid/content/Context;Lnr/b$a;Lup/w;)V", BuildConfig.FLAVOR, "sessionToken", "checkUrl", BuildConfig.FLAVOR, "timeoutSeconds", BuildConfig.FLAVOR, "c", "(Ljava/lang/String;Ljava/lang/String;ILeu/b;)Ljava/lang/Object;", "Lzt/n;", "Lnr/d$b;", "d", "(Ljava/lang/String;ILeu/b;)Ljava/lang/Object;", "Lcom/withpersona/sdk2/inquiry/internal/network/UpdateInquirySessionRequest;", "g", "(Lnr/d$b;)Lcom/withpersona/sdk2/inquiry/internal/network/UpdateInquirySessionRequest;", BuildConfig.FLAVOR, "f", "(Ljava/lang/Throwable;)Lcom/withpersona/sdk2/inquiry/internal/network/UpdateInquirySessionRequest;", "request", "e", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/internal/network/UpdateInquirySessionRequest;Leu/b;)Ljava/lang/Object;", "a", "Landroid/content/Context;", "b", "Lnr/b$a;", "Lup/w;", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8953m0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context applicationContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C9019b.a silentNetworkAuthWorkerFactory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11868w service;

    /* JADX INFO: renamed from: np.m0$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.SilentNetworkAuthenticationOrchestrator", m26366f = "SilentNetworkAuthenticationOrchestrator.kt", m26367l = {29, 34}, m26368m = "perform")
    public static final class b extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public int f34160A;

        /* JADX INFO: renamed from: t */
        public Object f34161t;

        /* JADX INFO: renamed from: u */
        public Object f34162u;

        /* JADX INFO: renamed from: v */
        public Object f34163v;

        /* JADX INFO: renamed from: w */
        public Object f34164w;

        /* JADX INFO: renamed from: x */
        public int f34165x;

        /* JADX INFO: renamed from: y */
        public /* synthetic */ Object f34166y;

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34166y = obj;
            this.f34160A |= Integer.MIN_VALUE;
            return C8953m0.this.m36667c(null, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: np.m0$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.SilentNetworkAuthenticationOrchestrator", m26366f = "SilentNetworkAuthenticationOrchestrator.kt", m26367l = {43}, m26368m = "runSna-0E7RQCE")
    public static final class c extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f34168t;

        /* JADX INFO: renamed from: u */
        public Object f34169u;

        /* JADX INFO: renamed from: v */
        public int f34170v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f34171w;

        /* JADX INFO: renamed from: y */
        public int f34173y;

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34171w = obj;
            this.f34173y |= Integer.MIN_VALUE;
            Object objM36668d = C8953m0.this.m36668d(null, 0, this);
            return objM36668d == C5447c.m24843e() ? objM36668d : C13946n.m52690a(objM36668d);
        }
    }

    /* JADX INFO: renamed from: np.m0$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.SilentNetworkAuthenticationOrchestrator", m26366f = "SilentNetworkAuthenticationOrchestrator.kt", m26367l = {70}, m26368m = "sendUpdate")
    public static final class d extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f34174t;

        /* JADX INFO: renamed from: u */
        public Object f34175u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f34176v;

        /* JADX INFO: renamed from: x */
        public int f34178x;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34176v = obj;
            this.f34178x |= Integer.MIN_VALUE;
            return C8953m0.this.m36669e(null, null, this);
        }
    }

    public C8953m0(@NotNull Context applicationContext, @NotNull C9019b.a silentNetworkAuthWorkerFactory, @NotNull InterfaceC11868w service) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(silentNetworkAuthWorkerFactory, "silentNetworkAuthWorkerFactory");
        Intrinsics.checkNotNullParameter(service, "service");
        this.applicationContext = applicationContext;
        this.silentNetworkAuthWorkerFactory = silentNetworkAuthWorkerFactory;
        this.service = service;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009d, code lost:
    
        if (m36669e(r6, r2, r0) == r1) goto L25;
     */
    @Nullable
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m36667c(@NotNull String str, @NotNull String str2, int i10, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        b bVar;
        Object objM36668d;
        if (interfaceC4681b instanceof b) {
            bVar = (b) interfaceC4681b;
            int i11 = bVar.f34160A;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                bVar.f34160A = i11 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC4681b);
            }
        } else {
            bVar = new b(interfaceC4681b);
        }
        Object obj = bVar.f34166y;
        Object objM24843e = C5447c.m24843e();
        int i12 = bVar.f34160A;
        if (i12 == 0) {
            C13947o.m52701b(obj);
            bVar.f34161t = str;
            bVar.f34162u = C6015l.m26378a(str2);
            bVar.f34165x = i10;
            bVar.f34160A = 1;
            objM36668d = m36668d(str2, i10, bVar);
            if (objM36668d != objM24843e) {
            }
            return objM24843e;
        }
        if (i12 == 1) {
            i10 = bVar.f34165x;
            str2 = (String) bVar.f34162u;
            str = (String) bVar.f34161t;
            C13947o.m52701b(obj);
            objM36668d = ((C13946n) obj).getValue();
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
        }
        return Unit.f28062a;
        Throwable thM52694e = C13946n.m52694e(objM36668d);
        UpdateInquirySessionRequest updateInquirySessionRequestM36671g = thM52694e == null ? m36671g((InterfaceC9021d.b) objM36668d) : m36670f(thM52694e);
        bVar.f34161t = C6015l.m26378a(str);
        bVar.f34162u = C6015l.m26378a(str2);
        bVar.f34163v = C6015l.m26378a(objM36668d);
        bVar.f34164w = C6015l.m26378a(updateInquirySessionRequestM36671g);
        bVar.f34165x = i10;
        bVar.f34160A = 2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m36668d(String str, int i10, InterfaceC4681b<? super C13946n<? extends InterfaceC9021d.b>> interfaceC4681b) {
        c cVar;
        if (interfaceC4681b instanceof c) {
            cVar = (c) interfaceC4681b;
            int i11 = cVar.f34173y;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                cVar.f34173y = i11 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC4681b);
            }
        } else {
            cVar = new c(interfaceC4681b);
        }
        Object objM20019t = cVar.f34171w;
        Object objM24843e = C5447c.m24843e();
        int i12 = cVar.f34173y;
        try {
            if (i12 == 0) {
                C13947o.m52701b(objM20019t);
                C9019b c9019bM36904a = this.silentNetworkAuthWorkerFactory.m36904a(this.applicationContext, new SilentNetworkAuthConfig(str, 0, 0L, 6, null), i10);
                C13946n.Companion companion = C13946n.INSTANCE;
                InterfaceC3920h<InterfaceC9021d.b> interfaceC3920hRun = c9019bM36904a.run();
                cVar.f34168t = C6015l.m26378a(str);
                cVar.f34169u = C6015l.m26378a(c9019bM36904a);
                cVar.f34170v = i10;
                cVar.f34173y = 1;
                objM20019t = C3924j.m20019t(interfaceC3920hRun, cVar);
                if (objM20019t == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(objM20019t);
            }
            return C13946n.m52691b(objM20019t);
        } catch (CancellationException e10) {
            throw e10;
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            return C13946n.m52691b(C13947o.m52700a(th2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m36669e(String str, UpdateInquirySessionRequest updateInquirySessionRequest, InterfaceC4681b<? super Unit> interfaceC4681b) {
        d dVar;
        if (interfaceC4681b instanceof d) {
            dVar = (d) interfaceC4681b;
            int i10 = dVar.f34178x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f34178x = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC4681b);
            }
        } else {
            dVar = new d(interfaceC4681b);
        }
        Object obj = dVar.f34176v;
        Object objM24843e = C5447c.m24843e();
        int i11 = dVar.f34178x;
        try {
            if (i11 == 0) {
                C13947o.m52701b(obj);
                InterfaceC11868w interfaceC11868w = this.service;
                dVar.f34174t = C6015l.m26378a(str);
                dVar.f34175u = C6015l.m26378a(updateInquirySessionRequest);
                dVar.f34178x = 1;
                if (interfaceC11868w.m45946e(str, updateInquirySessionRequest, dVar) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
        } catch (CancellationException e10) {
            throw e10;
        } catch (Throwable unused) {
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: f */
    public final UpdateInquirySessionRequest m36670f(Throwable th2) {
        return UpdateInquirySessionRequest.Companion.m17388c(UpdateInquirySessionRequest.INSTANCE, null, "sdk_error", th2.getClass().getSimpleName(), 1, null);
    }

    /* JADX INFO: renamed from: g */
    public final UpdateInquirySessionRequest m36671g(InterfaceC9021d.b bVar) {
        if (bVar instanceof InterfaceC9021d.b.C14198b) {
            return UpdateInquirySessionRequest.Companion.m17388c(UpdateInquirySessionRequest.INSTANCE, ((InterfaceC9021d.b.C14198b) bVar).m36913a(), null, null, 6, null);
        }
        if (!(bVar instanceof InterfaceC9021d.b.Error)) {
            throw new C13944l();
        }
        InterfaceC9021d.b.Error error = (InterfaceC9021d.b.Error) bVar;
        return UpdateInquirySessionRequest.Companion.m17388c(UpdateInquirySessionRequest.INSTANCE, null, error.getErrorName(), error.getErrorMessage(), 1, null);
    }
}
