package p279lp;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.p637lifecycle.C0695h0;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import aq.C0890a;
import aq.C0894c;
import aq.C0904h;
import aq.InterfaceC0892b;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6011h;
import gu.C6015l;
import gu.InterfaceC6009f;
import ls.InterfaceC7689j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1015n2;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.C1020p;
import p019av.InterfaceC1012n;
import p019av.InterfaceC1021p0;
import p087dv.C3924j;
import p087dv.C3932n;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5446b;
import p140fu.C5447c;
import p143g.AbstractC5477d;
import p277ln.InterfaceC7633o;
import p492v.C11951b;
import p517w.C12387d;
import p634zt.C13944l;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: lp.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0002\u0018#BI\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\u000b\u001a\u00020\t\u0012\b\b\u0001\u0010\r\u001a\u00020\f\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, m29992d2 = {"Llp/c;", "Lls/j;", "Llp/c$b;", "Lln/o;", "Landroid/content/Context;", "applicationContext", "Lg/d;", "Laq/b;", "customTabsLauncher", BuildConfig.FLAVOR, "url", "redirectPath", "Llp/a;", "browserSelection", "Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Integration$IntegrationStepBrowserType;", "integrationStepBrowserType", "<init>", "(Landroid/content/Context;Lg/d;Ljava/lang/String;Ljava/lang/String;Llp/a;Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Integration$IntegrationStepBrowserType;)V", "Ldv/h;", "run", "()Ldv/h;", BuildConfig.FLAVOR, "k", "(Leu/b;)Ljava/lang/Object;", "b", "Landroid/content/Context;", "c", "Lg/d;", "d", "Ljava/lang/String;", "e", "f", "Llp/a;", "g", "Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Integration$IntegrationStepBrowserType;", "a", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7650c implements InterfaceC7689j<b>, InterfaceC7633o<b> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Context applicationContext;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AbstractC5477d<InterfaceC0892b> customTabsLauncher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String url;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String redirectPath;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final BrowserSelection browserSelection;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final NextStep.Integration.IntegrationStepBrowserType integrationStepBrowserType;

    /* JADX INFO: renamed from: lp.c$a */
    @Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J7\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, m29992d2 = {"Llp/c$a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "url", "redirectPath", "Llp/a;", "browserSelection", "Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Integration$IntegrationStepBrowserType;", "integrationStepBrowserType", "Llp/c;", "a", "(Ljava/lang/String;Ljava/lang/String;Llp/a;Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Integration$IntegrationStepBrowserType;)Llp/c;", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface a {
        @NotNull
        /* JADX INFO: renamed from: a */
        C7650c mo31656a(@NotNull String url, @NotNull String redirectPath, @NotNull BrowserSelection browserSelection, @NotNull NextStep.Integration.IntegrationStepBrowserType integrationStepBrowserType);
    }

    /* JADX INFO: renamed from: lp.c$b */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, m29992d2 = {"Llp/c$b;", BuildConfig.FLAVOR, "a", "Llp/c$b$a;", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface b {

        /* JADX INFO: renamed from: lp.c$b$a */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Llp/c$b$a;", "Llp/c$b;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class a implements b {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final a f29149a = new a();

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return 456691500;
            }

            @NotNull
            public String toString() {
                return "Complete";
            }
        }
    }

    /* JADX INFO: renamed from: lp.c$c */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ldv/i;", "Llp/c$b;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.integration.IntegrationBrowserWorker$run$1", m26366f = "IntegrationBrowserWorker.kt", m26367l = {61, 68, 71, 90, 92}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC3922i<? super b>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f29150t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f29151u;

        /* JADX INFO: renamed from: lp.c$c$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.integration.IntegrationBrowserWorker$run$1$1", m26366f = "IntegrationBrowserWorker.kt", m26367l = {66}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public Object f29153t;

            /* JADX INFO: renamed from: u */
            public int f29154u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ C7650c f29155v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C7650c c7650c, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f29155v = c7650c;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f29155v, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f29154u;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(this.f29155v.url));
                    intent.addFlags(268435456);
                    this.f29155v.applicationContext.startActivity(intent);
                    C7650c c7650c = this.f29155v;
                    this.f29153t = C6015l.m26378a(intent);
                    this.f29154u = 1;
                    if (c7650c.m31655k(this) == objM24843e) {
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

        /* JADX INFO: renamed from: lp.c$c$b */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.integration.IntegrationBrowserWorker$run$1$2", m26366f = "IntegrationBrowserWorker.kt", m26367l = {}, m26368m = "invokeSuspend")
        public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f29156t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C7650c f29157u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C7650c c7650c, InterfaceC4681b<? super b> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f29157u = c7650c;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new b(this.f29157u, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                InterfaceC0892b c0894c;
                C5447c.m24843e();
                if (this.f29156t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                AbstractC5477d abstractC5477d = this.f29157u.customTabsLauncher;
                if (this.f29157u.browserSelection.getSupportsAuthTab()) {
                    C11951b c11951bM46353a = new C11951b.b().m46353a();
                    Intrinsics.checkNotNullExpressionValue(c11951bM46353a, "build(...)");
                    c0894c = new C0890a(c11951bM46353a, this.f29157u.url, C7655h.f29170a.m31668a(this.f29157u.url), this.f29157u.redirectPath, this.f29157u.browserSelection.getPackageName());
                } else {
                    C12387d c12387dM47812a = new C12387d.e().m47812a();
                    Intrinsics.checkNotNullExpressionValue(c12387dM47812a, "build(...)");
                    c0894c = new C0894c(c12387dM47812a, this.f29157u.url, this.f29157u.browserSelection.getPackageName());
                }
                abstractC5477d.m24957b(c0894c);
                return Unit.f28062a;
            }
        }

        /* JADX INFO: renamed from: lp.c$c$c, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class C14137c {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f29158a;

            static {
                int[] iArr = new int[NextStep.Integration.IntegrationStepBrowserType.values().length];
                try {
                    iArr[NextStep.Integration.IntegrationStepBrowserType.External.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[NextStep.Integration.IntegrationStepBrowserType.AuthSession.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f29158a = iArr;
            }
        }

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            c cVar = C7650c.this.new c(interfaceC4681b);
            cVar.f29151u = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0082, code lost:
        
            if (r0.emit(r10, r9) == r1) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00af, code lost:
        
            if (r0.emit(r10, r9) == r1) goto L34;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            InterfaceC3920h interfaceC3920hM19992N;
            InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f29151u;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f29150t;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 == 3) {
                            C13947o.m52701b(obj);
                            interfaceC3920hM19992N = C3924j.m19992N(new C0904h(), 1);
                            this.f29151u = interfaceC3922i;
                            this.f29150t = 4;
                            if (C3932n.m20049c(interfaceC3920hM19992N, null, this, 1, null) != objM24843e) {
                            }
                            return objM24843e;
                        }
                        if (i10 == 4) {
                            C13947o.m52701b(obj);
                        } else if (i10 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        b.a aVar = b.a.f29149a;
                        this.f29151u = C6015l.m26378a(interfaceC3922i);
                        this.f29150t = 5;
                    }
                    C13947o.m52701b(obj);
                } else {
                    C13947o.m52701b(obj);
                    b.a aVar2 = b.a.f29149a;
                    this.f29151u = C6015l.m26378a(interfaceC3922i);
                    this.f29150t = 2;
                }
                return Unit.f28062a;
            }
            C13947o.m52701b(obj);
            int i11 = C14137c.f29158a[C7650c.this.integrationStepBrowserType.ordinal()];
            if (i11 == 1) {
                AbstractC1015n2 abstractC1015n2M5663c = C0979g1.m5663c();
                a aVar3 = new a(C7650c.this, null);
                this.f29151u = interfaceC3922i;
                this.f29150t = 1;
                if (C0987i.m5707g(abstractC1015n2M5663c, aVar3, this) != objM24843e) {
                    b.a aVar4 = b.a.f29149a;
                    this.f29151u = C6015l.m26378a(interfaceC3922i);
                    this.f29150t = 2;
                }
            } else {
                if (i11 != 2) {
                    throw new C13944l();
                }
                AbstractC1015n2 abstractC1015n2M5663c2 = C0979g1.m5663c();
                b bVar = new b(C7650c.this, null);
                this.f29151u = interfaceC3922i;
                this.f29150t = 3;
                if (C0987i.m5707g(abstractC1015n2M5663c2, bVar, this) != objM24843e) {
                    interfaceC3920hM19992N = C3924j.m19992N(new C0904h(), 1);
                    this.f29151u = interfaceC3922i;
                    this.f29150t = 4;
                    if (C3932n.m20049c(interfaceC3920hM19992N, null, this, 1, null) != objM24843e) {
                        b.a aVar5 = b.a.f29149a;
                        this.f29151u = C6015l.m26378a(interfaceC3922i);
                        this.f29150t = 5;
                    }
                }
            }
            return objM24843e;
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super b> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: lp.c$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class d implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ e f29159a;

        public d(e eVar) {
            this.f29159a = eVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m31658a(Throwable th2) {
            C0695h0.INSTANCE.m3658a().mo3649a().mo3681d(this.f29159a);
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
            m31658a(th2);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: lp.c$e */
    @Metadata(m29991d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, m29992d2 = {"lp/c$e", "Landroidx/lifecycle/f;", "Landroidx/lifecycle/s;", "owner", BuildConfig.FLAVOR, "onPause", "(Landroidx/lifecycle/s;)V", "onResume", BuildConfig.FLAVOR, "a", "Z", "hasLeftApp", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class e implements InterfaceC0690f {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public boolean hasLeftApp;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC1012n<Unit> f29161b;

        /* JADX WARN: Multi-variable type inference failed */
        public e(InterfaceC1012n<? super Unit> interfaceC1012n) {
            this.f29161b = interfaceC1012n;
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onCreate(InterfaceC0716s interfaceC0716s) {
            super.onCreate(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onDestroy(InterfaceC0716s interfaceC0716s) {
            super.onDestroy(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onPause(InterfaceC0716s owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            this.hasLeftApp = true;
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onResume(InterfaceC0716s owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            if (this.hasLeftApp) {
                C0695h0.INSTANCE.m3658a().mo3649a().mo3681d(this);
                if (this.f29161b.mo5839b()) {
                    InterfaceC1012n<Unit> interfaceC1012n = this.f29161b;
                    C13946n.Companion companion = C13946n.INSTANCE;
                    interfaceC1012n.resumeWith(C13946n.m52691b(Unit.f28062a));
                }
            }
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onStart(InterfaceC0716s interfaceC0716s) {
            super.onStart(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onStop(InterfaceC0716s interfaceC0716s) {
            super.onStop(interfaceC0716s);
        }
    }

    public C7650c(@NotNull Context applicationContext, @NotNull AbstractC5477d<InterfaceC0892b> customTabsLauncher, @NotNull String url, @NotNull String redirectPath, @NotNull BrowserSelection browserSelection, @NotNull NextStep.Integration.IntegrationStepBrowserType integrationStepBrowserType) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(customTabsLauncher, "customTabsLauncher");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(redirectPath, "redirectPath");
        Intrinsics.checkNotNullParameter(browserSelection, "browserSelection");
        Intrinsics.checkNotNullParameter(integrationStepBrowserType, "integrationStepBrowserType");
        this.applicationContext = applicationContext;
        this.customTabsLauncher = customTabsLauncher;
        this.url = url;
        this.redirectPath = redirectPath;
        this.browserSelection = browserSelection;
        this.integrationStepBrowserType = integrationStepBrowserType;
    }

    @Override // p277ln.InterfaceC7633o
    /* JADX INFO: renamed from: a */
    public boolean mo16662a(@NotNull InterfaceC7633o<?> interfaceC7633o) {
        return InterfaceC7633o.b.m31579a(this, interfaceC7633o);
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: b */
    public boolean mo16663b(@NotNull InterfaceC7689j<?> interfaceC7689j) {
        return super.mo16663b(interfaceC7689j);
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: c */
    public boolean mo16664c(@NotNull InterfaceC7689j<?> interfaceC7689j) {
        return super.mo16664c(interfaceC7689j);
    }

    /* JADX INFO: renamed from: k */
    public final Object m31655k(InterfaceC4681b<? super Unit> interfaceC4681b) {
        C1020p c1020p = new C1020p(C5446b.m24841c(interfaceC4681b), 1);
        c1020p.m5884G();
        e eVar = new e(c1020p);
        C0695h0.INSTANCE.m3658a().mo3649a().mo3678a(eVar);
        c1020p.mo5842j(new d(eVar));
        Object objM5908y = c1020p.m5908y();
        if (objM5908y == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM5908y == C5447c.m24843e() ? objM5908y : Unit.f28062a;
    }

    @Override // ls.InterfaceC7689j
    @NotNull
    public InterfaceC3920h<b> run() {
        return C3924j.m20022w(new c(null));
    }
}
