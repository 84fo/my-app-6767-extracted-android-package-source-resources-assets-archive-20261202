package com.roblox.engine.jni.autovalue;

import android.app.Activity;
import com.roblox.engine.jni.model.DeviceParams;
import com.roblox.engine.jni.model.PlatformParams;

/* JADX INFO: loaded from: classes2.dex */
public abstract class InitParams {

    /* JADX INFO: renamed from: com.roblox.engine.jni.autovalue.InitParams$a */
    public static abstract class AbstractC3100a {
        /* JADX INFO: renamed from: a */
        public abstract InitParams mo16205a();

        /* JADX INFO: renamed from: b */
        public abstract AbstractC3100a mo16206b(String str);

        /* JADX INFO: renamed from: c */
        public abstract AbstractC3100a mo16207c(String str);

        /* JADX INFO: renamed from: d */
        public abstract AbstractC3100a mo16208d(DeviceParams deviceParams);

        /* JADX INFO: renamed from: e */
        public abstract AbstractC3100a mo16209e(boolean z10);

        /* JADX INFO: renamed from: f */
        public abstract AbstractC3100a mo16210f(boolean z10);

        /* JADX INFO: renamed from: g */
        public abstract AbstractC3100a mo16211g(boolean z10);

        /* JADX INFO: renamed from: h */
        public abstract AbstractC3100a mo16212h(long j10);

        /* JADX INFO: renamed from: i */
        public abstract AbstractC3100a mo16213i(PlatformParams platformParams);

        /* JADX INFO: renamed from: j */
        public abstract AbstractC3100a mo16214j(String str);
    }

    public static AbstractC3100a builder() {
        return new AutoValue_InitParams.C3090a().mo16211g(false).mo16212h(0L);
    }

    public abstract String baseURL();

    public abstract String buildVariant();

    public abstract DeviceParams deviceParams();

    public abstract boolean isPotato();

    public abstract boolean isTablet();

    public abstract boolean isVrDevice();

    public abstract long pioneerPlaceId();

    public abstract PlatformParams platformParams();

    public abstract String userAgent();

    public abstract Activity vrContext();
}
