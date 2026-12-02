package hm;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import hu.C6362b;
import hu.InterfaceC6361a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.Unit;

/* JADX INFO: renamed from: hm.i */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H¦@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, m29992d2 = {"Lhm/i;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, Payload.INSTANT, BuildConfig.FLAVOR, "a", "(Z)V", "Lhm/i$a;", "mode", "b", "(Lhm/i$a;Leu/b;)Ljava/lang/Object;", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC6223i {

    /* JADX INFO: renamed from: hm.i$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m29992d2 = {"Lhm/i$a;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "b", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public enum a {
        DEFERRED,
        BACKGROUND;


        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ InterfaceC6361a f23698d = C6362b.m27375a(m26911a());
    }

    /* JADX INFO: renamed from: a */
    void mo9010a(boolean instant);

    @Nullable
    /* JADX INFO: renamed from: b */
    Object mo9011b(@NotNull a aVar, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b);
}
