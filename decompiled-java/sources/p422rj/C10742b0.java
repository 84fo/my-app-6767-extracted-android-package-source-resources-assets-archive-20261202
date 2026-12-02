package p422rj;

import android.content.Context;
import android.graphics.Bitmap;
import cl.C1672g;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.roblox.platform.http.interfaces.ThumbnailsInterface;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.List;
import java.util.function.Consumer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.C1063z2;
import p019av.InterfaceC1021p0;
import p069d7.C3583a;
import p140fu.C5447c;
import p265l6.C7447d0;
import p265l6.C7471v;
import p265l6.InterfaceC7463n;
import p265l6.InterfaceC7468s;
import p391ql.C10282a;
import p391ql.C10283b;
import p584y6.C13150i;
import p584y6.ImageRequest;
import p584y6.InterfaceC13152k;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rj.b0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ\"\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000f¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000f¢\u0006\u0004\b\u0014\u0010\u0015R(\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0012\u0010\u0017\u0012\u0004\b\u001c\u0010\u0003\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m29992d2 = {"Lrj/b0;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "url", "Landroid/graphics/Bitmap;", "a", "(Landroid/content/Context;Ljava/lang/String;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "userId", "d", "(Landroid/content/Context;JLeu/b;)Ljava/lang/Object;", "Ljava/util/function/Consumer;", "callback", BuildConfig.FLAVOR, "b", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/function/Consumer;)V", "c", "(Landroid/content/Context;JLjava/util/function/Consumer;)V", "Lkotlin/coroutines/CoroutineContext;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "setCoroutineContext", "(Lkotlin/coroutines/CoroutineContext;)V", "getCoroutineContext$annotations", "coroutineContext", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10742b0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C10742b0 f39781a = new C10742b0();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static CoroutineContext coroutineContext = C0979g1.m5662b().plus(C1063z2.m5969b(null, 1, null));

    /* JADX INFO: renamed from: rj.b0$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", "Landroid/graphics/Bitmap;", "<anonymous>", "(Lav/p0;)Landroid/graphics/Bitmap;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.ThumbnailFetcher$fetchThumbnail$3$1", m26366f = "ThumbnailFetcher.kt", m26367l = {43}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Bitmap>, Object> {

        /* JADX INFO: renamed from: t */
        public int f39783t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ InterfaceC7468s f39784u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ ImageRequest f39785v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC7468s interfaceC7468s, ImageRequest imageRequest, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f39784u = interfaceC7468s;
            this.f39785v = imageRequest;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new a(this.f39784u, this.f39785v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Bitmap> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f39783t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC7468s interfaceC7468s = this.f39784u;
                ImageRequest imageRequest = this.f39785v;
                this.f39783t = 1;
                obj = interfaceC7468s.mo31122a(imageRequest, this);
                if (obj == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            InterfaceC7463n image = ((InterfaceC13152k) obj).getImage();
            if (image != null) {
                return C7471v.m31149g(image, 0, 0, 3, null);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: rj.b0$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.ThumbnailFetcher$fetchThumbnailWithCallback$1", m26366f = "ThumbnailFetcher.kt", m26367l = {97}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f39786t;

        /* JADX INFO: renamed from: u */
        public int f39787u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Consumer<Bitmap> f39788v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ Context f39789w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ String f39790x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Consumer<Bitmap> consumer, Context context, String str, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f39788v = consumer;
            this.f39789w = context;
            this.f39790x = str;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new b(this.f39788v, this.f39789w, this.f39790x, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Consumer consumer;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f39787u;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                Consumer<Bitmap> consumer2 = this.f39788v;
                C10742b0 c10742b0 = C10742b0.f39781a;
                Context context = this.f39789w;
                String str = this.f39790x;
                this.f39786t = consumer2;
                this.f39787u = 1;
                Object objM42246a = c10742b0.m42246a(context, str, this);
                if (objM42246a == objM24843e) {
                    return objM24843e;
                }
                consumer = consumer2;
                obj = objM42246a;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                consumer = (Consumer) this.f39786t;
                C13947o.m52701b(obj);
            }
            consumer.accept(obj);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: rj.b0$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.ThumbnailFetcher$fetchUserThumbnailWithCallback$1", m26366f = "ThumbnailFetcher.kt", m26367l = {116}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f39791t;

        /* JADX INFO: renamed from: u */
        public int f39792u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Consumer<Bitmap> f39793v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ Context f39794w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ long f39795x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Consumer<Bitmap> consumer, Context context, long j10, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f39793v = consumer;
            this.f39794w = context;
            this.f39795x = j10;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new c(this.f39793v, this.f39794w, this.f39795x, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Consumer consumer;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f39792u;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                Consumer<Bitmap> consumer2 = this.f39793v;
                C10742b0 c10742b0 = C10742b0.f39781a;
                Context context = this.f39794w;
                long j10 = this.f39795x;
                this.f39791t = consumer2;
                this.f39792u = 1;
                Object objM42249d = c10742b0.m42249d(context, j10, this);
                if (objM42249d == objM24843e) {
                    return objM24843e;
                }
                consumer = consumer2;
                obj = objM42249d;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                consumer = (Consumer) this.f39791t;
                C13947o.m52701b(obj);
            }
            consumer.accept(obj);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: rj.b0$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.ThumbnailFetcher", m26366f = "ThumbnailFetcher.kt", m26367l = {Barcode.FORMAT_EAN_8, 80}, m26368m = "loadUserThumbnail", m26369v = 1)
    public static final class d extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public int f39796A;

        /* JADX INFO: renamed from: t */
        public Object f39797t;

        /* JADX INFO: renamed from: u */
        public Object f39798u;

        /* JADX INFO: renamed from: v */
        public Object f39799v;

        /* JADX INFO: renamed from: w */
        public long f39800w;

        /* JADX INFO: renamed from: x */
        public int f39801x;

        /* JADX INFO: renamed from: y */
        public /* synthetic */ Object f39802y;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f39802y = obj;
            this.f39796A |= Integer.MIN_VALUE;
            return C10742b0.this.m42249d(null, 0L, this);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object m42246a(@NotNull Context context, @Nullable String str, @NotNull InterfaceC4681b<? super Bitmap> interfaceC4681b) {
        if (str == null || str.length() == 0) {
            str = null;
        }
        if (str == null) {
            return null;
        }
        Object objM5707g = C0987i.m5707g(coroutineContext, new a(C7447d0.m31035a(context), C13150i.m50324j(new ImageRequest.a(context).m50267c(str), new C3583a()).m50266b(), null), interfaceC4681b);
        return objM5707g == C5447c.m24843e() ? objM5707g : (Bitmap) objM5707g;
    }

    /* JADX INFO: renamed from: b */
    public final void m42247b(@NotNull Context context, @Nullable String url, @NotNull Consumer<Bitmap> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0997k.m5804d(C1025q0.m5911a(coroutineContext), null, null, new b(callback, context, url, null), 3, null);
    }

    /* JADX INFO: renamed from: c */
    public final void m42248c(@NotNull Context context, long userId, @NotNull Consumer<Bitmap> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0997k.m5804d(C1025q0.m5911a(coroutineContext), null, null, new c(callback, context, userId, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0119 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    @Nullable
    /* JADX INFO: renamed from: d */
    public final Object m42249d(@NotNull Context context, long j10, @NotNull InterfaceC4681b<? super Bitmap> interfaceC4681b) {
        d dVar;
        String str;
        Context context2;
        String str2;
        Object objM52691b;
        Object objM42246a;
        C10282a c10282a;
        long j11 = j10;
        if (interfaceC4681b instanceof d) {
            dVar = (d) interfaceC4681b;
            int i10 = dVar.f39796A;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f39796A = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC4681b);
            }
        } else {
            dVar = new d(interfaceC4681b);
        }
        d dVar2 = dVar;
        Object avatarHeadshot = dVar2.f39802y;
        Object objM24843e = C5447c.m24843e();
        int i11 = dVar2.f39796A;
        String str3 = null;
        if (i11 == 0) {
            C13947o.m52701b(avatarHeadshot);
            String strM42350f = C10761u.m42345c().m42350f(j11);
            str = !(strM42350f == null || strM42350f.length() == 0) ? strM42350f : null;
            if (str == null) {
                try {
                    C13946n.Companion companion = C13946n.INSTANCE;
                    ThumbnailsInterface thumbnailsInterfaceMo9079f = C1672g.m9085d().mo9079f();
                    String strValueOf = String.valueOf(j11);
                    dVar2.f39797t = context;
                    dVar2.f39798u = C6015l.m26378a(str);
                    dVar2.f39799v = C6015l.m26378a(this);
                    dVar2.f39800w = j11;
                    dVar2.f39801x = 0;
                    dVar2.f39796A = 1;
                    avatarHeadshot = thumbnailsInterfaceMo9079f.getAvatarHeadshot(strValueOf, ThumbnailsInterface.HEADSHOT_SIZE_150X150, ThumbnailsInterface.FORMAT_PNG, false, dVar2);
                    if (avatarHeadshot != objM24843e) {
                        context2 = context;
                        str2 = str;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    context2 = context;
                    str2 = str;
                    C13946n.Companion companion2 = C13946n.INSTANCE;
                    objM52691b = C13946n.m52691b(C13947o.m52700a(th));
                }
            } else {
                context2 = context;
                str3 = str;
                dVar2.f39797t = C6015l.m26378a(context2);
                dVar2.f39798u = C6015l.m26378a(str);
                dVar2.f39799v = C6015l.m26378a(str3);
                dVar2.f39800w = j11;
                dVar2.f39796A = 2;
                objM42246a = m42246a(context2, str3, dVar2);
                if (objM42246a != objM24843e) {
                    return objM42246a;
                }
            }
            return objM24843e;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(avatarHeadshot);
            return avatarHeadshot;
        }
        j11 = dVar2.f39800w;
        str2 = (String) dVar2.f39798u;
        context2 = (Context) dVar2.f39797t;
        try {
            C13947o.m52701b(avatarHeadshot);
        } catch (Throwable th3) {
            th = th3;
            C13946n.Companion companion3 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th));
        }
        List<C10282a> list = ((C10283b) avatarHeadshot).data;
        String str4 = (list == null || (c10282a = (C10282a) CollectionsKt.firstOrNull(list)) == null) ? null : c10282a.imageUrl;
        if (str4 == null || str4.length() == 0) {
            str4 = null;
        }
        objM52691b = C13946n.m52691b(str4);
        str = str2;
        if (C13946n.m52696g(objM52691b)) {
            objM52691b = null;
        }
        String str5 = (String) objM52691b;
        if (str5 != null) {
            C10761u.m42345c().m42352h(j11, str5);
            str3 = str5;
        }
        dVar2.f39797t = C6015l.m26378a(context2);
        dVar2.f39798u = C6015l.m26378a(str);
        dVar2.f39799v = C6015l.m26378a(str3);
        dVar2.f39800w = j11;
        dVar2.f39796A = 2;
        objM42246a = m42246a(context2, str3, dVar2);
        if (objM42246a != objM24843e) {
            return objM24843e;
        }
        return objM42246a;
    }
}
