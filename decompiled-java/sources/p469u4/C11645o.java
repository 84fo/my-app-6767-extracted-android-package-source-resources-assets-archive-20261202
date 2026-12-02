package p469u4;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.annotation.SuppressLint;
import android.content.Context;
import com.appsflyer.sdk_base.referrer.Payload;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u4.o */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0011¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"Lu4/o;", "Lu4/s;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lu4/b;", "request", "Landroid/adservices/topics/GetTopicsRequest;", "c", "(Lu4/b;)Landroid/adservices/topics/GetTopicsRequest;", "Landroid/adservices/topics/GetTopicsResponse;", Payload.RESPONSE, "Lu4/e;", "d", "(Landroid/adservices/topics/GetTopicsResponse;)Lu4/e;", "ads-adservices_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
@SuppressLint({"NewApi", "ClassVerificationFailure"})
public final class C11645o extends C11649s {
    /* JADX WARN: Illegal instructions before constructor call */
    public C11645o(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService((Class<Object>) C11643m.m45149a());
        Intrinsics.checkNotNullExpressionValue(systemService, "context.getSystemService…opicsManager::class.java)");
        super(C11644n.m45150a(systemService));
    }

    @Override // p469u4.C11649s
    @NotNull
    /* JADX INFO: renamed from: c */
    public GetTopicsRequest mo45147c(@NotNull C11632b request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return C11634d.f42680a.m45133a(request);
    }

    @Override // p469u4.C11649s
    @NotNull
    /* JADX INFO: renamed from: d */
    public C11635e mo45148d(@NotNull GetTopicsResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return C11638h.f42683a.m45139b(response);
    }
}
