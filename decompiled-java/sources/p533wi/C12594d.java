package p533wi;

import bi.C1336h;
import cl.C1672g;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import mv.AbstractC8403i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p019av.AbstractC1003l0;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p275ll.C7605a;
import p275ll.C7606b;
import p275ll.C7607c;
import p275ll.C7608d;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: wi.d */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a0\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007\u001a\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0086@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {BuildConfig.FLAVOR, "conversationId", BuildConfig.FLAVOR, "conversationGuid", "message", "Lzt/n;", "b", "(JLjava/lang/String;Ljava/lang/String;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "a", "(JLjava/lang/String;Leu/b;)Ljava/lang/Object;", "NativeShell_googleProdRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12594d {

    /* JADX INFO: renamed from: wi.d$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)Z"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.job.ChatJobsKt$markConversationAsRead$2", m26366f = "ChatJobs.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Boolean>, Object> {

        /* JADX INFO: renamed from: t */
        public int f46017t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ String f46018u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ long f46019v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, long j10, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f46018u = str;
            this.f46019v = j10;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new a(this.f46018u, this.f46019v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Boolean> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            boolean zM30301c;
            C5447c.m24843e();
            if (this.f46017t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            if (C1336h.m7066a().mo7430z2()) {
                AbstractC8403i0 abstractC8403i0M43923a = C1672g.m9085d().mo9076c().markConversations(new C7605a(new String[]{this.f46018u})).mo21263j().m43923a();
                Intrinsics.checkNotNull(abstractC8403i0M43923a);
                zM30301c = Intrinsics.m30301c("success", new JSONObject(abstractC8403i0M43923a.m34484h()).optString("status"));
            } else {
                AbstractC8403i0 abstractC8403i0M43923a2 = C1672g.m9085d().mo9076c().markConversations(new C7606b(new long[]{this.f46019v})).mo21263j().m43923a();
                Intrinsics.checkNotNull(abstractC8403i0M43923a2);
                zM30301c = Intrinsics.m30301c("success", new JSONObject(abstractC8403i0M43923a2.m34484h()).optString("status"));
            }
            return C6005b.m26361a(zM30301c);
        }
    }

    /* JADX INFO: renamed from: wi.d$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.job.ChatJobsKt", m26366f = "ChatJobs.kt", m26367l = {23}, m26368m = "sendChatMessage", m26369v = 1)
    public static final class b extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public long f46020t;

        /* JADX INFO: renamed from: u */
        public Object f46021u;

        /* JADX INFO: renamed from: v */
        public Object f46022v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f46023w;

        /* JADX INFO: renamed from: x */
        public int f46024x;

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f46023w = obj;
            this.f46024x |= Integer.MIN_VALUE;
            Object objM48203b = C12594d.m48203b(0L, null, null, this);
            return objM48203b == C5447c.m24843e() ? objM48203b : C13946n.m52690a(objM48203b);
        }
    }

    /* JADX INFO: renamed from: wi.d$c */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Lzt/n;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)Lzt/n;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.job.ChatJobsKt$sendChatMessage$2", m26366f = "ChatJobs.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super C13946n<? extends String>>, Object> {

        /* JADX INFO: renamed from: t */
        public int f46025t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ String f46026u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f46027v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ long f46028w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, String str2, long j10, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f46026u = str;
            this.f46027v = str2;
            this.f46028w = j10;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new c(this.f46026u, this.f46027v, this.f46028w, interfaceC4681b);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C13946n<String>> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object objM52691b;
            C5447c.m24843e();
            if (this.f46025t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            String[] strArr = {this.f46026u};
            AbstractC8403i0 abstractC8403i0M43923a = (C1336h.m7066a().mo7430z2() ? C1672g.m9085d().mo9076c().sendMessages(new C7607c(this.f46027v, strArr)).mo21263j() : C1672g.m9085d().mo9076c().sendMessages(new C7608d(this.f46028w, strArr)).mo21263j()).m43923a();
            Intrinsics.checkNotNull(abstractC8403i0M43923a);
            JSONArray jSONArray = new JSONObject(abstractC8403i0M43923a.m34484h()).getJSONArray("messages");
            if (jSONArray.length() > 0) {
                JSONObject jSONObject = jSONArray.getJSONObject(0);
                String string = jSONObject.getString("status");
                if (Intrinsics.m30301c("success", string)) {
                    C13946n.Companion companion = C13946n.INSTANCE;
                    objM52691b = C13946n.m52691b(jSONObject.getString("id"));
                } else {
                    C13946n.Companion companion2 = C13946n.INSTANCE;
                    Intrinsics.checkNotNull(string);
                    objM52691b = C13946n.m52691b(C13947o.m52700a(new C12595e(string, "Send Failed")));
                }
            } else {
                C13946n.Companion companion3 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(new C12595e("failed", "No messages in the response")));
            }
            return C13946n.m52690a(objM52691b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C13946n<? extends String>> interfaceC4681b) {
            return invoke2(interfaceC1021p0, (InterfaceC4681b<? super C13946n<String>>) interfaceC4681b);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static final Object m48202a(long j10, @Nullable String str, @NotNull InterfaceC4681b<? super Boolean> interfaceC4681b) {
        return C0987i.m5707g(C0979g1.m5662b(), new a(str, j10, null), interfaceC4681b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: b */
    public static final Object m48203b(long j10, @Nullable String str, @NotNull String str2, @NotNull InterfaceC4681b<? super C13946n<String>> interfaceC4681b) {
        b bVar;
        if (interfaceC4681b instanceof b) {
            bVar = (b) interfaceC4681b;
            int i10 = bVar.f46024x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f46024x = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC4681b);
            }
        } else {
            bVar = new b(interfaceC4681b);
        }
        Object objM5707g = bVar.f46023w;
        Object objM24843e = C5447c.m24843e();
        int i11 = bVar.f46024x;
        if (i11 == 0) {
            C13947o.m52701b(objM5707g);
            AbstractC1003l0 abstractC1003l0M5662b = C0979g1.m5662b();
            c cVar = new c(str2, str, j10, null);
            bVar.f46021u = C6015l.m26378a(str);
            bVar.f46022v = C6015l.m26378a(str2);
            bVar.f46020t = j10;
            bVar.f46024x = 1;
            objM5707g = C0987i.m5707g(abstractC1003l0M5662b, cVar, bVar);
            if (objM5707g == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(objM5707g);
        }
        return ((C13946n) objM5707g).getValue();
    }
}
