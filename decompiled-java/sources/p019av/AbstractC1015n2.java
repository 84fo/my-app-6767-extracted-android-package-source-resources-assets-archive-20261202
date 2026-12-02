package p019av;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p157gv.C6041m;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: av.n2 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0005¢\u0006\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m29992d2 = {"Lav/n2;", "Lav/l0;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "parallelism", "name", "Q", "(ILjava/lang/String;)Lav/l0;", "b0", "Y", "()Lav/n2;", "immediate", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public abstract class AbstractC1015n2 extends AbstractC1003l0 {
    @Override // p019av.AbstractC1003l0
    @NotNull
    /* JADX INFO: renamed from: Q */
    public AbstractC1003l0 mo5700Q(int parallelism, @Nullable String name) {
        C6041m.m26459a(parallelism);
        return C6041m.m26460b(this, name);
    }

    @NotNull
    /* JADX INFO: renamed from: Y */
    public abstract AbstractC1015n2 mo5873Y();

    @Nullable
    /* JADX INFO: renamed from: b0 */
    public final String m5874b0() {
        AbstractC1015n2 abstractC1015n2Mo5873Y;
        AbstractC1015n2 abstractC1015n2M5663c = C0979g1.m5663c();
        if (this == abstractC1015n2M5663c) {
            return "Dispatchers.Main";
        }
        try {
            abstractC1015n2Mo5873Y = abstractC1015n2M5663c.mo5873Y();
        } catch (UnsupportedOperationException unused) {
            abstractC1015n2Mo5873Y = null;
        }
        if (this == abstractC1015n2Mo5873Y) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    @Override // p019av.AbstractC1003l0
    @NotNull
    public String toString() {
        String strM5874b0 = m5874b0();
        if (strM5874b0 != null) {
            return strM5874b0;
        }
        return C1037t0.m5934a(this) + '@' + C1037t0.m5935b(this);
    }
}
