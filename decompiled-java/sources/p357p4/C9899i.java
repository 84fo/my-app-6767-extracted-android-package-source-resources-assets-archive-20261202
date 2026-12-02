package p357p4;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3924j;
import p087dv.C3941r0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3937p0;
import p638kotlin.Metadata;
import p638kotlin.collections.C7206i;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p4.i */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\b\u0010\tJ+\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\u00042\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006¢\u0006\u0004\b\u0010\u0010\tJ%\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u0019J'\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\b\b\u0002\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002¢\u0006\u0004\b%\u0010&R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010)R\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020(0+8\u0006¢\u0006\f\n\u0004\b\u0013\u0010,\u001a\u0004\b-\u0010.R\u001a\u00101\u001a\b\u0012\u0004\u0012\u0002000'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010)R\u001d\u00103\u001a\b\u0012\u0004\u0012\u0002000+8\u0006¢\u0006\f\n\u0004\b\u001d\u0010,\u001a\u0004\b2\u0010.R\u001e\u00106\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00105R\u001e\u00107\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00105R\u001c\u00109\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u00108R\u001c\u0010<\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\u0010\u0010:\u0012\u0004\b;\u0010\u0003R\u0018\u0010>\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010=R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00110?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010@R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00110?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010@R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00110?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010@R\u0016\u0010H\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010J\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010GR\u0016\u0010L\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010G¨\u0006M"}, m29992d2 = {"Lp4/i;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "g", "Lp4/e;", "handler", "l", "(Lp4/e;)V", "Lp4/c;", "dispatcher", BuildConfig.FLAVOR, "priority", "a", "(Lp4/c;Lp4/e;I)V", "h", "Lp4/h;", "input", "b", "(Lp4/c;Lp4/h;I)V", "direction", "Lp4/b;", "event", "f", "(Lp4/h;ILp4/b;)V", "e", "Lp4/l;", "onBackCompletedFallback", "d", "(Lp4/h;ILp4/l;)V", "c", "(Lp4/h;I)V", "j", "(I)Lp4/e;", BuildConfig.FLAVOR, "Lp4/g;", "i", "()Ljava/util/List;", "Ldv/c0;", "Lp4/j;", "Ldv/c0;", "_transitionState", "Ldv/p0;", "Ldv/p0;", "getTransitionState", "()Ldv/p0;", "transitionState", "Lp4/f;", "_history", "getHistory", "history", "Lkotlin/collections/i;", "Lkotlin/collections/i;", "overlayHandlers", "defaultHandlers", "Lp4/e;", "inProgressHandler", "I", "getInProgressDirection$annotations", "inProgressDirection", "Lp4/h;", "inProgressInput", BuildConfig.FLAVOR, "Ljava/util/Set;", "unspecifiedInputs", "k", "defaultInputs", "overlayInputs", BuildConfig.FLAVOR, "m", "Z", "hasEnabledDefaultHandlers", "n", "hasEnabledOverlayHandlers", "o", "hasEnabledAnyHandlers", "navigationevent"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C9899i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3911c0<AbstractC9900j> _transitionState;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3937p0<AbstractC9900j> transitionState;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3911c0<NavigationEventHistory> _history;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3937p0<NavigationEventHistory> history;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C7206i<AbstractC9895e<?>> overlayHandlers;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C7206i<AbstractC9895e<?>> defaultHandlers;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public AbstractC9895e<?> inProgressHandler;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public int inProgressDirection;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public AbstractC9898h inProgressInput;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Set<AbstractC9898h> unspecifiedInputs;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Set<AbstractC9898h> defaultInputs;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Set<AbstractC9898h> overlayInputs;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public boolean hasEnabledDefaultHandlers;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean hasEnabledOverlayHandlers;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public boolean hasEnabledAnyHandlers;

    public C9899i() {
        InterfaceC3911c0<AbstractC9900j> interfaceC3911c0M20075a = C3941r0.m20075a(AbstractC9900j.b.f37220b);
        this._transitionState = interfaceC3911c0M20075a;
        this.transitionState = C3924j.m20000a(interfaceC3911c0M20075a);
        InterfaceC3911c0<NavigationEventHistory> interfaceC3911c0M20075a2 = C3941r0.m20075a(new NavigationEventHistory());
        this._history = interfaceC3911c0M20075a2;
        this.history = C3924j.m20000a(interfaceC3911c0M20075a2);
        this.overlayHandlers = new C7206i<>();
        this.defaultHandlers = new C7206i<>();
        this.unspecifiedInputs = new LinkedHashSet();
        this.defaultInputs = new LinkedHashSet();
        this.overlayInputs = new LinkedHashSet();
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ AbstractC9895e m39520k(C9899i c9899i, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return c9899i.m39530j(i10);
    }

    /* JADX INFO: renamed from: a */
    public final void m39521a(@NotNull C9893c dispatcher, @NotNull AbstractC9895e<?> handler, int priority) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (handler.getDispatcher() != null) {
            throw new IllegalArgumentException(("Handler '" + handler + "' is already registered with a dispatcher").toString());
        }
        if (priority == 0) {
            this.overlayHandlers.addFirst(handler);
        } else {
            if (priority != 1) {
                throw new IllegalArgumentException("Unsupported priority value: " + priority);
            }
            this.defaultHandlers.addFirst(handler);
        }
        handler.m39508y(dispatcher);
        m39527g();
    }

    /* JADX INFO: renamed from: b */
    public final void m39522b(@NotNull C9893c dispatcher, @NotNull AbstractC9898h input, int priority) {
        Set<AbstractC9898h> set;
        boolean z10;
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(input, "input");
        if (input.getDispatcher() != null) {
            throw new IllegalArgumentException(("Input '" + input + "' is already added to dispatcher " + input.getDispatcher() + '.').toString());
        }
        if (priority != 0) {
            set = priority != 1 ? this.unspecifiedInputs : this.defaultInputs;
        } else {
            set = this.overlayInputs;
        }
        set.add(input);
        input.m39519l(dispatcher);
        input.m39513e(dispatcher);
        input.m39515g(this.history.getValue());
        if (priority != 0) {
            z10 = priority != 1 ? this.hasEnabledAnyHandlers : this.hasEnabledDefaultHandlers;
        } else {
            z10 = this.hasEnabledOverlayHandlers;
        }
        input.m39514f(z10);
    }

    /* JADX INFO: renamed from: c */
    public final void m39523c(@NotNull AbstractC9898h input, int direction) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (Intrinsics.m30301c(input, this.inProgressInput) && direction == this.inProgressDirection) {
            AbstractC9895e<?> abstractC9895eM39530j = this.inProgressHandler;
            if (abstractC9895eM39530j == null) {
                abstractC9895eM39530j = m39530j(direction);
            }
            this.inProgressHandler = null;
            this.inProgressDirection = 0;
            this.inProgressInput = null;
            if (direction != -1) {
                if (direction == 1 && abstractC9895eM39530j != null) {
                    abstractC9895eM39530j.m39492e();
                }
            } else if (abstractC9895eM39530j != null) {
                abstractC9895eM39530j.m39488a();
            }
            this._transitionState.setValue(AbstractC9900j.b.f37220b);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m39524d(@NotNull AbstractC9898h input, int direction, @Nullable InterfaceC9902l onBackCompletedFallback) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (Intrinsics.m30301c(input, this.inProgressInput) && direction == this.inProgressDirection) {
            AbstractC9895e<?> abstractC9895eM39530j = this.inProgressHandler;
            if (abstractC9895eM39530j == null) {
                abstractC9895eM39530j = m39530j(direction);
            }
            this.inProgressHandler = null;
            this.inProgressDirection = 0;
            this.inProgressInput = null;
            if (direction != -1) {
                if (direction == 1 && abstractC9895eM39530j != null) {
                    abstractC9895eM39530j.m39493f();
                }
            } else if (abstractC9895eM39530j != null) {
                abstractC9895eM39530j.m39489b();
            } else if (onBackCompletedFallback != null) {
                onBackCompletedFallback.mo20148a();
            }
            this._transitionState.setValue(AbstractC9900j.b.f37220b);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m39525e(@NotNull AbstractC9898h input, int direction, @NotNull NavigationEvent event) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.m30301c(input, this.inProgressInput) && direction == this.inProgressDirection) {
            AbstractC9895e<?> abstractC9895eM39530j = this.inProgressHandler;
            if (abstractC9895eM39530j == null) {
                abstractC9895eM39530j = m39530j(direction);
            }
            if (direction != -1) {
                if (direction == 1 && abstractC9895eM39530j != null) {
                    abstractC9895eM39530j.m39494g(event);
                }
            } else if (abstractC9895eM39530j != null) {
                abstractC9895eM39530j.m39490c(event);
            }
            this._transitionState.setValue(new AbstractC9900j.InProgress(event, direction));
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m39526f(@NotNull AbstractC9898h input, int direction, @Nullable NavigationEvent event) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (this.inProgressDirection != 0) {
            return;
        }
        AbstractC9895e<?> abstractC9895eM39530j = m39530j(direction);
        this.inProgressHandler = abstractC9895eM39530j;
        this.inProgressDirection = direction;
        this.inProgressInput = input;
        if (event != null) {
            if (direction != -1) {
                if (direction == 1 && abstractC9895eM39530j != null) {
                    abstractC9895eM39530j.m39495h(event);
                }
            } else if (abstractC9895eM39530j != null) {
                abstractC9895eM39530j.m39491d(event);
            }
            this._transitionState.setValue(new AbstractC9900j.InProgress(event, direction));
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m39527g() {
        boolean z10;
        boolean z11;
        C7206i<AbstractC9895e<?>> c7206i = this.overlayHandlers;
        if (c7206i == null || !c7206i.isEmpty()) {
            Iterator<AbstractC9895e<?>> it = c7206i.iterator();
            while (true) {
                if (it.hasNext()) {
                    AbstractC9895e<?> next = it.next();
                    if (next.m39500m() || next.m39501n()) {
                        z10 = true;
                    }
                } else {
                    z10 = false;
                }
            }
        } else {
            z10 = false;
        }
        C7206i<AbstractC9895e<?>> c7206i2 = this.defaultHandlers;
        if (c7206i2 == null || !c7206i2.isEmpty()) {
            Iterator<AbstractC9895e<?>> it2 = c7206i2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    AbstractC9895e<?> next2 = it2.next();
                    if (next2.m39500m() || next2.m39501n()) {
                        z11 = true;
                    }
                } else {
                    z11 = false;
                }
            }
        } else {
            z11 = false;
        }
        boolean z12 = z10 || z11;
        boolean z13 = this.hasEnabledOverlayHandlers != z10;
        boolean z14 = this.hasEnabledDefaultHandlers != z11;
        boolean z15 = this.hasEnabledAnyHandlers != z12;
        if (z13) {
            Iterator<AbstractC9898h> it3 = this.overlayInputs.iterator();
            while (it3.hasNext()) {
                it3.next().m39514f(z10);
            }
        }
        if (z14) {
            Iterator<AbstractC9898h> it4 = this.defaultInputs.iterator();
            while (it4.hasNext()) {
                it4.next().m39514f(z11);
            }
        }
        if (z15) {
            Iterator<AbstractC9898h> it5 = this.unspecifiedInputs.iterator();
            while (it5.hasNext()) {
                it5.next().m39514f(z12);
            }
        }
        this.hasEnabledOverlayHandlers = z10;
        this.hasEnabledDefaultHandlers = z11;
        this.hasEnabledAnyHandlers = z12;
        AbstractC9895e<?> abstractC9895eM39520k = this.inProgressHandler;
        if (abstractC9895eM39520k == null) {
            abstractC9895eM39520k = m39520k(this, 0, 1, null);
        }
        m39531l(abstractC9895eM39520k);
    }

    /* JADX INFO: renamed from: h */
    public final void m39528h(@NotNull AbstractC9895e<?> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (Intrinsics.m30301c(handler, this.inProgressHandler)) {
            int i10 = this.inProgressDirection;
            if (i10 == -1) {
                handler.m39488a();
            } else if (i10 == 1) {
                handler.m39492e();
            }
            this.inProgressHandler = null;
            this.inProgressDirection = 0;
            this.inProgressInput = null;
        }
        this.overlayHandlers.remove(handler);
        this.defaultHandlers.remove(handler);
        handler.m39508y(null);
        m39527g();
    }

    /* JADX INFO: renamed from: i */
    public final List<AbstractC9897g> m39529i() {
        ArrayList arrayList = new ArrayList();
        for (AbstractC9895e<?> abstractC9895e : this.overlayHandlers) {
            if (abstractC9895e.m39500m() && !abstractC9895e.m39496i().isEmpty()) {
                arrayList.addAll(abstractC9895e.m39496i());
            }
        }
        for (AbstractC9895e<?> abstractC9895e2 : this.defaultHandlers) {
            if (abstractC9895e2.m39500m() && !abstractC9895e2.m39496i().isEmpty()) {
                arrayList.addAll(abstractC9895e2.m39496i());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public final AbstractC9895e<?> m39530j(int direction) {
        AbstractC9895e<?> next;
        AbstractC9895e<?> next2;
        AbstractC9895e<?> abstractC9895e;
        AbstractC9895e<?> next3;
        AbstractC9895e<?> abstractC9895e2 = null;
        if (direction == -1) {
            Iterator<AbstractC9895e<?>> it = this.overlayHandlers.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!next.m39500m());
            AbstractC9895e<?> abstractC9895e3 = next;
            if (abstractC9895e3 != null) {
                return abstractC9895e3;
            }
            for (AbstractC9895e<?> abstractC9895e4 : this.defaultHandlers) {
                if (abstractC9895e4.m39500m()) {
                    abstractC9895e2 = abstractC9895e4;
                    break;
                }
            }
            return abstractC9895e2;
        }
        if (direction == 0) {
            Iterator<AbstractC9895e<?>> it2 = this.overlayHandlers.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                abstractC9895e = next2;
                if (abstractC9895e.m39500m()) {
                    break;
                }
            } while (!abstractC9895e.m39501n());
            AbstractC9895e<?> abstractC9895e5 = next2;
            if (abstractC9895e5 != null) {
                return abstractC9895e5;
            }
            for (AbstractC9895e<?> abstractC9895e6 : this.defaultHandlers) {
                AbstractC9895e<?> abstractC9895e7 = abstractC9895e6;
                if (abstractC9895e7.m39500m() || abstractC9895e7.m39501n()) {
                    abstractC9895e2 = abstractC9895e6;
                    break;
                }
            }
            return abstractC9895e2;
        }
        if (direction != 1) {
            throw new IllegalStateException(("Unsupported direction: '" + direction + "'.").toString());
        }
        Iterator<AbstractC9895e<?>> it3 = this.overlayHandlers.iterator();
        do {
            if (!it3.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it3.next();
        } while (!next3.m39501n());
        AbstractC9895e<?> abstractC9895e8 = next3;
        if (abstractC9895e8 != null) {
            return abstractC9895e8;
        }
        for (AbstractC9895e<?> abstractC9895e9 : this.defaultHandlers) {
            if (abstractC9895e9.m39501n()) {
                abstractC9895e2 = abstractC9895e9;
                break;
            }
        }
        return abstractC9895e2;
    }

    /* JADX INFO: renamed from: l */
    public final void m39531l(@Nullable AbstractC9895e<?> handler) {
        NavigationEventHistory navigationEventHistory;
        AbstractC9895e<?> abstractC9895eM39520k = this.inProgressHandler;
        if (abstractC9895eM39520k == null) {
            abstractC9895eM39520k = m39520k(this, 0, 1, null);
        }
        if (Intrinsics.m30301c(abstractC9895eM39520k, handler)) {
            if (abstractC9895eM39520k == null) {
                navigationEventHistory = new NavigationEventHistory();
            } else {
                navigationEventHistory = new NavigationEventHistory(abstractC9895eM39520k.m39497j(), m39529i(), abstractC9895eM39520k.m39499l());
            }
            if (Intrinsics.m30301c(this._history.getValue(), navigationEventHistory)) {
                return;
            }
            this._history.setValue(navigationEventHistory);
            Iterator<AbstractC9898h> it = this.overlayInputs.iterator();
            while (it.hasNext()) {
                it.next().m39515g(navigationEventHistory);
            }
            Iterator<AbstractC9898h> it2 = this.defaultInputs.iterator();
            while (it2.hasNext()) {
                it2.next().m39515g(navigationEventHistory);
            }
            Iterator<AbstractC9898h> it3 = this.unspecifiedInputs.iterator();
            while (it3.hasNext()) {
                it3.next().m39515g(navigationEventHistory);
            }
        }
    }
}
