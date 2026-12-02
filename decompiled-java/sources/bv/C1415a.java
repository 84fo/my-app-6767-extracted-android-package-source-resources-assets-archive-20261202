package bv;

import android.os.Looper;
import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p019av.AbstractC1015n2;
import p157gv.InterfaceC6053s;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: bv.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m29992d2 = {"Lbv/a;", "Lgv/s;", "<init>", "()V", BuildConfig.FLAVOR, "allFactories", "Lav/n2;", "b", "(Ljava/util/List;)Lav/n2;", BuildConfig.FLAVOR, "a", "()Ljava/lang/String;", BuildConfig.FLAVOR, "c", "()I", "loadPriority", "kotlinx-coroutines-android"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C1415a implements InterfaceC6053s {
    @Override // p157gv.InterfaceC6053s
    @NotNull
    /* JADX INFO: renamed from: a */
    public String mo7655a() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // p157gv.InterfaceC6053s
    @NotNull
    /* JADX INFO: renamed from: b */
    public AbstractC1015n2 mo7656b(@NotNull List<? extends InterfaceC6053s> allFactories) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new C1420f(C1422h.m7667a(mainLooper, true), null, 2, null);
        }
        throw new IllegalStateException("The main looper is not available");
    }

    @Override // p157gv.InterfaceC6053s
    /* JADX INFO: renamed from: c */
    public int mo7657c() {
        return 1073741823;
    }
}
