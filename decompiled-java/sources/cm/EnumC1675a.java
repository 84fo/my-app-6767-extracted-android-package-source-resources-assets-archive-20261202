package cm;

import com.github.luben.zstd.BuildConfig;
import hu.C6362b;
import hu.InterfaceC6361a;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cm.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m29992d2 = {"Lcm/a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "c", "d", "e", "theme"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public enum EnumC1675a {
    LIGHT("Light"),
    DARK("Dark"),
    CLASSIC("Classic");


    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String value;

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ InterfaceC6361a f7255g = C6362b.m27375a(m9111a());

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: cm.a$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u0005"}, m29992d2 = {"Lcm/a$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "theme", "Lcm/a;", "a", "(Ljava/lang/String;)Lcm/a;"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final EnumC1675a m9113a(@Nullable String theme) {
            if (theme == null) {
                theme = "default";
            }
            String lowerCase = theme.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.m30301c(lowerCase, "light")) {
                return EnumC1675a.LIGHT;
            }
            return Intrinsics.m30301c(lowerCase, "dark") ? EnumC1675a.DARK : EnumC1675a.CLASSIC;
        }

        public Companion() {
        }
    }

    EnumC1675a(String str) {
        this.value = str;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final EnumC1675a m9112b(@Nullable String str) {
        return INSTANCE.m9113a(str);
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.value;
    }
}
