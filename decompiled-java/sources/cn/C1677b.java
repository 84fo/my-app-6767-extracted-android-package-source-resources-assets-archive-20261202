package cn;

import com.github.luben.zstd.BuildConfig;
import com.roblox.universalapp.messagebus.MessageBus;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cn.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\n"}, m29992d2 = {"Lcn/b;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "b", "Ljava/lang/String;", "APP_RESUME_ID", "c", "APP_STOP_ID", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C1677b {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C1677b f7259a = new C1677b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String APP_RESUME_ID;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final String APP_STOP_ID;

    static {
        String messageId = MessageBus.getMessageId("Realtime", "appResume");
        Intrinsics.checkNotNullExpressionValue(messageId, "getMessageId(...)");
        APP_RESUME_ID = messageId;
        String messageId2 = MessageBus.getMessageId("Realtime", "appStop");
        Intrinsics.checkNotNullExpressionValue(messageId2, "getMessageId(...)");
        APP_STOP_ID = messageId2;
    }
}
