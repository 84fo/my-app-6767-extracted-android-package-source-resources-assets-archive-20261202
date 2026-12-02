package p613z5;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p150g6.C5670j0;
import p150g6.C5686o1;
import p150g6.WorkGenerationalId;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: z5.z */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, m29992d2 = {"Lz5/z;", BuildConfig.FLAVOR, "Lg6/w;", "id", "Lz5/y;", "c", "(Lg6/w;)Lz5/y;", "f", BuildConfig.FLAVOR, "workSpecId", BuildConfig.FLAVOR, "remove", "(Ljava/lang/String;)Ljava/util/List;", BuildConfig.FLAVOR, "b", "(Lg6/w;)Z", "Lg6/j0;", "spec", "e", "(Lg6/j0;)Lz5/y;", "a", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public interface InterfaceC13729z {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f50113a;

    /* JADX INFO: renamed from: z5.z$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lz5/z$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "synchronized", "Lz5/z;", "b", "(Z)Lz5/z;", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f50113a = new Companion();

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ InterfaceC13729z m52247c(Companion companion, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = true;
            }
            return companion.m52249b(z10);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final InterfaceC13729z m52248a() {
            return m52247c(this, false, 1, null);
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final InterfaceC13729z m52249b(boolean z10) {
            C13661a0 c13661a0 = new C13661a0();
            return z10 ? new C13664b0(c13661a0) : c13661a0;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    static InterfaceC13729z m52244a() {
        return INSTANCE.m52248a();
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    static InterfaceC13729z m52245d(boolean z10) {
        return INSTANCE.m52249b(z10);
    }

    /* JADX INFO: renamed from: b */
    boolean mo52100b(@NotNull WorkGenerationalId id2);

    @NotNull
    /* JADX INFO: renamed from: c */
    C13727y mo52101c(@NotNull WorkGenerationalId id2);

    @NotNull
    /* JADX INFO: renamed from: e */
    default C13727y m52246e(@NotNull C5670j0 spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        return mo52101c(C5686o1.m25692a(spec));
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    C13727y mo52102f(@NotNull WorkGenerationalId id2);

    @NotNull
    List<C13727y> remove(@NotNull String workSpecId);
}
