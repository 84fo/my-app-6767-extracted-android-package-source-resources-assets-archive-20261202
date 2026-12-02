package p176hj;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.core.graphics.drawable.IconCompat;
import bh.C1300q0;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.roblox.client.ossearch.C2988e;
import com.roblox.platform.http.returntypes.ossearch.SearchIndexItem;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.C0987i;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p284m2.C7866c;
import p284m2.C7868e;
import p340ok.C9721q;
import p422rj.C10742b0;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: hj.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001aC\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a,\u0010\u0016\u001a\u00020\u0015*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m29992d2 = {"Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;", "Landroid/content/Context;", "context", "Landroid/graphics/Bitmap;", "thumbnail", BuildConfig.FLAVOR, "shortcutId", "Lkotlin/Function1;", "Landroid/content/Intent;", BuildConfig.FLAVOR, "configureIntent", "Lm2/c;", "e", "(Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;Landroid/content/Context;Landroid/graphics/Bitmap;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lm2/c;", "Landroidx/core/graphics/drawable/IconCompat;", "c", "(Landroid/content/Context;)Landroidx/core/graphics/drawable/IconCompat;", "Lcom/roblox/client/ossearch/e;", "cache", "Lav/l0;", "ioDispatcher", "Lhj/h;", "d", "(Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;Lcom/roblox/client/ossearch/e;Lav/l0;Landroid/content/Context;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "b", "(Landroid/content/Context;)I", "NativeShell_googleProdRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C6203c {

    /* JADX INFO: renamed from: hj.c$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.ossearch.OSSearchUtilKt", m26366f = "OSSearchUtil.kt", m26367l = {61, 63, Barcode.FORMAT_EAN_8}, m26368m = "getThumbnail", m26369v = 1)
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public int f23651A;

        /* JADX INFO: renamed from: B */
        public /* synthetic */ Object f23652B;

        /* JADX INFO: renamed from: C */
        public int f23653C;

        /* JADX INFO: renamed from: t */
        public Object f23654t;

        /* JADX INFO: renamed from: u */
        public Object f23655u;

        /* JADX INFO: renamed from: v */
        public Object f23656v;

        /* JADX INFO: renamed from: w */
        public Object f23657w;

        /* JADX INFO: renamed from: x */
        public Object f23658x;

        /* JADX INFO: renamed from: y */
        public Object f23659y;

        /* JADX INFO: renamed from: z */
        public Object f23660z;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f23652B = obj;
            this.f23653C |= Integer.MIN_VALUE;
            return C6203c.m26888d(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: hj.c$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", "Landroid/graphics/Bitmap;", "<anonymous>", "(Lav/p0;)Landroid/graphics/Bitmap;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.ossearch.OSSearchUtilKt$getThumbnail$cached$1", m26366f = "OSSearchUtil.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Bitmap>, Object> {

        /* JADX INFO: renamed from: t */
        public int f23661t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ C2988e f23662u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ SearchIndexItem f23663v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2988e c2988e, SearchIndexItem searchIndexItem, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f23662u = c2988e;
            this.f23663v = searchIndexItem;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new b(this.f23662u, this.f23663v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Bitmap> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f23661t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            return this.f23662u.m15688i(this.f23663v.getThumbnailCacheKey());
        }
    }

    /* JADX INFO: renamed from: hj.c$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.ossearch.OSSearchUtilKt$getThumbnail$fetched$1$1", m26366f = "OSSearchUtil.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f23664t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ C2988e f23665u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ SearchIndexItem f23666v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ Bitmap f23667w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C2988e c2988e, SearchIndexItem searchIndexItem, Bitmap bitmap, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f23665u = c2988e;
            this.f23666v = searchIndexItem;
            this.f23667w = bitmap;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new c(this.f23665u, this.f23666v, this.f23667w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f23664t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            this.f23665u.m15689k(this.f23666v.getThumbnailCacheKey(), this.f23667w);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final int m26886b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iM32337b = C7868e.m32337b(context);
        List<C7866c> listM32341f = C7868e.m32341f(context, 1);
        Intrinsics.checkNotNullExpressionValue(listM32341f, "getShortcuts(...)");
        return iM32337b - listM32341f.size();
    }

    /* JADX INFO: renamed from: c */
    public static final IconCompat m26887c(Context context) {
        IconCompat iconCompatM1932d = IconCompat.m1932d(context, C1300q0.f5365a);
        Intrinsics.checkNotNullExpressionValue(iconCompatM1932d, "createWithResource(...)");
        return iconCompatM1932d;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:34:0x010c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: d */
    public static final Object m26888d(@NotNull SearchIndexItem searchIndexItem, @NotNull C2988e c2988e, @NotNull AbstractC1003l0 abstractC1003l0, @NotNull Context context, @NotNull InterfaceC4681b<? super ThumbnailResult> interfaceC4681b) {
        a aVar;
        SearchIndexItem searchIndexItem2;
        Bitmap bitmap;
        C2988e c2988e2;
        Context context2;
        Bitmap bitmap2;
        c cVar;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f23653C;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f23653C = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC4681b);
            }
        } else {
            aVar = new a(interfaceC4681b);
        }
        Object objM5707g = aVar.f23652B;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f23653C;
        Bitmap bitmap3 = null;
        if (i11 == 0) {
            C13947o.m52701b(objM5707g);
            b bVar = new b(c2988e, searchIndexItem, null);
            aVar.f23654t = searchIndexItem;
            aVar.f23655u = c2988e;
            aVar.f23656v = abstractC1003l0;
            aVar.f23657w = context;
            aVar.f23653C = 1;
            objM5707g = C0987i.m5707g(abstractC1003l0, bVar, aVar);
            if (objM5707g != objM24843e) {
            }
            return objM24843e;
        }
        if (i11 == 1) {
            context = (Context) aVar.f23657w;
            abstractC1003l0 = (AbstractC1003l0) aVar.f23656v;
            c2988e = (C2988e) aVar.f23655u;
            searchIndexItem = (SearchIndexItem) aVar.f23654t;
            C13947o.m52701b(objM5707g);
        } else if (i11 == 2) {
            bitmap = (Bitmap) aVar.f23658x;
            context2 = (Context) aVar.f23657w;
            abstractC1003l0 = (AbstractC1003l0) aVar.f23656v;
            c2988e2 = (C2988e) aVar.f23655u;
            searchIndexItem2 = (SearchIndexItem) aVar.f23654t;
            C13947o.m52701b(objM5707g);
            bitmap2 = (Bitmap) objM5707g;
            if (bitmap2 != null) {
                cVar = new c(c2988e2, searchIndexItem2, bitmap2, null);
                aVar.f23654t = C6015l.m26378a(searchIndexItem2);
                aVar.f23655u = C6015l.m26378a(c2988e2);
                aVar.f23656v = C6015l.m26378a(abstractC1003l0);
                aVar.f23657w = C6015l.m26378a(context2);
                aVar.f23658x = C6015l.m26378a(bitmap);
                aVar.f23659y = bitmap2;
                aVar.f23660z = C6015l.m26378a(bitmap2);
                aVar.f23651A = 0;
                aVar.f23653C = 3;
                if (C0987i.m5707g(abstractC1003l0, cVar, aVar) != objM24843e) {
                    bitmap3 = bitmap2;
                }
                return objM24843e;
            }
        } else {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Bitmap bitmap4 = (Bitmap) aVar.f23659y;
            C13947o.m52701b(objM5707g);
            bitmap3 = bitmap4;
        }
        return new ThumbnailResult(bitmap3, false);
        Bitmap bitmap5 = (Bitmap) objM5707g;
        if (bitmap5 != null) {
            return new ThumbnailResult(bitmap5, true);
        }
        C10742b0 c10742b0 = C10742b0.f39781a;
        String thumbnailUrl = searchIndexItem.getThumbnailUrl();
        aVar.f23654t = searchIndexItem;
        aVar.f23655u = c2988e;
        aVar.f23656v = abstractC1003l0;
        aVar.f23657w = C6015l.m26378a(context);
        aVar.f23658x = C6015l.m26378a(bitmap5);
        aVar.f23653C = 2;
        Object objM42246a = c10742b0.m42246a(context, thumbnailUrl, aVar);
        if (objM42246a != objM24843e) {
            searchIndexItem2 = searchIndexItem;
            bitmap = bitmap5;
            objM5707g = objM42246a;
            Context context3 = context;
            c2988e2 = c2988e;
            context2 = context3;
            bitmap2 = (Bitmap) objM5707g;
            if (bitmap2 != null) {
                cVar = new c(c2988e2, searchIndexItem2, bitmap2, null);
                aVar.f23654t = C6015l.m26378a(searchIndexItem2);
                aVar.f23655u = C6015l.m26378a(c2988e2);
                aVar.f23656v = C6015l.m26378a(abstractC1003l0);
                aVar.f23657w = C6015l.m26378a(context2);
                aVar.f23658x = C6015l.m26378a(bitmap);
                aVar.f23659y = bitmap2;
                aVar.f23660z = C6015l.m26378a(bitmap2);
                aVar.f23651A = 0;
                aVar.f23653C = 3;
                if (C0987i.m5707g(abstractC1003l0, cVar, aVar) != objM24843e) {
                    bitmap3 = bitmap2;
                }
            }
            return new ThumbnailResult(bitmap3, false);
        }
        return objM24843e;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final C7866c m26889e(@NotNull SearchIndexItem searchIndexItem, @NotNull Context context, @Nullable Bitmap bitmap, @NotNull String shortcutId, @NotNull Function1<? super Intent, Unit> configureIntent) {
        IconCompat iconCompatM26887c;
        Intrinsics.checkNotNullParameter(searchIndexItem, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shortcutId, "shortcutId");
        Intrinsics.checkNotNullParameter(configureIntent, "configureIntent");
        Uri uriBuild = Uri.parse(searchIndexItem.getDeeplinkUrl()).buildUpon().appendQueryParameter("joinAttemptOrigin", "AndroidSearch").build();
        C7866c.b bVarM32327g = new C7866c.b(context, shortcutId).m32327g(searchIndexItem.getRankingHint());
        if (bitmap == null || (iconCompatM26887c = IconCompat.m1930b(bitmap)) == null) {
            C9721q.m38948h("OSSearch", "Failed to fetch thumbnail for experience " + searchIndexItem.getId() + ". Falling back to launcher icon.");
            iconCompatM26887c = m26887c(context);
        }
        if (iconCompatM26887c != null) {
            Intrinsics.checkNotNull(bVarM32327g);
            bVarM32327g.m32323c(iconCompatM26887c);
        }
        C7866c.b bVarM32328h = bVarM32327g.m32328h(searchIndexItem.getTitle());
        Intent intent = new Intent("android.intent.action.VIEW", uriBuild);
        configureIntent.invoke(intent);
        C7866c c7866cM32321a = bVarM32328h.m32324d(intent).m32326f(true).m32321a();
        Intrinsics.checkNotNullExpressionValue(c7866cM32321a, "build(...)");
        return c7866cM32321a;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ C7866c m26890f(SearchIndexItem searchIndexItem, Context context, Bitmap bitmap, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = searchIndexItem.getId();
        }
        if ((i10 & 8) != 0) {
            function1 = new Function1() { // from class: hj.b
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C6203c.m26891g((Intent) obj2);
                }
            };
        }
        return m26889e(searchIndexItem, context, bitmap, str, function1);
    }

    /* JADX INFO: renamed from: g */
    public static final Unit m26891g(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        return Unit.f28062a;
    }
}
