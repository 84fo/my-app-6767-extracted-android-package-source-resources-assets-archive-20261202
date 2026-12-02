package p124f7;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import java.util.ServiceLoader;
import org.jetbrains.annotations.NotNull;
import p605yu.C13419m;
import p605yu.C13422p;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: f7.c0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R1\u0010\u000b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0002\b\u0003 \u0006*\b\u0012\u0002\b\u0003\u0018\u00010\u00050\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR)\u0010\u000f\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\f0\f0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\n¨\u0006\u0010"}, m29992d2 = {"Lf7/c0;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "Lf7/j;", "kotlin.jvm.PlatformType", "b", "Lzt/h;", "f", "()Ljava/util/List;", "fetchers", "Lf7/g;", "c", "e", "decoders", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4948c0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C4948c0 f20123a = new C4948c0();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h fetchers = C13941i.m52686a(new Function0() { // from class: f7.a0
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C4948c0.m23720d();
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h decoders = C13941i.m52686a(new Function0() { // from class: f7.b0
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C4948c0.m23719c();
        }
    });

    /* JADX INFO: renamed from: c */
    public static final List m23719c() {
        return C4949d.m23725c(C13422p.m51132z(C13419m.m51110e(ServiceLoader.load(InterfaceC4955g.class, InterfaceC4955g.class.getClassLoader()).iterator())));
    }

    /* JADX INFO: renamed from: d */
    public static final List m23720d() {
        return C4949d.m23725c(C13422p.m51132z(C13419m.m51110e(ServiceLoader.load(InterfaceC4961j.class, InterfaceC4961j.class.getClassLoader()).iterator())));
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final List<InterfaceC4955g> m23721e() {
        return (List) decoders.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final List<InterfaceC4961j<?>> m23722f() {
        return (List) fetchers.getValue();
    }
}
