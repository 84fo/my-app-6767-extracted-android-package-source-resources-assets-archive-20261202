package kotlin;

import com.github.luben.zstd.BuildConfig;
import cv.EnumC3461a;
import org.jetbrains.annotations.NotNull;
import p087dv.C3921h0;
import p087dv.InterfaceC3937p0;

/* JADX INFO: renamed from: ev.b0 */
/* JADX INFO: loaded from: classes2.dex */
@p638kotlin.Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m29992d2 = {"Lev/b0;", "Ldv/p0;", BuildConfig.FLAVOR, "Ldv/h0;", "initialValue", "<init>", "(I)V", "delta", BuildConfig.FLAVOR, "Z", "(I)Z", "Y", "()Ljava/lang/Integer;", "value", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C4688b0 extends C3921h0<Integer> implements InterfaceC3937p0<Integer> {
    public C4688b0(int i10) {
        super(1, Integer.MAX_VALUE, EnumC3461a.DROP_OLDEST);
        mo19922a(Integer.valueOf(i10));
    }

    @Override // p087dv.InterfaceC3937p0
    @NotNull
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public Integer getValue() {
        Integer numValueOf;
        synchronized (this) {
            numValueOf = Integer.valueOf(m19954L().intValue());
        }
        return numValueOf;
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m22258Z(int delta) {
        boolean zMo19922a;
        synchronized (this) {
            zMo19922a = mo19922a(Integer.valueOf(m19954L().intValue() + delta));
        }
        return zMo19922a;
    }
}
