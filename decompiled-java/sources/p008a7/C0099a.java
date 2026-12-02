package p008a7;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p115ew.C4728h;
import p115ew.InterfaceC4726g;
import p303n6.C8615h;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: a7.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0007\"\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007¨\u0006\u000b"}, m29992d2 = {"Ln6/h;", "Lew/g;", Payload.SOURCE, BuildConfig.FLAVOR, "a", "(Ln6/h;Lew/g;)Z", "Lew/h;", "Lew/h;", "SVG_TAG", "b", "LEFT_ANGLE_BRACKET", "coil-svg_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C0099a {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C4728h f347a;

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final C4728h f348b;

    static {
        C4728h.Companion companion = C4728h.INSTANCE;
        f347a = companion.m22478d("<svg");
        f348b = companion.m22478d("<");
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m286a(@NotNull C8615h c8615h, @NotNull InterfaceC4726g interfaceC4726g) {
        return interfaceC4726g.mo22380V1(0L, f348b) && interfaceC4726g.mo22373K1(f347a, 0L, 1024L) != -1;
    }
}
