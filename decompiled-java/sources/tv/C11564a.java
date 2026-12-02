package tv;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import mv.C8422y;
import org.jetbrains.annotations.NotNull;
import p115ew.InterfaceC4726g;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: tv.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u0000 \u00122\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010¨\u0006\u0013"}, m29992d2 = {"Ltv/a;", BuildConfig.FLAVOR, "Lew/g;", Payload.SOURCE, "<init>", "(Lew/g;)V", BuildConfig.FLAVOR, "b", "()Ljava/lang/String;", "Lmv/y;", "a", "()Lmv/y;", "Lew/g;", "getSource", "()Lew/g;", BuildConfig.FLAVOR, "J", "headerLimit", "c", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11564a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4726g source;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public long headerLimit;

    public C11564a(@NotNull InterfaceC4726g source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
        this.headerLimit = 262144L;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C8422y m44937a() {
        C8422y.a aVar = new C8422y.a();
        while (true) {
            String strM44938b = m44938b();
            if (strM44938b.length() == 0) {
                return aVar.m34584f();
            }
            aVar.m34581c(strM44938b);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m44938b() {
        String strMo22411p0 = this.source.mo22411p0(this.headerLimit);
        this.headerLimit -= (long) strMo22411p0.length();
        return strMo22411p0;
    }
}
