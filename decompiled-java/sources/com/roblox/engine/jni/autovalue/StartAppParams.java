package com.roblox.engine.jni.autovalue;

import android.app.Activity;
import android.view.Surface;
import com.roblox.engine.jni.model.PlatformParams;

/* JADX INFO: loaded from: classes2.dex */
public abstract class StartAppParams {

    /* JADX INFO: renamed from: com.roblox.engine.jni.autovalue.StartAppParams$a */
    public static abstract class AbstractC3108a {
        /* JADX INFO: renamed from: a */
        public abstract StartAppParams mo16254a();

        /* JADX INFO: renamed from: b */
        public abstract AbstractC3108a mo16255b(String str);

        /* JADX INFO: renamed from: c */
        public abstract AbstractC3108a mo16256c(String str);

        /* JADX INFO: renamed from: d */
        public abstract AbstractC3108a mo16257d(long j10);

        /* JADX INFO: renamed from: e */
        public abstract AbstractC3108a mo16258e(boolean z10);

        /* JADX INFO: renamed from: f */
        public abstract AbstractC3108a mo16259f(int i10);

        /* JADX INFO: renamed from: g */
        public abstract AbstractC3108a mo16260g(PlatformParams platformParams);

        /* JADX INFO: renamed from: h */
        public abstract AbstractC3108a mo16261h(String str);

        /* JADX INFO: renamed from: i */
        public abstract AbstractC3108a mo16262i(Surface surface);

        /* JADX INFO: renamed from: j */
        public abstract AbstractC3108a mo16263j(String str);

        /* JADX INFO: renamed from: k */
        public abstract AbstractC3108a mo16264k(Activity activity);
    }

    public static AbstractC3108a builder() {
        return new AutoValue_StartAppParams.C3098a();
    }

    public abstract String appStarterPlace();

    public abstract String appStarterScript();

    public abstract long appUserId();

    public abstract boolean isUnder13();

    public abstract int membershipType();

    public abstract PlatformParams platformParams();

    public abstract String selectedTheme();

    public abstract Surface surface();

    public abstract String username();

    public abstract Activity vrContext();
}
