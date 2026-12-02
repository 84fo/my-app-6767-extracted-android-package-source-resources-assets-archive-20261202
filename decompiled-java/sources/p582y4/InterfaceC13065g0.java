package p582y4;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import hu.C6362b;
import hu.InterfaceC6361a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: y4.g0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u000fJH\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032(\u0010\t\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H¦@¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH¦@¢\u0006\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, m29992d2 = {"Ly4/g0;", "Ly4/m;", "R", "Ly4/g0$a;", Payload.TYPE, "Lkotlin/Function2;", "Ly4/f0;", "Leu/b;", BuildConfig.FLAVOR, "block", "c", "(Ly4/g0$a;Lkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "b", "(Leu/b;)Ljava/lang/Object;", "a", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public interface InterfaceC13065g0 extends InterfaceC13076m {

    /* JADX INFO: renamed from: y4.g0$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m29992d2 = {"Ly4/g0$a;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public enum a {
        DEFERRED,
        IMMEDIATE,
        EXCLUSIVE;


        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ InterfaceC6361a f47856e = C6362b.m27375a(m49919a());
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    Object mo241b(@NotNull InterfaceC4681b<? super Boolean> interfaceC4681b);

    @Nullable
    /* JADX INFO: renamed from: c */
    <R> Object mo242c(@NotNull a aVar, @NotNull Function2<? super InterfaceC13063f0<R>, ? super InterfaceC4681b<? super R>, ? extends Object> function2, @NotNull InterfaceC4681b<? super R> interfaceC4681b);
}
