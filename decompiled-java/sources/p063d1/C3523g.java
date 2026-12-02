package p063d1;

import android.content.Context;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p144g0.AbstractC5576w2;
import p144g0.C5506f0;
import p144g0.C5510g0;
import p144g0.C5512g2;
import p144g0.C5518i0;
import p144g0.C5551q1;
import p144g0.C5557s;
import p144g0.C5569v;
import p144g0.C5580x2;
import p144g0.InterfaceC5529l;
import p144g0.InterfaceC5553r;
import p144g0.InterfaceC5561t;
import p297n0.C8448b2;
import p297n0.C8463e;
import p297n0.C8500k0;
import p297n0.InterfaceC8482h0;
import p297n0.InterfaceC8494j0;
import p297n0.InterfaceC8520o0;
import p297n0.InterfaceC8525p0;
import p325o5.C9090a;
import p353p0.C9824f;
import p353p0.C9844z;
import p372q0.C10212c;
import p404r0.C10567d;
import p404r0.C10577n;
import p404r0.InterfaceC10564a;
import p404r0.InterfaceC10566c;
import p549x2.C12778g;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7214m;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.C7258g0;
import p638kotlin.jvm.internal.Intrinsics;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: d1.g */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\b\b\u0002\u0010#\u001a\u00020\"H\u0000¢\u0006\u0004\b$\u0010%J'\u0010)\u001a\u00020\u001f2\u0016\u0010(\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010'0&\"\u0004\u0018\u00010'H\u0017¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u001fH\u0017¢\u0006\u0004\b+\u0010\u0003J'\u0010.\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,H\u0017¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b0\u00101R\u0014\u00104\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R*\u0010=\u001a\u0004\u0018\u0001058\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b6\u00107\u0012\u0004\b<\u0010\u0003\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001e\u0010@\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b>\u0010?R$\u0010C\u001a\u0010\u0012\f\u0012\n A*\u0004\u0018\u00010\u001c0\u001c0\u001b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bB\u0010?R\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR*\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\bL\u0010M\u0012\u0004\bR\u0010\u0003\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR \u0010X\u001a\u000e\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020U0S8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bV\u0010WR$\u0010^\u001a\u0012\u0012\u0004\u0012\u00020Z0Yj\b\u0012\u0004\u0012\u00020Z`[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\"\u0010f\u001a\u00020_8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR$\u0010g\u001a\u00020_2\u0006\u0010g\u001a\u00020_8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bh\u0010c\"\u0004\bi\u0010e¨\u0006j"}, m29992d2 = {"Ld1/g;", BuildConfig.FLAVOR, "<init>", "()V", "Landroidx/lifecycle/s;", "lifecycleOwner", "Lg0/v;", "primaryCameraSelector", "secondaryCameraSelector", "Lg0/i0;", "primaryCompositionSettings", "secondaryCompositionSettings", "Lg0/g2;", "sessionConfig", "Lg0/l;", "n", "(Landroidx/lifecycle/s;Lg0/v;Lg0/v;Lg0/i0;Lg0/i0;Lg0/g2;)Lg0/l;", "cameraSelector", "Lg0/t;", "cameraInfo", "Ln0/h0;", "q", "(Lg0/v;Lg0/t;)Ln0/h0;", "Landroid/content/Context;", "context", "Lg0/g0;", "cameraXConfig", "Lpe/x;", "Ljava/lang/Void;", "u", "(Landroid/content/Context;Lg0/g0;)Lpe/x;", BuildConfig.FLAVOR, "p", "(Lg0/g0;)V", BuildConfig.FLAVOR, "clearConfigProvider", "B", "(Z)Lpe/x;", BuildConfig.FLAVOR, "Lg0/w2;", "useCases", "D", "([Lg0/w2;)V", "E", "Lg0/x2;", "useCaseGroup", "m", "(Landroidx/lifecycle/s;Lg0/v;Lg0/x2;)Lg0/l;", "r", "(Lg0/v;)Lg0/t;", "a", "Ljava/lang/Object;", "lock", "Lg0/g0$b;", "b", "Lg0/g0$b;", "t", "()Lg0/g0$b;", "y", "(Lg0/g0$b;)V", "getCameraXConfigProvider$camera_lifecycle_release$annotations", "cameraXConfigProvider", "c", "Lpe/x;", "cameraXInitializeFuture", "kotlin.jvm.PlatformType", "d", "cameraXShutdownFuture", "Ld1/h;", "e", "Ld1/h;", "lifecycleCameraRepository", "Lg0/f0;", "f", "Lg0/f0;", "cameraX", "g", "Landroid/content/Context;", "getContext$camera_lifecycle_release", "()Landroid/content/Context;", "A", "(Landroid/content/Context;)V", "getContext$camera_lifecycle_release$annotations", BuildConfig.FLAVOR, "Lg0/s;", "Ln0/e;", "h", "Ljava/util/Map;", "cameraInfoMap", "Ljava/util/HashSet;", "Ld1/h$a;", "Lkotlin/collections/HashSet;", "i", "Ljava/util/HashSet;", "lifecycleCameraKeys", BuildConfig.FLAVOR, "j", "I", "getConfigImplType", "()I", "z", "(I)V", "configImplType", "cameraOperatingMode", "s", "x", "camera-lifecycle_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C3523g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Object lock = new Object();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public C5510g0.b cameraXConfigProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public InterfaceFutureC10017x<Void> cameraXInitializeFuture;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public InterfaceFutureC10017x<Void> cameraXShutdownFuture;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C3524h lifecycleCameraRepository;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public C5506f0 cameraX;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public Context context;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Map<C5557s, C8463e> cameraInfoMap;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final HashSet<C3524h.a> lifecycleCameraKeys;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int configImplType;

    /* JADX INFO: renamed from: d1.g$a */
    @Metadata(m29993k = 3, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class a implements C5510g0.b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C5510g0 f15194a;

        public a(C5510g0 c5510g0) {
            this.f15194a = c5510g0;
        }

        @Override // p144g0.C5510g0.b
        public final C5510g0 getCameraXConfig() {
            return this.f15194a;
        }
    }

    /* JADX INFO: renamed from: d1.g$b */
    @Metadata(m29991d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"d1/g$b", "Lr0/c;", "Ljava/lang/Void;", "void", BuildConfig.FLAVOR, "a", "(Ljava/lang/Void;)V", BuildConfig.FLAVOR, "t", "onFailure", "(Ljava/lang/Throwable;)V", "camera-lifecycle_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class b implements InterfaceC10566c<Void> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C5506f0 f15196b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Context f15197c;

        public b(C5506f0 c5506f0, Context context) {
            this.f15196b = c5506f0;
            this.f15197c = context;
        }

        @Override // p404r0.InterfaceC10566c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            C3523g.this.cameraX = this.f15196b;
            C3523g.this.m18637A(C9824f.m39276a(this.f15197c));
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable t8) {
            Intrinsics.checkNotNullParameter(t8, "t");
            C3523g.this.m18638B(false);
        }
    }

    public C3523g() {
        InterfaceFutureC10017x<Void> interfaceFutureC10017xM41845p = C10577n.m41845p(null);
        Intrinsics.checkNotNullExpressionValue(interfaceFutureC10017xM41845p, "immediateFuture(...)");
        this.cameraXShutdownFuture = interfaceFutureC10017xM41845p;
        C3524h c3524hM18653c = C3524h.m18653c();
        Intrinsics.checkNotNullExpressionValue(c3524hM18653c, "getInstance(...)");
        this.lifecycleCameraRepository = c3524hM18653c;
        this.cameraInfoMap = new HashMap();
        this.lifecycleCameraKeys = new HashSet<>();
        this.configImplType = -1;
    }

    /* JADX INFO: renamed from: C */
    public static final void m18621C(C3523g c3523g) {
        c3523g.m18640E();
        c3523g.lifecycleCameraRepository.m18661i(c3523g.lifecycleCameraKeys);
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ InterfaceC5529l m18634o(C3523g c3523g, InterfaceC0716s interfaceC0716s, C5569v c5569v, C5569v c5569v2, C5518i0 c5518i0, C5518i0 c5518i1, C5512g2 c5512g2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            c5569v2 = null;
        }
        C5569v c5569v3 = c5569v2;
        if ((i10 & 8) != 0) {
            c5518i0 = C5518i0.f21646d;
        }
        C5518i0 c5518i2 = c5518i0;
        if ((i10 & 16) != 0) {
            c5518i1 = C5518i0.f21646d;
        }
        return c3523g.m18642n(interfaceC0716s, c5569v, c5569v3, c5518i2, c5518i1, c5512g2);
    }

    /* JADX INFO: renamed from: v */
    public static final InterfaceFutureC10017x m18635v(C5506f0 c5506f0, Void r10) {
        return c5506f0.m25071l();
    }

    /* JADX INFO: renamed from: w */
    public static final InterfaceFutureC10017x m18636w(Function1 function1, Object obj) {
        return (InterfaceFutureC10017x) function1.invoke(obj);
    }

    /* JADX INFO: renamed from: A */
    public final void m18637A(@Nullable Context context) {
        this.context = context;
    }

    @NotNull
    /* JADX INFO: renamed from: B */
    public final InterfaceFutureC10017x<Void> m18638B(boolean clearConfigProvider) {
        InterfaceFutureC10017x<Void> interfaceFutureC10017xM41845p;
        C9844z.m39377f(new Runnable() { // from class: d1.f
            @Override // java.lang.Runnable
            public final void run() {
                C3523g.m18621C(this.f15183a);
            }
        });
        C5506f0 c5506f0 = this.cameraX;
        if (c5506f0 != null) {
            Intrinsics.checkNotNull(c5506f0);
            interfaceFutureC10017xM41845p = c5506f0.m25075q();
        } else {
            interfaceFutureC10017xM41845p = C10577n.m41845p(null);
        }
        Intrinsics.checkNotNull(interfaceFutureC10017xM41845p);
        synchronized (this.lock) {
            if (clearConfigProvider) {
                try {
                    this.cameraXConfigProvider = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.cameraXInitializeFuture = null;
            this.cameraXShutdownFuture = interfaceFutureC10017xM41845p;
            this.cameraInfoMap.clear();
            this.lifecycleCameraKeys.clear();
            Unit unit = Unit.f28062a;
        }
        this.cameraX = null;
        this.context = null;
        return interfaceFutureC10017xM41845p;
    }

    /* JADX INFO: renamed from: D */
    public void m18639D(@NotNull AbstractC5576w2... useCases) {
        Intrinsics.checkNotNullParameter(useCases, "useCases");
        C9090a.m37189c("CX:unbind");
        try {
            C9844z.m39373b();
            if (m18646s() == 2) {
                throw new UnsupportedOperationException("Unbind UseCase is not supported in concurrent camera mode, call unbindAll() first.");
            }
            this.lifecycleCameraRepository.m18665m(new C5551q1(C7214m.m30163I(useCases), null, null, 6, null), this.lifecycleCameraKeys);
            Unit unit = Unit.f28062a;
            C9090a.m37192f();
        } catch (Throwable th2) {
            C9090a.m37192f();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: E */
    public void m18640E() {
        C9090a.m37189c("CX:unbindAll");
        try {
            C9844z.m39373b();
            m18649x(0);
            this.lifecycleCameraRepository.m18666n(this.lifecycleCameraKeys);
            Unit unit = Unit.f28062a;
        } finally {
            C9090a.m37192f();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: m */
    public InterfaceC5529l m18641m(@NotNull InterfaceC0716s lifecycleOwner, @NotNull C5569v cameraSelector, @NotNull C5580x2 useCaseGroup) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(cameraSelector, "cameraSelector");
        Intrinsics.checkNotNullParameter(useCaseGroup, "useCaseGroup");
        C9090a.m37189c("CX:bindToLifecycle-UseCaseGroup");
        try {
            if (m18646s() == 2) {
                throw new UnsupportedOperationException("bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first.");
            }
            m18649x(1);
            InterfaceC5529l interfaceC5529lM18634o = m18634o(this, lifecycleOwner, cameraSelector, null, null, null, new C5551q1(useCaseGroup), 28, null);
            C9090a.m37192f();
            return interfaceC5529lM18634o;
        } catch (Throwable th2) {
            C9090a.m37192f();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: n */
    public final InterfaceC5529l m18642n(InterfaceC0716s lifecycleOwner, C5569v primaryCameraSelector, C5569v secondaryCameraSelector, C5518i0 primaryCompositionSettings, C5518i0 secondaryCompositionSettings, C5512g2 sessionConfig) {
        InterfaceC8525p0 interfaceC8525p0;
        C8463e c8463e;
        C9090a.m37189c("CX:bindToLifecycle-internal");
        try {
            C9844z.m39373b();
            C5506f0 c5506f0 = this.cameraX;
            Intrinsics.checkNotNull(c5506f0);
            InterfaceC8525p0 interfaceC8525p0M25360g = primaryCameraSelector.m25360g(c5506f0.m25068h().m34754m());
            Intrinsics.checkNotNullExpressionValue(interfaceC8525p0M25360g, "select(...)");
            interfaceC8525p0M25360g.mo34800r(true);
            InterfaceC5561t interfaceC5561tM18645r = m18645r(primaryCameraSelector);
            Intrinsics.m30302d(interfaceC5561tM18645r, "null cannot be cast to non-null type androidx.camera.core.impl.AdapterCameraInfo");
            C8463e c8463e2 = (C8463e) interfaceC5561tM18645r;
            if (secondaryCameraSelector != null) {
                C5506f0 c5506f1 = this.cameraX;
                Intrinsics.checkNotNull(c5506f1);
                InterfaceC8525p0 interfaceC8525p0M25360g2 = secondaryCameraSelector.m25360g(c5506f1.m25068h().m34754m());
                interfaceC8525p0M25360g2.mo34800r(false);
                InterfaceC5561t interfaceC5561tM18645r2 = m18645r(secondaryCameraSelector);
                Intrinsics.m30302d(interfaceC5561tM18645r2, "null cannot be cast to non-null type androidx.camera.core.impl.AdapterCameraInfo");
                interfaceC8525p0 = interfaceC8525p0M25360g2;
                c8463e = (C8463e) interfaceC5561tM18645r2;
            } else {
                interfaceC8525p0 = null;
                c8463e = null;
            }
            C5557s c5557sM25309e = C5557s.INSTANCE.m25309e(c8463e2, c8463e);
            C3519c c3519cM18656d = this.lifecycleCameraRepository.m18656d(lifecycleOwner, c5557sM25309e);
            Collection<C3519c> collectionM18658f = this.lifecycleCameraRepository.m18658f();
            for (AbstractC5576w2 abstractC5576w2 : sessionConfig.m25202k()) {
                for (C3519c c3519c : collectionM18658f) {
                    Intrinsics.checkNotNullExpressionValue(c3519c, "next(...)");
                    C3519c c3519c2 = c3519c;
                    if (c3519c2.m18616v(abstractC5576w2) && !Intrinsics.m30301c(c3519c2.m18614t(), lifecycleOwner)) {
                        C7258g0 c7258g0 = C7258g0.f28165a;
                        String str = String.format("Use case %s already bound to a different lifecycle.", Arrays.copyOf(new Object[]{abstractC5576w2}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        throw new IllegalStateException(str);
                    }
                }
            }
            if (c3519cM18656d == null) {
                C3524h c3524h = this.lifecycleCameraRepository;
                C5506f0 c5506f2 = this.cameraX;
                Intrinsics.checkNotNull(c5506f2);
                c3519cM18656d = c3524h.m18655b(lifecycleOwner, c5506f2.m25069i().mo25477b(interfaceC8525p0M25360g, interfaceC8525p0, c8463e2, c8463e, primaryCompositionSettings, secondaryCompositionSettings));
            }
            if (sessionConfig.m25202k().isEmpty()) {
                Intrinsics.checkNotNull(c3519cM18656d);
            } else {
                C3524h c3524h2 = this.lifecycleCameraRepository;
                Intrinsics.checkNotNull(c3519cM18656d);
                C5506f0 c5506f3 = this.cameraX;
                Intrinsics.checkNotNull(c5506f3);
                c3524h2.m18654a(c3519cM18656d, sessionConfig, c5506f3.m25067g().mo35000f());
                this.lifecycleCameraKeys.add(C3524h.a.m18670a(lifecycleOwner, c5557sM25309e));
            }
            C9090a.m37192f();
            return c3519cM18656d;
        } catch (Throwable th2) {
            C9090a.m37192f();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m18643p(@NotNull C5510g0 cameraXConfig) {
        Intrinsics.checkNotNullParameter(cameraXConfig, "cameraXConfig");
        C9090a.m37189c("CX:configureInstanceInternal");
        try {
            synchronized (this.lock) {
                C12778g.m48587g(cameraXConfig);
                C12778g.m48590j(getCameraXConfigProvider() == null, "CameraX has already been configured. To use a different configuration, shutdown() must be called.");
                m18650y(new a(cameraXConfig));
                Unit unit = Unit.f28062a;
            }
            C9090a.m37192f();
        } catch (Throwable th2) {
            C9090a.m37192f();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: q */
    public final InterfaceC8482h0 m18644q(C5569v cameraSelector, InterfaceC5561t cameraInfo) {
        Iterator<InterfaceC5553r> it = cameraSelector.m25356c().iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        InterfaceC8482h0 interfaceC8482h0 = null;
        while (it.hasNext()) {
            InterfaceC5553r next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            InterfaceC5553r interfaceC5553r = next;
            if (!Intrinsics.m30301c(interfaceC5553r.m25287a(), InterfaceC5553r.f21716a)) {
                InterfaceC8494j0 interfaceC8494j0M34722a = C8448b2.m34722a(interfaceC5553r.m25287a());
                Context context = this.context;
                Intrinsics.checkNotNull(context);
                InterfaceC8482h0 interfaceC8482h0Mo34895a = interfaceC8494j0M34722a.mo34895a(cameraInfo, context);
                if (interfaceC8482h0Mo34895a == null) {
                    continue;
                } else {
                    if (interfaceC8482h0 != null) {
                        throw new IllegalArgumentException("Cannot apply multiple extended camera configs at the same time.");
                    }
                    interfaceC8482h0 = interfaceC8482h0Mo34895a;
                }
            }
        }
        return interfaceC8482h0 == null ? C8500k0.m34945a() : interfaceC8482h0;
    }

    @NotNull
    /* JADX INFO: renamed from: r */
    public InterfaceC5561t m18645r(@NotNull C5569v cameraSelector) {
        Object c8463e;
        Intrinsics.checkNotNullParameter(cameraSelector, "cameraSelector");
        C9090a.m37189c("CX:getCameraInfo");
        try {
            C5506f0 c5506f0 = this.cameraX;
            Intrinsics.checkNotNull(c5506f0);
            InterfaceC8520o0 interfaceC8520o0Mo6150k = cameraSelector.m25360g(c5506f0.m25068h().m34754m()).mo6150k();
            Intrinsics.checkNotNullExpressionValue(interfaceC8520o0Mo6150k, "getCameraInfoInternal(...)");
            InterfaceC8482h0 interfaceC8482h0M18644q = m18644q(cameraSelector, interfaceC8520o0Mo6150k);
            C5557s.Companion companion = C5557s.INSTANCE;
            String strMo6202e = interfaceC8520o0Mo6150k.mo6202e();
            Intrinsics.checkNotNullExpressionValue(strMo6202e, "getCameraId(...)");
            C5557s c5557sM25307b = companion.m25307b(strMo6202e, null, interfaceC8482h0M18644q.mo34849b0());
            synchronized (this.lock) {
                try {
                    c8463e = this.cameraInfoMap.get(c5557sM25307b);
                    if (c8463e == null) {
                        c8463e = new C8463e(interfaceC8520o0Mo6150k, interfaceC8482h0M18644q);
                        this.cameraInfoMap.put(c5557sM25307b, c8463e);
                    }
                    Unit unit = Unit.f28062a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            C8463e c8463e2 = (C8463e) c8463e;
            C9090a.m37192f();
            return c8463e2;
        } catch (Throwable th3) {
            C9090a.m37192f();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: s */
    public final int m18646s() {
        C5506f0 c5506f0 = this.cameraX;
        if (c5506f0 == null) {
            return 0;
        }
        Intrinsics.checkNotNull(c5506f0);
        return c5506f0.m25067g().mo35000f().mo20255e();
    }

    @Nullable
    /* JADX INFO: renamed from: t, reason: from getter */
    public final C5510g0.b getCameraXConfigProvider() {
        return this.cameraXConfigProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: u */
    public final InterfaceFutureC10017x<Void> m18648u(@NotNull Context context, @Nullable C5510g0 cameraXConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (this.lock) {
            InterfaceFutureC10017x<Void> interfaceFutureC10017x = this.cameraXInitializeFuture;
            if (interfaceFutureC10017x != null) {
                Intrinsics.m30302d(interfaceFutureC10017x, "null cannot be cast to non-null type com.google.common.util.concurrent.ListenableFuture<java.lang.Void>");
                return interfaceFutureC10017x;
            }
            if (cameraXConfig != null) {
                m18643p(cameraXConfig);
            }
            final C5506f0 c5506f0 = new C5506f0(context, this.cameraXConfigProvider);
            m18651z(c5506f0.m25070j());
            C10567d c10567dM41825c = C10567d.m41825c(this.cameraXShutdownFuture);
            final Function1 function1 = new Function1() { // from class: d1.d
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C3523g.m18635v(c5506f0, (Void) obj);
                }
            };
            C10567d c10567dM41829g = c10567dM41825c.m41829g(new InterfaceC10564a() { // from class: d1.e
                @Override // p404r0.InterfaceC10564a
                public final InterfaceFutureC10017x apply(Object obj) {
                    return C3523g.m18636w(function1, obj);
                }
            }, C10212c.m40915b());
            Intrinsics.checkNotNullExpressionValue(c10567dM41829g, "transformAsync(...)");
            this.cameraXInitializeFuture = c10567dM41829g;
            C10577n.m41839j(c10567dM41829g, new b(c5506f0, context), C10212c.m40915b());
            InterfaceFutureC10017x<Void> interfaceFutureC10017xM41848s = C10577n.m41848s(c10567dM41829g);
            Intrinsics.checkNotNullExpressionValue(interfaceFutureC10017xM41848s, "nonCancellationPropagating(...)");
            return interfaceFutureC10017xM41848s;
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m18649x(int i10) {
        C5506f0 c5506f0 = this.cameraX;
        if (c5506f0 == null) {
            return;
        }
        Intrinsics.checkNotNull(c5506f0);
        c5506f0.m25067g().mo35000f().mo20257h(i10);
    }

    /* JADX INFO: renamed from: y */
    public final void m18650y(@Nullable C5510g0.b bVar) {
        this.cameraXConfigProvider = bVar;
    }

    /* JADX INFO: renamed from: z */
    public void m18651z(int i10) {
        this.configImplType = i10;
    }
}
