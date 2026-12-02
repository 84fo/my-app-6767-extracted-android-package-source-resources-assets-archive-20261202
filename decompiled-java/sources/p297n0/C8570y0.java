package p297n0;

import androidx.p637lifecycle.AbstractC0676a0;
import androidx.p637lifecycle.InterfaceC0688e0;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p144g0.AbstractC5573w;
import p144g0.C5555r1;
import p144g0.C5557s;
import p144g0.InterfaceC5565u;
import p372q0.C10212c;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7211k0;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.C7225r0;
import p638kotlin.collections.C7230v;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n0.y0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 &2\u00020\u0001:\u0003.1,B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\n2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001b\u001a\u00020\n2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b%\u0010 J\u000f\u0010&\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u0010\u000eJ\u001d\u0010(\u001a\u00020\n2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00140\u0018H\u0002¢\u0006\u0004\b(\u0010)J\u001d\u0010+\u001a\u00020\n2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00140\u0018H\u0002¢\u0006\u0004\b+\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00100\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R$\u00108\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u000609R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001c\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u000f0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020H0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010FR&\u0010O\u001a\u0014\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0L0K8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010N¨\u0006P"}, m29992d2 = {"Ln0/y0;", BuildConfig.FLAVOR, "Ljava/util/concurrent/Executor;", "backgroundExecutor", "<init>", "(Ljava/util/concurrent/Executor;)V", "Ln0/n0;", "cameraFactory", "Ln0/d1;", "cameraRepository", BuildConfig.FLAVOR, "A", "(Ln0/n0;Ln0/d1;)V", "z", "()V", "Ln0/l2;", "listener", "k", "(Ln0/l2;)V", BuildConfig.FLAVOR, "Lg0/s;", "newFilteredIdentifiers", "t", "(Ljava/util/List;)V", BuildConfig.FLAVOR, "addedCameras", "removedCameras", "s", "(Ljava/util/Set;Ljava/util/Set;)V", BuildConfig.FLAVOR, "systemCameraId", "n", "(Ljava/lang/String;)V", "Ln0/o0;", "cameraInfoInternal", "w", "(Ln0/o0;)V", "u", "l", "addedIds", "o", "(Ljava/util/Set;)V", "removedIds", "q", "a", "Ljava/util/concurrent/Executor;", "b", "Ljava/lang/Object;", "observerLock", "c", "Ln0/n0;", "d", "Ln0/d1;", "Ln0/a3;", "e", "Ln0/a3;", "sourcePresenceObservable", "Ln0/y0$c;", "f", "Ln0/y0$c;", "sourceObserver", "g", "Ljava/util/List;", "currentFilteredIds", "Ljava/util/concurrent/atomic/AtomicBoolean;", "h", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isMonitoring", "Ljava/util/concurrent/CopyOnWriteArrayList;", "i", "Ljava/util/concurrent/CopyOnWriteArrayList;", "dependentInternalListeners", "Ln0/y0$b;", "j", "publicApiListeners", BuildConfig.FLAVOR, "Landroidx/lifecycle/e0;", "Lg0/w;", "Ljava/util/Map;", "cameraStateObservers", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C8570y0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Executor backgroundExecutor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Object observerLock;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public InterfaceC8515n0 cameraFactory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public C8459d1 cameraRepository;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public InterfaceC8443a3<List<C5557s>> sourcePresenceObservable;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final c sourceObserver;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public volatile List<C5557s> currentFilteredIds;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean isMonitoring;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final CopyOnWriteArrayList<InterfaceC8507l2> dependentInternalListeners;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final CopyOnWriteArrayList<ListenerWrapper> publicApiListeners;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Map<String, InterfaceC0688e0<AbstractC5573w>> cameraStateObservers;

    /* JADX INFO: renamed from: n0.y0$b, reason: from toString */
    @Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m29992d2 = {"Ln0/y0$b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "Ljava/util/concurrent/Executor;", "a", "Ljava/util/concurrent/Executor;", "()Ljava/util/concurrent/Executor;", "executor", "Lg0/u;", "listener", "Lg0/u;", "b", "()Lg0/u;", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final /* data */ class ListenerWrapper {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Executor executor;

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Executor getExecutor() {
            return this.executor;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final InterfaceC5565u m35258b() {
            return null;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (other instanceof ListenerWrapper) {
                return Intrinsics.m30301c(null, null) && Intrinsics.m30301c(this.executor, ((ListenerWrapper) other).executor);
            }
            return false;
        }

        public int hashCode() {
            throw null;
        }

        @NotNull
        public String toString() {
            return "ListenerWrapper(listener=" + ((Object) null) + ", executor=" + this.executor + ')';
        }
    }

    /* JADX INFO: renamed from: n0.y0$c */
    @Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Ln0/y0$c;", "Ln0/a3$a;", BuildConfig.FLAVOR, "Lg0/s;", "<init>", "(Ln0/y0;)V", "rawCameraIdentifiers", BuildConfig.FLAVOR, "b", "(Ljava/util/List;)V", BuildConfig.FLAVOR, "t", "onError", "(Ljava/lang/Throwable;)V", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public final class c implements InterfaceC8443a3.a<List<? extends C5557s>> {
        public c() {
        }

        @Override // p297n0.InterfaceC8443a3.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo1613a(@Nullable List<C5557s> rawCameraIdentifiers) {
            InterfaceC8515n0 interfaceC8515n0;
            List<String> listM30215k;
            if (C8570y0.this.isMonitoring.get() && (interfaceC8515n0 = C8570y0.this.cameraFactory) != null) {
                if (rawCameraIdentifiers != null) {
                    List<C5557s> list = rawCameraIdentifiers;
                    listM30215k = new ArrayList<>(C7222q.m30228u(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        listM30215k.add(((C5557s) it.next()).m25304c());
                    }
                } else {
                    listM30215k = C7220p.m30215k();
                }
                try {
                    interfaceC8515n0.mo35104e(listM30215k);
                    Set<String> setMo34999d = interfaceC8515n0.mo34999d();
                    Intrinsics.checkNotNullExpressionValue(setMo34999d, "getAvailableCameraIds(...)");
                    Set<String> set = setMo34999d;
                    ArrayList arrayList = new ArrayList(C7222q.m30228u(set, 10));
                    for (String str : set) {
                        C5557s.Companion companion = C5557s.INSTANCE;
                        Intrinsics.checkNotNull(str);
                        arrayList.add(C5557s.Companion.m25305d(companion, str, null, null, 6, null));
                    }
                    C8570y0.this.m35253t(arrayList);
                } catch (Exception e10) {
                    C5555r1.m25292d("CameraPresencePrvdr", "CameraFactory failed to update. Triggering refresh.", e10);
                    InterfaceC8443a3 interfaceC8443a3 = C8570y0.this.sourcePresenceObservable;
                    if (interfaceC8443a3 != null) {
                        interfaceC8443a3.mo32253b();
                    }
                }
            }
        }

        @Override // p297n0.InterfaceC8443a3.a
        public void onError(@NotNull Throwable t8) {
            Intrinsics.checkNotNullParameter(t8, "t");
            if (C8570y0.this.isMonitoring.get()) {
                C5555r1.m25292d("CameraPresencePrvdr", "Error from source camera presence observable. Triggering refresh.", t8);
                InterfaceC8443a3 interfaceC8443a3 = C8570y0.this.sourcePresenceObservable;
                if (interfaceC8443a3 != null) {
                    interfaceC8443a3.mo32253b();
                }
            }
        }
    }

    public C8570y0(@NotNull Executor backgroundExecutor) {
        Intrinsics.checkNotNullParameter(backgroundExecutor, "backgroundExecutor");
        this.backgroundExecutor = backgroundExecutor;
        this.observerLock = new Object();
        this.sourceObserver = new c();
        this.currentFilteredIds = C7220p.m30215k();
        this.isMonitoring = new AtomicBoolean(false);
        this.dependentInternalListeners = new CopyOnWriteArrayList<>();
        this.publicApiListeners = new CopyOnWriteArrayList<>();
        this.cameraStateObservers = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: m */
    public static final void m35240m(List list, InterfaceC0688e0 interfaceC0688e0, String str) {
        Object next;
        AbstractC0676a0<AbstractC5573w> abstractC0676a0Mo25310b;
        try {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.m30301c(((InterfaceC8520o0) next).mo6202e(), str));
            InterfaceC8520o0 interfaceC8520o0 = (InterfaceC8520o0) next;
            if (interfaceC8520o0 == null || (abstractC0676a0Mo25310b = interfaceC8520o0.mo25310b()) == null) {
                return;
            }
            abstractC0676a0Mo25310b.mo3600n(interfaceC0688e0);
        } catch (IllegalArgumentException unused) {
        }
    }

    /* JADX INFO: renamed from: p */
    public static final void m35241p(ListenerWrapper listenerWrapper, Set set) {
        listenerWrapper.m35258b();
        throw null;
    }

    /* JADX INFO: renamed from: r */
    public static final void m35242r(ListenerWrapper listenerWrapper, Set set) {
        listenerWrapper.m35258b();
        throw null;
    }

    /* JADX INFO: renamed from: v */
    public static final void m35243v(InterfaceC8525p0 interfaceC8525p0, InterfaceC0688e0 interfaceC0688e0) {
        interfaceC8525p0.mo6150k().mo25310b().mo3600n(interfaceC0688e0);
    }

    /* JADX INFO: renamed from: x */
    public static final void m35244x(C8570y0 c8570y0, String str, AbstractC5573w abstractC5573w) {
        if (!c8570y0.isMonitoring.get()) {
            C5555r1.m25289a("CameraPresencePrvdr", "Ignore camera state change handling since already stop monitoring");
            return;
        }
        if ((abstractC5573w != null ? abstractC5573w.mo25053c() : null) == null) {
            if ((abstractC5573w != null ? abstractC5573w.mo25054d() : null) != AbstractC5573w.b.CLOSED) {
                return;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Camera ");
        sb2.append(str);
        sb2.append(" state changed to ");
        sb2.append(abstractC5573w.mo25054d());
        sb2.append(" with error: ");
        AbstractC5573w.a aVarMo25053c = abstractC5573w.mo25053c();
        sb2.append(aVarMo25053c != null ? Integer.valueOf(aVarMo25053c.mo25056d()) : null);
        sb2.append(". Triggering refresh.");
        C5555r1.m25300l("CameraPresencePrvdr", sb2.toString());
        InterfaceC8443a3<List<C5557s>> interfaceC8443a3 = c8570y0.sourcePresenceObservable;
        if (interfaceC8443a3 != null) {
            interfaceC8443a3.mo32253b();
        }
    }

    /* JADX INFO: renamed from: y */
    public static final void m35245y(InterfaceC8520o0 interfaceC8520o0, InterfaceC0688e0 interfaceC0688e0) {
        interfaceC8520o0.mo25310b().m3596j(interfaceC0688e0);
    }

    /* JADX INFO: renamed from: A */
    public final void m35246A(@NotNull InterfaceC8515n0 cameraFactory, @NotNull C8459d1 cameraRepository) {
        Intrinsics.checkNotNullParameter(cameraFactory, "cameraFactory");
        Intrinsics.checkNotNullParameter(cameraRepository, "cameraRepository");
        if (this.isMonitoring.compareAndSet(false, true)) {
            C5555r1.m25293e("CameraPresencePrvdr", "Starting CameraPresenceProvider monitoring.");
            Set<String> setMo34999d = cameraFactory.mo34999d();
            Intrinsics.checkNotNullExpressionValue(setMo34999d, "getAvailableCameraIds(...)");
            Set<String> set = setMo34999d;
            ArrayList arrayList = new ArrayList(C7222q.m30228u(set, 10));
            for (String str : set) {
                C5557s.Companion companion = C5557s.INSTANCE;
                Intrinsics.checkNotNull(str);
                arrayList.add(C5557s.Companion.m25305d(companion, str, null, null, 6, null));
            }
            this.currentFilteredIds = arrayList;
            this.cameraFactory = cameraFactory;
            this.cameraRepository = cameraRepository;
            InterfaceC8443a3<List<C5557s>> interfaceC8443a3Mo34998c = cameraFactory.mo34998c();
            this.sourcePresenceObservable = interfaceC8443a3Mo34998c;
            if (interfaceC8443a3Mo34998c != null) {
                interfaceC8443a3Mo34998c.mo32254c(this.backgroundExecutor, this.sourceObserver);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m35247k(@NotNull InterfaceC8507l2 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.dependentInternalListeners.add(listener);
    }

    /* JADX INFO: renamed from: l */
    public final void m35248l() {
        synchronized (this.observerLock) {
            if (this.cameraStateObservers.isEmpty()) {
                return;
            }
            Map mapM30130w = C7211k0.m30130w(this.cameraStateObservers);
            this.cameraStateObservers.clear();
            Unit unit = Unit.f28062a;
            C8459d1 c8459d1 = this.cameraRepository;
            if (c8459d1 != null) {
                LinkedHashSet<InterfaceC8525p0> linkedHashSetM34754m = c8459d1.m34754m();
                Intrinsics.checkNotNullExpressionValue(linkedHashSetM34754m, "getCameras(...)");
                final ArrayList arrayList = new ArrayList(C7222q.m30228u(linkedHashSetM34754m, 10));
                Iterator<T> it = linkedHashSetM34754m.iterator();
                while (it.hasNext()) {
                    arrayList.add(((InterfaceC8525p0) it.next()).mo6150k());
                }
                C5555r1.m25289a("CameraPresencePrvdr", "Clearing all " + mapM30130w.size() + " state observers.");
                ArrayList arrayList2 = new ArrayList(mapM30130w.size());
                for (Map.Entry entry : mapM30130w.entrySet()) {
                    final String str = (String) entry.getKey();
                    final InterfaceC0688e0 interfaceC0688e0 = (InterfaceC0688e0) entry.getValue();
                    C10212c.m40918e().execute(new Runnable() { // from class: n0.x0
                        @Override // java.lang.Runnable
                        public final void run() {
                            C8570y0.m35240m(arrayList, interfaceC0688e0, str);
                        }
                    });
                    arrayList2.add(Unit.f28062a);
                }
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m35249n(String systemCameraId) {
        C8459d1 c8459d1 = this.cameraRepository;
        if (c8459d1 == null) {
            return;
        }
        try {
            InterfaceC8525p0 interfaceC8525p0M34753l = c8459d1.m34753l(systemCameraId);
            Intrinsics.checkNotNullExpressionValue(interfaceC8525p0M34753l, "getCamera(...)");
            InterfaceC8520o0 interfaceC8520o0Mo6150k = interfaceC8525p0M34753l.mo6150k();
            Intrinsics.checkNotNullExpressionValue(interfaceC8520o0Mo6150k, "getCameraInfoInternal(...)");
            m35255w(interfaceC8520o0Mo6150k);
        } catch (IllegalArgumentException unused) {
            C5555r1.m25300l("CameraPresencePrvdr", "CameraInternal not found for " + systemCameraId + ". Cannot setup state observer.");
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m35250o(final Set<C5557s> addedIds) {
        for (final ListenerWrapper listenerWrapper : this.publicApiListeners) {
            listenerWrapper.getExecutor().execute(new Runnable() { // from class: n0.u0
                @Override // java.lang.Runnable
                public final void run() {
                    C8570y0.m35241p(listenerWrapper, addedIds);
                }
            });
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m35251q(final Set<C5557s> removedIds) {
        for (final ListenerWrapper listenerWrapper : this.publicApiListeners) {
            listenerWrapper.getExecutor().execute(new Runnable() { // from class: n0.s0
                @Override // java.lang.Runnable
                public final void run() {
                    C8570y0.m35242r(listenerWrapper, removedIds);
                }
            });
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m35252s(Set<C5557s> addedCameras, Set<C5557s> removedCameras) {
        if (!addedCameras.isEmpty()) {
            C5555r1.m25293e("CameraPresencePrvdr", "Notifying " + addedCameras.size() + " cameras added.");
            m35250o(addedCameras);
        }
        if (removedCameras.isEmpty()) {
            return;
        }
        C5555r1.m25293e("CameraPresencePrvdr", "Notifying " + removedCameras.size() + " cameras removed.");
        m35251q(removedCameras);
    }

    /* JADX INFO: renamed from: t */
    public final void m35253t(List<C5557s> newFilteredIdentifiers) {
        List listM0 = CollectionsKt.m30014M0(this.currentFilteredIds);
        if (Intrinsics.m30301c(newFilteredIdentifiers, listM0)) {
            return;
        }
        List list = listM0;
        Set setQ0 = CollectionsKt.m30018Q0(list);
        List<C5557s> list2 = newFilteredIdentifiers;
        Set setQ1 = CollectionsKt.m30018Q0(list2);
        Set<C5557s> setM30235h = C7225r0.m30235h(setQ1, setQ0);
        Set<C5557s> setM30235h2 = C7225r0.m30235h(setQ0, setQ1);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(C7222q.m30228u(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C5557s) it.next()).m25304c());
        }
        try {
            Iterator<T> it2 = setM30235h2.iterator();
            while (it2.hasNext()) {
                m35254u(((C5557s) it2.next()).m25304c());
            }
            C8459d1 c8459d1 = this.cameraRepository;
            if (c8459d1 != null) {
                C5555r1.m25289a("CameraPresencePrvdr", "Updating CameraRepository...");
                c8459d1.mo20256f(arrayList2);
                arrayList.add(c8459d1);
                C5555r1.m25289a("CameraPresencePrvdr", "CameraRepository updated successfully.");
            }
            if (!this.dependentInternalListeners.isEmpty()) {
                C5555r1.m25289a("CameraPresencePrvdr", "Updating " + this.dependentInternalListeners.size() + " dependent listeners...");
                for (InterfaceC8507l2 interfaceC8507l2 : this.dependentInternalListeners) {
                    interfaceC8507l2.mo20256f(arrayList2);
                    Intrinsics.checkNotNull(interfaceC8507l2);
                    arrayList.add(interfaceC8507l2);
                }
            }
            this.currentFilteredIds = newFilteredIdentifiers;
            Iterator<T> it3 = setM30235h.iterator();
            while (it3.hasNext()) {
                m35249n(((C5557s) it3.next()).m25304c());
            }
            m35252s(setM30235h, setM30235h2);
        } catch (Exception e10) {
            C5555r1.m25292d("CameraPresencePrvdr", "A core module failed to update. Rolling back changes.", e10);
            ArrayList arrayList3 = new ArrayList(C7222q.m30228u(list, 10));
            Iterator it4 = list.iterator();
            while (it4.hasNext()) {
                arrayList3.add(((C5557s) it4.next()).m25304c());
            }
            for (InterfaceC8507l2 interfaceC8507l3 : C7230v.m30258O(arrayList)) {
                try {
                    interfaceC8507l3.mo20256f(arrayList3);
                } catch (Exception e11) {
                    C5555r1.m25292d("CameraPresencePrvdr", "Failed to rollback listener: " + interfaceC8507l3, e11);
                }
            }
            Iterator<T> it5 = setM30235h2.iterator();
            while (it5.hasNext()) {
                m35249n(((C5557s) it5.next()).m25304c());
            }
            Iterator<T> it6 = setM30235h.iterator();
            while (it6.hasNext()) {
                m35254u(((C5557s) it6.next()).m25304c());
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m35254u(String systemCameraId) {
        synchronized (this.observerLock) {
            final InterfaceC0688e0<AbstractC5573w> interfaceC0688e0Remove = this.cameraStateObservers.remove(systemCameraId);
            C8459d1 c8459d1 = this.cameraRepository;
            if (interfaceC0688e0Remove != null && c8459d1 != null) {
                try {
                    final InterfaceC8525p0 interfaceC8525p0M34753l = c8459d1.m34753l(systemCameraId);
                    Intrinsics.checkNotNullExpressionValue(interfaceC8525p0M34753l, "getCamera(...)");
                    C10212c.m40918e().execute(new Runnable() { // from class: n0.t0
                        @Override // java.lang.Runnable
                        public final void run() {
                            C8570y0.m35243v(interfaceC8525p0M34753l, interfaceC0688e0Remove);
                        }
                    });
                    C5555r1.m25289a("CameraPresencePrvdr", "Removed state observer for: " + systemCameraId);
                } catch (IllegalArgumentException unused) {
                }
            }
            Unit unit = Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m35255w(final InterfaceC8520o0 cameraInfoInternal) {
        final String strMo6202e = cameraInfoInternal.mo6202e();
        Intrinsics.checkNotNullExpressionValue(strMo6202e, "getCameraId(...)");
        if (this.isMonitoring.get()) {
            synchronized (this.observerLock) {
                if (this.cameraStateObservers.containsKey(strMo6202e)) {
                    return;
                }
                final InterfaceC0688e0<AbstractC5573w> interfaceC0688e0 = new InterfaceC0688e0() { // from class: n0.v0
                    @Override // androidx.p637lifecycle.InterfaceC0688e0
                    /* JADX INFO: renamed from: a */
                    public final void mo3623a(Object obj) {
                        C8570y0.m35244x(this.f32700a, strMo6202e, (AbstractC5573w) obj);
                    }
                };
                C10212c.m40918e().execute(new Runnable() { // from class: n0.w0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C8570y0.m35245y(cameraInfoInternal, interfaceC0688e0);
                    }
                });
                this.cameraStateObservers.put(strMo6202e, interfaceC0688e0);
                C5555r1.m25289a("CameraPresencePrvdr", "Registered state observer for camera: " + strMo6202e);
                Unit unit = Unit.f28062a;
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m35256z() {
        if (!this.isMonitoring.getAndSet(false)) {
            C5555r1.m25289a("CameraPresencePrvdr", "Shutdown called when not monitoring. Ignoring.");
            return;
        }
        C5555r1.m25293e("CameraPresencePrvdr", "Shutting down CameraPresenceProvider monitoring.");
        InterfaceC8443a3<List<C5557s>> interfaceC8443a3 = this.sourcePresenceObservable;
        if (interfaceC8443a3 != null) {
            interfaceC8443a3.mo32255d(this.sourceObserver);
        }
        m35248l();
        this.dependentInternalListeners.clear();
        this.publicApiListeners.clear();
        this.currentFilteredIds = C7220p.m30215k();
        this.cameraFactory = null;
        this.cameraRepository = null;
    }
}
