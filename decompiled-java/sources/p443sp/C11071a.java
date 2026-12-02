package p443sp;

import android.content.Context;
import com.appsflyer.share.attribution.RequestError;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6011h;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.C0987i;
import p019av.C0997k;
import p019av.C1020p;
import p019av.C1025q0;
import p019av.C1063z2;
import p019av.InterfaceC1012n;
import p019av.InterfaceC1021p0;
import p033bq.C1386e;
import p087dv.C3924j;
import p087dv.C3941r0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5446b;
import p140fu.C5447c;
import p257kv.C7389g;
import p257kv.InterfaceC7383a;
import p369pu.InterfaceC10125n;
import p457tb.InterfaceC11282f;
import p502vd.InterfaceC12032c;
import p634zt.C13946n;
import p634zt.C13947o;
import p635zu.EnumC13960b;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.time.C7321a;
import p638kotlin.time.C7322b;

/* JADX INFO: renamed from: sp.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0002\u0014\u0016B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010%R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010)¨\u0006+"}, m29992d2 = {"Lsp/a;", BuildConfig.FLAVOR, "Landroid/content/Context;", "applicationContext", "Lbq/e$a;", "loggerFactory", "Lsp/f;", "standardIntegrityManagerFactory", "Lav/l0;", "dispatcher", "<init>", "(Landroid/content/Context;Lbq/e$a;Lsp/f;Lav/l0;)V", BuildConfig.FLAVOR, "cloudProjectNumber", BuildConfig.FLAVOR, "h", "(Ljava/lang/String;)V", "g", "(Leu/b;)Ljava/lang/Object;", "i", "a", "Landroid/content/Context;", "b", "Lbq/e$a;", "c", "Lsp/f;", "d", "Lav/l0;", "Lbq/e;", "e", "Lbq/e;", "logger", "Lkv/a;", "f", "Lkv/a;", "mutex", "Lav/p0;", "Lav/p0;", "coroutineScope", "Ldv/c0;", "Lsp/a$b;", "Ldv/c0;", "playIntegrityState", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11071a {

    /* JADX INFO: renamed from: j */
    public static final long f41013j;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context applicationContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C1386e.a loggerFactory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11076f standardIntegrityManagerFactory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC1003l0 dispatcher;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C1386e logger;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7383a mutex;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 coroutineScope;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3911c0<b> playIntegrityState;

    /* JADX INFO: renamed from: sp.a$b */
    @Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, m29992d2 = {"Lsp/a$b;", BuildConfig.FLAVOR, "b", "c", "a", "d", "Lsp/a$b$a;", "Lsp/a$b$b;", "Lsp/a$b$c;", "Lsp/a$b$d;", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface b {

        /* JADX INFO: renamed from: sp.a$b$a */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lsp/a$b$a;", "Lsp/a$b;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class a implements b {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final a f41022a = new a();

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return 1174409699;
            }

            @NotNull
            public String toString() {
                return "Error";
            }
        }

        /* JADX INFO: renamed from: sp.a$b$b, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lsp/a$b$b;", "Lsp/a$b;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class C14217b implements b {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final C14217b f41023a = new C14217b();

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof C14217b);
            }

            public int hashCode() {
                return -384804045;
            }

            @NotNull
            public String toString() {
                return "NotStarted";
            }
        }

        /* JADX INFO: renamed from: sp.a$b$c */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lsp/a$b$c;", "Lsp/a$b;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class c implements b {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final c f41024a = new c();

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof c);
            }

            public int hashCode() {
                return -230105505;
            }

            @NotNull
            public String toString() {
                return "Preparing";
            }
        }

        /* JADX INFO: renamed from: sp.a$b$d */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m29992d2 = {"Lsp/a$b$d;", "Lsp/a$b;", "Lvd/c$c;", "integrityTokenProvider", "<init>", "(Lvd/c$c;)V", "a", "Lvd/c$c;", "()Lvd/c$c;", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class d implements b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final InterfaceC12032c.c integrityTokenProvider;

            public d(@NotNull InterfaceC12032c.c integrityTokenProvider) {
                Intrinsics.checkNotNullParameter(integrityTokenProvider, "integrityTokenProvider");
                this.integrityTokenProvider = integrityTokenProvider;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final InterfaceC12032c.c getIntegrityTokenProvider() {
                return this.integrityTokenProvider;
            }
        }
    }

    /* JADX INFO: renamed from: sp.a$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)Ljava/lang/String;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.integrity.PlayIntegrityHelper$generateToken$2", m26366f = "PlayIntegrityHelper.kt", m26367l = {119, 158}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super String>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f41026t;

        /* JADX INFO: renamed from: u */
        public Object f41027u;

        /* JADX INFO: renamed from: v */
        public int f41028v;

        /* JADX INFO: renamed from: w */
        public int f41029w;

        /* JADX INFO: renamed from: sp.a$c$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Function1<InterfaceC12032c.b, Unit> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC1012n<String> f41031a;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC1012n<? super String> interfaceC1012n) {
                this.f41031a = interfaceC1012n;
            }

            /* JADX INFO: renamed from: a */
            public final void m43601a(InterfaceC12032c.b bVar) {
                InterfaceC1012n<String> interfaceC1012n = this.f41031a;
                C13946n.Companion companion = C13946n.INSTANCE;
                interfaceC1012n.resumeWith(C13946n.m52691b(bVar.mo46609a()));
            }

            @Override // p638kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC12032c.b bVar) {
                m43601a(bVar);
                return Unit.f28062a;
            }
        }

        /* JADX INFO: renamed from: sp.a$c$b */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class b implements InterfaceC11282f {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C11071a f41032a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC1012n<String> f41033b;

            /* JADX WARN: Multi-variable type inference failed */
            public b(C11071a c11071a, InterfaceC1012n<? super String> interfaceC1012n) {
                this.f41032a = c11071a;
                this.f41033b = interfaceC1012n;
            }

            @Override // p457tb.InterfaceC11282f
            public final void onFailure(Exception it) {
                Intrinsics.checkNotNullParameter(it, "it");
                C1386e.m7599b(this.f41032a.logger, "integrity:request:" + it.getMessage(), null, 2, null);
                this.f41033b.resumeWith(C13946n.m52691b(null));
            }
        }

        /* JADX INFO: renamed from: sp.a$c$c, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m29992d2 = {"Ldv/i;", "Lsp/a$b;", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;Ljava/lang/Throwable;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.integrity.PlayIntegrityHelper$generateToken$2$integrityTokenProvider$2", m26366f = "PlayIntegrityHelper.kt", m26367l = {}, m26368m = "invokeSuspend")
        public static final class C14218c extends AbstractC6016m implements InterfaceC10125n<InterfaceC3922i<? super b>, Throwable, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f41034t;

            public C14218c(InterfaceC4681b<? super C14218c> interfaceC4681b) {
                super(3, interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C5447c.m24843e();
                if (this.f41034t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                b.a aVar = b.a.f41022a;
                return Unit.f28062a;
            }

            @Override // p369pu.InterfaceC10125n
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC3922i<? super b> interfaceC3922i, Throwable th2, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return new C14218c(interfaceC4681b).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX INFO: renamed from: sp.a$c$d */
        @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class d implements InterfaceC3920h<b> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3920h f41035a;

            /* JADX INFO: renamed from: sp.a$c$d$a */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final class a<T> implements InterfaceC3922i {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC3922i f41036a;

                /* JADX INFO: renamed from: sp.a$c$d$a$a, reason: collision with other inner class name */
                @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
                @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.integrity.PlayIntegrityHelper$generateToken$2$invokeSuspend$$inlined$filter$1$2", m26366f = "PlayIntegrityHelper.kt", m26367l = {RequestError.RESPONSE_CODE_FAILURE}, m26368m = "emit")
                public static final class C14219a extends AbstractC6007d {

                    /* JADX INFO: renamed from: A */
                    public int f41037A;

                    /* JADX INFO: renamed from: t */
                    public /* synthetic */ Object f41038t;

                    /* JADX INFO: renamed from: u */
                    public int f41039u;

                    /* JADX INFO: renamed from: v */
                    public Object f41040v;

                    /* JADX INFO: renamed from: w */
                    public Object f41041w;

                    /* JADX INFO: renamed from: y */
                    public Object f41043y;

                    /* JADX INFO: renamed from: z */
                    public Object f41044z;

                    public C14219a(InterfaceC4681b interfaceC4681b) {
                        super(interfaceC4681b);
                    }

                    @Override // gu.AbstractC6004a
                    public final Object invokeSuspend(Object obj) {
                        this.f41038t = obj;
                        this.f41039u |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC3922i interfaceC3922i) {
                    this.f41036a = interfaceC3922i;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p087dv.InterfaceC3922i
                public final Object emit(Object obj, InterfaceC4681b interfaceC4681b) {
                    C14219a c14219a;
                    if (interfaceC4681b instanceof C14219a) {
                        c14219a = (C14219a) interfaceC4681b;
                        int i10 = c14219a.f41039u;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c14219a.f41039u = i10 - Integer.MIN_VALUE;
                        } else {
                            c14219a = new C14219a(interfaceC4681b);
                        }
                    } else {
                        c14219a = new C14219a(interfaceC4681b);
                    }
                    Object obj2 = c14219a.f41038t;
                    Object objM24843e = C5447c.m24843e();
                    int i11 = c14219a.f41039u;
                    if (i11 == 0) {
                        C13947o.m52701b(obj2);
                        InterfaceC3922i interfaceC3922i = this.f41036a;
                        b bVar = (b) obj;
                        if ((bVar instanceof b.a) || (bVar instanceof b.d)) {
                            c14219a.f41040v = C6015l.m26378a(obj);
                            c14219a.f41041w = C6015l.m26378a(c14219a);
                            c14219a.f41043y = C6015l.m26378a(obj);
                            c14219a.f41044z = C6015l.m26378a(interfaceC3922i);
                            c14219a.f41037A = 0;
                            c14219a.f41039u = 1;
                            if (interfaceC3922i.emit(obj, c14219a) == objM24843e) {
                                return objM24843e;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C13947o.m52701b(obj2);
                    }
                    return Unit.f28062a;
                }
            }

            public d(InterfaceC3920h interfaceC3920h) {
                this.f41035a = interfaceC3920h;
            }

            @Override // p087dv.InterfaceC3920h
            public Object collect(InterfaceC3922i<? super b> interfaceC3922i, InterfaceC4681b interfaceC4681b) {
                Object objCollect = this.f41035a.collect(new a(interfaceC3922i), interfaceC4681b);
                return objCollect == C5447c.m24843e() ? objCollect : Unit.f28062a;
            }
        }

        /* JADX INFO: renamed from: sp.a$c$e */
        @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class e implements InterfaceC3920h<InterfaceC12032c.c> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3920h f41045a;

            /* JADX INFO: renamed from: sp.a$c$e$a */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final class a<T> implements InterfaceC3922i {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC3922i f41046a;

                /* JADX INFO: renamed from: sp.a$c$e$a$a, reason: collision with other inner class name */
                @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
                @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.integrity.PlayIntegrityHelper$generateToken$2$invokeSuspend$$inlined$map$1$2", m26366f = "PlayIntegrityHelper.kt", m26367l = {RequestError.RESPONSE_CODE_FAILURE}, m26368m = "emit")
                public static final class C14220a extends AbstractC6007d {

                    /* JADX INFO: renamed from: A */
                    public int f41047A;

                    /* JADX INFO: renamed from: t */
                    public /* synthetic */ Object f41048t;

                    /* JADX INFO: renamed from: u */
                    public int f41049u;

                    /* JADX INFO: renamed from: v */
                    public Object f41050v;

                    /* JADX INFO: renamed from: x */
                    public Object f41052x;

                    /* JADX INFO: renamed from: y */
                    public Object f41053y;

                    /* JADX INFO: renamed from: z */
                    public Object f41054z;

                    public C14220a(InterfaceC4681b interfaceC4681b) {
                        super(interfaceC4681b);
                    }

                    @Override // gu.AbstractC6004a
                    public final Object invokeSuspend(Object obj) {
                        this.f41048t = obj;
                        this.f41049u |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC3922i interfaceC3922i) {
                    this.f41046a = interfaceC3922i;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p087dv.InterfaceC3922i
                public final Object emit(Object obj, InterfaceC4681b interfaceC4681b) {
                    C14220a c14220a;
                    if (interfaceC4681b instanceof C14220a) {
                        c14220a = (C14220a) interfaceC4681b;
                        int i10 = c14220a.f41049u;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c14220a.f41049u = i10 - Integer.MIN_VALUE;
                        } else {
                            c14220a = new C14220a(interfaceC4681b);
                        }
                    } else {
                        c14220a = new C14220a(interfaceC4681b);
                    }
                    Object obj2 = c14220a.f41048t;
                    Object objM24843e = C5447c.m24843e();
                    int i11 = c14220a.f41049u;
                    if (i11 == 0) {
                        C13947o.m52701b(obj2);
                        InterfaceC3922i interfaceC3922i = this.f41046a;
                        b bVar = (b) obj;
                        b.d dVar = bVar instanceof b.d ? (b.d) bVar : null;
                        InterfaceC12032c.c integrityTokenProvider = dVar != null ? dVar.getIntegrityTokenProvider() : null;
                        c14220a.f41050v = C6015l.m26378a(obj);
                        c14220a.f41052x = C6015l.m26378a(c14220a);
                        c14220a.f41053y = C6015l.m26378a(obj);
                        c14220a.f41054z = C6015l.m26378a(interfaceC3922i);
                        c14220a.f41047A = 0;
                        c14220a.f41049u = 1;
                        if (interfaceC3922i.emit(integrityTokenProvider, c14220a) == objM24843e) {
                            return objM24843e;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C13947o.m52701b(obj2);
                    }
                    return Unit.f28062a;
                }
            }

            public e(InterfaceC3920h interfaceC3920h) {
                this.f41045a = interfaceC3920h;
            }

            @Override // p087dv.InterfaceC3920h
            public Object collect(InterfaceC3922i<? super InterfaceC12032c.c> interfaceC3922i, InterfaceC4681b interfaceC4681b) {
                Object objCollect = this.f41045a.collect(new a(interfaceC3922i), interfaceC4681b);
                return objCollect == C5447c.m24843e() ? objCollect : Unit.f28062a;
            }
        }

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11071a.this.new c(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super String> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f41029w;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                if (C11071a.this.playIntegrityState.getValue() instanceof b.C14217b) {
                    return null;
                }
                e eVar = new e(C3924j.m20005f(C3924j.m19994P(new d(C11071a.this.playIntegrityState), C11071a.f41013j), new C14218c(null)));
                this.f41029w = 1;
                obj = C3924j.m20021v(eVar, this);
                if (obj != objM24843e) {
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            InterfaceC12032c.c cVar = (InterfaceC12032c.c) obj;
            if (cVar == null) {
                return null;
            }
            C11071a c11071a = C11071a.this;
            this.f41026t = cVar;
            this.f41027u = c11071a;
            this.f41028v = 0;
            this.f41029w = 2;
            C1020p c1020p = new C1020p(C5446b.m24841c(this), 1);
            c1020p.m5884G();
            cVar.mo46610a(InterfaceC12032c.d.m46611a().mo46613b(UUID.randomUUID().toString()).mo46612a()).mo12263g(new C11072b(new a(c1020p))).mo12261e(new b(c11071a, c1020p));
            Object objM5908y = c1020p.m5908y();
            if (objM5908y == C5447c.m24843e()) {
                C6011h.m26375c(this);
            }
            return objM5908y == objM24843e ? objM24843e : objM5908y;
        }
    }

    /* JADX INFO: renamed from: sp.a$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.integrity.PlayIntegrityHelper$prepare$1", m26366f = "PlayIntegrityHelper.kt", m26367l = {153, 72, 156, 91, 95}, m26368m = "invokeSuspend")
    public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: A */
        public int f41055A;

        /* JADX INFO: renamed from: B */
        public int f41056B;

        /* JADX INFO: renamed from: D */
        public final /* synthetic */ String f41058D;

        /* JADX INFO: renamed from: t */
        public Object f41059t;

        /* JADX INFO: renamed from: u */
        public Object f41060u;

        /* JADX INFO: renamed from: v */
        public Object f41061v;

        /* JADX INFO: renamed from: w */
        public Object f41062w;

        /* JADX INFO: renamed from: x */
        public Object f41063x;

        /* JADX INFO: renamed from: y */
        public int f41064y;

        /* JADX INFO: renamed from: z */
        public int f41065z;

        /* JADX INFO: renamed from: sp.a$d$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Function1<InterfaceC12032c.c, Unit> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC1012n<C13946n<? extends InterfaceC12032c.c>> f41066a;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC1012n<? super C13946n<? extends InterfaceC12032c.c>> interfaceC1012n) {
                this.f41066a = interfaceC1012n;
            }

            /* JADX INFO: renamed from: a */
            public final void m43603a(InterfaceC12032c.c cVar) {
                this.f41066a.resumeWith(C13946n.m52691b(C13946n.m52690a(C13946n.m52691b(cVar))));
            }

            @Override // p638kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC12032c.c cVar) {
                m43603a(cVar);
                return Unit.f28062a;
            }
        }

        /* JADX INFO: renamed from: sp.a$d$b */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class b implements InterfaceC11282f {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC1012n<C13946n<? extends InterfaceC12032c.c>> f41067a;

            /* JADX WARN: Multi-variable type inference failed */
            public b(InterfaceC1012n<? super C13946n<? extends InterfaceC12032c.c>> interfaceC1012n) {
                this.f41067a = interfaceC1012n;
            }

            @Override // p457tb.InterfaceC11282f
            public final void onFailure(Exception it) {
                Intrinsics.checkNotNullParameter(it, "it");
                InterfaceC1012n<C13946n<? extends InterfaceC12032c.c>> interfaceC1012n = this.f41067a;
                C13946n.Companion companion = C13946n.INSTANCE;
                interfaceC1012n.resumeWith(C13946n.m52691b(C13946n.m52690a(C13946n.m52691b(C13947o.m52700a(it)))));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f41058D = str;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11071a.this.new d(this.f41058D, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code duplicated, block: B:44:0x0152 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:11:0x002c, B:56:0x01e1, B:48:0x015c, B:50:0x0168, B:53:0x0199, B:42:0x00f4, B:44:0x0152, B:33:0x00c0, B:35:0x00d0, B:38:0x00d6), top: B:61:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:46:0x0157  */
        /* JADX WARN: Code duplicated, block: B:47:0x0159  */
        /* JADX WARN: Code duplicated, block: B:50:0x0168 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:11:0x002c, B:56:0x01e1, B:48:0x015c, B:50:0x0168, B:53:0x0199, B:42:0x00f4, B:44:0x0152, B:33:0x00c0, B:35:0x00d0, B:38:0x00d6), top: B:61:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:52:0x0198  */
        /* JADX WARN: Code duplicated, block: B:53:0x0199 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:11:0x002c, B:56:0x01e1, B:48:0x015c, B:50:0x0168, B:53:0x0199, B:42:0x00f4, B:44:0x0152, B:33:0x00c0, B:35:0x00d0, B:38:0x00d6), top: B:61:0x000f }] */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x01de, code lost:
        
            if (r3.emit(r6, r17) == r0) goto L55;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:53:0x0199, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [int] */
        /* JADX WARN: Type inference failed for: r2v1, types: [kv.a] */
        /* JADX WARN: Type inference failed for: r2v11 */
        /* JADX WARN: Type inference failed for: r2v14 */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC7383a interfaceC7383a;
            C11071a c11071a;
            String str;
            int i10;
            String str2;
            C11071a c11071a2;
            int i11;
            int i12;
            InterfaceC12032c interfaceC12032cCreate;
            InterfaceC12032c.a aVarMo46607a;
            Object objM5908y;
            InterfaceC12032c.a aVar;
            int i13;
            C11071a c11071a3;
            Object value;
            Throwable thM52694e;
            InterfaceC3911c0 interfaceC3911c0;
            b.d dVar;
            Object objM24843e = C5447c.m24843e();
            ?? r10 = this.f41056B;
            try {
                if (r10 == 0) {
                    C13947o.m52701b(obj);
                    interfaceC7383a = C11071a.this.mutex;
                    c11071a = C11071a.this;
                    String str3 = this.f41058D;
                    this.f41059t = interfaceC7383a;
                    this.f41060u = c11071a;
                    this.f41061v = str3;
                    this.f41064y = 0;
                    this.f41056B = 1;
                    if (interfaceC7383a.mo221d(null, this) != objM24843e) {
                        str = str3;
                        i10 = 0;
                    }
                    return objM24843e;
                }
                if (r10 != 1) {
                    if (r10 == 2) {
                        int i14 = this.f41065z;
                        int i15 = this.f41064y;
                        String str4 = (String) this.f41061v;
                        c11071a2 = (C11071a) this.f41060u;
                        InterfaceC7383a interfaceC7383a2 = (InterfaceC7383a) this.f41059t;
                        try {
                            C13947o.m52701b(obj);
                            i12 = i14;
                            interfaceC7383a = interfaceC7383a2;
                            str2 = str4;
                            i11 = i15;
                            interfaceC12032cCreate = c11071a2.standardIntegrityManagerFactory.create(c11071a2.applicationContext);
                            aVarMo46607a = InterfaceC12032c.a.m46604c().mo46608b(Long.parseLong(str2)).mo46607a();
                            this.f41059t = interfaceC7383a;
                            this.f41060u = c11071a2;
                            this.f41061v = interfaceC12032cCreate;
                            this.f41062w = aVarMo46607a;
                            this.f41063x = this;
                            this.f41064y = i11;
                            this.f41065z = i12;
                            this.f41055A = 0;
                            this.f41056B = 3;
                            C1020p c1020p = new C1020p(C5446b.m24841c(this), 1);
                            c1020p.m5884G();
                            interfaceC12032cCreate.mo46603a(aVarMo46607a).mo12263g(new C11072b(new a(c1020p))).mo12261e(new b(c1020p));
                            objM5908y = c1020p.m5908y();
                            if (objM5908y == C5447c.m24843e()) {
                                C6011h.m26375c(this);
                            }
                            if (objM5908y == objM24843e) {
                                aVar = aVarMo46607a;
                                i13 = i11;
                                c11071a3 = c11071a2;
                                value = ((C13946n) objM5908y).getValue();
                                thM52694e = C13946n.m52694e(value);
                                if (thM52694e == null) {
                                    InterfaceC12032c.c cVar = (InterfaceC12032c.c) value;
                                    interfaceC3911c0 = c11071a3.playIntegrityState;
                                    dVar = new b.d(cVar);
                                    this.f41059t = interfaceC7383a;
                                    this.f41060u = C6015l.m26378a(interfaceC12032cCreate);
                                    this.f41061v = C6015l.m26378a(aVar);
                                    this.f41062w = C6015l.m26378a(cVar);
                                    this.f41063x = null;
                                    this.f41064y = i13;
                                    this.f41065z = i12;
                                    this.f41055A = 0;
                                    this.f41056B = 4;
                                    if (interfaceC3911c0.emit(dVar, this) == objM24843e) {
                                    }
                                } else {
                                    C1386e.m7599b(c11071a3.logger, "integrity:prepare:" + thM52694e.getMessage(), null, 2, null);
                                    InterfaceC3911c0 interfaceC3911c1 = c11071a3.playIntegrityState;
                                    b.a aVar2 = b.a.f41022a;
                                    this.f41059t = interfaceC7383a;
                                    this.f41060u = C6015l.m26378a(interfaceC12032cCreate);
                                    this.f41061v = C6015l.m26378a(aVar);
                                    this.f41062w = C6015l.m26378a(thM52694e);
                                    this.f41063x = null;
                                    this.f41064y = i13;
                                    this.f41065z = i12;
                                    this.f41055A = 0;
                                    this.f41056B = 5;
                                }
                            }
                            return objM24843e;
                        } catch (Throwable th2) {
                            th = th2;
                            r10 = interfaceC7383a2;
                        }
                    } else if (r10 != 3) {
                        if (r10 == 4) {
                        } else {
                            if (r10 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }
                        interfaceC7383a = (InterfaceC7383a) this.f41059t;
                        C13947o.m52701b(obj);
                    } else {
                        int i16 = this.f41065z;
                        i13 = this.f41064y;
                        aVar = (InterfaceC12032c.a) this.f41062w;
                        InterfaceC12032c interfaceC12032c = (InterfaceC12032c) this.f41061v;
                        c11071a3 = (C11071a) this.f41060u;
                        InterfaceC7383a interfaceC7383a3 = (InterfaceC7383a) this.f41059t;
                        try {
                            C13947o.m52701b(obj);
                            objM5908y = obj;
                            interfaceC12032cCreate = interfaceC12032c;
                            i12 = i16;
                            interfaceC7383a = interfaceC7383a3;
                            value = ((C13946n) objM5908y).getValue();
                            thM52694e = C13946n.m52694e(value);
                            if (thM52694e == null) {
                                InterfaceC12032c.c cVar2 = (InterfaceC12032c.c) value;
                                interfaceC3911c0 = c11071a3.playIntegrityState;
                                dVar = new b.d(cVar2);
                                this.f41059t = interfaceC7383a;
                                this.f41060u = C6015l.m26378a(interfaceC12032cCreate);
                                this.f41061v = C6015l.m26378a(aVar);
                                this.f41062w = C6015l.m26378a(cVar2);
                                this.f41063x = null;
                                this.f41064y = i13;
                                this.f41065z = i12;
                                this.f41055A = 0;
                                this.f41056B = 4;
                                if (interfaceC3911c0.emit(dVar, this) == objM24843e) {
                                    return objM24843e;
                                }
                            } else {
                                C1386e.m7599b(c11071a3.logger, "integrity:prepare:" + thM52694e.getMessage(), null, 2, null);
                                InterfaceC3911c0 interfaceC3911c2 = c11071a3.playIntegrityState;
                                b.a aVar3 = b.a.f41022a;
                                this.f41059t = interfaceC7383a;
                                this.f41060u = C6015l.m26378a(interfaceC12032cCreate);
                                this.f41061v = C6015l.m26378a(aVar);
                                this.f41062w = C6015l.m26378a(thM52694e);
                                this.f41063x = null;
                                this.f41064y = i13;
                                this.f41065z = i12;
                                this.f41055A = 0;
                                this.f41056B = 5;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            r10 = interfaceC7383a3;
                        }
                    }
                    r10.mo223f(null);
                    throw th;
                }
                int i17 = this.f41064y;
                String str5 = (String) this.f41061v;
                c11071a = (C11071a) this.f41060u;
                InterfaceC7383a interfaceC7383a4 = (InterfaceC7383a) this.f41059t;
                C13947o.m52701b(obj);
                i10 = i17;
                interfaceC7383a = interfaceC7383a4;
                str = str5;
                Unit unit = Unit.f28062a;
                interfaceC7383a.mo223f(null);
                return Unit.f28062a;
                if (!Intrinsics.m30301c(c11071a.playIntegrityState.getValue(), b.C14217b.f41023a)) {
                    Unit unit2 = Unit.f28062a;
                    interfaceC7383a.mo223f(null);
                    return unit2;
                }
                InterfaceC3911c0 interfaceC3911c3 = c11071a.playIntegrityState;
                b.c cVar3 = b.c.f41024a;
                this.f41059t = interfaceC7383a;
                this.f41060u = c11071a;
                this.f41061v = str;
                this.f41064y = i10;
                this.f41065z = 0;
                this.f41056B = 2;
                if (interfaceC3911c3.emit(cVar3, this) != objM24843e) {
                    str2 = str;
                    c11071a2 = c11071a;
                    i11 = i10;
                    i12 = 0;
                    interfaceC12032cCreate = c11071a2.standardIntegrityManagerFactory.create(c11071a2.applicationContext);
                    aVarMo46607a = InterfaceC12032c.a.m46604c().mo46608b(Long.parseLong(str2)).mo46607a();
                    this.f41059t = interfaceC7383a;
                    this.f41060u = c11071a2;
                    this.f41061v = interfaceC12032cCreate;
                    this.f41062w = aVarMo46607a;
                    this.f41063x = this;
                    this.f41064y = i11;
                    this.f41065z = i12;
                    this.f41055A = 0;
                    this.f41056B = 3;
                    C1020p c1020p2 = new C1020p(C5446b.m24841c(this), 1);
                    c1020p2.m5884G();
                    interfaceC12032cCreate.mo46603a(aVarMo46607a).mo12263g(new C11072b(new a(c1020p2))).mo12261e(new b(c1020p2));
                    objM5908y = c1020p2.m5908y();
                    if (objM5908y == C5447c.m24843e()) {
                        C6011h.m26375c(this);
                    }
                    if (objM5908y == objM24843e) {
                        aVar = aVarMo46607a;
                        i13 = i11;
                        c11071a3 = c11071a2;
                        value = ((C13946n) objM5908y).getValue();
                        thM52694e = C13946n.m52694e(value);
                        if (thM52694e == null) {
                            InterfaceC12032c.c cVar4 = (InterfaceC12032c.c) value;
                            interfaceC3911c0 = c11071a3.playIntegrityState;
                            dVar = new b.d(cVar4);
                            this.f41059t = interfaceC7383a;
                            this.f41060u = C6015l.m26378a(interfaceC12032cCreate);
                            this.f41061v = C6015l.m26378a(aVar);
                            this.f41062w = C6015l.m26378a(cVar4);
                            this.f41063x = null;
                            this.f41064y = i13;
                            this.f41065z = i12;
                            this.f41055A = 0;
                            this.f41056B = 4;
                            if (interfaceC3911c0.emit(dVar, this) == objM24843e) {
                            }
                            Unit unit3 = Unit.f28062a;
                            interfaceC7383a.mo223f(null);
                            return Unit.f28062a;
                        }
                        C1386e.m7599b(c11071a3.logger, "integrity:prepare:" + thM52694e.getMessage(), null, 2, null);
                        InterfaceC3911c0 interfaceC3911c4 = c11071a3.playIntegrityState;
                        b.a aVar4 = b.a.f41022a;
                        this.f41059t = interfaceC7383a;
                        this.f41060u = C6015l.m26378a(interfaceC12032cCreate);
                        this.f41061v = C6015l.m26378a(aVar);
                        this.f41062w = C6015l.m26378a(thM52694e);
                        this.f41063x = null;
                        this.f41064y = i13;
                        this.f41065z = i12;
                        this.f41055A = 0;
                        this.f41056B = 5;
                    }
                }
                return objM24843e;
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    /* JADX INFO: renamed from: sp.a$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.integrity.PlayIntegrityHelper$release$2", m26366f = "PlayIntegrityHelper.kt", m26367l = {153, 144}, m26368m = "invokeSuspend")
    public static final class e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f41068t;

        /* JADX INFO: renamed from: u */
        public Object f41069u;

        /* JADX INFO: renamed from: v */
        public int f41070v;

        /* JADX INFO: renamed from: w */
        public int f41071w;

        /* JADX INFO: renamed from: x */
        public int f41072x;

        public e(InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11071a.this.new e(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC7383a interfaceC7383a;
            C11071a c11071a;
            int i10;
            InterfaceC7383a interfaceC7383a2;
            Throwable th2;
            Object objM24843e = C5447c.m24843e();
            int i11 = this.f41072x;
            try {
                if (i11 == 0) {
                    C13947o.m52701b(obj);
                    interfaceC7383a = C11071a.this.mutex;
                    C11071a c11071a2 = C11071a.this;
                    this.f41068t = interfaceC7383a;
                    this.f41069u = c11071a2;
                    this.f41070v = 0;
                    this.f41072x = 1;
                    if (interfaceC7383a.mo221d(null, this) != objM24843e) {
                        c11071a = c11071a2;
                        i10 = 0;
                    }
                    return objM24843e;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC7383a2 = (InterfaceC7383a) this.f41068t;
                    try {
                        C13947o.m52701b(obj);
                        Unit unit = Unit.f28062a;
                        interfaceC7383a2.mo223f(null);
                        return Unit.f28062a;
                    } catch (Throwable th3) {
                        th2 = th3;
                        interfaceC7383a2.mo223f(null);
                        throw th2;
                    }
                }
                i10 = this.f41070v;
                c11071a = (C11071a) this.f41069u;
                InterfaceC7383a interfaceC7383a3 = (InterfaceC7383a) this.f41068t;
                C13947o.m52701b(obj);
                interfaceC7383a = interfaceC7383a3;
                InterfaceC3911c0 interfaceC3911c0 = c11071a.playIntegrityState;
                b.C14217b c14217b = b.C14217b.f41023a;
                this.f41068t = interfaceC7383a;
                this.f41069u = null;
                this.f41070v = i10;
                this.f41071w = 0;
                this.f41072x = 2;
                if (interfaceC3911c0.emit(c14217b, this) != objM24843e) {
                    interfaceC7383a2 = interfaceC7383a;
                    Unit unit2 = Unit.f28062a;
                    interfaceC7383a2.mo223f(null);
                    return Unit.f28062a;
                }
                return objM24843e;
            } catch (Throwable th4) {
                interfaceC7383a2 = interfaceC7383a;
                th2 = th4;
                interfaceC7383a2.mo223f(null);
                throw th2;
            }
        }
    }

    static {
        C7321a.Companion companion = C7321a.INSTANCE;
        f41013j = C7322b.m30699p(10, EnumC13960b.SECONDS);
    }

    public C11071a(@NotNull Context applicationContext, @NotNull C1386e.a loggerFactory, @NotNull InterfaceC11076f standardIntegrityManagerFactory, @NotNull AbstractC1003l0 dispatcher) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(loggerFactory, "loggerFactory");
        Intrinsics.checkNotNullParameter(standardIntegrityManagerFactory, "standardIntegrityManagerFactory");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.applicationContext = applicationContext;
        this.loggerFactory = loggerFactory;
        this.standardIntegrityManagerFactory = standardIntegrityManagerFactory;
        this.dispatcher = dispatcher;
        this.logger = loggerFactory.create("com.withpersona.sdk2.inquiry.integrity");
        this.mutex = C7389g.m30891b(false, 1, null);
        this.coroutineScope = C1025q0.m5911a(dispatcher.plus(C1063z2.m5969b(null, 1, null)));
        this.playIntegrityState = C3941r0.m20075a(b.C14217b.f41023a);
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public final Object m43597g(@NotNull InterfaceC4681b<? super String> interfaceC4681b) {
        return C0987i.m5707g(this.dispatcher, new c(null), interfaceC4681b);
    }

    /* JADX INFO: renamed from: h */
    public final void m43598h(@NotNull String cloudProjectNumber) {
        Intrinsics.checkNotNullParameter(cloudProjectNumber, "cloudProjectNumber");
        C0997k.m5804d(this.coroutineScope, null, null, new d(cloudProjectNumber, null), 3, null);
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public final Object m43599i(@NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM5707g = C0987i.m5707g(this.dispatcher, new e(null), interfaceC4681b);
        return objM5707g == C5447c.m24843e() ? objM5707g : Unit.f28062a;
    }
}
