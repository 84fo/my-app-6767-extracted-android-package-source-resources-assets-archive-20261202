package p550x3;

import androidx.datastore.preferences.protobuf.C0593a0;
import com.github.luben.zstd.BuildConfig;
import java.io.InputStream;
import org.jetbrains.annotations.NotNull;
import p468u3.C11600d;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: x3.d */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m29992d2 = {"Lx3/d;", BuildConfig.FLAVOR, "a", "datastore-preferences-proto"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C12784d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: x3.d$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lx3/d$a;", BuildConfig.FLAVOR, "<init>", "()V", "Ljava/io/InputStream;", "input", "Lx3/f;", "a", "(Ljava/io/InputStream;)Lx3/f;", "datastore-preferences-proto"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C12786f m48603a(@NotNull InputStream input) throws C11600d {
            Intrinsics.checkNotNullParameter(input, "input");
            try {
                C12786f c12786fM48607b0 = C12786f.m48607b0(input);
                Intrinsics.checkNotNullExpressionValue(c12786fM48607b0, "{\n                Prefer…From(input)\n            }");
                return c12786fM48607b0;
            } catch (C0593a0 e10) {
                throw new C11600d("Unable to parse preferences proto.", e10);
            }
        }

        public Companion() {
        }
    }
}
