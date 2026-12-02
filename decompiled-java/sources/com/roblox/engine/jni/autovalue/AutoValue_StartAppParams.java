package com.roblox.engine.jni.autovalue;

import android.app.Activity;
import android.view.Surface;
import com.roblox.engine.jni.model.PlatformParams;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_StartAppParams extends StartAppParams {
    private final String appStarterPlace;
    private final String appStarterScript;
    private final long appUserId;
    private final boolean isUnder13;
    private final int membershipType;
    private final PlatformParams platformParams;
    private final String selectedTheme;
    private final Surface surface;
    private final String username;
    private final Activity vrContext;

    /* JADX INFO: renamed from: com.roblox.engine.jni.autovalue.AutoValue_StartAppParams$a */
    public static final class C3098a extends StartAppParams.AbstractC3108a {

        /* JADX INFO: renamed from: a */
        public Surface f12610a;

        /* JADX INFO: renamed from: b */
        public PlatformParams f12611b;

        /* JADX INFO: renamed from: c */
        public String f12612c;

        /* JADX INFO: renamed from: d */
        public String f12613d;

        /* JADX INFO: renamed from: e */
        public long f12614e;

        /* JADX INFO: renamed from: f */
        public boolean f12615f;

        /* JADX INFO: renamed from: g */
        public String f12616g;

        /* JADX INFO: renamed from: h */
        public int f12617h;

        /* JADX INFO: renamed from: i */
        public String f12618i;

        /* JADX INFO: renamed from: j */
        public Activity f12619j;

        /* JADX INFO: renamed from: k */
        public byte f12620k;

        @Override // com.roblox.engine.jni.autovalue.StartAppParams.AbstractC3108a
        /* JADX INFO: renamed from: a */
        public StartAppParams mo16254a() {
            Surface surface;
            PlatformParams platformParams;
            String str;
            String str2;
            String str3;
            String str4;
            if (this.f12620k == 7 && (surface = this.f12610a) != null && (platformParams = this.f12611b) != null && (str = this.f12612c) != null && (str2 = this.f12613d) != null && (str3 = this.f12616g) != null && (str4 = this.f12618i) != null) {
                return new AutoValue_StartAppParams(surface, platformParams, str, str2, this.f12614e, this.f12615f, str3, this.f12617h, str4, this.f12619j);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f12610a == null) {
                sb2.append(" surface");
            }
            if (this.f12611b == null) {
                sb2.append(" platformParams");
            }
            if (this.f12612c == null) {
                sb2.append(" appStarterPlace");
            }
            if (this.f12613d == null) {
                sb2.append(" appStarterScript");
            }
            if ((this.f12620k & 1) == 0) {
                sb2.append(" appUserId");
            }
            if ((this.f12620k & 2) == 0) {
                sb2.append(" isUnder13");
            }
            if (this.f12616g == null) {
                sb2.append(" username");
            }
            if ((this.f12620k & 4) == 0) {
                sb2.append(" membershipType");
            }
            if (this.f12618i == null) {
                sb2.append(" selectedTheme");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // com.roblox.engine.jni.autovalue.StartAppParams.AbstractC3108a
        /* JADX INFO: renamed from: b */
        public StartAppParams.AbstractC3108a mo16255b(String str) {
            if (str == null) {
                throw new NullPointerException("Null appStarterPlace");
            }
            this.f12612c = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartAppParams.AbstractC3108a
        /* JADX INFO: renamed from: c */
        public StartAppParams.AbstractC3108a mo16256c(String str) {
            if (str == null) {
                throw new NullPointerException("Null appStarterScript");
            }
            this.f12613d = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartAppParams.AbstractC3108a
        /* JADX INFO: renamed from: d */
        public StartAppParams.AbstractC3108a mo16257d(long j10) {
            this.f12614e = j10;
            this.f12620k = (byte) (this.f12620k | 1);
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartAppParams.AbstractC3108a
        /* JADX INFO: renamed from: e */
        public StartAppParams.AbstractC3108a mo16258e(boolean z10) {
            this.f12615f = z10;
            this.f12620k = (byte) (this.f12620k | 2);
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartAppParams.AbstractC3108a
        /* JADX INFO: renamed from: f */
        public StartAppParams.AbstractC3108a mo16259f(int i10) {
            this.f12617h = i10;
            this.f12620k = (byte) (this.f12620k | 4);
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartAppParams.AbstractC3108a
        /* JADX INFO: renamed from: g */
        public StartAppParams.AbstractC3108a mo16260g(PlatformParams platformParams) {
            if (platformParams == null) {
                throw new NullPointerException("Null platformParams");
            }
            this.f12611b = platformParams;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartAppParams.AbstractC3108a
        /* JADX INFO: renamed from: h */
        public StartAppParams.AbstractC3108a mo16261h(String str) {
            if (str == null) {
                throw new NullPointerException("Null selectedTheme");
            }
            this.f12618i = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartAppParams.AbstractC3108a
        /* JADX INFO: renamed from: i */
        public StartAppParams.AbstractC3108a mo16262i(Surface surface) {
            if (surface == null) {
                throw new NullPointerException("Null surface");
            }
            this.f12610a = surface;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartAppParams.AbstractC3108a
        /* JADX INFO: renamed from: j */
        public StartAppParams.AbstractC3108a mo16263j(String str) {
            if (str == null) {
                throw new NullPointerException("Null username");
            }
            this.f12616g = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartAppParams.AbstractC3108a
        /* JADX INFO: renamed from: k */
        public StartAppParams.AbstractC3108a mo16264k(Activity activity) {
            this.f12619j = activity;
            return this;
        }
    }

    @Override // com.roblox.engine.jni.autovalue.StartAppParams
    public String appStarterPlace() {
        return this.appStarterPlace;
    }

    @Override // com.roblox.engine.jni.autovalue.StartAppParams
    public String appStarterScript() {
        return this.appStarterScript;
    }

    @Override // com.roblox.engine.jni.autovalue.StartAppParams
    public long appUserId() {
        return this.appUserId;
    }

    public boolean equals(Object obj) {
        Activity activity;
        if (obj == this) {
            return true;
        }
        if (obj instanceof StartAppParams) {
            StartAppParams startAppParams = (StartAppParams) obj;
            if (this.surface.equals(startAppParams.surface()) && this.platformParams.equals(startAppParams.platformParams()) && this.appStarterPlace.equals(startAppParams.appStarterPlace()) && this.appStarterScript.equals(startAppParams.appStarterScript()) && this.appUserId == startAppParams.appUserId() && this.isUnder13 == startAppParams.isUnder13() && this.username.equals(startAppParams.username()) && this.membershipType == startAppParams.membershipType() && this.selectedTheme.equals(startAppParams.selectedTheme()) && ((activity = this.vrContext) != null ? activity.equals(startAppParams.vrContext()) : startAppParams.vrContext() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((((this.surface.hashCode() ^ 1000003) * 1000003) ^ this.platformParams.hashCode()) * 1000003) ^ this.appStarterPlace.hashCode()) * 1000003) ^ this.appStarterScript.hashCode()) * 1000003;
        long j10 = this.appUserId;
        int iHashCode2 = (((((((((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ (this.isUnder13 ? 1231 : 1237)) * 1000003) ^ this.username.hashCode()) * 1000003) ^ this.membershipType) * 1000003) ^ this.selectedTheme.hashCode()) * 1000003;
        Activity activity = this.vrContext;
        return iHashCode2 ^ (activity == null ? 0 : activity.hashCode());
    }

    @Override // com.roblox.engine.jni.autovalue.StartAppParams
    public boolean isUnder13() {
        return this.isUnder13;
    }

    @Override // com.roblox.engine.jni.autovalue.StartAppParams
    public int membershipType() {
        return this.membershipType;
    }

    @Override // com.roblox.engine.jni.autovalue.StartAppParams
    public PlatformParams platformParams() {
        return this.platformParams;
    }

    @Override // com.roblox.engine.jni.autovalue.StartAppParams
    public String selectedTheme() {
        return this.selectedTheme;
    }

    @Override // com.roblox.engine.jni.autovalue.StartAppParams
    public Surface surface() {
        return this.surface;
    }

    public String toString() {
        return "StartAppParams{surface=" + this.surface + ", platformParams=" + this.platformParams + ", appStarterPlace=" + this.appStarterPlace + ", appStarterScript=" + this.appStarterScript + ", appUserId=" + this.appUserId + ", isUnder13=" + this.isUnder13 + ", username=" + this.username + ", membershipType=" + this.membershipType + ", selectedTheme=" + this.selectedTheme + ", vrContext=" + this.vrContext + "}";
    }

    @Override // com.roblox.engine.jni.autovalue.StartAppParams
    public String username() {
        return this.username;
    }

    @Override // com.roblox.engine.jni.autovalue.StartAppParams
    public Activity vrContext() {
        return this.vrContext;
    }

    private AutoValue_StartAppParams(Surface surface, PlatformParams platformParams, String str, String str2, long j10, boolean z10, String str3, int i10, String str4, Activity activity) {
        this.surface = surface;
        this.platformParams = platformParams;
        this.appStarterPlace = str;
        this.appStarterScript = str2;
        this.appUserId = j10;
        this.isUnder13 = z10;
        this.username = str3;
        this.membershipType = i10;
        this.selectedTheme = str4;
        this.vrContext = activity;
    }
}
