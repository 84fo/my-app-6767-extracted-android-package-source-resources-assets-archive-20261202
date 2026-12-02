package p137fq;

import android.app.PendingIntent;
import android.content.Context;
import android.content.IntentSender;
import aq.C0903g0;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.tasks.Task;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6011h;
import gu.C6015l;
import gu.InterfaceC6009f;
import ls.InterfaceC7689j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C1020p;
import p019av.InterfaceC1012n;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5446b;
import p140fu.C5447c;
import p143g.AbstractC5477d;
import p143g.C5474a;
import p143g.C5482i;
import p268l9.C7493n;
import p277ln.InterfaceC7633o;
import p292mb.C7996f;
import p292mb.C7997g;
import p292mb.C7999i;
import p457tb.InterfaceC11282f;
import p457tb.InterfaceC11284g;
import p634zt.C13933d;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: fq.j */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0002\u000e\u0012B!\b\u0007\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Lfq/j;", "Lln/o;", "Lfq/j$b;", "Lls/j;", "Lg/d;", "Lg/i;", "resolvableApiLauncher", "Landroid/content/Context;", "context", "<init>", "(Lg/d;Landroid/content/Context;)V", "Ldv/h;", "run", "()Ldv/h;", "b", "Lg/d;", "c", "Landroid/content/Context;", "a", "permissions_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5368j implements InterfaceC7633o<b>, InterfaceC7689j<b> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC5477d<C5482i> resolvableApiLauncher;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: fq.j$a */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005À\u0006\u0003"}, m29992d2 = {"Lfq/j$a;", BuildConfig.FLAVOR, "Lfq/j;", "a", "()Lfq/j;", "permissions_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface a {
        @NotNull
        /* JADX INFO: renamed from: a */
        C5368j mo24583a();
    }

    /* JADX INFO: renamed from: fq.j$b */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m29992d2 = {"Lfq/j$b;", BuildConfig.FLAVOR, "<init>", "()V", "c", "b", "a", "Lfq/j$b$a;", "Lfq/j$b$b;", "Lfq/j$b$c;", "permissions_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static abstract class b {

        /* JADX INFO: renamed from: fq.j$b$a */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lfq/j$b$a;", "Lfq/j$b;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "permissions_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class a extends b {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final a f21086a = new a();

            public a() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return -588562023;
            }

            @NotNull
            public String toString() {
                return "Denied";
            }
        }

        /* JADX INFO: renamed from: fq.j$b$b, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lfq/j$b$b;", "Lfq/j$b;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "permissions_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class C14083b extends b {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final C14083b f21087a = new C14083b();

            public C14083b() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof C14083b);
            }

            public int hashCode() {
                return 726963865;
            }

            @NotNull
            public String toString() {
                return "NotSupported";
            }
        }

        /* JADX INFO: renamed from: fq.j$b$c */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lfq/j$b$c;", "Lfq/j$b;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "permissions_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class c extends b {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final c f21088a = new c();

            public c() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof c);
            }

            public int hashCode() {
                return -190170683;
            }

            @NotNull
            public String toString() {
                return "Success";
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    /* JADX INFO: renamed from: fq.j$c */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ldv/i;", "Lfq/j$b;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.permissions.DeviceFeatureRequestWorker$run$1", m26366f = "DeviceFeatureRequestWorker.kt", m26367l = {103, 62, 68, 77, 85}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC3922i<? super b>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: A */
        public int f21089A;

        /* JADX INFO: renamed from: B */
        public /* synthetic */ Object f21090B;

        /* JADX INFO: renamed from: t */
        public Object f21092t;

        /* JADX INFO: renamed from: u */
        public Object f21093u;

        /* JADX INFO: renamed from: v */
        public Object f21094v;

        /* JADX INFO: renamed from: w */
        public Object f21095w;

        /* JADX INFO: renamed from: x */
        public Object f21096x;

        /* JADX INFO: renamed from: y */
        public Object f21097y;

        /* JADX INFO: renamed from: z */
        public int f21098z;

        /* JADX INFO: renamed from: fq.j$c$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3922i<b> f21099a;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC3922i<? super b> interfaceC3922i) {
                this.f21099a = interfaceC3922i;
            }

            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(C5474a c5474a, InterfaceC4681b<? super Unit> interfaceC4681b) {
                if (c5474a == null || c5474a.getResultCode() != -1) {
                    Object objEmit = this.f21099a.emit(b.a.f21086a, interfaceC4681b);
                    return objEmit == C5447c.m24843e() ? objEmit : Unit.f28062a;
                }
                Object objEmit2 = this.f21099a.emit(b.c.f21088a, interfaceC4681b);
                return objEmit2 == C5447c.m24843e() ? objEmit2 : Unit.f28062a;
            }
        }

        /* JADX INFO: renamed from: fq.j$c$b */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class b implements Function1<C7997g, Unit> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC1012n<C13946n<? extends C7997g>> f21100a;

            /* JADX WARN: Multi-variable type inference failed */
            public b(InterfaceC1012n<? super C13946n<? extends C7997g>> interfaceC1012n) {
                this.f21100a = interfaceC1012n;
            }

            /* JADX INFO: renamed from: a */
            public final void m24586a(C7997g c7997g) {
                this.f21100a.resumeWith(C13946n.m52691b(C13946n.m52690a(C13946n.m52691b(c7997g))));
            }

            @Override // p638kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C7997g c7997g) {
                m24586a(c7997g);
                return Unit.f28062a;
            }
        }

        /* JADX INFO: renamed from: fq.j$c$c, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class C14084c implements InterfaceC11282f {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC1012n<C13946n<? extends C7997g>> f21101a;

            /* JADX WARN: Multi-variable type inference failed */
            public C14084c(InterfaceC1012n<? super C13946n<? extends C7997g>> interfaceC1012n) {
                this.f21101a = interfaceC1012n;
            }

            @Override // p457tb.InterfaceC11282f
            public final void onFailure(Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                InterfaceC1012n<C13946n<? extends C7997g>> interfaceC1012n = this.f21101a;
                C13946n.Companion companion = C13946n.INSTANCE;
                interfaceC1012n.resumeWith(C13946n.m52691b(C13946n.m52690a(C13946n.m52691b(C13947o.m52700a(exception)))));
            }
        }

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            c cVar = C5368j.this.new c(interfaceC4681b);
            cVar.f21090B = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x0155, code lost:
        
            if (r0.emit(r3, r13) == r1) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0190, code lost:
        
            if (r0.emit(r3, r13) == r1) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x0233, code lost:
        
            if (r0.emit(r8, r13) == r1) goto L50;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            C7999i c7999iM32638b;
            LocationRequest locationRequest;
            LocationSettingsRequest locationSettingsRequest;
            Object obj2;
            IntentSender.SendIntentException e10;
            C7999i c7999i;
            Throwable th2;
            LocationSettingsRequest locationSettingsRequest2;
            LocationRequest locationRequest2;
            InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f21090B;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f21089A;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                LocationRequest locationRequestBuild = new LocationRequest.Builder(10000L).setPriority(100).setMinUpdateIntervalMillis(5000L).build();
                Intrinsics.checkNotNullExpressionValue(locationRequestBuild, "build(...)");
                LocationSettingsRequest locationSettingsRequestM12247b = new LocationSettingsRequest.C2592a().m12246a(locationRequestBuild).m12248c(true).m12247b();
                Intrinsics.checkNotNullExpressionValue(locationSettingsRequestM12247b, "build(...)");
                c7999iM32638b = C7996f.m32638b(C5368j.this.context);
                Intrinsics.checkNotNullExpressionValue(c7999iM32638b, "getSettingsClient(...)");
                this.f21090B = interfaceC3922i;
                this.f21092t = C6015l.m26378a(locationRequestBuild);
                this.f21093u = locationSettingsRequestM12247b;
                this.f21094v = c7999iM32638b;
                this.f21098z = 0;
                this.f21089A = 1;
                C1020p c1020p = new C1020p(C5446b.m24841c(this), 1);
                c1020p.m5884G();
                Task taskCheckLocationSettings = c7999iM32638b.checkLocationSettings(locationSettingsRequestM12247b);
                Intrinsics.checkNotNullExpressionValue(taskCheckLocationSettings, "checkLocationSettings(...)");
                taskCheckLocationSettings.mo12263g(new d(new b(c1020p)));
                taskCheckLocationSettings.mo12261e(new C14084c(c1020p));
                Object objM5908y = c1020p.m5908y();
                if (objM5908y == C5447c.m24843e()) {
                    C6011h.m26375c(this);
                }
                if (objM5908y != objM24843e) {
                    locationRequest = locationRequestBuild;
                    obj = objM5908y;
                    locationSettingsRequest = locationSettingsRequestM12247b;
                }
                return objM24843e;
            }
            if (i10 == 1) {
                c7999iM32638b = (C7999i) this.f21094v;
                locationSettingsRequest = (LocationSettingsRequest) this.f21093u;
                locationRequest = (LocationRequest) this.f21092t;
                C13947o.m52701b(obj);
            } else {
                if (i10 == 2) {
                    C13947o.m52701b(obj);
                    return Unit.f28062a;
                }
                if (i10 == 3) {
                    C13947o.m52701b(obj);
                    return Unit.f28062a;
                }
                if (i10 != 4) {
                    if (i10 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    return Unit.f28062a;
                }
                th2 = (Throwable) this.f21096x;
                obj2 = this.f21095w;
                c7999i = (C7999i) this.f21094v;
                locationSettingsRequest2 = (LocationSettingsRequest) this.f21093u;
                locationRequest2 = (LocationRequest) this.f21092t;
                try {
                    C13947o.m52701b(obj);
                    throw new C13933d();
                } catch (IntentSender.SendIntentException e11) {
                    e10 = e11;
                    b.C14083b c14083b = b.C14083b.f21087a;
                    this.f21090B = C6015l.m26378a(interfaceC3922i);
                    this.f21092t = C6015l.m26378a(locationRequest2);
                    this.f21093u = C6015l.m26378a(locationSettingsRequest2);
                    this.f21094v = C6015l.m26378a(c7999i);
                    this.f21095w = C6015l.m26378a(obj2);
                    this.f21096x = C6015l.m26378a(th2);
                    this.f21097y = C6015l.m26378a(e10);
                    this.f21089A = 5;
                }
            }
            Object value = ((C13946n) obj).getValue();
            if (C13946n.m52697h(value)) {
                b.c cVar = b.c.f21088a;
                this.f21090B = C6015l.m26378a(interfaceC3922i);
                this.f21092t = C6015l.m26378a(locationRequest);
                this.f21093u = C6015l.m26378a(locationSettingsRequest);
                this.f21094v = C6015l.m26378a(c7999iM32638b);
                this.f21095w = C6015l.m26378a(value);
                this.f21089A = 2;
            } else {
                Throwable thM52694e = C13946n.m52694e(value);
                if (thM52694e instanceof C7493n) {
                    try {
                        PendingIntent pendingIntentM31234c = ((C7493n) thM52694e).m31234c();
                        Intrinsics.checkNotNullExpressionValue(pendingIntentM31234c, "getResolution(...)");
                        C5482i c5482iM24983a = new C5482i.a(pendingIntentM31234c).m24983a();
                        C5368j.this.resolvableApiLauncher.m24957b(c5482iM24983a);
                        C0903g0 c0903g0 = new C0903g0();
                        a aVar = new a(interfaceC3922i);
                        this.f21090B = interfaceC3922i;
                        this.f21092t = C6015l.m26378a(locationRequest);
                        this.f21093u = C6015l.m26378a(locationSettingsRequest);
                        this.f21094v = C6015l.m26378a(c7999iM32638b);
                        this.f21095w = C6015l.m26378a(value);
                        this.f21096x = C6015l.m26378a(thM52694e);
                        this.f21097y = C6015l.m26378a(c5482iM24983a);
                        this.f21089A = 4;
                        if (c0903g0.collect(aVar, this) != objM24843e) {
                            obj2 = value;
                            c7999i = c7999iM32638b;
                            th2 = thM52694e;
                            locationSettingsRequest2 = locationSettingsRequest;
                            locationRequest2 = locationRequest;
                            throw new C13933d();
                        }
                    } catch (IntentSender.SendIntentException e12) {
                        obj2 = value;
                        e10 = e12;
                        c7999i = c7999iM32638b;
                        th2 = thM52694e;
                        locationSettingsRequest2 = locationSettingsRequest;
                        locationRequest2 = locationRequest;
                        b.C14083b c14083b2 = b.C14083b.f21087a;
                        this.f21090B = C6015l.m26378a(interfaceC3922i);
                        this.f21092t = C6015l.m26378a(locationRequest2);
                        this.f21093u = C6015l.m26378a(locationSettingsRequest2);
                        this.f21094v = C6015l.m26378a(c7999i);
                        this.f21095w = C6015l.m26378a(obj2);
                        this.f21096x = C6015l.m26378a(th2);
                        this.f21097y = C6015l.m26378a(e10);
                        this.f21089A = 5;
                    }
                } else {
                    b.C14083b c14083b3 = b.C14083b.f21087a;
                    this.f21090B = C6015l.m26378a(interfaceC3922i);
                    this.f21092t = C6015l.m26378a(locationRequest);
                    this.f21093u = C6015l.m26378a(locationSettingsRequest);
                    this.f21094v = C6015l.m26378a(c7999iM32638b);
                    this.f21095w = C6015l.m26378a(value);
                    this.f21096x = C6015l.m26378a(thM52694e);
                    this.f21089A = 3;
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

    /* JADX INFO: renamed from: fq.j$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class d implements InterfaceC11284g {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f21102a;

        public d(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f21102a = function;
        }

        @Override // p457tb.InterfaceC11284g
        public final /* synthetic */ void onSuccess(Object obj) {
            this.f21102a.invoke(obj);
        }
    }

    public C5368j(@NotNull AbstractC5477d<C5482i> resolvableApiLauncher, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(resolvableApiLauncher, "resolvableApiLauncher");
        Intrinsics.checkNotNullParameter(context, "context");
        this.resolvableApiLauncher = resolvableApiLauncher;
        this.context = context;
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

    @Override // p277ln.InterfaceC7633o, ls.InterfaceC7689j
    @NotNull
    public InterfaceC3920h<b> run() {
        return C3924j.m20022w(new c(null));
    }
}
