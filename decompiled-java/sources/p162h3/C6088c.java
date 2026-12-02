package p162h3;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p147g3.AbstractC5604e;
import p208j3.C6726c;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: h3.c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m29992d2 = {"Lh3/c;", BuildConfig.FLAVOR, "a", "credentials_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6088c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h3.c$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lh3/c$a;", BuildConfig.FLAVOR, "<init>", "()V", "T", "Lg3/e;", "domError", BuildConfig.FLAVOR, "msg", "t", "b", "(Lg3/e;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "SEPARATOR", "Ljava/lang/String;", "credentials_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public final <T> T m26612b(AbstractC5604e domError, String msg, T t8) throws C6726c {
            if (t8 instanceof C6086a) {
                return (T) new C6086a(domError, msg);
            }
            if (t8 instanceof C6089d) {
                return (T) new C6089d(domError, msg);
            }
            throw new C6726c();
        }

        public Companion() {
        }
    }
}
