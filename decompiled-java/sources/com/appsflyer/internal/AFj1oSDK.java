package com.appsflyer.internal;

import com.github.luben.zstd.BuildConfig;
import java.lang.reflect.Field;
import org.jetbrains.annotations.NotNull;
import p500v7.C11994a;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class AFj1oSDK implements AFj1tSDK {
    @Override // com.appsflyer.internal.AFj1tSDK
    @NotNull
    public final String registerClient() {
        Object objM52691b;
        Object obj = BuildConfig.FLAVOR;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            Field declaredField = C11994a.class.getDeclaredField("a");
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(null);
            Intrinsics.m30302d(obj2, "");
            objM52691b = C13946n.m52691b((String) obj2);
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        if (!C13946n.m52696g(objM52691b)) {
            obj = objM52691b;
        }
        return (String) obj;
    }
}
