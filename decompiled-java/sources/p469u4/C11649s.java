package p469u4;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.TopicsManager;
import android.annotation.SuppressLint;
import com.appsflyer.sdk_base.referrer.Payload;
import com.appsflyer.share.attribution.RequestError;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6011h;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C1020p;
import p093e3.ExecutorC4037n;
import p140fu.C5446b;
import p140fu.C5447c;
import p467u2.C11591n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u4.s */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0097@¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0010¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000bH\u0083@¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m29992d2 = {"Lu4/s;", "Lu4/j;", "Landroid/adservices/topics/TopicsManager;", "mTopicsManager", "<init>", "(Landroid/adservices/topics/TopicsManager;)V", "Lu4/b;", "request", "Lu4/e;", "a", "(Lu4/b;Leu/b;)Ljava/lang/Object;", "Landroid/adservices/topics/GetTopicsRequest;", "c", "(Lu4/b;)Landroid/adservices/topics/GetTopicsRequest;", "Landroid/adservices/topics/GetTopicsResponse;", Payload.RESPONSE, "d", "(Landroid/adservices/topics/GetTopicsResponse;)Lu4/e;", "getTopicsRequest", "f", "(Landroid/adservices/topics/GetTopicsRequest;Leu/b;)Ljava/lang/Object;", "b", "Landroid/adservices/topics/TopicsManager;", "ads-adservices_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
@SuppressLint({"NewApi"})
public class C11649s extends AbstractC11640j {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TopicsManager mTopicsManager;

    /* JADX INFO: renamed from: u4.s$a */
    @Metadata(m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon", m26366f = "TopicsManagerImplCommon.kt", m26367l = {RequestError.NETWORK_FAILURE}, m26368m = "getTopics$suspendImpl")
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f42691t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f42692u;

        /* JADX INFO: renamed from: w */
        public int f42694w;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f42692u = obj;
            this.f42694w |= Integer.MIN_VALUE;
            return C11649s.m45153e(C11649s.this, null, this);
        }
    }

    public C11649s(@NotNull TopicsManager mTopicsManager) {
        Intrinsics.checkNotNullParameter(mTopicsManager, "mTopicsManager");
        this.mTopicsManager = mTopicsManager;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Object m45153e(C11649s c11649s, C11632b c11632b, InterfaceC4681b<? super C11635e> interfaceC4681b) {
        a aVar;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f42694w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f42694w = i10 - Integer.MIN_VALUE;
            } else {
                aVar = c11649s.new a(interfaceC4681b);
            }
        } else {
            aVar = c11649s.new a(interfaceC4681b);
        }
        Object objM45154f = aVar.f42692u;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f42694w;
        if (i11 == 0) {
            C13947o.m52701b(objM45154f);
            GetTopicsRequest getTopicsRequestMo45147c = c11649s.mo45147c(c11632b);
            aVar.f42691t = c11649s;
            aVar.f42694w = 1;
            objM45154f = c11649s.m45154f(getTopicsRequestMo45147c, aVar);
            if (objM45154f == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c11649s = (C11649s) aVar.f42691t;
            C13947o.m52701b(objM45154f);
        }
        return c11649s.mo45148d(C11648r.m45151a(objM45154f));
    }

    @Override // p469u4.AbstractC11640j
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo45143a(@NotNull C11632b c11632b, @NotNull InterfaceC4681b<? super C11635e> interfaceC4681b) {
        return m45153e(this, c11632b, interfaceC4681b);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public GetTopicsRequest mo45147c(@NotNull C11632b request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return C11634d.f42680a.m45134b(request);
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public C11635e mo45148d(@NotNull GetTopicsResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return C11638h.f42683a.m45138a(response);
    }

    /* JADX INFO: renamed from: f */
    public final Object m45154f(GetTopicsRequest getTopicsRequest, InterfaceC4681b<? super GetTopicsResponse> interfaceC4681b) {
        C1020p c1020p = new C1020p(C5446b.m24841c(interfaceC4681b), 1);
        c1020p.m5884G();
        this.mTopicsManager.getTopics(getTopicsRequest, new ExecutorC4037n(), C11591n.m45001a(c1020p));
        Object objM5908y = c1020p.m5908y();
        if (objM5908y == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM5908y;
    }
}
