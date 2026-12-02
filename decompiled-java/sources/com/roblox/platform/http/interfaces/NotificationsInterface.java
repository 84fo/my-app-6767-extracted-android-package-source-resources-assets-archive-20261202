package com.roblox.platform.http.interfaces;

import com.github.luben.zstd.BuildConfig;
import com.roblox.platform.http.postbody.notifications.SingleOSSearchResultPostBody;
import com.roblox.platform.http.returntypes.ossearch.SearchIndexItemsResult;
import com.roblox.platform.http.returntypes.ossearch.SearchSingleItemResult;
import eu.InterfaceC4681b;
import mv.AbstractC8403i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p250kl.C7178a;
import p250kl.C7179b;
import p250kl.C7181d;
import p445sw.InterfaceC11137d;
import p516vw.InterfaceC12359a;
import p516vw.InterfaceC12364f;
import p516vw.InterfaceC12373o;
import p516vw.InterfaceC12378t;
import p638kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H'¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\n\u0010\u0007J\u001f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u000b\u0010\u0007J3\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000e\u001a\u00020\f2\b\b\u0001\u0010\u000f\u001a\u00020\fH'¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H'¢\u0006\u0004\b\u0012\u0010\tJ\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H'¢\u0006\u0004\b\u0013\u0010\tJ\u001f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0014H'¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0017H'¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aH§@¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\b\u0001\u0010\u0003\u001a\u00020\u001dH§@¢\u0006\u0004\b\u001f\u0010 ¨\u0006!À\u0006\u0003"}, m29992d2 = {"Lcom/roblox/platform/http/interfaces/NotificationsInterface;", BuildConfig.FLAVOR, "Lkl/d;", "postBody", "Lsw/d;", "Lmv/i0;", "registerPushAndroid", "(Lkl/d;)Lsw/d;", "deregisterCurrentDevice", "()Lsw/d;", "registerPushAmazon", "registerPushTencent", BuildConfig.FLAVOR, "platformType", "notificationToken", "notificationId", "getPushMetadata", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lsw/d;", "getStreamUnreadCount", "clearStreamUnread", "Lkl/a;", "pushMarkAsRead", "(Lkl/a;)Lsw/d;", "Lkl/b;", "pushMarkCategoryAsRead", "(Lkl/b;)Lsw/d;", "Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItemsResult;", "fetchOSSearchResults", "(Leu/b;)Ljava/lang/Object;", "Lcom/roblox/platform/http/postbody/notifications/SingleOSSearchResultPostBody;", "Lcom/roblox/platform/http/returntypes/ossearch/SearchSingleItemResult;", "fetchSingleOSSearchResult", "(Lcom/roblox/platform/http/postbody/notifications/SingleOSSearchResultPostBody;Leu/b;)Ljava/lang/Object;", "robloxplatform_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface NotificationsInterface {
    @NotNull
    @InterfaceC12373o("/v2/stream-notifications/clear-unread")
    InterfaceC11137d<AbstractC8403i0> clearStreamUnread();

    @NotNull
    @InterfaceC12373o("/v2/push-notifications/deregister-current-device")
    InterfaceC11137d<AbstractC8403i0> deregisterCurrentDevice();

    @InterfaceC12364f("/v2/native-content")
    @Nullable
    Object fetchOSSearchResults(@NotNull InterfaceC4681b<? super SearchIndexItemsResult> interfaceC4681b);

    @Nullable
    @InterfaceC12373o("/v2/native-content/hydrate")
    Object fetchSingleOSSearchResult(@InterfaceC12359a @NotNull SingleOSSearchResultPostBody singleOSSearchResultPostBody, @NotNull InterfaceC4681b<? super SearchSingleItemResult> interfaceC4681b);

    @InterfaceC12364f("/v2/push-notifications/metadata")
    @NotNull
    InterfaceC11137d<AbstractC8403i0> getPushMetadata(@InterfaceC12378t("platformType") @NotNull String platformType, @InterfaceC12378t("notificationToken") @NotNull String notificationToken, @InterfaceC12378t("notificationId") @NotNull String notificationId);

    @InterfaceC12364f("/v2/stream-notifications/unread-count")
    @NotNull
    InterfaceC11137d<AbstractC8403i0> getStreamUnreadCount();

    @NotNull
    @InterfaceC12373o("/v2/push-notifications/mark-as-read")
    InterfaceC11137d<AbstractC8403i0> pushMarkAsRead(@InterfaceC12359a @NotNull C7178a postBody);

    @NotNull
    @InterfaceC12373o("/v2/push-notifications/mark-category-as-read")
    InterfaceC11137d<AbstractC8403i0> pushMarkCategoryAsRead(@InterfaceC12359a @NotNull C7179b postBody);

    @NotNull
    @InterfaceC12373o("/v2/push-notifications/register-android-amazon")
    InterfaceC11137d<AbstractC8403i0> registerPushAmazon(@InterfaceC12359a @NotNull C7181d postBody);

    @NotNull
    @InterfaceC12373o("/v2/push-notifications/register-android-native")
    InterfaceC11137d<AbstractC8403i0> registerPushAndroid(@InterfaceC12359a @NotNull C7181d postBody);

    @NotNull
    @InterfaceC12373o("/v2/push-notifications/register-android-tencent-service")
    InterfaceC11137d<AbstractC8403i0> registerPushTencent(@InterfaceC12359a @NotNull C7181d postBody);
}
