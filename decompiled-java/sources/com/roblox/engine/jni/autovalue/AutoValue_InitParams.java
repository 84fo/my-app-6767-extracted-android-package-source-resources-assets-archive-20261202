package com.roblox.engine.jni.autovalue;

import android.app.Activity;
import com.roblox.engine.jni.model.DeviceParams;
import com.roblox.engine.jni.model.PlatformParams;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_InitParams extends InitParams {
    private final String baseURL;
    private final String buildVariant;
    private final DeviceParams deviceParams;
    private final boolean isPotato;
    private final boolean isTablet;
    private final boolean isVrDevice;
    private final long pioneerPlaceId;
    private final PlatformParams platformParams;
    private final String userAgent;
    private final Activity vrContext;

    /* JADX INFO: renamed from: com.roblox.engine.jni.autovalue.AutoValue_InitParams$a */
    public static final class C3090a extends InitParams.AbstractC3100a {

        /* JADX INFO: renamed from: a */
        public PlatformParams f12562a;

        /* JADX INFO: renamed from: b */
        public DeviceParams f12563b;

        /* JADX INFO: renamed from: c */
        public String f12564c;

        /* JADX INFO: renamed from: d */
        public String f12565d;

        /* JADX INFO: renamed from: e */
        public boolean f12566e;

        /* JADX INFO: renamed from: f */
        public boolean f12567f;

        /* JADX INFO: renamed from: g */
        public boolean f12568g;

        /* JADX INFO: renamed from: h */
        public long f12569h;

        /* JADX INFO: renamed from: i */
        public String f12570i;

        /* JADX INFO: renamed from: j */
        public Activity f12571j;

        /* JADX INFO: renamed from: k */
        public byte f12572k;

        @Override // com.roblox.engine.jni.autovalue.InitParams.AbstractC3100a
        /* JADX INFO: renamed from: a */
        public InitParams mo16205a() {
            PlatformParams platformParams;
            DeviceParams deviceParams;
            String str;
            String str2;
            if (this.f12572k == 15 && (platformParams = this.f12562a) != null && (deviceParams = this.f12563b) != null && (str = this.f12564c) != null && (str2 = this.f12565d) != null) {
                return new AutoValue_InitParams(platformParams, deviceParams, str, str2, this.f12566e, this.f12567f, this.f12568g, this.f12569h, this.f12570i, this.f12571j);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f12562a == null) {
                sb2.append(" platformParams");
            }
            if (this.f12563b == null) {
                sb2.append(" deviceParams");
            }
            if (this.f12564c == null) {
                sb2.append(" baseURL");
            }
            if (this.f12565d == null) {
                sb2.append(" userAgent");
            }
            if ((this.f12572k & 1) == 0) {
                sb2.append(" isTablet");
            }
            if ((this.f12572k & 2) == 0) {
                sb2.append(" isPotato");
            }
            if ((this.f12572k & 4) == 0) {
                sb2.append(" isVrDevice");
            }
            if ((this.f12572k & 8) == 0) {
                sb2.append(" pioneerPlaceId");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // com.roblox.engine.jni.autovalue.InitParams.AbstractC3100a
        /* JADX INFO: renamed from: b */
        public InitParams.AbstractC3100a mo16206b(String str) {
            if (str == null) {
                throw new NullPointerException("Null baseURL");
            }
            this.f12564c = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.InitParams.AbstractC3100a
        /* JADX INFO: renamed from: c */
        public InitParams.AbstractC3100a mo16207c(String str) {
            this.f12570i = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.InitParams.AbstractC3100a
        /* JADX INFO: renamed from: d */
        public InitParams.AbstractC3100a mo16208d(DeviceParams deviceParams) {
            if (deviceParams == null) {
                throw new NullPointerException("Null deviceParams");
            }
            this.f12563b = deviceParams;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.InitParams.AbstractC3100a
        /* JADX INFO: renamed from: e */
        public InitParams.AbstractC3100a mo16209e(boolean z10) {
            this.f12567f = z10;
            this.f12572k = (byte) (this.f12572k | 2);
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.InitParams.AbstractC3100a
        /* JADX INFO: renamed from: f */
        public InitParams.AbstractC3100a mo16210f(boolean z10) {
            this.f12566e = z10;
            this.f12572k = (byte) (this.f12572k | 1);
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.InitParams.AbstractC3100a
        /* JADX INFO: renamed from: g */
        public InitParams.AbstractC3100a mo16211g(boolean z10) {
            this.f12568g = z10;
            this.f12572k = (byte) (this.f12572k | 4);
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.InitParams.AbstractC3100a
        /* JADX INFO: renamed from: h */
        public InitParams.AbstractC3100a mo16212h(long j10) {
            this.f12569h = j10;
            this.f12572k = (byte) (this.f12572k | 8);
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.InitParams.AbstractC3100a
        /* JADX INFO: renamed from: i */
        public InitParams.AbstractC3100a mo16213i(PlatformParams platformParams) {
            if (platformParams == null) {
                throw new NullPointerException("Null platformParams");
            }
            this.f12562a = platformParams;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.InitParams.AbstractC3100a
        /* JADX INFO: renamed from: j */
        public InitParams.AbstractC3100a mo16214j(String str) {
            if (str == null) {
                throw new NullPointerException("Null userAgent");
            }
            this.f12565d = str;
            return this;
        }
    }

    @Override // com.roblox.engine.jni.autovalue.InitParams
    public String baseURL() {
        return this.baseURL;
    }

    @Override // com.roblox.engine.jni.autovalue.InitParams
    public String buildVariant() {
        return this.buildVariant;
    }

    @Override // com.roblox.engine.jni.autovalue.InitParams
    public DeviceParams deviceParams() {
        return this.deviceParams;
    }

    public boolean equals(Object obj) {
        String str;
        Activity activity;
        if (obj == this) {
            return true;
        }
        if (obj instanceof InitParams) {
            InitParams initParams = (InitParams) obj;
            if (this.platformParams.equals(initParams.platformParams()) && this.deviceParams.equals(initParams.deviceParams()) && this.baseURL.equals(initParams.baseURL()) && this.userAgent.equals(initParams.userAgent()) && this.isTablet == initParams.isTablet() && this.isPotato == initParams.isPotato() && this.isVrDevice == initParams.isVrDevice() && this.pioneerPlaceId == initParams.pioneerPlaceId() && ((str = this.buildVariant) != null ? str.equals(initParams.buildVariant()) : initParams.buildVariant() == null) && ((activity = this.vrContext) != null ? activity.equals(initParams.vrContext()) : initParams.vrContext() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((((((((this.platformParams.hashCode() ^ 1000003) * 1000003) ^ this.deviceParams.hashCode()) * 1000003) ^ this.baseURL.hashCode()) * 1000003) ^ this.userAgent.hashCode()) * 1000003) ^ (this.isTablet ? 1231 : 1237)) * 1000003) ^ (this.isPotato ? 1231 : 1237)) * 1000003;
        int i10 = this.isVrDevice ? 1231 : 1237;
        long j10 = this.pioneerPlaceId;
        int i11 = (((iHashCode ^ i10) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        String str = this.buildVariant;
        int iHashCode2 = (i11 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        Activity activity = this.vrContext;
        return iHashCode2 ^ (activity != null ? activity.hashCode() : 0);
    }

    @Override // com.roblox.engine.jni.autovalue.InitParams
    public boolean isPotato() {
        return this.isPotato;
    }

    @Override // com.roblox.engine.jni.autovalue.InitParams
    public boolean isTablet() {
        return this.isTablet;
    }

    @Override // com.roblox.engine.jni.autovalue.InitParams
    public boolean isVrDevice() {
        return this.isVrDevice;
    }

    @Override // com.roblox.engine.jni.autovalue.InitParams
    public long pioneerPlaceId() {
        return this.pioneerPlaceId;
    }

    @Override // com.roblox.engine.jni.autovalue.InitParams
    public PlatformParams platformParams() {
        return this.platformParams;
    }

    public String toString() {
        return "InitParams{platformParams=" + this.platformParams + ", deviceParams=" + this.deviceParams + ", baseURL=" + this.baseURL + ", userAgent=" + this.userAgent + ", isTablet=" + this.isTablet + ", isPotato=" + this.isPotato + ", isVrDevice=" + this.isVrDevice + ", pioneerPlaceId=" + this.pioneerPlaceId + ", buildVariant=" + this.buildVariant + ", vrContext=" + this.vrContext + "}";
    }

    @Override // com.roblox.engine.jni.autovalue.InitParams
    public String userAgent() {
        return this.userAgent;
    }

    @Override // com.roblox.engine.jni.autovalue.InitParams
    public Activity vrContext() {
        return this.vrContext;
    }

    private AutoValue_InitParams(PlatformParams platformParams, DeviceParams deviceParams, String str, String str2, boolean z10, boolean z11, boolean z12, long j10, String str3, Activity activity) {
        this.platformParams = platformParams;
        this.deviceParams = deviceParams;
        this.baseURL = str;
        this.userAgent = str2;
        this.isTablet = z10;
        this.isPotato = z11;
        this.isVrDevice = z12;
        this.pioneerPlaceId = j10;
        this.buildVariant = str3;
        this.vrContext = activity;
    }
}
