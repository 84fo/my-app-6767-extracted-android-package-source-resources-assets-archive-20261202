package p509vo;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p081dp.EnumC3881e;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: vo.g */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\"\u0015\u0010\f\u001a\u00020\t*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u0015\u0010\u0010\u001a\u00020\r*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m29992d2 = {"Lvo/f;", "Lvo/d3$e;", "side", "Lvo/d3$c;", "d", "(Lvo/f;Lvo/d3$e;)Lvo/d3$c;", "Lvo/d3;", "c", "(Lvo/f;)Lvo/d3;", BuildConfig.FLAVOR, "b", "(Lvo/f;)Ljava/lang/String;", "idClassKey", "Ldp/e;", "a", "(Lvo/f;)Ldp/e;", "idClass", "government-id_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12173g {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final EnumC3881e m47162a(@NotNull InterfaceC12168f interfaceC12168f) {
        Intrinsics.checkNotNullParameter(interfaceC12168f, "<this>");
        if (interfaceC12168f instanceof InterfaceC12168f.AutoClassifyConfig) {
            return EnumC3881e.Unknown;
        }
        if (interfaceC12168f instanceof InterfaceC12168f.IdCaptureConfig) {
            return ((InterfaceC12168f.IdCaptureConfig) interfaceC12168f).getId().getType();
        }
        throw new C13944l();
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final String m47163b(@NotNull InterfaceC12168f interfaceC12168f) {
        Intrinsics.checkNotNullParameter(interfaceC12168f, "<this>");
        if (interfaceC12168f instanceof InterfaceC12168f.AutoClassifyConfig) {
            return "auto-classification";
        }
        if (interfaceC12168f instanceof InterfaceC12168f.IdCaptureConfig) {
            return ((InterfaceC12168f.IdCaptureConfig) interfaceC12168f).getId().getIdClassKey();
        }
        throw new C13944l();
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public static final IdConfig m47164c(@NotNull InterfaceC12168f interfaceC12168f) {
        Intrinsics.checkNotNullParameter(interfaceC12168f, "<this>");
        if (interfaceC12168f instanceof InterfaceC12168f.AutoClassifyConfig) {
            return null;
        }
        if (interfaceC12168f instanceof InterfaceC12168f.IdCaptureConfig) {
            return ((InterfaceC12168f.IdCaptureConfig) interfaceC12168f).getId();
        }
        throw new C13944l();
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final IdConfig.IdSideConfig m47165d(@NotNull InterfaceC12168f interfaceC12168f, @NotNull IdConfig.e side) {
        Intrinsics.checkNotNullParameter(interfaceC12168f, "<this>");
        Intrinsics.checkNotNullParameter(side, "side");
        if (interfaceC12168f instanceof InterfaceC12168f.AutoClassifyConfig) {
            return ((InterfaceC12168f.AutoClassifyConfig) interfaceC12168f).getConfig().getIdSideConfig();
        }
        if (interfaceC12168f instanceof InterfaceC12168f.IdCaptureConfig) {
            return ((InterfaceC12168f.IdCaptureConfig) interfaceC12168f).getId().m47124g(side);
        }
        throw new C13944l();
    }
}
