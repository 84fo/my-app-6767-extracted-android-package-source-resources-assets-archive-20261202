package p180hq;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.UUID;
import ls.InterfaceC7689j;
import org.jetbrains.annotations.NotNull;
import p019av.AbstractC1015n2;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.InterfaceC1021p0;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p137fq.C5382n1;
import p137fq.PermissionState;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: hq.i */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0013\u0010B\u001b\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u00020\r2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012¨\u0006\u0014"}, m29992d2 = {"Lhq/i;", "Lls/j;", "Lhq/i$b;", "Lhq/m;", "permissionsHelper", "Lfq/n1$c;", "props", "<init>", "(Lhq/m;Lfq/n1$c;)V", "Ldv/h;", "run", "()Ldv/h;", "otherWorker", BuildConfig.FLAVOR, "c", "(Lls/j;)Z", "b", "Lhq/m;", "Lfq/n1$c;", "a", "permissions_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C6286i implements InterfaceC7689j<b> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C6290m permissionsHelper;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C5382n1.Props props;

    /* JADX INFO: renamed from: hq.i$a */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, m29992d2 = {"Lhq/i$a;", BuildConfig.FLAVOR, "Lfq/n1$c;", "props", "Lhq/i;", "a", "(Lfq/n1$c;)Lhq/i;", "permissions_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface a {
        @NotNull
        /* JADX INFO: renamed from: a */
        C6286i mo27187a(@NotNull C5382n1.Props props);
    }

    /* JADX INFO: renamed from: hq.i$b */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m29992d2 = {"Lhq/i$b;", BuildConfig.FLAVOR, "Lfq/t1;", "permissionState", "<init>", "(Lfq/t1;)V", "a", "Lfq/t1;", "()Lfq/t1;", "permissions_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final PermissionState permissionState;

        public b(@NotNull PermissionState permissionState) {
            Intrinsics.checkNotNullParameter(permissionState, "permissionState");
            this.permissionState = permissionState;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final PermissionState getPermissionState() {
            return this.permissionState;
        }
    }

    /* JADX INFO: renamed from: hq.i$c */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ldv/i;", "Lhq/i$b;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.permissions.permissionRequest.PermissionRequestWorker$run$1", m26366f = "PermissionRequestWorker.kt", m26367l = {24, 29, Barcode.FORMAT_EAN_13}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC3922i<? super b>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f23962t;

        /* JADX INFO: renamed from: u */
        public Object f23963u;

        /* JADX INFO: renamed from: v */
        public int f23964v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f23965w;

        /* JADX INFO: renamed from: hq.i$c$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.permissions.permissionRequest.PermissionRequestWorker$run$1$1", m26366f = "PermissionRequestWorker.kt", m26367l = {}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f23967t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C6286i f23968u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ String f23969v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C6286i c6286i, String str, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f23968u = c6286i;
                this.f23969v = str;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f23968u, this.f23969v, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C5447c.m24843e();
                if (this.f23967t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                this.f23968u.permissionsHelper.m27198c(this.f23969v, this.f23968u.props);
                return Unit.f28062a;
            }
        }

        /* JADX INFO: renamed from: hq.i$c$b */
        @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lhq/c$d;", "it", BuildConfig.FLAVOR, "<anonymous>", "(Lhq/c$d;)Z"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.permissions.permissionRequest.PermissionRequestWorker$run$1$result$1", m26366f = "PermissionRequestWorker.kt", m26367l = {}, m26368m = "invokeSuspend")
        public static final class b extends AbstractC6016m implements Function2<C6280c.d, InterfaceC4681b<? super Boolean>, Object> {

            /* JADX INFO: renamed from: t */
            public int f23970t;

            /* JADX INFO: renamed from: u */
            public /* synthetic */ Object f23971u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ String f23972v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, InterfaceC4681b<? super b> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f23972v = str;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                b bVar = new b(this.f23972v, interfaceC4681b);
                bVar.f23971u = obj;
                return bVar;
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C6280c.d dVar = (C6280c.d) this.f23971u;
                C5447c.m24843e();
                if (this.f23970t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return C6005b.m26361a(Intrinsics.m30301c(dVar.getRequestId(), this.f23972v));
            }

            @Override // p638kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(C6280c.d dVar, InterfaceC4681b<? super Boolean> interfaceC4681b) {
                return ((b) create(dVar, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            c cVar = C6286i.this.new c(interfaceC4681b);
            cVar.f23965w = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x00a2, code lost:
        
            if (r0.emit(r3, r9) == r1) goto L21;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            String str;
            InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f23965w;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f23964v;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                AbstractC1015n2 abstractC1015n2M5663c = C0979g1.m5663c();
                a aVar = new a(C6286i.this, string, null);
                this.f23965w = interfaceC3922i;
                this.f23962t = string;
                this.f23964v = 1;
                if (C0987i.m5707g(abstractC1015n2M5663c, aVar, this) != objM24843e) {
                    str = string;
                }
                return objM24843e;
            }
            if (i10 == 1) {
                str = (String) this.f23962t;
                C13947o.m52701b(obj);
            } else if (i10 == 2) {
                str = (String) this.f23962t;
                C13947o.m52701b(obj);
                C6280c.d dVar = (C6280c.d) obj;
                b bVar = new b(dVar.getPermissionState());
                this.f23965w = C6015l.m26378a(interfaceC3922i);
                this.f23962t = C6015l.m26378a(str);
                this.f23963u = C6015l.m26378a(dVar);
                this.f23964v = 3;
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
            C6282e c6282e = new C6282e();
            b bVar2 = new b(str, null);
            this.f23965w = interfaceC3922i;
            this.f23962t = C6015l.m26378a(str);
            this.f23964v = 2;
            obj = C3924j.m20020u(c6282e, bVar2, this);
            if (obj != objM24843e) {
                C6280c.d dVar2 = (C6280c.d) obj;
                b bVar3 = new b(dVar2.getPermissionState());
                this.f23965w = C6015l.m26378a(interfaceC3922i);
                this.f23962t = C6015l.m26378a(str);
                this.f23963u = C6015l.m26378a(dVar2);
                this.f23964v = 3;
            }
            return objM24843e;
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super b> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public C6286i(@NotNull C6290m permissionsHelper, @NotNull C5382n1.Props props) {
        Intrinsics.checkNotNullParameter(permissionsHelper, "permissionsHelper");
        Intrinsics.checkNotNullParameter(props, "props");
        this.permissionsHelper = permissionsHelper;
        this.props = props;
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: b */
    public boolean mo16663b(@NotNull InterfaceC7689j<?> interfaceC7689j) {
        return super.mo16663b(interfaceC7689j);
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: c */
    public boolean mo16664c(@NotNull InterfaceC7689j<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        return super.mo16664c(otherWorker) && this.props.getPermission() == ((C6286i) otherWorker).props.getPermission();
    }

    @Override // ls.InterfaceC7689j
    @NotNull
    public InterfaceC3920h<b> run() {
        return C3924j.m20022w(new c(null));
    }
}
