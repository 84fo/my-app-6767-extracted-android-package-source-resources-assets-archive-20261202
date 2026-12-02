package tm;

import com.github.luben.zstd.BuildConfig;
import dm.C3875a;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p093e3.AbstractC4035m;
import p093e3.C4028i0;
import p093e3.C4032k0;
import p093e3.C4034l0;
import p093e3.InterfaceC4039o;
import p120f3.C4874l;
import p140fu.C5447c;
import p196ic.C6493c;
import p196ic.C6494d;
import p204j.ActivityC6690b;
import p634zt.C13941i;
import p634zt.C13946n;
import p634zt.C13947o;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: tm.f */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m29992d2 = {"Ltm/f;", BuildConfig.FLAVOR, "Lj/b;", "activity", "<init>", "(Lj/b;)V", BuildConfig.FLAVOR, "nonce", "Ldv/h;", "Ltm/g;", "c", "(Ljava/lang/String;)Ldv/h;", "a", "Lj/b;", "e", "()Lj/b;", "Le3/o;", "b", "Lzt/h;", "f", "()Le3/o;", "credentialManager", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11406f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ActivityC6690b activity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h credentialManager;

    /* JADX INFO: renamed from: tm.f$a */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ldv/i;", "Ltm/g;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.universalapp.externalidentity.GoogleSignInManager$acquireGoogleCredentials$1", m26366f = "GoogleSignInManager.kt", m26367l = {24, 33, 53}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class a extends AbstractC6016m implements Function2<InterfaceC3922i<? super AbstractC11407g>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: B */
        public final /* synthetic */ String f41972B;

        /* JADX INFO: renamed from: t */
        public Object f41973t;

        /* JADX INFO: renamed from: u */
        public Object f41974u;

        /* JADX INFO: renamed from: v */
        public Object f41975v;

        /* JADX INFO: renamed from: w */
        public Object f41976w;

        /* JADX INFO: renamed from: x */
        public int f41977x;

        /* JADX INFO: renamed from: y */
        public int f41978y;

        /* JADX INFO: renamed from: z */
        public /* synthetic */ Object f41979z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f41972B = str;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            a aVar = C11406f.this.new a(this.f41972B, interfaceC4681b);
            aVar.f41979z = obj;
            return aVar;
        }

        /* JADX WARN: Code duplicated, block: B:28:0x00db A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:11:0x0036, B:23:0x00b1, B:25:0x00bb, B:27:0x00c7, B:29:0x00e2, B:28:0x00db, B:20:0x0057), top: B:44:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:35:0x00f8  */
        /* JADX WARN: Code duplicated, block: B:37:0x00fc  */
        /* JADX WARN: Code duplicated, block: B:38:0x00ff  */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x012c, code lost:
        
            if (r0.emit(r10, r9) == r1) goto L41;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objM52691b;
            Throwable thM52694e;
            AbstractC4035m credential;
            Object error;
            InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f41979z;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f41978y;
            try {
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    AbstractC11407g.c cVar = AbstractC11407g.c.f41982a;
                    this.f41979z = interfaceC3922i;
                    this.f41978y = 1;
                    if (interfaceC3922i.emit(cVar, this) != objM24843e) {
                    }
                    return objM24843e;
                }
                if (i10 == 1) {
                    C13947o.m52701b(obj);
                } else if (i10 == 2) {
                    C13947o.m52701b(obj);
                    credential = ((C4034l0) obj).getCredential();
                    if ((credential instanceof C4028i0) || !Intrinsics.m30301c(credential.getCom.appsflyer.sdk_base.referrer.Payload.TYPE java.lang.String(), "com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL")) {
                        error = new AbstractC11407g.Error("UnexpectedCredentialType");
                    } else {
                        error = new AbstractC11407g.Success(C6494d.INSTANCE.m27657a(credential.getData()).getF25125e());
                    }
                    objM52691b = C13946n.m52691b(error);
                    thM52694e = C13946n.m52694e(objM52691b);
                    if (thM52694e != null) {
                        if (thM52694e instanceof C4874l) {
                            objM52691b = AbstractC11407g.a.f41980a;
                        } else {
                            String simpleName = thM52694e.getClass().getSimpleName();
                            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                            objM52691b = new AbstractC11407g.Error(simpleName);
                        }
                    }
                    AbstractC11407g abstractC11407g = (AbstractC11407g) objM52691b;
                    this.f41979z = C6015l.m26378a(interfaceC3922i);
                    this.f41973t = C6015l.m26378a(abstractC11407g);
                    this.f41974u = null;
                    this.f41975v = null;
                    this.f41976w = null;
                    this.f41978y = 3;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                return Unit.f28062a;
                C11406f c11406f = C11406f.this;
                String str = this.f41972B;
                C13946n.Companion companion = C13946n.INSTANCE;
                String string = c11406f.getActivity().getString(C3875a.f16282a);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                C6493c c6493cM27643a = new C6493c.a(string).m27644b(str).m27643a();
                C4032k0 c4032k0M20333b = new C4032k0.a().m20332a(c6493cM27643a).m20333b();
                InterfaceC4039o interfaceC4039oM44568f = c11406f.m44568f();
                ActivityC6690b activity = c11406f.getActivity();
                this.f41979z = interfaceC3922i;
                this.f41973t = C6015l.m26378a(interfaceC3922i);
                this.f41974u = C6015l.m26378a(c6493cM27643a);
                this.f41975v = C6015l.m26378a(string);
                this.f41976w = C6015l.m26378a(c4032k0M20333b);
                this.f41977x = 0;
                this.f41978y = 2;
                obj = interfaceC4039oM44568f.m20347c(activity, c4032k0M20333b, this);
                if (obj != objM24843e) {
                    credential = ((C4034l0) obj).getCredential();
                    if (credential instanceof C4028i0) {
                        error = new AbstractC11407g.Error("UnexpectedCredentialType");
                    } else {
                        error = new AbstractC11407g.Error("UnexpectedCredentialType");
                    }
                    objM52691b = C13946n.m52691b(error);
                    thM52694e = C13946n.m52694e(objM52691b);
                    if (thM52694e != null) {
                        if (thM52694e instanceof C4874l) {
                            objM52691b = AbstractC11407g.a.f41980a;
                        } else {
                            String simpleName2 = thM52694e.getClass().getSimpleName();
                            Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                            objM52691b = new AbstractC11407g.Error(simpleName2);
                        }
                    }
                    AbstractC11407g abstractC11407g2 = (AbstractC11407g) objM52691b;
                    this.f41979z = C6015l.m26378a(interfaceC3922i);
                    this.f41973t = C6015l.m26378a(abstractC11407g2);
                    this.f41974u = null;
                    this.f41975v = null;
                    this.f41976w = null;
                    this.f41978y = 3;
                }
            } catch (Throwable th2) {
                C13946n.Companion companion2 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
            }
            return objM24843e;
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super AbstractC11407g> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public C11406f(@NotNull ActivityC6690b activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.credentialManager = C13941i.m52686a(new Function0() { // from class: tm.e
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11406f.m44565d(this.f41968a);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC4039o m44565d(C11406f c11406f) {
        return InterfaceC4039o.INSTANCE.m20349a(c11406f.activity);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final InterfaceC3920h<AbstractC11407g> m44566c(@NotNull String nonce) {
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        return C3924j.m20022w(new a(nonce, null));
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final ActivityC6690b getActivity() {
        return this.activity;
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC4039o m44568f() {
        return (InterfaceC4039o) this.credentialManager.getValue();
    }
}
