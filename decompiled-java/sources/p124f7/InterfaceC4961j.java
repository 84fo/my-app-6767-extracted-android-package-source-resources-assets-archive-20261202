package p124f7;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.Nullable;
import p359p6.InterfaceC9960j;
import p575xu.InterfaceC12969c;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: f7.j */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bg\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001J\u0017\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, m29992d2 = {"Lf7/j;", BuildConfig.FLAVOR, "T", "Lp6/j$a;", "a", "()Lp6/j$a;", "Lxu/c;", Payload.TYPE, "()Lxu/c;", BuildConfig.FLAVOR, "priority", "()I", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC4961j<T> {
    @Nullable
    /* JADX INFO: renamed from: a */
    InterfaceC9960j.a<T> mo23768a();

    default int priority() {
        return 0;
    }

    @Nullable
    InterfaceC12969c<T> type();
}
