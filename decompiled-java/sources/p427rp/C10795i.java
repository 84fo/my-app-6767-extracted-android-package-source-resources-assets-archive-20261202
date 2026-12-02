package p427rp;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import com.withpersona.sdk2.inquiry.FallbackMode;
import com.withpersona.sdk2.inquiry.document.network.SubmitDocumentRequest;
import com.withpersona.sdk2.inquiry.internal.fallbackmode.C3246i;
import com.withpersona.sdk2.inquiry.internal.network.TransitionBackRequest;
import com.withpersona.sdk2.inquiry.network.core.ErrorResponse;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.p056ui.network.TransitionInquiryRequest;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6015l;
import gu.InterfaceC6009f;
import hn.AbstractC6234h;
import hn.C6249w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import mv.AbstractC8399g0;
import mv.AbstractC8403i0;
import mv.C8389b0;
import mv.C8391c0;
import np.EnumC8942h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p445sw.C11157x;
import p485up.InquiryAttributes;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;
import so.InterfaceC11070a;

/* JADX INFO: renamed from: rp.i */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J$\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J$\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b\u0018\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R(\u0010%\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001a\u0010#\u001a\u0004\b\u001f\u0010$R\u0014\u0010(\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010'¨\u0006)"}, m29992d2 = {"Lrp/i;", "Lso/a;", "Lcom/withpersona/sdk2/inquiry/FallbackMode;", "fallbackMode", "Lrp/a;", "apiController", "Lnp/h;", "environment", "Lhn/w;", "moshi", "<init>", "(Lcom/withpersona/sdk2/inquiry/FallbackMode;Lrp/a;Lnp/h;Lhn/w;)V", "Lup/e;", "attributes", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo$NetworkErrorInfo;", "c", "(Lup/e;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "sessionToken", BuildConfig.FLAVOR, "body", "Lsw/x;", "a", "(Ljava/lang/String;Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "f", "Lcom/withpersona/sdk2/inquiry/FallbackMode;", "e", "()Lcom/withpersona/sdk2/inquiry/FallbackMode;", "b", "Lrp/a;", "Lnp/h;", "d", "Lhn/w;", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/i;", "value", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/i;", "()Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/i;", "currentSession", BuildConfig.FLAVOR, "()Z", "isFallbackModeActive", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10795i implements InterfaceC11070a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final FallbackMode fallbackMode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC10787a apiController;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EnumC8942h environment;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C6249w moshi;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public C3246i currentSession;

    /* JADX INFO: renamed from: rp.i$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.fallbackmode.RealFallbackModeManager", m26366f = "RealFallbackModeManager.kt", m26367l = {49}, m26368m = "createFallbackSession")
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f39922t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f39923u;

        /* JADX INFO: renamed from: w */
        public int f39925w;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f39923u = obj;
            this.f39925w |= Integer.MIN_VALUE;
            return C10795i.this.m42454c(null, this);
        }
    }

    /* JADX INFO: renamed from: rp.i$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.fallbackmode.RealFallbackModeManager", m26366f = "RealFallbackModeManager.kt", m26367l = {68, 89, MlKitException.NOT_ENOUGH_SPACE}, m26368m = "transition")
    public static final class b extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public int f39926A;

        /* JADX INFO: renamed from: t */
        public Object f39927t;

        /* JADX INFO: renamed from: u */
        public Object f39928u;

        /* JADX INFO: renamed from: v */
        public Object f39929v;

        /* JADX INFO: renamed from: w */
        public Object f39930w;

        /* JADX INFO: renamed from: x */
        public Object f39931x;

        /* JADX INFO: renamed from: y */
        public /* synthetic */ Object f39932y;

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f39932y = obj;
            this.f39926A |= Integer.MIN_VALUE;
            return C10795i.this.mo42452a(null, null, this);
        }
    }

    /* JADX INFO: renamed from: rp.i$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.fallbackmode.RealFallbackModeManager", m26366f = "RealFallbackModeManager.kt", m26367l = {125, 137}, m26368m = "transitionBack")
    public static final class c extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public int f39934A;

        /* JADX INFO: renamed from: t */
        public Object f39935t;

        /* JADX INFO: renamed from: u */
        public Object f39936u;

        /* JADX INFO: renamed from: v */
        public Object f39937v;

        /* JADX INFO: renamed from: w */
        public Object f39938w;

        /* JADX INFO: renamed from: x */
        public Object f39939x;

        /* JADX INFO: renamed from: y */
        public /* synthetic */ Object f39940y;

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f39940y = obj;
            this.f39934A |= Integer.MIN_VALUE;
            return C10795i.this.m42457f(null, null, this);
        }
    }

    public C10795i(@NotNull FallbackMode fallbackMode, @NotNull InterfaceC10787a apiController, @NotNull EnumC8942h environment, @NotNull C6249w moshi) {
        Intrinsics.checkNotNullParameter(fallbackMode, "fallbackMode");
        Intrinsics.checkNotNullParameter(apiController, "apiController");
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        this.fallbackMode = fallbackMode;
        this.apiController = apiController;
        this.environment = environment;
        this.moshi = moshi;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0166, code lost:
    
        if (r1 == r3) goto L55;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // so.InterfaceC11070a
    @Nullable
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo42452a(@NotNull String str, @NotNull Object obj, @NotNull InterfaceC4681b<? super C11157x<?>> interfaceC4681b) {
        b bVar;
        String str2;
        Object obj2;
        C11157x c11157xM43921i;
        if (interfaceC4681b instanceof b) {
            bVar = (b) interfaceC4681b;
            int i10 = bVar.f39926A;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f39926A = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC4681b);
            }
        } else {
            bVar = new b(interfaceC4681b);
        }
        Object objMo16984a = bVar.f39932y;
        Object objM24843e = C5447c.m24843e();
        int i11 = bVar.f39926A;
        int i12 = 1;
        if (i11 != 0) {
            if (i11 == 1) {
                Object obj3 = bVar.f39928u;
                String str3 = (String) bVar.f39927t;
                C13947o.m52701b(objMo16984a);
                obj2 = obj3;
                str2 = str3;
            } else {
                if (i11 == 2) {
                    C13947o.m52701b(objMo16984a);
                    return objMo16984a;
                }
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(objMo16984a);
            }
            c11157xM43921i = (C11157x) objMo16984a;
            Intrinsics.checkNotNull(c11157xM43921i);
            return c11157xM43921i;
        }
        C13947o.m52701b(objMo16984a);
        if (this.currentSession == null) {
            str2 = str;
            InquiryAttributes c11850e = new InquiryAttributes(null, null, null, str2, this.environment, null, null, null, null, null, null, null, 4071, null);
            bVar.f39927t = str2;
            obj2 = obj;
            bVar.f39928u = obj2;
            bVar.f39926A = 1;
            if (m42454c(c11850e, bVar) != objM24843e) {
            }
            return objM24843e;
        }
        str2 = str;
        obj2 = obj;
        C3246i c3246i = this.currentSession;
        if (c3246i != null) {
            c3246i.m17007f();
        }
        String str4 = null;
        Object[] objArr = 0;
        if (obj2 instanceof SubmitDocumentRequest) {
            C11157x c11157xM43921i2 = C11157x.m43921i(null);
            Intrinsics.checkNotNull(c11157xM43921i2);
            return c11157xM43921i2;
        }
        if (!(obj2 instanceof TransitionInquiryRequest)) {
            if (!(obj2 instanceof List) || ((Collection) obj2).isEmpty()) {
                C11157x c11157xM43921i3 = C11157x.m43921i(null);
                Intrinsics.checkNotNull(c11157xM43921i3);
                return c11157xM43921i3;
            }
            if (CollectionsKt.m30033d0((List) obj2) instanceof C8391c0.c) {
                C8391c0.a aVar = new C8391c0.a(str4, i12, objArr == true ? 1 : 0);
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : (Iterable) obj2) {
                    if (obj4 instanceof C8391c0.c) {
                        arrayList.add(obj4);
                    }
                }
                int size = arrayList.size();
                int i13 = 0;
                while (i13 < size) {
                    Object obj5 = arrayList.get(i13);
                    i13++;
                    aVar.m34234c((C8391c0.c) obj5);
                }
                C8391c0 c8391c0M34235d = aVar.m34235d();
                InterfaceC10787a interfaceC10787a = this.apiController;
                bVar.f39927t = C6015l.m26378a(str2);
                bVar.f39928u = C6015l.m26378a(obj2);
                bVar.f39929v = C6015l.m26378a(c8391c0M34235d);
                bVar.f39926A = 3;
                objMo16984a = interfaceC10787a.mo16984a(str2, c8391c0M34235d, bVar);
            } else {
                c11157xM43921i = C11157x.m43921i(null);
            }
            Intrinsics.checkNotNull(c11157xM43921i);
            return c11157xM43921i;
        }
        AbstractC6234h abstractC6234hM27071c = this.moshi.m27071c(TransitionInquiryRequest.class);
        String json = abstractC6234hM27071c.toJson(obj2);
        AbstractC8399g0.Companion aVar2 = AbstractC8399g0.INSTANCE;
        Intrinsics.checkNotNull(json);
        AbstractC8399g0 abstractC8399g0M34415c = aVar2.m34415c(json, C8389b0.INSTANCE.m34189a("application/json"));
        InterfaceC10787a interfaceC10787a2 = this.apiController;
        bVar.f39927t = C6015l.m26378a(str2);
        bVar.f39928u = C6015l.m26378a(obj2);
        bVar.f39929v = C6015l.m26378a(abstractC6234hM27071c);
        bVar.f39930w = C6015l.m26378a(json);
        bVar.f39931x = C6015l.m26378a(abstractC8399g0M34415c);
        bVar.f39926A = 2;
        Object objMo16984a2 = interfaceC10787a2.mo16984a(str2, abstractC8399g0M34415c, bVar);
        if (objMo16984a2 != objM24843e) {
            return objMo16984a2;
        }
        return objM24843e;
    }

    @Override // so.InterfaceC11070a
    /* JADX INFO: renamed from: b */
    public boolean mo42453b() {
        return getFallbackMode() == FallbackMode.ALWAYS;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: c */
    public final Object m42454c(@NotNull InquiryAttributes c11850e, @NotNull InterfaceC4681b<? super InternalErrorInfo.NetworkErrorInfo> interfaceC4681b) {
        a aVar;
        Object objMo16985b;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f39925w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f39925w = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC4681b);
            }
        } else {
            aVar = new a(interfaceC4681b);
        }
        Object obj = aVar.f39923u;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f39925w;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            InterfaceC10787a interfaceC10787a = this.apiController;
            aVar.f39922t = C6015l.m26378a(c11850e);
            aVar.f39925w = 1;
            objMo16985b = interfaceC10787a.mo16985b(c11850e, aVar);
            if (objMo16985b == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            objMo16985b = ((C13946n) obj).getValue();
        }
        if (C13946n.m52697h(objMo16985b)) {
            this.currentSession = (C3246i) objMo16985b;
        }
        if (C13946n.m52694e(objMo16985b) != null) {
            return new InternalErrorInfo.NetworkErrorInfo(0, "Failed to create fallback session.", false, null, 8, null);
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final C3246i getCurrentSession() {
        return this.currentSession;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public FallbackMode getFallbackMode() {
        return this.fallbackMode;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Nullable
    /* JADX INFO: renamed from: f */
    public Object m42457f(@NotNull String str, @NotNull Object obj, @NotNull InterfaceC4681b<? super C11157x<?>> interfaceC4681b) {
        c cVar;
        String str2;
        Object obj2 = obj;
        if (interfaceC4681b instanceof c) {
            cVar = (c) interfaceC4681b;
            int i10 = cVar.f39934A;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f39934A = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC4681b);
            }
        } else {
            cVar = new c(interfaceC4681b);
        }
        Object obj3 = cVar.f39940y;
        Object objM24843e = C5447c.m24843e();
        int i11 = cVar.f39934A;
        if (i11 == 0) {
            C13947o.m52701b(obj3);
            if (!(obj2 instanceof TransitionBackRequest)) {
                AbstractC8403i0.Companion companion = AbstractC8403i0.INSTANCE;
                String json = this.moshi.m27071c(ErrorResponse.class).toJson(ErrorResponse.Companion.create("Body is not a TransitionBackRequest"));
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                C11157x c11157xM43919c = C11157x.m43919c(0, companion.m34488c(json, C8389b0.INSTANCE.m34189a("application/json")));
                Intrinsics.checkNotNullExpressionValue(c11157xM43919c, "error(...)");
                return c11157xM43919c;
            }
            if (this.currentSession == null) {
                str2 = str;
                InquiryAttributes c11850e = new InquiryAttributes(null, null, null, str2, this.environment, null, null, null, null, null, null, null, 4071, null);
                cVar.f39935t = str2;
                cVar.f39936u = obj2;
                cVar.f39934A = 1;
                if (m42454c(c11850e, cVar) != objM24843e) {
                }
            }
            str2 = str;
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj3);
                return obj3;
            }
            obj2 = cVar.f39936u;
            String str3 = (String) cVar.f39935t;
            C13947o.m52701b(obj3);
            str2 = str3;
        }
        C3246i c3246i = this.currentSession;
        if (c3246i != null) {
            c3246i.m17008g();
        }
        AbstractC6234h abstractC6234hM27071c = this.moshi.m27071c(TransitionBackRequest.class);
        String json2 = abstractC6234hM27071c.toJson(obj2);
        AbstractC8399g0.Companion aVar = AbstractC8399g0.INSTANCE;
        Intrinsics.checkNotNull(json2);
        AbstractC8399g0 abstractC8399g0M34415c = aVar.m34415c(json2, C8389b0.INSTANCE.m34189a("application/json"));
        InterfaceC10787a interfaceC10787a = this.apiController;
        cVar.f39935t = C6015l.m26378a(str2);
        cVar.f39936u = C6015l.m26378a(obj2);
        cVar.f39937v = C6015l.m26378a(abstractC6234hM27071c);
        cVar.f39938w = C6015l.m26378a(json2);
        cVar.f39939x = C6015l.m26378a(abstractC8399g0M34415c);
        cVar.f39934A = 2;
        Object objMo16986c = interfaceC10787a.mo16986c(str2, abstractC8399g0M34415c, cVar);
        return objMo16986c == objM24843e ? objM24843e : objMo16986c;
    }
}
