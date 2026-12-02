package p357p4;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p4.h */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0015¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0015¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0015¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0005¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0005¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0006H\u0005¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0006H\u0005¢\u0006\u0004\b\u001a\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\bR\u0016\u0010 \u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001f¨\u0006!"}, m29992d2 = {"Lp4/h;", BuildConfig.FLAVOR, "<init>", "()V", "Lp4/c;", "dispatcher", BuildConfig.FLAVOR, "e", "(Lp4/c;)V", "i", BuildConfig.FLAVOR, "hasEnabledHandlers", "f", "(Z)V", "j", "Lp4/f;", "history", "g", "(Lp4/f;)V", "k", "Lp4/b;", "event", "d", "(Lp4/b;)V", "c", "a", "b", "Lp4/c;", "h", "()Lp4/c;", "l", "Z", "isPredictiveBackInProgress", "navigationevent"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public abstract class AbstractC9898h {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public C9893c dispatcher;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean isPredictiveBackInProgress;

    /* JADX INFO: renamed from: a */
    public final void m39509a() {
        C9893c c9893c = this.dispatcher;
        if (c9893c == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (!this.isPredictiveBackInProgress) {
            c9893c.m39483i(this, -1, null);
        }
        c9893c.m39480f(this, -1);
        this.isPredictiveBackInProgress = false;
    }

    /* JADX INFO: renamed from: b */
    public final void m39510b() {
        C9893c c9893c = this.dispatcher;
        if (c9893c == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (!this.isPredictiveBackInProgress) {
            c9893c.m39483i(this, -1, null);
        }
        c9893c.m39481g(this, -1);
        this.isPredictiveBackInProgress = false;
    }

    /* JADX INFO: renamed from: c */
    public final void m39511c(@NotNull NavigationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C9893c c9893c = this.dispatcher;
        if (c9893c == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (this.isPredictiveBackInProgress) {
            c9893c.m39482h(this, -1, event);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m39512d(@NotNull NavigationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C9893c c9893c = this.dispatcher;
        if (c9893c == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (this.isPredictiveBackInProgress) {
            return;
        }
        c9893c.m39483i(this, -1, event);
        this.isPredictiveBackInProgress = true;
    }

    /* JADX INFO: renamed from: e */
    public final void m39513e(@NotNull C9893c dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        m39517i(dispatcher);
    }

    /* JADX INFO: renamed from: f */
    public final void m39514f(boolean hasEnabledHandlers) {
        mo20222j(hasEnabledHandlers);
    }

    /* JADX INFO: renamed from: g */
    public final void m39515g(@NotNull NavigationEventHistory history) {
        Intrinsics.checkNotNullParameter(history, "history");
        m39518k(history);
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final C9893c getDispatcher() {
        return this.dispatcher;
    }

    /* JADX INFO: renamed from: i */
    public void m39517i(@NotNull C9893c dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
    }

    /* JADX INFO: renamed from: j */
    public void mo20222j(boolean hasEnabledHandlers) {
    }

    /* JADX INFO: renamed from: k */
    public void m39518k(@NotNull NavigationEventHistory history) {
        Intrinsics.checkNotNullParameter(history, "history");
    }

    /* JADX INFO: renamed from: l */
    public final void m39519l(@Nullable C9893c c9893c) {
        this.dispatcher = c9893c;
    }
}
