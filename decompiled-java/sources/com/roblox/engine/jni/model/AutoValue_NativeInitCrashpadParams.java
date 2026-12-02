package com.roblox.engine.jni.model;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_NativeInitCrashpadParams extends NativeInitCrashpadParams {
    private final String appVersion;
    private final String baseUrl;
    private final String buildVariant;
    private final boolean collectLogcat;
    private final String countName;
    private final List<String> envArgs;
    private final String handlerClassName;
    private final boolean isAtLeastQ;
    private final String token;
    private final String uploadUrl;

    /* JADX INFO: renamed from: com.roblox.engine.jni.model.AutoValue_NativeInitCrashpadParams$a */
    public static final class C3121a extends NativeInitCrashpadParams.AbstractC3125a {

        /* JADX INFO: renamed from: a */
        public String f12650a;

        /* JADX INFO: renamed from: b */
        public String f12651b;

        /* JADX INFO: renamed from: c */
        public String f12652c;

        /* JADX INFO: renamed from: d */
        public String f12653d;

        /* JADX INFO: renamed from: e */
        public String f12654e;

        /* JADX INFO: renamed from: f */
        public String f12655f;

        /* JADX INFO: renamed from: g */
        public List<String> f12656g;

        /* JADX INFO: renamed from: h */
        public boolean f12657h;

        /* JADX INFO: renamed from: i */
        public String f12658i;

        /* JADX INFO: renamed from: j */
        public boolean f12659j;

        /* JADX INFO: renamed from: k */
        public byte f12660k;

        @Override // com.roblox.engine.jni.model.NativeInitCrashpadParams.AbstractC3125a
        /* JADX INFO: renamed from: a */
        public NativeInitCrashpadParams mo16294a() {
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            String str6;
            List<String> list;
            String str7;
            if (this.f12660k == 3 && (str = this.f12650a) != null && (str2 = this.f12651b) != null && (str3 = this.f12652c) != null && (str4 = this.f12653d) != null && (str5 = this.f12654e) != null && (str6 = this.f12655f) != null && (list = this.f12656g) != null && (str7 = this.f12658i) != null) {
                return new AutoValue_NativeInitCrashpadParams(str, str2, str3, str4, str5, str6, list, this.f12657h, str7, this.f12659j);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f12650a == null) {
                sb2.append(" appVersion");
            }
            if (this.f12651b == null) {
                sb2.append(" baseUrl");
            }
            if (this.f12652c == null) {
                sb2.append(" countName");
            }
            if (this.f12653d == null) {
                sb2.append(" uploadUrl");
            }
            if (this.f12654e == null) {
                sb2.append(" token");
            }
            if (this.f12655f == null) {
                sb2.append(" handlerClassName");
            }
            if (this.f12656g == null) {
                sb2.append(" envArgs");
            }
            if ((this.f12660k & 1) == 0) {
                sb2.append(" isAtLeastQ");
            }
            if (this.f12658i == null) {
                sb2.append(" buildVariant");
            }
            if ((this.f12660k & 2) == 0) {
                sb2.append(" collectLogcat");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // com.roblox.engine.jni.model.NativeInitCrashpadParams.AbstractC3125a
        /* JADX INFO: renamed from: c */
        public NativeInitCrashpadParams.AbstractC3125a mo16295c(String str) {
            if (str == null) {
                throw new NullPointerException("Null appVersion");
            }
            this.f12650a = str;
            return this;
        }

        @Override // com.roblox.engine.jni.model.NativeInitCrashpadParams.AbstractC3125a
        /* JADX INFO: renamed from: d */
        public NativeInitCrashpadParams.AbstractC3125a mo16296d(String str) {
            if (str == null) {
                throw new NullPointerException("Null baseUrl");
            }
            this.f12651b = str;
            return this;
        }

        @Override // com.roblox.engine.jni.model.NativeInitCrashpadParams.AbstractC3125a
        /* JADX INFO: renamed from: e */
        public NativeInitCrashpadParams.AbstractC3125a mo16297e(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVariant");
            }
            this.f12658i = str;
            return this;
        }

        @Override // com.roblox.engine.jni.model.NativeInitCrashpadParams.AbstractC3125a
        /* JADX INFO: renamed from: f */
        public NativeInitCrashpadParams.AbstractC3125a mo16298f(boolean z10) {
            this.f12659j = z10;
            this.f12660k = (byte) (this.f12660k | 2);
            return this;
        }

        @Override // com.roblox.engine.jni.model.NativeInitCrashpadParams.AbstractC3125a
        /* JADX INFO: renamed from: g */
        public NativeInitCrashpadParams.AbstractC3125a mo16299g(String str) {
            if (str == null) {
                throw new NullPointerException("Null countName");
            }
            this.f12652c = str;
            return this;
        }

        @Override // com.roblox.engine.jni.model.NativeInitCrashpadParams.AbstractC3125a
        /* JADX INFO: renamed from: h */
        public NativeInitCrashpadParams.AbstractC3125a mo16300h(List<String> list) {
            if (list == null) {
                throw new NullPointerException("Null envArgs");
            }
            this.f12656g = list;
            return this;
        }

        @Override // com.roblox.engine.jni.model.NativeInitCrashpadParams.AbstractC3125a
        /* JADX INFO: renamed from: i */
        public NativeInitCrashpadParams.AbstractC3125a mo16301i(String str) {
            if (str == null) {
                throw new NullPointerException("Null handlerClassName");
            }
            this.f12655f = str;
            return this;
        }

        @Override // com.roblox.engine.jni.model.NativeInitCrashpadParams.AbstractC3125a
        /* JADX INFO: renamed from: j */
        public NativeInitCrashpadParams.AbstractC3125a mo16302j(boolean z10) {
            this.f12657h = z10;
            this.f12660k = (byte) (this.f12660k | 1);
            return this;
        }

        @Override // com.roblox.engine.jni.model.NativeInitCrashpadParams.AbstractC3125a
        /* JADX INFO: renamed from: k */
        public NativeInitCrashpadParams.AbstractC3125a mo16303k(String str) {
            if (str == null) {
                throw new NullPointerException("Null token");
            }
            this.f12654e = str;
            return this;
        }

        @Override // com.roblox.engine.jni.model.NativeInitCrashpadParams.AbstractC3125a
        /* JADX INFO: renamed from: l */
        public NativeInitCrashpadParams.AbstractC3125a mo16304l(String str) {
            if (str == null) {
                throw new NullPointerException("Null uploadUrl");
            }
            this.f12653d = str;
            return this;
        }
    }

    @Override // com.roblox.engine.jni.model.NativeInitCrashpadParams
    public String appVersion() {
        return this.appVersion;
    }

    @Override // com.roblox.engine.jni.model.NativeInitCrashpadParams
    public String baseUrl() {
        return this.baseUrl;
    }

    @Override // com.roblox.engine.jni.model.NativeInitCrashpadParams
    public String buildVariant() {
        return this.buildVariant;
    }

    @Override // com.roblox.engine.jni.model.NativeInitCrashpadParams
    public boolean collectLogcat() {
        return this.collectLogcat;
    }

    @Override // com.roblox.engine.jni.model.NativeInitCrashpadParams
    public String countName() {
        return this.countName;
    }

    @Override // com.roblox.engine.jni.model.NativeInitCrashpadParams
    public List<String> envArgs() {
        return this.envArgs;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof NativeInitCrashpadParams) {
            NativeInitCrashpadParams nativeInitCrashpadParams = (NativeInitCrashpadParams) obj;
            if (this.appVersion.equals(nativeInitCrashpadParams.appVersion()) && this.baseUrl.equals(nativeInitCrashpadParams.baseUrl()) && this.countName.equals(nativeInitCrashpadParams.countName()) && this.uploadUrl.equals(nativeInitCrashpadParams.uploadUrl()) && this.token.equals(nativeInitCrashpadParams.token()) && this.handlerClassName.equals(nativeInitCrashpadParams.handlerClassName()) && this.envArgs.equals(nativeInitCrashpadParams.envArgs()) && this.isAtLeastQ == nativeInitCrashpadParams.isAtLeastQ() && this.buildVariant.equals(nativeInitCrashpadParams.buildVariant()) && this.collectLogcat == nativeInitCrashpadParams.collectLogcat()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.roblox.engine.jni.model.NativeInitCrashpadParams
    public String handlerClassName() {
        return this.handlerClassName;
    }

    public int hashCode() {
        return ((((((((((((((((((this.appVersion.hashCode() ^ 1000003) * 1000003) ^ this.baseUrl.hashCode()) * 1000003) ^ this.countName.hashCode()) * 1000003) ^ this.uploadUrl.hashCode()) * 1000003) ^ this.token.hashCode()) * 1000003) ^ this.handlerClassName.hashCode()) * 1000003) ^ this.envArgs.hashCode()) * 1000003) ^ (this.isAtLeastQ ? 1231 : 1237)) * 1000003) ^ this.buildVariant.hashCode()) * 1000003) ^ (this.collectLogcat ? 1231 : 1237);
    }

    @Override // com.roblox.engine.jni.model.NativeInitCrashpadParams
    public boolean isAtLeastQ() {
        return this.isAtLeastQ;
    }

    public String toString() {
        return "NativeInitCrashpadParams{appVersion=" + this.appVersion + ", baseUrl=" + this.baseUrl + ", countName=" + this.countName + ", uploadUrl=" + this.uploadUrl + ", token=" + this.token + ", handlerClassName=" + this.handlerClassName + ", envArgs=" + this.envArgs + ", isAtLeastQ=" + this.isAtLeastQ + ", buildVariant=" + this.buildVariant + ", collectLogcat=" + this.collectLogcat + "}";
    }

    @Override // com.roblox.engine.jni.model.NativeInitCrashpadParams
    public String token() {
        return this.token;
    }

    @Override // com.roblox.engine.jni.model.NativeInitCrashpadParams
    public String uploadUrl() {
        return this.uploadUrl;
    }

    private AutoValue_NativeInitCrashpadParams(String str, String str2, String str3, String str4, String str5, String str6, List<String> list, boolean z10, String str7, boolean z11) {
        this.appVersion = str;
        this.baseUrl = str2;
        this.countName = str3;
        this.uploadUrl = str4;
        this.token = str5;
        this.handlerClassName = str6;
        this.envArgs = list;
        this.isAtLeastQ = z10;
        this.buildVariant = str7;
        this.collectLogcat = z11;
    }
}
