package androidx.p637lifecycle;

import com.github.luben.zstd.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3941r0;
import p087dv.InterfaceC3911c0;
import p432s.C10851a;
import p432s.C10852b;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.u */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 ?2\u00020\u0001:\u0002%\u0010B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u0016J\u0017\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\bJ\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001f\u0010\bJ\u000f\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010\u001aJ\u0017\u0010#\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\"\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020(0'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\u001b\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010,R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010.R\u0016\u00101\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u00100R\u0016\u00103\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010&R\u0016\u00104\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010&R&\u00108\u001a\u0012\u0012\u0004\u0012\u00020\u001305j\b\u0012\u0004\u0012\u00020\u0013`68\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u00107R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u0013098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010:R$\u0010>\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00138V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b%\u0010<\"\u0004\b=\u0010\u0016R\u0014\u0010A\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@¨\u0006B"}, m29992d2 = {"Landroidx/lifecycle/u;", "Landroidx/lifecycle/l;", "Landroidx/lifecycle/s;", "provider", BuildConfig.FLAVOR, "enforceMainThread", "<init>", "(Landroidx/lifecycle/s;Z)V", "(Landroidx/lifecycle/s;)V", "Landroidx/lifecycle/l$a;", "event", BuildConfig.FLAVOR, "j", "(Landroidx/lifecycle/l$a;)V", "Landroidx/lifecycle/r;", "observer", "a", "(Landroidx/lifecycle/r;)V", "d", "Landroidx/lifecycle/l$b;", "next", "l", "(Landroidx/lifecycle/l$b;)V", "f", "(Landroidx/lifecycle/r;)Landroidx/lifecycle/l$b;", "m", "()V", "state", "n", "lifecycleOwner", "i", "e", "p", BuildConfig.FLAVOR, "methodName", "h", "(Ljava/lang/String;)V", "b", "Z", "Ls/a;", "Landroidx/lifecycle/u$b;", "c", "Ls/a;", "observerMap", "Landroidx/lifecycle/l$b;", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", BuildConfig.FLAVOR, "I", "addingObserverCounter", "g", "handlingEvent", "newEventOccurred", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "parentStates", "Ldv/c0;", "Ldv/c0;", "_currentStateFlow", "()Landroidx/lifecycle/l$b;", "o", "currentState", "k", "()Z", "isSynced", "lifecycle-runtime"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public class C0720u extends AbstractC0702l {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean enforceMainThread;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public C10851a<InterfaceC0714r, b> observerMap;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public AbstractC0702l.b state;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final WeakReference<InterfaceC0716s> lifecycleOwner;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int addingObserverCounter;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean handlingEvent;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean newEventOccurred;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public ArrayList<AbstractC0702l.b> parentStates;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3911c0<AbstractC0702l.b> _currentStateFlow;

    /* JADX INFO: renamed from: androidx.lifecycle.u$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Landroidx/lifecycle/u$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroidx/lifecycle/s;", "owner", "Landroidx/lifecycle/u;", "a", "(Landroidx/lifecycle/s;)Landroidx/lifecycle/u;", "Landroidx/lifecycle/l$b;", "state1", "state2", "b", "(Landroidx/lifecycle/l$b;Landroidx/lifecycle/l$b;)Landroidx/lifecycle/l$b;", "lifecycle-runtime"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C0720u m3736a(@NotNull InterfaceC0716s owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            return new C0720u(owner, false, null);
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final AbstractC0702l.b m3737b(@NotNull AbstractC0702l.b state1, @Nullable AbstractC0702l.b state2) {
            Intrinsics.checkNotNullParameter(state1, "state1");
            return (state2 == null || state2.compareTo(state1) >= 0) ? state1 : state2;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.u$b */
    @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0014\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m29992d2 = {"Landroidx/lifecycle/u$b;", BuildConfig.FLAVOR, "Landroidx/lifecycle/r;", "observer", "Landroidx/lifecycle/l$b;", "initialState", "<init>", "(Landroidx/lifecycle/r;Landroidx/lifecycle/l$b;)V", "Landroidx/lifecycle/s;", "owner", "Landroidx/lifecycle/l$a;", "event", BuildConfig.FLAVOR, "a", "(Landroidx/lifecycle/s;Landroidx/lifecycle/l$a;)V", "Landroidx/lifecycle/l$b;", "b", "()Landroidx/lifecycle/l$b;", "setState", "(Landroidx/lifecycle/l$b;)V", "state", "Landroidx/lifecycle/p;", "Landroidx/lifecycle/p;", "getLifecycleObserver", "()Landroidx/lifecycle/p;", "setLifecycleObserver", "(Landroidx/lifecycle/p;)V", "lifecycleObserver", "lifecycle-runtime"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public AbstractC0702l.b state;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public InterfaceC0710p lifecycleObserver;

        public b(@Nullable InterfaceC0714r interfaceC0714r, @NotNull AbstractC0702l.b initialState) {
            Intrinsics.checkNotNullParameter(initialState, "initialState");
            Intrinsics.checkNotNull(interfaceC0714r);
            this.lifecycleObserver = C0730z.m3758f(interfaceC0714r);
            this.state = initialState;
        }

        /* JADX INFO: renamed from: a */
        public final void m3738a(@Nullable InterfaceC0716s owner, @NotNull AbstractC0702l.a event) {
            Intrinsics.checkNotNullParameter(event, "event");
            AbstractC0702l.b bVarM3683b = event.m3683b();
            this.state = C0720u.INSTANCE.m3737b(this.state, bVarM3683b);
            InterfaceC0710p interfaceC0710p = this.lifecycleObserver;
            Intrinsics.checkNotNull(owner);
            interfaceC0710p.mo3605g(owner, event);
            this.state = bVarM3683b;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final AbstractC0702l.b getState() {
            return this.state;
        }
    }

    public /* synthetic */ C0720u(InterfaceC0716s interfaceC0716s, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC0716s, z10);
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public static final C0720u m3724g(@NotNull InterfaceC0716s interfaceC0716s) {
        return INSTANCE.m3736a(interfaceC0716s);
    }

    @Override // androidx.p637lifecycle.AbstractC0702l
    /* JADX INFO: renamed from: a */
    public void mo3678a(@NotNull InterfaceC0714r observer) {
        InterfaceC0716s interfaceC0716s;
        Intrinsics.checkNotNullParameter(observer, "observer");
        m3727h("addObserver");
        AbstractC0702l.b bVar = this.state;
        AbstractC0702l.b bVar2 = AbstractC0702l.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = AbstractC0702l.b.INITIALIZED;
        }
        b bVar3 = new b(observer, bVar2);
        if (this.observerMap.mo42755f(observer, bVar3) == null && (interfaceC0716s = this.lifecycleOwner.get()) != null) {
            boolean z10 = this.addingObserverCounter != 0 || this.handlingEvent;
            AbstractC0702l.b bVarM3726f = m3726f(observer);
            this.addingObserverCounter++;
            while (bVar3.getState().compareTo(bVarM3726f) < 0 && this.observerMap.contains(observer)) {
                m3733n(bVar3.getState());
                AbstractC0702l.a aVarM3685b = AbstractC0702l.a.INSTANCE.m3685b(bVar3.getState());
                if (aVarM3685b == null) {
                    throw new IllegalStateException("no event up from " + bVar3.getState());
                }
                bVar3.m3738a(interfaceC0716s, aVarM3685b);
                m3732m();
                bVarM3726f = m3726f(observer);
            }
            if (!z10) {
                m3735p();
            }
            this.addingObserverCounter--;
        }
    }

    @Override // androidx.p637lifecycle.AbstractC0702l
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public AbstractC0702l.b getState() {
        return this.state;
    }

    @Override // androidx.p637lifecycle.AbstractC0702l
    /* JADX INFO: renamed from: d */
    public void mo3681d(@NotNull InterfaceC0714r observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        m3727h("removeObserver");
        this.observerMap.mo42756g(observer);
    }

    /* JADX INFO: renamed from: e */
    public final void m3725e(InterfaceC0716s lifecycleOwner) {
        Iterator<Map.Entry<InterfaceC0714r, b>> itDescendingIterator = this.observerMap.descendingIterator();
        Intrinsics.checkNotNullExpressionValue(itDescendingIterator, "descendingIterator(...)");
        while (itDescendingIterator.hasNext() && !this.newEventOccurred) {
            Map.Entry<InterfaceC0714r, b> next = itDescendingIterator.next();
            Intrinsics.checkNotNull(next);
            InterfaceC0714r key = next.getKey();
            b value = next.getValue();
            while (value.getState().compareTo(this.state) > 0 && !this.newEventOccurred && this.observerMap.contains(key)) {
                AbstractC0702l.a aVarM3684a = AbstractC0702l.a.INSTANCE.m3684a(value.getState());
                if (aVarM3684a == null) {
                    throw new IllegalStateException("no event down from " + value.getState());
                }
                m3733n(aVarM3684a.m3683b());
                value.m3738a(lifecycleOwner, aVarM3684a);
                m3732m();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC0702l.b m3726f(InterfaceC0714r observer) {
        b value;
        Map.Entry<InterfaceC0714r, b> entryM42757h = this.observerMap.m42757h(observer);
        AbstractC0702l.b bVar = null;
        AbstractC0702l.b state = (entryM42757h == null || (value = entryM42757h.getValue()) == null) ? null : value.getState();
        if (!this.parentStates.isEmpty()) {
            ArrayList<AbstractC0702l.b> arrayList = this.parentStates;
            bVar = arrayList.get(arrayList.size() - 1);
        }
        Companion companion = INSTANCE;
        return companion.m3737b(companion.m3737b(this.state, state), bVar);
    }

    /* JADX INFO: renamed from: h */
    public final void m3727h(String methodName) {
        if (!this.enforceMainThread || C0726x.m3751a()) {
            return;
        }
        throw new IllegalStateException(("Method " + methodName + " must be called on the main thread").toString());
    }

    /* JADX INFO: renamed from: i */
    public final void m3728i(InterfaceC0716s lifecycleOwner) {
        C10852b<InterfaceC0714r, b>.d dVarM42759c = this.observerMap.m42759c();
        Intrinsics.checkNotNullExpressionValue(dVarM42759c, "iteratorWithAdditions(...)");
        while (dVarM42759c.hasNext() && !this.newEventOccurred) {
            Map.Entry next = dVarM42759c.next();
            InterfaceC0714r interfaceC0714r = (InterfaceC0714r) next.getKey();
            b bVar = (b) next.getValue();
            while (bVar.getState().compareTo(this.state) < 0 && !this.newEventOccurred && this.observerMap.contains(interfaceC0714r)) {
                m3733n(bVar.getState());
                AbstractC0702l.a aVarM3685b = AbstractC0702l.a.INSTANCE.m3685b(bVar.getState());
                if (aVarM3685b == null) {
                    throw new IllegalStateException("no event up from " + bVar.getState());
                }
                bVar.m3738a(lifecycleOwner, aVarM3685b);
                m3732m();
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void m3729j(@NotNull AbstractC0702l.a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        m3727h("handleLifecycleEvent");
        m3731l(event.m3683b());
    }

    /* JADX INFO: renamed from: k */
    public final boolean m3730k() {
        if (this.observerMap.size() == 0) {
            return true;
        }
        Map.Entry<InterfaceC0714r, b> entryM42758a = this.observerMap.m42758a();
        Intrinsics.checkNotNull(entryM42758a);
        AbstractC0702l.b state = entryM42758a.getValue().getState();
        Map.Entry<InterfaceC0714r, b> entryM42760d = this.observerMap.m42760d();
        Intrinsics.checkNotNull(entryM42760d);
        AbstractC0702l.b state2 = entryM42760d.getValue().getState();
        return state == state2 && this.state == state2;
    }

    /* JADX INFO: renamed from: l */
    public final void m3731l(AbstractC0702l.b next) {
        if (this.state == next) {
            return;
        }
        C0722v.m3744a(this.lifecycleOwner.get(), this.state, next);
        this.state = next;
        if (this.handlingEvent || this.addingObserverCounter != 0) {
            this.newEventOccurred = true;
            return;
        }
        this.handlingEvent = true;
        m3735p();
        this.handlingEvent = false;
        if (this.state == AbstractC0702l.b.DESTROYED) {
            this.observerMap = new C10851a<>();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m3732m() {
        ArrayList<AbstractC0702l.b> arrayList = this.parentStates;
        arrayList.remove(arrayList.size() - 1);
    }

    /* JADX INFO: renamed from: n */
    public final void m3733n(AbstractC0702l.b state) {
        this.parentStates.add(state);
    }

    /* JADX INFO: renamed from: o */
    public void m3734o(@NotNull AbstractC0702l.b state) {
        Intrinsics.checkNotNullParameter(state, "state");
        m3727h("setCurrentState");
        m3731l(state);
    }

    /* JADX INFO: renamed from: p */
    public final void m3735p() {
        InterfaceC0716s interfaceC0716s = this.lifecycleOwner.get();
        if (interfaceC0716s == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (!m3730k()) {
            this.newEventOccurred = false;
            AbstractC0702l.b bVar = this.state;
            Map.Entry<InterfaceC0714r, b> entryM42758a = this.observerMap.m42758a();
            Intrinsics.checkNotNull(entryM42758a);
            if (bVar.compareTo(entryM42758a.getValue().getState()) < 0) {
                m3725e(interfaceC0716s);
            }
            Map.Entry<InterfaceC0714r, b> entryM42760d = this.observerMap.m42760d();
            if (!this.newEventOccurred && entryM42760d != null && this.state.compareTo(entryM42760d.getValue().getState()) > 0) {
                m3728i(interfaceC0716s);
            }
        }
        this.newEventOccurred = false;
        this._currentStateFlow.setValue(getState());
    }

    public C0720u(InterfaceC0716s interfaceC0716s, boolean z10) {
        this.enforceMainThread = z10;
        this.observerMap = new C10851a<>();
        AbstractC0702l.b bVar = AbstractC0702l.b.INITIALIZED;
        this.state = bVar;
        this.parentStates = new ArrayList<>();
        this.lifecycleOwner = new WeakReference<>(interfaceC0716s);
        this._currentStateFlow = C3941r0.m20075a(bVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0720u(@NotNull InterfaceC0716s provider) {
        this(provider, true);
        Intrinsics.checkNotNullParameter(provider, "provider");
    }
}
