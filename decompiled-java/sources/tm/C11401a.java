package tm;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.net.Uri;
import android.os.Bundle;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p204j.ActivityC6690b;
import p517w.AbstractServiceConnectionC12388e;
import p517w.C12385b;
import p517w.C12386c;
import p517w.C12387d;
import p517w.C12389f;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: tm.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JG\u0010\u000e\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011JE\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001e¨\u0006 "}, m29992d2 = {"Ltm/a;", BuildConfig.FLAVOR, "Lj/b;", "activity", "<init>", "(Lj/b;)V", BuildConfig.FLAVOR, "browserStartUrl", "Lkotlin/Function0;", BuildConfig.FLAVOR, "onTabHidden", "Lkotlin/Function1;", "onLaunchError", "onSessionlessLaunch", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "c", "()V", "Landroid/net/Uri;", "uri", "Lw/f;", "session", "d", "(Landroid/net/Uri;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lw/f;)V", "a", "Lj/b;", "Lw/e;", "Lw/e;", "serviceConnection", BuildConfig.FLAVOR, "Z", "isServiceBound", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11401a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ActivityC6690b activity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public AbstractServiceConnectionC12388e serviceConnection;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean isServiceBound;

    /* JADX INFO: renamed from: tm.a$a */
    @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"tm/a$a", "Lw/e;", "Landroid/content/ComponentName;", "componentName", "Lw/c;", "client", BuildConfig.FLAVOR, "onCustomTabsServiceConnected", "(Landroid/content/ComponentName;Lw/c;)V", "onServiceDisconnected", "(Landroid/content/ComponentName;)V", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a extends AbstractServiceConnectionC12388e {

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ Uri f41946h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<String, Unit> f41947i;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Function0<Unit> f41948o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ Function0<Unit> f41949p;

        /* JADX INFO: renamed from: tm.a$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"tm/a$a$a", "Lw/b;", BuildConfig.FLAVOR, "navigationEvent", "Landroid/os/Bundle;", "extras", BuildConfig.FLAVOR, "onNavigationEvent", "(ILandroid/os/Bundle;)V", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class C14226a extends C12385b {

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ Function0<Unit> f41950o;

            /* JADX INFO: renamed from: p */
            public final /* synthetic */ C11401a f41951p;

            public C14226a(Function0<Unit> function0, C11401a c11401a) {
                this.f41950o = function0;
                this.f41951p = c11401a;
            }

            @Override // p517w.C12385b
            public void onNavigationEvent(int navigationEvent, Bundle extras) {
                if (navigationEvent == 6) {
                    this.f41950o.invoke();
                    this.f41951p.m44547c();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Uri uri, Function1<? super String, Unit> function1, Function0<Unit> function0, Function0<Unit> function2) {
            this.f41946h = uri;
            this.f41947i = function1;
            this.f41948o = function0;
            this.f41949p = function2;
        }

        @Override // p517w.AbstractServiceConnectionC12388e
        public void onCustomTabsServiceConnected(ComponentName componentName, C12386c client) {
            Intrinsics.checkNotNullParameter(componentName, "componentName");
            Intrinsics.checkNotNullParameter(client, "client");
            C12389f c12389fM47803f = client.m47803f(new C14226a(this.f41949p, C11401a.this));
            if (c12389fM47803f != null) {
                C11401a.this.m44548d(this.f41946h, this.f41947i, this.f41948o, c12389fM47803f);
            } else {
                C11401a.this.m44547c();
                C11401a.m44545e(C11401a.this, this.f41946h, this.f41947i, this.f41948o, null, 8, null);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Intrinsics.checkNotNullParameter(componentName, "componentName");
        }
    }

    public C11401a(@NotNull ActivityC6690b activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m44545e(C11401a c11401a, Uri uri, Function1 function1, Function0 function0, C12389f c12389f, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            c12389f = null;
        }
        c11401a.m44548d(uri, function1, function0, c12389f);
    }

    /* JADX INFO: renamed from: b */
    public final void m44546b(@Nullable String browserStartUrl, @NotNull Function0<Unit> onTabHidden, @NotNull Function1<? super String, Unit> onLaunchError, @NotNull Function0<Unit> onSessionlessLaunch) {
        Intrinsics.checkNotNullParameter(onTabHidden, "onTabHidden");
        Intrinsics.checkNotNullParameter(onLaunchError, "onLaunchError");
        Intrinsics.checkNotNullParameter(onSessionlessLaunch, "onSessionlessLaunch");
        if (browserStartUrl == null || StringsKt.m30512p0(browserStartUrl)) {
            String simpleName = IllegalArgumentException.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            onLaunchError.invoke(simpleName);
            return;
        }
        Uri uri = Uri.parse(browserStartUrl);
        String strM47798c = C12386c.m47798c(this.activity, null);
        if (strM47798c == null) {
            m44545e(this, uri, onLaunchError, onSessionlessLaunch, null, 8, null);
            return;
        }
        a aVar = new a(uri, onLaunchError, onSessionlessLaunch, onTabHidden);
        this.serviceConnection = aVar;
        boolean zM47797a = C12386c.m47797a(this.activity, strM47798c, aVar);
        this.isServiceBound = zM47797a;
        if (zM47797a) {
            return;
        }
        this.serviceConnection = null;
        m44545e(this, uri, onLaunchError, onSessionlessLaunch, null, 8, null);
    }

    /* JADX INFO: renamed from: c */
    public final void m44547c() {
        AbstractServiceConnectionC12388e abstractServiceConnectionC12388e = this.serviceConnection;
        if (abstractServiceConnectionC12388e == null) {
            return;
        }
        this.serviceConnection = null;
        if (this.isServiceBound) {
            this.isServiceBound = false;
            this.activity.unbindService(abstractServiceConnectionC12388e);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m44548d(Uri uri, Function1<? super String, Unit> onLaunchError, Function0<Unit> onSessionlessLaunch, C12389f session) {
        try {
            new C12387d.e(session).m47812a().m47807b(this.activity, uri);
            if (session == null) {
                onSessionlessLaunch.invoke();
            }
        } catch (ActivityNotFoundException e10) {
            m44547c();
            String simpleName = e10.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            onLaunchError.invoke(simpleName);
        }
    }
}
