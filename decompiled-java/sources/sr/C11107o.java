package sr;

import com.github.luben.zstd.BuildConfig;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p087dv.C3924j;
import p087dv.C3941r0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3920h;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sr.o */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR#\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\u000eR0\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\u0011\"\u0004\b\u0012\u0010\u0006¨\u0006\u0013"}, m29992d2 = {"Lsr/o;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, "initialValue", "<init>", "(Ljava/util/Set;)V", "Ldv/c0;", "a", "Ldv/c0;", "_stringSetValue", "Ldv/h;", "b", "Ldv/h;", "()Ldv/h;", "onChanged", "value", "()Ljava/util/Set;", "c", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11107o {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3911c0<Set<String>> _stringSetValue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3920h<Set<String>> onChanged;

    public C11107o(@NotNull Set<String> initialValue) {
        Intrinsics.checkNotNullParameter(initialValue, "initialValue");
        InterfaceC3911c0<Set<String>> interfaceC3911c0M20075a = C3941r0.m20075a(initialValue);
        this._stringSetValue = interfaceC3911c0M20075a;
        this.onChanged = C3924j.m20013n(interfaceC3911c0M20075a, 1);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC3920h<Set<String>> m43741a() {
        return this.onChanged;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final Set<String> m43742b() {
        return this._stringSetValue.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final void m43743c(@NotNull Set<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._stringSetValue.setValue(value);
    }
}
