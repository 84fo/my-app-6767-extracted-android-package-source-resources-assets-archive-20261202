package p357p4;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p4.o */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a\u0082\u0001\u0002\u001c\u001d¨\u0006\u001e"}, m29992d2 = {"Lp4/o;", "Lp4/h;", "Landroid/window/OnBackInvokedDispatcher;", "onBackInvokedDispatcher", BuildConfig.FLAVOR, "onBackInvokedCallbackPriority", "<init>", "(Landroid/window/OnBackInvokedDispatcher;I)V", BuildConfig.FLAVOR, "hasEnabledHandlers", BuildConfig.FLAVOR, "j", "(Z)V", "shouldBeRegistered", "p", "Landroid/window/OnBackInvokedCallback;", "n", "()Landroid/window/OnBackInvokedCallback;", "c", "Landroid/window/OnBackInvokedDispatcher;", "d", "I", "e", "Landroid/window/OnBackInvokedCallback;", "onBackInvokedCallback", "f", "Z", "backInvokedCallbackRegistered", "Lp4/m;", "Lp4/p;", "navigationevent"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public abstract class AbstractC9905o extends AbstractC9898h {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final OnBackInvokedDispatcher onBackInvokedDispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int onBackInvokedCallbackPriority;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final OnBackInvokedCallback onBackInvokedCallback;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean backInvokedCallbackRegistered;

    /* JADX INFO: renamed from: p4.o$a */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, m29992d2 = {"p4/o$a", "Landroid/window/OnBackAnimationCallback;", "Landroid/window/BackEvent;", "backEvent", BuildConfig.FLAVOR, "onBackStarted", "(Landroid/window/BackEvent;)V", "onBackProgressed", "onBackInvoked", "()V", "onBackCancelled", "navigationevent"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class a implements OnBackAnimationCallback {
        public a() {
        }

        public void onBackCancelled() {
            AbstractC9905o.this.m39509a();
        }

        public void onBackInvoked() {
            AbstractC9905o.this.m39510b();
        }

        public void onBackProgressed(BackEvent backEvent) {
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            AbstractC9905o.this.m39511c(C9901k.m39532a(backEvent));
        }

        public void onBackStarted(BackEvent backEvent) {
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            AbstractC9905o.this.m39512d(C9901k.m39532a(backEvent));
        }
    }

    public /* synthetic */ AbstractC9905o(OnBackInvokedDispatcher onBackInvokedDispatcher, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(onBackInvokedDispatcher, i10);
    }

    /* JADX INFO: renamed from: o */
    public static final void m39534o(AbstractC9905o abstractC9905o) {
        abstractC9905o.m39510b();
    }

    @Override // p357p4.AbstractC9898h
    /* JADX INFO: renamed from: j */
    public void mo20222j(boolean hasEnabledHandlers) {
        m39536p(hasEnabledHandlers);
    }

    /* JADX INFO: renamed from: n */
    public final OnBackInvokedCallback m39535n() {
        return new a();
    }

    /* JADX INFO: renamed from: p */
    public final void m39536p(boolean shouldBeRegistered) {
        if (shouldBeRegistered && !this.backInvokedCallbackRegistered) {
            this.onBackInvokedDispatcher.registerOnBackInvokedCallback(this.onBackInvokedCallbackPriority, this.onBackInvokedCallback);
            this.backInvokedCallbackRegistered = true;
        } else {
            if (shouldBeRegistered || !this.backInvokedCallbackRegistered) {
                return;
            }
            this.onBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.onBackInvokedCallback);
            this.backInvokedCallbackRegistered = false;
        }
    }

    public AbstractC9905o(OnBackInvokedDispatcher onBackInvokedDispatcher, int i10) {
        this.onBackInvokedDispatcher = onBackInvokedDispatcher;
        this.onBackInvokedCallbackPriority = i10;
        this.onBackInvokedCallback = Build.VERSION.SDK_INT == 33 ? new OnBackInvokedCallback() { // from class: p4.n
            public final void onBackInvoked() {
                AbstractC9905o.m39534o(this.f37223a);
            }
        } : m39535n();
    }
}
