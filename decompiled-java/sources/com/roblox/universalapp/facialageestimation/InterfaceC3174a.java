package com.roblox.universalapp.facialageestimation;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p204j.ActivityC6690b;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: com.roblox.universalapp.facialageestimation.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0001\u000eJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000fÀ\u0006\u0003"}, m29992d2 = {"Lcom/roblox/universalapp/facialageestimation/a;", BuildConfig.FLAVOR, "Lj/b;", "activity", BuildConfig.FLAVOR, "onActivityCreated", "(Lj/b;)V", BuildConfig.FLAVOR, "inquiryId", "sessionToken", "Lcom/roblox/universalapp/facialageestimation/a$a;", "callback", "launchInquiry", "(Ljava/lang/String;Ljava/lang/String;Lcom/roblox/universalapp/facialageestimation/a$a;)V", "a", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC3174a {

    /* JADX INFO: renamed from: com.roblox.universalapp.facialageestimation.a$a */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, m29992d2 = {"Lcom/roblox/universalapp/facialageestimation/a$a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "inquiryId", BuildConfig.FLAVOR, "onComplete", "(Ljava/lang/String;)V", "onCancel", "debugMessage", "onError", "(Ljava/lang/String;Ljava/lang/String;)V", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface a {
        void onCancel(@NotNull String inquiryId);

        void onComplete(@NotNull String inquiryId);

        void onError(@NotNull String inquiryId, @NotNull String debugMessage);
    }

    void launchInquiry(@NotNull String inquiryId, @NotNull String sessionToken, @NotNull a callback);

    void onActivityCreated(@NotNull ActivityC6690b activity);
}
