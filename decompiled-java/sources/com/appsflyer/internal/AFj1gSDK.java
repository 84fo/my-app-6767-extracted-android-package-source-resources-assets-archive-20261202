package com.appsflyer.internal;

import com.github.luben.zstd.BuildConfig;
import hu.C6362b;
import p638kotlin.Metadata;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.appsflyer.internal.AFj1gSDK[], still in use, count: 1, list:
  (r0v1 com.appsflyer.internal.AFj1gSDK[]) from 0x0024: INVOKE (r0v1 com.appsflyer.internal.AFj1gSDK[]) STATIC call: hu.b.a(java.lang.Enum[]):hu.a A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):hu.a<E extends java.lang.Enum<E>> (m)]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, m29992d2 = {"Lcom/appsflyer/internal/AFj1gSDK;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "AFKeystoreWrapper", "registerClient", "AFLogger"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
final class AFj1gSDK {
    UNDETERMINED,
    NOT_PRESENT,
    PRESENT;

    static {
        C6362b.m27375a(aFj1gSDKArr);
    }

    private AFj1gSDK() {
        super(str, i);
    }

    public static AFj1gSDK valueOf(String str) {
        return (AFj1gSDK) Enum.valueOf(AFj1gSDK.class, str);
    }

    public static AFj1gSDK[] values() {
        return (AFj1gSDK[]) unregisterClient.clone();
    }
}
