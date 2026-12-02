package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import p157gv.C6018a0;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: av.f3 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\n\b\u0001\u0010\u0002 \u0000*\u00028\u00002\b\u0012\u0004\u0012\u00028\u00010\u00032\u00060\u0004j\u0002`\u0005B\u001d\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0010¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"Lav/f3;", "U", "T", "Lgv/a0;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", BuildConfig.FLAVOR, "time", "Leu/b;", "uCont", "<init>", "(JLeu/b;)V", BuildConfig.FLAVOR, "run", "()V", BuildConfig.FLAVOR, "y0", "()Ljava/lang/String;", "e", "J", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class RunnableC0976f3<U, T extends U> extends C6018a0<T> implements Runnable {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final long time;

    public RunnableC0976f3(long j10, @NotNull InterfaceC4681b<? super U> interfaceC4681b) {
        super(interfaceC4681b.getContext(), interfaceC4681b);
        this.time = j10;
    }

    @Override // java.lang.Runnable
    public void run() {
        m5755S(C0981g3.m5678a(this.time, C1061z0.m5966d(getContext()), this));
    }

    @Override // p019av.AbstractC0947a, p019av.C0995j2
    @NotNull
    /* JADX INFO: renamed from: y0 */
    public String mo5576y0() {
        return super.mo5576y0() + "(timeMillis=" + this.time + ')';
    }
}
