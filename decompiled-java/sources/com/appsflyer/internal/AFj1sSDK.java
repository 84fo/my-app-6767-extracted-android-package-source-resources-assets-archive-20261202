package com.appsflyer.internal;

import android.content.Intent;
import android.os.Parcelable;
import com.appsflyer.AFLogger;
import com.appsflyer.sdk_base.logger.AFLoggerBase;
import com.appsflyer.sdk_base.logger.LogTag;
import java.util.ConcurrentModificationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p575xu.InterfaceC12969c;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.collections.C7214m;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class AFj1sSDK {

    @NotNull
    private final Intent AFKeystoreWrapper;

    public AFj1sSDK(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "");
        this.AFKeystoreWrapper = intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AFKeystoreWrapper(AFj1sSDK aFj1sSDK, String str) {
        return aFj1sSDK.AFKeystoreWrapper.getStringExtra(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U_ */
    public static final Parcelable m9658U_(AFj1sSDK aFj1sSDK, String str) {
        return aFj1sSDK.AFKeystoreWrapper.getParcelableExtra(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V_ */
    public static final Intent m9659V_(AFj1sSDK aFj1sSDK, String str, long j10) {
        return aFj1sSDK.AFKeystoreWrapper.putExtra(str, j10);
    }

    public final boolean AFLogger(@NotNull final String str) {
        Intrinsics.checkNotNullParameter(str, "");
        Boolean bool = (Boolean) AFLogger(new Function0() { // from class: com.appsflyer.internal.k1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AFj1sSDK.registerClient(this.f7862a, str));
            }
        }, "Error while trying to check presence of " + str + " extra from intent", Boolean.TRUE, true);
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    @Nullable
    /* JADX INFO: renamed from: S_ */
    public final <T extends Parcelable> T m9664S_(@NotNull final String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return (T) AFLogger(new Function0() { // from class: com.appsflyer.internal.h1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AFj1sSDK.m9658U_(this.f7847a, str);
            }
        }, "Error while trying to read " + str + " extra from intent", null, true);
    }

    @Nullable
    /* JADX INFO: renamed from: T_ */
    public final Intent m9665T_(@NotNull final String str, final long j10) {
        Intrinsics.checkNotNullParameter(str, "");
        return (Intent) AFLogger(new Function0() { // from class: com.appsflyer.internal.i1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AFj1sSDK.m9659V_(this.f7851a, str, j10);
            }
        }, "Error while trying to write " + str + " extra to intent", null, true);
    }

    @Nullable
    public final String registerClient(@NotNull final String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return (String) AFLogger(new Function0() { // from class: com.appsflyer.internal.j1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AFj1sSDK.AFKeystoreWrapper(this.f7857a, str);
            }
        }, "Error while trying to read " + str + " extra from intent", null, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean registerClient(AFj1sSDK aFj1sSDK, String str) {
        return aFj1sSDK.AFKeystoreWrapper.hasExtra(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T> T AFLogger(Function0<? extends T> function0, String str, T t8, boolean z10) {
        Object objM52691b;
        Object objAFLogger;
        synchronized (this.AFKeystoreWrapper) {
            try {
                C13946n.Companion companion = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(function0.invoke());
            } catch (Throwable th2) {
                C13946n.Companion companion2 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
            }
            InterfaceC12969c interfaceC12969cM30323b = C7252d0.m30323b(ConcurrentModificationException.class);
            Object objM30323b = C7252d0.m30323b(ArrayIndexOutOfBoundsException.class);
            InterfaceC12969c[] interfaceC12969cArr = {interfaceC12969cM30323b, objM30323b};
            Throwable thM52694e = C13946n.m52694e(objM52691b);
            if (thM52694e == null) {
                objM30323b = t8;
            } else {
                try {
                    try {
                        if (C7214m.m30161G(interfaceC12969cArr, C7252d0.m30323b(thM52694e.getClass()))) {
                            if (z10) {
                                objM30323b = t8;
                                objAFLogger = AFLogger(function0, str, objM30323b, false);
                            } else {
                                objM30323b = t8;
                                AFLoggerBase.e$default(AFLogger.INSTANCE, LogTag.GENERAL, str, thM52694e, false, false, false, false, 72, null);
                                objAFLogger = objM30323b;
                            }
                            objM52691b = C13946n.m52691b(objAFLogger);
                        } else {
                            throw thM52694e;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        C13946n.Companion companion3 = C13946n.INSTANCE;
                        objM52691b = C13946n.m52691b(C13947o.m52700a(th));
                    }
                } catch (Throwable th4) {
                    th = th4;
                    objM30323b = t8;
                }
            }
            Throwable thM52694e2 = C13946n.m52694e(objM52691b);
            if (thM52694e2 != null) {
                AFLoggerBase.e$default(AFLogger.INSTANCE, LogTag.GENERAL, str, thM52694e2, false, false, false, false, 72, null);
                objM52691b = (T) objM30323b;
            }
        }
        return (T) objM52691b;
    }
}
