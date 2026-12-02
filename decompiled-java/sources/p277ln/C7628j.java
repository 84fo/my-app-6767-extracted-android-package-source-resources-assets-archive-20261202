package p277ln;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p115ew.C4728h;
import p115ew.InterfaceC4724f;
import p115ew.InterfaceC4726g;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ln.j */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0011\u0010\u0006\u001a\u00020\u0001*\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\n\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\f\u001a\u00020\b*\u00020\u0005¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lew/f;", BuildConfig.FLAVOR, "str", "d", "(Lew/f;Ljava/lang/String;)Lew/f;", "Lew/g;", "b", "(Lew/g;)Ljava/lang/String;", "Lew/h;", "bytes", "c", "(Lew/f;Lew/h;)Lew/f;", "a", "(Lew/g;)Lew/h;", "wf1-workflow-core"}, m29993k = 2, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C7628j {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final C4728h m31563a(@NotNull InterfaceC4726g interfaceC4726g) {
        Intrinsics.checkNotNullParameter(interfaceC4726g, "<this>");
        return interfaceC4726g.mo22376M1(interfaceC4726g.readInt());
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final String m31564b(@NotNull InterfaceC4726g interfaceC4726g) {
        Intrinsics.checkNotNullParameter(interfaceC4726g, "<this>");
        return m31563a(interfaceC4726g).m22456P();
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final InterfaceC4724f m31565c(@NotNull InterfaceC4724f interfaceC4724f, @NotNull C4728h bytes) {
        Intrinsics.checkNotNullParameter(interfaceC4724f, "<this>");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        interfaceC4724f.writeInt(bytes.m22450I()).mo22425z1(bytes);
        return interfaceC4724f;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final InterfaceC4724f m31566d(@NotNull InterfaceC4724f interfaceC4724f, @NotNull String str) {
        Intrinsics.checkNotNullParameter(interfaceC4724f, "<this>");
        Intrinsics.checkNotNullParameter(str, "str");
        return m31565c(interfaceC4724f, C4728h.INSTANCE.m22478d(str));
    }
}
