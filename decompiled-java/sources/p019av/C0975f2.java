package p019av;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.Unit;

/* JADX INFO: renamed from: av.f2 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\n\u0010\tR\u001a\u0010\u000e\u001a\u00020\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\tR\u0014\u0010\u0010\u001a\u00020\u00078PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\t¨\u0006\u0011"}, m29992d2 = {"Lav/f2;", "Lav/j2;", "Lav/a0;", "Lav/d2;", "parent", "<init>", "(Lav/d2;)V", BuildConfig.FLAVOR, "e", "()Z", "T0", "c", "Z", "g0", "handlesException", "h0", "onCancelComplete", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public class C0975f2 extends C0995j2 implements InterfaceC0948a0 {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean handlesException;

    public C0975f2(@Nullable InterfaceC0965d2 interfaceC0965d2) {
        super(true);
        m5774q0(interfaceC0965d2);
        this.handlesException = m5656T0();
    }

    /* JADX INFO: renamed from: T0 */
    public final boolean m5656T0() {
        C0995j2 c0995j2M5710v;
        InterfaceC1040u interfaceC1040uM5771k0 = m5771k0();
        C1044v c1044v = interfaceC1040uM5771k0 instanceof C1044v ? (C1044v) interfaceC1040uM5771k0 : null;
        if (c1044v != null && (c0995j2M5710v = c1044v.m5710v()) != null) {
            while (!c0995j2M5710v.getHandlesException()) {
                InterfaceC1040u interfaceC1040uM5771k1 = c0995j2M5710v.m5771k0();
                C1044v c1044v2 = interfaceC1040uM5771k1 instanceof C1044v ? (C1044v) interfaceC1040uM5771k1 : null;
                if (c1044v2 == null || (c0995j2M5710v = c1044v2.m5710v()) == null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // p019av.InterfaceC0948a0
    /* JADX INFO: renamed from: e */
    public boolean mo5577e() {
        return m5781w0(Unit.f28062a);
    }

    @Override // p019av.C0995j2
    /* JADX INFO: renamed from: g0, reason: from getter */
    public boolean getHandlesException() {
        return this.handlesException;
    }

    @Override // p019av.C0995j2
    /* JADX INFO: renamed from: h0 */
    public boolean mo5658h0() {
        return true;
    }
}
