package p019av;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p157gv.C6047p;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: av.i2 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u001e¨\u0006 "}, m29992d2 = {"Lav/i2;", "Lgv/p;", "Lav/i1;", "Lav/y1;", "<init>", "()V", BuildConfig.FLAVOR, "a", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "cause", "x", "(Ljava/lang/Throwable;)V", "Lav/j2;", "d", "Lav/j2;", "v", "()Lav/j2;", "y", "(Lav/j2;)V", "job", BuildConfig.FLAVOR, "w", "()Z", "onCancelling", "b", "isActive", "Lav/o2;", "()Lav/o2;", "list", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public abstract class AbstractC0990i2 extends C6047p implements InterfaceC0989i1, InterfaceC1058y1 {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public C0995j2 job;

    @Override // p019av.InterfaceC0989i1
    /* JADX INFO: renamed from: a */
    public void mo5685a() {
        m5710v().m5742H0(this);
    }

    @Override // p019av.InterfaceC1058y1
    /* JADX INFO: renamed from: b */
    public boolean getIsActive() {
        return true;
    }

    @Override // p019av.InterfaceC1058y1
    @Nullable
    /* JADX INFO: renamed from: d */
    public C1019o2 getList() {
        return null;
    }

    @Override // p157gv.C6047p
    @NotNull
    public String toString() {
        return C1037t0.m5934a(this) + '@' + C1037t0.m5935b(this) + "[job@" + C1037t0.m5935b(m5710v()) + ']';
    }

    @NotNull
    /* JADX INFO: renamed from: v */
    public final C0995j2 m5710v() {
        C0995j2 c0995j2 = this.job;
        if (c0995j2 != null) {
            return c0995j2;
        }
        Intrinsics.m30319u("job");
        return null;
    }

    /* JADX INFO: renamed from: w */
    public abstract boolean mo5592w();

    /* JADX INFO: renamed from: x */
    public abstract void mo5593x(@Nullable Throwable cause);

    /* JADX INFO: renamed from: y */
    public final void m5711y(@NotNull C0995j2 c0995j2) {
        this.job = c0995j2;
    }
}
