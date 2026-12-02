package p340ok;

import ai.C0192h;
import bh.C1250b1;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ok.v */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0019\u0010\u0007\u001a\u00020\u0006*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {BuildConfig.FLAVOR, "b", "()Z", "Lai/h;", BuildConfig.FLAVOR, "logTag", BuildConfig.FLAVOR, "a", "(Lai/h;Ljava/lang/String;)V", "NativeShell_googleProdRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9726v {
    /* JADX INFO: renamed from: a */
    public static final void m38983a(@NotNull C0192h c0192h, @NotNull String logTag) {
        Intrinsics.checkNotNullParameter(c0192h, "<this>");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        if (C1336h.m7066a().mo7225W4()) {
            C9721q.m38948h(logTag, "Requesting Persona SDK module download immediately.");
            C0192h.m627m("personasdk");
        } else {
            C9721q.m38948h(logTag, "Deferring Persona SDK module download.");
            C0192h.m626l("personasdk");
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m38984b() {
        if (C1336h.m7066a().mo7289f1()) {
            return (C9724t.m38978i() || C9724t.m38980k() || C9724t.m38981l() || C1250b1.m6815t0()) ? false : true;
        }
        return (C9724t.m38978i() || C9724t.m38980k() || C9724t.m38981l()) ? false : true;
    }
}
