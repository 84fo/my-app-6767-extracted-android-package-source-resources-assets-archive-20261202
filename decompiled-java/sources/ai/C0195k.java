package ai;

import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: ai.k */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000b¨\u0006\r"}, m29992d2 = {"Lai/k;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "a", "()Z", "b", "isDynamicBuild", "c", "(Z)Z", "Z", "isSplitBuild", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C0195k {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C0195k f604a = new C0195k();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final boolean isSplitBuild = false;

    /* JADX INFO: renamed from: a */
    public static final boolean m647a() {
        return isSplitBuild;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m648b() {
        return f604a.m649c(isSplitBuild);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m649c(boolean isDynamicBuild) {
        return isDynamicBuild || C1336h.m7066a().mo7342m5();
    }
}
