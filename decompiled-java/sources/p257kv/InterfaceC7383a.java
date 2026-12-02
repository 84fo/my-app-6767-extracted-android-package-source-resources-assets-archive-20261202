package p257kv;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.Unit;

/* JADX INFO: renamed from: kv.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001H¦@¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"Lkv/a;", BuildConfig.FLAVOR, "owner", BuildConfig.FLAVOR, "e", "(Ljava/lang/Object;)Z", BuildConfig.FLAVOR, "d", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "f", "(Ljava/lang/Object;)V", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public interface InterfaceC7383a {

    /* JADX INFO: renamed from: kv.a$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Object m30869a(InterfaceC7383a interfaceC7383a, Object obj, InterfaceC4681b interfaceC4681b, int i10, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lock");
            }
            if ((i10 & 1) != 0) {
                obj = null;
            }
            return interfaceC7383a.mo221d(obj, interfaceC4681b);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ boolean m30870b(InterfaceC7383a interfaceC7383a, Object obj, int i10, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryLock");
            }
            if ((i10 & 1) != 0) {
                obj = null;
            }
            return interfaceC7383a.mo222e(obj);
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m30871c(InterfaceC7383a interfaceC7383a, Object obj, int i10, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unlock");
            }
            if ((i10 & 1) != 0) {
                obj = null;
            }
            interfaceC7383a.mo223f(obj);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    Object mo221d(@Nullable Object obj, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b);

    /* JADX INFO: renamed from: e */
    boolean mo222e(@Nullable Object owner);

    /* JADX INFO: renamed from: f */
    void mo223f(@Nullable Object owner);
}
