package p357p4;

import com.github.luben.zstd.BuildConfig;
import java.util.LinkedHashSet;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p4.c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\rB\u001d\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0007J%\u0010\r\u001a\u00020\f2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\f2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001c\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\nH\u0000¢\u0006\u0004\b\u001d\u0010\u0016J\u001f\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\nH\u0000¢\u0006\u0004\b\u001e\u0010\u0016J\u000f\u0010\u001f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010!R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001c\u0010(\u001a\u00020$8B@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\u0013\u0010%\u001a\u0004\b&\u0010'R*\u0010-\u001a\u00020$2\u0006\u0010)\u001a\u00020$8F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010%\u001a\u0004\b*\u0010'\"\u0004\b+\u0010,R\u001a\u00102\u001a\u00020.8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010/\u001a\u0004\b0\u00101R \u00107\u001a\b\u0012\u0004\u0012\u00020\u0000038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u00104\u001a\u0004\b5\u00106R\u001e\u00108\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00104R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\u0011038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00104¨\u0006:"}, m29992d2 = {"Lp4/c;", BuildConfig.FLAVOR, "parent", "Lp4/l;", "onBackCompletedFallback", "<init>", "(Lp4/c;Lp4/l;)V", "(Lp4/l;)V", "Lp4/e;", "handler", BuildConfig.FLAVOR, "priority", BuildConfig.FLAVOR, "a", "(Lp4/e;I)V", "m", "(Lp4/e;)V", "Lp4/h;", "input", "c", "(Lp4/h;)V", "d", "(Lp4/h;I)V", "direction", "Lp4/b;", "event", "i", "(Lp4/h;ILp4/b;)V", "h", "g", "f", "e", "()V", "Lp4/c;", "b", "Lp4/l;", BuildConfig.FLAVOR, "Z", "k", "()Z", "isDisposed", "value", "l", "setEnabled", "(Z)V", "isEnabled", "Lp4/i;", "Lp4/i;", "j", "()Lp4/i;", "sharedProcessor", BuildConfig.FLAVOR, "Ljava/util/Set;", "getChildDispatchers$navigationevent", "()Ljava/util/Set;", "childDispatchers", "handlers", "inputs", "navigationevent"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C9893c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public C9893c parent;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final InterfaceC9902l onBackCompletedFallback;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean isDisposed;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean isEnabled;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C9899i sharedProcessor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Set<C9893c> childDispatchers;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Set<AbstractC9895e<?>> handlers;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Set<AbstractC9898h> inputs;

    public C9893c(C9893c c9893c, InterfaceC9902l interfaceC9902l) {
        C9899i c9899i;
        this.parent = c9893c;
        this.onBackCompletedFallback = interfaceC9902l;
        this.isEnabled = true;
        this.sharedProcessor = (c9893c == null || (c9899i = c9893c.sharedProcessor) == null) ? new C9899i() : c9899i;
        this.childDispatchers = new LinkedHashSet();
        this.handlers = new LinkedHashSet();
        this.inputs = new LinkedHashSet();
        C9893c c9893c2 = this.parent;
        if (c9893c2 != null) {
            c9893c2.childDispatchers.add(this);
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m39475b(C9893c c9893c, AbstractC9895e abstractC9895e, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 1;
        }
        c9893c.m39476a(abstractC9895e, i10);
    }

    /* JADX INFO: renamed from: a */
    public final void m39476a(@NotNull AbstractC9895e<?> handler, int priority) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        m39479e();
        if (this.handlers.add(handler)) {
            this.sharedProcessor.m39521a(this, handler, priority);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m39477c(@NotNull AbstractC9898h input) {
        Intrinsics.checkNotNullParameter(input, "input");
        m39479e();
        if (this.inputs.add(input)) {
            this.sharedProcessor.m39522b(this, input, -1);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m39478d(@NotNull AbstractC9898h input, int priority) {
        Intrinsics.checkNotNullParameter(input, "input");
        m39479e();
        if (priority == 1 || priority == 0) {
            if (this.inputs.add(input)) {
                this.sharedProcessor.m39522b(this, input, priority);
            }
        } else {
            throw new IllegalArgumentException(("Unsupported priority value: " + priority).toString());
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m39479e() {
        if (m39485k()) {
            throw new IllegalStateException("This NavigationEventDispatcher has already been disposed and cannot be used.");
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m39480f(@NotNull AbstractC9898h input, int direction) {
        Intrinsics.checkNotNullParameter(input, "input");
        m39479e();
        if (m39486l()) {
            this.sharedProcessor.m39523c(input, direction);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m39481g(@NotNull AbstractC9898h input, int direction) {
        Intrinsics.checkNotNullParameter(input, "input");
        m39479e();
        if (m39486l()) {
            this.sharedProcessor.m39524d(input, direction, this.onBackCompletedFallback);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m39482h(@NotNull AbstractC9898h input, int direction, @NotNull NavigationEvent event) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(event, "event");
        m39479e();
        if (m39486l()) {
            this.sharedProcessor.m39525e(input, direction, event);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m39483i(@NotNull AbstractC9898h input, int direction, @Nullable NavigationEvent event) {
        Intrinsics.checkNotNullParameter(input, "input");
        m39479e();
        if (m39486l()) {
            this.sharedProcessor.m39526f(input, direction, event);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final C9899i getSharedProcessor() {
        return this.sharedProcessor;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m39485k() {
        C9893c c9893c = this.parent;
        if (c9893c == null || !c9893c.m39485k()) {
            return this.isDisposed;
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m39486l() {
        C9893c c9893c = this.parent;
        if (c9893c == null || c9893c.m39486l()) {
            return this.isEnabled;
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final void m39487m(@NotNull AbstractC9895e<?> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (this.handlers.remove(handler)) {
            this.sharedProcessor.m39528h(handler);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C9893c(@NotNull InterfaceC9902l onBackCompletedFallback) {
        this(null, onBackCompletedFallback);
        Intrinsics.checkNotNullParameter(onBackCompletedFallback, "onBackCompletedFallback");
    }
}
