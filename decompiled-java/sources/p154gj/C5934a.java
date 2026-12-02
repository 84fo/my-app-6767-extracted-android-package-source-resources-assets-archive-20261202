package p154gj;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p087dv.C3924j;
import p087dv.C3941r0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3937p0;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: gj.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m29992d2 = {"Lgj/a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "newInExperience", BuildConfig.FLAVOR, "b", "(Z)V", "Ldv/c0;", "Ldv/c0;", "_isInExperience", "Ldv/p0;", "c", "Ldv/p0;", "a", "()Ldv/p0;", "isInExperience", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5934a {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C5934a f23032a = new C5934a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC3911c0<Boolean> _isInExperience;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC3937p0<Boolean> isInExperience;

    static {
        InterfaceC3911c0<Boolean> interfaceC3911c0M20075a = C3941r0.m20075a(Boolean.FALSE);
        _isInExperience = interfaceC3911c0M20075a;
        isInExperience = C3924j.m20000a(interfaceC3911c0M20075a);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC3937p0<Boolean> m26184a() {
        return isInExperience;
    }

    /* JADX INFO: renamed from: b */
    public final void m26185b(boolean newInExperience) {
        _isInExperience.setValue(Boolean.valueOf(newInExperience));
    }
}
