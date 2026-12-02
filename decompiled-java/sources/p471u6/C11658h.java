package p471u6;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p265l6.C7462m;
import p265l6.Extras;
import p584y6.Options;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: u6.h */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\"\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\"\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0003\"\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0003\"\u0015\u0010\r\u001a\u00020\u0001*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\f\"\u0015\u0010\u000f\u001a\u00020\u0005*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u000e\"\u0017\u0010\u0011\u001a\u0004\u0018\u00010\b*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0010¨\u0006\u0012"}, m29992d2 = {"Ll6/l$c;", BuildConfig.FLAVOR, "a", "Ll6/l$c;", "httpMethodKey", "Lu6/n;", "b", "httpHeadersKey", "Lu6/p;", "c", "httpBodyKey", "Ly6/p;", "(Ly6/p;)Ljava/lang/String;", "httpMethod", "(Ly6/p;)Lu6/n;", "httpHeaders", "(Ly6/p;)Lu6/p;", "httpBody", "coil-network-core_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11658h {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final Extras.c<String> f42709a = new Extras.c<>("GET");

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final Extras.c<NetworkHeaders> f42710b = new Extras.c<>(NetworkHeaders.f42760c);

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final Extras.c<InterfaceC11666p> f42711c = new Extras.c<>(null);

    @Nullable
    /* JADX INFO: renamed from: a */
    public static final InterfaceC11666p m45168a(@NotNull Options options) {
        return (InterfaceC11666p) C7462m.m31120b(options, f42711c);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final NetworkHeaders m45169b(@NotNull Options options) {
        return (NetworkHeaders) C7462m.m31120b(options, f42710b);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final String m45170c(@NotNull Options options) {
        return (String) C7462m.m31120b(options, f42709a);
    }
}
