package sr;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3924j;
import p087dv.C3941r0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3920h;
import p630zp.AbstractC13900o;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: sr.k */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\rR(\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\u0010\"\u0004\b\u0011\u0010\u0005¨\u0006\u0012"}, m29992d2 = {"Lsr/k;", BuildConfig.FLAVOR, "Lzp/o;", "initialValue", "<init>", "(Lzp/o;)V", "Ldv/c0;", "a", "Ldv/c0;", "_scanResult", "Ldv/h;", "b", "Ldv/h;", "()Ldv/h;", "onChanged", "value", "()Lzp/o;", "c", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11103k {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3911c0<AbstractC13900o> _scanResult;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3920h<AbstractC13900o> onChanged;

    public C11103k(@Nullable AbstractC13900o abstractC13900o) {
        InterfaceC3911c0<AbstractC13900o> interfaceC3911c0M20075a = C3941r0.m20075a(abstractC13900o);
        this._scanResult = interfaceC3911c0M20075a;
        this.onChanged = C3924j.m20013n(interfaceC3911c0M20075a, 1);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC3920h<AbstractC13900o> m43730a() {
        return this.onChanged;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final AbstractC13900o m43731b() {
        return this._scanResult.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final void m43732c(@Nullable AbstractC13900o abstractC13900o) {
        this._scanResult.setValue(abstractC13900o);
    }
}
