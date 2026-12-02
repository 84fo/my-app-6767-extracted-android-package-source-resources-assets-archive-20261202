package p533wi;

import bh.C1250b1;
import cl.C1672g;
import com.github.luben.zstd.BuildConfig;
import com.roblox.platform.http.interfaces.ThumbnailsInterface;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.ArrayList;
import java.util.List;
import mh.C8064a;
import mh.C8065b;
import mw.C8426c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p294mi.C8068c;
import p294mi.C8075j;
import p391ql.C10282a;
import p391ql.C10283b;
import p593yh.C13263b;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: wi.g */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\u001a\u0018\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0018\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001e\u0010\b\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u0006H\u0086@¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {BuildConfig.FLAVOR, "userId", BuildConfig.FLAVOR, "c", "(JLeu/b;)Ljava/lang/Object;", "a", BuildConfig.FLAVOR, "userIds", "b", "(Ljava/util/List;Leu/b;)Ljava/lang/Object;", "NativeShell_googleProdRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12597g {

    /* JADX INFO: renamed from: wi.g$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.job.UserJobsKt", m26366f = "UserJobs.kt", m26367l = {36}, m26368m = "fetchAvatarHeadshots", m26369v = 1)
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f46043t;

        /* JADX INFO: renamed from: u */
        public Object f46044u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f46045v;

        /* JADX INFO: renamed from: w */
        public int f46046w;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f46045v = obj;
            this.f46046w |= Integer.MIN_VALUE;
            return C12597g.m48212b(null, this);
        }
    }

    /* JADX INFO: renamed from: wi.g$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.job.UserJobsKt$fetchUserAndHeadshot$2", m26366f = "UserJobs.kt", m26367l = {24}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f46047t;

        /* JADX INFO: renamed from: u */
        public Object f46048u;

        /* JADX INFO: renamed from: v */
        public Object f46049v;

        /* JADX INFO: renamed from: w */
        public Object f46050w;

        /* JADX INFO: renamed from: x */
        public Object f46051x;

        /* JADX INFO: renamed from: y */
        public int f46052y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ long f46053z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j10, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f46053z = j10;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new b(this.f46053z, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f46052y;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                String strM6769Z = C1250b1.m6769Z(this.f46053z);
                C8075j c8075jM32877i = C8068c.m32877i(strM6769Z, null, null);
                String strM32884a = c8075jM32877i.m32884a();
                JSONObject jSONObject = new JSONObject(strM32884a);
                C8064a c8064a = new C8064a(jSONObject.optLong("id", -1L), jSONObject.optString("displayName"));
                C8065b.m32853b().m32857e(c8064a);
                long j10 = this.f46053z;
                this.f46047t = C6015l.m26378a(strM6769Z);
                this.f46048u = C6015l.m26378a(c8075jM32877i);
                this.f46049v = C6015l.m26378a(strM32884a);
                this.f46050w = C6015l.m26378a(jSONObject);
                this.f46051x = C6015l.m26378a(c8064a);
                this.f46052y = 1;
                if (C12597g.m48211a(j10, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static final Object m48211a(long j10, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM48212b = m48212b(C7218o.m30201d(C6005b.m26364d(j10)), interfaceC4681b);
        return objM48212b == C5447c.m24843e() ? objM48212b : Unit.f28062a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Nullable
    /* JADX INFO: renamed from: b */
    public static final Object m48212b(@NotNull List<Long> list, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        a aVar;
        C8064a c8064aM32856d;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f46046w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f46046w = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC4681b);
            }
        } else {
            aVar = new a(interfaceC4681b);
        }
        a aVar2 = aVar;
        Object avatarHeadshot = aVar2.f46045v;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar2.f46046w;
        if (i11 == 0) {
            C13947o.m52701b(avatarHeadshot);
            if (list.isEmpty()) {
                return Unit.f28062a;
            }
            String strM0 = CollectionsKt.m30042m0(list, ",", null, null, 0, null, null, 62, null);
            ThumbnailsInterface thumbnailsInterfaceMo9079f = C1672g.m9085d().mo9079f();
            aVar2.f46043t = C6015l.m26378a(list);
            aVar2.f46044u = C6015l.m26378a(strM0);
            aVar2.f46046w = 1;
            avatarHeadshot = thumbnailsInterfaceMo9079f.getAvatarHeadshot(strM0, ThumbnailsInterface.HEADSHOT_SIZE_150X150, ThumbnailsInterface.FORMAT_PNG, false, aVar2);
            if (avatarHeadshot == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(avatarHeadshot);
        }
        List listM30200c = C7218o.m30200c();
        for (C10282a c10282a : ((C10283b) avatarHeadshot).data) {
            String str = c10282a.imageUrl;
            if (str != null && str.length() != 0 && (c8064aM32856d = C8065b.m32853b().m32856d(c10282a.targetId)) != null) {
                c8064aM32856d.m32848e(c10282a.imageUrl);
            }
            listM30200c.add(C6005b.m26364d(c10282a.targetId));
        }
        C8426c.m34652d().m34659j(new C13263b(new ArrayList(C7218o.m30198a(listM30200c))));
        return Unit.f28062a;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public static final Object m48213c(long j10, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM5707g = C0987i.m5707g(C0979g1.m5662b(), new b(j10, null), interfaceC4681b);
        return objM5707g == C5447c.m24843e() ? objM5707g : Unit.f28062a;
    }
}
