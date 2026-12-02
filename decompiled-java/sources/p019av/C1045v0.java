package p019av;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p157gv.C6028f0;
import p157gv.C6056u;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: av.v0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002\"\u0014\u0010\u0006\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005\" \u0010\n\u001a\u00020\u00008\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0001\u0010\u0007\u0012\u0004\b\b\u0010\t\u001a\u0004\b\u0004\u0010\u0002¨\u0006\u000b"}, m29992d2 = {"Lav/y0;", "b", "()Lav/y0;", BuildConfig.FLAVOR, "a", "Z", "defaultMainDelayOptIn", "Lav/y0;", "getDefaultDelay$annotations", "()V", "DefaultDelay", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C1045v0 {

    /* JADX INFO: renamed from: a */
    public static final boolean f4441a = C6028f0.m26414f("kotlinx.coroutines.main.delay", false);

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final InterfaceC1057y0 f4442b = m5949b();

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final InterfaceC1057y0 m5948a() {
        return f4442b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final InterfaceC1057y0 m5949b() {
        if (!f4441a) {
            return RunnableC1041u0.f4436i;
        }
        AbstractC1015n2 abstractC1015n2M5663c = C0979g1.m5663c();
        return (C6056u.m26521c(abstractC1015n2M5663c) || !(abstractC1015n2M5663c instanceof InterfaceC1057y0)) ? RunnableC1041u0.f4436i : (InterfaceC1057y0) abstractC1015n2M5663c;
    }
}
