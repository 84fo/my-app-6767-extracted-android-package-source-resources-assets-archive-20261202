package p469u4;

import android.adservices.topics.GetTopicsRequest;
import android.annotation.SuppressLint;
import android.content.Context;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u4.q */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"Lu4/q;", "Lu4/s;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lu4/b;", "request", "Landroid/adservices/topics/GetTopicsRequest;", "c", "(Lu4/b;)Landroid/adservices/topics/GetTopicsRequest;", "ads-adservices_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
@SuppressLint({"NewApi", "ClassVerificationFailure"})
public final class C11647q extends C11649s {
    /* JADX WARN: Illegal instructions before constructor call */
    public C11647q(@NotNull Context context) {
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
}
