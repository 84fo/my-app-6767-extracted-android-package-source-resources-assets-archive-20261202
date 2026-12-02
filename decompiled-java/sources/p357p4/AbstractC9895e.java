package p357p4;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p357p4.AbstractC9897g;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p4.e */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u001f\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0015¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0013\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0015¢\u0006\u0004\b\u0014\u0010\u0011J\u000f\u0010\u0015\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0015\u0010\rJ\u000f\u0010\u0016\u001a\u00020\u000bH\u0015¢\u0006\u0004\b\u0016\u0010\rJ\u000f\u0010\u0017\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0017\u0010\rJ\u000f\u0010\u0018\u001a\u00020\u000bH\u0015¢\u0006\u0004\b\u0018\u0010\rJ\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0019\u0010\u0011J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0015¢\u0006\u0004\b\u001a\u0010\u0011J\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u001b\u0010\u0011J\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0015¢\u0006\u0004\b\u001c\u0010\u0011J\u000f\u0010\u001d\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001d\u0010\rJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0015¢\u0006\u0004\b\u001e\u0010\rJ\u000f\u0010\u001f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001f\u0010\rJ\u000f\u0010 \u001a\u00020\u000bH\u0015¢\u0006\u0004\b \u0010\rR$\u0010%\u001a\u00028\u00002\u0006\u0010!\u001a\u00028\u00008\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0017\u0010\"\u001a\u0004\b#\u0010$R0\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000&2\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000&8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0015\u0010'\u001a\u0004\b(\u0010)R0\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000&2\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000&8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010'\u001a\u0004\b+\u0010)R$\u00101\u001a\u00020-2\u0006\u0010!\u001a\u00020-8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0010\u0010.\u001a\u0004\b/\u00100R*\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R*\u0010\u0007\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u00102\u001a\u0004\b7\u00104\"\u0004\b8\u00106R$\u0010?\u001a\u0004\u0018\u0001098\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006@"}, m29992d2 = {"Lp4/e;", "Lp4/g;", "T", BuildConfig.FLAVOR, "initialInfo", BuildConfig.FLAVOR, "isBackEnabled", "isForwardEnabled", "<init>", "(Lp4/g;ZZ)V", "(Lp4/g;Z)V", BuildConfig.FLAVOR, "w", "()V", "Lp4/b;", "event", "d", "(Lp4/b;)V", "r", "c", "q", "b", "p", "a", "o", "h", "v", "g", "u", "f", "t", "e", "s", "value", "Lp4/g;", "j", "()Lp4/g;", "currentInfo", BuildConfig.FLAVOR, "Ljava/util/List;", "i", "()Ljava/util/List;", "backInfo", "l", "forwardInfo", "Lp4/j;", "Lp4/j;", "getTransitionState", "()Lp4/j;", "transitionState", "Z", "m", "()Z", "x", "(Z)V", "n", "setForwardEnabled", "Lp4/c;", "Lp4/c;", "k", "()Lp4/c;", "y", "(Lp4/c;)V", "dispatcher", "navigationevent"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public abstract class AbstractC9895e<T extends AbstractC9897g> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public T currentInfo;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public List<? extends T> backInfo;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public List<? extends T> forwardInfo;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public AbstractC9900j transitionState;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean isBackEnabled;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean isForwardEnabled;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public C9893c dispatcher;

    public AbstractC9895e(@NotNull T initialInfo, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(initialInfo, "initialInfo");
        this.currentInfo = initialInfo;
        this.backInfo = C7220p.m30215k();
        this.forwardInfo = C7220p.m30215k();
        this.transitionState = AbstractC9900j.b.f37220b;
        this.isBackEnabled = z10;
        this.isForwardEnabled = z11;
    }

    /* JADX INFO: renamed from: a */
    public final void m39488a() {
        this.transitionState = AbstractC9900j.b.f37220b;
        mo20144o();
    }

    /* JADX INFO: renamed from: b */
    public final void m39489b() {
        this.transitionState = AbstractC9900j.b.f37220b;
        mo20145p();
    }

    /* JADX INFO: renamed from: c */
    public final void m39490c(@NotNull NavigationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.transitionState = new AbstractC9900j.InProgress(event, -1);
        mo20146q(event);
    }

    /* JADX INFO: renamed from: d */
    public final void m39491d(@NotNull NavigationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.transitionState = new AbstractC9900j.InProgress(event, -1);
        mo20147r(event);
    }

    /* JADX INFO: renamed from: e */
    public final void m39492e() {
        this.transitionState = AbstractC9900j.b.f37220b;
        m39502s();
    }

    /* JADX INFO: renamed from: f */
    public final void m39493f() {
        this.transitionState = AbstractC9900j.b.f37220b;
        m39503t();
    }

    /* JADX INFO: renamed from: g */
    public final void m39494g(@NotNull NavigationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.transitionState = new AbstractC9900j.InProgress(event, 1);
        m39504u(event);
    }

    /* JADX INFO: renamed from: h */
    public final void m39495h(@NotNull NavigationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.transitionState = new AbstractC9900j.InProgress(event, 1);
        m39505v(event);
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public final List<T> m39496i() {
        return this.backInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final T m39497j() {
        return this.currentInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final C9893c getDispatcher() {
        return this.dispatcher;
    }

    @NotNull
    /* JADX INFO: renamed from: l */
    public final List<T> m39499l() {
        return this.forwardInfo;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m39500m() {
        C9893c c9893c = this.dispatcher;
        if (c9893c == null || c9893c.m39486l()) {
            return this.isBackEnabled;
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m39501n() {
        C9893c c9893c = this.dispatcher;
        if (c9893c == null || c9893c.m39486l()) {
            return this.isForwardEnabled;
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public void mo20144o() {
    }

    /* JADX INFO: renamed from: p */
    public void mo20145p() {
        throw new UnsupportedOperationException("A handler that receives a 'backCompleted' event must override 'onBackCompleted()' to handle the callback.");
    }

    /* JADX INFO: renamed from: q */
    public void mo20146q(@NotNull NavigationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    /* JADX INFO: renamed from: r */
    public void mo20147r(@NotNull NavigationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    /* JADX INFO: renamed from: s */
    public void m39502s() {
    }

    /* JADX INFO: renamed from: t */
    public void m39503t() {
        throw new UnsupportedOperationException("A handler that receives a 'forwardCompleted' event must override 'onForwardCompleted()' to handle the callback.");
    }

    /* JADX INFO: renamed from: u */
    public void m39504u(@NotNull NavigationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    /* JADX INFO: renamed from: v */
    public void m39505v(@NotNull NavigationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    /* JADX INFO: renamed from: w */
    public final void m39506w() {
        C9893c c9893c = this.dispatcher;
        if (c9893c != null) {
            c9893c.m39487m(this);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m39507x(boolean z10) {
        C9899i sharedProcessor;
        if (this.isBackEnabled == z10) {
            return;
        }
        this.isBackEnabled = z10;
        C9893c c9893c = this.dispatcher;
        if (c9893c == null || (sharedProcessor = c9893c.getSharedProcessor()) == null) {
            return;
        }
        sharedProcessor.m39527g();
    }

    /* JADX INFO: renamed from: y */
    public final void m39508y(@Nullable C9893c c9893c) {
        this.dispatcher = c9893c;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC9895e(@NotNull T initialInfo, boolean z10) {
        this(initialInfo, z10, false);
        Intrinsics.checkNotNullParameter(initialInfo, "initialInfo");
    }
}
