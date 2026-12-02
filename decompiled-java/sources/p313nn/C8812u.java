package p313nn;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p087dv.C3924j;
import p087dv.C3941r0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3920h;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nn.u */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\rR$\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00028V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\u0010\"\u0004\b\u0011\u0010\u0005¨\u0006\u0013"}, m29992d2 = {"Lnn/u;", "Lnn/s;", BuildConfig.FLAVOR, "initialValue", "<init>", "(Ljava/lang/String;)V", "Ldv/c0;", "a", "Ldv/c0;", "_textValue", "Ldv/h;", "b", "Ldv/h;", "()Ldv/h;", "onTextChanged", "value", "()Ljava/lang/String;", "c", "textValue", "wf1-core-common"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C8812u implements InterfaceC8810s {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3911c0<String> _textValue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3920h<String> onTextChanged;

    public C8812u(@NotNull String initialValue) {
        Intrinsics.checkNotNullParameter(initialValue, "initialValue");
        InterfaceC3911c0<String> interfaceC3911c0M20075a = C3941r0.m20075a(initialValue);
        this._textValue = interfaceC3911c0M20075a;
        this.onTextChanged = C3924j.m20013n(interfaceC3911c0M20075a, 1);
    }

    @Override // p313nn.InterfaceC8810s
    @NotNull
    /* JADX INFO: renamed from: a */
    public InterfaceC3920h<String> mo36193a() {
        return this.onTextChanged;
    }

    @Override // p313nn.InterfaceC8810s
    @NotNull
    /* JADX INFO: renamed from: b */
    public String mo36194b() {
        return this._textValue.getValue();
    }

    @Override // p313nn.InterfaceC8810s
    /* JADX INFO: renamed from: c */
    public void mo36195c(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._textValue.setValue(value);
    }
}
