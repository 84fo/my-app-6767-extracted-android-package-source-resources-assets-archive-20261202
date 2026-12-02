package p223jk;

import com.github.luben.zstd.BuildConfig;
import com.roblox.engine.jni.NativeGLJavaInterface;
import com.roblox.engine.jni.OnAppBridgeNotificationListener;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: jk.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR.\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0006@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m29992d2 = {"Ljk/c;", BuildConfig.FLAVOR, "<init>", "()V", "Lcom/roblox/engine/jni/OnAppBridgeNotificationListener;", "listener", BuildConfig.FLAVOR, "a", "(Lcom/roblox/engine/jni/OnAppBridgeNotificationListener;)V", "Lkotlin/Function1;", "b", "Lkotlin/jvm/functions/Function1;", "getSetAppBridgeNotificationListenerDelegate", "()Lkotlin/jvm/functions/Function1;", "setSetAppBridgeNotificationListenerDelegate", "(Lkotlin/jvm/functions/Function1;)V", "setAppBridgeNotificationListenerDelegate", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C6890c {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C6890c f27135a = new C6890c();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static Function1<? super OnAppBridgeNotificationListener, Unit> setAppBridgeNotificationListenerDelegate = a.f27137a;

    /* JADX INFO: renamed from: jk.c$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a extends C7265k implements Function1<OnAppBridgeNotificationListener, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f27137a = new a();

        public a() {
            super(1, NativeGLJavaInterface.class, "setAppBridgeNotificationListener", "setAppBridgeNotificationListener(Lcom/roblox/engine/jni/OnAppBridgeNotificationListener;)V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m28952d(OnAppBridgeNotificationListener onAppBridgeNotificationListener) {
            NativeGLJavaInterface.setAppBridgeNotificationListener(onAppBridgeNotificationListener);
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OnAppBridgeNotificationListener onAppBridgeNotificationListener) {
            m28952d(onAppBridgeNotificationListener);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m28951a(@NotNull OnAppBridgeNotificationListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setAppBridgeNotificationListenerDelegate.invoke(listener);
    }
}
