package tk;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import lu.C7713c;
import lu.C7719i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p340ok.C9721q;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.Charsets;

/* JADX INFO: renamed from: tk.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ \u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u000e\u0010\rJ \u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0010\u0010\nJ!\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000b*\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"Ltk/c;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "newData", BuildConfig.FLAVOR, "b", "(Landroid/content/Context;Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "Lzt/n;", "d", "(Landroid/content/Context;Leu/b;)Ljava/lang/Object;", "a", "data", "e", "fileName", "c", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Object;", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11394c {

    /* JADX INFO: renamed from: tk.c$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)Z"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.widgets.RecentlyPlayedWidgetFileProvider$isCacheStale$2", m26366f = "RecentlyPlayedWidgetFileProvider.kt", m26367l = {13}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Boolean>, Object> {

        /* JADX INFO: renamed from: t */
        public int f41910t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Context f41912v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ String f41913w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, String str, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f41912v = context;
            this.f41913w = str;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11394c.this.new b(this.f41912v, this.f41913w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Boolean> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM44534d;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f41910t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C11394c c11394c = C11394c.this;
                Context context = this.f41912v;
                this.f41910t = 1;
                objM44534d = c11394c.m44534d(context, this);
                if (objM44534d == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                objM44534d = ((C13946n) obj).getValue();
            }
            String str = this.f41913w;
            if (C13946n.m52697h(objM44534d)) {
                objM44534d = C6005b.m26361a(!Intrinsics.m30301c((String) objM44534d, str));
            }
            Object objM52691b = C13946n.m52691b(objM44534d);
            Throwable thM52694e = C13946n.m52694e(objM52691b);
            if (thM52694e == null) {
                return objM52691b;
            }
            C9721q.m38946f("RecentlyPlayedWidgetFileProvider", "Encountered error while checking if recently played cache is stale", thM52694e);
            return C6005b.m26361a(true);
        }
    }

    /* JADX INFO: renamed from: tk.c$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.widgets.RecentlyPlayedWidgetFileProvider", m26366f = "RecentlyPlayedWidgetFileProvider.kt", m26367l = {21}, m26368m = "readCache-gIAlu-s", m26369v = 1)
    public static final class c extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f41914t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f41915u;

        /* JADX INFO: renamed from: w */
        public int f41917w;

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f41915u = obj;
            this.f41917w |= Integer.MIN_VALUE;
            Object objM44534d = C11394c.this.m44534d(null, this);
            return objM44534d == C5447c.m24843e() ? objM44534d : C13946n.m52690a(objM44534d);
        }
    }

    /* JADX INFO: renamed from: tk.c$d */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Lzt/n;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)Lzt/n;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.widgets.RecentlyPlayedWidgetFileProvider$readCache$2", m26366f = "RecentlyPlayedWidgetFileProvider.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super C13946n<? extends String>>, Object> {

        /* JADX INFO: renamed from: t */
        public int f41918t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Context f41920v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f41920v = context;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11394c.this.new d(this.f41920v, interfaceC4681b);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C13946n<String>> interfaceC4681b) {
            return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f41918t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            return C13946n.m52690a(C11394c.this.m44533c(this.f41920v, "recently_played_widget_data.json"));
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C13946n<? extends String>> interfaceC4681b) {
            return invoke2(interfaceC1021p0, (InterfaceC4681b<? super C13946n<String>>) interfaceC4681b);
        }
    }

    /* JADX INFO: renamed from: tk.c$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)Z"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.widgets.RecentlyPlayedWidgetFileProvider$writeCache$2", m26366f = "RecentlyPlayedWidgetFileProvider.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Boolean>, Object> {

        /* JADX INFO: renamed from: t */
        public int f41921t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Context f41922u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f41923v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context, String str, InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f41922u = context;
            this.f41923v = str;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new e(this.f41922u, this.f41923v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Boolean> interfaceC4681b) {
            return ((e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f41921t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            boolean z10 = false;
            try {
                FileOutputStream fileOutputStreamOpenFileOutput = this.f41922u.openFileOutput("recently_played_widget_data.json", 0);
                try {
                    byte[] bytes = this.f41923v.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    fileOutputStreamOpenFileOutput.write(bytes);
                    Unit unit = Unit.f28062a;
                    C7713c.m31849a(fileOutputStreamOpenFileOutput, null);
                    z10 = true;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C7713c.m31849a(fileOutputStreamOpenFileOutput, th2);
                        throw th3;
                    }
                }
            } catch (IOException e10) {
                C9721q.m38946f("RecentlyPlayedWidgetFileProvider", "Error writing recently played cache", e10);
            }
            return C6005b.m26361a(z10);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object m44531a(@NotNull Context context, @NotNull InterfaceC4681b<? super Boolean> interfaceC4681b) {
        File file = new File(context.getFilesDir(), "recently_played_widget_data.json");
        return C6005b.m26361a(file.exists() ? file.delete() : true);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final Object m44532b(@NotNull Context context, @NotNull String str, @NotNull InterfaceC4681b<? super Boolean> interfaceC4681b) {
        return C0987i.m5707g(C0979g1.m5662b(), new b(context, str, null), interfaceC4681b);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final Object m44533c(@NotNull Context readBlocking, @NotNull String fileName) {
        Intrinsics.checkNotNullParameter(readBlocking, "$this$readBlocking");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            File file = new File(readBlocking.getFilesDir(), fileName);
            return C13946n.m52691b(file.exists() ? C7719i.m31871i(file, null, 1, null) : null);
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            return C13946n.m52691b(C13947o.m52700a(th2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: d */
    public final Object m44534d(@NotNull Context context, @NotNull InterfaceC4681b<? super C13946n<String>> interfaceC4681b) {
        c cVar;
        if (interfaceC4681b instanceof c) {
            cVar = (c) interfaceC4681b;
            int i10 = cVar.f41917w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f41917w = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC4681b);
            }
        } else {
            cVar = new c(interfaceC4681b);
        }
        Object objM5707g = cVar.f41915u;
        Object objM24843e = C5447c.m24843e();
        int i11 = cVar.f41917w;
        if (i11 == 0) {
            C13947o.m52701b(objM5707g);
            AbstractC1003l0 abstractC1003l0M5662b = C0979g1.m5662b();
            d dVar = new d(context, null);
            cVar.f41914t = C6015l.m26378a(context);
            cVar.f41917w = 1;
            objM5707g = C0987i.m5707g(abstractC1003l0M5662b, dVar, cVar);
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

    @Nullable
    /* JADX INFO: renamed from: e */
    public final Object m44535e(@NotNull Context context, @NotNull String str, @NotNull InterfaceC4681b<? super Boolean> interfaceC4681b) {
        return C0987i.m5707g(C0979g1.m5662b(), new e(context, str, null), interfaceC4681b);
    }
}
