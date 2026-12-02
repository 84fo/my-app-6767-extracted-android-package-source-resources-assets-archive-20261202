package p552x6;

import com.google.mlkit.vision.barcode.common.Barcode;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mv.AbstractC8399g0;
import mv.AbstractC8403i0;
import mv.C8397f0;
import mv.C8401h0;
import mv.C8422y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.C4722e;
import p115ew.C4728h;
import p115ew.InterfaceC4726g;
import p140fu.C5447c;
import p471u6.C11660j;
import p471u6.InterfaceC11666p;
import p471u6.NetworkHeaders;
import p471u6.NetworkRequest;
import p471u6.NetworkResponse;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Pair;

/* JADX INFO: renamed from: x6.e */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0082@¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0014\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0082@¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u00020\f*\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"Lu6/o;", "Lmv/f0;", "h", "(Lu6/o;Leu/b;)Ljava/lang/Object;", "Lu6/p;", "Lew/h;", "d", "(Lu6/p;Leu/b;)Ljava/lang/Object;", "Lmv/h0;", "Lu6/q;", "g", "(Lmv/h0;)Lu6/q;", "Lu6/n;", "Lmv/y;", "e", "(Lu6/n;)Lmv/y;", "f", "(Lmv/y;)Lu6/n;", "coil-network-okhttp"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12796e {

    /* JADX INFO: renamed from: x6.e$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "coil3.network.okhttp.internal.UtilsKt", m26366f = "utils.kt", m26367l = {39}, m26368m = "readByteString")
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f46480t;

        /* JADX INFO: renamed from: u */
        public Object f46481u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f46482v;

        /* JADX INFO: renamed from: w */
        public int f46483w;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f46482v = obj;
            this.f46483w |= Integer.MIN_VALUE;
            return C12796e.m48680d(null, this);
        }
    }

    /* JADX INFO: renamed from: x6.e$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "coil3.network.okhttp.internal.UtilsKt", m26366f = "utils.kt", m26367l = {Barcode.FORMAT_EAN_13}, m26368m = "toRequest")
    public static final class b extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f46484t;

        /* JADX INFO: renamed from: u */
        public Object f46485u;

        /* JADX INFO: renamed from: v */
        public Object f46486v;

        /* JADX INFO: renamed from: w */
        public Object f46487w;

        /* JADX INFO: renamed from: x */
        public /* synthetic */ Object f46488x;

        /* JADX INFO: renamed from: y */
        public int f46489y;

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f46488x = obj;
            this.f46489y |= Integer.MIN_VALUE;
            return C12796e.m48684h(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m48680d(InterfaceC11666p interfaceC11666p, InterfaceC4681b<? super C4728h> interfaceC4681b) {
        a aVar;
        C4722e c4722e;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f46483w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f46483w = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC4681b);
            }
        } else {
            aVar = new a(interfaceC4681b);
        }
        Object obj = aVar.f46482v;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f46483w;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            C4722e c4722e2 = new C4722e();
            aVar.f46480t = C6015l.m26378a(interfaceC11666p);
            aVar.f46481u = c4722e2;
            aVar.f46483w = 1;
            if (interfaceC11666p.m45212D(c4722e2, aVar) == objM24843e) {
                return objM24843e;
            }
            c4722e = c4722e2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4722e = (C4722e) aVar.f46481u;
            C13947o.m52701b(obj);
        }
        return c4722e.mo22371J2();
    }

    /* JADX INFO: renamed from: e */
    public static final C8422y m48681e(NetworkHeaders networkHeaders) {
        C8422y.a aVar = new C8422y.a();
        for (Map.Entry<String, List<String>> entry : networkHeaders.m45201b().entrySet()) {
            String key = entry.getKey();
            Iterator<String> it = entry.getValue().iterator();
            while (it.hasNext()) {
                aVar.m34583e(key, it.next());
            }
        }
        return aVar.m34584f();
    }

    /* JADX INFO: renamed from: f */
    public static final NetworkHeaders m48682f(C8422y c8422y) {
        NetworkHeaders.a aVar = new NetworkHeaders.a();
        for (Pair<? extends String, ? extends String> pair : c8422y) {
            aVar.m45204a(pair.m29998a(), pair.m29999b());
        }
        return aVar.m45205b();
    }

    /* JADX INFO: renamed from: g */
    public static final NetworkResponse m48683g(C8401h0 c8401h0) {
        InterfaceC4726g source;
        int code = c8401h0.getCode();
        long sentRequestAtMillis = c8401h0.getSentRequestAtMillis();
        long receivedResponseAtMillis = c8401h0.getReceivedResponseAtMillis();
        NetworkHeaders networkHeadersM48682f = m48682f(c8401h0.getHeaders());
        AbstractC8403i0 body = c8401h0.getBody();
        return new NetworkResponse(code, sentRequestAtMillis, receivedResponseAtMillis, networkHeadersM48682f, (body == null || (source = body.getCom.appsflyer.sdk_base.referrer.Payload.SOURCE java.lang.String()) == null) ? null : C11660j.m45172a(source), c8401h0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public static final Object m48684h(NetworkRequest networkRequest, InterfaceC4681b<? super C8397f0> interfaceC4681b) {
        b bVar;
        C8397f0.a aVar;
        String str;
        C8397f0.a aVar2;
        C8397f0.a aVar3;
        NetworkRequest networkRequest2;
        String str2;
        if (interfaceC4681b instanceof b) {
            bVar = (b) interfaceC4681b;
            int i10 = bVar.f46489y;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f46489y = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC4681b);
            }
        } else {
            bVar = new b(interfaceC4681b);
        }
        Object obj = bVar.f46488x;
        Object objM24843e = C5447c.m24843e();
        int i11 = bVar.f46489y;
        AbstractC8399g0 abstractC8399g0M34409i = null;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            aVar = new C8397f0.a();
            aVar.m34402t(networkRequest.getUrl());
            String method = networkRequest.getMethod();
            InterfaceC11666p body = networkRequest.getBody();
            if (body != null) {
                bVar.f46484t = networkRequest;
                bVar.f46485u = aVar;
                bVar.f46486v = aVar;
                bVar.f46487w = method;
                bVar.f46489y = 1;
                Object objM48680d = m48680d(body, bVar);
                if (objM48680d == objM24843e) {
                    return objM24843e;
                }
                aVar3 = aVar;
                obj = objM48680d;
                networkRequest2 = networkRequest;
                str2 = method;
                aVar2 = aVar3;
            } else {
                str = method;
                aVar2 = aVar;
            }
            String str3 = str;
            networkRequest2 = networkRequest;
            str2 = str3;
            aVar3 = aVar;
            aVar3.m34397o(str2, abstractC8399g0M34409i);
            aVar2.m34396n(m48681e(networkRequest2.getHeaders()));
            return aVar2.m34384b();
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str2 = (String) bVar.f46487w;
        aVar3 = (C8397f0.a) bVar.f46486v;
        aVar2 = (C8397f0.a) bVar.f46485u;
        networkRequest2 = (NetworkRequest) bVar.f46484t;
        C13947o.m52701b(obj);
        C4728h c4728h = (C4728h) obj;
        if (c4728h != null) {
            abstractC8399g0M34409i = AbstractC8399g0.Companion.m34409i(AbstractC8399g0.INSTANCE, c4728h, null, 1, null);
        } else {
            NetworkRequest networkRequest3 = networkRequest2;
            str = str2;
            networkRequest = networkRequest3;
            aVar = aVar3;
            String str4 = str;
            networkRequest2 = networkRequest;
            str2 = str4;
            aVar3 = aVar;
        }
        aVar3.m34397o(str2, abstractC8399g0M34409i);
        aVar2.m34396n(m48681e(networkRequest2.getHeaders()));
        return aVar2.m34384b();
    }
}
