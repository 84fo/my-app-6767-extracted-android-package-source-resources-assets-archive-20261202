package com.roblox.engine.jni.model;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class NativeInitCrashpadParams {

    /* JADX INFO: renamed from: com.roblox.engine.jni.model.NativeInitCrashpadParams$a */
    public static abstract class AbstractC3125a {
        /* JADX INFO: renamed from: a */
        public abstract NativeInitCrashpadParams mo16294a();

        /* JADX INFO: renamed from: b */
        public final NativeInitCrashpadParams m16310b() {
            return mo16294a();
        }

        /* JADX INFO: renamed from: c */
        public abstract AbstractC3125a mo16295c(String str);

        /* JADX INFO: renamed from: d */
        public abstract AbstractC3125a mo16296d(String str);

        /* JADX INFO: renamed from: e */
        public abstract AbstractC3125a mo16297e(String str);

        /* JADX INFO: renamed from: f */
        public abstract AbstractC3125a mo16298f(boolean z10);

        /* JADX INFO: renamed from: g */
        public abstract AbstractC3125a mo16299g(String str);

        /* JADX INFO: renamed from: h */
        public abstract AbstractC3125a mo16300h(List<String> list);

        /* JADX INFO: renamed from: i */
        public abstract AbstractC3125a mo16301i(String str);

        /* JADX INFO: renamed from: j */
        public abstract AbstractC3125a mo16302j(boolean z10);

        /* JADX INFO: renamed from: k */
        public abstract AbstractC3125a mo16303k(String str);

        /* JADX INFO: renamed from: l */
        public abstract AbstractC3125a mo16304l(String str);
    }

    public static AbstractC3125a builder() {
        return new AutoValue_NativeInitCrashpadParams.C3121a().mo16298f(false);
    }

    public abstract String appVersion();

    public abstract String baseUrl();

    public abstract String buildVariant();

    public abstract boolean collectLogcat();

    public abstract String countName();

    public abstract List<String> envArgs();

    public abstract String handlerClassName();

    public abstract boolean isAtLeastQ();

    public abstract String token();

    public abstract String uploadUrl();
}
