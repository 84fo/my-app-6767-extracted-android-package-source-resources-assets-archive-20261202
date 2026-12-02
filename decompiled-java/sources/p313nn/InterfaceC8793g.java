package p313nn;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nn.g */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bg\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, m29992d2 = {"Lnn/g;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "c", "()Ljava/lang/String;", "compatibilityKey", "a", "wf1-core-common"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public interface InterfaceC8793g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f33523a;

    /* JADX INFO: renamed from: nn.g$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lnn/g$a;", BuildConfig.FLAVOR, "<init>", "()V", "value", BuildConfig.FLAVOR, "name", "a", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;", "wf1-core-common"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f33523a = new Companion();

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ String m36154b(Companion companion, Object obj, String str, int i10, Object obj2) {
            if ((i10 & 2) != 0) {
                str = BuildConfig.FLAVOR;
            }
            return companion.m36155a(obj, str);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m36155a(@NotNull Object value, @NotNull String name) {
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(name, "name");
            InterfaceC8793g interfaceC8793g = value instanceof InterfaceC8793g ? (InterfaceC8793g) value : null;
            String strMo18288c = interfaceC8793g != null ? interfaceC8793g.mo18288c() : null;
            if (strMo18288c == null) {
                strMo18288c = value.getClass().getName();
            }
            return Intrinsics.m30310l(strMo18288c, name.length() == 0 ? BuildConfig.FLAVOR : Intrinsics.m30310l("+", name));
        }
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    String mo18288c();
}
