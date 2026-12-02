package uk;

import android.content.Context;
import android.content.res.AssetManager;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.RobloxApplication;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import lu.C7713c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.AbstractC1038t1;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.C1046v1;
import p019av.C1063z2;
import p019av.EnumC1029r0;
import p019av.InterfaceC1021p0;
import p019av.InterfaceC1049w0;
import p140fu.C5447c;
import p141fv.C5450c;
import p340ok.C9721q;
import p634zt.C13941i;
import p634zt.C13946n;
import p634zt.C13947o;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import pe.C9997f0;

/* JADX INFO: renamed from: uk.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 C2\u00020\u0001:\u00015B/\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u001c\u0010\u0019J\u0018\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001dH\u0082@¢\u0006\u0004\b\u001f\u0010 J'\u0010%\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u001dH\u0002¢\u0006\u0004\b%\u0010&J'\u0010'\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u001dH\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010,\u001a\u00020\u00152\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)H\u0002¢\u0006\u0004\b,\u0010-J+\u00103\u001a\u000200*\u00020)2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u000200H\u0002¢\u0006\u0004\b3\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00108R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00108R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u000b0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006D"}, m29992d2 = {"Luk/c;", BuildConfig.FLAVOR, "Landroid/content/Context;", "context", "Lav/l0;", "mainDispatcher", "ioDispatcher", "unpackDispatcher", "<init>", "(Landroid/content/Context;Lav/l0;Lav/l0;Lav/l0;)V", "Ljava/util/concurrent/CompletableFuture;", BuildConfig.FLAVOR, "q", "()Ljava/util/concurrent/CompletableFuture;", "Ljava/util/function/Consumer;", "onPathReady", BuildConfig.FLAVOR, "s", "(Ljava/util/function/Consumer;)V", "r", "()Ljava/lang/String;", BuildConfig.FLAVOR, "j", "()Z", "w", "(Leu/b;)Ljava/lang/Object;", "x", "()V", "v", "Ljava/nio/file/Path;", "baseDir", "o", "(Ljava/nio/file/Path;Leu/b;)Ljava/lang/Object;", "Landroid/content/res/AssetManager;", "assetManager", "assetName", "destination", "m", "(Landroid/content/res/AssetManager;Ljava/lang/String;Ljava/nio/file/Path;)Z", "l", "(Landroid/content/res/AssetManager;Ljava/lang/String;Ljava/nio/file/Path;)V", "Ljava/io/InputStream;", "first", "second", "k", "(Ljava/io/InputStream;Ljava/io/InputStream;)Z", BuildConfig.FLAVOR, "buffer", BuildConfig.FLAVOR, "offset", "length", "u", "(Ljava/io/InputStream;[BII)I", "a", "Landroid/content/Context;", "b", "Lav/l0;", "c", "d", "Lav/p0;", "e", "Lav/p0;", "scope", "Lav/w0;", "f", "Lav/w0;", "pathDeferred", "g", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11748c {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h */
    @NotNull
    public static final InterfaceC13940h<AbstractC1038t1> f42957h = C13941i.m52686a(new Function0() { // from class: uk.a
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C11748c.m45474n();
        }
    });

    /* JADX INFO: renamed from: i */
    @NotNull
    public static final InterfaceC13940h<C11748c> f42958i = C13941i.m52686a(new Function0() { // from class: uk.b
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C11748c.m45476t();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC1003l0 mainDispatcher;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AbstractC1003l0 ioDispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC1003l0 unpackDispatcher;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 scope;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1049w0<String> pathDeferred;

    /* JADX INFO: renamed from: uk.c$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000f\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m29992d2 = {"Luk/c$a;", BuildConfig.FLAVOR, "<init>", "()V", "Luk/c;", "c", "()Luk/c;", "Lav/l0;", "dedicatedUnpackDispatcher$delegate", "Lzt/h;", "b", "()Lav/l0;", "dedicatedUnpackDispatcher", "instance$delegate", "d", "instance", BuildConfig.FLAVOR, "CACERT_RELATIVE_PATH", "Ljava/lang/String;", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public final AbstractC1003l0 m45490b() {
            return (AbstractC1003l0) C11748c.f42957h.getValue();
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final C11748c m45491c() {
            return m45492d();
        }

        /* JADX INFO: renamed from: d */
        public final C11748c m45492d() {
            return (C11748c) C11748c.f42958i.getValue();
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: uk.c$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.engine.AndroidAssetsHelper$ensureNeededDirsExist$2", m26366f = "AndroidAssetsHelper.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42965t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f42966u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Path f42967v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Path path, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f42967v = path;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            b bVar = new b(this.f42967v, interfaceC4681b);
            bVar.f42966u = obj;
            return bVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM52691b;
            C5447c.m24843e();
            if (this.f42965t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            List<String> listM30218n = C7220p.m30218n("content", "ExtraContent", "android");
            Path path = this.f42967v;
            for (String str : listM30218n) {
                try {
                    C13946n.Companion companion = C13946n.INSTANCE;
                    Path pathResolve = path.resolve(str);
                    if (!Files.exists(pathResolve, new LinkOption[0])) {
                        Files.createDirectories(pathResolve, new FileAttribute[0]);
                        C9721q.m38942b("rbx.xapkmanager", "Created missing directory: " + pathResolve);
                    }
                    objM52691b = C13946n.m52691b(Unit.f28062a);
                } catch (Throwable th2) {
                    C13946n.Companion companion2 = C13946n.INSTANCE;
                    objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
                }
                Throwable thM52694e = C13946n.m52694e(objM52691b);
                if (thM52694e != null) {
                    try {
                        C13946n.m52691b(C6005b.m26363c(C9721q.m38946f("rbx.xapkmanager", "Failed to create directory: " + str, thM52694e)));
                    } catch (Throwable th3) {
                        C13946n.Companion companion3 = C13946n.INSTANCE;
                        C13946n.m52691b(C13947o.m52700a(th3));
                    }
                }
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: uk.c$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)Ljava/lang/String;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.engine.AndroidAssetsHelper$getPathBlocking$1", m26366f = "AndroidAssetsHelper.kt", m26367l = {74}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super String>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42968t;

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11748c.this.new c(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super String> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42968t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            InterfaceC1049w0 interfaceC1049w0 = C11748c.this.pathDeferred;
            this.f42968t = 1;
            Object objMo5954y = interfaceC1049w0.mo5954y(this);
            return objMo5954y == objM24843e ? objM24843e : objMo5954y;
        }
    }

    /* JADX INFO: renamed from: uk.c$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.engine.AndroidAssetsHelper$getPathWithCallback$1", m26366f = "AndroidAssetsHelper.kt", m26367l = {65, 66}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f42970t;

        /* JADX INFO: renamed from: u */
        public int f42971u;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ Consumer<String> f42973w;

        /* JADX INFO: renamed from: uk.c$d$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.roblox.engine.AndroidAssetsHelper$getPathWithCallback$1$1", m26366f = "AndroidAssetsHelper.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f42974t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ Consumer<String> f42975u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ String f42976v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Consumer<String> consumer, String str, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f42975u = consumer;
                this.f42976v = str;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f42975u, this.f42976v, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C5447c.m24843e();
                if (this.f42974t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                this.f42975u.accept(this.f42976v);
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Consumer<String> consumer, InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f42973w = consumer;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11748c.this.new d(this.f42973w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
        
            if (p019av.C0987i.m5707g(r1, r3, r6) == r0) goto L15;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42971u;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC1049w0 interfaceC1049w0 = C11748c.this.pathDeferred;
                this.f42971u = 1;
                obj = interfaceC1049w0.mo5954y(this);
                if (obj != objM24843e) {
                }
                return objM24843e;
            }
            if (i10 == 1) {
                C13947o.m52701b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
            String str = (String) obj;
            AbstractC1003l0 abstractC1003l0 = C11748c.this.mainDispatcher;
            a aVar = new a(this.f42973w, str, null);
            this.f42970t = C6015l.m26378a(str);
            this.f42971u = 2;
        }
    }

    /* JADX INFO: renamed from: uk.c$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)Ljava/lang/String;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.engine.AndroidAssetsHelper$pathDeferred$1", m26366f = "AndroidAssetsHelper.kt", m26367l = {47}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super String>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42977t;

        public e(InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11748c.this.new e(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super String> interfaceC4681b) {
            return ((e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42977t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            C11748c c11748c = C11748c.this;
            this.f42977t = 1;
            Object objM45486v = c11748c.m45486v(this);
            return objM45486v == objM24843e ? objM24843e : objM45486v;
        }
    }

    /* JADX INFO: renamed from: uk.c$f */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.engine.AndroidAssetsHelper", m26366f = "AndroidAssetsHelper.kt", m26367l = {84, 86}, m26368m = "unpackAssetsInternal", m26369v = 1)
    public static final class f extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f42979t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f42980u;

        /* JADX INFO: renamed from: w */
        public int f42982w;

        public f(InterfaceC4681b<? super f> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f42980u = obj;
            this.f42982w |= Integer.MIN_VALUE;
            return C11748c.this.m45486v(this);
        }
    }

    /* JADX INFO: renamed from: uk.c$g */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Ljava/nio/file/Path;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lav/p0;)Ljava/nio/file/Path;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.engine.AndroidAssetsHelper$unpackAssetsInternal$cachedAssetsPath$1", m26366f = "AndroidAssetsHelper.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class g extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Path>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42983t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Path f42984u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Path path, InterfaceC4681b<? super g> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f42984u = path;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new g(this.f42984u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Path> interfaceC4681b) {
            return ((g) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f42983t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            return this.f42984u.resolve("content").toRealPath(new LinkOption[0]);
        }
    }

    /* JADX INFO: renamed from: uk.c$h */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.engine.AndroidAssetsHelper", m26366f = "AndroidAssetsHelper.kt", m26367l = {118}, m26368m = "updateCaCert", m26369v = 1)
    public static final class h extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f42985t;

        /* JADX INFO: renamed from: u */
        public int f42986u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f42987v;

        /* JADX INFO: renamed from: x */
        public int f42989x;

        public h(InterfaceC4681b<? super h> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f42987v = obj;
            this.f42989x |= Integer.MIN_VALUE;
            return C11748c.this.m45487w(this);
        }
    }

    /* JADX INFO: renamed from: uk.c$i */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)I"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.engine.AndroidAssetsHelper$updateCaCert$2$1", m26366f = "AndroidAssetsHelper.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class i extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Integer>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42990t;

        public i(InterfaceC4681b<? super i> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11748c.this.new i(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Integer> interfaceC4681b) {
            return ((i) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f42990t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C11748c c11748c = C11748c.this;
            AssetManager assets = c11748c.context.getAssets();
            Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
            Path pathResolve = C11748c.this.context.getFilesDir().toPath().resolve("exe/ssl/cacert.pem");
            Intrinsics.checkNotNullExpressionValue(pathResolve, "resolve(...)");
            return C6005b.m26363c(c11748c.m45480m(assets, "ssl/cacert.pem", pathResolve) ? C9721q.m38942b("rbx.xapkmanager", "cacert.pem was updated from assets.") : C9721q.m38942b("rbx.xapkmanager", "cacert.pem is already up to date; no copy needed."));
        }
    }

    /* JADX INFO: renamed from: uk.c$j */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.engine.AndroidAssetsHelper$updateCaCertBlocking$1", m26366f = "AndroidAssetsHelper.kt", m26367l = {137}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class j extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42992t;

        public j(InterfaceC4681b<? super j> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11748c.this.new j(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((j) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42992t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C11748c c11748c = C11748c.this;
                this.f42992t = 1;
                if (c11748c.m45487w(this) == objM24843e) {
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

    public C11748c(@NotNull Context context, @NotNull AbstractC1003l0 mainDispatcher, @NotNull AbstractC1003l0 ioDispatcher, @NotNull AbstractC1003l0 unpackDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(unpackDispatcher, "unpackDispatcher");
        this.context = context;
        this.mainDispatcher = mainDispatcher;
        this.ioDispatcher = ioDispatcher;
        this.unpackDispatcher = unpackDispatcher;
        InterfaceC1021p0 interfaceC1021p0M5911a = C1025q0.m5911a(C1063z2.m5969b(null, 1, null).plus(unpackDispatcher));
        this.scope = interfaceC1021p0M5911a;
        this.pathDeferred = C0997k.m5802b(interfaceC1021p0M5911a, null, EnumC1029r0.LAZY, new e(null), 1, null);
    }

    /* JADX INFO: renamed from: n */
    public static final AbstractC1038t1 m45474n() {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1, new C9997f0().m40016f("rbx-asset-unpack-%d").m40015e(true).m40014b());
        Intrinsics.checkNotNullExpressionValue(executorServiceNewFixedThreadPool, "newFixedThreadPool(...)");
        return C1046v1.m5952c(executorServiceNewFixedThreadPool);
    }

    @NotNull
    /* JADX INFO: renamed from: p */
    public static final C11748c m45475p() {
        return INSTANCE.m45491c();
    }

    /* JADX INFO: renamed from: t */
    public static final C11748c m45476t() {
        Context contextM15178f = RobloxApplication.m15178f();
        if (contextM15178f != null) {
            return new C11748c(contextM15178f, null, null, C1336h.m7066a().mo7084C2() ? INSTANCE.m45490b() : C0979g1.m5662b(), 6, null);
        }
        throw new IllegalArgumentException("Application context is not available");
    }

    /* JADX INFO: renamed from: j */
    public final boolean m45477j() {
        return this.pathDeferred.mo5616d() && !this.pathDeferred.isCancelled();
    }

    /* JADX INFO: renamed from: k */
    public final boolean m45478k(InputStream first, InputStream second) {
        byte[] bArr = new byte[8192];
        byte[] bArr2 = new byte[8192];
        while (true) {
            try {
                try {
                    try {
                        int iM45485u = m45485u(first, bArr, 0, 8192);
                        if (iM45485u != m45485u(second, bArr2, 0, 8192)) {
                            C7713c.m31849a(second, null);
                            C7713c.m31849a(first, null);
                            return false;
                        }
                        if (iM45485u == 0) {
                            C7713c.m31849a(second, null);
                            C7713c.m31849a(first, null);
                            return true;
                        }
                        for (int i10 = 0; i10 < iM45485u; i10++) {
                            if (bArr[i10] != bArr2[i10]) {
                                C7713c.m31849a(second, null);
                                C7713c.m31849a(first, null);
                                return false;
                            }
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C7713c.m31849a(second, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
                throw th4;
            } catch (Throwable th5) {
                C7713c.m31849a(first, th4);
                throw th5;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m45479l(AssetManager assetManager, String assetName, Path destination) throws IOException {
        Path parent = destination.getParent();
        if (parent != null && !Files.exists(parent, new LinkOption[0])) {
            Files.createDirectories(parent, new FileAttribute[0]);
        }
        InputStream inputStreamOpen = assetManager.open(assetName);
        try {
            Files.copy(inputStreamOpen, destination, StandardCopyOption.REPLACE_EXISTING);
            C7713c.m31849a(inputStreamOpen, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C7713c.m31849a(inputStreamOpen, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final boolean m45480m(AssetManager assetManager, String assetName, Path destination) throws IOException {
        if (!Files.exists(destination, new LinkOption[0])) {
            m45479l(assetManager, assetName, destination);
            return true;
        }
        InputStream inputStreamOpen = assetManager.open(assetName);
        try {
            if (inputStreamOpen.available() == Files.size(destination)) {
                Intrinsics.checkNotNull(inputStreamOpen);
                InputStream inputStreamNewInputStream = Files.newInputStream(destination, new OpenOption[0]);
                Intrinsics.checkNotNullExpressionValue(inputStreamNewInputStream, "newInputStream(...)");
                if (m45478k(inputStreamOpen, inputStreamNewInputStream)) {
                    C7713c.m31849a(inputStreamOpen, null);
                    return false;
                }
            }
            Unit unit = Unit.f28062a;
            C7713c.m31849a(inputStreamOpen, null);
            m45479l(assetManager, assetName, destination);
            return true;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C7713c.m31849a(inputStreamOpen, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final Object m45481o(Path path, InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM5707g = C0987i.m5707g(this.unpackDispatcher, new b(path, null), interfaceC4681b);
        return objM5707g == C5447c.m24843e() ? objM5707g : Unit.f28062a;
    }

    @NotNull
    /* JADX INFO: renamed from: q */
    public final CompletableFuture<String> m45482q() {
        this.pathDeferred.start();
        return C5450c.m24846c(this.pathDeferred);
    }

    @NotNull
    /* JADX INFO: renamed from: r */
    public final String m45483r() {
        return (String) C0987i.m5705e(this.ioDispatcher, new c(null));
    }

    /* JADX INFO: renamed from: s */
    public final void m45484s(@NotNull Consumer<String> onPathReady) {
        Intrinsics.checkNotNullParameter(onPathReady, "onPathReady");
        C0997k.m5804d(this.scope, null, null, new d(onPathReady, null), 3, null);
    }

    /* JADX INFO: renamed from: u */
    public final int m45485u(InputStream inputStream, byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        while (i12 < i11) {
            int i13 = inputStream.read(bArr, i10 + i12, bArr.length - i12);
            if (i13 == -1) {
                break;
            }
            i12 += i13;
        }
        return i12;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0072, code lost:
    
        if (r7 == r1) goto L21;
     */
    /* JADX INFO: renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m45486v(InterfaceC4681b<? super String> interfaceC4681b) {
        f fVar;
        Path path;
        if (interfaceC4681b instanceof f) {
            fVar = (f) interfaceC4681b;
            int i10 = fVar.f42982w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f42982w = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(interfaceC4681b);
            }
        } else {
            fVar = new f(interfaceC4681b);
        }
        Object objM5707g = fVar.f42980u;
        Object objM24843e = C5447c.m24843e();
        int i11 = fVar.f42982w;
        if (i11 == 0) {
            C13947o.m52701b(objM5707g);
            path = this.context.getDir("assets", 0).toPath();
            Intrinsics.checkNotNull(path);
            fVar.f42979t = path;
            fVar.f42982w = 1;
            if (m45481o(path, fVar) != objM24843e) {
            }
            return objM24843e;
        }
        if (i11 == 1) {
            path = (Path) fVar.f42979t;
            C13947o.m52701b(objM5707g);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(objM5707g);
        }
        Path path2 = (Path) objM5707g;
        C9721q.m38942b("rbx.xapkmanager", "unpackAssets: cached-asset-path = " + path2);
        String path3 = path2.toFile().getPath();
        Intrinsics.checkNotNullExpressionValue(path3, "getPath(...)");
        return path3;
        AbstractC1003l0 abstractC1003l0 = this.unpackDispatcher;
        g gVar = new g(path, null);
        fVar.f42979t = C6015l.m26378a(path);
        fVar.f42982w = 2;
        objM5707g = C0987i.m5707g(abstractC1003l0, gVar, fVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: w */
    public final Object m45487w(@NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        h hVar;
        Object objM52691b;
        if (interfaceC4681b instanceof h) {
            hVar = (h) interfaceC4681b;
            int i10 = hVar.f42989x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f42989x = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(interfaceC4681b);
            }
        } else {
            hVar = new h(interfaceC4681b);
        }
        Object objM5707g = hVar.f42987v;
        Object objM24843e = C5447c.m24843e();
        int i11 = hVar.f42989x;
        try {
            if (i11 == 0) {
                C13947o.m52701b(objM5707g);
                C13946n.Companion companion = C13946n.INSTANCE;
                AbstractC1003l0 abstractC1003l0 = this.ioDispatcher;
                i iVar = new i(null);
                hVar.f42985t = C6015l.m26378a(this);
                hVar.f42986u = 0;
                hVar.f42989x = 1;
                objM5707g = C0987i.m5707g(abstractC1003l0, iVar, hVar);
                if (objM5707g == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(objM5707g);
            }
            objM52691b = C13946n.m52691b(C6005b.m26363c(((Number) objM5707g).intValue()));
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        Throwable thM52694e = C13946n.m52694e(objM52691b);
        if (thM52694e != null) {
            C13946n.m52691b(C6005b.m26363c(C9721q.m38946f("rbx.xapkmanager", "Failed to update cacert.pem", thM52694e)));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: x */
    public final void m45488x() {
        C0987i.m5705e(this.ioDispatcher, new j(null));
    }

    public /* synthetic */ C11748c(Context context, AbstractC1003l0 abstractC1003l0, AbstractC1003l0 abstractC1003l1, AbstractC1003l0 abstractC1003l2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? C0979g1.m5663c() : abstractC1003l0, (i10 & 4) != 0 ? C0979g1.m5662b() : abstractC1003l1, (i10 & 8) != 0 ? C0979g1.m5662b() : abstractC1003l2);
    }
}
