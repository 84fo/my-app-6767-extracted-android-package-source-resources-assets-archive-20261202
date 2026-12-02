package p536wl;

import androidx.p637lifecycle.InterfaceC0690f;
import com.github.luben.zstd.BuildConfig;
import com.roblox.protocols.designfoundations.DesignFoundationsJniAdapter;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: wl.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, m29992d2 = {"Lwl/b;", BuildConfig.FLAVOR, "<init>", "()V", "Landroidx/lifecycle/f;", "a", "()Landroidx/lifecycle/f;", "Lwl/d;", "b", "Lwl/d;", "handler", "Lwl/c;", "c", "Lwl/c;", "tokens", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12617b {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C12617b f46100a = new C12617b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final C12619d handler;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC12618c tokens;

    static {
        C12619d c12619d = new C12619d();
        handler = c12619d;
        tokens = c12619d;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final InterfaceC0690f m48252a() {
        return new DesignFoundationsJniAdapter(handler);
    }
}
