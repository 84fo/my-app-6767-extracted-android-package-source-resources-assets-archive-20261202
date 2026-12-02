package sr;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3924j;
import p087dv.C3941r0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3920h;
import p397qr.Option;
import p638kotlin.Metadata;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sr.n */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0013\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0007R \u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR#\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\t\u0010\u000fR0\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u0012\"\u0004\b\u0013\u0010\u0006¨\u0006\u0014"}, m29992d2 = {"Lsr/n;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lqr/l4;", "initialValue", "<init>", "(Ljava/util/List;)V", "(Lqr/l4;)V", "Ldv/c0;", "a", "Ldv/c0;", "_selectedOptionsValue", "Ldv/h;", "b", "Ldv/h;", "()Ldv/h;", "onChanged", "value", "()Ljava/util/List;", "c", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11106n {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3911c0<List<Option>> _selectedOptionsValue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3920h<List<Option>> onChanged;

    public C11106n(@NotNull List<Option> initialValue) {
        Intrinsics.checkNotNullParameter(initialValue, "initialValue");
        InterfaceC3911c0<List<Option>> interfaceC3911c0M20075a = C3941r0.m20075a(initialValue);
        this._selectedOptionsValue = interfaceC3911c0M20075a;
        this.onChanged = C3924j.m20013n(interfaceC3911c0M20075a, 1);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC3920h<List<Option>> m43738a() {
        return this.onChanged;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<Option> m43739b() {
        return this._selectedOptionsValue.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final void m43740c(@NotNull List<Option> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._selectedOptionsValue.setValue(value);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C11106n(@Nullable Option option) {
        List listM30201d;
        if (option == null) {
            listM30201d = C7220p.m30215k();
        } else {
            listM30201d = C7218o.m30201d(option);
        }
        this((List<Option>) listM30201d);
    }
}
